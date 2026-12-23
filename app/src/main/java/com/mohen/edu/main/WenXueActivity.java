package com.mohen.edu.main;

import android.content.ContentValues;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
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
import com.mohen.edu.main.action.ActionCFG;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.PersonalJsBridge;
import com.mohen.edu.main.database.entity.UserAction;
import com.mohen.edu.main.login.AppHelper;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.util.Base64Utils;
import com.mohen.edu.main.util.BitmapUtil;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.view.CustomWebView;
import com.mohen.edu.main.view.PictureChoiceDialog;
import java.io.IOException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WenXueActivity extends BaseActivity {
    private String cameraPicPath;
    private AppHelper mAppHelper;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.WenXueActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 0 || WenXueActivity.this.mPictureChoiceDialog == null) {
                return;
            }
            WenXueActivity.this.mPictureChoiceDialog.show();
        }
    };
    private PersonalJsBridge mJsBridge;
    private PictureChoiceDialog mPictureChoiceDialog;
    private RelativeLayout rlLoadingProgress;
    private TextView tvProgressHint;
    private UserInfo userInfo;
    private CustomWebView wvMyInfo;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_wen_xue_layout);
        this.userInfo = getMyInfo();
        this.mAppHelper = new AppHelper(MoHenApplication.moHenSelf.getFunctionApplication());
        if (this.userInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
        } else {
            this.wvMyInfo = (CustomWebView) findViewById(R.id.wvMyScoreInfo);
            this.rlLoadingProgress = (RelativeLayout) findViewById(R.id.rlLoadingProgress);
            this.tvProgressHint = (TextView) findViewById(R.id.tvProgressHint);
            initUrl();
        }
        this.mPictureChoiceDialog = new PictureChoiceDialog(this, this, new PictureChoiceDialog.CameraCallback() { // from class: com.mohen.edu.main.WenXueActivity.2
            @Override // com.mohen.edu.main.view.PictureChoiceDialog.CameraCallback
            public void takePicture(String str) {
                WenXueActivity.this.cameraPicPath = str;
            }
        });
    }

    private void initUrl() {
        this.mAppHelper.makeToke(this.userInfo.getUserKey(), new AppHelper.TokenCallback() { // from class: com.mohen.edu.main.WenXueActivity.3
            @Override // com.mohen.edu.main.login.AppHelper.TokenCallback
            public void makeTokenSuccess(String str) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.getInt("result") == 0) {
                        String string = jSONObject.getString("data");
                        RequestParams requestParams = new RequestParams();
                        requestParams.put("token", string);
                        WenXueActivity.this.loadWebView("https://www.mo-hen.com/wenxue/web/index.html?" + requestParams.toString() + "#/associate");
                        WenXueActivity.this.rlLoadingProgress.setVisibility(0);
                    } else {
                        Toast.makeText(WenXueActivity.this, "获取token失败:" + jSONObject.getString("data"), 0).show();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.mohen.edu.main.login.AppHelper.TokenCallback
            public void makeTokenFail(String str) {
                Toast.makeText(WenXueActivity.this, "获取token失败:" + str, 0).show();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadWebView(String str) {
        this.rlLoadingProgress.setVisibility(0);
        WebSettings settings = this.wvMyInfo.getSettings();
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
        PersonalJsBridge personalJsBridge = new PersonalJsBridge(this);
        this.mJsBridge = personalJsBridge;
        this.wvMyInfo.addJavascriptInterface(personalJsBridge, "bridge");
        Log.d("johnson", "url is " + str);
        this.wvMyInfo.loadUrl(str);
        this.wvMyInfo.clearCache(false);
        this.wvMyInfo.clearHistory();
        this.wvMyInfo.setWebChromeClient(new WebChromeClient() { // from class: com.mohen.edu.main.WenXueActivity.4
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                Log.d("johnson", "newProgress is " + i);
                if (i == 100) {
                    WenXueActivity.this.rlLoadingProgress.setVisibility(8);
                } else {
                    WenXueActivity.this.tvProgressHint.setText(WenXueActivity.this.getString(R.string.wen_xue_load_progress, new Object[]{i + "%"}));
                }
            }
        });
        this.wvMyInfo.setWebViewClient(new WebViewClient() { // from class: com.mohen.edu.main.WenXueActivity.5
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str2, String str3) {
                super.onReceivedError(webView, i, str2, str3);
                WenXueActivity.this.rlLoadingProgress.setVisibility(8);
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                super.onPageStarted(webView, str2, bitmap);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str2) {
                super.onPageFinished(webView, str2);
                WenXueActivity.this.rlLoadingProgress.setVisibility(8);
            }
        });
    }

    public void callJs(final String str) {
        CustomWebView customWebView = this.wvMyInfo;
        if (customWebView != null) {
            customWebView.post(new Runnable() { // from class: com.mohen.edu.main.WenXueActivity.6
                @Override // java.lang.Runnable
                public void run() {
                    WenXueActivity.this.wvMyInfo.loadUrl("javascript:invokeToWeb_openCamera('" + str + "')");
                }
            });
        }
    }

    public void openChooseFile() {
        this.mHandler.sendEmptyMessage(0);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Bitmap bitmap = null;
        try {
            if (i == 0) {
                Log.d("johnson", "capture pic " + this.cameraPicPath);
                bitmap = BitmapUtil.limitBitmapSize(BitmapFactory.decodeFile(this.cameraPicPath));
            } else if (i == 1) {
                if (intent != null && intent.getData() != null) {
                    bitmap = getBitmap(intent.getData());
                }
                return;
            }
            callJs(Base64Utils.bitmapToBase64(bitmap));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private Bitmap getBitmap(Uri uri) throws IOException {
        Log.d("johnson", "select file is " + FileUtil.getRealPathFromUri(this, uri));
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = getContentResolver().openAssetFileDescriptor(uri, "r");
        BitmapFactory.decodeFileDescriptor(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor(), null, options);
        assetFileDescriptorOpenAssetFileDescriptor.close();
        options.inSampleSize = calculateInSampleSize(options, 1920, 1080);
        options.inJustDecodeBounds = false;
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor2 = getContentResolver().openAssetFileDescriptor(uri, "r");
        Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(assetFileDescriptorOpenAssetFileDescriptor2.getFileDescriptor(), null, options);
        assetFileDescriptorOpenAssetFileDescriptor2.close();
        return bitmapDecodeFileDescriptor;
    }

    public static int calculateInSampleSize(BitmapFactory.Options options, int i, int i2) {
        int i3 = options.outWidth;
        int i4 = options.outHeight;
        int i5 = 1;
        if (i3 > i || i4 > i2) {
            int i6 = i3 / 2;
            int i7 = i4 / 2;
            while (true) {
                if (i6 / i5 < i && i7 / i5 < i2) {
                    break;
                }
                i5 *= 2;
            }
        }
        return i5;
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
            contentValues.put("name", ActionCFG.OtherType._NAME_WENXUE);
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
