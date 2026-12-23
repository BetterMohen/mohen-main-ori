package com.mohen.edu.main.video.tan;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class L {
    private static boolean sEnabled = false;

    public static void setEnabled(boolean z) {
        sEnabled = z;
    }

    public static void v(String str, String str2) {
        if (sEnabled) {
            Log.v(str, str2);
        }
    }

    public static void d(String str, String str2) {
        if (sEnabled) {
            Log.d(str, str2);
        }
    }

    public static void i(String str, String str2) {
        if (sEnabled) {
            Log.i(str, str2);
        }
    }

    public static void w(String str, String str2) {
        if (sEnabled) {
            Log.w(str, str2);
        }
    }

    public static void e(String str, String str2) {
        if (sEnabled) {
            Log.e(str, str2);
        }
    }
}
