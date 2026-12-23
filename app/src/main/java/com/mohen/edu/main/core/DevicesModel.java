package com.mohen.edu.main.core;

import android.content.Context;
import android.provider.Settings;
import android.util.Log;
import com.alibaba.fastjson.asm.Opcodes;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.util.SystemPropertiesUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DevicesModel {
    public static final String FOXCONN_HAS_KEYBOARD_NAME = "byt_t_cr_a06";
    public static final String HUAWEI_C5_MODEL = "BZT-AL00";
    public static final String HUAWEI_C5_MODEL_1 = "BZT-AL10";
    public static final String HUAWEI_C5_MODEL_2 = "BZT-W09";
    public static final int TRANSFER_LOCUS_HEIGHT = 1280;
    public static final int TRANSFER_LOCUS_WIDTH = 1920;
    public static final int _BUBUGAO_A6 = 38;
    public static final String _BUBUGAO_A6_SIGN = "A6";
    public static final int _BUBUGAO_S6 = 39;
    public static final String _BUBUGAO_S6_SIGN = "S6";
    public static final int _BUBUGAO_S8 = 41;
    public static final String _BUBUGAO_S8_SIGN = "S8";
    public static final int _DONGXIANG_4_2 = 1;
    public static final String _DONGXIANG_4_2_SIGN = "GSP57-101-H1100-B005";
    public static final int _DONGXIANG_4_4 = 2;
    public static final String _DONGXIANG_4_4_SIGN = "";
    public static final int _DONGXIANG_5_1 = 3;
    public static final String _DONGXIANG_5_1_SIGN = "GSP60C-H004-B001";
    public static final int _FOXCONN_4_4 = 0;
    public static final String _FOXCONN_4_4_SIGN = "anchor";
    public static final int _FOXCONN_8_1 = 6;
    public static final String _FOXCONN_8_1_SIGN = "S818";
    public static final int _HAIER_PAD_M7 = 25;
    public static final String _HAIER_PAD_M7_SIGN = "PAD-M7";
    public static final int _HAO_CHENG = 28;
    public static final String _HAO_CHENG_SIGN = "S31";
    public static final int _HUARUIAN_7_1 = 4;
    public static final String _HUARUIAN_7_1_SIGN = "D13B";
    public static final int _HUARUIAN_G1096 = 46;
    public static final String _HUARUIAN_G1096_SIGN = "G1096JW";
    public static final int _HUAWEI_8_C5 = 16;
    public static final String _HUAWEI_8_C5_SIGN = "MON-AL19B";
    public static final int _HUAWEI_AGS2 = 17;
    public static final int _HUAWEI_AGS2_AL00 = 33;
    public static final String _HUAWEI_AGS2_AL00_SIGN = "AGS2-AL00";
    public static final String _HUAWEI_AGS2_AL00_SIGN2 = "AGS2-W09";
    public static final String _HUAWEI_AGS2_SIGN = "AGS2-W09HN";
    public static final String _HUAWEI_AGS2_SIGN_2 = "AGS2-AL00";
    public static final int _HUAWEI_AGS3 = 19;
    public static final String _HUAWEI_AGS3_SIGN = "AGS3-W00D";
    public static final int _HUAWEI_BLF5_W00 = 45;
    public static final String _HUAWEI_BLF5_W00_SIGN = "BLF5-W00";
    public static final int _HUAWEI_BZH5_W00 = 47;
    public static final String _HUAWEI_BZH5_W00_SIGN = "BZH5-W00";
    public static final int _HUAWEI_C3 = 26;
    public static final String _HUAWEI_C3_SIGN = "BZC-W00";
    public static final int _HUAWEI_C5 = 5;
    public static final int _HUAWEI_C5E = 40;
    public static final String _HUAWEI_C5E_SIGN = "AGS5Z-W09";
    public static final int _HUAWEI_C5_BZT3 = 27;
    public static final String _HUAWEI_C5_BZT3_SIGN = "BZT3-AL00";
    public static final String _HUAWEI_C5_BZT3_SIGN1 = "BZT3-W09";
    public static final String _HUAWEI_C5_BZT3_SIGN2 = "BZT3-W59";
    public static final int _HUAWEI_C5_BZT4 = 36;
    public static final String _HUAWEI_C5_BZT4_SIGN = "BZT4-AL10";
    public static final String _HUAWEI_C5_SIGN = "BZT-AL00";
    public static final int _HUAWEI_JDN2_W09 = 21;
    public static final String _HUAWEI_JDN2_W09_SIGN = "JDN2-W09";
    public static final int _HUAWEI_M2_A01 = 35;
    public static final String _HUAWEI_M2_A01_SIGN = "HUAWEI M2-A01W";
    public static final int _HUAWEI_M5 = 9;
    public static final String _HUAWEI_M5_SIGN = "CMR-W09";
    public static final int _HUAWEI_MATEPAD = 18;
    public static final String _HUAWEI_MATEPAD_SIGN = "BAH3-AL00";
    public static final int _HUAWEI_SCM_W09 = 22;
    public static final String _HUAWEI_SCM_W09_SIGN = "SCM-W09";
    public static final int _HUAWEI_T7 = 32;
    public static final String _HUAWEI_T7_SIGN = "AGM3-W09HN";
    public static final String _HUAWEI_Z3_SIGN = "AGM-W09HN";
    public static final int _INDIA_TABLET = 15;
    public static final String _INDIA_TABLET_SIGN = "rk3288";
    public static final int _LENOVO_TB = 12;
    public static final int _LENOVO_TB_2 = 14;
    public static final String _LENOVO_TB_2_SIGN = "Lenovo TB-X605F";
    public static final String _LENOVO_TB_SIGN = "Lenovo TB-X505F";
    public static final int _LENOVO_TB_X605FC = 20;
    public static final String _LENOVO_TB_X605FC_SIGN = "Lenovo TB-X605FC";
    public static final int _LENOVO_TB_X616F = 30;
    public static final String _LENOVO_TB_X616F_SIGN = "Lenovo TB-X616F";
    public static final int _LENOVO_TB_X616M = 29;
    public static final String _LENOVO_TB_X616M_SIGN = "Lenovo TB-X616M";
    public static final int _LEVEON_TB33 = 42;
    public static final String _LEVEON_TB330FU_SIGN = "TB330FU";
    public static final int _M10_PRO = 43;
    public static final String _M10_PRO_SIGN = "M10-Pro";
    public static final int _M110_8_1 = 8;
    public static final String _M110_8_1_SIGN = "rk3368";
    public static final int _M11_PRO = 49;
    public static final String _M11_PRO_SIGN = "M11-Pro";
    public static final String _M9_C6 = "C6";
    public static final String _M9_C6_M = "C6-M";
    public static final int _M9_PRO14 = 48;
    public static final String _M9_PRO14_SIGN = "M9-Pro14";
    public static final int _MANUAL_SET_NOT_SUPPORT_HAND_WRITE = 0;
    public static final int _MANUAL_SET_SUPPORT_HAND_WRITE = 1;
    public static final int _MOHEN_C6_PLUS = 37;
    public static final String _MOHEN_C6_PLUS_SIGN = "C6Plus";
    public static final int _MOHEN_M6 = 34;
    public static final String _MOHEN_M6_SIGN = "M6";
    public static final String _MOHEN_M9_SIGN = "M9";
    public static final int _MS101S_7_1 = 7;
    public static final String _MS101S_7_1_SIGN = "x20l_cob_3410_v4";
    public static final String _MS101S_7_1_SIGN_1 = "x20l_fhd_v4_4";
    public static final int _QING_HONG = 13;
    public static final String _QING_HONG_HARDWARE = "MT6753";
    public static final String _QING_HONG_SIGN = "s10";
    public static final String _UMS512_SIGN = "ums512_1h10_Natv";
    public static final int _UNKONWN_TYPE = -1;
    public static final int _US828 = 31;
    public static final String _US828_SIGN = "US828";
    public static final String _US828_SIGN1 = "M5";
    public static final int _XIWO_CAIDAO_S11 = 23;
    public static final String _XIWO_CAIDAO_S11_SIGN = "S11";
    public static final String _XIWO_CAIDAO_S11_SIGN2 = "RJ-W06";
    public static final String _XIWO_SIGN = "XP11";
    public static final String _XIWO_SIGN_1 = "XP11A";
    public static final int _XIWO_XP12J = 11;
    public static final String _XKP_FUZZY = "SP10";
    public static final String _XKP_SIGN = "SP1099Q";
    public static final String _XKP_SIGN_1 = "SP1089Q";
    public static final String _XKP_SIGN_2 = "SP1089C";
    public static final int _XKP_SP1099Q = 10;
    public static final int _XUECHUANG_PA61 = 24;
    public static final String _XUECHUANG_PA61_SIGN = "PA61";
    public static final int _ZLLM01 = 44;
    public static final String _ZLLM01_SIGN = "ZLLM01";
    private static List<String> deviceNameList = new ArrayList();
    private static boolean supportInitLocus = false;
    public static final String FOXCONN_NO_KEYBOARD_NAME = "byt_t_cr_a06_jy";
    private static String foxconnDeviceName = FOXCONN_NO_KEYBOARD_NAME;
    private static String deviceModelName = "BZT-AL00";
    private static int deviceStyle = 17;

    public enum TYPE {
        TYPE_OLD_SYSTEM,
        TYPE_SELF_CONTROL,
        TYPE_LING_CONTROL,
        TYPE_OTHER
    }

    public static int getDeviceStyle() {
        return deviceStyle;
    }

    public static void setDeviceStyle(int i) {
        deviceStyle = i;
        if (i == 0 || i == 1 || i == 2 || i == 3 || i == 4) {
            setSupportInitLocus(true);
        } else {
            setSupportInitLocus(false);
        }
    }

    public static String getFoxconnDeviceName() {
        return foxconnDeviceName;
    }

    public static void setFoxconnDeviceName(String str) {
        foxconnDeviceName = str;
    }

    public static String getDeviceModelName() {
        return deviceModelName;
    }

    public static void setDeviceModelName(String str) {
        deviceModelName = str;
    }

    public static boolean isSupportInitLocus() {
        return supportInitLocus;
    }

    public static void setSupportInitLocus(boolean z) {
        supportInitLocus = z;
    }

    public static boolean containDeviceName(String str) {
        deviceNameList.clear();
        deviceNameList.add("waltopPen");
        deviceNameList.add("wacom_w8001");
        deviceNameList.add("Hanvon electromagnetic pen");
        if (!getDeviceModelName().equalsIgnoreCase(_MOHEN_M9_SIGN)) {
            deviceNameList.add("gslX680");
        }
        if (getFoxconnDeviceName().equalsIgnoreCase(FOXCONN_HAS_KEYBOARD_NAME)) {
            deviceNameList.add("goodix_ts");
        }
        if (getDeviceModelName().equalsIgnoreCase(_HUAWEI_AGS2_SIGN)) {
            deviceNameList.add("huawei,ts_kit");
        }
        if (getDeviceModelName().equalsIgnoreCase(_HUAWEI_8_C5_SIGN)) {
            deviceNameList.add("huawei,ts_kit");
        }
        if (getDeviceStyle() == 21) {
            deviceNameList.add("huawei,ts_kit");
        }
        deviceNameList.add("huawei,ts_pen");
        if (getDeviceStyle() == 8) {
            deviceNameList.add("goodix-ts");
        }
        if (getDeviceStyle() == 9 || getDeviceStyle() == 22) {
            deviceNameList.add("huawei,ts_kit");
        }
        if (getDeviceStyle() == 10 || getDeviceStyle() == 13) {
            deviceNameList.add("mtk-tpd");
        }
        if (getDeviceStyle() == 11) {
            deviceNameList.add("mtk-tpd");
        }
        if (getDeviceStyle() == 23) {
            deviceNameList.add("goodix-ts");
        }
        if (getDeviceStyle() == 28) {
            deviceNameList.add("goodix-ts");
        }
        if (getDeviceStyle() == 37) {
            deviceNameList.add("goodix-ts");
        }
        if (getDeviceStyle() == 14) {
            deviceNameList.add("fts_ts");
        }
        if (getDeviceStyle() == 15) {
            deviceNameList.add("Wacom I2C Digitizer");
        }
        if (getDeviceStyle() == 18) {
            deviceNameList.add("input_mt_wrapper");
        }
        if (getDeviceStyle() == 5) {
            deviceNameList.add("input_mt_wrapper");
            if (MoHenApplication.moHenSelf.getFunctionSetManualHand() == 1) {
                deviceNameList.add("huawei,ts_kit");
            }
        }
        if (getDeviceStyle() == 19) {
            deviceNameList.add("input_mt_wrapper");
        }
        if (getDeviceStyle() == 20) {
            deviceNameList.add("fts_ts");
        }
        if (getDeviceStyle() == 24) {
            deviceNameList.add("mtk-tpd");
        }
        if (getDeviceStyle() == 26) {
            deviceNameList.add("huawei,ts_kit");
        }
        if (getDeviceStyle() == 27) {
            if (MoHenApplication.moHenSelf.isControlHand()) {
                deviceNameList.add("input_mt_wrapper");
            } else {
                if (MoHenApplication.moHenSelf.getFunctionSetManualHand() == 1) {
                    deviceNameList.add("input_mt_wrapper");
                }
                deviceNameList.add("huawei,ts_pen");
            }
        }
        if (getDeviceStyle() == 29 || getDeviceStyle() == 30 || getDeviceStyle() == 46) {
            deviceNameList.add("fts_ts");
        }
        if (getDeviceStyle() == 38 || getDeviceStyle() == 39) {
            deviceNameList.add("fts_ts");
        }
        if (getDeviceStyle() == 41) {
            deviceNameList.add("himax-stylus");
        }
        if (getDeviceStyle() == 32) {
            deviceNameList.add("input_mt_wrapper");
            deviceNameList.add("huawei,ts_kit");
        }
        if (getDeviceStyle() == 33) {
            deviceNameList.add("huawei,ts_kit");
        }
        if (getDeviceStyle() == 35) {
            deviceNameList.add("huawei,touchscreen");
        }
        if (getDeviceStyle() == 36) {
            deviceNameList.add("input_mt_wrapper");
        }
        if (getDeviceStyle() == 40) {
            deviceNameList.add("input_mt_wrapper");
        }
        if (getDeviceStyle() == 45) {
            deviceNameList.add("input_mt_wrapper");
        }
        if (getDeviceStyle() == 47) {
            deviceNameList.add("huawei,ts_pen");
        }
        if (getDeviceStyle() == 43) {
            deviceNameList.add("fts_ts");
        }
        if (getDeviceStyle() == 46) {
            deviceNameList.add("fts_ts,pen");
        }
        if (getDeviceStyle() == 49) {
            deviceNameList.add("hanvon(DigitalPen)");
        }
        if (getDeviceStyle() == 42) {
            return true;
        }
        for (int i = 0; i < deviceNameList.size(); i++) {
            if (str.equalsIgnoreCase(deviceNameList.get(i))) {
                return true;
            }
        }
        return false;
    }

    public static boolean isControlSystem() {
        return getDeviceStyle() == 5 || getDeviceStyle() == 26 || getDeviceStyle() == 27 || getDeviceStyle() == 16 || getDeviceStyle() == 21 || getDeviceStyle() == 6 || getDeviceStyle() == 7 || getDeviceStyle() == 8 || getDeviceStyle() == 28 || getDeviceStyle() == 37 || getDeviceStyle() == 31 || getDeviceStyle() == 9 || getDeviceStyle() == 22 || getDeviceStyle() == 11 || getDeviceStyle() == 23 || getDeviceStyle() == 17 || getDeviceStyle() == 19 || getDeviceStyle() == 18 || getDeviceStyle() == 20 || getDeviceStyle() == 32 || getDeviceStyle() == 36 || getDeviceStyle() == 40 || getDeviceStyle() == 45 || getDeviceStyle() == 47 || getDeviceStyle() == 33 || getDeviceStyle() == 34;
    }

    public static boolean isBelongHuaWeiSeries() {
        return getDeviceStyle() == 5 || getDeviceStyle() == 26 || getDeviceStyle() == 27 || getDeviceStyle() == 16 || getDeviceStyle() == 21 || getDeviceStyle() == 9 || getDeviceStyle() == 22 || getDeviceStyle() == 11 || getDeviceStyle() == 23 || getDeviceStyle() == 17 || getDeviceStyle() == 19 || getDeviceStyle() == 18 || getDeviceStyle() == 20 || getDeviceStyle() == 29 || getDeviceStyle() == 30 || getDeviceStyle() == 32 || getDeviceStyle() == 36 || getDeviceStyle() == 40 || getDeviceStyle() == 45 || getDeviceStyle() == 47 || getDeviceStyle() == 33;
    }

    public static boolean isOldSystemBoard() {
        return getDeviceStyle() == 0;
    }

    public static boolean isOurControlSystem() {
        return getDeviceStyle() == 6 || getDeviceStyle() == 7 || getDeviceStyle() == 8 || getDeviceStyle() == 28 || getDeviceStyle() == 37 || getDeviceStyle() == 31 || getDeviceStyle() == 34 || getDeviceStyle() == 42 || getDeviceStyle() == 43 || getDeviceStyle() == 48 || getDeviceStyle() == 49 || getDeviceStyle() == 38 || getDeviceStyle() == 39 || getDeviceStyle() == 41 || getDeviceStyle() == 46;
    }

    public static boolean isLingChuangControlSystem() {
        return getDeviceStyle() == 5 || getDeviceStyle() == 26 || getDeviceStyle() == 27 || getDeviceStyle() == 16 || getDeviceStyle() == 21 || getDeviceStyle() == 9 || getDeviceStyle() == 22 || getDeviceStyle() == 11 || getDeviceStyle() == 23 || getDeviceStyle() == 17 || getDeviceStyle() == 19 || getDeviceStyle() == 18 || getDeviceStyle() == 20 || getDeviceStyle() == 29 || getDeviceStyle() == 30 || getDeviceStyle() == 32 || getDeviceStyle() == 36 || getDeviceStyle() == 40 || getDeviceStyle() == 45 || getDeviceStyle() == 47 || getDeviceStyle() == 33;
    }

    public static boolean isUseFingerWrite(Context context, int i) {
        if (!isPad(context) || i == 18 || i == 16 || i == 17 || i == 19 || i == 20 || i == 21 || i == 22 || i == 24 || i == 25 || i == 26 || i == 29 || i == 30 || i == 32 || i == 33 || i == 35 || i == 36 || i == 39 || i == 40 || i == 42 || i == 43 || i == 45) {
            return true;
        }
        if (i == 5) {
            return MoHenApplication.moHenSelf.getFunctionSetManualHand() == 1;
        }
        if (i == 27) {
            return MoHenApplication.moHenSelf.isControlHand() || MoHenApplication.moHenSelf.getFunctionSetManualHand() == 1;
        }
        return i == 34 && SystemPropertiesUtil.getSystemPropString("ro.product.model", _FOXCONN_4_4_SIGN).equalsIgnoreCase(_M9_C6_M);
    }

    public static void initSetHome(Context context) {
        if (isOldSystemBoard()) {
            try {
                Log.d("johnson", "init home set_recent 0");
                Settings.System.putInt(context.getContentResolver(), "set_home", 0);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static boolean isPad(Context context) {
        return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
    }

    public static int getInformationCourseTabWidth(int i) {
        int i2 = MoHenApplication.getWindowScreenSize()[0];
        if (i2 <= 1280) {
            return 80;
        }
        if (i2 <= 1920) {
            return 120;
        }
        return Opcodes.LCMP;
    }

    public static int getPracticeScaleBitmapWidth(int i) {
        return MoHenApplication.getWindowScreenSize()[0];
    }
}
