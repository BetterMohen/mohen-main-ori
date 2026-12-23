package com.mohen.edu.main.core;

import android.util.Log;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.util.DynamicUrlUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ServerConfigInfo {
    public static final String CONFIG_DESC = "comment";
    public static final String CONFIG_NAME = "name";
    public static final String CONFIG_V1 = "v1";
    public static final String CONFIG_V2 = "v2";
    public static final String KEY_APP = "stu_app";
    public static final String KEY_BROWSER = "stu_browser";
    public static final String KEY_CLASS_CONTROL = "stu_class_control";
    public static final String KEY_CLOSE_HUAWEI_MENU = "stu_close_huawei_menu";
    public static final String KEY_DAILY = "stu_dde";
    public static final String KEY_DELETE_FILE = "stu_delete_file";
    public static final String KEY_DONGGUAN = "bk_dg";
    public static final String KEY_ERASER = "stu_earase";
    public static final String KEY_EXAM = "stu_exam";
    public static final String KEY_HAND_CORRECT = "stu_hand_correct";
    public static final String KEY_HARDWARE = "stu_hardware";
    public static final String KEY_HIDE_CORRECT = "stu_hide_correct";
    public static final String KEY_HIDE_WIFI_SETTINGS = "stu_hide_wifi";
    public static final String KEY_HOME = "stu_home";
    public static final String KEY_ILLEGAL_FILE = "stu_illegal_file";
    public static final String KEY_LEARN = "stu_learn";
    public static final String KEY_LOCK_ACCOUNT = "stu_lock";
    public static final String KEY_LOGO = "stu_logo";
    public static final String KEY_OPEN_LIVE = "stu_live";
    public static final String KEY_RESTRANT_DATE = "stu_venue";
    public static final String KEY_SCHOOL = "all_school";
    public static final String KEY_SHOW_DIRECT_CAR = "stu_show_direct_car";
    public static final String KEY_SHOW_VIDEO = "stu_show_video";
    public static final String KEY_USE_WEN_XUE = "stu_wen_xue";
    public static final String KEY_VACATION_SHOW = "stu_vacation";
    public static final String KEY_VIDEO_SWITCH = "stu_video_switch";
    public static final String KEY_WIFI = "stu_wifi";
    public static final String KEY_WRONG_BOOK_SWTICH = "stu_wrong_book_switch";
    public static final int _LOGO_NONE = -1;
    public static final int _MOHEN_DOUBLE_LOGO_MOHEN_GONGSHENG = 6;
    public static final int _MOHEN_GONGSHENG_VERSION = 4;
    public static final int _MOHEN_NONE_VERSION = 5;
    public static final int _MOHEN_ZHIHENG_VERSION = 3;
    public static final int _SINGLE_BAIZE = 16;
    public static final int _SINGLE_GONGSHENG_VERSION = 2;
    public static final int _SINGLE_LE_JIAO_YOU_XUE_VERSION = 9;
    public static final int _SINGLE_MOBILE_EDUCATION = 13;
    public static final int _SINGLE_MOHEN_VERSION = 0;
    public static final int _SINGLE_QING_HONG_EDUCATION = 11;
    public static final int _SINGLE_QIZHI_VERSION = 7;
    public static final int _SINGLE_RONGJIE_VERSION = 8;
    public static final int _SINGLE_SANXIAO = 15;
    public static final int _SINGLE_WEILAI = 14;
    public static final int _SINGLE_WEI_LAI_EDUCATION = 10;
    public static final int _SINGLE_YOU_LI_PU_EDUCATION = 12;
    public static final int _SINGLE_ZHIHENG_VERSION = 1;
    private static boolean broadcast_debug = false;

    public static void setSoftwareConfig(String str) {
        resetDefineValue();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String string = jSONObject.getString("name");
                String string2 = jSONObject.getString("v1");
                String string3 = jSONObject.getString("v2");
                String string4 = jSONObject.getString(CONFIG_DESC);
                if (string.equals(KEY_LOGO)) {
                    if (string2 == null || string2.equals("") || string2.equalsIgnoreCase("null")) {
                        MoHenApplication.moHenSelf.setSettingsLogo(0);
                    } else {
                        MoHenApplication.moHenSelf.setSettingsLogo(Integer.parseInt(string2));
                    }
                } else {
                    boolean z = true;
                    if (string.equals(KEY_HOME)) {
                        if (string2 == null || string2.equals("") || string2.equalsIgnoreCase("null")) {
                            MoHenApplication.moHenSelf.setFunctionSupportHomeModel(false);
                        } else {
                            MoHenApplication moHenApplication = MoHenApplication.moHenSelf;
                            if (Integer.parseInt(string2) != 1) {
                                z = false;
                            }
                            moHenApplication.setFunctionSupportHomeModel(z);
                        }
                    } else if (string.equals(KEY_LEARN)) {
                        if (string2 == null || string2.equals("") || string2.equalsIgnoreCase("null")) {
                            MoHenApplication.moHenSelf.setFunctionCircleLearn(false);
                        } else {
                            MoHenApplication moHenApplication2 = MoHenApplication.moHenSelf;
                            if (Integer.parseInt(string2) != 1) {
                                z = false;
                            }
                            moHenApplication2.setFunctionCircleLearn(z);
                        }
                    } else if (string.equals(KEY_DAILY)) {
                        if (string2 == null || string2.equals("") || string2.equalsIgnoreCase("null")) {
                            MoHenApplication.moHenSelf.setFunctionDailyLearn(false);
                        } else {
                            MoHenApplication moHenApplication3 = MoHenApplication.moHenSelf;
                            if (Integer.parseInt(string2) != 1) {
                                z = false;
                            }
                            moHenApplication3.setFunctionDailyLearn(z);
                        }
                    } else if (string.equals(KEY_HARDWARE)) {
                        if (string2 == null || string2.equals("") || string2.equalsIgnoreCase("null")) {
                            MoHenApplication.moHenSelf.setFunctionRelateHardware(false);
                        } else {
                            MoHenApplication moHenApplication4 = MoHenApplication.moHenSelf;
                            if (Integer.parseInt(string2) != 1) {
                                z = false;
                            }
                            moHenApplication4.setFunctionRelateHardware(z);
                        }
                    } else if (string.equals(KEY_SCHOOL)) {
                        if (string2 == null || string2.equals("") || string2.equalsIgnoreCase("null")) {
                            MoHenApplication.moHenSelf.setFunctionSwitchSchool(false);
                        } else {
                            MoHenApplication moHenApplication5 = MoHenApplication.moHenSelf;
                            if (Integer.parseInt(string2) != 1) {
                                z = false;
                            }
                            moHenApplication5.setFunctionSwitchSchool(z);
                        }
                    } else if (string.equals(KEY_ERASER)) {
                        if (string2 == null || string2.equals("") || string2.equalsIgnoreCase("null")) {
                            MoHenApplication.moHenSelf.setFunctionCapClean(false);
                        } else {
                            MoHenApplication moHenApplication6 = MoHenApplication.moHenSelf;
                            if (Integer.parseInt(string2) != 1) {
                                z = false;
                            }
                            moHenApplication6.setFunctionCapClean(z);
                        }
                    } else if (string.equalsIgnoreCase(KEY_EXAM)) {
                        if (string2 == null || string2.equals("") || string2.equalsIgnoreCase("null")) {
                            MoHenApplication.moHenSelf.setFunctionDefineResource("");
                        } else {
                            MoHenApplication.moHenSelf.setFunctionDefineResource(string2);
                        }
                    } else if (string.equals(KEY_DONGGUAN)) {
                        if (string2 == null || string2.equals("") || string2.equalsIgnoreCase("null")) {
                            MoHenApplication.moHenSelf.setFunctionDongGuanResource(false);
                        } else {
                            MoHenApplication moHenApplication7 = MoHenApplication.moHenSelf;
                            if (Integer.parseInt(string2) != 1) {
                                z = false;
                            }
                            moHenApplication7.setFunctionDongGuanResource(z);
                        }
                    } else if (string.equals(KEY_LOCK_ACCOUNT)) {
                        if (string2 == null || string2.equals("") || string2.equalsIgnoreCase("null")) {
                            MoHenApplication.moHenSelf.setFunctionLockAccount(false);
                        } else {
                            MoHenApplication moHenApplication8 = MoHenApplication.moHenSelf;
                            if (Integer.parseInt(string2) != 1) {
                                z = false;
                            }
                            moHenApplication8.setFunctionLockAccount(z);
                        }
                    } else if (string.equals(KEY_HIDE_CORRECT)) {
                        if (string2 == null || string2.equals("") || string2.equalsIgnoreCase("null")) {
                            MoHenApplication.moHenSelf.setFunctionHideCorrect(false);
                        } else {
                            MoHenApplication moHenApplication9 = MoHenApplication.moHenSelf;
                            if (Integer.parseInt(string2) != 1) {
                                z = false;
                            }
                            moHenApplication9.setFunctionHideCorrect(z);
                        }
                    } else if (string.equals(KEY_OPEN_LIVE)) {
                        if (string2 == null || string2.equals("") || string2.equalsIgnoreCase("null")) {
                            MoHenApplication.moHenSelf.setFunctionOpenLive(false);
                        } else {
                            MoHenApplication moHenApplication10 = MoHenApplication.moHenSelf;
                            if (Integer.parseInt(string2) != 1) {
                                z = false;
                            }
                            moHenApplication10.setFunctionOpenLive(z);
                        }
                    } else if (string.equals(KEY_APP)) {
                        MoHenApplication.moHenSelf.setFunctionApplication(jSONObject.toString());
                    } else if (string.equalsIgnoreCase(KEY_WIFI)) {
                        MoHenApplication.moHenSelf.setFunctionWifi(jSONObject.toString());
                    } else if (string.equalsIgnoreCase(KEY_BROWSER)) {
                        String string5 = jSONObject.getString("v1");
                        Log.d("johnson", "v1 is " + string5);
                        MoHenApplication.moHenSelf.setFunctionBrowser(string5);
                    } else if (string.equalsIgnoreCase(KEY_ILLEGAL_FILE)) {
                        MoHenApplication.moHenSelf.setFunctionIllegalFile(jSONObject.getString("v1"));
                    } else if (string.equalsIgnoreCase(KEY_DELETE_FILE)) {
                        if (string2 == null || string2.equals("") || string2.equalsIgnoreCase("null")) {
                            MoHenApplication.moHenSelf.setFunctionHasSetDeleteFile(false);
                        } else {
                            MoHenApplication.moHenSelf.setFunctionHasSetDeleteFile(Integer.parseInt(string2) == 1);
                        }
                        if (string3.startsWith("/")) {
                            MoHenApplication.moHenSelf.setFunctionDeleteFileConfig(string3.substring(1, string3.length()));
                        } else {
                            MoHenApplication.moHenSelf.setFunctionDeleteFileConfig(string3);
                        }
                        try {
                            MoHenApplication.moHenSelf.setFunctionDeleteCircle(Integer.parseInt(string4));
                        } catch (Exception unused) {
                            MoHenApplication.moHenSelf.setFunctionDeleteCircle(0);
                        }
                    } else if (string.equalsIgnoreCase(DynamicUrlUtils.SERVER_CONFIG_KEY)) {
                        if (string2 == null || string2.equals("") || string2.equalsIgnoreCase("null")) {
                            MoHenApplication.moHenSelf.setFunctionHasSetModuleAddr(false);
                        } else {
                            MoHenApplication moHenApplication11 = MoHenApplication.moHenSelf;
                            if (Integer.parseInt(string2) != 1) {
                                z = false;
                            }
                            moHenApplication11.setFunctionHasSetModuleAddr(z);
                        }
                        if (string3 == null || string3.equals("") || string3.equalsIgnoreCase("null")) {
                            MoHenApplication.moHenSelf.setFunctionModuleAddrData("");
                        } else {
                            MoHenApplication.moHenSelf.setFunctionModuleAddrData(string3);
                        }
                    } else if (string.equalsIgnoreCase(KEY_CLOSE_HUAWEI_MENU)) {
                        if (string2 == null || string2.equalsIgnoreCase("") || string2.equalsIgnoreCase("null")) {
                            MoHenApplication.moHenSelf.setFunctionCloseHuaweiMenu(false);
                        } else {
                            MoHenApplication moHenApplication12 = MoHenApplication.moHenSelf;
                            if (Integer.parseInt(string2) != 1) {
                                z = false;
                            }
                            moHenApplication12.setFunctionCloseHuaweiMenu(z);
                        }
                    } else if (string.equalsIgnoreCase(KEY_USE_WEN_XUE)) {
                        if (string2 == null || string2.equalsIgnoreCase("") || string2.equalsIgnoreCase("null")) {
                            MoHenApplication.moHenSelf.setFunctionUseWenXue(false);
                        } else {
                            MoHenApplication moHenApplication13 = MoHenApplication.moHenSelf;
                            if (Integer.parseInt(string2) != 1) {
                                z = false;
                            }
                            moHenApplication13.setFunctionUseWenXue(z);
                        }
                    } else if (string.equalsIgnoreCase(KEY_CLASS_CONTROL)) {
                        if (string2 == null || string2.equalsIgnoreCase("") || string2.equalsIgnoreCase("null")) {
                            MoHenApplication.moHenSelf.setFunctionClassControl(0);
                        } else {
                            MoHenApplication.moHenSelf.setFunctionClassControl(Integer.parseInt(string2));
                        }
                    } else if (string.equalsIgnoreCase(KEY_WRONG_BOOK_SWTICH)) {
                        if (string2 == null || string2.equalsIgnoreCase("") || string2.equalsIgnoreCase("null")) {
                            MoHenApplication.moHenSelf.setFunctionWrongBookSwitch(0);
                        } else {
                            MoHenApplication.moHenSelf.setFunctionWrongBookSwitch(Integer.parseInt(string2));
                        }
                    } else if (string.equalsIgnoreCase(KEY_VACATION_SHOW)) {
                        if (string2 == null || string2.equalsIgnoreCase("") || string2.equalsIgnoreCase("null")) {
                            MoHenApplication.moHenSelf.setFunctionVacationShow(0);
                        } else {
                            MoHenApplication.moHenSelf.setFunctionVacationShow(Integer.parseInt(string2));
                        }
                    } else if (string.equalsIgnoreCase(KEY_HAND_CORRECT)) {
                        if (string2 == null || string2.equalsIgnoreCase("") || string2.equalsIgnoreCase("null")) {
                            MoHenApplication.moHenSelf.setFunctionHandCorrect(0);
                        } else {
                            MoHenApplication.moHenSelf.setFunctionHandCorrect(Integer.parseInt(string2));
                        }
                    } else if (string.equalsIgnoreCase(KEY_VIDEO_SWITCH)) {
                        if (string2 == null || string2.equalsIgnoreCase("") || string2.equalsIgnoreCase("null")) {
                            MoHenApplication.moHenSelf.setFunctionVideoSwitch(0);
                        } else {
                            MoHenApplication.moHenSelf.setFunctionVideoSwitch(Integer.parseInt(string2));
                        }
                    } else if (string.equalsIgnoreCase(KEY_SHOW_DIRECT_CAR)) {
                        if (string2 == null || string2.equalsIgnoreCase("") || string2.equalsIgnoreCase("null")) {
                            MoHenApplication.moHenSelf.setFunctionShowDirectCar(0);
                        } else {
                            MoHenApplication.moHenSelf.setFunctionShowDirectCar(Integer.parseInt(string2));
                        }
                    } else if (string.equalsIgnoreCase(KEY_HIDE_WIFI_SETTINGS)) {
                        if (string2 == null || string2.equalsIgnoreCase("") || string2.equalsIgnoreCase("null")) {
                            MoHenApplication.moHenSelf.setFunctionHideWifiSettings(0);
                        } else {
                            MoHenApplication.moHenSelf.setFunctionHideWifiSettings(Integer.parseInt(string2));
                        }
                    } else if (string.equalsIgnoreCase(KEY_SHOW_VIDEO)) {
                        if (string2 == null || string2.equalsIgnoreCase("") || string2.equalsIgnoreCase("null")) {
                            MoHenApplication.moHenSelf.setFunctionShowVideo(0);
                        } else {
                            MoHenApplication.moHenSelf.setFunctionShowVideo(Integer.parseInt(string2));
                        }
                    } else if (string.equalsIgnoreCase(KEY_RESTRANT_DATE)) {
                        if (string2 == null || string2.equalsIgnoreCase("") || string2.equalsIgnoreCase("null")) {
                            MoHenApplication.moHenSelf.setFunctionRestrantDate(0);
                        } else {
                            MoHenApplication.moHenSelf.setFunctionRestrantDate(Integer.parseInt(string2));
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void resetDefineValue() {
        Log.d("johnson", "resetDefineValue");
        MoHenApplication.moHenSelf.setFunctionWifi("");
        MoHenApplication.moHenSelf.setFunctionBrowser("");
        MoHenApplication.moHenSelf.setFunctionIllegalFile("");
        MoHenApplication.moHenSelf.setFunctionHasSetDeleteFile(false);
        MoHenApplication.moHenSelf.setFunctionDeleteFileConfig("");
        MoHenApplication.moHenSelf.setFunctionDeleteCircle(0);
        MoHenApplication.moHenSelf.setFunctionCloseHuaweiMenu(false);
        MoHenApplication.moHenSelf.setFunctionUseWenXue(false);
        MoHenApplication.moHenSelf.setFunctionClassControl(0);
        MoHenApplication.moHenSelf.setFunctionWrongBookSwitch(0);
        MoHenApplication.moHenSelf.setFunctionVacationShow(0);
        MoHenApplication.moHenSelf.setFunctionVideoSwitch(0);
        MoHenApplication.moHenSelf.setFunctionHandCorrect(0);
        MoHenApplication.moHenSelf.setFunctionShowDirectCar(0);
        MoHenApplication.moHenSelf.setFunctionHideWifiSettings(0);
        MoHenApplication.moHenSelf.setFunctionShowVideo(0);
    }

    private static void resetAllValue() {
        MoHenApplication.moHenSelf.setSettingsLogo(0);
        MoHenApplication.moHenSelf.setFunctionSupportHomeModel(false);
        MoHenApplication.moHenSelf.setFunctionCircleLearn(false);
        MoHenApplication.moHenSelf.setFunctionDailyLearn(false);
        MoHenApplication.moHenSelf.setFunctionRelateHardware(false);
        MoHenApplication.moHenSelf.setFunctionSwitchSchool(false);
        MoHenApplication.moHenSelf.setFunctionCapClean(false);
        MoHenApplication.moHenSelf.setFunctionDongGuanResource(false);
        MoHenApplication.moHenSelf.setFunctionLockAccount(false);
        MoHenApplication.moHenSelf.setFunctionHideCorrect(false);
        MoHenApplication.moHenSelf.setFunctionOpenLive(false);
        MoHenApplication.moHenSelf.setFunctionApplication("");
        MoHenApplication.moHenSelf.setFunctionWifi("");
        MoHenApplication.moHenSelf.setFunctionBrowser("");
        MoHenApplication.moHenSelf.setFunctionIllegalFile("");
        MoHenApplication.moHenSelf.setFunctionHasSetDeleteFile(false);
        MoHenApplication.moHenSelf.setFunctionDeleteFileConfig("");
        MoHenApplication.moHenSelf.setFunctionDeleteCircle(0);
        MoHenApplication.moHenSelf.setFunctionHasSetModuleAddr(false);
        MoHenApplication.moHenSelf.setFunctionModuleAddrData("");
        MoHenApplication.moHenSelf.setFunctionCloseHuaweiMenu(false);
        MoHenApplication.moHenSelf.setFunctionUseWenXue(false);
        MoHenApplication.moHenSelf.setFunctionClassControl(0);
        MoHenApplication.moHenSelf.setFunctionShowDirectCar(0);
        MoHenApplication.moHenSelf.setFunctionShowVideo(0);
    }

    public static boolean isBroadcast_debug() {
        return broadcast_debug;
    }

    public static void setBroadcast_debug(boolean z) {
        broadcast_debug = z;
    }
}
