package com.mohen.edu.main.action;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.wifi.WifiManager;
import android.os.Environment;
import android.os.StatFs;
import android.util.Log;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.database.entity.SysInfoEntity;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.SystemPropertiesUtil;
import com.mohen.edu.main.util.VersionUtils;
import java.text.DecimalFormat;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class SysInfo {
    public static final String _NAME_BATTERY = "battery";
    public static final String _NAME_DEVICE_TYPE = "device_style";
    public static final String _NAME_LAUNCHER_VERSION = "version";
    public static final String _NAME_STOREAGE = "storage";
    public static final String _NAME_TEACHER_ID = "teacherId";
    public static final String _NAME_TIME = "time";
    public static final String _NAME_TOTAL_STORAGE = "total_storage";
    public static final String _NAME_WIFI = "wifi";

    public static String getCurrentBattery(Context context) {
        try {
            Intent intentRegisterReceiver = context.getApplicationContext().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            return ((intentRegisterReceiver.getIntExtra("level", 0) * 100) / intentRegisterReceiver.getIntExtra("scale", 100)) + "";
        } catch (Exception e) {
            e.printStackTrace();
            return "battery exception";
        }
    }

    public static String getSDTotalSize() {
        try {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            long blockSize = statFs.getBlockSize();
            Log.d("johnson", "blockSize is " + blockSize);
            long blockCount = statFs.getBlockCount();
            Log.d("johnson", "totalBlock is " + blockCount);
            long j = ((blockCount * blockSize) / 1024) / 1024;
            Log.d("johnson", "total is " + j);
            return Float.parseFloat(new DecimalFormat("#.00").format(j / 1024.0f)) + "G";
        } catch (Exception e) {
            e.printStackTrace();
            return "Total Storage: exception";
        }
    }

    public static String getAvailableSize() {
        try {
            if (!"mounted".equals(Environment.getExternalStorageState())) {
                return "Left Storage: not mounted";
            }
            if (!Environment.getExternalStorageDirectory().canWrite()) {
                return "Left Storage: no permission write";
            }
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return Float.parseFloat(new DecimalFormat("#.00").format((((((long) statFs.getBlockSize()) * ((long) statFs.getAvailableBlocks())) / 1024) / 1024) / 1024.0f)) + "G";
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return "Left Storage: exception";
        }
    }

    public static String getConnectWifiSsid(Context context) {
        return ((WifiManager) context.getSystemService(_NAME_WIFI)).getConnectionInfo().getSSID();
    }

    public static String getDeviceType() {
        return SystemPropertiesUtil.getSystemPropString("ro.product.model", DevicesModel._FOXCONN_4_4_SIGN);
    }

    public static String getLauncherVersion(Context context) {
        return VersionUtils.getVersionCode(context) + "";
    }

    public static void saveSysInfo(final Context context, final String str) {
        new Thread(new Runnable() { // from class: com.mohen.edu.main.action.SysInfo.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("time", DateUtil.getCurrentDetailTime());
                    jSONObject.put(SysInfo._NAME_BATTERY, SysInfo.getCurrentBattery(context));
                    jSONObject.put(SysInfo._NAME_TOTAL_STORAGE, SysInfo.getSDTotalSize());
                    jSONObject.put(SysInfo._NAME_STOREAGE, SysInfo.getAvailableSize());
                    jSONObject.put(SysInfo._NAME_WIFI, SysInfo.getConnectWifiSsid(context));
                    jSONObject.put(SysInfo._NAME_DEVICE_TYPE, SysInfo.getDeviceType());
                    jSONObject.put(SysInfo._NAME_LAUNCHER_VERSION, SysInfo.getLauncherVersion(context));
                    jSONObject.put(SysInfo._NAME_TEACHER_ID, str);
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("data", jSONObject.toString());
                    context.getContentResolver().insert(SysInfoEntity.CONTENT_URI, contentValues);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }
}
