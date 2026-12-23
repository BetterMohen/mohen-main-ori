package com.mohen.edu.main;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.util.DynamicUrlUtils;
import com.mohen.edu.main.view.CustomWebView;

/* JADX INFO: loaded from: classes.dex */
public class RongJieResourceActivity extends BaseActivity {
    public static final String EDUCATION_URL = "http://rongjiejiaoyu.com:8889/dist/#/start";
    private RelativeLayout rlLoadingProgress;
    private TextView tvProgressHint;
    private CustomWebView wvMyInfo;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_rongjie_resource);
        init();
    }

    private void init() {
        String dynamicUrl;
        this.wvMyInfo = (CustomWebView) findViewById(R.id.wvResourceLayout);
        this.rlLoadingProgress = (RelativeLayout) findViewById(R.id.rlLoadingProgress);
        this.tvProgressHint = (TextView) findViewById(R.id.tvProgressHint);
        if (!MoHenApplication.moHenSelf.getFunctionHasSetModuleAddr() || ((dynamicUrl = DynamicUrlUtils.getDynamicUrl(3)) == null && dynamicUrl.equalsIgnoreCase(""))) {
            dynamicUrl = EDUCATION_URL;
        }
        loadWebView(dynamicUrl);
        this.rlLoadingProgress.setVisibility(0);
    }

    private void loadWebView(String str) {
        WebSettings settings = this.wvMyInfo.getSettings();
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptEnabled(true);
        if (DevicesModel.getDeviceStyle() == 22) {
            this.wvMyInfo.setInitialScale(200);
        } else if (DevicesModel.getDeviceStyle() == 7 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 28 || DevicesModel.getDeviceStyle() == 37 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30) {
            this.wvMyInfo.setInitialScale(180);
        } else {
            this.wvMyInfo.setInitialScale(100);
        }
        this.wvMyInfo.loadUrl(str);
        this.wvMyInfo.clearCache(true);
        this.wvMyInfo.clearHistory();
        this.wvMyInfo.setWebChromeClient(new WebChromeClient() { // from class: com.mohen.edu.main.RongJieResourceActivity.1
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                Log.d("johnson", "newProgress is " + i);
                if (i == 100) {
                    RongJieResourceActivity.this.rlLoadingProgress.setVisibility(8);
                } else {
                    RongJieResourceActivity.this.rlLoadingProgress.setVisibility(0);
                    RongJieResourceActivity.this.tvProgressHint.setText(RongJieResourceActivity.this.getString(R.string.rongjie_resource_load_progress, new Object[]{i + "%"}));
                }
            }
        });
        this.wvMyInfo.setWebViewClient(new WebViewClient() { // from class: com.mohen.edu.main.RongJieResourceActivity.2
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str2, String str3) {
                super.onReceivedError(webView, i, str2, str3);
                Log.d("johnson", "onReceive error");
                RongJieResourceActivity.this.rlLoadingProgress.setVisibility(8);
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                super.onPageStarted(webView, str2, bitmap);
                Log.d("johnson", "onPageStarted");
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str2) {
                super.onPageFinished(webView, str2);
                Log.d("johnson", "onPageFinished");
                RongJieResourceActivity.this.rlLoadingProgress.setVisibility(8);
            }
        });
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        CustomWebView customWebView;
        if (i == 4 && (customWebView = this.wvMyInfo) != null && customWebView.canGoBack()) {
            this.wvMyInfo.goBack();
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        CustomWebView customWebView = this.wvMyInfo;
        if (customWebView != null) {
            customWebView.destroy();
        }
    }
}
