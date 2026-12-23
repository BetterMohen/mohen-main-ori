package com.mohen.edu.main;

import android.content.BroadcastReceiver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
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
import android.widget.Toast;
import com.mohen.edu.main.action.ActionCFG;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.database.entity.UserAction;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.DynamicUrlUtils;
import com.mohen.edu.main.view.CustomWebView;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class EduYunActivity extends BaseActivity {
    private IntentFilter mFilter;
    private BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.EduYunActivity.3
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().toString().equals(Configure.BroadcastKey.CONNECT_TEACHER_MACHINE)) {
                EduYunActivity eduYunActivity = EduYunActivity.this;
                Toast.makeText(eduYunActivity, eduYunActivity.getString(R.string.forbid_use_on_class), 0).show();
                EduYunActivity.this.finish();
            }
        }
    };
    private String name;
    private RelativeLayout rlLoadingProgress;
    private TextView tvProgressHint;
    private String url;
    private CustomWebView wvMyInfo;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_edu_yun_layout);
        this.wvMyInfo = (CustomWebView) findViewById(R.id.wvMyScoreInfo);
        this.rlLoadingProgress = (RelativeLayout) findViewById(R.id.rlLoadingProgress);
        this.tvProgressHint = (TextView) findViewById(R.id.tvProgressHint);
        initUrl();
    }

    private void initUrl() {
        String dynamicUrl;
        this.url = getIntent().getStringExtra("url");
        this.name = getIntent().getStringExtra("name");
        String str = this.url;
        if (str == null || str.equalsIgnoreCase("")) {
            this.url = "https://basic.smartedu.cn/";
        }
        if (MoHenApplication.moHenSelf.getFunctionHasSetModuleAddr() && ((dynamicUrl = DynamicUrlUtils.getDynamicUrl(2)) != null || !dynamicUrl.equalsIgnoreCase(""))) {
            this.url = dynamicUrl;
        }
        Log.d("johnson", "will load url is " + this.url);
        loadWebView(this.url);
        this.rlLoadingProgress.setVisibility(0);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        IntentFilter intentFilter = new IntentFilter();
        this.mFilter = intentFilter;
        intentFilter.addAction(Configure.BroadcastKey.CONNECT_TEACHER_MACHINE);
        registerReceiver(this.mReceiver, this.mFilter);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        unregisterReceiver(this.mReceiver);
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
        this.wvMyInfo.setInitialScale(100);
        this.wvMyInfo.loadUrl(str);
        this.wvMyInfo.clearCache(true);
        this.wvMyInfo.clearHistory();
        this.wvMyInfo.setWebChromeClient(new WebChromeClient() { // from class: com.mohen.edu.main.EduYunActivity.1
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                Log.d("johnson", "newProgress is " + i);
                if (i == 100) {
                    EduYunActivity.this.rlLoadingProgress.setVisibility(8);
                } else {
                    EduYunActivity.this.tvProgressHint.setText(EduYunActivity.this.getString(R.string.edu_yun_load_progress, new Object[]{i + "%"}));
                }
            }
        });
        this.wvMyInfo.setWebViewClient(new WebViewClient() { // from class: com.mohen.edu.main.EduYunActivity.2
            @Override // android.webkit.WebViewClient
            public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
                Log.d("johnson", "onReceivedSslError");
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str2, String str3) {
                super.onReceivedError(webView, i, str2, str3);
                Log.d("johnson", "onReceivedError");
                EduYunActivity.this.rlLoadingProgress.setVisibility(8);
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
                EduYunActivity.this.rlLoadingProgress.setVisibility(8);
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
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("time", DateUtil.getCurrentDetailTime());
            ContentValues contentValues = new ContentValues();
            contentValues.put("v1", (Integer) 1);
            contentValues.put("v2", Integer.valueOf(this.spendTime));
            String str = this.name;
            if (str == null || str.equalsIgnoreCase("")) {
                contentValues.put("name", ActionCFG.OtherType._NAME_YUN_EDU);
            } else {
                contentValues.put("name", this.name);
            }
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
