package com.mohen.edu.main.util;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class NetPracticeHelper {
    public static JSONObject getFirstInfoObject(String str) {
        try {
            return new JSONObject(str).optJSONObject("info");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static JSONObject getSecondInfoObject(String str) {
        try {
            return new JSONObject(str).optJSONObject("info").optJSONObject("info");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
