package com.mohen.practice.utils;

import android.content.Context;
import android.util.Log;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.util.CFG;
import com.mohen.practice.http.MoHenHttpClient;
import org.apache.http.Header;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class QuestionBankHelper {
    private Context mContext;

    public QuestionBankHelper(Context mContext) {
        this.mContext = mContext;
    }

    public void getKey(String domain, String userNum, String password, String knowledge) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", "Third");
        requestParams.put("mode", CFG.Third.mode);
        requestParams.put("domain", domain);
        requestParams.put(CFG.Third.num, userNum);
        requestParams.put("pwd", password);
        MoHenHttpClient.get("http://ti.mo-hen.com/mhTi/mpcmd.ashx", requestParams, new AsyncHttpResponseHandler() { // from class: com.mohen.practice.utils.QuestionBankHelper.1
            @Override // com.loopj.android.http.AsyncHttpResponseHandler
            public void onProgress(int bytesWritten, int totalSize) {
                super.onProgress(bytesWritten, totalSize);
            }

            @Override // com.loopj.android.http.AsyncHttpResponseHandler
            public void onStart() {
                super.onStart();
            }

            @Override // com.loopj.android.http.AsyncHttpResponseHandler
            public void onFinish() {
                super.onFinish();
            }

            @Override // com.loopj.android.http.AsyncHttpResponseHandler
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                super.onSuccess(statusCode, headers, responseBody);
                try {
                    String str = new String(responseBody);
                    Log.d("johnson", "getKey info is " + str);
                    new JSONObject(str);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
