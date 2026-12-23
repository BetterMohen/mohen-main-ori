package com.mohen.edu.main.timer;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.widget.Toast;
import com.alibaba.fastjson.JSONObject;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.client.MoHenHttpClient;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.response.UserInfo;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
public class CheckKeyTimer {
    private Context mContext;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.timer.CheckKeyTimer.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            Toast.makeText(CheckKeyTimer.this.mContext, "帐号验证错误，请重新登录", 1).show();
        }
    };
    private Task mTask;
    private Timer timer;

    public void init(Context context) {
        this.timer = new Timer();
        this.mTask = new Task();
        this.mContext = context;
    }

    class Task extends TimerTask {
        Task() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            CheckKeyTimer.this.execute();
        }
    }

    public void start(long j) {
        this.timer.schedule(this.mTask, 0L, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void execute() {
        UserInfo myInfo = MoHenApplication.moHenSelf.getMyInfo();
        if (myInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
        } else {
            MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), getParams(myInfo.getUserKey()), new MoHenHttpClient.OkHttpCallBack() { // from class: com.mohen.edu.main.timer.CheckKeyTimer.2
                @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
                public void onResponse(String str, String str2) {
                    JSONObject object = JSONObject.parseObject(str);
                    int iIntValue = object.getInteger("result").intValue();
                    String string = object.getString("data");
                    if (iIntValue == -1 && string.equalsIgnoreCase("帐号验证错误，请重新登录")) {
                        CheckKeyTimer.this.mHandler.sendEmptyMessage(0);
                        MoHenApplication.moHenSelf.executeLogout();
                    }
                }

                @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
                public void onFailure(String str, String str2) {
                    Log.d("johnson", "check key fail, error is " + str);
                }
            });
        }
    }

    private RequestParams getParams(String str) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("key", str);
        requestParams.put("rid", Configure.getRandomString());
        requestParams.put("mode", "getPhotoNoteRoot");
        requestParams.put("cmd", "MySpace");
        return requestParams;
    }

    public void stop() {
        Log.d("johnson", "CheckKeyTimer stop");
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
