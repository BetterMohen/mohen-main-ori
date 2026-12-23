package com.mohen.edu.main;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.JSBridge;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.view.CustomWebView;

/* JADX INFO: loaded from: classes.dex */
public class QuestionBankOnLineActivity extends BaseActivity {
    private RelativeLayout rlLoadingProgress;
    private UserInfo userInfo;
    private CustomWebView wvMyInfo;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_question_bank_layout);
        String stringExtra = getIntent().getStringExtra("url");
        UserInfo myInfo = getMyInfo();
        this.userInfo = myInfo;
        if (myInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
            return;
        }
        this.wvMyInfo = (CustomWebView) findViewById(R.id.wvMyScoreInfo);
        this.rlLoadingProgress = (RelativeLayout) findViewById(R.id.rlLoadingProgress);
        Log.d("johnson", "url is " + stringExtra);
        loadWebView(stringExtra);
        this.rlLoadingProgress.setVisibility(0);
    }

    private void loadWebView(String str) {
        this.rlLoadingProgress.setVisibility(0);
        WebSettings settings = this.wvMyInfo.getSettings();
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
        CustomWebView.setWebContentsDebuggingEnabled(true);
        this.wvMyInfo.addJavascriptInterface(new JSBridge(this, this, null), "bridge");
        Log.d("johnson", "url is " + str);
        this.wvMyInfo.loadUrl(str);
        this.wvMyInfo.clearCache(true);
        this.wvMyInfo.clearHistory();
        this.wvMyInfo.setWebChromeClient(new WebChromeClient() { // from class: com.mohen.edu.main.QuestionBankOnLineActivity.1
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                Log.d("johnson", "newProgress is " + i);
                if (i == 100) {
                    QuestionBankOnLineActivity.this.rlLoadingProgress.setVisibility(8);
                }
            }
        });
        this.wvMyInfo.setWebViewClient(new WebViewClient() { // from class: com.mohen.edu.main.QuestionBankOnLineActivity.2
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str2, String str3) {
                super.onReceivedError(webView, i, str2, str3);
                QuestionBankOnLineActivity.this.rlLoadingProgress.setVisibility(8);
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                super.onPageStarted(webView, str2, bitmap);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str2) {
                super.onPageFinished(webView, str2);
                QuestionBankOnLineActivity.this.rlLoadingProgress.setVisibility(8);
            }
        });
    }
}
