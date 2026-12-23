package com.tianshaokai.mathkeyboard.utils;

import android.util.Log;
import com.mohen.ink.InkView;
import com.mohen.practice.MyApplication;

/* JADX INFO: loaded from: classes2.dex */
public class KeyboardPenUtils {
    public static void setPenStrokeSizeSmall(InkView mInkView, int deviceStyle) {
        Log.d("johnson", "setPensizeSmall " + deviceStyle);
        if (deviceStyle == 7) {
            mInkView.setStrokeWidth(4.0f);
            return;
        }
        if (deviceStyle == 16 || deviceStyle == 17 || deviceStyle == 18 || deviceStyle == 20 || deviceStyle == 21 || deviceStyle == 24 || deviceStyle == 26 || deviceStyle == 27 || deviceStyle == 29 || deviceStyle == 30) {
            mInkView.setStrokeWidth(15.0f);
            if (MyApplication.isIsHang()) {
                mInkView.setStrokeWidth(1.0f);
                return;
            }
            return;
        }
        if (deviceStyle == 22) {
            mInkView.setStrokeWidth(5.0f);
            return;
        }
        if (deviceStyle == 47) {
            mInkView.setStrokeWidth(20.0f);
        } else if (deviceStyle == 32) {
            mInkView.setStrokeWidth(20.0f);
        } else {
            mInkView.setStrokeWidth(2.0f);
        }
    }

    public static void setPenStrokeSizeMiddle(InkView mInkView, int deviceStyle) {
        Log.d("johnson", "setPensizeMiddle " + deviceStyle);
        if (deviceStyle == 7) {
            mInkView.setStrokeWidth(6.0f);
            return;
        }
        if (deviceStyle == 16 || deviceStyle == 17 || deviceStyle == 18 || deviceStyle == 20 || deviceStyle == 21 || deviceStyle == 24 || deviceStyle == 26 || deviceStyle == 27 || deviceStyle == 29 || deviceStyle == 30) {
            mInkView.setStrokeWidth(20.0f);
            if (MyApplication.isIsHang()) {
                mInkView.setStrokeWidth(2.0f);
                return;
            }
            return;
        }
        if (deviceStyle == 22) {
            mInkView.setStrokeWidth(8.0f);
            return;
        }
        if (deviceStyle == 47) {
            mInkView.setStrokeWidth(20.0f);
        } else if (deviceStyle == 32) {
            mInkView.setStrokeWidth(20.0f);
        } else {
            mInkView.setStrokeWidth(4.0f);
        }
    }

    public static void setPenStrokeSizeBig(InkView mInkView, int deviceStyle) {
        Log.d("johnson", "setPensizeBig " + deviceStyle);
        if (deviceStyle == 7) {
            mInkView.setStrokeWidth(8.0f);
            return;
        }
        if (deviceStyle == 16 || deviceStyle == 17 || deviceStyle == 18 || deviceStyle == 20 || deviceStyle == 21 || deviceStyle == 24 || deviceStyle == 26 || deviceStyle == 27 || deviceStyle == 29 || deviceStyle == 30) {
            mInkView.setStrokeWidth(24.0f);
            if (MyApplication.isIsHang()) {
                mInkView.setStrokeWidth(3.0f);
                return;
            }
            return;
        }
        if (deviceStyle == 22) {
            mInkView.setStrokeWidth(10.0f);
            return;
        }
        if (deviceStyle == 47) {
            mInkView.setStrokeWidth(20.0f);
        } else if (deviceStyle == 32) {
            mInkView.setStrokeWidth(20.0f);
        } else {
            mInkView.setStrokeWidth(6.0f);
        }
    }
}
