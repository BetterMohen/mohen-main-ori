package com.mohen.edu.main;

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

/* JADX INFO: loaded from: classes.dex */
public class AssiActivityTestTwo extends BaseActivity {
    private RelativeLayout rlLoadingProgress;
    private TextView tvProgressHint;
    private WebView webView;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.assi_test_layout);
        initView();
        loadWebView("https://liulanmi.com/labs/core.html");
    }

    private void initView() {
        this.webView = (WebView) findViewById(R.id.webView);
        this.rlLoadingProgress = (RelativeLayout) findViewById(R.id.rlLoadingProgress);
        this.tvProgressHint = (TextView) findViewById(R.id.tvProgressHint);
    }

    private void loadWebView(String str) {
        this.rlLoadingProgress.setVisibility(0);
        WebSettings settings = this.webView.getSettings();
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
        this.webView.setInitialScale(100);
        this.webView.loadUrl(str);
        this.webView.clearCache(true);
        this.webView.clearHistory();
        this.webView.setWebChromeClient(new WebChromeClient() { // from class: com.mohen.edu.main.AssiActivityTestTwo.1
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                Log.d("johnson", "newProgress is " + i);
                if (i == 100) {
                    Log.d("johnson", "rlLoadingProgress is " + AssiActivityTestTwo.this.rlLoadingProgress.getVisibility());
                    AssiActivityTestTwo.this.rlLoadingProgress.setVisibility(8);
                } else {
                    AssiActivityTestTwo.this.tvProgressHint.setText("正在加载：" + i + "%");
                }
            }
        });
        this.webView.setWebViewClient(new WebViewClient() { // from class: com.mohen.edu.main.AssiActivityTestTwo.2
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str2, String str3) {
                super.onReceivedError(webView, i, str2, str3);
                Log.d("johnson", "errorCode is " + i + ", failingUrl is " + str3);
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                super.onPageStarted(webView, str2, bitmap);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str2) {
                super.onPageFinished(webView, str2);
            }
        });
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        WebView webView;
        if (i == 4 && (webView = this.webView) != null && webView.canGoBack()) {
            this.webView.goBack();
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }
}
