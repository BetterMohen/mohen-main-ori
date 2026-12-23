package com.mohen.edu.main.util;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.util.Log;
import com.mohen.edu.main.action.SysInfo;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.URL;
import java.util.Collections;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class NetStatusHelper {
    private Activity activty;

    public NetStatusHelper(Activity activity) {
        this.activty = activity;
    }

    public boolean checkNetStatus(boolean z) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.activty.getSystemService("connectivity")).getActiveNetworkInfo();
        boolean zIsAvailable = activeNetworkInfo != null ? activeNetworkInfo.isAvailable() : false;
        if (!zIsAvailable && z) {
            AlertDialog.Builder message = new AlertDialog.Builder(this.activty).setTitle("没有可用的网络").setMessage("是否对网络进行设置?");
            message.setPositiveButton("是", new DialogInterface.OnClickListener() { // from class: com.mohen.edu.main.util.NetStatusHelper.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    Intent intent = new Intent("/");
                    intent.setComponent(new ComponentName("com.android.settings", "com.android.settings.WirelessSettings"));
                    intent.setAction(UpgradeConfig._INSTALL_ACTION);
                    NetStatusHelper.this.activty.startActivityForResult(intent, 0);
                }
            });
            message.setNegativeButton("否", new DialogInterface.OnClickListener() { // from class: com.mohen.edu.main.util.NetStatusHelper.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.cancel();
                }
            });
            message.show();
        }
        return zIsAvailable;
    }

    public static String getMacFromHardware() {
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (networkInterface.getName().equalsIgnoreCase("wlan0")) {
                    byte[] hardwareAddress = networkInterface.getHardwareAddress();
                    if (hardwareAddress == null) {
                        return "";
                    }
                    StringBuilder sb = new StringBuilder();
                    for (byte b : hardwareAddress) {
                        sb.append(String.format("%02X:", Byte.valueOf(b)));
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    return sb.toString();
                }
            }
            return "02:00:00:00:00:00";
        } catch (Exception e) {
            e.printStackTrace();
            return "02:00:00:00:00:00";
        }
    }

    public static boolean isIpReachable(String str) {
        try {
            return InetAddress.getByName(str).isReachable(3000);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean isServerIpReachable(String str) {
        Log.d("johnson", "server addr is " + str);
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setConnectTimeout(5000);
            httpURLConnection.setRequestMethod("GET");
            return httpURLConnection.getResponseCode() == 200;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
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

    public static boolean isWifiEnabledAndConnected(Context context) {
        ConnectivityManager connectivityManager;
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        if (!((WifiManager) context.getSystemService(SysInfo._NAME_WIFI)).isWifiEnabled() || (activeNetwork = (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")).getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return false;
        }
        return networkCapabilities.hasTransport(1);
    }
}
