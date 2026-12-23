package com.tianshaokai.mathkeyboard.utils;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.util.Log;
import com.mohen.practice.cfg.PracticeHelper;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import org.mozilla.thirdparty.com.google.android.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes2.dex */
public class FileUtil {
    public static final String AUDIO = "audio";
    public static final String PICTURE = "picture";
    private static final String TAG = "FileUtil";
    public static final String VIDEO = "video";

    public static void createDir(String path) {
        if (path == null || path.isEmpty()) {
            Log.e("wdedu", "文件夹地址错误：" + path);
            return;
        }
        File file = new File(path);
        if (file.exists()) {
            return;
        }
        Log.d("createDir", "--->目录：" + path + " 创建结果：" + file.mkdirs());
    }

    public static File createFile(String filePath) {
        if (filePath == null || filePath.isEmpty()) {
            Log.e("wdedu", "文件地址错误：" + filePath);
            return null;
        }
        File file = new File(filePath);
        if (file.exists()) {
            return file;
        }
        try {
            file.createNewFile();
            return file;
        } catch (Exception unused) {
            return null;
        }
    }

    public static Boolean isAvailable(String filePath) {
        if (filePath == null || filePath.isEmpty()) {
            Log.e("wdedu", "文件地址为空");
            return false;
        }
        if (new File(filePath).exists()) {
            return true;
        }
        Log.e("wdedu", "文件地址不正确：" + filePath);
        return false;
    }

    public static String getContextFileDir(Context context) {
        if (context == null) {
            Log.e("wdedu", "context值未空");
            return null;
        }
        return context.getFilesDir().getAbsolutePath();
    }

    public static File getSDRootDirectory() {
        if (Environment.getExternalStorageState().equals("mounted")) {
            return Environment.getExternalStorageDirectory();
        }
        return null;
    }

    public static String readFile(File file) {
        return readFile(file, -1);
    }

    public static String readFile(File file, int readLength) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            int iAvailable = fileInputStream.available();
            if (readLength == -1 || iAvailable <= readLength) {
                readLength = iAvailable;
            }
            byte[] bArr = new byte[readLength];
            fileInputStream.read(bArr, 0, readLength);
            return new String(bArr, "UTF-8");
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static FilenameFilter getFileExtensionFilter(final String extension) {
        return new FilenameFilter() { // from class: com.tianshaokai.mathkeyboard.utils.FileUtil.1
            @Override // java.io.FilenameFilter
            public boolean accept(File file, String name) {
                return name.toLowerCase().endsWith(extension);
            }
        };
    }

    public static String getFileExtension(String filePath) {
        return (filePath == null || filePath.isEmpty()) ? "" : filePath.substring(filePath.lastIndexOf(LatexConstant.DECIMAL_POINT) + 1);
    }

