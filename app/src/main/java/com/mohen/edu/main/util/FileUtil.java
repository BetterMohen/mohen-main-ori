package com.mohen.edu.main.util;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Debug;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Log;
import android.widget.Toast;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.R;
import com.mohen.edu.main.composition.CompositionFrameLayout;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.database.entity.NoteContentParser;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.RandomAccessFile;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.jvm.internal.ByteCompanionObject;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes2.dex */
public class FileUtil {
    public static final byte _FILE_ONE = 1;
    public static final byte _FILE_TWO = 2;

    public static byte[] getBytesFromFile(String str) {
        File file = new File(str);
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

    public static void saveByteToFile(final byte[] bArr, final String str) {
        new Thread(new Runnable() { // from class: com.mohen.edu.main.util.FileUtil.1
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                if (bArr == null) {
                    return;
                }
                FileOutputStream fileOutputStream = null;
                try {
                    try {
                        try {
                            File file = new File(str);
                            if (file.exists()) {
                                file.delete();
                                file.createNewFile();
                            }
                            FileOutputStream fileOutputStream2 = new FileOutputStream(str);
                            try {
                                fileOutputStream2.write(bArr);
                                fileOutputStream2.close();
                            } catch (FileNotFoundException e) {
                                e = e;
                                fileOutputStream = fileOutputStream2;
                                e.printStackTrace();
                                if (fileOutputStream == null) {
                                } else {
                                    fileOutputStream.close();
                                }
                            } catch (IOException e2) {
                                e = e2;
                                fileOutputStream = fileOutputStream2;
                                e.printStackTrace();
                                if (fileOutputStream == null) {
                                } else {
                                    fileOutputStream.close();
                                }
                            } catch (Throwable th) {
                                th = th;
                                fileOutputStream = fileOutputStream2;
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (IOException e3) {
                                        e3.printStackTrace();
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (FileNotFoundException e4) {
                        e = e4;
                    } catch (IOException e5) {
                        e = e5;
                    }
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
            }
        }).start();
    }

    public static void saveByteToFile(List<Byte> list, String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
                file.createNewFile();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            byte[] bArr = new byte[list.size()];
            for (int i = 0; i < list.size(); i++) {
                bArr[i] = list.get(i).byteValue();
            }
            fileOutputStream.write(bArr);
            fileOutputStream.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public static File SpliceFile(byte b, int i, String str, File... fileArr) throws Exception {
        File file;
        File file2 = new File(NoteContentParser.getNoteSpliceName(str, i));
        if (file2.exists()) {
            file2.delete();
        }
        file2.createNewFile();
        byte[] bArr = new byte[5];
        File file3 = null;
        if (b == 1) {
            bArr[0] = 1;
            bArr[1] = 0;
            bArr[2] = 0;
            bArr[3] = 0;
            bArr[4] = 0;
            file = null;
            file3 = fileArr[0];
        } else if (b == 2) {
            bArr[0] = 2;
            file3 = fileArr[0];
            file = fileArr[1];
            long length = file3.length();
            long length2 = file.length();
            Log.d("johnson", "first file length is " + length);
            Log.d("johnson", "second file length is " + length2);
            if (length > 268435456) {
                throw new Exception("file too large, can not execute next");
            }
            bArr[1] = (byte) (length / PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE);
            bArr[2] = (byte) ((length % PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE) / 16384);
            bArr[3] = (byte) ((length % 16384) / 128);
            bArr[4] = (byte) (length % 128);
            Log.d("johnson", "byte1 = " + ((int) bArr[1]) + ",byte2 = " + ((int) bArr[2]) + ",byte3 = " + ((int) bArr[3]) + ",byte4 = " + ((int) bArr[4]));
        } else {
            file = null;
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        fileOutputStream.write(bArr);
        fileOutputStream.write(getBytesFromFile(file3));
        if (b == 2) {
            fileOutputStream.write(getBytesFromFile(file));
        }
        fileOutputStream.close();
        Log.d("johnson", "splice end file length is " + file2.length());
        return file2;
    }

    public static void sperateFile(int i, String str, File file) throws Exception {
        byte[] bytesFromFile = getBytesFromFile(file);
        if (bytesFromFile[0] == 2) {
            File file2 = new File(NoteContentParser.getNoteBackgroundName(str, i));
            File file3 = new File(NoteContentParser.getNoteLocusName(str, i));
            if (!file2.exists()) {
                file2.createNewFile();
            }
            if (!file3.exists()) {
                file3.createNewFile();
            }
            long j = (bytesFromFile[1] * 2097152) + (bytesFromFile[2] * 16384) + (bytesFromFile[3] * ByteCompanionObject.MIN_VALUE) + bytesFromFile[4];
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
            randomAccessFile.seek(5L);
            writeFile(randomAccessFile, randomAccessFile2, j, 5L, bytesFromFile);
            long length = (file.length() - j) - 5;
            Log.d("johnson", "file length is " + file.length() + ",locus length is " + length);
            RandomAccessFile randomAccessFile3 = new RandomAccessFile(file, "rw");
            RandomAccessFile randomAccessFile4 = new RandomAccessFile(file3, "rw");
            long j2 = j + 5;
            randomAccessFile3.seek(j2);
            writeFile(randomAccessFile3, randomAccessFile4, length, j2, bytesFromFile);
        }
    }

    private static void writeFile(RandomAccessFile randomAccessFile, RandomAccessFile randomAccessFile2, long j, long j2, byte[] bArr) {
        long j3;
        long j4;
        byte[] bArr2 = new byte[1024];
        long j5 = 0;
        while (true) {
            j3 = j - j5;
            j4 = 1024;
            if (j3 < j4) {
                break;
            }
            try {
                randomAccessFile.read(bArr2);
                randomAccessFile2.write(bArr2);
                j5 += j4;
                randomAccessFile.seek(j5 + j2);
            } catch (IOException e) {
                e.printStackTrace();
                return;
            }
            e.printStackTrace();
            return;
        }
        if (j % j4 != 0) {
            byte[] bArr3 = new byte[(int) j3];
            randomAccessFile.read(bArr3);
            randomAccessFile2.write(bArr3);
        }
        randomAccessFile.close();
        randomAccessFile2.close();
    }

    public static File spliceMoreFile(byte b, String str, File... fileArr) throws Exception {
        File file = new File(NoteContentParser.getCompositionName(CompositionFrameLayout.FILE_ROOT, str));
        if (!file.exists()) {
            file.createNewFile();
        }
        byte[] bArr = {-1, -1, -1, -1};
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        fileOutputStream.write(b);
        for (int i = 0; i < fileArr.length; i++) {
            byte[] bArr2 = new byte[4];
            long length = fileArr[i].length();
            if (length > 268435456) {
                throw new Exception("file too large, can not execute next");
            }
            bArr2[1] = (byte) (length / PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE);
            bArr2[2] = (byte) ((length % PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE) / 16384);
            bArr2[3] = (byte) ((length % 16384) / 128);
            bArr2[4] = (byte) (length % 128);
            fileOutputStream.write(bArr2);
            fileOutputStream.write(getBytesFromFile(fileArr[i]));
            fileOutputStream.write(bArr);
        }
        fileOutputStream.close();
        return file;
    }

    public static File[] sperateMoreFile(String str, File file) throws Exception {
        File file2;
        RandomAccessFile randomAccessFile = new RandomAccessFile(new File(NoteContentParser.getCompositionName(CompositionFrameLayout.FILE_ROOT, str)), "rw");
        int i = randomAccessFile.readByte() * 2;
        File[] fileArr = new File[i];
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 % 2 == 0) {
                file2 = new File(NoteContentParser.getPartCompositionBackgroundName(CompositionFrameLayout.FILE_ROOT, str, i2 / 2));
            } else {
                file2 = new File(NoteContentParser.getPartCompositionLocusName(CompositionFrameLayout.FILE_ROOT, str, i2 / 2));
            }
            byte[] bArr = new byte[4];
            randomAccessFile.read(bArr, 0, 4);
            int i3 = (bArr[0] * 2097152) + (bArr[1] * 16384) + (bArr[2] * ByteCompanionObject.MIN_VALUE) + bArr[3];
            byte[] bArr2 = new byte[i3];
            randomAccessFile.read(bArr2, 0, i3);
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            fileOutputStream.write(bArr2);
            byte[] bArr3 = new byte[4];
            randomAccessFile.read(bArr3, 0, 4);
            if (!checkEndByteRight(bArr3)) {
                throw new Exception("file end sign is not corret, pls check it.");
            }
            fileOutputStream.close();
            fileArr[i2] = file2;
        }
        randomAccessFile.close();
        return fileArr;
    }

    private static boolean checkEndByteRight(byte[] bArr) {
        for (byte b : bArr) {
            if (b != -1) {
                return false;
            }
        }
        return true;
    }

    public static void reNameFile(Context context, String str, String str2) {
        File file = new File(str2);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        if (copy(str, str2) == 0) {
            Toast.makeText(context, context.getString(R.string.file_rename_success), 0).show();
            new File(str).delete();
        } else {
            Toast.makeText(context, context.getString(R.string.file_rename_fail), 0).show();
        }
    }

    public static int copy(String str, String str2) {
        if (new File(str).exists()) {
            return CopySdcardFile(str, str2);
        }
        return -1;
    }

    public static int CopySdcardFile(String str, String str2) {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            FileOutputStream fileOutputStream = new FileOutputStream(str2);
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

    public static void writeLogToFile(final String str, final String str2) throws IOException {
        new Thread(new Runnable() { // from class: com.mohen.edu.main.util.FileUtil.2
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                BufferedWriter bufferedWriter = null;
                try {
                    try {
                        try {
                            File file = new File(str);
                            if (!file.exists()) {
                                file.createNewFile();
                            }
                            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(str, true)));
                            try {
                                bufferedWriter2.write(str2);
                                bufferedWriter2.close();
                            } catch (Exception e) {
                                e = e;
                                bufferedWriter = bufferedWriter2;
                                e.printStackTrace();
                                if (bufferedWriter == null) {
                                } else {
                                    bufferedWriter.close();
                                }
                            } catch (Throwable th) {
                                th = th;
                                bufferedWriter = bufferedWriter2;
                                if (bufferedWriter != null) {
                                    try {
                                        bufferedWriter.close();
                                    } catch (IOException e2) {
                                        e2.printStackTrace();
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Exception e3) {
                        e = e3;
                    }
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
        }).start();
    }

    public static void saveActionLog(final String str) {
        new Thread(new Runnable() { // from class: com.mohen.edu.main.util.FileUtil.3
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                BufferedWriter bufferedWriter = null;
                try {
                    try {
                        try {
                            File file = new File("/sdcard/mohen/action.log");
                            if (!file.exists()) {
                                file.createNewFile();
                            }
                            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream("/sdcard/mohen/action.log", true)));
                            try {
                                bufferedWriter2.write(str);
                                bufferedWriter2.close();
                            } catch (Exception e) {
                                e = e;
                                bufferedWriter = bufferedWriter2;
                                e.printStackTrace();
                                if (bufferedWriter == null) {
                                } else {
                                    bufferedWriter.close();
                                }
                            } catch (Throwable th) {
                                th = th;
                                bufferedWriter = bufferedWriter2;
                                if (bufferedWriter != null) {
                                    try {
                                        bufferedWriter.close();
                                    } catch (IOException e2) {
                                        e2.printStackTrace();
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Exception e3) {
                        e = e3;
                    }
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
        }).start();
    }

    public static void saveSysLog(final String str) {
        new Thread(new Runnable() { // from class: com.mohen.edu.main.util.FileUtil.4
            /* JADX WARN: Code duplicated, block: B:44:0x0072 A[Catch: IOException -> 0x006e, TryCatch #9 {IOException -> 0x006e, blocks: (B:40:0x006a, B:44:0x0072, B:46:0x0077), top: B:54:0x006a }] */
            /* JADX WARN: Code duplicated, block: B:46:0x0077 A[Catch: IOException -> 0x006e, TRY_LEAVE, TryCatch #9 {IOException -> 0x006e, blocks: (B:40:0x006a, B:44:0x0072, B:46:0x0077), top: B:54:0x006a }] */
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                FileOutputStream fileOutputStream;
                Throwable th;
                OutputStreamWriter outputStreamWriter;
                Exception e;
                BufferedWriter bufferedWriter = null;
                try {
                    try {
                        File file = new File("/sdcard/mohen/sys.log");
                        if (!file.exists()) {
                            file.createNewFile();
                        }
                        fileOutputStream = new FileOutputStream("/sdcard/mohen/sys.log", true);
                        try {
                            outputStreamWriter = new OutputStreamWriter(fileOutputStream);
                            try {
                                try {
                                    BufferedWriter bufferedWriter2 = new BufferedWriter(outputStreamWriter);
                                    try {
                                        bufferedWriter2.write(str);
                                        bufferedWriter2.close();
                                        outputStreamWriter.close();
                                        fileOutputStream.close();
                                    } catch (Exception e2) {
                                        e = e2;
                                        bufferedWriter = bufferedWriter2;
                                        e.printStackTrace();
                                        if (bufferedWriter != null) {
                                            bufferedWriter.close();
                                        }
                                        if (outputStreamWriter != null) {
                                            outputStreamWriter.close();
                                        }
                                        if (fileOutputStream != null) {
                                            fileOutputStream.close();
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        bufferedWriter = bufferedWriter2;
                                        if (bufferedWriter != null) {
                                            try {
                                                bufferedWriter.close();
                                                if (outputStreamWriter != null) {
                                                    outputStreamWriter.close();
                                                }
                                                if (fileOutputStream != null) {
                                                    fileOutputStream.close();
                                                }
                                            } catch (IOException e3) {
                                                e3.printStackTrace();
                                                throw th;
                                            }
                                        } else {
                                            if (outputStreamWriter != null) {
                                                outputStreamWriter.close();
                                            }
                                            if (fileOutputStream != null) {
                                                fileOutputStream.close();
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            outputStreamWriter = null;
                        } catch (Throwable th4) {
                            th = th4;
                            outputStreamWriter = null;
                        }
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                } catch (Exception e7) {
                    fileOutputStream = null;
                    e = e7;
                    outputStreamWriter = null;
                } catch (Throwable th5) {
                    fileOutputStream = null;
                    th = th5;
                    outputStreamWriter = null;
                }
            }
        }).start();
    }

    public static void saveCapLog(final String str) {
        new Thread(new Runnable() { // from class: com.mohen.edu.main.util.FileUtil.5
            /* JADX WARN: Code duplicated, block: B:44:0x0072 A[Catch: IOException -> 0x006e, TryCatch #9 {IOException -> 0x006e, blocks: (B:40:0x006a, B:44:0x0072, B:46:0x0077), top: B:54:0x006a }] */
            /* JADX WARN: Code duplicated, block: B:46:0x0077 A[Catch: IOException -> 0x006e, TRY_LEAVE, TryCatch #9 {IOException -> 0x006e, blocks: (B:40:0x006a, B:44:0x0072, B:46:0x0077), top: B:54:0x006a }] */
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                FileOutputStream fileOutputStream;
                Throwable th;
                OutputStreamWriter outputStreamWriter;
                Exception e;
                BufferedWriter bufferedWriter = null;
                try {
                    try {
                        File file = new File("/sdcard/mohen/cap.log");
                        if (!file.exists()) {
                            file.createNewFile();
                        }
                        fileOutputStream = new FileOutputStream("/sdcard/mohen/cap.log", true);
                        try {
                            outputStreamWriter = new OutputStreamWriter(fileOutputStream);
                            try {
                                try {
                                    BufferedWriter bufferedWriter2 = new BufferedWriter(outputStreamWriter);
                                    try {
                                        bufferedWriter2.write(str);
                                        bufferedWriter2.close();
                                        outputStreamWriter.close();
                                        fileOutputStream.close();
                                    } catch (Exception e2) {
                                        e = e2;
                                        bufferedWriter = bufferedWriter2;
                                        e.printStackTrace();
                                        if (bufferedWriter != null) {
                                            bufferedWriter.close();
                                        }
                                        if (outputStreamWriter != null) {
                                            outputStreamWriter.close();
                                        }
                                        if (fileOutputStream != null) {
                                            fileOutputStream.close();
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        bufferedWriter = bufferedWriter2;
                                        if (bufferedWriter != null) {
                                            try {
                                                bufferedWriter.close();
                                                if (outputStreamWriter != null) {
                                                    outputStreamWriter.close();
                                                }
                                                if (fileOutputStream != null) {
                                                    fileOutputStream.close();
                                                }
                                            } catch (IOException e3) {
                                                e3.printStackTrace();
                                                throw th;
                                            }
                                        } else {
                                            if (outputStreamWriter != null) {
                                                outputStreamWriter.close();
                                            }
                                            if (fileOutputStream != null) {
                                                fileOutputStream.close();
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            outputStreamWriter = null;
                        } catch (Throwable th4) {
                            th = th4;
                            outputStreamWriter = null;
                        }
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                } catch (Exception e7) {
                    fileOutputStream = null;
                    e = e7;
                    outputStreamWriter = null;
                } catch (Throwable th5) {
                    fileOutputStream = null;
                    th = th5;
                    outputStreamWriter = null;
                }
            }
        }).start();
    }

    public static void removeLog() {
        File file = new File("/sdcard/mohen/sys.log");
        File file2 = new File("/sdcard/mohen/action.log");
        if (file.exists()) {
            file.delete();
        }
        if (file2.exists()) {
            file2.delete();
        }
    }

    public static String ReadTxtFile(String str) {
        ArrayList arrayList = new ArrayList();
        File file = new File(str);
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
                    arrayList.add(line + StringUtils.LF);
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

    public static String readSaveNumber(String str) {
        String strTrim = "";
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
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

    public static String getFileUrl(String str, String str2) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", Configure.transferUrl("ClassSpace"));
        requestParams.put("mode", Configure.transferUrl("downloadByFid"));
        requestParams.put("key", Configure.transferUrl(str2));
        requestParams.put("rid", Configure.transferUrl(Configure.getRandomString()));
        requestParams.put("id", Configure.transferUrl(str));
        String str3 = ImportantUrl.getActualAddressPreURL() + "?" + requestParams.toString();
        Log.d("johnson", "file url is " + str3);
        return str3;
    }

    public static String getRealPathFromUri(Context context, Uri uri) {
        if (Build.VERSION.SDK_INT >= 19) {
            return getRealPathFromUriAboveApi19(context, uri);
        }
        return getRealPathFromUriBelowAPI19(context, uri);
    }

    private static String getRealPathFromUriBelowAPI19(Context context, Uri uri) {
        return getDataColumn(context, uri, null, null);
    }

    private static String getRealPathFromUriAboveApi19(Context context, Uri uri) {
        String dataColumn;
        if (DocumentsContract.isDocumentUri(context, uri)) {
            String documentId = DocumentsContract.getDocumentId(uri);
            if (isMediaDocument(uri)) {
                dataColumn = getDataColumn(context, MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "_id=?", new String[]{documentId.split(LatexConstant.Colon)[1]});
            } else {
                if (!isDownloadsDocument(uri)) {
                    return null;
                }
                dataColumn = getDataColumn(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(documentId).longValue()), null, null);
            }
            return dataColumn;
        }
        if ("content".equalsIgnoreCase(uri.getScheme())) {
            return getDataColumn(context, uri, null, null);
        }
        if ("file".equals(uri.getScheme())) {
            return uri.getPath();
        }
        return null;
    }

    private static String getDataColumn(Context context, Uri uri, String str, String[] strArr) {
        Cursor cursorQuery;
        String[] strArr2 = {"_data"};
        try {
            cursorQuery = context.getContentResolver().query(uri, strArr2, str, strArr, null);
            if (cursorQuery == null) {
                return null;
            }
            try {
                if (cursorQuery.moveToFirst()) {
                    return cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(strArr2[0]));
                }
                return null;
            } catch (Exception unused) {
                if (cursorQuery == null) {
                    return null;
                }
                cursorQuery.close();
                return null;
            }
        } catch (Exception unused2) {
            cursorQuery = null;
        }
    }

    private static boolean isMediaDocument(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    private static boolean isDownloadsDocument(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }
}
