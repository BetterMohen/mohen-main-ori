package com.mohen.practice.utils;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Debug;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import com.mohen.practice.cfg.PracticeHelper;
import com.mohen.practice.entity.ChooseFileEntity;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FileUtil {
    public static final byte _FILE_ONE = 1;
    public static final byte _FILE_TWO = 2;

    public static byte[] getBytesFromFile(String path) {
        File file = new File(path);
        if (!file.exists()) {
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
            byte[] bArr = new byte[1024];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i != -1) {
                    byteArrayOutputStream.write(bArr, 0, i);
                } else {
                    fileInputStream.close();
                    byteArrayOutputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] getBytesFromFile(File file) {
        if (!file.exists()) {
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
            byte[] bArr = new byte[1024];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i != -1) {
                    byteArrayOutputStream.write(bArr, 0, i);
                } else {
                    fileInputStream.close();
                    byteArrayOutputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void saveByteToFile(byte[] buffer, String path) {
        try {
            File file = new File(path);
            if (file.exists()) {
                file.delete();
            }
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(path);
            fileOutputStream.write(buffer);
            fileOutputStream.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public static void saveByteToFile(List<Byte> data, String path) {
        try {
            File file = new File(path);
            if (file.exists()) {
                file.delete();
                file.createNewFile();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(path);
            byte[] bArr = new byte[data.size()];
            for (int i = 0; i < data.size(); i++) {
                bArr[i] = data.get(i).byteValue();
            }
            fileOutputStream.write(bArr);
            fileOutputStream.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    private static boolean checkEndByteRight(byte[] endArray) {
        for (byte b : endArray) {
            if (b != -1) {
                return false;
            }
        }
        return true;
    }

    public static void transferFile(String fromFile, String toFile) {
        copy(fromFile, toFile);
        File file = new File(fromFile);
        if (file.exists()) {
            file.delete();
        }
    }

    public static int copy(String fromFile, String toFile) {
        if (new File(fromFile).exists()) {
            return CopySdcardFile(fromFile, toFile);
        }
        return -1;
    }

    public static int CopySdcardFile(String fromFile, String toFile) {
        try {
            FileInputStream fileInputStream = new FileInputStream(fromFile);
            FileOutputStream fileOutputStream = new FileOutputStream(toFile);
            byte[] bArr = new byte[1024];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i > 0) {
                    fileOutputStream.write(bArr, 0, i);
                } else {
                    fileInputStream.close();
                    fileOutputStream.close();
                    return 0;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public static boolean createDumpFile(Context context) {
        String str = new SimpleDateFormat("yyyy-MM-dd_HH.mm.ssss").format(new Date(System.currentTimeMillis()));
        boolean z = false;
        if ("mounted".equals(Environment.getExternalStorageState())) {
            File file = new File(Environment.getExternalStorageDirectory().getPath() + "/dump.gc/");
            if (!file.exists()) {
                file.mkdirs();
            }
            String absolutePath = file.getAbsolutePath();
            if (!absolutePath.endsWith("/")) {
                absolutePath = absolutePath + "/";
            }
            try {
                Debug.dumpHprofData(absolutePath + str + ".hprof");
                z = true;
                Log.d("ANDROID_LAB", "create dumpfile done!");
                return true;
            } catch (IOException e) {
                e.printStackTrace();
                return z;
            }
        }
        Log.d("ANDROID_LAB", "nosdcard!");
        return false;
    }

    public static void writeLogToFile(String fileName, String write_str) throws Throwable {
        File file = new File(fileName);
        if (!file.exists()) {
            file.createNewFile();
        }
        BufferedWriter bufferedWriter = null;
        try {
            try {
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileName, true)));
                try {
                    bufferedWriter2.write(write_str);
                    bufferedWriter2.close();
                } catch (Exception e) {
                    e = e;
                    bufferedWriter = bufferedWriter2;
                    e.printStackTrace();
                    bufferedWriter.close();
                } catch (Throwable th) {
                    th = th;
                    bufferedWriter = bufferedWriter2;
                    try {
                        bufferedWriter.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (IOException e4) {
            e4.printStackTrace();
        }
    }

    public static String ReadTxtFile(String strFilePath) {
        ArrayList arrayList = new ArrayList();
        File file = new File(strFilePath);
        if (file.isDirectory()) {
            Log.d("TestFile", "The File doesn't not exist.");
        } else {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    arrayList.add(line + org.apache.commons.lang3.StringUtils.LF);
                }
                fileInputStream.close();
            } catch (FileNotFoundException unused) {
                Log.d("TestFile", "The File doesn't not exist.");
            } catch (IOException e) {
                Log.d("TestFile", e.getMessage());
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arrayList.size(); i++) {
            sb.append((String) arrayList.get(i));
        }
        return sb.toString();
    }

    public static String readSaveNumber(String file) {
        String strTrim = "";
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[1024];
            StringBuilder sb = new StringBuilder("");
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i > 0) {
                    sb.append(new String(bArr, 0, i));
                } else {
                    strTrim = sb.toString().trim();
                    fileInputStream.close();
                    return strTrim;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return strTrim;
        }
    }

    public static ChooseFileEntity getChooseFileInfo(Uri uri, Context mContext) {
        File file;
        ChooseFileEntity chooseFileEntity = new ChooseFileEntity();
        try {
            String scheme = uri.getScheme();
            if (scheme.equals("content")) {
                String[] strArr = {"_size", "_display_name", "_data"};
                Cursor cursorQuery = mContext.getContentResolver().query(uri, strArr, null, null, null);
                if (cursorQuery != null) {
                    cursorQuery.moveToFirst();
                    long j = Long.parseLong(cursorQuery.getString(cursorQuery.getColumnIndex(strArr[0])));
                    String string = cursorQuery.getString(cursorQuery.getColumnIndex(strArr[1]));
                    String string2 = cursorQuery.getString(cursorQuery.getColumnIndex(strArr[2]));
                    if (!TextUtils.isEmpty(string2)) {
                        file = new File(string2);
                    } else {
                        file = new File(getPathFromInputStreamUri(mContext, uri, string));
                    }
                    chooseFileEntity.setFile(file);
                    chooseFileEntity.setName(string);
                    chooseFileEntity.setSize(j);
                }
            } else if (scheme.equals("file")) {
                File file2 = new File(uri.getPath());
                if (file2.exists()) {
                    long jAvailable = new FileInputStream(file2).available();
                    String strSubstring = uri.getPath().substring(uri.getPath().lastIndexOf("/"), uri.getPath().length());
                    chooseFileEntity.setFile(file2);
                    chooseFileEntity.setName(strSubstring);
                    chooseFileEntity.setSize(jAvailable);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return chooseFileEntity;
    }

    /* JADX INFO: Removed unreachable split cross block B:33:0x003e */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static String getPathFromInputStreamUri(Context context, Uri uri, String str) throws Throwable {
        InputStream inputStreamOpenInputStream;
        String path = null;
        path = null;
        path = null;
        InputStream r1 = null;
        path = null;
        try {
            try {
                if (uri.getAuthority() != null) {
                    try {
                        inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                        try {
                            path = createTemporalFileFrom(context, inputStreamOpenInputStream, str).getPath();
                            uri = inputStreamOpenInputStream;
                            if (inputStreamOpenInputStream != null) {
                                inputStreamOpenInputStream.close();
                                uri = inputStreamOpenInputStream;
                            }
                        } catch (Exception e) {
                            e = e;
                            e.printStackTrace();
                            uri = inputStreamOpenInputStream;
                            if (inputStreamOpenInputStream != null) {
                                inputStreamOpenInputStream.close();
                                uri = inputStreamOpenInputStream;
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        inputStreamOpenInputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        if (r1 != null) {
                            try {
                                r1.close();
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                r1 = uri;
            }
        } catch (Exception e4) {
            e4.printStackTrace();
            uri = uri;
        }
        return path;
    }

    private static File createTemporalFileFrom(Context context, InputStream inputStream, String fileName) throws IOException {
        if (inputStream == null) {
            return null;
        }
        byte[] bArr = new byte[8192];
        File file = new File(PracticeHelper.MOHEN, fileName);
        if (file.exists()) {
            file.delete();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        while (true) {
            int i = inputStream.read(bArr);
            if (i != -1) {
                fileOutputStream.write(bArr, 0, i);
            } else {
                fileOutputStream.flush();
                try {
                    fileOutputStream.close();
                    return file;
                } catch (IOException e) {
                    e.printStackTrace();
                    return file;
                }
            }
        }
    }

    public static long getFileSize(String file) {
        try {
            return new FileInputStream(file).available();
        } catch (IOException e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public static void renameFile(String oldPath, String newPath) {
        File file = new File(newPath);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        if (copy(oldPath, newPath) == 0) {
            new File(oldPath).delete();
        }
    }
}