    public static String getFilePath(final Context context, final Uri uri) {
        Uri uri2 = null;
        if ((Build.VERSION.SDK_INT >= 19) && DocumentsContract.isDocumentUri(context, uri)) {
            if (isExternalStorageDocument(uri)) {
                String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(LatexConstant.Colon);
                if ("primary".equalsIgnoreCase(strArrSplit[0])) {
                    return Environment.getExternalStorageDirectory() + "/" + strArrSplit[1];
                }
            } else {
                if (isDownloadsDocument(uri)) {
                    return getDataColumn(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(DocumentsContract.getDocumentId(uri)).longValue()), null, null);
                }
                if (isMediaDocument(uri)) {
                    String[] strArrSplit2 = DocumentsContract.getDocumentId(uri).split(LatexConstant.Colon);
                    String str = strArrSplit2[0];
                    if (TtmlNode.TAG_IMAGE.equals(str)) {
                        uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    } else if ("video".equals(str)) {
                        uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    } else if ("audio".equals(str)) {
                        uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                    }
                    return getDataColumn(context, uri2, "_id=?", new String[]{strArrSplit2[1]});
                }
            }
        } else {
            if ("content".equalsIgnoreCase(uri.getScheme())) {
                return getDataColumn(context, uri, null, null);
            }
            if ("file".equalsIgnoreCase(uri.getScheme())) {
                return uri.getPath();
            }
        }
        return null;
    }

    public static String getDataColumn(Context context, Uri uri, String selection, String[] selectionArgs) throws Throwable {
        Cursor cursor = null;
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, selection, selectionArgs, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return string;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean isExternalStorageDocument(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    public static boolean isDownloadsDocument(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    public static boolean isMediaDocument(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    public static String createMediaFilePath(String packagePath, String type) {
        File file = new File(packagePath);
        if (!file.exists()) {
            file.mkdirs();
        }
        String str = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String str2 = packagePath + File.separator;
        type.hashCode();
        switch (type) {
            case "picture":
                return str2 + "IMG_" + str + PracticeHelper.FORMAT_ANSWER_INPUT;
            case "audio":
                return str2 + "AUDIO_" + str + ".amr";
            case "video":
                return str2 + "VIDEO_" + str + ".mp4";
            default:
                return str2;
        }
    }

    public static String saveImageToPackagePath(Context context, Bitmap bitmap) {
        FileOutputStream fileOutputStream;
        String strCreateMediaFilePath = createMediaFilePath(getPackageDCIMPath(context), PICTURE);
        try {
            fileOutputStream = new FileOutputStream(strCreateMediaFilePath);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            fileOutputStream = null;
        }
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
        return strCreateMediaFilePath;
    }

    public static String saveImageToPackagePath(Context context, Uri uri) {
        Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
        int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_data");
        if (!cursorQuery.moveToFirst()) {
            return "";
        }
        String string = cursorQuery.getString(columnIndexOrThrow);
        Log.e(TAG, string);
        return string;
    }

    public static String getPackageDCIMPath(Context context) {
        if (context == null) {
            return "";
        }
        File externalFilesDir = context.getApplicationContext().getExternalFilesDir(Environment.DIRECTORY_DCIM);
        if (externalFilesDir == null) {
            return getStorageDCIMPath();
        }
        return externalFilesDir.getAbsolutePath();
    }

    public static String getPackageAudioPath(Context context) {
        if (context == null) {
            return "";
        }
        File externalFilesDir = context.getApplicationContext().getExternalFilesDir(Environment.DIRECTORY_MUSIC);
        if (externalFilesDir == null) {
            return getStorageAudioPath();
        }
        return externalFilesDir.getAbsolutePath();
    }

    public static String getPackageMoviePath(Context context) {
        if (context == null) {
            return "";
        }
        File externalFilesDir = context.getApplicationContext().getExternalFilesDir(Environment.DIRECTORY_MOVIES);
        if (externalFilesDir == null) {
            return getStorageMoviePath();
        }
        return externalFilesDir.getAbsolutePath();
    }

    public static String getPackageDocumentPath(Context context) {
        if (context == null) {
            return "";
        }
        if (Build.VERSION.SDK_INT >= 19) {
            File externalFilesDir = context.getApplicationContext().getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS);
            if (externalFilesDir == null) {
                return getStorageDownloadPath();
            }
            return externalFilesDir.getAbsolutePath();
        }
        return getStorageDownloadPath();
    }

    public static String getPackageDownloadPath(Context context) {
        if (context == null) {
            return "";
        }
        File externalFilesDir = context.getApplicationContext().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
        if (externalFilesDir == null) {
            return getStorageDownloadPath();
        }
        return externalFilesDir.getAbsolutePath();
    }

    public static String getPackageCrashPath(Context context) {
        if (context == null) {
            return "";
        }
        File externalFilesDir = context.getApplicationContext().getExternalFilesDir("Crash");
        if (externalFilesDir == null) {
            return getStorageDownloadPath();
        }
        return externalFilesDir.getAbsolutePath();
    }

    public static String getStorageDCIMPath() {
        return Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath();
    }

    public static String getStorageAudioPath() {
        return Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC).getAbsolutePath();
    }

    public static String getStorageMoviePath() {
        return Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC).getAbsolutePath();
    }

    public static String getStorageDocumentPath() {
        if (Build.VERSION.SDK_INT >= 19) {
            return Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getAbsolutePath();
        }
        return Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath();
    }

    public static String getStorageDownloadPath() {
        return Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath();
    }

    public static String getExternalPackagePath(Context context) {
        if (context == null) {
            return "";
        }
        return Environment.getExternalStorageDirectory().getAbsolutePath() + "/Android/data/" + context.getPackageName();
    }

    public static void clearCache(Context context) {
        try {
            delAllFile(Environment.getExternalStorageDirectory() + "/Android/data/" + context.getPackageName());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean delAllFile(String path) throws Exception {
        File file;
        File file2 = new File(path);
        if (!file2.exists() || !file2.isDirectory()) {
            return false;
        }
        String[] list = file2.list();
        boolean z = false;
        for (int i = 0; i < list.length; i++) {
            if (path.endsWith(File.separator)) {
                file = new File(path + list[i]);
            } else {
                file = new File(path + File.separator + list[i]);
            }
            if (file.isFile()) {
                file.delete();
            }
            if (file.isDirectory()) {
                delAllFile(path + "/" + list[i]);
                delFolder(path + "/" + list[i]);
                z = true;
            }
        }
        return z;
    }

    public static void delFolder(String folderPath) throws Exception {
        delAllFile(folderPath);
        new File(folderPath.toString()).delete();
    }

    public static boolean moveFile(String srcFileName, String destDirName) {
        File file = new File(srcFileName);
        if (!file.exists() || !file.isFile()) {
            return false;
        }
        File file2 = new File(destDirName);
        if (!file2.exists()) {
            try {
                file2.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return file.renameTo(new File(destDirName));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public static File getFile(byte[] bArr, String str, String str2) throws Throwable {
        File file;
        BufferedOutputStream bufferedOutputStream = null;
        try {
            try {
                try {
                    try {
                        File file2 = new File((String) str);
                        if (!file2.exists() && file2.isDirectory()) {
                            file2.mkdirs();
                        }
                        file = new File(((String) str) + File.separator + str2);
                        try {
                            str = new FileOutputStream(file);
                            try {
                                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(str);
                                try {
                                    bufferedOutputStream2.write(bArr);
                                    try {
                                        bufferedOutputStream2.close();
                                    } catch (IOException e) {
                                        e.printStackTrace();
                                    }
                                    str.close();
                                    str = str;
                                } catch (Exception e2) {
                                    e = e2;
                                    bufferedOutputStream = bufferedOutputStream2;
                                    e.printStackTrace();
                                    if (bufferedOutputStream != null) {
                                        try {
                                            bufferedOutputStream.close();
                                        } catch (IOException e3) {
                                            e3.printStackTrace();
                                        }
                                    }
                                    if (str != 0) {
                                        str.close();
                                        str = str;
                                    }
                                    return file;
                                } catch (Throwable th) {
                                    th = th;
                                    bufferedOutputStream = bufferedOutputStream2;
                                    if (bufferedOutputStream != null) {
                                        try {
                                            bufferedOutputStream.close();
                                        } catch (IOException e4) {
                                            e4.printStackTrace();
                                        }
                                    }
                                    if (str != 0) {
                                        try {
                                            str.close();
                                            throw th;
                                        } catch (IOException e5) {
                                            e5.printStackTrace();
                                            throw th;
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Exception e6) {
                                e = e6;
                            }
                        } catch (Exception e7) {
                            e = e7;
                            str = 0;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        str = 0;
                    }
                } catch (Exception e8) {
                    e = e8;
                    str = 0;
                    file = null;
                }
            } catch (IOException e9) {
                e9.printStackTrace();
            }
            return file;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static int getMaxWriteItem(String md5) {
        File[] fileArrListFiles = new File("/sdcard/mohen/practice/").listFiles();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (File file : fileArrListFiles) {
            if (file.getName().contains(LatexUtil.getMd5()) && file.getName().contains("_") && !file.getName().endsWith(PracticeHelper.FORMAT_ANSWER_LOCUS)) {
                arrayList.add(file);
            }
        }
        if (arrayList.size() == 0) {
            return 0;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int i2 = Integer.parseInt(((File) it.next()).getName().split("_")[1]);
            if (i2 > i) {
                i = i2;
            }
        }
        return i;
    }
}
