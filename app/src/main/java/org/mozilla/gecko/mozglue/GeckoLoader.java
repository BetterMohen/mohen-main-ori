package org.mozilla.gecko.mozglue;

import android.app.Service;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.os.UserManager;
import android.util.Log;
import com.itextpdf.text.pdf.PdfBoolean;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.mozilla.gecko.GeckoAppShell;
import org.mozilla.gecko.util.HardwareUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class GeckoLoader {
    private static final String LOGTAG = "GeckoLoader";
    private static File sGREDir;
    private static boolean sMozGlueLoaded;
    private static boolean sNSSLibsLoaded;
    private static boolean sSQLiteLibsLoaded;

    private static native void loadGeckoLibsNative();

    private static native void loadNSSLibsNative();

    private static native void loadSQLiteLibsNative();

    public static native void nativeRun(String[] strArr, int i, int i2, int i3, int i4, int i5, boolean z, String str);

    private static native void putenv(String str);

    public static native void suppressCrashDialog();

    private GeckoLoader() {
    }

    public static File getGREDir(Context context) {
        if (sGREDir == null) {
            sGREDir = new File(context.getApplicationInfo().dataDir);
        }
        return sGREDir;
    }

    private static void setupDownloadEnvironment(Context context) {
        try {
            File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
            File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
            if (externalStoragePublicDirectory == null) {
                externalStoragePublicDirectory = new File(Environment.getExternalStorageDirectory().getPath(), "download");
            }
            if (externalFilesDir == null) {
                externalFilesDir = externalStoragePublicDirectory;
            }
            putenv("DOWNLOADS_DIRECTORY=" + externalStoragePublicDirectory.getPath());
            putenv("UPDATES_DIRECTORY=" + externalFilesDir.getPath());
        } catch (Exception e) {
            Log.w(LOGTAG, "No download directory found.", e);
        }
    }

    private static void delTree(File file) {
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                delTree(file2);
            }
        }
        file.delete();
    }

    private static File getTmpDir(Context context) {
        File dir = context.getDir("tmpdir", 0);
        if (dir.exists()) {
            delTree(dir);
        }
        return new File(context.getCacheDir(), "gecko_temp");
    }

    private static String escapeDoubleQuotes(String str) {
        return str.replaceAll("\"", "\\\"");
    }

    private static void setupInitialPrefs(Map<String, Object> map) {
        if (map != null) {
            StringBuilder sb = new StringBuilder("MOZ_DEFAULT_PREFS=");
            for (String str : map.keySet()) {
                Object obj = map.get(str);
                if (obj != null) {
                    sb.append(String.format("pref(\"%s\",", escapeDoubleQuotes(str)));
                    if (obj instanceof String) {
                        sb.append(String.format("\"%s\"", escapeDoubleQuotes(obj.toString())));
                    } else if (obj instanceof Boolean) {
                        sb.append(((Boolean) obj).booleanValue() ? PdfBoolean.TRUE : PdfBoolean.FALSE);
                    } else {
                        sb.append(obj.toString());
                    }
                    sb.append(");\n");
                }
            }
            putenv(sb.toString());
        }
    }

    public static synchronized void setupGeckoEnvironment(Context context, boolean z, String str, Collection<String> collection, Map<String, Object> map, boolean z2) {
        Iterator<String> it = collection.iterator();
        while (it.hasNext()) {
            putenv(it.next());
        }
        putenv("MOZ_ANDROID_PACKAGE_NAME=" + context.getPackageName());
        if (!z) {
            setupDownloadEnvironment(context);
            putenv("HOME=" + str);
            putenv("EXTERNAL_STORAGE=" + Environment.getDownloadCacheDirectory().getPath());
            putenv("CACHE_DIRECTORY=" + context.getCacheDir().getPath());
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir != null) {
                putenv("PUBLIC_STORAGE=" + externalFilesDir.getPath());
            }
            if (Build.VERSION.SDK_INT >= 17) {
                UserManager userManager = (UserManager) context.getSystemService("user");
                if (userManager != null) {
                    putenv("MOZ_ANDROID_USER_SERIAL_NUMBER=" + userManager.getSerialNumberForUser(Process.myUserHandle()));
                } else {
                    Log.d(LOGTAG, "Unable to obtain user manager service on a device with SDK version " + Build.VERSION.SDK_INT);
                }
            }
            setupInitialPrefs(map);
        }
        if (!z2) {
            File tmpDir = getTmpDir(context);
            if (!tmpDir.exists()) {
                tmpDir.mkdirs();
            }
            putenv("TMPDIR=" + tmpDir.getPath());
        }
        putenv("LANG=" + Locale.getDefault().toString());
        Class<? extends Service> crashHandlerService = GeckoAppShell.getCrashHandlerService();
        if (crashHandlerService != null) {
            putenv("MOZ_ANDROID_CRASH_HANDLER=" + context.getPackageName() + "/" + crashHandlerService.getName());
        }
        putenv("MOZ_ANDROID_DEVICE_SDK_VERSION=" + Build.VERSION.SDK_INT);
        putenv("MOZ_ANDROID_CPU_ABI=" + Build.CPU_ABI);
        loadLibsSetupLocked(context);
    }

    private static void loadLibsSetupLocked(Context context) {
        putenv("GRE_HOME=" + getGREDir(context).getPath());
        putenv("MOZ_ANDROID_LIBDIR=" + context.getApplicationInfo().nativeLibraryDir);
    }

    public static synchronized void loadSQLiteLibs(Context context) {
        if (sSQLiteLibsLoaded) {
            return;
        }
        loadMozGlue(context);
        loadLibsSetupLocked(context);
        loadSQLiteLibsNative();
        sSQLiteLibsLoaded = true;
    }

    public static synchronized void loadNSSLibs(Context context) {
        if (sNSSLibsLoaded) {
            return;
        }
        loadMozGlue(context);
        loadLibsSetupLocked(context);
        loadNSSLibsNative();
        sNSSLibsLoaded = true;
    }

    private static String getCPUABI() {
        return Build.CPU_ABI;
    }

    private static boolean extractLibrary(Context context, String str, String str2) {
        String str3 = context.getApplicationInfo().sourceDir;
        if (!str3.endsWith(".apk")) {
            Log.w(LOGTAG, "sourceDir is not an APK.");
            return false;
        }
        File file = new File(str2);
        if (!file.isDirectory() && !file.mkdirs()) {
            Log.e(LOGTAG, "Couldn't create " + str2);
            return false;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            for (String str4 : Build.SUPPORTED_ABIS) {
                if (tryLoadWithABI(str, str2, str3, str4)) {
                    return true;
                }
            }
            return false;
        }
        return tryLoadWithABI(str, str2, str3, getCPUABI());
    }

    private static boolean tryLoadWithABI(String str, String str2, String str3, String str4) {
        boolean z;
        try {
            ZipFile zipFile = new ZipFile(new File(str3));
            try {
                String str5 = "lib/" + str4 + "/lib" + str + ".so";
                ZipEntry entry = zipFile.getEntry(str5);
                if (entry == null) {
                    Log.w(LOGTAG, str5 + " not found in APK " + str3);
                    zipFile.close();
                    return false;
                }
                InputStream inputStream = zipFile.getInputStream(entry);
                try {
                    String str6 = str2 + "/lib" + str + ".so";
                    FileOutputStream fileOutputStream = new FileOutputStream(str6);
                    byte[] bArr = new byte[1024];
                    Log.d(LOGTAG, "Copying " + str5 + " to " + str6);
                    while (true) {
                        try {
                            try {
                                int i = inputStream.read(bArr, 0, 1024);
                                if (i == -1) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, i);
                            } catch (Throwable th) {
                                fileOutputStream.close();
                                throw th;
                            }
                        } catch (Exception e) {
                            Log.w(LOGTAG, "Failing library copy.", e);
                            fileOutputStream.close();
                            z = true;
                        }
                    }
                    fileOutputStream.close();
                    z = false;
                    if (z) {
                        new File(str6).delete();
                    } else {
                        Log.d(LOGTAG, "Marking " + str6 + " as executable.");
                        new File(str6).setExecutable(true);
                    }
                    boolean z2 = !z;
                    inputStream.close();
                    zipFile.close();
                    return z2;
                } catch (Throwable th2) {
                    inputStream.close();
                    throw th2;
                }
            } catch (Throwable th3) {
                zipFile.close();
                throw th3;
            }
        } catch (Exception e2) {
            Log.e(LOGTAG, "Failed to extract lib from APK.", e2);
            return false;
        }
    }

    private static String getLoadDiagnostics(Context context, String str) {
        String packageName = context.getPackageName();
        StringBuilder sb = new StringBuilder("LOAD ");
        sb.append(str);
        String str2 = context.getApplicationInfo().dataDir;
        HardwareUtils.init(context);
        sb.append(": ABI: " + HardwareUtils.getLibrariesABI() + ", " + getCPUABI());
        sb.append(": Data: " + str2);
        try {
            boolean zExists = new File("/data/app-lib/" + packageName + "/lib" + str + ".so").exists();
            boolean zExists2 = new File(str2 + "/lib/lib" + str + ".so").exists();
            sb.append(", ax=" + zExists);
            sb.append(", ddx=" + zExists2);
        } catch (Throwable unused) {
            sb.append(": ax/ddx fail, ");
        }
        try {
            String str3 = str2 + "-1";
            boolean zExists3 = new File(str3).exists();
            boolean zExists4 = new File(str2 + "-2").exists();
            sb.append(", -1x=" + zExists3);
            sb.append(", -2x=" + zExists4);
        } catch (Throwable unused2) {
            sb.append(", dash fail, ");
        }
        try {
            String str4 = context.getApplicationInfo().nativeLibraryDir;
            boolean zExists5 = new File(str4).exists();
            boolean zExists6 = new File(str4 + "/lib" + str + ".so").exists();
            sb.append(", nativeLib: " + str4);
            sb.append(", dirx=" + zExists5);
            sb.append(", libx=" + zExists6);
        } catch (Throwable unused3) {
            sb.append(", nativeLib fail.");
        }
        return sb.toString();
    }

    private static boolean attemptLoad(String str) {
        try {
            System.load(str);
            return true;
        } catch (Throwable th) {
            Log.wtf(LOGTAG, "Couldn't load " + str + ": " + th);
            return false;
        }
    }

    private static Throwable doLoadLibraryExpected(Context context, String str) {
        try {
            System.loadLibrary(str);
            return null;
        } catch (Throwable th) {
            Log.wtf(LOGTAG, "Couldn't load " + str + ". Trying native library dir.");
            String str2 = context.getApplicationInfo().nativeLibraryDir + "/lib" + str + ".so";
            if (new File(str2).exists()) {
                if (attemptLoad(str2)) {
                    return null;
                }
                Log.wtf(LOGTAG, "Library exists but couldn't load!");
            } else {
                Log.wtf(LOGTAG, "Library doesn't exist when it should.");
            }
            return th;
        }
    }

    public static void doLoadLibrary(Context context, String str) {
        Throwable thDoLoadLibraryExpected = doLoadLibraryExpected(context, str);
        if (thDoLoadLibraryExpected == null) {
            return;
        }
        if (context.getApplicationInfo().nativeLibraryDir.contains("mismatched_uid")) {
            throw new RuntimeException("Fatal: mismatched UID: cannot load.");
        }
        if (attemptLoad(context.getApplicationInfo().dataDir + "/lib/lib" + str + ".so")) {
            return;
        }
        String packageName = context.getPackageName();
        if (attemptLoad("/data/app-lib/" + packageName + "/lib" + str + ".so") || attemptLoad("/data/data/" + packageName + "/lib/lib" + str + ".so")) {
            return;
        }
        String str2 = context.getFilesDir() + "/lib";
        String str3 = str2 + "/lib" + str + ".so";
        if (new File(str3).exists()) {
            if (attemptLoad(str3)) {
                return;
            }
        } else if (extractLibrary(context, str, str2) && attemptLoad(str3)) {
            return;
        }
        String loadDiagnostics = getLoadDiagnostics(context, str);
        Log.e(LOGTAG, "Load diagnostics: " + loadDiagnostics);
        throw new RuntimeException(loadDiagnostics, thDoLoadLibraryExpected);
    }

    public static synchronized void loadMozGlue(Context context) {
        if (sMozGlueLoaded) {
            return;
        }
        doLoadLibrary(context, "mozglue");
        sMozGlueLoaded = true;
    }

    public static synchronized void loadGeckoLibs(Context context) {
        loadLibsSetupLocked(context);
        loadGeckoLibsNative();
    }

    public static class AbortException extends Exception {
        public AbortException(String str) {
            super(str);
        }
    }

    public static void abort(String str) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = threadCurrentThread.getUncaughtExceptionHandler();
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(threadCurrentThread, new AbortException(str));
        }
    }
}
