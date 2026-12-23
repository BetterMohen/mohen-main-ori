package com.mohen.edu.main.web;

import android.app.Activity;
import android.webkit.JavascriptInterface;
import com.alibaba.fastjson.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class WebJsBridge {
    private Activity activity;

    public WebJsBridge(Activity activity) {
        this.activity = activity;
    }

    @JavascriptInterface
    public void callJs(String str) {
        JSONObject object = JSONObject.parseObject(str);
        String string = object.getString("cmd");
        String string2 = object.getString("mode");
        if (!string.equalsIgnoreCase("system") || string2.equalsIgnoreCase("getLoginMode")) {
            return;
        }
        string2.equalsIgnoreCase("getLoginInfo");
    }
}
