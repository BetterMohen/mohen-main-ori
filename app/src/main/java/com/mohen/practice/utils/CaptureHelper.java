package com.mohen.practice.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class CaptureHelper {
    public static final String BROADCAST_NOTIFY_CAPTURE = "broadcast_notify_capture";
    public static final String BROADCAST_NOTIFY_END_CAPTURE = "broadcast_notify_end_capture";
    public static final int CAPTURE_CROP_RESULT = 107;
    public static final String CAPTURE_CROP_SAVE_PATH = "/sdcard/mohen/photo/capture_crop_temp";
    private static CaptureHelper mInstance;
    private CaptureCallback mCallback;
    private Context mContext;
    private IntentFilter mIntentFilter;
    BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.mohen.practice.utils.CaptureHelper.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().toString().equalsIgnoreCase("broadcast_notify_end_capture")) {
                if (!intent.getBooleanExtra("success", false)) {
                    if (CaptureHelper.this.mCallback != null) {
                        CaptureHelper.this.mCallback.captureFail();
                    }
                } else {
                    String stringExtra = intent.getStringExtra("path");
                    if (CaptureHelper.this.mCallback != null) {
                        CaptureHelper.this.mCallback.captureSuccess(stringExtra);
                    }
                }
            }
        }
    };

    public interface CaptureCallback {
        void captureFail();

        void captureSuccess(String path);
    }

    public static CaptureHelper getInstance(Context mContext, CaptureCallback mCallback) {
        if (mInstance == null) {
            mInstance = new CaptureHelper(mContext, mCallback);
        }
        return mInstance;
    }

    public CaptureHelper(Context mContext, CaptureCallback mCallback) {
        this.mContext = mContext;
        this.mCallback = mCallback;
        IntentFilter intentFilter = new IntentFilter();
        this.mIntentFilter = intentFilter;
        intentFilter.addAction("broadcast_notify_end_capture");
        this.mContext.registerReceiver(this.mReceiver, this.mIntentFilter);
    }

    public void sendCommandToCapture() {
        Log.d("johnson", "send broadcast to capture broadcast_notify_capture");
        this.mContext.sendBroadcast(new Intent("broadcast_notify_capture"));
    }

    public void end() {
        try {
            this.mContext.unregisterReceiver(this.mReceiver);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
