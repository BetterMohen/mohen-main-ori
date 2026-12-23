package com.mohen.edu.main;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.util.IntentUtil;

/* JADX INFO: loaded from: classes.dex */
public class HuaWeiBoardSettingsActivity extends BaseActivity {
    private Button btnManager;
    private Button btnNewTactics;
    private Button btnSettings;
    private Button btnShop;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.board_settings_layout);
        init();
    }

    private void init() {
        this.btnSettings = (Button) findViewById(R.id.btnSettings);
        this.btnManager = (Button) findViewById(R.id.btnManager);
        this.btnShop = (Button) findViewById(R.id.btnShop);
        this.btnNewTactics = (Button) findViewById(R.id.btnNewTactics);
        this.btnSettings.setOnClickListener(this);
        this.btnManager.setOnClickListener(this);
        this.btnShop.setOnClickListener(this);
        this.btnNewTactics.setOnClickListener(this);
    }

    @Override // com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == R.id.btnSettings) {
            IntentUtil.startIntentByPackageName(this, "com.android.settings");
            return;
        }
        if (view.getId() == R.id.btnManager) {
            if (Build.VERSION.SDK_INT >= 28) {
                Intent intent = new Intent(Configure.BroadcastKey.LING_CHUANG_ACTION_OPEN_ADMIN);
                intent.setPackage("com.android.launcher3");
                sendBroadcast(intent);
                return;
            }
            sendBroadcast(new Intent(Configure.BroadcastKey.LING_CHUANG_ACTION_OPEN_ADMIN));
            return;
        }
        if (view.getId() == R.id.btnShop) {
            IntentUtil.startIntentByPackageName(this, "com.ndwill.swd.appstore");
        } else if (view.getId() == R.id.btnNewTactics) {
            IntentUtil.startIntentByPackageName(this, "com.android.launcher3");
        }
    }
}
