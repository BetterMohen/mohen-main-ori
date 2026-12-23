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
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.view.CustomWebView;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;

/* JADX INFO: loaded from: classes.dex */
public class MohenHandCorrectActivity extends BaseActivity {
    private RelativeLayout rlLoadingProgress;
    private TextView tvProgressHint;
    private String url;
    private UserInfo userInfo;
    private CustomWebView wvHandCorrectLayout;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_hand_correct_layout);
        UserInfo myInfo = getMyInfo();
        this.userInfo = myInfo;
        if (myInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
            return;
        }
        this.wvHandCorrectLayout = (CustomWebView) findViewById(R.id.wvHandCorrectLayout);
        this.rlLoadingProgress = (RelativeLayout) findViewById(R.id.rlLoadingProgress);
        this.tvProgressHint = (TextView) findViewById(R.id.tvProgressHint);
        initUrl();
    }

    private void initUrl() {
        RequestParams requestParams = new RequestParams();
        requestParams.add("openType", LatexConstant.Num_3);
        requestParams.add("devid", LatexConstant.Num_2);
        String str = ImportantUrl.getActualAddressPreURL().substring(0, ImportantUrl.getActualAddressPreURL().lastIndexOf("home")) + "home/handwrite/?" + requestParams.toString() + "#/login";
        Log.d("johnson", "url is " + str);
        loadWebView(str);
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
        WebSettings settings = this.wvHandCorrectLayout.getSettings();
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
        this.wvHandCorrectLayout.loadUrl(str);
        this.wvHandCorrectLayout.clearCache(true);
        this.wvHandCorrectLayout.clearHistory();
        this.wvHandCorrectLayout.setWebChromeClient(new WebChromeClient() { // from class: com.mohen.edu.main.MohenHandCorrectActivity.1
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                Log.d("johnson", "newProgress is " + i);
                if (i == 100) {
                    MohenHandCorrectActivity.this.rlLoadingProgress.setVisibility(8);
                } else {
                    MohenHandCorrectActivity.this.tvProgressHint.setText(MohenHandCorrectActivity.this.getString(R.string.hand_correct_load_progress, new Object[]{i + "%"}));
                }
            }
        });
        this.wvHandCorrectLayout.setWebViewClient(new WebViewClient() { // from class: com.mohen.edu.main.MohenHandCorrectActivity.2
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str2, String str3) {
                super.onReceivedError(webView, i, str2, str3);
                MohenHandCorrectActivity.this.rlLoadingProgress.setVisibility(8);
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                super.onPageStarted(webView, str2, bitmap);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str2) {
                super.onPageFinished(webView, str2);
                MohenHandCorrectActivity.this.rlLoadingProgress.setVisibility(8);
            }
        });
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        CustomWebView customWebView;
        if (i == 4 && (customWebView = this.wvHandCorrectLayout) != null && customWebView.canGoBack()) {
            this.wvHandCorrectLayout.goBack();
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }
}
