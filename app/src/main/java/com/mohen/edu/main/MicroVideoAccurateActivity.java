package com.mohen.edu.main;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.MicroVideoJsBridge;
import com.mohen.edu.main.view.CustomWebView;

/* JADX INFO: loaded from: classes.dex */
public class MicroVideoAccurateActivity extends BaseActivity {
    private MicroVideoJsBridge mJsBridge;
    private RelativeLayout rlLoadingProgress;
    private TextView tvProgressHint;
    private CustomWebView wvMyInfo;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_micro_video_accurate);
        this.wvMyInfo = (CustomWebView) findViewById(R.id.wvMyScoreInfo);
        this.rlLoadingProgress = (RelativeLayout) findViewById(R.id.rlLoadingProgress);
        this.tvProgressHint = (TextView) findViewById(R.id.tvProgressHint);
        initUrl();
    }

    private void initUrl() {
        String str = "http://res.mo-hen.com/xiaoyouxue/index.html?key=" + getMyInfo().getUserKey() + "&type=2&domain=" + MoHenApplication.moHenSelf.getVPNServerDomin() + "&grade=" + getMyInfo().getUserGrade() + "&userId=" + getMyInfo().getUserId();
        Log.d("johnson", "will load url is " + str);
        loadWebView(str);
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

    private void loadWebView(String str) {
        this.rlLoadingProgress.setVisibility(0);
        WebSettings settings = this.wvMyInfo.getSettings();
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptEnabled(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(2);
        }
        MicroVideoJsBridge microVideoJsBridge = new MicroVideoJsBridge(this);
        this.mJsBridge = microVideoJsBridge;
        this.wvMyInfo.addJavascriptInterface(microVideoJsBridge, "bridge");
        this.wvMyInfo.setInitialScale(100);
        this.wvMyInfo.loadUrl(str);
        this.wvMyInfo.clearCache(true);
        this.wvMyInfo.clearHistory();
        this.wvMyInfo.setWebChromeClient(new WebChromeClient() { // from class: com.mohen.edu.main.MicroVideoAccurateActivity.1
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                Log.d("johnson", "newProgress is " + i);
                if (i == 100) {
                    MicroVideoAccurateActivity.this.rlLoadingProgress.setVisibility(8);
                } else {
                    MicroVideoAccurateActivity.this.tvProgressHint.setText(MicroVideoAccurateActivity.this.getString(R.string.micro_video_accurate_load_progress, new Object[]{i + "%"}));
                }
            }
        });
        this.wvMyInfo.setWebViewClient(new WebViewClient() { // from class: com.mohen.edu.main.MicroVideoAccurateActivity.2
            @Override // android.webkit.WebViewClient
            public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
                Log.d("johnson", "onReceivedSslError");
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str2, String str3) {
                super.onReceivedError(webView, i, str2, str3);
                Log.d("johnson", "onReceivedError");
                MicroVideoAccurateActivity.this.rlLoadingProgress.setVisibility(8);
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
                MicroVideoAccurateActivity.this.rlLoadingProgress.setVisibility(8);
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

    public void startMicroVideoApplication(int i, int i2, int i3, int i4, String str, int i5) {
        Intent intent = new Intent("com.noahedu.knowledge.action.KNOWLEDGE_OUT_TRANSITION");
        intent.putExtra("initiator", i);
        intent.putExtra("subject_id", i2);
        intent.putExtra("edu_stage_id", i3 + "");
        intent.putExtra("grade_id", i3 + "");
        intent.putExtra("origin_user_id", str);
        if (i5 != -1) {
            intent.putExtra("mode_type", i5);
        }
        startActivity(intent);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        CustomWebView customWebView = this.wvMyInfo;
        if (customWebView != null) {
            customWebView.removeJavascriptInterface("bridge");
            this.wvMyInfo.destroy();
        }
        super.onDestroy();
    }
}
