package com.mohen.practice.http;

import android.content.Context;
import android.util.Log;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import org.apache.http.Header;

/* JADX INFO: loaded from: classes2.dex */
public class MoHenHttpClient {
    public static final String TAG = "MoHenHttpClient";
    private static AsyncHttpClient client;

    private static String getAbsoluteUrl(String url) {
        return "";
    }

    public static void post(Context context, String url, Header[] headers, RequestParams params, String contentType, AsyncHttpResponseHandler responseHandler) {
    }

    static {
        AsyncHttpClient asyncHttpClient = new AsyncHttpClient();
        client = asyncHttpClient;
        asyncHttpClient.setTimeout(90000);
    }

    public static void get(String url, RequestParams params, AsyncHttpResponseHandler responseHandler, boolean isAbsoluteUrl) {
        Log.d(TAG, "last url " + params.toString());
        if (!isAbsoluteUrl) {
            client.get(getAbsoluteUrl(url), params, responseHandler);
        } else {
            client.get(url, params, responseHandler);
        }
    }

    public static void get(String url, RequestParams params, AsyncHttpResponseHandler responseHandler) {
        Log.d(TAG, "ask url is " + url + ", params is " + params.toString());
        Log.d("johnson", "execute url is " + url + "?" + params.toString());
        client.get(url, params, responseHandler);
    }

    public static void post(String url, RequestParams params, AsyncHttpResponseHandler responseHandler) {
        Log.d("johnson", "post execute url is " + url + "?" + params.toString());
        client.post(url, params, responseHandler);
    }
}
