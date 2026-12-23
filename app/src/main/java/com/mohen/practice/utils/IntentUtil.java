package com.mohen.practice.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class IntentUtil {
    public static void notifySystem(Context mContext, String path) {
        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        intent.setData(Uri.fromFile(new File(path)));
        mContext.sendBroadcast(intent);
    }
}
