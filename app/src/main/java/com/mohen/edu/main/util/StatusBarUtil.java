package com.mohen.edu.main.util;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class StatusBarUtil {
    public static void disableStatusBar(Context context) {
        try {
            Class.forName("android.app.StatusBarManager").getMethod("disable", Integer.TYPE).invoke(context.getSystemService("statusbar"), 65536);
        } catch (Exception unused) {
        }
    }

    public static void enableStatusBar(Context context) {
        try {
            Class.forName("android.app.StatusBarManager").getMethod("disable", Integer.TYPE).invoke(context.getSystemService("statusbar"), 0);
        } catch (Exception unused) {
        }
    }
}
