package com.mohen.edu.main;

import android.content.Intent;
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
import android.widget.Toast;
import com.alibaba.fastjson.JSONObject;
import com.github.lzyzsd.jsbridge.BridgeUtil;
import com.mohen.edu.main.core.PersonalJsBridge;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.view.CustomWebView;

/* JADX INFO: loaded from: classes.dex */
public class LibraryActivity extends BaseActivity {
    private PersonalJsBridge mBridge;
    private UserInfo mUserInfo;
    private RelativeLayout rlLoadingProgress;
    private CustomWebView wvWebview;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.library_layout);
        UserInfo myInfo = getMyInfo();
        this.mUserInfo = myInfo;
        if (myInfo == null) {
            Toast.makeText(this, "用户信息为空，请重新登录", 0).show();
            finish();
        }
        initView();
        initWebView();
        load(getClassGroupUrl());
    }

    private void initView() {
        this.wvWebview = (CustomWebView) findViewById(R.id.wvWebView);
        this.rlLoadingProgress = (RelativeLayout) findViewById(R.id.rlLoadingProgress);
    }

    private String getClassGroupUrl() {
        Log.d("johnson", "load library url is https://wlxx.mo-hen.com/home/wlxx-library/#/");
        return "https://wlxx.mo-hen.com/home/wlxx-library/#/";
    }

    private void load(String str) {
        this.wvWebview.loadUrl(str);
        this.rlLoadingProgress.setVisibility(0);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
    }

    private void initWebView() {
        WebSettings settings = this.wvWebview.getSettings();
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptEnabled(true);
        settings.setPluginState(WebSettings.PluginState.ON);
        settings.setUseWideViewPort(true);
        settings.setAllowFileAccess(true);
        settings.setLoadWithOverviewMode(true);
        settings.setCacheMode(-1);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(0);
        }
        PersonalJsBridge personalJsBridge = new PersonalJsBridge(this);
        this.mBridge = personalJsBridge;
        this.wvWebview.addJavascriptInterface(personalJsBridge, "bridge");
        settings.setUseWideViewPort(true);
        CustomWebView.setWebContentsDebuggingEnabled(true);
        this.wvWebview.setInitialScale(100);
        this.wvWebview.clearCache(true);
        this.wvWebview.clearHistory();
        this.wvWebview.setWebChromeClient(new WebChromeClient() { // from class: com.mohen.edu.main.LibraryActivity.1
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                Log.d("johnson", "newProgress is " + i);
                if (i == 100) {
                    LibraryActivity.this.rlLoadingProgress.setVisibility(8);
                }
            }
        });
        this.wvWebview.setWebViewClient(new WebViewClient() { // from class: com.mohen.edu.main.LibraryActivity.2
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
                Log.d("johnson", "onReceive error, errorCode is " + i + ", description is " + str);
                Log.d("johnson", "failingUrl is " + str2);
                LibraryActivity.this.rlLoadingProgress.setVisibility(8);
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                Log.d("johnson", "onPageStarted");
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                Log.d("johnson", "onPageFinished");
                LibraryActivity.this.rlLoadingProgress.setVisibility(8);
            }
        });
    }

    public void showMessage(String str) {
        Toast.makeText(this, str, 0).show();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        CustomWebView customWebView;
        if (i == 4 && (customWebView = this.wvWebview) != null && customWebView.canGoBack()) {
            this.wvWebview.goBack();
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void openWeb(String str) {
        Intent intent = new Intent(this, (Class<?>) LibraryChildActivity.class);
        intent.putExtra("url", str);
        startActivity(intent);
    }

    public void tellUserInfo(String str) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", (Object) getMyInfo().getUserId());
        jSONObject.put("name", (Object) getMyInfo().getUserName());
        jSONObject.put("account", (Object) getMyInfo().getUserAccount());
        jSONObject.put("key", (Object) getMyInfo().getUserKey());
        callJs(str, jSONObject.toString(), "");
    }

    public void callJs(final String str, final String str2, final String str3) {
        Log.d("johnson", "Library callJs " + str + ", param1 is " + str2);
        CustomWebView customWebView = this.wvWebview;
        if (customWebView != null) {
            customWebView.post(new Runnable() { // from class: com.mohen.edu.main.LibraryActivity.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        LibraryActivity.this.wvWebview.loadUrl(BridgeUtil.JAVASCRIPT_STR + str + "('" + str2 + "','" + str3 + "')");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        CustomWebView customWebView = this.wvWebview;
        if (customWebView != null) {
            customWebView.destroy();
        }
    }
}
