package com.nostra13.universalimageloader.utils;

import android.util.Log;
import com.nostra13.universalimageloader.core.ImageLoader;

/* JADX INFO: renamed from: com.nostra13.universalimageloader.utils.L */
/* JADX INFO: loaded from: classes2.dex */
public final class C1578L {
    private static final String LOG_FORMAT = "%1$s\n%2$s";
    private static volatile boolean writeDebugLogs = false;
    private static volatile boolean writeLogs = true;

    private C1578L() {
    }

    @Deprecated
    public static void enableLogging() {
        writeLogs(true);
    }

    @Deprecated
    public static void disableLogging() {
        writeLogs(false);
    }

    public static void writeDebugLogs(boolean z) {
        writeDebugLogs = z;
    }

    public static void writeLogs(boolean z) {
        writeLogs = z;
    }

    /* JADX INFO: renamed from: d */
    public static void m86d(String str, Object... objArr) {
        if (writeDebugLogs) {
            log(3, null, str, objArr);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m90i(String str, Object... objArr) {
        log(4, null, str, objArr);
    }

    /* JADX INFO: renamed from: w */
    public static void m91w(String str, Object... objArr) {
        log(5, null, str, objArr);
    }

    /* JADX INFO: renamed from: e */
    public static void m88e(Throwable th) {
        log(6, th, null, new Object[0]);
    }

    /* JADX INFO: renamed from: e */
    public static void m87e(String str, Object... objArr) {
        log(6, null, str, objArr);
    }

    /* JADX INFO: renamed from: e */
    public static void m89e(Throwable th, String str, Object... objArr) {
        log(6, th, str, objArr);
    }

    private static void log(int i, Throwable th, String str, Object... objArr) {
        if (writeLogs) {
            if (objArr.length > 0) {
                str = String.format(str, objArr);
            }
            if (th != null) {
                if (str == null) {
                    str = th.getMessage();
                }
                str = String.format(LOG_FORMAT, str, Log.getStackTraceString(th));
            }
            Log.println(i, ImageLoader.TAG, str);
        }
    }
}
