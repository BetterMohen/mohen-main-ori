package com.mohen.edu.main.util;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.widget.Toast;
import com.alibaba.fastjson.JSONObject;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.client.MoHenHttpClient;
import com.mohen.edu.main.core.Configure;

/* JADX INFO: loaded from: classes2.dex */
public class PasswordCheckUtils {

    public interface PasswordCallback {
        void checkRight();

        void checkWrong(String str);
    }

    public static void checkPassword(final String str, Context context, final PasswordCallback passwordCallback) {
        if (!NetStatusHelper.isWifiEnabledAndConnected(context)) {
            context.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
            Toast.makeText(context, "请连接wifi", 0).show();
            return;
        }
        String strEncryptNewPassword = SecretUtil.encryptNewPassword(str);
        String strEncryptNewPassword2 = SecretUtil.encryptNewPassword(System.currentTimeMillis() + "");
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", "tool");
        requestParams.put("mode", "checkDevicePassword");
        requestParams.put(Configure.SharedPreferencesKeys.PASSWORD, strEncryptNewPassword);
        requestParams.put("name", strEncryptNewPassword2);
        MoHenHttpClient.okHttpGet("https://jsp.mo-hen.com/bank/", requestParams, new MoHenHttpClient.OkHttpCallBack() { // from class: com.mohen.edu.main.util.PasswordCheckUtils.1
            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onResponse(String str2, String str3) {
                try {
                    JSONObject object = JSONObject.parseObject(str2);
                    Log.d("johnson", "object is " + object.toString());
                    if (object.getInteger("result").intValue() == 0) {
                        PasswordCallback passwordCallback2 = passwordCallback;
                        if (passwordCallback2 != null) {
                            passwordCallback2.checkRight();
                        }
                    } else {
                        PasswordCallback passwordCallback3 = passwordCallback;
                        if (passwordCallback3 != null) {
                            passwordCallback3.checkWrong(object.getString("data"));
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onFailure(String str2, String str3) {
                Log.d("johnson", "message " + str2);
                if (SecretUtil.encryptNewPassword(str).trim().equalsIgnoreCase(ManagerUtils.getEncryptResult().trim())) {
                    PasswordCallback passwordCallback2 = passwordCallback;
                    if (passwordCallback2 != null) {
                        passwordCallback2.checkRight();
                        return;
                    }
                    return;
                }
                PasswordCallback passwordCallback3 = passwordCallback;
                if (passwordCallback3 != null) {
                    passwordCallback3.checkWrong("密码错误");
                }
            }
        });
    }
}
