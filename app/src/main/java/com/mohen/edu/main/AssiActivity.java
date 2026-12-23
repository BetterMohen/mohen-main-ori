package com.mohen.edu.main;

import android.content.Intent;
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
import com.github.lzyzsd.jsbridge.BridgeUtil;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.core.PersonalJsBridge;
import com.mohen.edu.main.response.JSONDataFlag;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.util.Base64Utils;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.UriUtils;
import com.mohen.edu.main.view.CustomWebView;
import com.mohen.edu.main.view.PictureChoiceDialog;
import com.mohen.practice.activity.SingleCropImageActivity;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class AssiActivity extends BaseActivity {
    public static final int RESULT_CROP = 20;
    public static final int RESULT_TAKE_PICTURE = 10;
    private String cameraPicPath;
    private PersonalJsBridge mJsBridge;
    private PictureChoiceDialog mPictureChoiceDialog;
    private RelativeLayout rlLoadingProgress;
    private TextView tvProgressHint;
    private String url;
    private UserInfo userInfo;
    private CustomWebView wvAssiLayout;
    private String picId = null;
    private String callbackName = null;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.AssiActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 0 || AssiActivity.this.mPictureChoiceDialog == null) {
                return;
            }
            AssiActivity.this.mPictureChoiceDialog.show();
        }
    };

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_assi_layout);
        UserInfo myInfo = getMyInfo();
        this.userInfo = myInfo;
        if (myInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
        } else {
            this.wvAssiLayout = (CustomWebView) findViewById(R.id.wvAssiLayout);
            this.rlLoadingProgress = (RelativeLayout) findViewById(R.id.rlLoadingProgress);
            this.tvProgressHint = (TextView) findViewById(R.id.tvProgressHint);
            initUrl();
        }
        this.mPictureChoiceDialog = new PictureChoiceDialog(this, this, new PictureChoiceDialog.CameraCallback() { // from class: com.mohen.edu.main.AssiActivity.2
            @Override // com.mohen.edu.main.view.PictureChoiceDialog.CameraCallback
            public void takePicture(String str) {
                AssiActivity.this.cameraPicPath = str;
            }
        });
    }

    public void openChooseFile() {
        this.mHandler.sendEmptyMessage(0);
    }

    private void initUrl() {
        RequestParams requestParams = new RequestParams();
        String strSubstring = ImportantUrl.getActualAddressPreURL().substring(0, ImportantUrl.getActualAddressPreURL().lastIndexOf("home"));
        requestParams.add("openType", LatexConstant.Num_2);
        requestParams.add("mode", "1");
        requestParams.add("devId", "");
        requestParams.add("key", getMyInfo().getUserKey());
        String str = strSubstring + "home/submit-tool-stu/?" + requestParams.toString() + CommonWrongBookActivity.CHAT_URL_FOOTER;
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
        WebSettings settings = this.wvAssiLayout.getSettings();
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
        PersonalJsBridge personalJsBridge = new PersonalJsBridge(this);
        this.mJsBridge = personalJsBridge;
        this.wvAssiLayout.addJavascriptInterface(personalJsBridge, "bridge");
        Log.d("johnson", "url is " + str);
        this.wvAssiLayout.loadUrl(str);
        this.wvAssiLayout.clearCache(true);
        this.wvAssiLayout.clearHistory();
        this.wvAssiLayout.setWebChromeClient(new WebChromeClient() { // from class: com.mohen.edu.main.AssiActivity.3
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                Log.d("johnson", "newProgress is " + i);
                if (i == 100) {
                    AssiActivity.this.rlLoadingProgress.setVisibility(8);
                } else {
                    AssiActivity.this.tvProgressHint.setText(AssiActivity.this.getString(R.string.assi_load_progress, new Object[]{i + "%"}));
                }
            }
        });
        this.wvAssiLayout.setWebViewClient(new WebViewClient() { // from class: com.mohen.edu.main.AssiActivity.4
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str2, String str3) {
                super.onReceivedError(webView, i, str2, str3);
                AssiActivity.this.rlLoadingProgress.setVisibility(8);
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                super.onPageStarted(webView, str2, bitmap);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str2) {
                super.onPageFinished(webView, str2);
                AssiActivity.this.rlLoadingProgress.setVisibility(8);
            }
        });
    }

    public void callJs(final String str) {
        CustomWebView customWebView = this.wvAssiLayout;
        if (customWebView != null) {
            customWebView.post(new Runnable() { // from class: com.mohen.edu.main.AssiActivity.5
                @Override // java.lang.Runnable
                public void run() {
                    AssiActivity.this.wvAssiLayout.loadUrl("javascript:invokeToWeb_openCamera('" + str + "')");
                }
            });
        }
    }

    public void callJs(final String str, final String str2, final String str3) {
        FileUtil.saveByteToFile(str3.getBytes(), "/sdcard/mohen/photo.txt");
        CustomWebView customWebView = this.wvAssiLayout;
        if (customWebView != null) {
            customWebView.post(new Runnable() { // from class: com.mohen.edu.main.AssiActivity.6
                @Override // java.lang.Runnable
                public void run() {
                    AssiActivity.this.wvAssiLayout.loadUrl(BridgeUtil.JAVASCRIPT_STR + str + "('" + str2 + "','" + str3 + "')");
                }
            });
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        CustomWebView customWebView;
        if (i == 4 && (customWebView = this.wvAssiLayout) != null && customWebView.canGoBack()) {
            this.wvAssiLayout.goBack();
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    private Bitmap getBitmap(Uri uri) throws IOException {
        Log.d("johnson", "select file is " + FileUtil.getRealPathFromUri(this, uri));
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = 3;
        return BitmapFactory.decodeFileDescriptor(getContentResolver().openAssetFileDescriptor(uri, "r").getFileDescriptor(), null, options);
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
            if (i == 0 || i == 1) {
                Bitmap bitmap = null;
                try {
                    if (i == 0) {
                        Log.d("johnson", "capture pic " + this.cameraPicPath);
                        bitmap = BitmapFactory.decodeFile(this.cameraPicPath);
                    } else if (i == 1) {
                        bitmap = getBitmap(intent.getData());
                    }
                    callJs(Base64Utils.bitmapToBase64(bitmap));
                    return;
                } catch (IOException e) {
                    e.printStackTrace();
                    return;
                }
            }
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

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }
}
