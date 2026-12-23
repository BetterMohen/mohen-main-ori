package com.mohen.edu.main.util;

import android.os.Environment;
import android.util.Log;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public class Logger {
    public static boolean DEBUG = true;
    public static final String TAG = "MoHen";
    public static boolean WRITE_FILE = false;

    public static void infoLeo(String str, Object... objArr) {
        if (DEBUG) {
            Log.i(str, objects2String(objArr));
            if (WRITE_FILE) {
                writeLog2File(objArr);
            }
        }
    }

    public static void info(Object... objArr) {
        if (DEBUG) {
            Log.i(TAG, objects2String(objArr));
            if (WRITE_FILE) {
                writeLog2File(objArr);
            }
        }
    }

    public static void verbose(Object... objArr) {
        if (DEBUG) {
            Log.v(TAG, objects2String(objArr));
            if (WRITE_FILE) {
                writeLog2File(objArr);
            }
        }
    }

    public static void error(Object... objArr) {
        if (DEBUG) {
            Log.e(TAG, objects2String(objArr));
            if (WRITE_FILE) {
                writeLog2File(objArr);
            }
        }
    }

    public static void warning(Object... objArr) {
        if (DEBUG) {
            Log.w(TAG, objects2String(objArr));
            writeLog2File(objArr);
        }
    }

    public static void debug(Object... objArr) {
        if (DEBUG) {
            Log.d(TAG, objects2String(objArr));
            writeLog2File(objArr);
        }
    }

    private static String objects2String(Object... objArr) {
        StringBuilder sb = new StringBuilder();
        for (Object obj : objArr) {
            sb.append(obj);
        }
        return sb.toString();
    }

    public static void writeLog2File(Object... objArr) {
        if (WRITE_FILE) {
            try {
                if (Environment.getExternalStorageState().equals("mounted")) {
                    File file = new File(Environment.getExternalStorageDirectory() + "/loggg.txt");
                    if (!file.exists()) {
                        file.getParentFile().mkdirs();
                    }
                    long length = file.length();
                    StringBuilder sb = new StringBuilder();
                    sb.append(new Date().toLocaleString());
                    sb.append(LatexConstant.Colon);
                    for (Object obj : objArr) {
                        sb.append(obj);
                    }
                    sb.append("\r\n");
                    RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                    randomAccessFile.seek(length);
                    randomAccessFile.write(sb.toString().getBytes("gbk"));
                    randomAccessFile.close();
                }
            } catch (Exception e) {
                error("writeLog2File exception:" + e.toString());
            }
        }
    }
}
