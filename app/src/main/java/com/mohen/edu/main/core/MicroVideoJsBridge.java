package com.mohen.edu.main.core;

import android.app.Activity;
import android.util.Log;
import android.webkit.JavascriptInterface;
import com.alibaba.fastjson.JSONObject;
import com.mohen.edu.main.MicroVideoAccurateActivity;
import com.mohen.edu.main.TaiWeiKeActivity;

/* JADX INFO: loaded from: classes.dex */
public class MicroVideoJsBridge {
    private Activity activity;

    public MicroVideoJsBridge(Activity activity) {
        this.activity = activity;
    }

    @JavascriptInterface
    public void callApplication(String str) {
        Log.d("johnson", "json is " + str);
        JSONObject object = JSONObject.parseObject(str);
        String string = object.getString("cmd");
        String string2 = object.getString("mode");
        String string3 = object.getString("callbackName");
        if (string.equals("Training")) {
            if (string2.equals("Modes")) {
                JSONObject jSONObject = object.getJSONObject("data");
                int iIntValue = jSONObject.getInteger("initiator").intValue();
                int iIntValue2 = jSONObject.getInteger("subject_id").intValue();
                int iIntValue3 = jSONObject.getInteger("grade_id").intValue();
                int iIntValue4 = jSONObject.getInteger("edu_stage_id").intValue();
                String string4 = jSONObject.getString("origin_user_id");
                int iIntValue5 = jSONObject.containsKey("mode_type") ? jSONObject.getInteger("mode_type").intValue() : -1;
                Activity activity = this.activity;
                if (activity instanceof MicroVideoAccurateActivity) {
                    ((MicroVideoAccurateActivity) activity).startMicroVideoApplication(iIntValue, iIntValue2, iIntValue3, iIntValue4, string4, iIntValue5);
                    return;
                }
                return;
            }
            return;
        }
        if (string.equals("tai") && string2.equals("getToken")) {
            Activity activity2 = this.activity;
            if (activity2 instanceof TaiWeiKeActivity) {
                ((TaiWeiKeActivity) activity2).getTaiToken(string3);
            }
        }
    }
}
