package com.mohen.edu.main;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.github.lzyzsd.jsbridge.BridgeUtil;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.core.PersonalJsBridge;
import com.mohen.edu.main.response.JSONDataFlag;
import com.mohen.edu.main.util.Base64Utils;
import com.mohen.edu.main.util.UriUtils;
import com.mohen.edu.main.view.CustomWebView;
import com.mohen.practice.activity.SingleCropImageActivity;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class PaperHomeworkActivity extends BaseActivity {
    public static final String EDUCATION_URL = "http://192.168.60.238:8080/?key=6183865799684580813#/space";
    public static final int RESULT_CROP = 20;
    public static final int RESULT_TAKE_PICTURE = 10;
    public static final boolean debug = false;
    private PersonalJsBridge mJsBridge;
    private RelativeLayout rlLoadingProgress;
    private TextView tvProgressHint;
    private CustomWebView wvMyInfo;
    private String picId = null;
    private String callbackName = null;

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
            str = MoHenApplication.moHenSelf.getVPNServerAddressPredule() + "/" + MoHenApplication.moHenSelf.getVPNServerDomin() + "/home/exam/index.html?" + getParams(getMyInfo().getUserKey()).toString() + "#/examSolution";
        } else {
            str = MoHenApplication.moHenSelf.getStudentLoginRange() == 0 ? MoHenApplication.moHenSelf.getServerAddressPrelude() + "/home/exam/index.html?" + getParams(getMyInfo().getUserKey()).toString() + "#/examSolution" : "http://192.168.60.238:8080/?key=6183865799684580813#/space";
        }
        Log.d("johnson", "PaperHomework url is " + str);
        loadWebView(str);
        this.rlLoadingProgress.setVisibility(0);
    }

    private RequestParams getParams(String str) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("docType", LatexConstant.Num_4);
        requestParams.put("flag", LatexConstant.Num_2);
        requestParams.put("key", str);
        requestParams.put("openType", LatexConstant.Num_2);
        return requestParams;
    }

    private void loadWebView(String str) {
        WebSettings settings = this.wvMyInfo.getSettings();
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptEnabled(true);
        this.wvMyInfo.setInitialScale(100);
        this.wvMyInfo.loadUrl(str);
        this.wvMyInfo.clearCache(true);
        this.wvMyInfo.clearHistory();
        PersonalJsBridge personalJsBridge = new PersonalJsBridge(this);
        this.mJsBridge = personalJsBridge;
        this.wvMyInfo.addJavascriptInterface(personalJsBridge, "bridge");
        this.wvMyInfo.setWebChromeClient(new WebChromeClient() { // from class: com.mohen.edu.main.PaperHomeworkActivity.1
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                Log.d("johnson", "newProgress is " + i);
                if (i == 100) {
                    PaperHomeworkActivity.this.rlLoadingProgress.setVisibility(8);
                } else {
                    PaperHomeworkActivity.this.rlLoadingProgress.setVisibility(0);
                    PaperHomeworkActivity.this.tvProgressHint.setText(PaperHomeworkActivity.this.getString(R.string.paper_homework_load_progress, new Object[]{i + "%"}));
                }
            }
        });
        this.wvMyInfo.setWebViewClient(new WebViewClient() { // from class: com.mohen.edu.main.PaperHomeworkActivity.2
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str2, String str3) {
                super.onReceivedError(webView, i, str2, str3);
                Log.d("johnson", "onReceive error");
                PaperHomeworkActivity.this.rlLoadingProgress.setVisibility(8);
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
                PaperHomeworkActivity.this.rlLoadingProgress.setVisibility(8);
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                if (webResourceRequest.getUrl().toString().contains("simsunb")) {
                    try {
                        return new WebResourceResponse("application/octet-stream", "UTF-8", PaperHomeworkActivity.this.getAssets().open("fonts/simsunb.ttf"));
                    } catch (IOException e) {
                        e.printStackTrace();
                        Log.d("johnson", "return ttf exception");
                    }
                }
                return super.shouldInterceptRequest(webView, webResourceRequest);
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

    public void callTakePicture(String str, String str2) {
        try {
            if (DevicesModel.getDeviceStyle() != 43 && DevicesModel.getDeviceStyle() != 48 && DevicesModel.getDeviceStyle() != 49) {
                this.picId = str;
                this.callbackName = str2;
                Intent intent = new Intent();
                intent.setAction("android.media.action.IMAGE_CAPTURE");
                intent.addCategory("android.intent.category.DEFAULT");
                File file = new File(Configure.PHOTO_METE + this.picId);
                if (file.exists()) {
                    Log.d("johnson", "will delete file " + file.getPath());
                    file.delete();
                }
                intent.putExtra("output", UriUtils.getUri(this.mContext, intent, file));
                intent.putExtra("return-data", false);
                startActivityForResult(intent, 10);
                return;
            }
            this.picId = str;
            this.callbackName = str2;
            String str3 = Configure.PHOTO_METE + this.picId;
            File file2 = new File(str3);
            if (file2.exists()) {
                Log.d("johnson", "will delete file " + file2.getPath());
                file2.delete();
            }
            Intent intent2 = new Intent(this, (Class<?>) SinglePhotoForM10Activity.class);
            intent2.putExtra(JSONDataFlag.JSON_FLAG_FILENAME, str3);
            intent2.putExtra("requestCode", 10);
            startActivityForResult(intent2, 10);
        } catch (Exception e) {
            e.printStackTrace();
            Log.d("johnson", "error info is " + e.getMessage());
            if (e.getMessage().contains("No Activity found")) {
                Toast.makeText(this.mContext, "相机异常，请联系工作人员", 0).show();
            }
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i == 10) {
                if (new File(Configure.PHOTO_METE + this.picId).exists()) {
                    Intent intent2 = new Intent(this.mContext, (Class<?>) SingleCropImageActivity.class);
                    intent2.putExtra("path", Configure.PHOTO_METE + this.picId);
                    intent2.putExtra("savePath", Configure.PHOTO_METE + this.picId + "_crop");
                    startActivityForResult(intent2, 20);
                    return;
                }
                Toast.makeText(this.mContext, "未找到拍照后的照片", 1).show();
                return;
            }
            if (i == 20) {
                File file = new File(Configure.PHOTO_METE + this.picId + "_crop");
                if (file.exists()) {
                    callJs(this.callbackName, this.picId, Base64Utils.bitmapToBase64(BitmapFactory.decodeFile(file.getPath())));
                } else {
                    Toast.makeText(this.mContext, "未找到CROP后的照片", 1).show();
                }
            }
        }
    }

    public void callJs(final String str, final String str2, final String str3) {
        CustomWebView customWebView = this.wvMyInfo;
        if (customWebView != null) {
            customWebView.post(new Runnable() { // from class: com.mohen.edu.main.PaperHomeworkActivity.3
                @Override // java.lang.Runnable
                public void run() {
                    PaperHomeworkActivity.this.wvMyInfo.loadUrl(BridgeUtil.JAVASCRIPT_STR + str + "('" + str2 + "','" + str3 + "')");
                }
            });
        }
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
