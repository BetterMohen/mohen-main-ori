package com.mohen.edu.main.video.tan;

import android.content.Context;
import android.util.DisplayMetrics;

/* JADX INFO: loaded from: classes2.dex */
public class ScreenUtil {
    private static int sDesignHeight = 1920;
    private static int sDesignWidth = 1080;
    private static boolean sInit = false;
    private static int sScreenHeight = 1080;
    private static int sScreenWidth = 1920;

    public static void init(Context context) {
        int i;
        int i2;
        int i3;
        int i4;
        if (sInit) {
            return;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        sScreenWidth = displayMetrics.widthPixels;
        int i5 = displayMetrics.heightPixels;
        sScreenHeight = i5;
        if ((sScreenWidth == 0 || i5 == 0) && (i = sDesignWidth) != 0 && (i2 = sDesignHeight) != 0) {
            sScreenWidth = i;
            sScreenHeight = i2;
        }
        if (sScreenWidth > sScreenHeight && (i3 = sDesignWidth) < (i4 = sDesignHeight)) {
            sDesignWidth = i4;
            sDesignHeight = i3;
        }
        sInit = true;
    }

    public static void setDesignWidthAndHeight(int i, int i2) {
        sDesignWidth = i;
        sDesignHeight = i2;
    }

    public static int autoWidth(int i) {
        int i2;
        if (!isInit()) {
            throw new IllegalStateException("should call init() first");
        }
        int i3 = sScreenWidth;
        if (i3 == 0 || (i2 = sDesignWidth) == 0) {
            return i;
        }
        int i4 = (i3 * i) / i2;
        if (i == 0 || i4 != 0) {
            return i4;
        }
        return 1;
    }

    public static int autoHeight(int i) {
        int i2;
        if (!isInit()) {
            throw new IllegalStateException("should call init() first");
        }
        int i3 = sScreenHeight;
        if (i3 == 0 || (i2 = sDesignHeight) == 0) {
            return i;
        }
        int i4 = (i3 * i) / i2;
        if (i == 0 || i4 != 0) {
            return i4;
        }
        return 1;
    }

    public static int getScreenWidth() {
        return sScreenWidth;
    }

    public static void setScreenWidth(int i) {
        sScreenWidth = i;
    }

    public static int getScreenHeight() {
        return sScreenHeight;
    }

    public static void setScreenHeight(int i) {
        sScreenHeight = i;
    }

    public static boolean isInit() {
        return sInit;
    }
}
