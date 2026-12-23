package com.mohen.edu.main.server;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.telephony.TelephonyManager;
import android.util.Log;
import com.mohen.edu.main.R;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.phone.PhoneHelper;
import com.mohen.edu.main.phone.PhoneUtils;

/* JADX INFO: loaded from: classes.dex */
public class CheckPhoneNumberService extends Service {
    public static final String ACTION_SIM_STATE_CHANGED = "android.intent.action.SIM_STATE_CHANGED";
    private static final String NOTIFICATION_ID = "channedId";
    private static final String NOTIFICATION_NAME = "channedId";
    private IntentFilter mFilter;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.server.CheckPhoneNumberService.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                CheckPhoneNumberService.this.receiveMessageToCheckICCID();
            }
        }
    };
    private DbManager mManager;
    private PhoneHelper mPhoneHelper;
    private MyBroadcastReceiver mReceiver;
    private NotificationManager notificationManager;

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
        Log.d("johnson", "CheckPhoneNumberService onStartCommand");
        this.mManager = DbManager.getInstance(this);
        IntentFilter intentFilter = new IntentFilter();
        this.mFilter = intentFilter;
        intentFilter.addAction(ACTION_SIM_STATE_CHANGED);
        MyBroadcastReceiver myBroadcastReceiver = new MyBroadcastReceiver();
        this.mReceiver = myBroadcastReceiver;
        registerReceiver(myBroadcastReceiver, this.mFilter);
        PhoneHelper phoneHelper = new PhoneHelper(this);
        this.mPhoneHelper = phoneHelper;
        phoneHelper.setPhoneUtilCallback(new PhoneHelper.PhoneUtilCallback() { // from class: com.mohen.edu.main.server.CheckPhoneNumberService.2
            @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
            public void clearPhoneIccidInfo(boolean z, String str) {
            }

            @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
            public void setIMEIResult(boolean z, String str) {
            }

            @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
            public void updatePhoneInfoFail(String str) {
            }

            @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
            public void updatePhoneInfoSuccess() {
            }

            @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
            public void getMyPhoneICCID(boolean z, String str) {
                Log.d("johnson", "getMyPhoneICCID SIM iccid is " + PhoneUtils.getICCID(CheckPhoneNumberService.this));
                if (z) {
                    if (PhoneUtils.getICCID(CheckPhoneNumberService.this).equalsIgnoreCase(str)) {
                        Log.d("johnson", "getMyPhoneIccid is same with sim iccid");
                        if (MoHenApplication.moHenSelf.getMyInfo() != null) {
                            CheckPhoneNumberService.this.mPhoneHelper.updatePhoneInfos(MoHenApplication.moHenSelf.getMyInfo().getUserKey(), MoHenApplication.moHenSelf.getSchoolId());
                            return;
                        }
                        return;
                    }
                    Log.d("johnson", "getMyPhoneIccid not same with sim iccid");
                    if (MoHenApplication.moHenSelf.getMyInfo() != null) {
                        CheckPhoneNumberService.this.mPhoneHelper.checkAccountByICCID(MoHenApplication.moHenSelf.getMyInfo().getUserKey(), PhoneUtils.getICCID(CheckPhoneNumberService.this));
                    }
                }
            }

            @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
            public void hasSetIMEI(boolean z, String str) {
                Log.d("johnson", "hasSetIMEI " + z + ", reason is " + str);
                if (!z || MoHenApplication.moHenSelf.getMyInfo() == null) {
                    return;
                }
                CheckPhoneNumberService.this.mPhoneHelper.getBindICCID(MoHenApplication.moHenSelf.getMyInfo().getUserKey());
            }

            @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
            public void getIMEIAccountResult(boolean z, String str) {
                Log.d("johnson", "getIMEIAccountResult " + z + ", data is " + str);
                MoHenApplication.moHenSelf.showToast("系统检查到您的卡与登录的账号不匹配，请更换SIM卡或重新登录正确的账号");
                MoHenApplication.moHenSelf.setPhoneUserKey(MoHenApplication.moHenSelf.getMyInfo().getUserKey());
                if (z) {
                    MoHenApplication.moHenSelf.setPhoneLogoutMessage(MoHenApplication.moHenSelf.getVPNServerDomin() + "#" + str);
                    MoHenApplication.moHenSelf.executeLogout();
                    return;
                }
                MoHenApplication.moHenSelf.executeLogout();
            }
        });
        return super.onStartCommand(intent, i, i2);
    }

    class MyBroadcastReceiver extends BroadcastReceiver {
        MyBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Log.d("johnson", "receive broadcast " + intent.getAction().toString());
            if (intent.getAction().equalsIgnoreCase(CheckPhoneNumberService.ACTION_SIM_STATE_CHANGED)) {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                int simState = telephonyManager.getSimState(0);
                int simState2 = telephonyManager.getSimState(1);
                Log.d("johnson", "current state1 is " + simState + ", state2 is " + simState2);
                if (simState == 5) {
                    CheckPhoneNumberService.this.mHandler.sendEmptyMessageDelayed(0, 1000L);
                } else {
                    Log.d("johnson", "sim 1 is invalid");
                }
                if (simState2 == 5) {
                    CheckPhoneNumberService.this.mHandler.sendEmptyMessageDelayed(0, 1000L);
                } else {
                    Log.d("johnson", "sim 2 is invalid");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void receiveMessageToCheckICCID() {
        try {
            Log.d("johnson", "sim 2 is OK");
            boolean zIsTowSimCardExist = PhoneUtils.isTowSimCardExist(this);
            Log.d("johnson", "exist two sim card " + zIsTowSimCardExist);
            Log.d("johnson", "iccid is " + PhoneUtils.getICCID(this));
            if (zIsTowSimCardExist) {
                MoHenApplication.moHenSelf.showToast("系统不允许插入两张SIM卡，请知悉");
                MoHenApplication.moHenSelf.executeLogout();
            } else {
                getLoginUserPhoneNumber();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void getLoginUserPhoneNumber() {
        Log.d("johnson", "getLoginUserPhoneNumber");
        if (MoHenApplication.moHenSelf.getMyInfo() != null) {
            this.mPhoneHelper.checkHasSetImei(MoHenApplication.moHenSelf.getMyInfo().getUserKey());
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        unregisterReceiver(this.mReceiver);
        super.onDestroy();
    }
}
