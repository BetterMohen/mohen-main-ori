package com.mohen.practice.utils;

import android.content.Context;
import android.view.View;
import android.widget.Toast;

/* JADX INFO: loaded from: classes2.dex */
public class ToastUtils {
    public static final int JIA_FEN_TYPE = 1;
    public static final int QIANG_DA_TYPE = 0;
    private static Toast answerRectToast;
    private static int curType;
    private static long oneTime;
    private static Toast qiangDaToast;
    private static Toast toast;
    private static long twoTime;

    public static void showToast(Context context, View view, int gravity, int xOffset, int yOffset, int type) {
        if (type != curType) {
            curType = type;
            toast = null;
        }
        if (toast == null) {
            Toast toast2 = new Toast(context);
            toast = toast2;
            toast2.setDuration(0);
            toast.setView(view);
            toast.setGravity(gravity, xOffset, yOffset);
            toast.show();
            oneTime = System.currentTimeMillis();
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            twoTime = jCurrentTimeMillis;
            if (jCurrentTimeMillis - oneTime > 0) {
                toast.show();
            }
        }
        oneTime = twoTime;
    }

    public static void showToast(Context mContext, String text) {
        if (qiangDaToast == null) {
            Toast toastMakeText = Toast.makeText(mContext, text, 0);
            qiangDaToast = toastMakeText;
            toastMakeText.show();
            oneTime = System.currentTimeMillis();
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            twoTime = jCurrentTimeMillis;
            if (jCurrentTimeMillis - oneTime > 0) {
                qiangDaToast.show();
            }
        }
        oneTime = twoTime;
    }

    public static void showSingleToast(Context mContext, String text) {
        Toast toast2 = answerRectToast;
        if (toast2 == null) {
            Toast toastMakeText = Toast.makeText(mContext, text, 0);
            answerRectToast = toastMakeText;
            toastMakeText.show();
            oneTime = System.currentTimeMillis();
            return;
        }
        toast2.setText(text);
        long jCurrentTimeMillis = System.currentTimeMillis();
        twoTime = jCurrentTimeMillis;
        if (jCurrentTimeMillis - oneTime > 0) {
            answerRectToast.show();
        }
        oneTime = twoTime;
    }
}
