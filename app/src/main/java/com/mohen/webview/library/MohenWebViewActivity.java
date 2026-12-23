package com.mohen.webview.library;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public class MohenWebViewActivity extends Activity {
    public static final String EXTRA_URL = "com.mohen.webview.library.EXTRA_URL";
    private String mEntryUrl;
    private MohenWebView mWebView;

    public static void start(Context context, String url) {
        Intent intent = new Intent(context, (Class<?>) MohenWebViewActivity.class);
        intent.putExtra(EXTRA_URL, url);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        MohenWebView mohenWebView = new MohenWebView(this);
        this.mWebView = mohenWebView;
        setContentView(mohenWebView);
        String stringExtra = getIntent().getStringExtra(EXTRA_URL);
        if (stringExtra == null || stringExtra.isEmpty()) {
            return;
        }
        this.mEntryUrl = stringExtra;
        this.mWebView.loadUrl(stringExtra);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        MohenWebView mohenWebView = this.mWebView;
        if (mohenWebView != null) {
            String currentUrl = mohenWebView.getCurrentUrl();
            if (currentUrl != null && currentUrl.equals(this.mEntryUrl)) {
                finish();
                return;
            } else if (this.mWebView.goBack()) {
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        MohenWebView mohenWebView = this.mWebView;
        if (mohenWebView != null) {
            mohenWebView.destroy();
            this.mWebView = null;
        }
        super.onDestroy();
    }
}
