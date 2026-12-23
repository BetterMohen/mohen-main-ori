package com.mohen.edu.main;

import android.content.BroadcastReceiver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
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
import com.itextpdf.text.pdf.PdfBoolean;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.core.PersonalJsBridge;
import com.mohen.edu.main.database.entity.UserAction;
import com.mohen.edu.main.login.AppHelper;
import com.mohen.edu.main.response.JSONDataFlag;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.util.Base64Utils;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.UriUtils;
import com.mohen.edu.main.view.CustomWebView;
import com.mohen.edu.main.view.PictureChoiceDialog;
import com.mohen.practice.activity.SingleCropImageActivity;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import java.io.IOException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class PersonalLearningActivity extends BaseActivity {
    public static final int RESULT_CROP = 20;
    public static final int RESULT_TAKE_PICTURE = 10;
    private String cameraPicPath;
    private AppHelper mAppHelper;
    private IntentFilter mFilter;
    private PersonalJsBridge mJsBridge;
    private PictureChoiceDialog mPictureChoiceDialog;
    private RelativeLayout rlLoadingProgress;
    private TextView tvProgressHint;
    private String url;
    private UserInfo userInfo;
    private CustomWebView wvMyInfo;
    private boolean isErrorBook = false;
    private String picId = null;
    private String callbackName = null;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.PersonalLearningActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 0 || PersonalLearningActivity.this.mPictureChoiceDialog == null) {
                return;
            }
            PersonalLearningActivity.this.mPictureChoiceDialog.show();
        }
    };
    private BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.PersonalLearningActivity.9
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().toString().equals(Configure.BroadcastKey.CONNECT_TEACHER_MACHINE)) {
                PersonalLearningActivity personalLearningActivity = PersonalLearningActivity.this;
                Toast.makeText(personalLearningActivity, personalLearningActivity.getString(R.string.forbid_use_on_class), 0).show();
                PersonalLearningActivity.this.finish();
            }
        }
    };

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_guidance_old_layout);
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
        this.mPictureChoiceDialog = new PictureChoiceDialog(this, this, new PictureChoiceDialog.CameraCallback() { // from class: com.mohen.edu.main.PersonalLearningActivity.2
            @Override // com.mohen.edu.main.view.PictureChoiceDialog.CameraCallback
            public void takePicture(String str) {
                PersonalLearningActivity.this.cameraPicPath = str;
            }
        });
    }

    public void openChooseFile() {
        this.mHandler.sendEmptyMessage(0);
    }

    private void initUrl() {
        Log.d("johnson", "wrong book switch is " + MoHenApplication.moHenSelf.getFunctionWrongBookSwitch());
        this.url = getIntent().getStringExtra("url");
        boolean booleanExtra = getIntent().getBooleanExtra("isErrorBook", false);
        this.isErrorBook = booleanExtra;
        if (!booleanExtra) {
            this.mAppHelper.makeToke(this.userInfo.getUserKey(), new AppHelper.TokenCallback() { // from class: com.mohen.edu.main.PersonalLearningActivity.3
                @Override // com.mohen.edu.main.login.AppHelper.TokenCallback
                public void makeTokenSuccess(String str) {
                    String str2;
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        if (jSONObject.getInt("result") == 0) {
                            String string = jSONObject.getString("data");
                            RequestParams requestParams = new RequestParams();
                            requestParams.put("key", string);
                            if (!PersonalLearningActivity.this.isErrorBook) {
                                str2 = AppHelper.BASE_URL + PersonalLearningActivity.this.url + "?" + requestParams.toString() + "#/book/me";
                            } else {
                                requestParams.put("hiddenNav", PdfBoolean.TRUE);
                                str2 = AppHelper.BASE_URL + PersonalLearningActivity.this.url + "?" + requestParams.toString() + "#/book/record";
                            }
                            PersonalLearningActivity.this.loadWebView(str2);
                            PersonalLearningActivity.this.rlLoadingProgress.setVisibility(0);
                            return;
                        }
                        Toast.makeText(PersonalLearningActivity.this, "获取token失败:" + jSONObject.getString("data"), 0).show();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                @Override // com.mohen.edu.main.login.AppHelper.TokenCallback
                public void makeTokenFail(String str) {
                    Toast.makeText(PersonalLearningActivity.this, "获取token失败:" + str, 0).show();
                }
            });
            return;
        }
        if (MoHenApplication.moHenSelf.getFunctionWrongBookSwitch() == 0) {
            this.mAppHelper.makeToke(this.userInfo.getUserKey(), new AppHelper.TokenCallback() { // from class: com.mohen.edu.main.PersonalLearningActivity.4
                @Override // com.mohen.edu.main.login.AppHelper.TokenCallback
                public void makeTokenSuccess(String str) {
                    String str2;
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        if (jSONObject.getInt("result") == 0) {
                            String string = jSONObject.getString("data");
                            RequestParams requestParams = new RequestParams();
                            requestParams.put("key", string);
                            if (!PersonalLearningActivity.this.isErrorBook) {
                                str2 = AppHelper.BASE_URL + PersonalLearningActivity.this.url + "?" + requestParams.toString() + "#/book/me";
                            } else {
                                requestParams.put("hiddenNav", PdfBoolean.TRUE);
                                str2 = AppHelper.BASE_URL + PersonalLearningActivity.this.url + "?" + requestParams.toString() + "#/book/record";
                            }
                            PersonalLearningActivity.this.loadWebView(str2);
                            PersonalLearningActivity.this.rlLoadingProgress.setVisibility(0);
                            return;
                        }
                        Toast.makeText(PersonalLearningActivity.this, "获取token失败:" + jSONObject.getString("data"), 0).show();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                @Override // com.mohen.edu.main.login.AppHelper.TokenCallback
                public void makeTokenFail(String str) {
                    Toast.makeText(PersonalLearningActivity.this, "获取token失败:" + str, 0).show();
                }
            });
            return;
        }
        RequestParams requestParams = new RequestParams();
        requestParams.add("key", this.userInfo.getUserKey());
        requestParams.add("openType", LatexConstant.Num_2);
        String str = ImportantUrl.getActualAddressPreURL().substring(0, ImportantUrl.getActualAddressPreURL().lastIndexOf("home")) + "home/review-book-stu/?" + requestParams.toString() + "#/stuCollection";
        Log.d("johnson", "url is " + str);
        loadWebView(str);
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

    /* JADX INFO: Access modifiers changed from: private */
    public void loadWebView(String str) {
        Log.d("johnson", "execute url is " + str);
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
        PersonalJsBridge personalJsBridge = new PersonalJsBridge(this);
        this.mJsBridge = personalJsBridge;
        this.wvMyInfo.addJavascriptInterface(personalJsBridge, "bridge");
        Log.d("johnson", "url is " + str);
        this.wvMyInfo.setInitialScale(100);
        this.wvMyInfo.loadUrl(str);
        this.wvMyInfo.clearCache(true);
        this.wvMyInfo.clearHistory();
        this.wvMyInfo.setWebChromeClient(new WebChromeClient() { // from class: com.mohen.edu.main.PersonalLearningActivity.5
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                Log.d("johnson", "newProgress is " + i);
                if (i == 100) {
                    PersonalLearningActivity.this.rlLoadingProgress.setVisibility(8);
                } else if (PersonalLearningActivity.this.isErrorBook) {
                    PersonalLearningActivity.this.tvProgressHint.setText(PersonalLearningActivity.this.getString(R.string.personal_error_book_progress, new Object[]{i + "%"}));
                } else {
                    PersonalLearningActivity.this.tvProgressHint.setText(PersonalLearningActivity.this.getString(R.string.personal_learning_load_progress, new Object[]{i + "%"}));
                }
            }
        });
        this.wvMyInfo.setWebViewClient(new WebViewClient() { // from class: com.mohen.edu.main.PersonalLearningActivity.6
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str2, String str3) {
                super.onReceivedError(webView, i, str2, str3);
                PersonalLearningActivity.this.rlLoadingProgress.setVisibility(8);
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                super.onPageStarted(webView, str2, bitmap);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str2) {
                super.onPageFinished(webView, str2);
                PersonalLearningActivity.this.rlLoadingProgress.setVisibility(8);
            }
        });
    }

    public void callJs(final String str) {
        CustomWebView customWebView = this.wvMyInfo;
        if (customWebView != null) {
            customWebView.post(new Runnable() { // from class: com.mohen.edu.main.PersonalLearningActivity.7
                @Override // java.lang.Runnable
                public void run() {
                    PersonalLearningActivity.this.wvMyInfo.loadUrl("javascript:invokeToWeb_openCamera('" + str + "')");
                }
            });
        }
    }

    public void callJs(final String str, final String str2, final String str3) {
        FileUtil.saveByteToFile(str3.getBytes(), "/sdcard/mohen/photo.txt");
        CustomWebView customWebView = this.wvMyInfo;
        if (customWebView != null) {
            customWebView.post(new Runnable() { // from class: com.mohen.edu.main.PersonalLearningActivity.8
                @Override // java.lang.Runnable
                public void run() {
                    PersonalLearningActivity.this.wvMyInfo.loadUrl(BridgeUtil.JAVASCRIPT_STR + str + "('" + str2 + "','" + str3 + "')");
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
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("time", DateUtil.getCurrentDetailTime());
            ContentValues contentValues = new ContentValues();
            contentValues.put("v1", (Integer) 1);
            contentValues.put("v2", Integer.valueOf(this.spendTime));
            if (this.isErrorBook) {
                contentValues.put("name", "错题本");
            } else {
                contentValues.put("name", "个性化学习");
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
