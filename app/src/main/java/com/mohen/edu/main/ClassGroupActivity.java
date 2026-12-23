package com.mohen.edu.main;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.alibaba.fastjson.JSONObject;
import com.github.lzyzsd.jsbridge.BridgeUtil;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.core.ViewPagerJsBridge;
import com.mohen.edu.main.response.JSONDataFlag;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.util.Base64Utils;
import com.mohen.edu.main.util.BitmapUtil;
import com.mohen.edu.main.util.StringUtil;
import com.mohen.edu.main.util.UriUtils;
import com.mohen.edu.main.util.xml.MimeTypesTools;
import com.mohen.edu.main.view.CustomWebView;
import com.mohen.practice.activity.SingleCropImageActivity;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import java.io.IOException;
import java.util.UUID;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.opencv.videoio.Videoio;

/* JADX INFO: loaded from: classes.dex */
public class ClassGroupActivity extends BaseActivity {
    public static final String BROADCAST_FORBID_COMMAND = "broadcast_forbid_command";
    public static final String BROADCAST_NOFITY_STUDENT = "broadcast_notify_student";
    public static final String BROADCAST_RECEIVE_COMMAND = "broadcast_receive_command";
    public static final String CHAT_URL_FOOTER = "#/chatHome";
    public static final String CHAT_URL_HEADER = "home/chat2/";
    public static final String KEY_EVENT_ID = "eventId";
    public static final String KEY_GID = "gid";
    public static final String KEY_ID = "gid";
    public static final String KEY_MSG = "send_msg";
    public static final String KEY_SATUS = "state";
    public static final String KEY_SHOW = "isShow";
    public static final String KEY_TYPE = "type";
    public static final int REQUEST_ACCESS_GALLERY = 189;
    private Button btnGo;
    private Button btnTestPhoto;
    private EditText etInput;
    private String gid;
    private LinearLayout llInputLayout;
    private IntentFilter mFilter;
    private ViewPagerJsBridge mJsBridge;
    private UserInfo mUserInfo;
    private RelativeLayout rlLoadingProgress;
    private CustomWebView wvMyInfo;
    private JSONObject willSendObject = null;
    private String photoTempName = null;
    private String takePhotoInfo = null;
    private String assiCmd = null;
    private String assiMode = null;
    private String assiCallbackName = null;
    private String assiId = null;
    private String type = null;
    BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.ClassGroupActivity.6
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().toString().equalsIgnoreCase(ClassGroupActivity.BROADCAST_RECEIVE_COMMAND)) {
                String stringExtra = intent.getStringExtra("type");
                String stringExtra2 = intent.getStringExtra("gid");
                String stringExtra3 = intent.getStringExtra(ClassGroupActivity.KEY_EVENT_ID);
                Log.d("johnson", "broadcat type is " + stringExtra + ", gid is " + stringExtra2 + ", eventId is " + stringExtra3);
                ClassGroupActivity.this.sendCommandToJs(stringExtra, stringExtra2, stringExtra3);
                return;
            }
            if (intent.getAction().toString().equalsIgnoreCase(ClassGroupActivity.BROADCAST_FORBID_COMMAND)) {
                ClassGroupActivity.this.callJs("changeMuteState", intent.getStringExtra("gid"), intent.getIntExtra(ClassGroupActivity.KEY_SATUS, 0) + "");
            } else if (intent.getAction().toString().equalsIgnoreCase(ClassGroupActivity.BROADCAST_NOFITY_STUDENT)) {
                ClassGroupActivity.this.callSendClassGroupRefresh(intent.getStringExtra("gid"));
            }
        }
    };

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_class_group);
        this.mUserInfo = getMyInfo();
        this.mJsBridge = new ViewPagerJsBridge(this, this);
        if (this.mUserInfo == null) {
            Toast.makeText(this, "用户信息为空，请重新登录", 0).show();
            finish();
        }
        IntentFilter intentFilter = new IntentFilter();
        this.mFilter = intentFilter;
        intentFilter.addAction(BROADCAST_RECEIVE_COMMAND);
        this.mFilter.addAction(BROADCAST_FORBID_COMMAND);
        this.mFilter.addAction(BROADCAST_NOFITY_STUDENT);
        initView();
        initWebView();
        load(getClassGroupUrl());
    }

    private void initView() {
        this.llInputLayout = (LinearLayout) findViewById(R.id.llInputLayout);
        boolean booleanExtra = getIntent().getBooleanExtra(KEY_SHOW, false);
        this.gid = getIntent().getStringExtra("gid");
        if (booleanExtra) {
            this.llInputLayout.setVisibility(0);
        } else {
            this.llInputLayout.setVisibility(8);
        }
        try {
            this.willSendObject = JSONObject.parseObject(getIntent().getStringExtra(KEY_MSG));
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.wvMyInfo = (CustomWebView) findViewById(R.id.wvEducationLayout);
        this.rlLoadingProgress = (RelativeLayout) findViewById(R.id.rlLoadingProgress);
        this.etInput = (EditText) findViewById(R.id.etInput);
        Button button = (Button) findViewById(R.id.btnGo);
        this.btnGo = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.ClassGroupActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ClassGroupActivity classGroupActivity = ClassGroupActivity.this;
                classGroupActivity.load(classGroupActivity.etInput.getText().toString());
            }
        });
        Button button2 = (Button) findViewById(R.id.btnTestPhoto);
        this.btnTestPhoto = button2;
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.ClassGroupActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
    }

    private String getClassGroupUrl() {
        RequestParams requestParams = new RequestParams();
        requestParams.add("key", this.mUserInfo.getUserKey());
        requestParams.add("openType", LatexConstant.Num_2);
        requestParams.add("devid", "");
        String str = ImportantUrl.getActualAddressPreURL().substring(0, ImportantUrl.getActualAddressPreURL().lastIndexOf("home")) + "home/chat2/?" + requestParams.toString() + CHAT_URL_FOOTER + "?gid=" + this.gid;
        if (!str.startsWith("https")) {
            StringUtil.isContainIp(str);
        }
        Log.d("johnson", "load class group url is " + str);
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void load(String str) {
        this.wvMyInfo.loadUrl(str);
        this.rlLoadingProgress.setVisibility(0);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        registerReceiver(this.mReceiver, this.mFilter);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        unregisterReceiver(this.mReceiver);
    }

    private void initWebView() {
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
        CustomWebView.setWebContentsDebuggingEnabled(true);
        this.wvMyInfo.addJavascriptInterface(this.mJsBridge, "bridge");
        this.wvMyInfo.setInitialScale(100);
        this.wvMyInfo.clearCache(true);
        this.wvMyInfo.clearHistory();
        this.wvMyInfo.setWebChromeClient(new WebChromeClient() { // from class: com.mohen.edu.main.ClassGroupActivity.3
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                Log.d("johnson", "newProgress is " + i);
                if (i == 100) {
                    ClassGroupActivity.this.rlLoadingProgress.setVisibility(8);
                }
            }
        });
        this.wvMyInfo.setWebViewClient(new WebViewClient() { // from class: com.mohen.edu.main.ClassGroupActivity.4
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
                Log.d("johnson", "onReceive error, errorCode is " + i + ", description is " + str);
                Log.d("johnson", "failingUrl is " + str2);
                ClassGroupActivity.this.rlLoadingProgress.setVisibility(8);
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                Log.d("johnson", "onPageStarted");
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                Log.d("johnson", "onPageFinished");
                ClassGroupActivity.this.rlLoadingProgress.setVisibility(8);
            }
        });
    }

    public void showMessage(String str) {
        Toast.makeText(this, str, 0).show();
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

    public void webPageHasLoaded() {
        Log.d("johnson", "ClassGroup web has loaded");
        JSONObject jSONObject = this.willSendObject;
        if (jSONObject != null) {
            if (jSONObject.containsKey("type")) {
                sendCommandToJs(this.willSendObject.getString("type"), this.willSendObject.getString("gid"), this.willSendObject.getString(KEY_EVENT_ID));
            } else if (this.willSendObject.containsKey(KEY_SATUS)) {
                callJs("changeMuteState", this.willSendObject.getString("gid"), this.willSendObject.getInteger(KEY_SATUS).intValue() + "");
            }
        }
    }

    public void callSendTeacherCommand(String str) {
        byte[] bytes = str.getBytes();
        byte[] bArr = new byte[bytes.length + 1];
        bArr[0] = 123;
        System.arraycopy(bytes, 0, bArr, 1, bytes.length);
        if (MoHenApplication.moHenSelf.isConnected()) {
            MoHenApplication.sendTCPData(this, bArr);
        }
    }

    public void callSendClassGroupRefresh(String str) {
        callJs("receiveMsg", str, "");
    }

    public void callJs(final String str, final String str2, final String str3) {
        CustomWebView customWebView = this.wvMyInfo;
        if (customWebView != null) {
            customWebView.post(new Runnable() { // from class: com.mohen.edu.main.ClassGroupActivity.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ClassGroupActivity.this.wvMyInfo.loadUrl(BridgeUtil.JAVASCRIPT_STR + str + "('" + str2 + "','" + str3 + "')");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendCommandToJs(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("gid", (Object) str2);
        jSONObject.put(KEY_EVENT_ID, (Object) str3);
        if (str.equals("点名")) {
            callJs("onRollCallResult", str2, str3);
        } else if (str.equals("接龙")) {
            callJs("onJieLongResult", str2, str3);
        } else if (str.equals("投票")) {
            callJs("onVoteResult", str2, str3);
        }
    }

    public void callTakePicture(String str) {
        try {
            if (DevicesModel.getDeviceStyle() != 43 && DevicesModel.getDeviceStyle() != 48 && DevicesModel.getDeviceStyle() != 49) {
                this.photoTempName = UUID.randomUUID().toString();
                this.takePhotoInfo = str;
                Log.d("johnson", "photoTempName is " + this.photoTempName);
                Intent intent = new Intent();
                intent.setAction("android.media.action.IMAGE_CAPTURE");
                intent.addCategory("android.intent.category.DEFAULT");
                File file = new File(Configure.PHOTO_METE + this.photoTempName);
                if (file.exists()) {
                    Log.d("johnson", "will delete file " + file.getPath());
                    file.delete();
                }
                intent.putExtra("output", UriUtils.getUri(this.mContext, intent, file));
                intent.putExtra("return-data", false);
                startActivityForResult(intent, 10);
                return;
            }
            this.photoTempName = UUID.randomUUID().toString();
            this.takePhotoInfo = str;
            String str2 = Configure.PHOTO_METE + this.photoTempName;
            File file2 = new File(str2);
            if (file2.exists()) {
                file2.delete();
            }
            Intent intent2 = new Intent(this, (Class<?>) SinglePhotoForM10Activity.class);
            intent2.putExtra(JSONDataFlag.JSON_FLAG_FILENAME, str2);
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

    private void callTakePicture() {
        try {
            if (DevicesModel.getDeviceStyle() != 43 && DevicesModel.getDeviceStyle() != 48 && DevicesModel.getDeviceStyle() != 49) {
                this.photoTempName = UUID.randomUUID().toString();
                Log.d("johnson", "photoTempName is " + this.photoTempName);
                Intent intent = new Intent();
                intent.setAction("android.media.action.IMAGE_CAPTURE");
                intent.addCategory("android.intent.category.DEFAULT");
                File file = new File(Configure.PHOTO_METE + this.photoTempName);
                if (file.exists()) {
                    Log.d("johnson", "will delete file " + file.getPath());
                    file.delete();
                }
                intent.putExtra("output", UriUtils.getUri(this.mContext, intent, file));
                intent.putExtra("return-data", false);
                startActivityForResult(intent, 30);
                return;
            }
            this.photoTempName = UUID.randomUUID().toString();
            String str = Configure.PHOTO_METE + this.photoTempName;
            File file2 = new File(str);
            if (file2.exists()) {
                file2.delete();
            }
            Intent intent2 = new Intent(this, (Class<?>) SinglePhotoForM10Activity.class);
            intent2.putExtra(JSONDataFlag.JSON_FLAG_FILENAME, str);
            intent2.putExtra("requestCode", 30);
            startActivityForResult(intent2, 30);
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
                if (new File(Configure.PHOTO_METE + this.photoTempName).exists()) {
                    Intent intent2 = new Intent(this.mContext, (Class<?>) SingleCropImageActivity.class);
                    intent2.putExtra("path", Configure.PHOTO_METE + this.photoTempName);
                    intent2.putExtra("savePath", Configure.PHOTO_METE + this.photoTempName + "_crop");
                    startActivityForResult(intent2, 20);
                    return;
                }
                Toast.makeText(this.mContext, "未找到拍照后的照片", 1).show();
                return;
            }
            if (i == 20) {
                File file = new File(Configure.PHOTO_METE + this.photoTempName + "_crop");
                if (file.exists()) {
                    if (this.takePhotoInfo == null) {
                        Bitmap scaleBitmap = BitmapUtil.getScaleBitmap(file.getPath(), 800, Videoio.CAP_UNICAP);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("photo", (Object) Base64Utils.bitmapToBase64(scaleBitmap));
                        jSONObject.put("info", (Object) this.takePhotoInfo);
                        Log.d("johnson", "takePhoto object is " + jSONObject.toString());
                        callJs(this.assiCallbackName, jSONObject.toString(), "");
                        return;
                    }
                    Toast.makeText(this.mContext, "拍照的info为空", 1).show();
                    return;
                }
                Toast.makeText(this.mContext, "未找到CROP后的照片", 1).show();
                return;
            }
            if (i == 30) {
                if (new File(Configure.PHOTO_METE + this.photoTempName).exists()) {
                    Intent intent3 = new Intent(this.mContext, (Class<?>) SingleCropImageActivity.class);
                    intent3.putExtra("path", Configure.PHOTO_METE + this.photoTempName);
                    intent3.putExtra("savePath", Configure.PHOTO_METE + this.photoTempName + "_crop.jpg");
                    startActivityForResult(intent3, 40);
                    return;
                }
                Toast.makeText(this.mContext, "未找到拍照后的照片", 1).show();
                return;
            }
            if (i != 40) {
                if (i == 189) {
                    String stringExtra = intent.getStringExtra("path");
                    submitFile(this.assiCmd, this.assiMode, this.assiId, stringExtra, stringExtra.substring(stringExtra.lastIndexOf("/"), stringExtra.length()) + ".jpg", this.assiCallbackName);
                    return;
                }
                return;
            }
            File file2 = new File(Configure.PHOTO_METE + this.photoTempName + "_crop.jpg");
            if (file2.exists()) {
                submitFile(this.assiCmd, this.assiMode, this.assiId, file2.getPath(), this.photoTempName + "_crop.jpg", this.assiCallbackName);
            } else {
                Toast.makeText(this.mContext, "未找到CROP后的照片", 1).show();
            }
        }
    }

    public void openCameraOrChoosePicture(String str, String str2, String str3, String str4, String str5, String str6) {
        this.assiCmd = str2;
        this.assiMode = str3;
        this.assiCallbackName = str;
        this.assiId = str4;
        this.type = str6;
        this.takePhotoInfo = str5;
        if (str6.equals("takePhoto")) {
            callTakePicture();
        } else if (str6.equals("selectPhoto")) {
            startActivityForResult(new Intent(this, (Class<?>) PhotoGalleryActivity.class), 189);
        } else {
            MoHenApplication.moHenSelf.showToast("不支持的type值");
        }
    }

    private void submitFile(String str, String str2, String str3, String str4, String str5, String str6) {
        try {
            OkHttpClient okHttpClient = new OkHttpClient();
            MultipartBody multipartBodyBuild = new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("file", str5, RequestBody.create(new File(str4), MediaType.parse(MimeTypesTools.MIMETYPE_JPEG))).build();
            RequestParams requestParams = new RequestParams();
            requestParams.put("cmd", str);
            requestParams.put("mode", str2);
            requestParams.put("id", str3);
            requestParams.put("key", getMyInfo().getUserKey());
            String str7 = ImportantUrl.getActualAddressPreURL() + "?" + requestParams.toString();
            Log.d("johnson", "url is " + str7);
            Response responseExecute = okHttpClient.newCall(new Request.Builder().url(str7).post(multipartBodyBuild).build()).execute();
            if (responseExecute.isSuccessful()) {
                String strString = responseExecute.body().string();
                Log.d("johnson", "~~~~~submit result is " + strString);
                final JSONObject object = JSONObject.parseObject(strString);
                if (object.getInteger("result").intValue() == -1) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.ClassGroupActivity.7
                        @Override // java.lang.Runnable
                        public void run() {
                            Toast.makeText(ClassGroupActivity.this, object.getString("data"), 1).show();
                        }
                    });
                } else {
                    callJs(str6, str3, "");
                }
            } else {
                Toast.makeText(this, "上传失败：" + JSONObject.parseObject(responseExecute.body().string()).getString("data"), 0).show();
            }
        } catch (IOException e) {
            e.printStackTrace();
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
