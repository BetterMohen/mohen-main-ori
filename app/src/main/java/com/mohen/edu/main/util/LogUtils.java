package com.mohen.edu.main.util;

import android.content.Context;
import android.os.Build;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import java.io.File;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes2.dex */
public class LogUtils {
    public static final String _KEY_DEVICE = "Device:";
    public static final String _KEY_MANUFACTURER = "Manufacturer:";
    public static final String _KEY_MODEL = "Model:";
    public static final String _KEY_PRODUCT = "Product:";
    public static final String _KEY_RELEASE = "Version:";
    public static final String _KEY_TIME = "TIME:";
    public static final int _TYPE_DEVICE = 1;
    public static final int _TYPE_MANUFACTURER = 3;
    public static final int _TYPE_MODEL = 0;
    public static final int _TYPE_PRODUCT = 2;
    public static final int _TYPE_RELEASE = 4;

    public static void saveLog(String str) {
        try {
            File file = new File(Configure.LOG_METE);
            if (file.exists()) {
                File[] fileArrListFiles = file.listFiles();
                for (int i = 0; i < fileArrListFiles.length; i++) {
                    if (!fileArrListFiles[i].getName().contains(DateUtil.getCurrentDate())) {
                        fileArrListFiles[i].delete();
                    }
                }
                File file2 = new File(Configure.LOG_METE + DateUtil.getCurrentDate() + ".log");
                if (!file2.exists()) {
                    file2.createNewFile();
                }
                FileUtil.writeLogToFile(file2.getPath(), getProductInfo(MoHenApplication.getContext()) + str + StringUtils.LF);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String getProductInfo(Context context) {
        StringBuilder sb = new StringBuilder();
        sb.append("Model:").append(getDeviceInfo(0)).append(StringUtils.LF).append("Device:").append(getDeviceInfo(1)).append(StringUtils.LF).append("Product:").append(getDeviceInfo(2)).append(StringUtils.LF).append("Manufacturer:").append(getDeviceInfo(3)).append(StringUtils.LF).append("Version:").append(VersionUtils.getVersionCode(context)).append(StringUtils.LF).append(_KEY_TIME).append(DateUtil.getCurrentDetailTime()).append(StringUtils.LF);
        return sb.toString();
    }

    private static String getDeviceInfo(int i) {
        if (i == 0) {
            return Build.MODEL.toString();
        }
        if (i == 1) {
            return Build.DEVICE.toString();
        }
        if (i == 2) {
            return Build.PRODUCT.toString();
        }
        if (i != 3) {
            return i != 4 ? "" : Build.VERSION.RELEASE.toString();
        }
        return Build.MANUFACTURER.toString();
    }
}
