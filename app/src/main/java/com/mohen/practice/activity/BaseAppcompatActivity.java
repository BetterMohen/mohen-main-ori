package com.mohen.practice.activity;

import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.PowerManager;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.mohen.practice.cfg.PracticeUncaughtException;
import com.tianshaokai.mathkeyboard.utils.LatexUtil;

/* JADX INFO: loaded from: classes2.dex */
public class BaseAppcompatActivity extends AppCompatActivity {
    protected int spendTime;
    protected long startTime;
    private String[] storagePermission = {"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};
    private String path = Environment.getExternalStorageDirectory() + "/mohen/practice/";
    private PowerManager mPowerManager = null;
    private PowerManager.WakeLock mWakeLock = null;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Thread.setDefaultUncaughtExceptionHandler(new PracticeUncaughtException(this));
        if (Build.VERSION.SDK_INT >= 23) {
            if (ContextCompat.checkSelfPermission(this, this.storagePermission[0]) != 0) {
                ActivityCompat.requestPermissions(this, this.storagePermission, 100);
                return;
            } else {
                LatexUtil.init(this, this.path);
                return;
            }
        }
        LatexUtil.init(this, this.path);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode != 100 || Build.VERSION.SDK_INT < 23) {
            return;
        }
        if (grantResults[0] != 0) {
            if (!shouldShowRequestPermissionRationale(permissions[0])) {
                Toast.makeText(this, "需要开启权限", 0).show();
                return;
            } else {
                finish();
                return;
            }
        }
        Toast.makeText(this, "权限获取成功", 0).show();
        LatexUtil.init(this, this.path);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.startTime = System.currentTimeMillis();
        if (this.mPowerManager == null) {
            this.mPowerManager = (PowerManager) getSystemService("power");
        }
        if (this.mWakeLock == null) {
            this.mWakeLock = this.mPowerManager.newWakeLock(536870922, "BaseAppcompatActivity:mohen");
        }
        this.mWakeLock.acquire();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        PowerManager.WakeLock wakeLock = this.mWakeLock;
        if (wakeLock != null) {
            wakeLock.release();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.spendTime = (int) ((System.currentTimeMillis() - this.startTime) / 1000);
    }
}
