package com.mohen.edu.main.util;

import android.util.Log;
import com.mohen.edu.main.net.NetConfig;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class SystemPropertiesUtil {
    public static final String TESTKEY = "persist.fwlog.enable";
    private static Method getBooleanPropMethod = null;
    private static Method getStringPropMethod = null;
    public static final String lockAndBroadcastKey = "ro.sethome.value";

    public static String getSystemPropString(String str, String str2) {
        try {
            if (getStringPropMethod == null) {
                getStringPropMethod = Class.forName("android.os.SystemProperties").getMethod(NetConfig.MODULE_FILE_MODE_KEY, String.class, String.class);
            }
            return (String) getStringPropMethod.invoke(null, str, str2);
        } catch (Exception e) {
            Log.e("johnson", "Reflect error: " + e.toString());
            return str2;
        }
    }

    public static boolean getSystemPropBoolean(String str, boolean z) {
        try {
            if (getBooleanPropMethod == null) {
                getBooleanPropMethod = Class.forName("android.os.SystemProperties").getMethod("getBoolean", String.class, Boolean.TYPE);
            }
            return ((Boolean) getBooleanPropMethod.invoke(null, str, Boolean.valueOf(z))).booleanValue();
        } catch (Exception e) {
            Log.e("johnson", "Reflect error: " + e.toString());
            return z;
        }
    }

    public static void setSystemPro(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            cls.getMethod("set", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
