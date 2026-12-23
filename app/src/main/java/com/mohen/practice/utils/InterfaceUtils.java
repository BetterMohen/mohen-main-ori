package com.mohen.practice.utils;

import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.mohen.practice.http.MoHenHttpClient;
import org.apache.http.Header;

/* JADX INFO: loaded from: classes2.dex */
public class InterfaceUtils {

    public interface ExecuteCallback {
        void executeFail(String reason);

        void executeSuccess(String result);
    }

    public void execute(String baseUrl, RequestParams params, final ExecuteCallback mCallback) {
        MoHenHttpClient.get(baseUrl, params, new AsyncHttpResponseHandler() { // from class: com.mohen.practice.utils.InterfaceUtils.1
            @Override // com.loopj.android.http.AsyncHttpResponseHandler
            public void onStart() {
                super.onStart();
            }

            @Override // com.loopj.android.http.AsyncHttpResponseHandler
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                super.onSuccess(statusCode, headers, responseBody);
                String str = new String(responseBody);
                ExecuteCallback executeCallback = mCallback;
                if (executeCallback != null) {
                    executeCallback.executeSuccess(str);
                }
            }

            @Override // com.loopj.android.http.AsyncHttpResponseHandler
            public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable error) {
                super.onFailure(statusCode, headers, responseBody, error);
                ExecuteCallback executeCallback = mCallback;
                if (executeCallback != null) {
                    executeCallback.executeFail(error.getMessage().toString());
                }
            }
        });
    }
}
