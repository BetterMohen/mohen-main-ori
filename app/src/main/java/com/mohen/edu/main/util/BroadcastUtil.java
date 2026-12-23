package com.mohen.edu.main.util;

import android.content.Context;
import android.content.Intent;
import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
public class BroadcastUtil {
    public static void sendBroadcast(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            Intent intent = new Intent(str);
            intent.setPackage("com.android.launcher3");
            context.sendBroadcast(intent);
            return;
        }
        context.sendBroadcast(new Intent(str));
    }
}
