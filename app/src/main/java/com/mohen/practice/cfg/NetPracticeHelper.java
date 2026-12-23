package com.mohen.practice.cfg;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class NetPracticeHelper {
    public static JSONObject getFirstInfoObject(String json) {
        try {
            return new JSONObject(json);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
