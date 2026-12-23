package com.mohen.practice.utils;

import com.alibaba.fastjson.JSONObject;
import com.mohen.practice.entity.WebUnit;
import com.tianshaokai.mathkeyboard.adapter.LineAnswer;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class WebViewUtils {
    public static String getWebJsonString(WebUnit unit) {
        return JSONObject.toJSONString(unit);
    }

    public static String getWebJsonString(List<LineAnswer> lineAnswers) {
        return JSONObject.toJSONString(lineAnswers);
    }
}
