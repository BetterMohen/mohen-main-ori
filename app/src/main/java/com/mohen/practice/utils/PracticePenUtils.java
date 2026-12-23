package com.mohen.practice.utils;

import com.mohen.ink.InkInputMode;
import com.mohen.ink.InkView;
import com.mohen.practice.MyApplication;

/* JADX INFO: loaded from: classes2.dex */
public class PracticePenUtils {

    public enum PenStyle {
        SMALL,
        MIDDLE,
        BIG
    }

    public static void setPenStrokeSize(InkView mInkView) {
        if (MyApplication.getDeviceStyle() == 7) {
            mInkView.setStrokeWidth(4.0f);
            return;
        }
        if (MyApplication.getDeviceStyle() == 16 || MyApplication.getDeviceStyle() == 17 || MyApplication.getDeviceStyle() == 18 || MyApplication.getDeviceStyle() == 20 || MyApplication.getDeviceStyle() == 21 || MyApplication.getDeviceStyle() == 24 || MyApplication.getDeviceStyle() == 26 || MyApplication.getDeviceStyle() == 29 || MyApplication.getDeviceStyle() == 30) {
            mInkView.setStrokeWidth(15.0f);
            return;
        }
        if (MyApplication.getDeviceStyle() == 27) {
            mInkView.setStrokeWidth(2.0f);
            return;
        }
        if (MyApplication.getDeviceStyle() == 22) {
            mInkView.setStrokeWidth(5.0f);
            return;
        }
        if (MyApplication.getDeviceStyle() == 47) {
            mInkView.setStrokeWidth(20.0f);
        } else if (MyApplication.getDeviceStyle() == 32) {
            mInkView.setStrokeWidth(20.0f);
        } else {
            mInkView.setStrokeWidth(2.0f);
        }
    }

    public static void setPenStrokeSizeMiddle(InkView mInkView) {
        if (MyApplication.getDeviceStyle() == 7) {
            mInkView.setStrokeWidth(6.0f);
            return;
        }
        if (MyApplication.getDeviceStyle() == 16 || MyApplication.getDeviceStyle() == 17 || MyApplication.getDeviceStyle() == 18 || MyApplication.getDeviceStyle() == 20 || MyApplication.getDeviceStyle() == 21 || MyApplication.getDeviceStyle() == 24 || MyApplication.getDeviceStyle() == 26 || MyApplication.getDeviceStyle() == 29 || MyApplication.getDeviceStyle() == 30) {
            mInkView.setStrokeWidth(20.0f);
            return;
        }
        if (MyApplication.getDeviceStyle() == 27) {
            mInkView.setStrokeWidth(4.0f);
            return;
        }
        if (MyApplication.getDeviceStyle() == 22) {
            mInkView.setStrokeWidth(8.0f);
        } else if (MyApplication.getDeviceStyle() == 47) {
            mInkView.setStrokeWidth(20.0f);
        } else {
            mInkView.setStrokeWidth(4.0f);
        }
    }

    public static void setPenStrokeSizeBig(InkView mInkView) {
        if (MyApplication.getDeviceStyle() == 7) {
            mInkView.setStrokeWidth(8.0f);
            return;
        }
        if (MyApplication.getDeviceStyle() == 16 || MyApplication.getDeviceStyle() == 17 || MyApplication.getDeviceStyle() == 18 || MyApplication.getDeviceStyle() == 20 || MyApplication.getDeviceStyle() == 21 || MyApplication.getDeviceStyle() == 24 || MyApplication.getDeviceStyle() == 26 || MyApplication.getDeviceStyle() == 29 || MyApplication.getDeviceStyle() == 30) {
            mInkView.setStrokeWidth(24.0f);
            return;
        }
        if (MyApplication.getDeviceStyle() == 27) {
            mInkView.setStrokeWidth(6.0f);
            return;
        }
        if (MyApplication.getDeviceStyle() == 22) {
            mInkView.setStrokeWidth(10.0f);
        } else if (MyApplication.getDeviceStyle() == 47) {
            mInkView.setStrokeWidth(20.0f);
        } else {
            mInkView.setStrokeWidth(6.0f);
        }
    }

    public static void setPenColor(InkView mInkView, int color) {
        mInkView.setStrokeColor(color);
    }

    public static void setPenSize(InkView mInkView, int size) {
        mInkView.setStrokeWidth(size);
    }

    public static void initPen(InkView mInkView, int color) {
        InkView.setMode(InkInputMode.INKING);
        mInkView.setUserId(MyApplication.getUserId());
        mInkView.setStrokeColor(color);
        setPenStrokeSize(mInkView);
        mInkView.setAllowEdit(true);
    }
}
