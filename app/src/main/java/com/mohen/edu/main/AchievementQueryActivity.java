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
import android.widget.Toast;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.view.CustomWebView;

/* JADX INFO: loaded from: classes.dex */
public class AchievementQueryActivity extends BaseActivity {
    public static final String url = "https://www.wuhen-weike.com/moDoc/showRank/";
    private UserInfo mUserInfo;
    private RelativeLayout rlLoadingProgress;
    private TextView tvProgressHint;
    private CustomWebView wvWebview;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.achievement_query_layout);
        UserInfo myInfo = getMyInfo();
        this.mUserInfo = myInfo;
        if (myInfo == null) {
            Toast.makeText(this, "用户信息为空，请重新登录", 0).show();
            finish();
        }
        initView();
        initWebView();
        String userNumber = this.mUserInfo.getUserNumber();
        String userName = this.mUserInfo.getUserName();
        RequestParams requestParams = new RequestParams();
        requestParams.add("sId", userNumber);
        requestParams.add("sName", userName);
        requestParams.add("key", "396f3bacb57c40a69608bce0c94080a0");
        String str = "https://www.wuhen-weike.com/moDoc/showRank/?" + requestParams.toString() + "#/stuHome";
        Log.d("johnson", "url is " + str);
        load(str);
    }

    private void initView() {
        this.wvWebview = (CustomWebView) findViewById(R.id.wvWebView);
        this.rlLoadingProgress = (RelativeLayout) findViewById(R.id.rlLoadingProgress);
        this.tvProgressHint = (TextView) findViewById(R.id.tvProgressHint);
    }

    private void load(String str) {
        Log.d("johnson", "will load url is " + str);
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
        this.wvWebview.setWebChromeClient(new WebChromeClient() { // from class: com.mohen.edu.main.AchievementQueryActivity.1
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                Log.d("johnson", "newProgress is " + i);
                if (i == 100) {
                    AchievementQueryActivity.this.rlLoadingProgress.setVisibility(8);
                } else {
                    AchievementQueryActivity.this.tvProgressHint.setText(AchievementQueryActivity.this.getString(R.string.achievement_query_load_progress, new Object[]{i + "%"}));
                }
            }
        });
        this.wvWebview.setWebViewClient(new WebViewClient() { // from class: com.mohen.edu.main.AchievementQueryActivity.2
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
                AchievementQueryActivity.this.rlLoadingProgress.setVisibility(8);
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
                AchievementQueryActivity.this.rlLoadingProgress.setVisibility(8);
            }
        });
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
