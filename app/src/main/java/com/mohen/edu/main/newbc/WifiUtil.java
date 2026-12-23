package com.mohen.edu.main.newbc;

import android.content.Context;
import android.net.wifi.WifiManager;
import com.mohen.edu.main.action.SysInfo;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class WifiUtil {
    private static final String TAG = "LocationUtils";
    private static volatile WifiUtil instance;
    private Context mContext;
    private WifiManager mWifiManager;

    private WifiUtil(Context context) {
        this.mContext = context;
        this.mWifiManager = (WifiManager) context.getApplicationContext().getSystemService(SysInfo._NAME_WIFI);
    }

    public static WifiUtil getInstance(Context context) {
        if (instance == null) {
            synchronized (WifiUtil.class) {
                if (instance == null) {
                    instance = new WifiUtil(context);
                }
            }
        }
        return instance;
    }

    public boolean isWifiApEnabled() {
        try {
            Method method = this.mWifiManager.getClass().getMethod("isWifiApEnabled", new Class[0]);
            method.setAccessible(true);
            return ((Boolean) method.invoke(this.mWifiManager, new Object[0])).booleanValue();
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public String getLocalIPAddress() {
        return intToIp(this.mWifiManager.getConnectionInfo().getIpAddress());
    }

    public String getServerIPAddress() {
        return intToIp(this.mWifiManager.getDhcpInfo().gateway);
    }

    private static String intToIp(int i) {
        return (i & 255) + LatexConstant.DECIMAL_POINT + ((i >> 8) & 255) + LatexConstant.DECIMAL_POINT + ((i >> 16) & 255) + LatexConstant.DECIMAL_POINT + ((i >> 24) & 255);
    }
}
