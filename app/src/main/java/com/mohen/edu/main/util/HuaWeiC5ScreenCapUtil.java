package com.mohen.edu.main.util;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import com.mohen.edu.main.core.Configure;

/* JADX INFO: loaded from: classes2.dex */
public class HuaWeiC5ScreenCapUtil {
    public static final String CAP_FINISH_KEY = "path";
    public static final String CAP_KEY = "savedir";
    public static final String CAP_SCREEN_ACTION = "com.linspirer.edu.screenshot";
    public static final String CAP_SCREEN_FINISH_ACTION = "com.android.launcher3.mdm.SCREEN_SHOT_FINISH";
    public static final String CAP_VALUE = Configure.TEMP_PHOTO_METE;
    public static final String CAP_VALUE_C5E = "/storage/emulated/0/Pictures/";

    public static void capScreen(Context context) {
        Log.d("johnson", "huawei interface will cap screen");
        Intent intent = new Intent();
        intent.setAction(CAP_SCREEN_ACTION);
        intent.putExtra("savedir", CAP_VALUE);
        if (Build.VERSION.SDK_INT >= 28) {
            intent.setPackage("com.android.launcher3");
        }
        context.sendBroadcast(intent);
    }

    public static void capScreenC5E(Context context) {
        Log.d("johnson", "huawei C5E interface will cap screen");
        Intent intent = new Intent();
        intent.setAction(CAP_SCREEN_ACTION);
        intent.putExtra("savedir", CAP_VALUE_C5E);
        if (Build.VERSION.SDK_INT >= 28) {
            intent.setPackage("com.android.launcher3");
        }
        context.sendBroadcast(intent);
    }
}
