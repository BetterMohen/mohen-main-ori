package com.mohen.edu.main.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.mohen.edu.main.core.DevicesModel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class UpgradeConfig {
    public static final String _INSTALL_ACTION = "android.intent.action.VIEW";
    public static final String _INSTALL_TYPE = "application/vnd.android.package-archive";
    public static final String _SELF_INSTALL_ACTION = "android.intent.action.VIEW.HIDE";
    public static final String _SELF_INSTALL_TYPE = "application/vnd.android.package-archive.perfect";
    private static List<String> packageNames = new ArrayList();
    private static List<String> appNames = new ArrayList();
    private static List<String> versionNames = new ArrayList();
    public static boolean openLearnCircle = false;

    public static void init(Context context) {
        packageNames.clear();
        appNames.clear();
        versionNames.clear();
        packageNames.add("com.mohen.edu.store");
        packageNames.add("com.mohen.edu.apps2");
        packageNames.add("com.mohen.edu.videoplayer");
        packageNames.add("com.mohen.thinkmap");
        packageNames.add("com.mohen.edu.main");
        appNames.add("资源中心程序");
        appNames.add("百宝箱程序");
        appNames.add("播放器程序");
        appNames.add("思维导图程序");
        appNames.add("学生端主程序");
        versionNames.add("store");
        versionNames.add("apps");
        versionNames.add("videoplayer");
        versionNames.add("Foxconn4.4");
        versionNames.add(getVersionName(context, "com.mohen.edu.main"));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    private static String getVersionName(Context context, String str) {
        for (PackageInfo packageInfo : context.getPackageManager().getInstalledPackages(0)) {
            if (packageInfo.packageName.equals(str)) {
                if (packageInfo == null) {
                    return "";
                }
                return packageInfo.versionName;
            }
        }
        packageInfo = null;
        if (packageInfo == null) {
            return "";
        }
        return packageInfo.versionName;
    }

    public static List<String> getPackageNames() {
        return packageNames;
    }

    public static List<String> getAppNames() {
        return appNames;
    }

    public static List<String> getVersionNames() {
        return versionNames;
    }

    public static String getInstallAction() {
        return isNeedUseDefineParams() ? _SELF_INSTALL_ACTION : _INSTALL_ACTION;
    }

    public static String getInstallType() {
        return isNeedUseDefineParams() ? _SELF_INSTALL_TYPE : _INSTALL_TYPE;
    }

    private static boolean isNeedUseDefineParams() {
        return (DevicesModel.getDeviceStyle() == 10 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 13 || DevicesModel.getDeviceStyle() == 14 || DevicesModel.getDeviceStyle() == 24) ? false : true;
    }
}
