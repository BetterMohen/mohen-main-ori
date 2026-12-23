package com.mohen.edu.main.server;

import android.app.ActivityManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import com.mohen.edu.main.CryActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.database.entity.DbManager;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public class ForbidActivityService extends Service {
    private static final String NOTIFICATION_ID = "channedId";
    private static final String NOTIFICATION_NAME = "channedId";
    private String curActivity;
    private String curPackage;
    private List<String> forbidList;
    private DbManager mDbManager;
    private IntentFilter mFilter;
    private ActivityManager mManager;
    private NotificationManager notificationManager;
    private boolean isScreenOn = true;
    Timer timer = new Timer();
    TimerTask task = new TimerTask() { // from class: com.mohen.edu.main.server.ForbidActivityService.1
        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (ForbidActivityService.this.isScreenOn()) {
                ForbidActivityService.this.checkActivity();
            }
        }
    };
    private BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.server.ForbidActivityService.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().toString().equals("android.intent.action.SCREEN_ON")) {
                Log.d("johnson", "action screen on");
                ForbidActivityService.this.setScreenOn(true);
            } else if (intent.getAction().toString().equals("android.intent.action.SCREEN_OFF")) {
                Log.d("johnson", "action screen off");
                ForbidActivityService.this.setScreenOn(false);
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
        this.mManager = (ActivityManager) getSystemService("activity");
        DbManager dbManager = DbManager.getInstance(this);
        this.mDbManager = dbManager;
        this.forbidList = dbManager.getAllForbidData();
        this.timer.schedule(this.task, 0L, 500L);
        IntentFilter intentFilter = new IntentFilter();
        this.mFilter = intentFilter;
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        this.mFilter.addAction("android.intent.action.SCREEN_OFF");
        registerReceiver(this.mReceiver, this.mFilter);
        return super.onStartCommand(intent, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkActivity() {
        this.curPackage = this.mManager.getRunningTasks(1).get(0).topActivity.getPackageName();
        String className = this.mManager.getRunningTasks(1).get(0).topActivity.getClassName();
        this.curActivity = className;
        if (isCurrentActivityNeedForbid(className)) {
            forceStopPackage(this.curPackage);
            Intent intent = new Intent(this, (Class<?>) CryActivity.class);
            intent.setFlags(268435456);
            startActivity(intent);
        }
    }

    private void forceStopPackage(String str) {
        try {
            Method declaredMethod = this.mManager.getClass().getDeclaredMethod("forceStopPackage", String.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(this.mManager, str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean isCurrentActivityNeedForbid(String str) {
        if (str.equalsIgnoreCase("com.google.android.apps.inputmethod.libs.framework.core.LicenseActivity")) {
            return true;
        }
        List<String> list = this.forbidList;
        if (list != null && list.size() != 0) {
            for (int i = 0; i < this.forbidList.size(); i++) {
                if (str.trim().equalsIgnoreCase(this.forbidList.get(i).trim())) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isScreenOn() {
        return this.isScreenOn;
    }

    public void setScreenOn(boolean z) {
        this.isScreenOn = z;
    }

    @Override // android.app.Service
    public void onDestroy() {
        try {
            this.timer.cancel();
            unregisterReceiver(this.mReceiver);
        } catch (Exception e) {
            e.printStackTrace();
        }
        super.onDestroy();
    }
}
