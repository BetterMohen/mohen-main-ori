package com.mohen.edu.main.timer;

import android.content.Context;
import android.util.Log;
import com.alibaba.fastjson.JSONObject;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.login.LoginHelper;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
public class CheckWipTimer {
    private Context mContext;
    private Task mTask;
    private Timer timer;

    public void init(Context context) {
        this.timer = new Timer();
        this.mTask = new Task();
        this.mContext = context;
    }

    public void start(long j) {
        this.timer.schedule(this.mTask, 0L, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateWipInfo(String str) {
        InputStream inputStream;
        InputStream inputStream2 = null;
        try {
            try {
                try {
                    Log.d("johnson", "doGet url is " + str);
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                    httpURLConnection.setConnectTimeout(5000);
                    httpURLConnection.setRequestMethod("GET");
                    if (httpURLConnection.getResponseCode() == 200) {
                        inputStream = httpURLConnection.getInputStream();
                        String strDealResponseResult = dealResponseResult(inputStream);
                        Log.d("johnson", "update wip data is " + strDealResponseResult);
                        JSONObject object = JSONObject.parseObject(strDealResponseResult);
                        String string = object.getJSONObject("data").getString("ipset");
                        String string2 = object.getJSONObject("data").getString("wip");
                        String string3 = object.getJSONObject("data").getString("id");
                        Log.d("johnson", "schoolIp is " + string + ", vpnIp is " + string2 + ", schoolId is " + string3);
                        LoginHelper.saveSyncInfo(this.mContext, string, string2, string3);
                    } else {
                        inputStream = httpURLConnection.getInputStream();
                    }
                    inputStream.close();
                } catch (Throwable th) {
                    try {
                        inputStream2.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                inputStream2.close();
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    private String dealResponseResult(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            try {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return new String(byteArrayOutputStream.toByteArray());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RequestParams getCheckWipParams(String str) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", "Sync");
        requestParams.put("mode", "SyncIPExt");
        requestParams.put("domain", str);
        return requestParams;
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

    class Task extends TimerTask {
        Task() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            CheckWipTimer.this.updateWipInfo(MoHenApplication.moHenSelf.getUsefulCloudUrl() + "?" + CheckWipTimer.this.getCheckWipParams(MoHenApplication.moHenSelf.getVPNServerDomin()).toString());
        }
    }
}
