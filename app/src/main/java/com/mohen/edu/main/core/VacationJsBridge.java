package com.mohen.edu.main.core;

import android.app.Activity;
import android.content.Context;
import android.webkit.JavascriptInterface;
import com.alibaba.fastjson.JSONObject;
import com.mohen.edu.main.VacationHomeworkActivity;

/* JADX INFO: loaded from: classes.dex */
public class VacationJsBridge {
    private Activity activity;
    private String json;
    private Context mContext;

    public VacationJsBridge(Context context, Activity activity) {
        this.mContext = context;
        this.activity = activity;
    }

    public String getJson() {
        return this.json;
    }

    public void setJson(String str) {
        this.json = str;
    }

    @JavascriptInterface
    public void callApplication(String str) {
        Activity activity;
        setJson(str);
        JSONObject object = JSONObject.parseObject(str);
        String string = object.getString("cmd");
        String string2 = object.getString("mode");
        if (string.equalsIgnoreCase("uploadExam")) {
            if (string2.equalsIgnoreCase("openCamera")) {
                Activity activity2 = this.activity;
                if (activity2 == null || !(activity2 instanceof VacationHomeworkActivity)) {
                    return;
                }
                ((VacationHomeworkActivity) activity2).callTakePicture();
                return;
            }
            if (string2.equalsIgnoreCase("openQRCamera") && (activity = this.activity) != null && (activity instanceof VacationHomeworkActivity)) {
                ((VacationHomeworkActivity) activity).scanQrcoder();
            }
        }
    }

    public String getCallbackName() {
        return JSONObject.parseObject(getJson()).getString("callbackName");
    }
}
