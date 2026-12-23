package com.mohen.edu.main;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.mohen.edu.main.core.CommonJsBridge;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.view.CustomWebView;

/* JADX INFO: loaded from: classes.dex */
public class CommonWebViewActivity extends BaseActivity {
    public static final String KEY_ALLOW = "allow";
    public static final String KEY_MESSAGE = "msg";
    public static final String KEY_URL = "url";
    private String locationUrl;
    private CommonJsBridge mCommonJsBridge;
    private IntentFilter mFilter;
    private int messageId;
    private RelativeLayout rlLoadingProgress;
    private TextView tvProgressHint;
    private CustomWebView webview;
    private boolean allowUseOnClass = true;
    private BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.CommonWebViewActivity.3
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().toString().equals(Configure.BroadcastKey.CONNECT_TEACHER_MACHINE)) {
                CommonWebViewActivity commonWebViewActivity = CommonWebViewActivity.this;
                Toast.makeText(commonWebViewActivity, commonWebViewActivity.getString(R.string.forbid_use_on_class), 0).show();
                CommonWebViewActivity.this.finish();
            }
        }
    };

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_common_webview);
        this.messageId = getIntent().getIntExtra("msg", R.string.webview_loading);
        this.allowUseOnClass = getIntent().getBooleanExtra(KEY_ALLOW, true);
        this.webview = (CustomWebView) findViewById(R.id.webview);
        this.rlLoadingProgress = (RelativeLayout) findViewById(R.id.rlLoadingProgress);
        this.tvProgressHint = (TextView) findViewById(R.id.tvProgressHint);
        initUrl();
    }

    private void initUrl() {
        this.rlLoadingProgress.setVisibility(0);
        String stringExtra = getIntent().getStringExtra("url");
        Log.d("johnson", "url is " + stringExtra);
        loadWebView(stringExtra);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.allowUseOnClass) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        this.mFilter = intentFilter;
        intentFilter.addAction(Configure.BroadcastKey.CONNECT_TEACHER_MACHINE);
        registerReceiver(this.mReceiver, this.mFilter);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        if (this.allowUseOnClass) {
            return;
        }
        unregisterReceiver(this.mReceiver);
    }

    private void loadWebView(String str) {
        this.rlLoadingProgress.setVisibility(0);
        WebSettings settings = this.webview.getSettings();
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptEnabled(true);
        settings.setPluginState(WebSettings.PluginState.ON);
        settings.setUseWideViewPort(true);
        settings.setAllowFileAccess(true);
        settings.setLoadWithOverviewMode(true);
        settings.setCacheMode(2);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(0);
        }
        settings.setUseWideViewPort(true);
        Log.d("johnson", "url is " + str);
        this.webview.loadUrl(str);
        this.webview.clearCache(true);
        this.webview.clearHistory();
        CommonJsBridge commonJsBridge = new CommonJsBridge(this, getMyInfo().getUserKey(), ImportantUrl.getActualAddressPreURL());
        this.mCommonJsBridge = commonJsBridge;
        this.webview.addJavascriptInterface(commonJsBridge, "bridge");
        this.webview.setWebChromeClient(new WebChromeClient() { // from class: com.mohen.edu.main.CommonWebViewActivity.1
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                Log.d("johnson", "newProgress is " + i);
                if (i == 100) {
                    CommonWebViewActivity.this.rlLoadingProgress.setVisibility(8);
                    return;
                }
                TextView textView = CommonWebViewActivity.this.tvProgressHint;
                CommonWebViewActivity commonWebViewActivity = CommonWebViewActivity.this;
                textView.setText(commonWebViewActivity.getString(commonWebViewActivity.messageId, new Object[]{i + "%"}));
            }
        });
        this.webview.setWebViewClient(new WebViewClient() { // from class: com.mohen.edu.main.CommonWebViewActivity.2
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str2, String str3) {
                super.onReceivedError(webView, i, str2, str3);
                CommonWebViewActivity.this.rlLoadingProgress.setVisibility(8);
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                super.onPageStarted(webView, str2, bitmap);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str2) {
                super.onPageFinished(webView, str2);
                CommonWebViewActivity.this.rlLoadingProgress.setVisibility(8);
            }
        });
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        CustomWebView customWebView;
        if (i == 4 && (customWebView = this.webview) != null && customWebView.canGoBack()) {
            this.webview.goBack();
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }
}
