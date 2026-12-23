package org.mozilla.gecko;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import com.itextpdf.text.pdf.PdfBoolean;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.geckoview.BuildConfig;
import org.mozilla.geckoview.GeckoRuntime;

/* JADX INFO: loaded from: classes3.dex */
public class CrashHandler implements Thread.UncaughtExceptionHandler {
    private static final String DEFAULT_SERVER_URL = "https://crash-reports.mozilla.com/submit?id=%1$s&version=%2$s&buildid=%3$s";
    private static final String LOGTAG = "GeckoCrashHandler";
    private static final Thread MAIN_THREAD = Thread.currentThread();
    protected final Context appContext;
    protected boolean crashing;
    protected final Class<? extends Service> handlerService;
    protected final Thread handlerThread;
    protected final Thread.UncaughtExceptionHandler systemUncaughtHandler;
    protected boolean unregistered;

    protected byte[] getCrashDump(Thread thread, Throwable th) {
        return new byte[0];
    }

    public static Throwable getRootException(Throwable th) {
        Throwable th2 = th;
        while (th != null) {
            th2 = th;
            th = th.getCause();
        }
        return th2;
    }

    public static String getExceptionStackTrace(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        return stringWriter.toString();
    }

    public static void terminateProcess() {
        Process.killProcess(Process.myPid());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CrashHandler(Class<? extends Service> cls) {
        this((Context) null, cls);
    }

    public CrashHandler(Context context, Class<? extends Service> cls) {
        this.appContext = context;
        this.handlerThread = null;
        this.handlerService = cls;
        this.systemUncaughtHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    public CrashHandler(Thread thread, Class<? extends Service> cls) {
        this(thread, null, cls);
    }

    public CrashHandler(Thread thread, Context context, Class<? extends Service> cls) {
        this.appContext = context;
        this.handlerThread = thread;
        this.handlerService = cls;
        this.systemUncaughtHandler = thread.getUncaughtExceptionHandler();
        thread.setUncaughtExceptionHandler(this);
    }

    public void unregister() {
        this.unregistered = true;
        Thread thread = this.handlerThread;
        if (thread != null) {
            if (thread.getUncaughtExceptionHandler() == this) {
                this.handlerThread.setUncaughtExceptionHandler(this.systemUncaughtHandler);
            }
        } else if (Thread.getDefaultUncaughtExceptionHandler() == this) {
            Thread.setDefaultUncaughtExceptionHandler(this.systemUncaughtHandler);
        }
    }

    public static void logException(Thread thread, Throwable th) {
        try {
            Log.e(LOGTAG, ">>> REPORTING UNCAUGHT EXCEPTION FROM THREAD " + thread.getId() + " (\"" + thread.getName() + "\")", th);
            Thread thread2 = MAIN_THREAD;
            if (thread2 != thread) {
                Log.e(LOGTAG, "Main thread (" + thread2.getId() + ") stack:");
                for (StackTraceElement stackTraceElement : thread2.getStackTrace()) {
                    Log.e(LOGTAG, "    " + stackTraceElement.toString());
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static long getCrashTime() {
        return System.currentTimeMillis() / 1000;
    }

    private static long getStartupTime() {
        long jLastModified = new File("/proc/self/cmdline").lastModified();
        if (jLastModified == 0) {
            return getCrashTime();
        }
        return jLastModified / 1000;
    }

    private static String getJavaPackageName() {
        return CrashHandler.class.getPackage().getName();
    }

    private static String getProcessName() {
        try {
            FileReader fileReader = new FileReader("/proc/self/cmdline");
            int i = 64;
            char[] cArr = new char[64];
            try {
                if (fileReader.read(cArr) <= 0) {
                    return null;
                }
                int iIndexOf = Arrays.asList(cArr).indexOf((char) 0);
                if (iIndexOf >= 0) {
                    i = iIndexOf;
                }
                return new String(cArr, 0, i).trim();
            } finally {
                fileReader.close();
            }
        } catch (IOException unused) {
            return null;
        }
    }

    protected String getAppPackageName() {
        Context appContext = getAppContext();
        if (appContext != null) {
            return appContext.getPackageName();
        }
        String processName = getProcessName();
        return processName != null ? processName : getJavaPackageName();
    }

    protected Context getAppContext() {
        return this.appContext;
    }

    protected Bundle getCrashExtras(Thread thread, Throwable th) {
        Context appContext = getAppContext();
        Bundle bundle = new Bundle();
        String appPackageName = getAppPackageName();
        bundle.putLong("CrashTime", getCrashTime());
        bundle.putLong("StartupTime", getStartupTime());
        bundle.putString("Android_ProcessName", getProcessName());
        bundle.putString("Android_PackageName", appPackageName);
        String appNotes = GeckoAppShell.getAppNotes();
        if (appNotes != null) {
            bundle.putString("Notes", appNotes);
        }
        if (appContext != null) {
            try {
                PackageInfo packageInfo = appContext.getPackageManager().getPackageInfo(appPackageName, 0);
                bundle.putString("Version", packageInfo.versionName);
                bundle.putInt("BuildID", packageInfo.versionCode);
                bundle.putLong("InstallTime", packageInfo.lastUpdateTime / 1000);
            } catch (PackageManager.NameNotFoundException e) {
                Log.i(LOGTAG, "Error getting package info", e);
            }
        }
        bundle.putString("JavaStackTrace", getExceptionStackTrace(th));
        return bundle;
    }

    protected static String normalizeUrlString(String str) {
        return str == null ? "" : Uri.encode(str);
    }

    protected String getServerUrl(Bundle bundle) {
        return String.format(DEFAULT_SERVER_URL, normalizeUrlString(bundle.getString("ProductID")), normalizeUrlString(bundle.getString("Version")), normalizeUrlString(bundle.getString("BuildID")));
    }

    protected boolean launchCrashReporter(String str, String str2) {
        ProcessBuilder processBuilder;
        try {
            Context appContext = getAppContext();
            if (this.handlerService == null) {
                Log.w(LOGTAG, "No crash handler service defined, unable to report crash");
                return false;
            }
            if (appContext != null) {
                Intent intent = new Intent(GeckoRuntime.ACTION_CRASHED);
                intent.putExtra(GeckoRuntime.EXTRA_MINIDUMP_PATH, str);
                intent.putExtra(GeckoRuntime.EXTRA_EXTRAS_PATH, str2);
                intent.putExtra(GeckoRuntime.EXTRA_CRASH_FATAL, true);
                intent.setClass(appContext, this.handlerService);
                if (Build.VERSION.SDK_INT >= 26) {
                    appContext.startForegroundService(intent);
                } else {
                    appContext.startService(intent);
                }
                return true;
            }
            int i = Build.VERSION.SDK_INT;
            if (i < 17) {
                processBuilder = new ProcessBuilder("/system/bin/am", "startservice", "-a", GeckoRuntime.ACTION_CRASHED, "-n", getAppPackageName() + '/' + this.handlerService.getName(), "--es", GeckoRuntime.EXTRA_MINIDUMP_PATH, str, "--es", GeckoRuntime.EXTRA_EXTRAS_PATH, str2, "--ez", GeckoRuntime.EXTRA_CRASH_FATAL, PdfBoolean.TRUE);
            } else {
                processBuilder = new ProcessBuilder("/system/bin/am", i >= 26 ? "start-foreground-service" : "startservice", "--user", "-3", "-a", GeckoRuntime.ACTION_CRASHED, "-n", getAppPackageName() + '/' + this.handlerService.getName(), "--es", GeckoRuntime.EXTRA_MINIDUMP_PATH, str, "--es", GeckoRuntime.EXTRA_EXTRAS_PATH, str2, "--ez", GeckoRuntime.EXTRA_CRASH_FATAL, PdfBoolean.TRUE);
            }
            processBuilder.start().waitFor();
            return true;
        } catch (IOException e) {
            Log.e(LOGTAG, "Error launching crash reporter", e);
            return false;
        } catch (InterruptedException e2) {
            Log.i(LOGTAG, "Interrupted while waiting to launch crash reporter", e2);
        }
    }

    protected boolean reportException(Thread thread, Throwable th) {
        File file;
        Context appContext = getAppContext();
        String string = UUID.randomUUID().toString();
        if (appContext != null) {
            file = appContext.getCacheDir();
        } else {
            file = new File("/data/data/" + getAppPackageName() + "/cache");
        }
        file.mkdirs();
        if (!file.exists()) {
            return false;
        }
        File file2 = new File(file, string + ".dmp");
        File file3 = new File(file, string + ".extra");
        try {
            byte[] crashDump = getCrashDump(thread, th);
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                fileOutputStream.write(crashDump);
                fileOutputStream.close();
                try {
                    Bundle crashExtras = getCrashExtras(thread, th);
                    crashExtras.putString("ServerURL", getServerUrl(crashExtras));
                    JSONObject jSONObject = new JSONObject();
                    for (String str : crashExtras.keySet()) {
                        jSONObject.put(str, crashExtras.get(str));
                    }
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file3));
                    try {
                        bufferedWriter.write(jSONObject.toString());
                        return launchCrashReporter(file2.getAbsolutePath(), file3.getAbsolutePath());
                    } finally {
                        bufferedWriter.close();
                    }
                } catch (IOException | JSONException e) {
                    Log.e(LOGTAG, "Error writing extra file", e);
                    return false;
                }
            } catch (Throwable th2) {
                fileOutputStream.close();
                throw th2;
            }
        } catch (IOException e2) {
            Log.e(LOGTAG, "Error writing minidump file", e2);
            return false;
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        if (this.crashing) {
            return;
        }
        if (thread == null) {
            thread = Thread.currentThread();
        }
        try {
            if (!this.unregistered) {
                this.crashing = true;
                th = getRootException(th);
                logException(thread, th);
                if (reportException(thread, th)) {
                    return;
                }
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.systemUncaughtHandler;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        } finally {
            terminateProcess();
        }
    }

    public static CrashHandler createDefaultCrashHandler(Context context) {
        return new CrashHandler(context, null) { // from class: org.mozilla.gecko.CrashHandler.1
            @Override // org.mozilla.gecko.CrashHandler
            protected Bundle getCrashExtras(Thread thread, Throwable th) {
                Bundle crashExtras = super.getCrashExtras(thread, th);
                crashExtras.putString("ProductName", BuildConfig.MOZ_APP_BASENAME);
                crashExtras.putString("ProductID", BuildConfig.MOZ_APP_ID);
                crashExtras.putString("Version", "92.0.1");
                crashExtras.putString("BuildID", BuildConfig.MOZ_APP_BUILDID);
                crashExtras.putString("Vendor", BuildConfig.MOZ_APP_VENDOR);
                crashExtras.putString("ReleaseChannel", "release");
                return crashExtras;
            }

            @Override // org.mozilla.gecko.CrashHandler
            public boolean reportException(Thread thread, Throwable th) {
                return super.reportException(thread, th);
            }
        };
    }
}
