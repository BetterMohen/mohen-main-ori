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
import android.widget.Toast;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.view.CustomWebView;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;

/* JADX INFO: loaded from: classes.dex */
public class CommonWrongBookActivity extends BaseActivity {
    public static final String CHAT_URL_FOOTER = "#/";
    public static final String CHAT_URL_HEADER = "home/cuoti-book-stu/";
    private UserInfo mUserInfo;
    private RelativeLayout rlLoadingProgress;
    private CustomWebView wvWebview;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_common_wrong_layout);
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
        RequestParams requestParams = new RequestParams();
        requestParams.add("key", this.mUserInfo.getUserKey());
        requestParams.add("openType", LatexConstant.Num_3);
        return ImportantUrl.getActualAddressPreURL().substring(0, ImportantUrl.getActualAddressPreURL().lastIndexOf("home")) + CHAT_URL_HEADER + "?" + requestParams.toString() + CHAT_URL_FOOTER;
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
        settings.setUseWideViewPort(true);
        CustomWebView.setWebContentsDebuggingEnabled(true);
        this.wvWebview.setInitialScale(100);
        this.wvWebview.clearCache(true);
        this.wvWebview.clearHistory();
        this.wvWebview.setWebChromeClient(new WebChromeClient() { // from class: com.mohen.edu.main.CommonWrongBookActivity.1
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                Log.d("johnson", "newProgress is " + i);
                if (i == 100) {
                    CommonWrongBookActivity.this.rlLoadingProgress.setVisibility(8);
                }
            }
        });
        this.wvWebview.setWebViewClient(new WebViewClient() { // from class: com.mohen.edu.main.CommonWrongBookActivity.2
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
                Log.d("johnson", "onReceive error, errorCode is " + i + ", description is " + str);
                Log.d("johnson", "failingUrl is " + str2);
                CommonWrongBookActivity.this.rlLoadingProgress.setVisibility(8);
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
                CommonWrongBookActivity.this.rlLoadingProgress.setVisibility(8);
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

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        CustomWebView customWebView = this.wvWebview;
        if (customWebView != null) {
            customWebView.destroy();
        }
    }
}
