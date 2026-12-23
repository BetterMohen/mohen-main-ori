package com.tianshaokai.mathkeyboard.utils;

import android.content.Context;
import android.util.DisplayMetrics;

/* JADX INFO: loaded from: classes2.dex */
public class DisplayUtils {
    public static DisplayMetrics getDisplayMetrics(Context context) {
        return context.getResources().getDisplayMetrics();
    }

    public static float getDensity(Context context) {
        return getDisplayMetrics(context).density;
    }

    public static float getFontDensity(Context context) {
        return getDisplayMetrics(context).scaledDensity;
    }

    public static int getScreenWidth(Context context) {
        return getDisplayMetrics(context).widthPixels;
    }

    public static int getScreenHeight(Context context) {
        return getDisplayMetrics(context).heightPixels;
    }

    public static int dp2px(Context context, float dp) {
        return (int) (((double) (getDensity(context) * dp)) + 0.5d);
    }

    public static int px2dp(Context context, float px) {
        return (int) (((double) (px / getDensity(context))) + 0.5d);
    }

    public static int sp2px(Context context, float sp) {
        return (int) (((double) (getFontDensity(context) * sp)) + 0.5d);
    }

    public static int px2sp(Context context, float px) {
        return (int) (((double) (px / getFontDensity(context))) + 0.5d);
    }
}
