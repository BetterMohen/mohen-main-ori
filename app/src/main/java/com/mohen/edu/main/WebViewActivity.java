package com.mohen.edu.main;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.webkit.GeolocationPermissions;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.mohen.edu.main.view.CustomWebView;

/* JADX INFO: loaded from: classes.dex */
public class WebViewActivity extends BaseActivity {
    public static final String DEFAULT_WEB = "http://www.baidu.com";
    private CustomWebView wvWebView;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_web_view);
        initView();
        init();
    }

    private void initView() {
        this.wvWebView = (CustomWebView) findViewById(R.id.wvWebView);
    }

    private void init() {
        String stringExtra = getIntent().getStringExtra("url");
        Log.d("johnson", "init url is " + stringExtra);
        if (stringExtra == null || stringExtra.equals("")) {
            stringExtra = DEFAULT_WEB;
        }
        Log.d("johnson", "new url is " + stringExtra);
        setWeb();
        this.wvWebView.loadUrl(stringExtra);
    }

    private void setWeb() {
        WebSettings settings = this.wvWebView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setBuiltInZoomControls(true);
        this.wvWebView.setVisibility(0);
        settings.setSupportZoom(true);
        settings.setDomStorageEnabled(true);
        this.wvWebView.requestFocus();
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setSupportZoom(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        this.wvWebView.setWebViewClient(new WebViewClient() { // from class: com.mohen.edu.main.WebViewActivity.1
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                Log.d("johnson", "url is " + str);
                return super.shouldOverrideUrlLoading(webView, str);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                Log.d("johnson", "onPageFinished url is " + str);
                if (str.contains("http://www.mo-hen.com")) {
                    WebViewActivity.this.finish();
                }
                super.onPageFinished(webView, str);
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                Log.d("johnson", "onPageStarted url is " + str);
                super.onPageStarted(webView, str, bitmap);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                Log.d("johnson", "onReceivedError url is " + str2 + ", errorcode is " + i);
                super.onReceivedError(webView, i, str, str2);
            }
        });
        this.wvWebView.setWebChromeClient(new WebChromeClient() { // from class: com.mohen.edu.main.WebViewActivity.2
            @Override // android.webkit.WebChromeClient
            public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
                super.onGeolocationPermissionsShowPrompt(str, callback);
            }

            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                Log.d("johnson", "onProgressChanged progress is " + i);
                super.onProgressChanged(webView, i);
            }

            @Override // android.webkit.WebChromeClient
            public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
                super.onShowCustomView(view, customViewCallback);
            }
        });
    }
}
