package com.mohen.edu.main.util;

import android.util.Log;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.client.MoHenHttpClient;
import com.mohen.edu.main.core.ImportantUrl;

/* JADX INFO: loaded from: classes2.dex */
public class CheckConnectSchoolServerHelper {

    public interface CheckCallback {
        void connectFail(String str);

        void connectSuccess(String str);
    }

    public void check(String str, final CheckCallback checkCallback) {
        MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), getTimeParmas(str), new MoHenHttpClient.OkHttpCallBack() { // from class: com.mohen.edu.main.util.CheckConnectSchoolServerHelper.1
            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onResponse(String str2, String str3) {
                Log.d("johnson", "get bind info success, content is " + str2);
                CheckCallback checkCallback2 = checkCallback;
                if (checkCallback2 != null) {
                    checkCallback2.connectSuccess(str2);
                }
            }

            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onFailure(String str2, String str3) {
                Log.d("johnson", "get bind info fail, error is " + str2);
                CheckCallback checkCallback2 = checkCallback;
                if (checkCallback2 != null) {
                    checkCallback2.connectFail(str2);
                }
            }
        });
    }

    private RequestParams getTimeParmas(String str) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", "School");
        requestParams.put("mode", "getTime");
        requestParams.put("key", str);
        return requestParams;
    }
}
