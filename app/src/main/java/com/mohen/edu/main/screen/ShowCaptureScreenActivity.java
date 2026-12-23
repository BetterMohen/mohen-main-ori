package com.mohen.edu.main.screen;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.util.ScreenShotFromBuffer;
import com.mohen.edu.main.view.ShotView;

/* JADX INFO: loaded from: classes.dex */
public class ShowCaptureScreenActivity extends BaseActivity {
    private ShotView shotview;
    private UserInfo userInfo;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_shotscreen);
        UserInfo myInfo = getMyInfo();
        this.userInfo = myInfo;
        if (myInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
            return;
        }
        ShotView shotView = (ShotView) findViewById(R.id.shot_view);
        this.shotview = shotView;
        shotView.setIsRunning(true);
        this.shotview.setUserKey(this.userInfo.getUserKey());
        Bitmap bitmap = this.shotview.getBitmap();
        if (bitmap != null) {
            bitmap.recycle();
        }
        try {
            Bitmap screenFromHW = new ScreenShotFromBuffer(this).getScreenFromHW();
            if (screenFromHW == null) {
                parentToast(getString(R.string.no_system_limit_can_not_capscreen));
                sendBroadcast(new Intent(Configure.BroadcastKey.END_TO_CAPTURE_SCREEN));
                finish();
            }
            this.shotview.setBitmap(screenFromHW);
        } catch (Exception e) {
            e.printStackTrace();
            parentToast(getString(R.string.no_system_limit_can_not_capscreen));
            sendBroadcast(new Intent(Configure.BroadcastKey.END_TO_CAPTURE_SCREEN));
            finish();
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Log.d("johnson", "send broadcast ready to capture screen");
        sendBroadcast(new Intent(Configure.BroadcastKey.READY_TO_CAPTURE_SCREEN));
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        Log.d("johnson", "send broadcast end to capture screen");
        sendBroadcast(new Intent(Configure.BroadcastKey.END_TO_CAPTURE_SCREEN));
    }
}
