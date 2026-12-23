package com.mohen.edu.main.util;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import com.mohen.edu.main.core.Configure;

/* JADX INFO: loaded from: classes2.dex */
public class BuBuGaoScreenCapUtil {
    public static final String CAP_FINISH_KEY = "path";
    public static final String CAP_KEY = "savedir";
    public static final String CAP_SCREEN_ACTION = "com.eebbk.action.SCREENSHOT";
    public static final String CAP_SCREEN_FINISH_ACTION = "com.eebbk.action.SCREENSHOT_RESULT";
    public static final String CAP_VALUE = Configure.TEMP_PHOTO_METE;

    public static void capScreen(Context context) {
        Log.d("johnson", "bubugao interface will cap screen");
        Intent intent = new Intent();
        intent.setAction(CAP_SCREEN_ACTION);
        if (Build.VERSION.SDK_INT >= 28) {
            intent.setPackage("com.android.systemui");
        }
        context.sendBroadcast(intent);
    }
}
