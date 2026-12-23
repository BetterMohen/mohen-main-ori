package com.mohen.edu.main;

import android.app.ScreencapManager;
import android.app.csdk.CSDKManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.widget.Toast;
import com.jlink.policy.MDMPolicy;
import com.knc.superhramanager.SuperHRAManager;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.util.BitmapUtil;
import com.mohen.edu.main.util.BuBuGaoScreenCapUtil;
import com.mohen.edu.main.util.HangUtils;
import com.mohen.edu.main.util.HuaWeiC5ScreenCapUtil;
import com.mohen.edu.main.util.M10Utils;
import com.mohen.edu.main.util.ScreenShotFromBuffer;
import com.mohen.edu.main.util.SeeWoScreenCapUtil;
import java.io.InputStream;
import java.util.Base64;

/* JADX INFO: loaded from: classes.dex */
public class ScreenOnlyCaptureActivity extends BaseActivity {
    public static final String TAG = "RemoteMic";
    private CSDKManager csdkManager;
    private ScreencapManager mCapManager;
    private IntentFilter mFilter;
    private SuperHRAManager mSuperHRAManager;
    private boolean hasShow = false;
    BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.ScreenOnlyCaptureActivity.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) throws Throwable {
            Log.d("RemoteMic", "receive broadcast " + intent.getAction().toString());
            if (!ScreenOnlyCaptureActivity.this.hasShow && intent.getAction().toString().equals(HuaWeiC5ScreenCapUtil.CAP_SCREEN_FINISH_ACTION)) {
                String stringExtra = intent.getStringExtra("path");
                Log.d("johnson", "C5E capscreen path is " + stringExtra);
                ScreenOnlyCaptureActivity.this.startToCapture(BitmapFactory.decodeFile(stringExtra));
                ScreenOnlyCaptureActivity.this.hasShow = true;
                return;
            }
            if (intent.getAction().toString().equals(SeeWoScreenCapUtil.CAP_SCREEN_FINISH_ACTION)) {
                String stringExtra2 = intent.getStringExtra(SeeWoScreenCapUtil.CAP_FINISH_KEY);
                Log.d("RemoteMic", "seewo capture finish path is " + stringExtra2);
                ScreenOnlyCaptureActivity.this.startToCapture(BitmapFactory.decodeFile(stringExtra2));
                ScreenOnlyCaptureActivity.this.hasShow = true;
                return;
            }
            if (intent.getAction().toString().equals(BuBuGaoScreenCapUtil.CAP_SCREEN_FINISH_ACTION)) {
                ScreenOnlyCaptureActivity.this.startToCapture(ScreenOnlyCaptureActivity.getBubugaoCapImage((Uri) intent.getParcelableExtra("uri"), context));
                ScreenOnlyCaptureActivity.this.hasShow = true;
            }
        }
    };

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log.d("RemoteMic", "onCreate");
        setContentView(R.layout.screen_only_capture_layout);
        init();
    }

    private void init() {
        if (DevicesModel.getDeviceStyle() == 6 || DevicesModel.getDeviceStyle() == 7 || DevicesModel.getDeviceStyle() == 8 || DevicesModel.getDeviceStyle() == 28) {
            this.mCapManager = (ScreencapManager) getSystemService("screencap_service");
            return;
        }
        if (DevicesModel.getDeviceStyle() == 31 || DevicesModel.getDeviceStyle() == 37) {
            this.mCapManager = (ScreencapManager) getSystemService("screencap");
            return;
        }
        if (DevicesModel.getDeviceStyle() == 34) {
            this.mCapManager = (ScreencapManager) getSystemService("screencap");
        } else if (DevicesModel.getDeviceStyle() == 42) {
            this.csdkManager = new CSDKManager(this);
        } else if (DevicesModel.getDeviceStyle() == 46) {
            this.mSuperHRAManager = new SuperHRAManager(this);
        }
    }

    private void registerFilter() {
        IntentFilter intentFilter = new IntentFilter();
        this.mFilter = intentFilter;
        intentFilter.addAction(HuaWeiC5ScreenCapUtil.CAP_SCREEN_FINISH_ACTION);
        Log.d("RemoteMic", "filter add seewo capture finish action");
        this.mFilter.addAction(SeeWoScreenCapUtil.CAP_SCREEN_FINISH_ACTION);
        this.mFilter.addAction(BuBuGaoScreenCapUtil.CAP_SCREEN_FINISH_ACTION);
        registerReceiver(this.mReceiver, this.mFilter);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        sendBroadcast(new Intent(Configure.BroadcastKey.READY_TO_CAPTURE_SCREEN));
        if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33) {
            Log.d("RemoteMic", "register broadcast");
            registerFilter();
        } else if (DevicesModel.getDeviceStyle() == 39 || DevicesModel.getDeviceStyle() == 41) {
            registerFilter();
        }
        capture();
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        sendBroadcast(new Intent(Configure.BroadcastKey.END_TO_CAPTURE_SCREEN));
        if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33) {
            Log.d("RemoteMic", "unregister broadcast");
            unregisterReceiver(this.mReceiver);
        } else if (DevicesModel.getDeviceStyle() == 39 || DevicesModel.getDeviceStyle() == 41) {
            unregisterReceiver(this.mReceiver);
        }
    }

    private void capture() {
        if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33) {
            if (DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 47) {
                if (MoHenApplication.moHenSelf.isControlLing()) {
                    HuaWeiC5ScreenCapUtil.capScreen(this);
                    return;
                }
                if (MoHenApplication.moHenSelf.isControlHand()) {
                    Log.d("johnson", "hang start capture");
                    String strCaptureScreen = HangUtils.captureScreen(this, Environment.getExternalStorageDirectory().toString() + "/Android/data");
                    Log.d("johnson", "hang capture file is " + strCaptureScreen);
                    if (strCaptureScreen == null || strCaptureScreen.equals("")) {
                        Toast.makeText(this, "截屏失败", 0).show();
                        return;
                    } else {
                        startToCapture(BitmapFactory.decodeFile(strCaptureScreen));
                        return;
                    }
                }
                return;
            }
            HuaWeiC5ScreenCapUtil.capScreen(this);
            return;
        }
        if (DevicesModel.getDeviceStyle() == 40) {
            HuaWeiC5ScreenCapUtil.capScreenC5E(this);
            return;
        }
        if (DevicesModel.getDeviceStyle() == 11) {
            Log.d("RemoteMic", "will capture seewo screen");
            SeeWoScreenCapUtil.capScreen(this);
            return;
        }
        if (DevicesModel.getDeviceStyle() == 39 || DevicesModel.getDeviceStyle() == 41) {
            BuBuGaoScreenCapUtil.capScreen(this);
            return;
        }
        try {
            Bitmap bitmapDecodeByteArray = null;
            if (DevicesModel.getDeviceStyle() == 6 || DevicesModel.getDeviceStyle() == 7 || DevicesModel.getDeviceStyle() == 8 || DevicesModel.getDeviceStyle() == 28 || DevicesModel.getDeviceStyle() == 37 || DevicesModel.getDeviceStyle() == 31 || DevicesModel.getDeviceStyle() == 34) {
                Log.d("RemoteMic", "US828 will call CapManager getScreenCap, capManager is " + this.mCapManager);
                byte[] screencap = this.mCapManager.getScreencap();
                Log.d("RemoteMic", "getScreenCap result is " + screencap);
                bitmapDecodeByteArray = BitmapFactory.decodeByteArray(screencap, 0, screencap.length);
            } else if (DevicesModel.getDeviceStyle() == 10) {
                Log.d("RemoteMic", "will capture screen and save into " + Configure.XKP_CAP_PATH);
                boolean zCaptureScreen = MDMPolicy.getInstance(this).captureScreen(Configure.XKP_CAP_PATH);
                Log.d("RemoteMic", "capture screen result is " + zCaptureScreen);
                if (zCaptureScreen) {
                    byte[] bArrBitmapToBytes = BitmapUtil.bitmapToBytes(BitmapFactory.decodeFile(Configure.XKP_CAP_PATH));
                    Log.d("RemoteMic", "capture screen data is " + bArrBitmapToBytes);
                    Bitmap bitmapDecodeByteArray2 = BitmapFactory.decodeByteArray(bArrBitmapToBytes, 0, bArrBitmapToBytes.length);
                    Log.d("RemoteMic", "capture screen bitmap is " + bitmapDecodeByteArray2);
                    bitmapDecodeByteArray = bitmapDecodeByteArray2;
                }
            } else if (DevicesModel.getDeviceStyle() != 13 && DevicesModel.getDeviceStyle() != 14) {
                if (DevicesModel.getDeviceStyle() == 42) {
                    Log.d("johnson", "csdkManager capture is " + this.csdkManager);
                    bitmapDecodeByteArray = this.csdkManager.captureScreen();
                } else if (DevicesModel.getDeviceStyle() == 43 || DevicesModel.getDeviceStyle() == 48 || DevicesModel.getDeviceStyle() == 49) {
                    byte[] bArrCaptureScreen = captureScreen();
                    bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrCaptureScreen, 0, bArrCaptureScreen.length);
                } else if (DevicesModel.getDeviceStyle() == 46) {
                    bitmapDecodeByteArray = this.mSuperHRAManager.captureScreen();
                } else {
                    bitmapDecodeByteArray = new ScreenShotFromBuffer(this).getScreenFromHW();
                }
            }
            if (bitmapDecodeByteArray == null) {
                parentToast(getString(R.string.no_system_limit_can_not_capscreen));
                sendBroadcast(new Intent(Configure.BroadcastKey.END_TO_CAPTURE_SCREEN));
                finish();
            }
            startToCapture(bitmapDecodeByteArray);
        } catch (Exception e) {
            Log.d("RemoteMic", "capture screen exception " + e.getMessage());
            e.printStackTrace();
            parentToast(getString(R.string.no_system_limit_can_not_capscreen));
            sendBroadcast(new Intent(Configure.BroadcastKey.END_TO_CAPTURE_SCREEN));
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startToCapture(Bitmap bitmap) {
        Log.d("johnson", "bitmap is " + bitmap);
        Configure.setTempCaptureBitmap(bitmap);
        Log.d("johnson", "bitmap width = " + bitmap.getWidth() + ", height = " + bitmap.getHeight());
        Intent intent = new Intent();
        if (bitmap.getWidth() > bitmap.getHeight()) {
            intent.setClass(this, ScreenOnlyShowLandScapeActivity.class);
        } else {
            intent.setClass(this, ScreenOnlyShowPortraitActivity.class);
        }
        startActivity(intent);
        finish();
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

    private byte[] captureScreen() {
        try {
            Log.d("RemoteMic", "ScreenOnlyCaptureActivity captureScreen");
            boolean z = true;
            Bundle bundleExecuteMohenApi = M10Utils.executeMohenApi(this, "getScreencap", true);
            if (bundleExecuteMohenApi == null || !bundleExecuteMohenApi.getBoolean("result", false)) {
                z = false;
            }
            Log.i("RemoteMic", "操作结果: " + z);
            if (!z) {
                return null;
            }
            String string = bundleExecuteMohenApi.getString("data_base64");
            Log.i("RemoteMic", "Screenshot data: " + string.length());
            return Base64.getDecoder().decode(string);
        } catch (Exception e) {
            Log.d("RemoteMic", "~~~captureScreen error:" + e.getMessage().toString());
            e.printStackTrace();
            return null;
        }
    }
}
