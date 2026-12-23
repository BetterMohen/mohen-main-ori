package com.mohen.edu.main;

import android.content.ContentValues;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.core.JSBridge;
import com.mohen.edu.main.database.entity.UserAction;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.view.CustomWebView;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class OldGuidanceActivity extends BaseActivity {
    private JSBridge mJsBridge;
    private RelativeLayout rlLoadingProgress;
    private String temp_url = "http://192.168.60.32:8081/#/";
    private TextView tvProgressHint;
    private UserInfo userInfo;
    private CustomWebView wvMyInfo;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_guidance_old_layout);
        UserInfo myInfo = getMyInfo();
        this.userInfo = myInfo;
        if (myInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
            return;
        }
        this.wvMyInfo = (CustomWebView) findViewById(R.id.wvMyScoreInfo);
        this.rlLoadingProgress = (RelativeLayout) findViewById(R.id.rlLoadingProgress);
        this.tvProgressHint = (TextView) findViewById(R.id.tvProgressHint);
        initUrl();
        Log.d("johnson", "url is " + this.temp_url);
        loadWebView(this.temp_url);
        this.rlLoadingProgress.setVisibility(0);
    }

    private void initUrl() {
        RequestParams requestParams = new RequestParams();
        requestParams.put("key", this.userInfo.getUserKey());
        this.temp_url = ImportantUrl.getGuidanceUrlPre() + "?" + requestParams.toString();
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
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
        JSBridge jSBridge = new JSBridge(this, this, new JSBridge.CallThridApplicationCallback() { // from class: com.mohen.edu.main.OldGuidanceActivity.1
            @Override // com.mohen.edu.main.core.JSBridge.CallThridApplicationCallback
            public void callSuccess() {
                OldGuidanceActivity.this.callJsChangeStatus();
            }
        });
        this.mJsBridge = jSBridge;
        this.wvMyInfo.addJavascriptInterface(jSBridge, "bridge");
        Log.d("johnson", "url is " + str);
        this.wvMyInfo.loadUrl(str);
        this.wvMyInfo.clearCache(true);
        this.wvMyInfo.clearHistory();
        this.wvMyInfo.setWebChromeClient(new WebChromeClient() { // from class: com.mohen.edu.main.OldGuidanceActivity.2
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                Log.d("johnson", "newProgress is " + i);
                if (i == 100) {
                    OldGuidanceActivity.this.rlLoadingProgress.setVisibility(8);
                } else {
                    OldGuidanceActivity.this.tvProgressHint.setText(OldGuidanceActivity.this.getString(R.string.guidance_load_progress, new Object[]{i + "%"}));
                }
            }
        });
        this.wvMyInfo.setWebViewClient(new WebViewClient() { // from class: com.mohen.edu.main.OldGuidanceActivity.3
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str2, String str3) {
                super.onReceivedError(webView, i, str2, str3);
                OldGuidanceActivity.this.rlLoadingProgress.setVisibility(8);
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                super.onPageStarted(webView, str2, bitmap);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str2) {
                super.onPageFinished(webView, str2);
                OldGuidanceActivity.this.rlLoadingProgress.setVisibility(8);
            }
        });
    }

    public void callJsChangeStatus() {
        CustomWebView customWebView = this.wvMyInfo;
        if (customWebView != null) {
            customWebView.post(new Runnable() { // from class: com.mohen.edu.main.OldGuidanceActivity.4
                @Override // java.lang.Runnable
                public void run() {
                    OldGuidanceActivity.this.wvMyInfo.evaluateJavascript("javascript:callRefreshGuider()", new ValueCallback<String>() { // from class: com.mohen.edu.main.OldGuidanceActivity.4.1
                        @Override // android.webkit.ValueCallback
                        public void onReceiveValue(String str) {
                        }
                    });
                }
            });
        }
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

    public void showDownloadProgress(boolean z, int i) {
        if (z) {
            this.rlLoadingProgress.setVisibility(0);
            if (i == 0) {
                this.tvProgressHint.setText(getString(R.string.guidance_download_file_start));
                return;
            } else {
                this.tvProgressHint.setText(getString(R.string.guidance_download_file, new Object[]{i + "%"}));
                return;
            }
        }
        this.rlLoadingProgress.setVisibility(8);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        JSBridge jSBridge = this.mJsBridge;
        if (jSBridge != null) {
            jSBridge.cancelRegister();
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("time", DateUtil.getCurrentDetailTime());
            ContentValues contentValues = new ContentValues();
            contentValues.put("v1", (Integer) 1);
            contentValues.put("v2", Integer.valueOf(this.spendTime));
            contentValues.put("name", "导学案");
            contentValues.put("type", (Integer) 300);
            contentValues.put("kid", this.kid);
            contentValues.put("sid", this.sid);
            contentValues.put("cfg", jSONObject.toString());
            getContentResolver().insert(UserAction.CONTENT_URI, contentValues);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
