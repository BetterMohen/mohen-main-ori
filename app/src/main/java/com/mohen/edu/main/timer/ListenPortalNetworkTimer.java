package com.mohen.edu.main.timer;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.util.EnvironmentUtils;
import com.mohen.edu.main.util.ToolsUtil;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
public class ListenPortalNetworkTimer {
    public static final int MSG_CHECK_APPLICATION = 10;
    public static final int MSG_CHECK_WIFI_EXCEPTION = -1;
    public static final int MSG_WIFI_NOT_SET_PORTAL = 1;
    public static final int MSG_WIFI_SET_PROTAL = 0;
    private ActivityManager am;
    private Context mContext;
    private EnvironmentUtils mEnvironmentUtil;
    private Task mTask;
    private String packageName;
    private Timer timer;
    private String curPackageName = "";
    private boolean isCheckingNetwork = false;
    Handler mHandler = new Handler() { // from class: com.mohen.edu.main.timer.ListenPortalNetworkTimer.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 10) {
                if (ListenPortalNetworkTimer.this.am.getRunningTasks(1).size() == 0) {
                    return;
                }
                ListenPortalNetworkTimer listenPortalNetworkTimer = ListenPortalNetworkTimer.this;
                listenPortalNetworkTimer.packageName = listenPortalNetworkTimer.am.getRunningTasks(1).get(0).topActivity.getPackageName();
                if (!ListenPortalNetworkTimer.this.curPackageName.equals(ListenPortalNetworkTimer.this.packageName)) {
                    ListenPortalNetworkTimer listenPortalNetworkTimer2 = ListenPortalNetworkTimer.this;
                    listenPortalNetworkTimer2.curPackageName = listenPortalNetworkTimer2.packageName;
                    if (!ListenPortalNetworkTimer.this.curPackageName.contains("com.mohen") && !ListenPortalNetworkTimer.this.curPackageName.contains("com.wuhen") && !ListenPortalNetworkTimer.this.curPackageName.contains("com.help_teens") && !ListenPortalNetworkTimer.this.curPackageName.contains("com.android") && !ListenPortalNetworkTimer.this.isCheckingNetwork) {
                        ListenPortalNetworkTimer.this.isCheckingNetwork = true;
                        ListenPortalNetworkTimer.this.checkWifiSetPortal();
                    }
                }
            } else if (message.what == 0) {
                ListenPortalNetworkTimer.this.isCheckingNetwork = false;
                ListenPortalNetworkTimer.this.startActivityShowLoginNetwork();
            } else if (message.what == 1 || message.what == -1) {
                ListenPortalNetworkTimer.this.isCheckingNetwork = false;
            }
            super.handleMessage(message);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void startActivityShowLoginNetwork() {
    }

    public void init(Context context) {
        this.timer = new Timer();
        this.mTask = new Task();
        this.mContext = context;
        this.am = (ActivityManager) context.getSystemService("activity");
        this.mEnvironmentUtil = new EnvironmentUtils();
    }

    class Task extends TimerTask {
        Task() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            ListenPortalNetworkTimer.this.mHandler.sendEmptyMessage(10);
        }
    }

    public void start(long j) {
        this.timer.schedule(this.mTask, 0L, j);
    }

    public void stop() {
        Timer timer = this.timer;
        if (timer != null) {
            timer.cancel();
            this.timer = null;
        }
        Task task = this.mTask;
        if (task != null) {
            task.cancel();
            this.mTask = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkWifiSetPortal() {
        if (ToolsUtil.networkIsAvaliable(this.mContext)) {
            this.mEnvironmentUtil.checkWifiPortal(new EnvironmentUtils.EnvironmentCallback() { // from class: com.mohen.edu.main.timer.ListenPortalNetworkTimer.2
                @Override // com.mohen.edu.main.util.EnvironmentUtils.EnvironmentCallback
                public void checkWifiPortalStart() {
                }

                @Override // com.mohen.edu.main.util.EnvironmentUtils.EnvironmentCallback
                public void wifiSetPortal(boolean z) {
                    if (z) {
                        ListenPortalNetworkTimer.this.mHandler.sendEmptyMessage(0);
                    } else {
                        ListenPortalNetworkTimer.this.mHandler.sendEmptyMessage(1);
                    }
                }

                @Override // com.mohen.edu.main.util.EnvironmentUtils.EnvironmentCallback
                public void checkWifiPortalError(String str) {
                    Message message = new Message();
                    message.what = -1;
                    message.obj = str;
                    ListenPortalNetworkTimer.this.mHandler.sendMessage(message);
                }
            });
        } else {
            MoHenApplication.moHenSelf.showToast("系统检查到未连接到网络，请检查网络设置");
            this.isCheckingNetwork = false;
        }
    }
}
