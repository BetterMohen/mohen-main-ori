package com.mohen.edu.main.util;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.mohen.edu.main.core.Configure;

/* JADX INFO: loaded from: classes2.dex */
public class SeeWoScreenCapUtil {
    public static final String CAP_FINISH_KEY = "backScreenshortPath";
    public static final String CAP_KEY = "ScreenshotPath";
    public static final String CAP_SCREEN_ACTION = "com.hra.screenshot";
    public static final String CAP_SCREEN_FINISH_ACTION = "com.hra.backScreenshort";
    public static final String CAP_VALUE = Configure.TEMP_PHOTO_METE + System.currentTimeMillis() + ".jpg";

    public static void capScreen(Context context) {
        Log.d("johnson", "seewo interface will cap screen");
        Intent intent = new Intent();
        intent.setAction(CAP_SCREEN_ACTION);
        intent.putExtra(CAP_KEY, CAP_VALUE);
        context.sendBroadcast(intent);
    }
}
