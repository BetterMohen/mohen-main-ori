package com.mohen.edu.main.bc.qiang;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.PowerManager;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.util.PermissionManager;
import org.opencv.videoio.Videoio;

/* JADX INFO: loaded from: classes.dex */
public class H264DecoderActivity extends BaseActivity {
    private static final String TAG = "johnson";
    private StreamReceiver mStreamReceiver;
    private SurfaceHolder mSurfaceHolder;
    private SurfaceView mSurfaceView;
    private PowerManager.WakeLock mWakeLock;
    private PowerManager pManager;
    private long time = 0;
    private BroadcastReceiver receiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.bc.qiang.H264DecoderActivity.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.mohen.broadcast.CLOSE")) {
                Log.d("johnson", "receive broadcast close me");
                H264DecoderActivity.this.close();
            }
        }
    };

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        Log.d("johnson", "H264Decoder onCreate");
        setContentView(R.layout.activity_h264_decoder);
        getWindow().getDecorView().setSystemUiVisibility(Videoio.CV_CAP_PROP_PREVIEW_FORMAT);
        this.mSurfaceView = (SurfaceView) findViewById(R.id.surfaceView);
        getWindow().setFlags(1024, 1024);
        SurfaceHolder holder = this.mSurfaceView.getHolder();
        this.mSurfaceHolder = holder;
        holder.addCallback(new SurfaceHolder.Callback() { // from class: com.mohen.edu.main.bc.qiang.H264DecoderActivity.1
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
                Log.d("johnson", "surfaceCreated valid is " + surfaceHolder.getSurface().isValid());
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                if (H264DecoderActivity.this.time == 0) {
                    Log.d("johnson", "surfaceChanged setSurface " + surfaceHolder.getSurface().isValid());
                    StreamReceiver.setSurface(surfaceHolder.getSurface());
                    H264DecoderActivity.this.time = System.currentTimeMillis();
                    return;
                }
                if (System.currentTimeMillis() - H264DecoderActivity.this.time > 1000) {
                    Log.d("johnson", "surfaceChanged setSurface " + surfaceHolder.getSurface().isValid());
                    StreamReceiver.setSurface(surfaceHolder.getSurface());
                    H264DecoderActivity.this.time = System.currentTimeMillis();
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                if (H264DecoderActivity.this.mStreamReceiver != null) {
                    StreamReceiver unused = H264DecoderActivity.this.mStreamReceiver;
                    StreamReceiver.setSurface(null);
                }
            }
        });
        PermissionManager.startServiceByVersion(this, StreamReceiver.class);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        StreamReceiver streamReceiver = this.mStreamReceiver;
        if (streamReceiver != null) {
            streamReceiver.onDestroy();
            this.mStreamReceiver = null;
        }
        stopService(new Intent(this, (Class<?>) StreamReceiver.class));
        close();
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.pManager == null) {
            this.pManager = (PowerManager) getSystemService("power");
        }
        if (this.mWakeLock == null) {
            PowerManager.WakeLock wakeLockNewWakeLock = this.pManager.newWakeLock(536870922, "BaseActivity:mohen");
            this.mWakeLock = wakeLockNewWakeLock;
            wakeLockNewWakeLock.acquire();
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.mohen.broadcast.CLOSE");
        registerReceiver(this.receiver, intentFilter);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        PowerManager.WakeLock wakeLock = this.mWakeLock;
        if (wakeLock != null && wakeLock.isHeld()) {
            this.mWakeLock.release();
        }
        unregisterReceiver(this.receiver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void close() {
        stopService(new Intent(this, (Class<?>) StreamReceiver.class));
        if (isFinishing()) {
            return;
        }
        finish();
    }
}
