package com.mohen.edu.main;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.view.KeyEvent;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.github.lzyzsd.jsbridge.BridgeUtil;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.core.VacationJsBridge;
import com.mohen.edu.main.response.JSONDataFlag;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.util.Base64Utils;
import com.mohen.edu.main.util.BitmapUtil;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.UriUtils;
import com.mohen.edu.main.view.CustomWebView;
import com.mohen.practice.activity.CaptureActivity;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class VacationHomeworkActivity extends BaseActivity {
    public static final int REQUEST_CAMERA = 0;
    public static final int REQUEST_CROP = 1;
    public static final int REQUEST_SCAN = 100;
    private String cameraPicPath;
    private boolean isErrorBook = false;
    private VacationJsBridge mJsBridge;
    private RelativeLayout rlLoadingProgress;
    private TextView tvProgressHint;
    private String url;
    private UserInfo userInfo;
    private CustomWebView wvVacationLayout;
    public static final String PICTURE_NAME = Environment.getExternalStorageDirectory() + "/mohen/vacation_pic.png";
    public static final String CROP_NAME = Environment.getExternalStorageDirectory() + "/mohen/crop_pic.png";

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_vacation_layout);
        UserInfo myInfo = getMyInfo();
        this.userInfo = myInfo;
        if (myInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
            return;
        }
        this.wvVacationLayout = (CustomWebView) findViewById(R.id.wvVacationLayout);
        this.rlLoadingProgress = (RelativeLayout) findViewById(R.id.rlLoadingProgress);
        this.tvProgressHint = (TextView) findViewById(R.id.tvProgressHint);
        initUrl();
    }

    private void initUrl() {
        RequestParams requestParams = new RequestParams();
        requestParams.add("key", this.userInfo.getUserKey() + "&devID=0");
        String str = ImportantUrl.getActualAddressPreURL().substring(0, ImportantUrl.getActualAddressPreURL().lastIndexOf("home")) + "home/mh-stu-pad/index.html?" + requestParams.toString();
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
        WebSettings settings = this.wvVacationLayout.getSettings();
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
        VacationJsBridge vacationJsBridge = new VacationJsBridge(this, this);
        this.mJsBridge = vacationJsBridge;
        this.wvVacationLayout.addJavascriptInterface(vacationJsBridge, "bridge");
        Log.d("johnson", "url is " + str);
        this.wvVacationLayout.loadUrl(str);
        this.wvVacationLayout.clearCache(true);
        this.wvVacationLayout.clearHistory();
        this.wvVacationLayout.setWebChromeClient(new WebChromeClient() { // from class: com.mohen.edu.main.VacationHomeworkActivity.1
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                Log.d("johnson", "newProgress is " + i);
                if (i == 100) {
                    VacationHomeworkActivity.this.rlLoadingProgress.setVisibility(8);
                } else {
                    VacationHomeworkActivity.this.tvProgressHint.setText(VacationHomeworkActivity.this.getString(R.string.vacation_load_progress, new Object[]{i + "%"}));
                }
            }
        });
        this.wvVacationLayout.setWebViewClient(new WebViewClient() { // from class: com.mohen.edu.main.VacationHomeworkActivity.2
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str2, String str3) {
                super.onReceivedError(webView, i, str2, str3);
                VacationHomeworkActivity.this.rlLoadingProgress.setVisibility(8);
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                super.onPageStarted(webView, str2, bitmap);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str2) {
                super.onPageFinished(webView, str2);
                VacationHomeworkActivity.this.rlLoadingProgress.setVisibility(8);
            }
        });
    }

    public void scanQrcoder() {
        startActivityForResult(new Intent(this, (Class<?>) CaptureActivity.class), 100);
    }

    public void callTakePicture() {
        if (DevicesModel.getDeviceStyle() == 43 || DevicesModel.getDeviceStyle() == 48 || DevicesModel.getDeviceStyle() == 49) {
            Intent intent = new Intent(this, (Class<?>) SinglePhotoForM10Activity.class);
            intent.putExtra(JSONDataFlag.JSON_FLAG_FILENAME, PICTURE_NAME);
            intent.putExtra("requestCode", 0);
            startActivityForResult(intent, 0);
            return;
        }
        Intent intent2 = new Intent();
        intent2.setAction("android.media.action.IMAGE_CAPTURE");
        intent2.addCategory("android.intent.category.DEFAULT");
        File file = new File(PICTURE_NAME);
        if (!file.exists()) {
            file.delete();
        }
        Uri uri = UriUtils.getUri(this.mContext, intent2, file);
        intent2.putExtra("output", uri);
        intent2.putExtra("return-data", false);
        if (Build.VERSION.SDK_INT >= 29) {
            grantUriPermission(getPackageName(), uri, 1);
            intent2.setFlags(1);
        }
        startActivityForResult(intent2, 0);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (iArr == null || iArr.length == 0 || i != 10002) {
            return;
        }
        if (iArr[0] == -1 && iArr[1] == -1) {
            MoHenApplication.moHenSelf.showToast("用户未授权");
            return;
        }
        if (iArr[0] == 0 && iArr[1] == -1) {
            MoHenApplication.moHenSelf.showToast("用户未授予读写存在空间权限");
            return;
        }
        if (iArr[0] == -1 && iArr[1] == 0) {
            MoHenApplication.moHenSelf.showToast("用户未授予拍照权限");
        } else if (iArr[0] == 0 && iArr[1] == 0) {
            callTakePicture();
        }
    }

    public void callJs(final String str, final String str2, final String str3) {
        Log.d("johnson", "VacationHomeworkActivity callJs " + str + ", param1 is pic base64");
        CustomWebView customWebView = this.wvVacationLayout;
        if (customWebView != null) {
            customWebView.post(new Runnable() { // from class: com.mohen.edu.main.VacationHomeworkActivity.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        VacationHomeworkActivity.this.wvVacationLayout.loadUrl(BridgeUtil.JAVASCRIPT_STR + str + "('" + str2 + "','" + str3 + "')");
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
        if (i == 4 && (customWebView = this.wvVacationLayout) != null && customWebView.canGoBack()) {
            this.wvVacationLayout.goBack();
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) throws Throwable {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i == 0) {
                callJs(this.mJsBridge.getCallbackName(), Base64Utils.bitmapToBase64(BitmapUtil.getScaleBitmap(BitmapFactory.decodeFile(PICTURE_NAME), 1200, 1600)), null);
            } else if (i != 1 && i == 100) {
                String stringExtra = intent.getStringExtra("result");
                Log.d("johnson", "Vacation scan result is " + stringExtra);
                callJs(this.mJsBridge.getCallbackName(), stringExtra, null);
            }
        }
    }

    private Bitmap getBitmap(Uri uri) throws IOException {
        Log.d("johnson", "select file is " + FileUtil.getRealPathFromUri(this, uri));
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = 3;
        return BitmapFactory.decodeFileDescriptor(getContentResolver().openAssetFileDescriptor(uri, "r").getFileDescriptor(), null, options);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }
}
