package com.mohen.edu.main;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.mohen.edu.main.application.MoHenApplication;

/* JADX INFO: loaded from: classes.dex */
public class ControlVersionSettingsActivity extends BaseActivity {
    private Button btnSureUser;
    private RadioButton rbCom;
    private RadioButton rbHang;
    private RadioButton rbLing;
    private RadioButton rbMulti;
    private RadioButton rbSingle;
    private RadioGroup rgGroup;
    private RadioGroup rgGroupLauncher;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_control_settings);
        this.rgGroup = (RadioGroup) findViewById(R.id.rgGroup);
        this.rbCom = (RadioButton) findViewById(R.id.rbCom);
        this.rbLing = (RadioButton) findViewById(R.id.rbLing);
        this.rbHang = (RadioButton) findViewById(R.id.rbHang);
        this.btnSureUser = (Button) findViewById(R.id.btnSureUser);
        this.rgGroupLauncher = (RadioGroup) findViewById(R.id.rgGroupLauncher);
        this.rbSingle = (RadioButton) findViewById(R.id.rbSingle);
        this.rbMulti = (RadioButton) findViewById(R.id.rbMulti);
        if (MoHenApplication.moHenSelf.isControlCom()) {
            this.rbCom.setChecked(true);
        } else if (MoHenApplication.moHenSelf.isControlLing()) {
            this.rbLing.setChecked(true);
        } else if (MoHenApplication.moHenSelf.isControlHand()) {
            this.rbHang.setChecked(true);
        }
        Log.d("johnson", "userQuaType is " + MoHenApplication.moHenSelf.getSharedPreferences().getString(MoHenApplication.USER_QUA_TYPE, MoHenApplication.USER_QUA_TYPE_SINGLE));
        if (MoHenApplication.moHenSelf.isUserQuaTypeSingle()) {
            this.rbSingle.setChecked(true);
        } else if (MoHenApplication.moHenSelf.isUserQuaTypeMulti()) {
            this.rbMulti.setChecked(true);
        }
        this.rgGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.mohen.edu.main.ControlVersionSettingsActivity.1
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                if (i == R.id.rbCom) {
                    Log.d("johnson", "set control type is com");
                    MoHenApplication.moHenSelf.getSharedEditor().putString(MoHenApplication.CONTROL_TYPE, MoHenApplication.CON_TYPE_COM).commit();
                    Log.d("johnson", "after set is " + MoHenApplication.moHenSelf.getSharedPreferences().getString(MoHenApplication.CONTROL_TYPE, ""));
                } else if (i == R.id.rbLing) {
                    Log.d("johnson", "set control type is ling");
                    MoHenApplication.moHenSelf.getSharedEditor().putString(MoHenApplication.CONTROL_TYPE, MoHenApplication.CON_TYPE_LING).commit();
                    Log.d("johnson", "after set is " + MoHenApplication.moHenSelf.getSharedPreferences().getString(MoHenApplication.CONTROL_TYPE, ""));
                } else if (i == R.id.rbHang) {
                    Log.d("johnson", "set control type is hang");
                    MoHenApplication.moHenSelf.getSharedEditor().putString(MoHenApplication.CONTROL_TYPE, MoHenApplication.CON_TYPE_HANG).commit();
                    Log.d("johnson", "after set is " + MoHenApplication.moHenSelf.getSharedPreferences().getString(MoHenApplication.CONTROL_TYPE, ""));
                }
            }
        });
        this.rgGroupLauncher.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.mohen.edu.main.ControlVersionSettingsActivity.2
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                if (i == R.id.rbSingle) {
                    Log.d("johnson", "set user qua type is single");
                    MoHenApplication.moHenSelf.getSharedEditor().putString(MoHenApplication.USER_QUA_TYPE, MoHenApplication.USER_QUA_TYPE_SINGLE).commit();
                } else if (i == R.id.rbMulti) {
                    Log.d("johnson", "set user qua type is multi");
                    MoHenApplication.moHenSelf.getSharedEditor().putString(MoHenApplication.USER_QUA_TYPE, MoHenApplication.USER_QUA_TYPE_MULTI).commit();
                }
            }
        });
        this.btnSureUser.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.ControlVersionSettingsActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!ControlVersionSettingsActivity.this.rbSingle.isChecked()) {
                    if (ControlVersionSettingsActivity.this.rbMulti.isChecked()) {
                        Log.d("johnson", "choose multi user");
                        ControlVersionSettingsActivity.this.startActivity(new Intent(ControlVersionSettingsActivity.this, (Class<?>) MultiUserLauncherActivity.class));
                    }
                } else {
                    ControlVersionSettingsActivity.this.startActivity(new Intent(ControlVersionSettingsActivity.this, (Class<?>) LoginActivity.class));
                }
                ControlVersionSettingsActivity.this.finish();
            }
        });
    }
}
