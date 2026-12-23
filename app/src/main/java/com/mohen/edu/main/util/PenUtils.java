package com.mohen.edu.main.util;

import com.mohen.edu.main.core.DevicesModel;
import com.mohen.ink.InkView;

/* JADX INFO: loaded from: classes2.dex */
public class PenUtils {
    public static final float FINGER_STROKE_WIDTH = 14.0f;
    public static final float FINGER_STROKE_WIDTH_BZT3_C5 = 2.0f;
    public static final float PEN_STR0KE_WIDTH = 2.0f;

    public static void setPenStrokeSize(InkView inkView) {
        if (DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 24 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 33) {
            inkView.setStrokeWidth(14.0f);
        } else if (DevicesModel.getDeviceStyle() == 27) {
            inkView.setStrokeWidth(2.0f);
        } else {
            inkView.setStrokeWidth(2.0f);
        }
    }

    public static float getPenWidth() {
        if (DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 24 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 33) {
            return 14.0f;
        }
        DevicesModel.getDeviceStyle();
        return 2.0f;
    }
}
