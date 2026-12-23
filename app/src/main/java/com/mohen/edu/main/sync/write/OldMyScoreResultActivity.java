package com.mohen.edu.main.sync.write;

import android.content.ContentValues;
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
import com.alibaba.fastjson.JSONObject;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.action.ActionCFG;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.database.entity.UserAction;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.view.CustomWebView;

/* JADX INFO: loaded from: classes2.dex */
public class OldMyScoreResultActivity extends BaseActivity {
    private RelativeLayout rlLoadingProgress;
    private TextView tvProgressHint;
    private UserInfo userInfo;
    private CustomWebView wvMyInfo;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.my_score_result_old_layout);
        UserInfo myInfo = getMyInfo();
        this.userInfo = myInfo;
        if (myInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
            return;
        }
        this.wvMyInfo = (CustomWebView) findViewById(R.id.wvMyScoreInfo);
        this.rlLoadingProgress = (RelativeLayout) findViewById(R.id.rlLoadingProgress);
        this.tvProgressHint = (TextView) findViewById(R.id.tvProgressHint);
        String scoreUrl = getScoreUrl();
        Log.d("johnson", "url is " + scoreUrl);
        loadWebView(scoreUrl);
        this.rlLoadingProgress.setVisibility(0);
    }

    private String getScoreUrl() {
        RequestParams requestParams = new RequestParams();
        requestParams.put("key", this.userInfo.getUserKey());
        requestParams.put("cid", this.userInfo.getUserClassId());
        return ImportantUrl.getActualStudentAchievementPreUrl() + "?" + requestParams.toString() + "#/stu";
    }

    private void loadWebView(String str) {
        WebSettings settings = this.wvMyInfo.getSettings();
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptEnabled(true);
        this.wvMyInfo.setInitialScale(100);
        this.wvMyInfo.loadUrl(str);
        this.wvMyInfo.clearCache(true);
        this.wvMyInfo.clearHistory();
        this.wvMyInfo.setWebChromeClient(new WebChromeClient() { // from class: com.mohen.edu.main.sync.write.OldMyScoreResultActivity.1
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                Log.d("johnson", "newProgress is " + i);
                if (i == 100) {
                    OldMyScoreResultActivity.this.rlLoadingProgress.setVisibility(8);
                } else {
                    OldMyScoreResultActivity.this.rlLoadingProgress.setVisibility(0);
                    OldMyScoreResultActivity.this.tvProgressHint.setText(OldMyScoreResultActivity.this.getString(R.string.achievement_load_progress, new Object[]{i + "%"}));
                }
            }
        });
        this.wvMyInfo.setWebViewClient(new WebViewClient() { // from class: com.mohen.edu.main.sync.write.OldMyScoreResultActivity.2
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str2, String str3) {
                super.onReceivedError(webView, i, str2, str3);
                Log.d("johnson", "onReceive error");
                OldMyScoreResultActivity.this.rlLoadingProgress.setVisibility(8);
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
                OldMyScoreResultActivity.this.rlLoadingProgress.setVisibility(8);
            }
        });
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        CustomWebView customWebView = this.wvMyInfo;
        if (customWebView != null && customWebView.canGoBack()) {
            this.wvMyInfo.goBack();
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("time", (Object) DateUtil.getCurrentDetailTime());
        ContentValues contentValues = new ContentValues();
        contentValues.put("v1", (Integer) 1);
        contentValues.put("v2", Integer.valueOf(this.spendTime));
        contentValues.put("name", ActionCFG.OtherType._NAME_ACHIEVEMENT);
        contentValues.put("type", (Integer) 300);
        contentValues.put("kid", this.kid);
        contentValues.put("sid", this.sid);
        contentValues.put("cfg", jSONObject.toString());
        getContentResolver().insert(UserAction.CONTENT_URI, contentValues);
    }
}
