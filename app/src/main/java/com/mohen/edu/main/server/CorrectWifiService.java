package com.mohen.edu.main.server;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.R;
import com.mohen.edu.main.action.SysInfo;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.client.MoHenHttpClient;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.core.ServerConfigInfo;
import com.mohen.edu.main.database.entity.User;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.wifi.WifiUtils;
import com.mohen.edu.main.wifi.wifiConnect.ConnectionErrorCode;
import com.mohen.edu.main.wifi.wifiConnect.ConnectionSuccessListener;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CorrectWifiService extends Service {
    public static final String BROADCAST_TEMP_CLOSE = "broadcast_temp_close";
    public static final int MSG_START_FORBID = 0;
    private static final String NOTIFICATION_ID = "channedId";
    private static final String NOTIFICATION_NAME = "channedId";
    public static final String TAG = "ManagerJohnson";
    private IntentFilter mFilter;
    private WifiManager mWifiManager;
    private NotificationManager notificationManager;
    private UserInfo user;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.server.CorrectWifiService.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                Log.d(CorrectWifiService.TAG, "will forbidUser");
                CorrectWifiService.this.forbidUser();
            }
        }
    };
    private BroadcastReceiver mBroadcastReceiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.server.CorrectWifiService.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().toString().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                CorrectWifiService.this.execute();
                return;
            }
            if (intent.getAction().toString().equals(CorrectWifiService.BROADCAST_TEMP_CLOSE)) {
                try {
                    CorrectWifiService correctWifiService = CorrectWifiService.this;
                    correctWifiService.unregisterReceiver(correctWifiService.mBroadcastReceiver);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    };

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            this.notificationManager = (NotificationManager) getSystemService("notification");
            this.notificationManager.createNotificationChannel(new NotificationChannel("channedId", "channedId", 4));
            startForeground(1, getNotification());
        }
    }

    private Notification getNotification() {
        Notification.Builder contentText = new Notification.Builder(this).setSmallIcon(R.drawable.ic_launcher_background).setContentTitle(getString(R.string.service_title)).setContentText(getString(R.string.service_running));
        if (Build.VERSION.SDK_INT >= 26) {
            contentText.setChannelId("channedId");
        }
        return contentText.build();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        Log.d(TAG, "CorrectWifiService onStartCommand~");
        Cursor cursorQuery = getContentResolver().query(Uri.parse(User.userContent), null, null, null, null);
        if (cursorQuery.getCount() == 0) {
            if (!cursorQuery.isClosed()) {
                cursorQuery.close();
            }
            MoHenApplication.moHenSelf.executeLogout();
        } else {
            cursorQuery.moveToFirst();
            this.user = new UserInfo(cursorQuery);
            if (!cursorQuery.isClosed()) {
                cursorQuery.close();
            }
        }
        this.mWifiManager = (WifiManager) getSystemService(SysInfo._NAME_WIFI);
        IntentFilter intentFilter = new IntentFilter();
        this.mFilter = intentFilter;
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        this.mFilter.addAction(BROADCAST_TEMP_CLOSE);
        registerReceiver(this.mBroadcastReceiver, this.mFilter);
        WifiUtils.enableLog(true);
        execute();
        return super.onStartCommand(intent, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void execute() {
        Log.d(TAG, "has wifi connected");
        WifiInfo connectionInfo = this.mWifiManager.getConnectionInfo();
        String strReplace = connectionInfo.getSSID().replace("\"", "");
        Log.d(TAG, "ssid is " + strReplace + ", ID is " + connectionInfo.getNetworkId());
        if (strReplace.contains("unkonwn")) {
            Log.d(TAG, "not connect wifi");
        } else {
            checkWifi(strReplace);
        }
        checkSchoolOrHome();
    }

    private void checkWifi(String str) {
        Log.d(TAG, "checkWifi");
        try {
            String functionWifi = MoHenApplication.moHenSelf.getFunctionWifi();
            if (functionWifi.equalsIgnoreCase("")) {
                return;
            }
            Log.d(TAG, "config is not null");
            JSONObject jSONObject = new JSONObject(functionWifi);
            if (jSONObject.getString("name").equalsIgnoreCase(ServerConfigInfo.KEY_WIFI)) {
                JSONArray jSONArray = new JSONArray(jSONObject.getString("v1"));
                for (int i = 0; i < jSONArray.length(); i++) {
                    String string = jSONArray.getJSONObject(i).getString("classid");
                    final String string2 = jSONArray.getJSONObject(i).getString("wifiName");
                    String string3 = jSONArray.getJSONObject(i).getString(Configure.SharedPreferencesKeys.PASSWORD);
                    Log.d(TAG, "class is " + string + ", server set wifiName is " + string2 + ", password is " + string3);
                    UserInfo userInfo = this.user;
                    if (userInfo != null && string.equalsIgnoreCase(userInfo.getUserClassId())) {
                        Log.d(TAG, "server set wifiName is " + string2 + ", ssid is " + str);
                        if (!string2.equals(str)) {
                            if (isScanDefineWifiExist(string2)) {
                                Log.d(TAG, "exist wifi " + string2 + ", will try to connect " + string2);
                                if (DevicesModel.getDeviceStyle() == 31) {
                                    sendM5BoardBroadcast(1, string2, string3);
                                }
                                WifiUtils.withContext(this).connectWith(string2, string3).setTimeout(15000L).onConnectionResult(new ConnectionSuccessListener() { // from class: com.mohen.edu.main.server.CorrectWifiService.3
                                    @Override // com.mohen.edu.main.wifi.wifiConnect.ConnectionSuccessListener
                                    public void success() {
                                        Log.d(CorrectWifiService.TAG, "connect " + string2 + " success");
                                    }

                                    @Override // com.mohen.edu.main.wifi.wifiConnect.ConnectionSuccessListener
                                    public void failed(ConnectionErrorCode connectionErrorCode) {
                                        Log.d(CorrectWifiService.TAG, "connect fail " + connectionErrorCode.toString());
                                    }
                                }).start();
                            } else if (DevicesModel.getDeviceStyle() == 31) {
                                sendM5BoardBroadcast(0, "", "");
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void forbidUser() {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.view_lock_user, (ViewGroup) null);
        Log.d(TAG, "application will add lock view");
        MoHenApplication moHenApplication = MoHenApplication.moHenSelf;
        MoHenApplication.addWrongWifiLockViewToScreen(viewInflate);
    }

    private boolean isScanDefineWifiExist(String str) {
        List<ScanResult> scanResults = this.mWifiManager.getScanResults();
        for (int i = 0; i < scanResults.size(); i++) {
            Log.d(TAG, "scan wifi ssid is " + scanResults.get(i).SSID);
            if (str.equals(scanResults.get(i).SSID)) {
                return true;
            }
        }
        return false;
    }

    private void sendM5BoardBroadcast(int i, String str, String str2) {
        ComponentName componentName = new ComponentName(Configure.COMPONENT_NAME, "com.mohen.edu.setting.broadcast.WIFI_CONNECT");
        Intent intent = new Intent();
        intent.setComponent(componentName);
        intent.putExtra("wifiInfo", i + "/" + str + "/" + str2);
        sendBroadcast(intent);
    }

    private void checkSchoolOrHome() {
        if (this.user == null) {
            return;
        }
        MoHenApplication.moHenSelf.setStudentLoginRange(1);
        sendBroadcast(new Intent(Configure.BroadcastKey.BROADCAST_UPDATE_LOGIN_RANGE));
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", "School");
        requestParams.put("mode", "getTime");
        requestParams.put("key", this.user.getUserKey());
        MoHenHttpClient.okHttpGet(ImportantUrl.getAddressPreURL(), requestParams, new MoHenHttpClient.OkHttpCallBack() { // from class: com.mohen.edu.main.server.CorrectWifiService.4
            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onResponse(String str, String str2) {
                Log.d("johnson", "getTime success, will send boradcast BROADCAST_UPDATE_LOGIN_RANGE");
                MoHenApplication.moHenSelf.setStudentLoginRange(0);
                CorrectWifiService.this.sendBroadcast(new Intent(Configure.BroadcastKey.BROADCAST_UPDATE_LOGIN_RANGE));
            }

            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onFailure(String str, String str2) {
                Log.d("johnson", "getTime fail, will send broadcast BROADCAST_UPDATE_LOGIN_RANGE");
                MoHenApplication.moHenSelf.setStudentLoginRange(1);
                CorrectWifiService.this.sendBroadcast(new Intent(Configure.BroadcastKey.BROADCAST_UPDATE_LOGIN_RANGE));
            }
        });
    }

    @Override // android.app.Service
    public void onDestroy() {
        try {
            unregisterReceiver(this.mBroadcastReceiver);
        } catch (Exception e) {
            e.printStackTrace();
        }
        super.onDestroy();
    }
}
