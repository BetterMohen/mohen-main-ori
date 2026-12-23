package com.mohen.edu.main.core;

import com.mohen.edu.main.application.MoHenApplication;

/* JADX INFO: loaded from: classes.dex */
public class ImportantUrl {
    public static String getCloudAddressPreURL() {
        return "https://cloud.mo-hen.com/cloud/mpcmd.ashx";
    }

    public static String getCloudAddressPreUrl2() {
        return "https://www.wuhen-weike.com/cloud/mpcmd.ashx";
    }

    public static String getEncoderCloudAddressPreURL() {
        return "https://www.wuhen-weike.com/mhphone/mpcmd.ashx";
    }

    public static String getAddressPreURL() {
        return MoHenApplication.moHenSelf.getServerAddressPrelude() + "/home/mpcmd.ashx";
    }

    public static String getVPNAddressPreURL() {
        return MoHenApplication.moHenSelf.getVPNServerAddressPredule() + "/" + MoHenApplication.moHenSelf.getVPNServerDomin() + "/home/mpcmd.ashx";
    }

    private static String getCommonTaiWKPreUrl() {
        return MoHenApplication.moHenSelf.getServerAddressPrelude() + "/home/ResCenter/index.html";
    }

    private static String getVPNTaiWKPreUrl() {
        return MoHenApplication.moHenSelf.getVPNServerAddressPredule() + "/" + MoHenApplication.moHenSelf.getVPNServerDomin() + "/home/ResCenter/index.html";
    }

    public static String getAddressPreURLDefine() {
        return MoHenApplication.moHenSelf.getServerAddressPrelude() + "/" + MoHenApplication.moHenSelf.getApplicationSettingsName() + "/mpcmd.ashx";
    }

    public static String getVPNAddressPreURLDefine() {
        return MoHenApplication.moHenSelf.getVPNServerAddressPredule() + "/" + MoHenApplication.moHenSelf.getVPNServerDomin() + "/" + MoHenApplication.moHenSelf.getApplicationSettingsName() + "/mpcmd.ashx";
    }

    @Deprecated
    public static String getSelfTaiPreUrl() {
        return MoHenApplication.moHenSelf.getServerAddressPrelude() + "/home/ResCenter/index.html";
    }

    public static String getActualSelfTaiPreUrl() {
        if (MoHenApplication.moHenSelf.getStudentLoginRange() == 1) {
            return getVPNTaiWKPreUrl();
        }
        if (MoHenApplication.moHenSelf.getStudentLoginRange() == 0) {
            return getCommonTaiWKPreUrl();
        }
        return getCommonTaiWKPreUrl();
    }

    public static String getActualAddressPreURL() {
        if (MoHenApplication.moHenSelf.getStudentLoginRange() == 1) {
            return getVPNAddressPreURLDefine();
        }
        if (MoHenApplication.moHenSelf.getStudentLoginRange() == 0) {
            return getAddressPreURL();
        }
        return getAddressPreURL();
    }

    public static String getGuidanceUrlPre() {
        if (MoHenApplication.moHenSelf.getStudentLoginRange() == 1) {
            return MoHenApplication.moHenSelf.getVPNServerAddressPredule() + "/" + MoHenApplication.moHenSelf.getVPNServerDomin() + "/home/guider/running_student/index.html";
        }
        if (MoHenApplication.moHenSelf.getStudentLoginRange() == 0) {
            return MoHenApplication.moHenSelf.getServerAddressPrelude() + "/home/guider/running_student/index.html";
        }
        return MoHenApplication.moHenSelf.getServerAddressPrelude() + "/home/guider/running_student/index.html";
    }

    public static String getActualStudentAchievementPreUrl() {
        if (MoHenApplication.moHenSelf.getStudentLoginRange() == 1) {
            return MoHenApplication.moHenSelf.getVPNServerAddressPredule() + "/" + MoHenApplication.moHenSelf.getVPNServerDomin() + "/home/score-view/";
        }
        if (MoHenApplication.moHenSelf.getStudentLoginRange() == 0) {
            return MoHenApplication.moHenSelf.getServerAddressPrelude() + "/" + MoHenApplication.moHenSelf.getApplicationSettingsName() + "/score-view/";
        }
        return MoHenApplication.moHenSelf.getServerAddressPrelude() + "/" + MoHenApplication.moHenSelf.getApplicationSettingsName() + "/score-view/";
    }

    public static String getActualTeacherPreURL(String str) {
        return "http://" + str + ":21332/" + MoHenApplication.moHenSelf.getApplicationSettingsName() + "/mpcmd.ashx";
    }

    public static String getPhotoAddressPreDefine() {
        if (MoHenApplication.moHenSelf.getStudentLoginRange() == 1) {
            return MoHenApplication.moHenSelf.getVPNServerAddressPredule() + "/" + MoHenApplication.moHenSelf.getVPNServerDomin() + "/" + MoHenApplication.moHenSelf.getApplicationSettingsName() + "/";
        }
        if (MoHenApplication.moHenSelf.getStudentLoginRange() == 0) {
            return MoHenApplication.moHenSelf.getServerAddressPrelude() + "/" + MoHenApplication.moHenSelf.getApplicationSettingsName() + "/";
        }
        return MoHenApplication.moHenSelf.getServerAddressPrelude() + "/" + MoHenApplication.moHenSelf.getApplicationSettingsName() + "/";
    }
}
