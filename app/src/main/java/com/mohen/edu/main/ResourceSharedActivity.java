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
import com.github.lzyzsd.jsbridge.BridgeUtil;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.SharedJsBridge;
import com.mohen.edu.main.view.CustomWebView;

/* JADX INFO: loaded from: classes.dex */
public class ResourceSharedActivity extends BaseActivity {
    public static final String EDUCATION_URL = "http://192.168.60.238:8080/?key=6183865799684580813#/space";
    public static final boolean debug = false;
    private boolean hasShowPage = false;
    private SharedJsBridge mJsBridge;
    private RelativeLayout rlLoadingProgress;
    private TextView tvProgressHint;
    private CustomWebView wvMyInfo;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_shared_resource_layout);
        init();
    }

    private void init() {
        String str;
        this.wvMyInfo = (CustomWebView) findViewById(R.id.wvResourceLayout);
        this.rlLoadingProgress = (RelativeLayout) findViewById(R.id.rlLoadingProgress);
        this.tvProgressHint = (TextView) findViewById(R.id.tvProgressHint);
        if (MoHenApplication.moHenSelf.getStudentLoginRange() == 1) {
            str = MoHenApplication.moHenSelf.getVPNServerAddressPredule() + "/" + MoHenApplication.moHenSelf.getVPNServerDomin() + "/home/stuspace/index.html?key=" + getMyInfo().getUserKey() + "#/space";
        } else {
            str = MoHenApplication.moHenSelf.getStudentLoginRange() == 0 ? MoHenApplication.moHenSelf.getServerAddressPrelude() + "/home/stuspace/index.html?key=" + getMyInfo().getUserKey() + "#/space" : "http://192.168.60.238:8080/?key=6183865799684580813#/space";
        }
        Log.d("johnson", "ResourceShared url is " + str);
        loadWebView(str);
        this.rlLoadingProgress.setVisibility(0);
    }

    private String getUserKey() {
        return getMyInfo().getUserKey();
    }

    private void loadWebView(String str) {
        WebSettings settings = this.wvMyInfo.getSettings();
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptEnabled(true);
        this.wvMyInfo.loadUrl(str);
        this.wvMyInfo.clearCache(true);
        this.wvMyInfo.clearHistory();
        SharedJsBridge sharedJsBridge = new SharedJsBridge(this, this);
        this.mJsBridge = sharedJsBridge;
        this.wvMyInfo.addJavascriptInterface(sharedJsBridge, "bridge");
        this.wvMyInfo.setWebChromeClient(new WebChromeClient() { // from class: com.mohen.edu.main.ResourceSharedActivity.1
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                Log.d("johnson", "newProgress is " + i);
                if (i == 100) {
                    if (ResourceSharedActivity.this.hasShowPage) {
                        return;
                    }
                    ResourceSharedActivity.this.rlLoadingProgress.setVisibility(8);
                    ResourceSharedActivity.this.hasShowPage = true;
                    return;
                }
                if (ResourceSharedActivity.this.hasShowPage) {
                    return;
                }
                ResourceSharedActivity.this.rlLoadingProgress.setVisibility(0);
                ResourceSharedActivity.this.tvProgressHint.setText(ResourceSharedActivity.this.getString(R.string.shared_resource_load_progress, new Object[]{i + "%"}));
            }
        });
        this.wvMyInfo.setWebViewClient(new WebViewClient() { // from class: com.mohen.edu.main.ResourceSharedActivity.2
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str2, String str3) {
                super.onReceivedError(webView, i, str2, str3);
                Log.d("johnson", "onReceive error");
                ResourceSharedActivity.this.rlLoadingProgress.setVisibility(8);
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
                ResourceSharedActivity.this.rlLoadingProgress.setVisibility(8);
            }
        });
    }

    public void callJs(final String str, final String str2, final String str3) {
        Log.d("johnson", "ResourceSharedActivity callJs " + str + ", param1 is " + str2);
        CustomWebView customWebView = this.wvMyInfo;
        if (customWebView != null) {
            customWebView.post(new Runnable() { // from class: com.mohen.edu.main.ResourceSharedActivity.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Log.d("johnson", "webview will load url~");
                        ResourceSharedActivity.this.wvMyInfo.loadUrl(BridgeUtil.JAVASCRIPT_STR + str + "('" + str2 + "','" + str3 + "')");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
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

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        CustomWebView customWebView = this.wvMyInfo;
        if (customWebView != null) {
            customWebView.destroy();
        }
    }
}
