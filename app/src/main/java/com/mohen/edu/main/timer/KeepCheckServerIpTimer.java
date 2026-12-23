package com.mohen.edu.main.timer;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.util.NetStatusHelper;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
public class KeepCheckServerIpTimer {
    private Context mContext;
    private DbManager mManager;
    private Task mTask;
    private Timer timer;

    public void init(Context context) {
        this.timer = new Timer();
        this.mTask = new Task();
        this.mContext = context;
        this.mManager = DbManager.getInstance(context);
    }

    class Task extends TimerTask {
        Task() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (!MoHenApplication.moHenSelf.getServerAddressPrelude().contains("/") ? !(NetStatusHelper.isIpReachable(MoHenApplication.moHenSelf.getServerAddressPrelude().replace("http://", "")) || NetStatusHelper.isServerIpReachable(MoHenApplication.moHenSelf.getServerAddressPrelude())) : !NetStatusHelper.isServerIpReachable(new StringBuilder().append(MoHenApplication.moHenSelf.getServerAddressPrelude()).append("/home/mpcmd.ashx").toString())) {
                Log.d("johnson", "reach success");
                MoHenApplication.moHenSelf.setStudentLoginRange(0);
                Log.d("johnson", "set user base url is " + ImportantUrl.getActualAddressPreURL());
                if (MoHenApplication.moHenSelf.getMyInfo() != null) {
                    KeepCheckServerIpTimer.this.mManager.updateUserBaseUrlInfo(KeepCheckServerIpTimer.this.mContext, MoHenApplication.moHenSelf.getMyInfo().getUserKey(), ImportantUrl.getActualAddressPreURL());
                }
            } else {
                Log.d("johnson", "reach fail");
                if (!MoHenApplication.moHenSelf.getVPNServerAddressPredule().equalsIgnoreCase("")) {
                    MoHenApplication.moHenSelf.setStudentLoginRange(1);
                }
                if (MoHenApplication.moHenSelf.getMyInfo() != null) {
                    KeepCheckServerIpTimer.this.mManager.updateUserBaseUrlInfo(KeepCheckServerIpTimer.this.mContext, MoHenApplication.moHenSelf.getMyInfo().getUserKey(), ImportantUrl.getActualAddressPreURL());
                }
            }
            KeepCheckServerIpTimer.this.mContext.sendBroadcast(new Intent(Configure.BroadcastKey.BROADCAST_UPDATE_LOGIN_RANGE));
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
}
