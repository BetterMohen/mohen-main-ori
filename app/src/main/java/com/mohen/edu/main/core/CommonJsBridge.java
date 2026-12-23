package com.mohen.edu.main.core;

import android.content.Context;
import android.util.Log;
import android.webkit.JavascriptInterface;
import com.mohen.edu.main.CommonWebViewActivity;
import com.mohen.edu.main.net.NetServerVisit;
import com.mohen.edu.main.net.NetServerVisitParams;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CommonJsBridge {
    private String baseUrl;
    private String key;
    private Context mContext;

    public CommonJsBridge(Context context, String str, String str2) {
        this.mContext = context;
        this.key = str;
        this.baseUrl = str2;
    }

    @JavascriptInterface
    public String callNewApplication(String str) throws Exception {
        Log.d("johnson", "callNewApplication calljson is " + str);
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("mode");
        if (string.equalsIgnoreCase("GET")) {
            if (jSONObject.getJSONObject("params").getString("mode").equalsIgnoreCase("relogin")) {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("id", ((CommonWebViewActivity) this.mContext).getMyInfo().getUserId());
                jSONObject3.put("name", ((CommonWebViewActivity) this.mContext).getMyInfo().getUserName());
                jSONObject2.put("result", 0);
                jSONObject2.put("data", jSONObject3);
                return jSONObject2.toString();
            }
            return NetServerVisit.doGet(this.baseUrl + "?" + NetServerVisitParams.getParams(jSONObject, this.key).toString());
        }
        if (string.equalsIgnoreCase("POST")) {
            return NetServerVisit.doPost(this.baseUrl + "?" + NetServerVisitParams.getParams(jSONObject, this.key).toString(), jSONObject.getString("data"));
        }
        if (!string.equalsIgnoreCase("download")) {
            return "";
        }
        return NetServerVisit.download(this.baseUrl + "?" + NetServerVisitParams.getParams(jSONObject, this.key).toString(), jSONObject.getString("md5"));
    }

    @JavascriptInterface
    public void callNewApplicationAsync(String str) throws Exception {
        String string = new JSONObject(str).getString("mode");
        if (string.equalsIgnoreCase("GET") || string.equalsIgnoreCase("POST")) {
            return;
        }
        string.equalsIgnoreCase("download");
    }
}
