package com.mohen.edu.main.server;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.core.view.InputDeviceCompat;
import com.mohen.edu.main.R;
import org.opencv.features2d.FeatureDetector;

/* JADX INFO: loaded from: classes.dex */
public class NotApplyWindowService extends Service {
    private static final String NOTIFICATION_ID = "channedId";
    private static final String NOTIFICATION_NAME = "channedId";
    private LayoutInflater inflater;
    private NotificationManager notificationManager;
    private WindowManager.LayoutParams params;
    private WindowManager suspendWM;
    private View view;
    private final int viewId = InputDeviceCompat.SOURCE_TOUCHSCREEN;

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
        initView();
    }

    private Notification getNotification() {
        Notification.Builder contentText = new Notification.Builder(this).setSmallIcon(R.drawable.ic_launcher_background).setContentTitle(getString(R.string.service_title)).setContentText(getString(R.string.service_running));
        if (Build.VERSION.SDK_INT >= 26) {
            contentText.setChannelId("channedId");
        }
        return contentText.build();
    }

    private void initView() {
        this.suspendWM = (WindowManager) getApplicationContext().getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.params = layoutParams;
        layoutParams.width = -2;
        this.params.height = -2;
        if (Build.VERSION.SDK_INT >= 26) {
            this.params.type = 2038;
        } else {
            this.params.type = FeatureDetector.PYRAMID_STAR;
        }
        this.params.format = 1;
        this.params.flags = 40;
        this.params.gravity = 49;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getApplication());
        this.inflater = layoutInflaterFrom;
        View viewInflate = layoutInflaterFrom.inflate(R.layout.not_apply, (ViewGroup) null);
        this.view = viewInflate;
        ((ImageView) viewInflate.findViewById(R.id.iv_not_apply)).setImageResource(R.drawable.not_apply_sign);
        this.view.setId(InputDeviceCompat.SOURCE_TOUCHSCREEN);
        this.suspendWM.addView(this.view, this.params);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.suspendWM.removeView(this.view);
    }
}
