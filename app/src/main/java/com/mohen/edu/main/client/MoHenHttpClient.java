package com.mohen.edu.main.client;

import android.util.Log;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.util.Logger;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes.dex */
public class MoHenHttpClient {
    private static AsyncHttpClient client = new AsyncHttpClient();
    private static OkHttpClient okHttpClient = new OkHttpClient.Builder().connectTimeout(10, TimeUnit.SECONDS).readTimeout(15, TimeUnit.SECONDS).writeTimeout(15, TimeUnit.SECONDS).callTimeout(30, TimeUnit.SECONDS).build();

    public interface OkHttpCallBack {
        void onFailure(String str, String str2);

        void onResponse(String str, String str2);
    }

    static {
        client.setTimeout(20000);
    }

    public static void okHttpGetAbsolute(String str, RequestParams requestParams, boolean z, OkHttpCallBack okHttpCallBack) {
        if (z) {
            okHttpGet(getAbsoluteUrl(str), requestParams, okHttpCallBack);
        } else {
            okHttpGet(str, requestParams, okHttpCallBack);
        }
    }

    public static void okHttpGet(final String str, RequestParams requestParams, final OkHttpCallBack okHttpCallBack) {
        Request requestBuild = new Request.Builder().url(str + "?" + requestParams.toString()).build();
        Log.d("johnson", "request url is " + requestBuild.url().getUrl());
        okHttpClient.newCall(requestBuild).enqueue(new Callback() { // from class: com.mohen.edu.main.client.MoHenHttpClient.1
            @Override // okhttp3.Callback
            public void onFailure(Call call, final IOException iOException) {
                MoHenApplication.getBaseActivity().runOnUiThread(new Runnable() { // from class: com.mohen.edu.main.client.MoHenHttpClient.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        okHttpCallBack.onFailure(iOException.getMessage(), str);
                    }
                });
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                ResponseBody responseBodyBody = response.body();
                try {
                    final String strString = responseBodyBody.string();
                    MoHenApplication.getBaseActivity().runOnUiThread(new Runnable() { // from class: com.mohen.edu.main.client.MoHenHttpClient.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            okHttpCallBack.onResponse(strString, str);
                        }
                    });
                    if (responseBodyBody != null) {
                        responseBodyBody.close();
                    }
                } catch (Throwable th) {
                    if (responseBodyBody != null) {
                        try {
                            responseBodyBody.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
        });
    }

    public static void okHttpPostMimeType(final String str, byte[] bArr, String str2, String str3, final OkHttpCallBack okHttpCallBack) {
        Log.d("johnson", "post url is " + str + ", fileName is " + str2);
        okHttpClient.newCall(new Request.Builder().url(str).post(new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("file", str2, RequestBody.create(bArr, MediaType.parse(str3))).build()).build()).enqueue(new Callback() { // from class: com.mohen.edu.main.client.MoHenHttpClient.2
            @Override // okhttp3.Callback
            public void onFailure(Call call, final IOException iOException) {
                MoHenApplication.getBaseActivity().runOnUiThread(new Runnable() { // from class: com.mohen.edu.main.client.MoHenHttpClient.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        okHttpCallBack.onFailure(iOException.getMessage(), str);
                    }
                });
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                ResponseBody responseBodyBody = response.body();
                try {
                    final String strString = responseBodyBody.string();
                    Log.d("johnson", "post result is " + strString);
                    MoHenApplication.getBaseActivity().runOnUiThread(new Runnable() { // from class: com.mohen.edu.main.client.MoHenHttpClient.2.2
                        @Override // java.lang.Runnable
                        public void run() {
                            okHttpCallBack.onResponse(strString, str);
                        }
                    });
                    if (responseBodyBody != null) {
                        responseBodyBody.close();
                    }
                } catch (Throwable th) {
                    if (responseBodyBody != null) {
                        try {
                            responseBodyBody.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
        });
    }

    private static String getAbsoluteUrl(String str) {
        String str2 = ImportantUrl.getAddressPreURLDefine() + str;
        Logger.debug("command url is " + str2);
        return str2;
    }
}
