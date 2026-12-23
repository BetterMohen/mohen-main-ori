package com.mohen.practice.utils;

import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.mohen.practice.MyApplication;
import com.mohen.practice.cfg.Config;
import com.mohen.practice.http.MoHenHttpClient;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import org.apache.http.Header;

/* JADX INFO: loaded from: classes2.dex */
public class UploadUtils {
    public static final int TIME = 500;
    private UploadCallback mCallback;
    private int progress = 0;
    private Handler mHandler = new Handler() { // from class: com.mohen.practice.utils.UploadUtils.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            if (msg.what != 0 || UploadUtils.this.getProgress() >= 100 || UploadUtils.this.mCallback == null) {
                return;
            }
            UploadUtils.this.mCallback.uploadProgress(UploadUtils.this.getProgress());
            UploadUtils.this.mHandler.sendEmptyMessageDelayed(0, 500L);
        }
    };

    public interface UploadCallback {
        void uploadFail(String error);

        void uploadProgress(int progress);

        void uploadSuccess(String result);
    }

    public void setUploadCallback(UploadCallback mCallback) {
        this.mCallback = mCallback;
    }

    public void uploadFile(String content, String path) {
        String baseUrl;
        RequestParams requestParams = new RequestParams();
        requestParams.put("file", (InputStream) new ByteArrayInputStream(FileUtil.getBytesFromFile(path)));
        if (Config.debug) {
            baseUrl = MyApplication.getDebugUrl() + "home/mpcmd.ashx";
        } else {
            baseUrl = MyApplication.getBaseUrl();
        }
        Log.d("johnson", "post url is " + baseUrl + "?" + content);
        MoHenHttpClient.post(baseUrl + "?" + content, requestParams, new AsyncHttpResponseHandler() { // from class: com.mohen.practice.utils.UploadUtils.2
            @Override // com.loopj.android.http.AsyncHttpResponseHandler
            public void onFailure(int arg0, Header[] arg1, byte[] arg2, Throwable arg3) {
                super.onFailure(arg0, arg1, arg2, arg3);
                Log.d("johnson", "onFailure info is " + arg3.toString());
                if (UploadUtils.this.mCallback != null) {
                    UploadUtils.this.mCallback.uploadFail(arg3.getMessage().toString());
                }
                UploadUtils.this.mHandler.removeMessages(0);
            }

            @Override // com.loopj.android.http.AsyncHttpResponseHandler
            public void onFinish() {
                super.onFinish();
            }

            @Override // com.loopj.android.http.AsyncHttpResponseHandler
            public void onProgress(int bytesWritten, int totalSize) {
                super.onProgress(bytesWritten, totalSize);
                int i = (bytesWritten * 100) / totalSize;
                Log.d("johnson", "progress is " + i);
                UploadUtils.this.setProgress(i);
            }

            @Override // com.loopj.android.http.AsyncHttpResponseHandler
            public void onStart() {
                super.onStart();
            }

            @Override // com.loopj.android.http.AsyncHttpResponseHandler
            public void onSuccess(int arg0, Header[] arg1, byte[] arg2) {
                super.onSuccess(arg0, arg1, arg2);
                String str = new String(arg2);
                Log.d("johnson", "UploadUtils onSuccess " + str);
                if (UploadUtils.this.mCallback != null) {
                    UploadUtils.this.mCallback.uploadSuccess(str);
                }
                UploadUtils.this.mHandler.removeMessages(0);
            }
        });
        this.mHandler.sendEmptyMessageDelayed(0, 500L);
    }

    public int getProgress() {
        return this.progress;
    }

    public void setProgress(int progress) {
        this.progress = progress;
    }
}
