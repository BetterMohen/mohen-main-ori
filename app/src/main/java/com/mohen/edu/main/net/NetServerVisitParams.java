package com.mohen.edu.main.net;

import com.loopj.android.http.RequestParams;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class NetServerVisitParams {
    public static RequestParams getParams(JSONObject jSONObject, String str) {
        RequestParams requestParams = new RequestParams();
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("params");
            requestParams.put("key", str);
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String string = itKeys.next().toString();
                requestParams.put(string, jSONObject2.getString(string));
            }
            return requestParams;
        } catch (JSONException e) {
            e.printStackTrace();
            return requestParams;
        }
    }
}
