package com.mohen.edu.main.newbc;

import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public class HeartbeatTimer {
    private OnScheduleListener mListener;
    private TimerTask task;
    private Timer timer = new Timer();

    public interface OnScheduleListener {
        void onSchedule();
    }

    public void startTimer(long j, long j2) {
        TimerTask timerTask = new TimerTask() { // from class: com.mohen.edu.main.newbc.HeartbeatTimer.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (HeartbeatTimer.this.mListener != null) {
                    HeartbeatTimer.this.mListener.onSchedule();
                }
            }
        };
        this.task = timerTask;
        this.timer.schedule(timerTask, j, j2);
    }

    public void exit() {
        Timer timer = this.timer;
        if (timer != null) {
            timer.cancel();
        }
        TimerTask timerTask = this.task;
        if (timerTask != null) {
            timerTask.cancel();
        }
    }

    public void setOnScheduleListener(OnScheduleListener onScheduleListener) {
        this.mListener = onScheduleListener;
    }
}
