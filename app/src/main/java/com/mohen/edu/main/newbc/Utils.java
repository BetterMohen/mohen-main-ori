package com.mohen.edu.main.newbc;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class Utils {
    public static String getVersionName(Context context) {
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            return (str == null || str.length() <= 0) ? "" : str;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    public static int getVersionCode(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    public static boolean isIP(String str) {
        if (str.length() < 7 || str.length() > 15) {
            return false;
        }
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length != 4) {
            return false;
        }
        for (int i = 0; i < 4; i++) {
            if (!isNUM(strArrSplit[i]) || strArrSplit[i].length() == 0 || Integer.parseInt(strArrSplit[i]) > 255 || Integer.parseInt(strArrSplit[i]) < 0) {
                return false;
            }
        }
        return true;
    }

    private static boolean isNUM(String str) {
        return Pattern.compile("[0-9]*").matcher(str).matches();
    }
}
