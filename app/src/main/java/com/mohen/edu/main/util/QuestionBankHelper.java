package com.mohen.edu.main.util;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.QuestionBankOnLineActivity;
import com.mohen.edu.main.client.MoHenHttpClient;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class QuestionBankHelper {
    private Context mContext;

    public QuestionBankHelper(Context context) {
        this.mContext = context;
    }

    public void getKey(String str, String str2, String str3, final String str4) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", "Third");
        requestParams.put("mode", CFG.Third.mode);
        requestParams.put("domain", str);
        requestParams.put(CFG.Third.num, str2);
        requestParams.put("pwd", str3);
        Log.d("johsnon", "url is http://ti.mo-hen.com/mhTi/mpcmd.ashx?" + requestParams.toString());
        MoHenHttpClient.okHttpGet("http://ti.mo-hen.com/mhTi/mpcmd.ashx", requestParams, new MoHenHttpClient.OkHttpCallBack() { // from class: com.mohen.edu.main.util.QuestionBankHelper.1
            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onFailure(String str5, String str6) {
            }

            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onResponse(String str5, String str6) {
                try {
                    Log.d("johnson", "getKey info is " + str5);
                    String string = new JSONObject(str5).getJSONObject("data").getString("key");
                    Log.d("johnson", "get key is " + string);
                    QuestionBankHelper.this.startRequestQuestionBank(string, str4);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startRequestQuestionBank(String str, String str2) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("key", str);
        requestParams.put("kp", str2);
        String str3 = "http://ti.mo-hen.com/mhTi/ti-push/index.html?" + requestParams.toString() + "#/ti";
        Intent intent = new Intent();
        intent.putExtra("url", str3);
        intent.setClass(this.mContext, QuestionBankOnLineActivity.class);
        this.mContext.startActivity(intent);
    }
}
