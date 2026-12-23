package com.mohen.edu.main.util;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.NewLauncherActivity;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.database.entity.DbManager;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.BufferedReader;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes2.dex */
public class LoginUtils {
    public static final int LOGIN_MODE_ONLINE = 1;
    public static final int PING_FAIL = -1;
    public static final int PING_START = 0;
    public static final int PING_SUCCESS = 1;
    private static int loginMode = 1;
    private PingCallback callback;
    private Context mContext;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.util.LoginUtils.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 0) {
                LoginUtils.this.callback.pingStart();
            } else if (message.what == 1) {
                LoginUtils.this.callback.pingSuccess();
            } else if (message.what == -1) {
                LoginUtils.this.callback.pingFail();
            }
            super.handleMessage(message);
        }
    };
    private DbManager mManager;

    public interface PingCallback {
        void pingFail();

        void pingStart();

        void pingSuccess();
    }

    public LoginUtils(Context context) {
        this.mContext = context;
        this.mManager = DbManager.getInstance(context);
    }

    public void setPingCallback(PingCallback pingCallback) {
        this.callback = pingCallback;
    }

    public void doPing() {
        new Thread(new Runnable() { // from class: com.mohen.edu.main.util.LoginUtils.2
            @Override // java.lang.Runnable
            public void run() {
                LoginUtils.this.mHandler.sendEmptyMessage(0);
                if (LoginUtils.this.isPingLocalServerSuccess()) {
                    LoginUtils.this.mHandler.sendEmptyMessage(1);
                } else {
                    LoginUtils.this.mHandler.sendEmptyMessage(-1);
                }
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isPingLocalServerSuccess() {
        StringBuilder sb = new StringBuilder();
        try {
            String strSubstring = MoHenApplication.moHenSelf.getServerAddressPrelude().substring(7, MoHenApplication.moHenSelf.getServerAddressPrelude().length());
            if (strSubstring.contains(LatexConstant.Colon)) {
                strSubstring = strSubstring.split(LatexConstant.Colon)[0];
            }
            Log.d("johnson", "ping cmd is /system/bin/ping -c 4 " + strSubstring);
            Process processExec = Runtime.getRuntime().exec("/system/bin/ping -c 4 " + strSubstring);
            int iWaitFor = processExec.waitFor();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
            new String();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line + "\r\n");
            }
            Log.d("johnson", "ping result is " + sb.toString());
            return iWaitFor == 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void loginWithUnuseInfo(String str) {
        if (this.mManager.isExistUnuseUser(this.mContext, str)) {
            Intent intent = new Intent(this.mContext, (Class<?>) NewLauncherActivity.class);
            intent.putExtra("defPwd", false);
            this.mContext.startActivity(intent);
            Context context = this.mContext;
            if (context instanceof BaseActivity) {
                ((BaseActivity) context).finish();
                return;
            }
            return;
        }
        MoHenApplication.moHenSelf.showToast("输入的账号不存在已登陆的信息，请检查输入的账号和密码");
    }

    public static int getLoginMode() {
        return loginMode;
    }

    public static void setLoginMode(int i) {
        loginMode = i;
    }
}
