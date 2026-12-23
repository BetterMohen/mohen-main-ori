package com.mohen.edu.main;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.util.PasswordDialog;

/* JADX INFO: loaded from: classes.dex */
public class TranstionActivity extends BaseActivity {
    public static final int TYPE_SHOW_MANAGER = 1;
    public static final int TYPE_TO_WIFI = 0;
    private Button btnClearCategary;
    private boolean isNew = false;
    private ImageView ivWifiSettings;
    private LinearLayout llManagerLayout;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log.d("johnson", "onCreate~");
        setContentView(R.layout.activity_transtion_layout);
        this.llManagerLayout = (LinearLayout) findViewById(R.id.llManagerLayout);
        Button button = (Button) findViewById(R.id.btnClearCategary);
        this.btnClearCategary = button;
        button.setOnClickListener(this);
        ImageView imageView = (ImageView) findViewById(R.id.btnWifiSetting);
        this.ivWifiSettings = imageView;
        imageView.setOnClickListener(this);
        this.isNew = true;
        int intExtra = getIntent().getIntExtra("type", 0);
        if (intExtra == 0) {
            this.llManagerLayout.setVisibility(8);
            startActivity(new Intent("android.settings.WIFI_SETTINGS"));
        } else if (intExtra == 1) {
            this.llManagerLayout.setVisibility(0);
            createDialog();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        Log.d("johnson", "onStart~");
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Log.d("johnson", "onResume~");
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        Log.d("johnson", "onPause~");
    }

    @Override // com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == R.id.btnClearCategary) {
            MoHenApplication.moHenSelf.setLimitSettings("");
        } else if (view.getId() == R.id.btnWifiSetting) {
            Intent intent = new Intent(this.mContext, (Class<?>) TranstionActivity.class);
            intent.putExtra("type", 0);
            intent.setFlags(268435456);
            this.mContext.startActivity(intent);
        }
    }

    private void createDialog() {
        new PasswordDialog(this, new PasswordDialog.InputCallback() { // from class: com.mohen.edu.main.TranstionActivity.1
            @Override // com.mohen.edu.main.util.PasswordDialog.InputCallback
            public void passwordRight() {
            }

            @Override // com.mohen.edu.main.util.PasswordDialog.InputCallback
            public void passwordWrong() {
                Toast.makeText(TranstionActivity.this, "密码错误", 1).show();
                TranstionActivity.this.finish();
            }

            @Override // com.mohen.edu.main.util.PasswordDialog.InputCallback
            public void dialogCancel() {
                TranstionActivity.this.finish();
            }
        }).createSettingDialog();
    }
}
