package com.mohen.edu.main;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.util.UpgradeConfig;
import com.mohen.edu.main.webview.SSLTolerentWebViewClient;

/* JADX INFO: loaded from: classes.dex */
public class NewTaiVideoActivity extends BaseActivity {
    public static final String DEVID = "devID";
    public static final String KEY = "key";
    public static final String RD = "rd";
    public static final String TYPE = "type";
    private DbManager mManager;
    private RelativeLayout rlLoadingProgress;
    private String url = "";
    private WebView wvMyInfo;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_new_tai_layout);
        this.mManager = DbManager.getInstance(this);
        initData();
        init();
    }

    private void initData() {
        String userPhone = getMyInfo().getUserPhone();
        if (userPhone == null || userPhone.equals("")) {
            this.mManager.updateUserPhoneNumber(this, getMyInfo().getUserKey(), Configure.getRandomString());
        }
    }

    private void init() {
        this.wvMyInfo = (WebView) findViewById(R.id.wvTaiLayout);
        this.rlLoadingProgress = (RelativeLayout) findViewById(R.id.rlLoadingProgress);
        initSelfUrl();
        loadPagina(this.url);
        this.rlLoadingProgress.setVisibility(0);
    }

    private void initSelfUrl() {
        RequestParams requestParams = new RequestParams();
        requestParams.put("key", getMyInfo().getUserKey());
        requestParams.put("rd", Configure.getRandomString());
        requestParams.put("type", "1");
        this.url = ImportantUrl.getActualSelfTaiPreUrl() + "?" + requestParams.toString();
        Log.d("johnson", "~~url is " + this.url);
    }

    public void loadPagina(String str) {
        WebSettings settings = this.wvMyInfo.getSettings();
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(2);
        }
        settings.setBuiltInZoomControls(true);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setUseWideViewPort(true);
        settings.setSaveFormData(true);
        this.wvMyInfo.getSettings().setCacheMode(1);
        this.wvMyInfo.setScrollBarStyle(0);
        this.wvMyInfo.setWebViewClient(new SSLTolerentWebViewClient(this.wvMyInfo));
        this.wvMyInfo.setWebChromeClient(new WebChromeClient() { // from class: com.mohen.edu.main.NewTaiVideoActivity.1
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                Log.d("johnson", "NewTai progress is " + i);
                if (i == 100) {
                    NewTaiVideoActivity.this.rlLoadingProgress.setVisibility(8);
                }
            }
        });
        this.wvMyInfo.loadUrl(str);
        this.wvMyInfo.getSettings().setDisplayZoomControls(false);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4 && this.wvMyInfo.canGoBack()) {
            this.wvMyInfo.goBack();
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    public class WebViewClient extends android.webkit.WebViewClient {
        public WebViewClient() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            Log.d("johnson", "new tai onPageStart");
            NewTaiVideoActivity.this.rlLoadingProgress.setVisibility(0);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.startsWith("tel:") || str.startsWith("whatsapp:") || str.startsWith("intent://") || str.startsWith("http://")) {
                Intent intent = new Intent(UpgradeConfig._INSTALL_ACTION);
                intent.setData(Uri.parse(str));
                NewTaiVideoActivity.this.startActivity(intent);
                NewTaiVideoActivity.this.wvMyInfo.goBack();
                return true;
            }
            webView.loadUrl(str);
            return true;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            Log.d("johnson", "new tai onPageFinish");
            NewTaiVideoActivity.this.rlLoadingProgress.setVisibility(8);
        }
    }
}
