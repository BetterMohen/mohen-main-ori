package com.mohen.edu.main.util;

import android.os.Environment;
import android.os.StatFs;

/* JADX INFO: loaded from: classes2.dex */
public class SdcardUtil {
    public static final int LIMIT_STORAGE = 500;

    public static boolean isSdcardAvaliable() {
        return Environment.getExternalStorageState() == "mounted";
    }

    public static boolean isSdcardStorageEnough() {
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        return ((((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize())) / 1024) / 1024 > 500;
    }
}
