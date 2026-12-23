package com.mohen.edu.main.core;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.webkit.JavascriptInterface;
import com.alibaba.fastjson.JSONObject;
import com.mohen.edu.main.NewInformationActivity;

/* JADX INFO: loaded from: classes.dex */
public class LauncherJSBridge {
    private Context mContext;

    private void callOneKeyCheckEnvironment() {
    }

    public LauncherJSBridge(Context context) {
        this.mContext = context;
    }

    @JavascriptInterface
    public void callLauncherCallback(String str) {
        Log.d("johnson", "json is " + str);
        try {
            JSONObject object = JSONObject.parseObject(str);
            String string = object.getString("cmd");
            String string2 = object.getString("mode");
            if (string.equalsIgnoreCase("Module") && string2.equalsIgnoreCase("openModule")) {
                callStartModule(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void callStartModule(String str) {
        this.mContext.startActivity(new Intent(this.mContext, (Class<?>) NewInformationActivity.class));
    }
}
