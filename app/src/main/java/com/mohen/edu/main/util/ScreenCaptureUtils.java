package com.mohen.edu.main.util;

import android.app.ScreencapManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Log;
import com.jlink.policy.MDMPolicy;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class ScreenCaptureUtils {
    public static final String BROADCAST_NOTIFY_CAPTURE = "broadcast_notify_capture";
    public static final String BROADCAST_NOTIFY_END_CAPTURE = "broadcast_notify_end_capture";
    public static final String CAPTURE_PATH = Configure.PHOTO_METE + "capture_temp";
    private static ScreenCaptureUtils mInstance;
    private ScreencapManager mCapManager;
    private Context mContext;
    private IntentFilter mIntentFilter;
    BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.util.ScreenCaptureUtils.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) throws Throwable {
            if (intent.getAction().toString().equals(HuaWeiC5ScreenCapUtil.CAP_SCREEN_FINISH_ACTION)) {
                ScreenCaptureUtils.this.achieveCapture(true, BitmapFactory.decodeFile(intent.getStringExtra("path")));
                return;
            }
            if (intent.getAction().toString().equals(SeeWoScreenCapUtil.CAP_SCREEN_FINISH_ACTION)) {
                ScreenCaptureUtils.this.achieveCapture(true, BitmapFactory.decodeFile(intent.getStringExtra(SeeWoScreenCapUtil.CAP_FINISH_KEY)));
            } else if (intent.getAction().toString().equals(BuBuGaoScreenCapUtil.CAP_SCREEN_FINISH_ACTION)) {
                ScreenCaptureUtils.this.achieveCapture(true, ScreenCaptureUtils.getBubugaoCapImage((Uri) intent.getParcelableExtra("uri"), context));
            } else if (intent.getAction().toString().equals("broadcast_notify_capture")) {
                Log.d("johnson", "ScreenCaptureUtils receive broadcast broadcast_notify_capture");
                ScreenCaptureUtils.this.capture();
            }
        }
    };

    public static ScreenCaptureUtils getInstance(Context context) {
        if (mInstance == null) {
            mInstance = new ScreenCaptureUtils(context);
        }
        return mInstance;
    }

    public ScreenCaptureUtils(Context context) {
        Log.d("johnson", "ScreenCaptureUtils init");
        this.mContext = context;
        if (DevicesModel.getDeviceStyle() == 6 || DevicesModel.getDeviceStyle() == 7 || DevicesModel.getDeviceStyle() == 8 || DevicesModel.getDeviceStyle() == 28) {
            this.mCapManager = (ScreencapManager) context.getSystemService("screencap_service");
        } else if (DevicesModel.getDeviceStyle() == 31 || DevicesModel.getDeviceStyle() == 37 || DevicesModel.getDeviceStyle() == 34) {
            this.mCapManager = (ScreencapManager) context.getSystemService("screencap");
        }
        IntentFilter intentFilter = new IntentFilter();
        this.mIntentFilter = intentFilter;
        intentFilter.addAction(HuaWeiC5ScreenCapUtil.CAP_SCREEN_FINISH_ACTION);
        this.mIntentFilter.addAction(SeeWoScreenCapUtil.CAP_SCREEN_FINISH_ACTION);
        this.mIntentFilter.addAction(BuBuGaoScreenCapUtil.CAP_SCREEN_FINISH_ACTION);
        this.mIntentFilter.addAction("broadcast_notify_capture");
        context.registerReceiver(this.mReceiver, this.mIntentFilter);
    }

    public void end() {
        try {
            mInstance = null;
            this.mContext.unregisterReceiver(this.mReceiver);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:78:0x013e  */
    public void capture() {
        Bitmap bitmapDecodeByteArray;
        if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33) {
            HuaWeiC5ScreenCapUtil.capScreen(this.mContext);
            return;
        }
        if (DevicesModel.getDeviceStyle() == 11) {
            SeeWoScreenCapUtil.capScreen(this.mContext);
            return;
        }
        if (DevicesModel.getDeviceStyle() == 39 || DevicesModel.getDeviceStyle() == 41) {
            BuBuGaoScreenCapUtil.capScreen(this.mContext);
            return;
        }
        try {
            if (DevicesModel.getDeviceStyle() == 6 || DevicesModel.getDeviceStyle() == 7 || DevicesModel.getDeviceStyle() == 8 || DevicesModel.getDeviceStyle() == 28 || DevicesModel.getDeviceStyle() == 37 || DevicesModel.getDeviceStyle() == 31 || DevicesModel.getDeviceStyle() == 34) {
                byte[] screencap = this.mCapManager.getScreencap();
                bitmapDecodeByteArray = BitmapFactory.decodeByteArray(screencap, 0, screencap.length);
            } else if (DevicesModel.getDeviceStyle() == 10) {
                if (MDMPolicy.getInstance(this.mContext).captureScreen(Configure.XKP_CAP_PATH)) {
                    byte[] bArrBitmapToBytes = BitmapUtil.bitmapToBytes(BitmapFactory.decodeFile(Configure.XKP_CAP_PATH));
                    bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrBitmapToBytes, 0, bArrBitmapToBytes.length);
                } else {
                    bitmapDecodeByteArray = null;
                }
            } else if (DevicesModel.getDeviceStyle() == 13 || DevicesModel.getDeviceStyle() == 14) {
                bitmapDecodeByteArray = null;
            } else {
                bitmapDecodeByteArray = new ScreenShotFromBuffer(this.mContext).getScreenFromHW();
            }
            if (bitmapDecodeByteArray == null) {
                achieveCapture(false, null);
            } else {
                achieveCapture(true, bitmapDecodeByteArray);
            }
        } catch (Exception e) {
            e.printStackTrace();
            achieveCapture(false, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x002e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static Bitmap getBubugaoCapImage(Uri uri, Context context) throws Throwable {
        InputStream inputStreamOpenInputStream;
        Bitmap bitmapDecodeStream = null;
        bitmapDecodeStream = null;
        bitmapDecodeStream = null;
        InputStream inputStream = null;
        try {
            if (uri == null) {
                return null;
            }
            try {
                inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                try {
                    try {
                        bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
                        if (inputStreamOpenInputStream != null) {
                            inputStreamOpenInputStream.close();
                        }
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                        if (inputStreamOpenInputStream != null) {
                            inputStreamOpenInputStream.close();
                        }
                        return bitmapDecodeStream;
                    }
                } catch (Throwable th) {
                    th = th;
                    inputStream = inputStreamOpenInputStream;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                inputStreamOpenInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th;
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        return bitmapDecodeStream;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void achieveCapture(boolean z, Bitmap bitmap) {
        Log.d("johnson", "ScreenCaptureUtils send broadcast broadcast_notify_end_capture");
        String str = CAPTURE_PATH;
        BitmapUtil.saveBitmap(str, bitmap);
        Intent intent = new Intent("broadcast_notify_end_capture");
        intent.putExtra("success", z);
        intent.putExtra("path", str);
        this.mContext.sendBroadcast(intent);
    }
}
