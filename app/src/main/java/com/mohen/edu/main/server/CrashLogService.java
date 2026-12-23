package com.mohen.edu.main.server;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.util.Log;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.R;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.database.entity.CrashLog;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.util.MD5Utils;
import com.mohen.edu.main.util.PostUtils;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CrashLogService extends Service implements PostUtils.ExecutePostResult {
    public static final String CHANNEL_ID = "crash_log_channel";
    private static final String NOTIFICATION_ID = "channedId";
    private static final String NOTIFICATION_NAME = "channedId";
    public static final int NOTIFY_ID = 9527;
    public static boolean isRunning = false;
    private List<CrashLog> logs;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.server.CrashLogService.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                try {
                    JSONObject jSONObject = new JSONObject((String) message.obj);
                    int i = jSONObject.getInt("result");
                    if (i == 0) {
                        String string = jSONObject.getString("_uuid");
                        CrashLogService.this.mManager.updateCrashLogStatus(string);
                        CrashLogService.this.mManager.deleteCrashLog(string);
                        CrashLogService.this.keepOnSubmitCrashLog();
                    } else {
                        MoHenApplication.moHenSelf.showToast("上传崩溃信息失败:未知错误" + i);
                    }
                    return;
                } catch (JSONException e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (message.what == -1) {
                MoHenApplication.moHenSelf.showToast("上传崩溃信息失败:" + ((String) message.obj));
            }
        }
    };
    private DbManager mManager;
    private PostUtils mPostUtils;
    private NotificationManager notificationManager;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            isRunning = true;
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
        new Thread(new Runnable() { // from class: com.mohen.edu.main.server.CrashLogService.2
            @Override // java.lang.Runnable
            public void run() {
                CrashLogService.this.init();
            }
        }).start();
        return 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void init() {
        Log.d("johnson", "~~~CrashLogService init");
        if (Build.VERSION.SDK_INT >= 28) {
            Log.d("johnson", "~~~~more than 28");
            return;
        }
        Log.d("johnson", "~~~will keepOnSubmit");
        this.mManager = DbManager.getInstance(this);
        PostUtils postUtils = new PostUtils();
        this.mPostUtils = postUtils;
        postUtils.setExecutePostResult(this);
        keepOnSubmitCrashLog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void keepOnSubmitCrashLog() {
        this.logs = this.mManager.getAllCrashLog();
        Log.d("johnson", "log size is " + this.logs.size());
        if (this.logs.size() != 0) {
            submitCrashLog(this.logs.get(0));
        }
    }

    private void submitCrashLog(CrashLog crashLog) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", "Log");
        requestParams.put("mode", "SubLogStu");
        requestParams.put("name", Configure.transferUrl("bug"));
        requestParams.put("ck", Configure.transferUrl(new MD5Utils().getStrMD5("mohen" + crashLog.getMsg())));
        requestParams.put("_uuid", Configure.transferUrl(crashLog.getUuid()));
        this.mPostUtils.submitPostData(MoHenApplication.moHenSelf.getUsefulCloudUrl() + "?" + requestParams.toString(), crashLog.getMsg());
    }

    @Override // com.mohen.edu.main.util.PostUtils.ExecutePostResult
    public void postSuccess(String str) {
        Log.d("johnson", "post crash log success : " + str);
        Message message = new Message();
        message.what = 0;
        message.obj = str;
        this.mHandler.sendMessage(message);
    }

    @Override // com.mohen.edu.main.util.PostUtils.ExecutePostResult
    public void postFail(String str) {
        Log.d("johnson", "post crash log fail : " + str);
        Message message = new Message();
        message.what = -1;
        message.obj = str;
        this.mHandler.sendMessage(message);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        isRunning = false;
        stopForeground(1);
    }
}
