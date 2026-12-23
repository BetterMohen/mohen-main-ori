package com.mohen.edu.main.core;

import android.app.Activity;
import android.util.Log;
import android.webkit.JavascriptInterface;
import com.alibaba.fastjson.JSONObject;
import com.mohen.edu.main.AssiActivity;
import com.mohen.edu.main.LibraryActivity;
import com.mohen.edu.main.PaperHomeworkActivity;
import com.mohen.edu.main.PersonalLearningActivity;
import com.mohen.edu.main.WenXueActivity;
import com.mohen.edu.main.WisdomPracticeActivity;

/* JADX INFO: loaded from: classes.dex */
public class PersonalJsBridge {
    private Activity activity;

    public PersonalJsBridge(Activity activity) {
        this.activity = activity;
    }

    @JavascriptInterface
    public void openCamera() {
        Activity activity = this.activity;
        if (activity != null && (activity instanceof PersonalLearningActivity)) {
            ((PersonalLearningActivity) activity).openChooseFile();
            return;
        }
        if (activity != null && (activity instanceof WenXueActivity)) {
            ((WenXueActivity) activity).openChooseFile();
            return;
        }
        if (activity != null && (activity instanceof WisdomPracticeActivity)) {
            ((WisdomPracticeActivity) activity).openChooseFile();
        } else {
            if (activity == null || !(activity instanceof AssiActivity)) {
                return;
            }
            ((AssiActivity) activity).openChooseFile();
        }
    }

    @JavascriptInterface
    public void callApplication(String str) {
        Log.d("johnson", "json is " + str);
        JSONObject object = JSONObject.parseObject(str);
        String string = object.getString("cmd");
        String string2 = object.getString("mode");
        if (string.equalsIgnoreCase("Global")) {
            if (string2.equalsIgnoreCase("TakePhoto")) {
                String string3 = object.getString("id");
                String string4 = object.getString("callbackName");
                Activity activity = this.activity;
                if (activity != null && (activity instanceof PersonalLearningActivity)) {
                    ((PersonalLearningActivity) activity).callTakePicture(string3, string4);
                    return;
                }
                if (activity != null && (activity instanceof PaperHomeworkActivity)) {
                    ((PaperHomeworkActivity) activity).callTakePicture(string3, string4);
                    return;
                }
                if (activity != null && (activity instanceof WisdomPracticeActivity)) {
                    ((WisdomPracticeActivity) activity).callTakePicture(string3, string4);
                    return;
                } else {
                    if (activity == null || !(activity instanceof AssiActivity)) {
                        return;
                    }
                    ((AssiActivity) activity).callTakePicture(string3, string4);
                    return;
                }
            }
            return;
        }
        if (string.equalsIgnoreCase("library")) {
            if (string2.equalsIgnoreCase("getUserInfo")) {
                String string5 = object.getString("callbackName");
                Activity activity2 = this.activity;
                if (activity2 == null || !(activity2 instanceof LibraryActivity)) {
                    return;
                }
                ((LibraryActivity) activity2).tellUserInfo(string5);
                return;
            }
            if (string2.equalsIgnoreCase("openWeb")) {
                String string6 = object.getJSONObject("data").getString("url");
                Activity activity3 = this.activity;
                if (activity3 == null || !(activity3 instanceof LibraryActivity)) {
                    return;
                }
                ((LibraryActivity) activity3).openWeb(string6);
            }
        }
    }
}
