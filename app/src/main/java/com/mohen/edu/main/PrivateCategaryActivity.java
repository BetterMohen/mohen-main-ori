package com.mohen.edu.main;

import android.os.Bundle;
import com.mohen.edu.main.view.CustomWebView;

/* JADX INFO: loaded from: classes.dex */
public class PrivateCategaryActivity extends BaseActivity {
    private CustomWebView webView;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_private_layout);
        CustomWebView customWebView = (CustomWebView) findViewById(R.id.webView);
        this.webView = customWebView;
        customWebView.loadUrl("file:////android_asset/private.htm");
        this.webView.setInitialScale(150);
    }
}
