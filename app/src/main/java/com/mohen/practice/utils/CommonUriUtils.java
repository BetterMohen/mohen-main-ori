package com.mohen.practice.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.FileProvider;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class CommonUriUtils {
    public static Uri getUri(Context mContext, Intent intent, File file) {
        if (Build.VERSION.SDK_INT >= 24) {
            Uri uriForFile = FileProvider.getUriForFile(mContext, StringUtils.getPorviderString(), file);
            intent.addFlags(1);
            return uriForFile;
        }
        return Uri.fromFile(file);
    }
}
