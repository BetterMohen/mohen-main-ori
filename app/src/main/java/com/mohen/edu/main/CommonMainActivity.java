package com.mohen.edu.main;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.mohen.edu.main.application.MoHenApplication;

/* JADX INFO: loaded from: classes.dex */
public class CommonMainActivity extends BaseActivity {
    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String string = MoHenApplication.moHenSelf.getSharedPreferences().getString(MoHenApplication.USER_QUA_TYPE, MoHenApplication.USER_QUA_TYPE_SINGLE);
        Log.d("johnson", "userQuaType is " + string);
        if (string.equals(MoHenApplication.USER_QUA_TYPE_SINGLE)) {
            startActivity(new Intent(this, (Class<?>) DynamicLauncherActivity.class));
        } else {
            startActivity(new Intent(this, (Class<?>) MoreUserLauncherActivity.class));
        }
        finish();
    }
}
