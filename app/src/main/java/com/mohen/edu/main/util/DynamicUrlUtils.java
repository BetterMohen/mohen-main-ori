package com.mohen.edu.main.util;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.mohen.edu.main.application.MoHenApplication;

/* JADX INFO: loaded from: classes2.dex */
public class DynamicUrlUtils {
    public static final String SERVER_CONFIG_KEY = "dynamic_url";
    public static final int TYPE_DONGGUAN = 1;
    public static final int TYPE_GAN = 0;
    public static final int TYPE_GUOJIA = 2;
    public static final int TYPE_RONGJIE_HOMEWORK = 4;
    public static final int TYPE_RONGJIE_RESOURCE = 3;

    public static String getDynamicUrl(int i) {
        JSONArray array = JSONArray.parseArray(MoHenApplication.moHenSelf.getFunctionModuleAddrData());
        for (int i2 = 0; i2 < array.size(); i2++) {
            JSONObject jSONObject = array.getJSONObject(i2);
            if (jSONObject.getInteger("type").intValue() == i) {
                return jSONObject.getString("url");
            }
        }
        return "";
    }
}
