package com.mohen.edu.main.core;

import android.util.Log;
import com.mohen.edu.main.util.SystemPropertiesUtil;

/* JADX INFO: loaded from: classes.dex */
public class DeviceDistinct {
    public static void regnizeDevice() {
        String systemPropString = SystemPropertiesUtil.getSystemPropString("ro.product.oem", "mohen");
        String systemPropString2 = SystemPropertiesUtil.getSystemPropString("ro.product.model", DevicesModel._FOXCONN_4_4_SIGN);
        String systemPropString3 = SystemPropertiesUtil.getSystemPropString("ro.product.name", DevicesModel.FOXCONN_NO_KEYBOARD_NAME);
        String systemPropString4 = SystemPropertiesUtil.getSystemPropString("ro.product.hardnewname", "");
        Log.d("johnson", "the device oem is " + systemPropString + ",devices model is " + systemPropString2 + ",device name is " + systemPropString3);
        Log.d("johnson", "hareware name is " + systemPropString4);
        DevicesModel.setFoxconnDeviceName(systemPropString3);
        DevicesModel.setDeviceModelName(systemPropString2);
        if (systemPropString2.equals(DevicesModel._FOXCONN_4_4_SIGN)) {
            DevicesModel.setDeviceStyle(0);
            return;
        }
        if (systemPropString2.equals(DevicesModel._DONGXIANG_4_2_SIGN)) {
            DevicesModel.setDeviceStyle(1);
            return;
        }
        if (systemPropString2.equals("")) {
            DevicesModel.setDeviceStyle(2);
            return;
        }
        if (systemPropString2.equals(DevicesModel._DONGXIANG_5_1_SIGN)) {
            DevicesModel.setDeviceStyle(3);
            return;
        }
        if (systemPropString2.equals(DevicesModel._HUARUIAN_7_1_SIGN)) {
            DevicesModel.setDeviceStyle(4);
            return;
        }
        if (systemPropString2.equalsIgnoreCase("BZT-AL00") || systemPropString2.equalsIgnoreCase(DevicesModel.HUAWEI_C5_MODEL_1) || systemPropString2.equalsIgnoreCase(DevicesModel.HUAWEI_C5_MODEL_2)) {
            DevicesModel.setDeviceStyle(5);
            return;
        }
        if (systemPropString2.equalsIgnoreCase(DevicesModel._FOXCONN_8_1_SIGN)) {
            DevicesModel.setDeviceStyle(6);
            return;
        }
        if (systemPropString2.equalsIgnoreCase(DevicesModel._MS101S_7_1_SIGN) || systemPropString2.equalsIgnoreCase(DevicesModel._MS101S_7_1_SIGN_1)) {
            DevicesModel.setDeviceStyle(7);
            return;
        }
        if (systemPropString2.equalsIgnoreCase(DevicesModel._M110_8_1_SIGN)) {
            DevicesModel.setDeviceStyle(8);
            return;
        }
        if (systemPropString2.equalsIgnoreCase(DevicesModel._HUAWEI_M5_SIGN)) {
            DevicesModel.setDeviceStyle(9);
            return;
        }
        if (systemPropString2.equalsIgnoreCase(DevicesModel._XKP_SIGN) || systemPropString2.equalsIgnoreCase(DevicesModel._XKP_SIGN_1) || systemPropString2.equalsIgnoreCase(DevicesModel._XKP_SIGN_2) || systemPropString2.contains(DevicesModel._XKP_FUZZY)) {
            DevicesModel.setDeviceStyle(10);
            return;
        }
        if (systemPropString2.equalsIgnoreCase(DevicesModel._XIWO_SIGN) || systemPropString2.contains(DevicesModel._XIWO_SIGN)) {
            DevicesModel.setDeviceStyle(11);
            return;
        }
        if (systemPropString2.equalsIgnoreCase(DevicesModel._LENOVO_TB_SIGN)) {
            DevicesModel.setDeviceStyle(12);
            return;
        }
        if (systemPropString2.equalsIgnoreCase(DevicesModel._QING_HONG_SIGN) || systemPropString4.equalsIgnoreCase(DevicesModel._QING_HONG_HARDWARE)) {
            DevicesModel.setDeviceStyle(13);
            return;
        }
        if (systemPropString2.equalsIgnoreCase(DevicesModel._LENOVO_TB_2_SIGN)) {
            DevicesModel.setDeviceStyle(14);
            return;
        }
        if (systemPropString2.equalsIgnoreCase(DevicesModel._INDIA_TABLET_SIGN)) {
            DevicesModel.setDeviceStyle(15);
            return;
        }
        if (systemPropString2.equalsIgnoreCase(DevicesModel._HUAWEI_8_C5_SIGN)) {
            DevicesModel.setDeviceStyle(16);
            return;
        }
        if (systemPropString2.equalsIgnoreCase(DevicesModel._HUAWEI_AGS2_SIGN)) {
            DevicesModel.setDeviceStyle(17);
            return;
        }
        if (systemPropString2.equalsIgnoreCase(DevicesModel._HUAWEI_AGS3_SIGN)) {
            DevicesModel.setDeviceStyle(19);
            return;
        }
        if (systemPropString2.equalsIgnoreCase(DevicesModel._HUAWEI_MATEPAD_SIGN)) {
            DevicesModel.setDeviceStyle(18);
            return;
        }
        if (systemPropString2.equalsIgnoreCase(DevicesModel._LENOVO_TB_X605FC_SIGN)) {
            DevicesModel.setDeviceStyle(20);
            return;
        }
        if (systemPropString2.equalsIgnoreCase(DevicesModel._HUAWEI_JDN2_W09_SIGN)) {
            DevicesModel.setDeviceStyle(21);
            return;
        }
        if (systemPropString2.equalsIgnoreCase(DevicesModel._HUAWEI_SCM_W09_SIGN)) {
            DevicesModel.setDeviceStyle(22);
            return;
        }
        if (systemPropString2.equalsIgnoreCase(DevicesModel._XIWO_CAIDAO_S11_SIGN)) {
            DevicesModel.setDeviceStyle(23);
            return;
        }
        if (systemPropString2.equalsIgnoreCase(DevicesModel._XUECHUANG_PA61_SIGN)) {
            DevicesModel.setDeviceStyle(24);
            return;
        }
        if (systemPropString2.equalsIgnoreCase(DevicesModel._HAIER_PAD_M7_SIGN)) {
            DevicesModel.setDeviceStyle(25);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._HUAWEI_C3_SIGN)) {
            DevicesModel.setDeviceStyle(26);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._HUAWEI_C5_BZT3_SIGN)) {
            DevicesModel.setDeviceStyle(27);
        }
    }
}
