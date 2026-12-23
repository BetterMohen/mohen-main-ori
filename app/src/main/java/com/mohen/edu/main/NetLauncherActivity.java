package com.mohen.edu.main;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.alibaba.fastjson.JSONObject;
import com.github.lzyzsd.jsbridge.BridgeUtil;
import com.mohen.edu.main.core.LauncherJSBridge;
import com.mohen.edu.main.core.NetLauncherHelper;
import com.mohen.edu.main.database.entity.WebUser;
import com.mohen.edu.main.util.ZipUtils;
import com.mohen.edu.main.view.CommonDialog;
import com.mohen.edu.main.view.CommonProgressDialog;
import com.mohen.edu.main.view.CustomWebView;

/* JADX INFO: loaded from: classes.dex */
public class NetLauncherActivity extends BasicParentActivity {
    private CommonDialog mDialog;
    private NetLauncherHelper mLauncherHelper;
    private LauncherJSBridge mLauncherJSBridge;
    private CommonProgressDialog mProgressDialog;
    private CustomWebView webview;

    @Override // com.mohen.edu.main.BasicParentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(final Bundle bundle) {
        super.onCreate(bundle);
        if ((getIntent().getFlags() & 4194304) != 0) {
            finish();
            return;
        }
        this.mProgressDialog = new CommonProgressDialog(this);
        this.mDialog = new CommonDialog(this, 0);
        NetLauncherHelper netLauncherHelper = new NetLauncherHelper(this, getMyInfo(), getIntent());
        this.mLauncherHelper = netLauncherHelper;
        netLauncherHelper.checkUser(new NetLauncherHelper.CheckUserCallback() { // from class: com.mohen.edu.main.NetLauncherActivity.1
            @Override // com.mohen.edu.main.core.NetLauncherHelper.CheckUserCallback
            public void existUser() {
                NetLauncherActivity.this.start(bundle);
            }

            @Override // com.mohen.edu.main.core.NetLauncherHelper.CheckUserCallback
            public void existNoUser() {
                NetLauncherActivity.this.parentToast("用户登录信息不存在，请先登录...");
                NetLauncherActivity.this.startActivity(new Intent(NetLauncherActivity.this, (Class<?>) LoginActivity.class));
                NetLauncherActivity.this.finish();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void start(Bundle bundle) {
        setContentView(R.layout.activity_net_launcher_layout);
        Intent intent = new Intent();
        intent.setClass(this, CommonWebViewActivity.class);
        intent.putExtra("url", "file://sdcard/mohen/web/index.html");
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downloadNewLauncherWeb(final boolean z) {
        this.mLauncherHelper.downloadLauncherWeb(new NetLauncherHelper.DownloadWebCallback() { // from class: com.mohen.edu.main.NetLauncherActivity.2
            @Override // com.mohen.edu.main.core.NetLauncherHelper.DownloadWebCallback
            public void downloadWebProgress(int i) {
            }

            @Override // com.mohen.edu.main.core.NetLauncherHelper.DownloadWebCallback
            public void downloadWebSuccess(String str) {
                NetLauncherActivity.this.unZipWeb(str, true);
            }

            @Override // com.mohen.edu.main.core.NetLauncherHelper.DownloadWebCallback
            public void downloadWebFail(String str) {
                if (z) {
                    NetLauncherActivity.this.goOn();
                } else {
                    NetLauncherActivity.this.showWarningDilaog();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unZipWeb(String str, final boolean z) {
        new ZipUtils().UnZipFolder(str, getFilesDir().getPath(), new ZipUtils.ZipResultCallback() { // from class: com.mohen.edu.main.NetLauncherActivity.3
            @Override // com.mohen.edu.main.util.ZipUtils.ZipResultCallback
            public void zipSuccess() {
                if (!z) {
                    NetLauncherActivity.this.mProgressDialog.dismiss();
                    NetLauncherActivity.this.startWeb();
                    if (NetLauncherActivity.this.mLauncherHelper.isExistUpgradeWebLauncher()) {
                        NetLauncherActivity.this.downloadNewLauncherWeb(true);
                        return;
                    } else {
                        NetLauncherActivity.this.goOn();
                        return;
                    }
                }
                NetLauncherActivity.this.webview.loadUrl("file:///" + NetLauncherActivity.this.getFilesDir() + "/dist/index.html");
                NetLauncherActivity.this.goOn();
            }

            @Override // com.mohen.edu.main.util.ZipUtils.ZipResultCallback
            public void zipFail(String str2) {
                if (z) {
                    NetLauncherActivity.this.goOn();
                    return;
                }
                NetLauncherActivity.this.mProgressDialog.dismiss();
                if (NetLauncherActivity.this.mLauncherHelper.isExistUpgradeWebLauncher()) {
                    NetLauncherActivity.this.downloadNewLauncherWeb(false);
                } else {
                    NetLauncherActivity.this.goOn();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startWeb() {
        CustomWebView customWebView = (CustomWebView) findViewById(R.id.web_view);
        this.webview = customWebView;
        WebSettings settings = customWebView.getSettings();
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptEnabled(true);
        this.webview.setInitialScale(100);
        this.webview.setLayerType(2, null);
        this.webview.clearCache(true);
        this.webview.clearHistory();
        String str = "file:///" + getFilesDir() + "/dist/index.html";
        Log.d("johnson", "load url is " + str);
        LauncherJSBridge launcherJSBridge = new LauncherJSBridge(this);
        this.mLauncherJSBridge = launcherJSBridge;
        this.webview.addJavascriptInterface(launcherJSBridge, "bridge");
        this.webview.loadUrl(str);
        this.webview.setWebViewClient(new WebViewClient() { // from class: com.mohen.edu.main.NetLauncherActivity.4
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str2, String str3) {
                super.onReceivedError(webView, i, str2, str3);
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                super.onPageStarted(webView, str2, bitmap);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str2) {
                super.onPageFinished(webView, str2);
                Log.d("johnson", "onPageFinish");
                NetLauncherActivity.this.sendJsUserInfo();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showWarningDilaog() {
        this.mDialog.setTitle("注意");
        this.mDialog.setMessage("未找到主页面，请联系工作人员处理");
        this.mDialog.setPositive("退出");
        this.mDialog.setOnClickBottomListener(new CommonDialog.OnClickBottomListener() { // from class: com.mohen.edu.main.NetLauncherActivity.5
            @Override // com.mohen.edu.main.view.CommonDialog.OnClickBottomListener
            public void onPositiveClick() {
                NetLauncherActivity.this.startActivity(new Intent(NetLauncherActivity.this, (Class<?>) LoginActivity.class));
                NetLauncherActivity.this.finish();
            }

            @Override // com.mohen.edu.main.view.CommonDialog.OnClickBottomListener
            public void onNegtiveClick() {
                NetLauncherActivity.this.startActivity(new Intent(NetLauncherActivity.this, (Class<?>) LoginActivity.class));
                NetLauncherActivity.this.finish();
            }
        });
        this.mDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void goOn() {
        this.mLauncherHelper.init();
        this.mLauncherHelper.getSoftWareSettings();
    }

    @Override // com.mohen.edu.main.BasicParentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        Log.d("johnson", "keyCode is " + i);
        return super.onKeyDown(i, keyEvent);
    }

    public void sendJsManufactorInfo() {
        CustomWebView customWebView = this.webview;
        if (customWebView != null) {
            customWebView.post(new Runnable() { // from class: com.mohen.edu.main.NetLauncherActivity.6
                @Override // java.lang.Runnable
                public void run() {
                }
            });
        }
    }

    public void sendJsUserInfo() {
        final String jSONString = JSONObject.toJSONString(new WebUser(getMyInfo().getUserName(), getMyInfo().getUserNumber(), getMyInfo().getUserClassName()));
        Log.d("johnson", "info is " + jSONString);
        CustomWebView customWebView = this.webview;
        if (customWebView != null) {
            final String str = "invokeToWeb_getStuInfo";
            customWebView.post(new Runnable() { // from class: com.mohen.edu.main.NetLauncherActivity.7
                @Override // java.lang.Runnable
                public void run() {
                    NetLauncherActivity.this.webview.loadUrl(BridgeUtil.JAVASCRIPT_STR + str + "('" + jSONString + "')");
                }
            });
        }
    }
}
