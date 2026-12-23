package com.mohen.edu.main.timer;

import android.content.Context;
import com.mohen.edu.main.control.ControlPageHelper;
import com.mohen.edu.main.core.DevicesModel;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
public class ControlTimer {
    private Context mContext;
    private ControlPageHelper mHelper;
    private Task mTask;
    private Timer timer;

    public void init(Context context) {
        this.timer = new Timer();
        this.mTask = new Task();
        this.mContext = context;
        this.mHelper = ControlPageHelper.getInstance(context);
    }

    class Task extends TimerTask {
        Task() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (ControlTimer.this.mHelper != null) {
                ControlTimer.this.mHelper.newUpdateCategary(false);
            }
        }
    }

    public void start(long j) {
        if (DevicesModel.getDeviceStyle() == 0 || DevicesModel.getDeviceStyle() == 8 || DevicesModel.getDeviceStyle() == 6 || DevicesModel.getDeviceStyle() == 7 || DevicesModel.getDeviceStyle() == 28 || DevicesModel.getDeviceStyle() == 37 || DevicesModel.getDeviceStyle() == 31 || DevicesModel.getDeviceStyle() == 34 || DevicesModel.getDeviceStyle() == 38 || DevicesModel.getDeviceStyle() == 39 || DevicesModel.getDeviceStyle() == 43 || DevicesModel.getDeviceStyle() == 49 || DevicesModel.getDeviceStyle() == 48 || DevicesModel.getDeviceStyle() == 46 || DevicesModel.getDeviceStyle() == 42 || DevicesModel.getDeviceStyle() == 41) {
            this.timer.schedule(this.mTask, 0L, j);
        }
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
