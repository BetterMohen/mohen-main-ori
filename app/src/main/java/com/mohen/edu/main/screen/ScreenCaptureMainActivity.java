package com.mohen.edu.main.screen;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.widget.Toast;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class ScreenCaptureMainActivity extends Activity {
    public static final int REQUEST_MEDIA_PROJECTION = 10387;
    public static final int TYPE_CAPTURE = 0;
    public static final int TYPE_CIRCLE = 1;
    public static final String TYPE_KEY = "type";
    private int type = 0;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log.d("johnson", "ScreenCaptureMainActivity onCreate~");
        requestWindowFeature(1);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getWindow().setDimAmount(0.0f);
        this.type = getIntent().getIntExtra("type", 0);
        initPath();
        requestScreenShot();
    }

    private void initPath() {
        File file = new File(Environment.getExternalStorageDirectory() + "/screenshort/");
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    public void requestScreenShot() {
        if (Build.VERSION.SDK_INT >= 21) {
            startActivityForResult(((MediaProjectionManager) getSystemService("media_projection")).createScreenCaptureIntent(), REQUEST_MEDIA_PROJECTION);
        } else {
            toast("版本过低,无法截屏");
        }
    }

    private void toast(String str) {
        Toast.makeText(this, str, 1).show();
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 10387 && i2 == -1 && intent != null) {
            int i3 = this.type;
            if (i3 == 0) {
                new Shotter(this, intent).startScreenShot(new Shotter.OnShotListener() { // from class: com.mohen.edu.main.screen.ScreenCaptureMainActivity.1
                    @Override // com.mohen.edu.main.screen.Shotter.OnShotListener
                    public void onFinish(String str) {
                        ScreenCaptureMainActivity.this.finish();
                    }
                });
            } else if (i3 == 1) {
                new Shotter(this, intent).startScreenShot(new Shotter.OnShotListener() { // from class: com.mohen.edu.main.screen.ScreenCaptureMainActivity.2
                    @Override // com.mohen.edu.main.screen.Shotter.OnShotListener
                    public void onFinish(String str) {
                        ScreenCaptureMainActivity.this.finish();
                    }
                });
            }
        }
    }
}
