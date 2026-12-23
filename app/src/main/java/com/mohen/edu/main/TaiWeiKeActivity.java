package com.mohen.edu.main;

import android.content.ContentValues;
import android.graphics.Bitmap;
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
import com.alibaba.fastjson.JSONObject;
import com.github.lzyzsd.jsbridge.BridgeUtil;
import com.itextpdf.text.pdf.PdfBoolean;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.action.ActionCFG;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.core.MicroVideoJsBridge;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.UserAction;
import com.mohen.edu.main.response.JSONDataFlag;
import com.mohen.edu.main.util.CFG;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.MD5Utils;
import com.mohen.edu.main.view.CustomWebView;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public class TaiWeiKeActivity extends BaseActivity {
    public static final String DEVID = "devID";
    public static final String KEY = "key";
    public static final int MSG_FAIL = 1;
    public static final int MSG_SUCCESS = 0;
    public static final String RD = "rd";
    public static final String TYPE = "type";
    private MicroVideoJsBridge mBridge;
    private DbManager mManager;
    private RelativeLayout rlLoadingProgress;
    private CustomWebView wvMyInfo;
    public String TAI_URL_TITLE_REAL = "https://wx.taifudao.com/micro-app";
    public String SELF_URL = "http://ti.mo-hen.com/cloudti/dist/";
    public String appKey = "medi*cal$goo!2d";
    private String url = "";
    public String SELF_TAI_URL = "http://192.168.60.50/home/ResCenter/index.html?key=7567428957008137852&devID=3&rd=609875#/";
    private boolean executeBack = false;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.TaiWeiKeActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                JSONObject jSONObject = (JSONObject) message.obj;
                String string = jSONObject.getString("token");
                TaiWeiKeActivity.this.callJs(jSONObject.getString("callback"), PdfBoolean.TRUE, string);
                return;
            }
            if (message.what == 1) {
                JSONObject jSONObject2 = (JSONObject) message.obj;
                String string2 = jSONObject2.getString("error");
                TaiWeiKeActivity.this.callJs(jSONObject2.getString("callback"), PdfBoolean.FALSE, string2);
            }
        }
    };

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_tai_layout);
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

    public void getTaiToken(final String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strStringToMD5 = MD5Utils.stringToMD5("vgcwkkkjoyrflyogiguzxrvdlpdzvuul" + jCurrentTimeMillis);
        Log.d("johnson", "md5 secret is " + strStringToMD5);
        new OkHttpClient.Builder().build().newCall(new Request.Builder().url("https://wx.taifudao.com/taiweikeapi/api/pass_control").post(new FormBody.Builder().add("clientId", "44785226").add("sign", strStringToMD5).add(LatexConstant._Multiplication, jCurrentTimeMillis + "").build()).build()).enqueue(new Callback() { // from class: com.mohen.edu.main.TaiWeiKeActivity.2
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                iOException.printStackTrace();
                Log.d("johnson", "okHttp exception is " + iOException.getMessage().toString());
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("callback", (Object) str);
                jSONObject.put("error", (Object) iOException.getMessage().toString());
                Message message = new Message();
                message.obj = jSONObject;
                message.what = 1;
                TaiWeiKeActivity.this.mHandler.sendMessage(message);
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                if (response.body() != null) {
                    String strString = response.body().string();
                    Log.d("johnson", "okHttp res is " + strString);
                    JSONObject object = JSONObject.parseObject(strString);
                    if (object.getInteger(CFG.OTHER.DownLoadByToken.PARAM1).intValue() == 1000) {
                        String string = object.getJSONObject("data").getString("token");
                        Message message = new Message();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("token", (Object) string);
                        jSONObject.put("callback", (Object) str);
                        message.obj = jSONObject;
                        message.what = 0;
                        TaiWeiKeActivity.this.mHandler.sendMessage(message);
                        return;
                    }
                    String string2 = object.getString(JSONDataFlag.JSON_FLAG_MESSAGE);
                    Log.d("johnson", "okHttp error code " + string2);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("callback", (Object) str);
                    jSONObject2.put("error", (Object) string2);
                    Message message2 = new Message();
                    message2.obj = jSONObject2;
                    message2.what = 1;
                    TaiWeiKeActivity.this.mHandler.sendMessage(message2);
                }
            }
        });
    }

    private void init() {
        this.wvMyInfo = (CustomWebView) findViewById(R.id.wvTaiLayout);
        this.rlLoadingProgress = (RelativeLayout) findViewById(R.id.rlLoadingProgress);
        initSelfUrl();
        this.url = ImportantUrl.getActualAddressPreURL().substring(0, ImportantUrl.getActualAddressPreURL().lastIndexOf("home")) + "home/taiweike/index.html?userId=" + (MoHenApplication.moHenSelf.getVPNServerDomin() + getMyInfo().getUserId());
        Log.d("johnson", "taiweike url is " + this.url);
        loadWebView(this.url);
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

    private void loadWebView(String str) {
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
        MicroVideoJsBridge microVideoJsBridge = new MicroVideoJsBridge(this);
        this.mBridge = microVideoJsBridge;
        this.wvMyInfo.addJavascriptInterface(microVideoJsBridge, "bridge");
        if (DevicesModel.getDeviceStyle() == 16) {
            this.wvMyInfo.setInitialScale(60);
        }
        Log.d("johnson", "url is " + str);
        this.wvMyInfo.loadUrl(str);
        this.wvMyInfo.clearCache(true);
        this.wvMyInfo.clearHistory();
        this.wvMyInfo.setWebChromeClient(new WebChromeClient() { // from class: com.mohen.edu.main.TaiWeiKeActivity.3
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                Log.d("johnson", "newProgress is " + i);
            }
        });
        this.wvMyInfo.setWebViewClient(new WebViewClient() { // from class: com.mohen.edu.main.TaiWeiKeActivity.4
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str2, String str3) {
                super.onReceivedError(webView, i, str2, str3);
                Log.d("johnson", "onReceive error");
                TaiWeiKeActivity.this.rlLoadingProgress.setVisibility(8);
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                super.onPageStarted(webView, str2, bitmap);
                Log.d("johnson", "onPageStarted " + str2);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str2) {
                super.onPageFinished(webView, str2);
                Log.d("johnson", "onPageFinished " + str2);
                TaiWeiKeActivity.this.rlLoadingProgress.setVisibility(8);
                if (TaiWeiKeActivity.this.executeBack && str2.endsWith(CommonWrongBookActivity.CHAT_URL_FOOTER)) {
                    TaiWeiKeActivity.this.finish();
                }
                if (str2.contains("channel")) {
                    TaiWeiKeActivity.this.finish();
                }
            }
        });
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        try {
            CustomWebView customWebView = this.wvMyInfo;
            if (customWebView != null) {
                customWebView.onResume();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        try {
            CustomWebView customWebView = this.wvMyInfo;
            if (customWebView != null) {
                customWebView.onPause();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void verify(String str, String str2) {
        callJs(str2, getMyInfo().getUserId().equals(str) ? PdfBoolean.TRUE : PdfBoolean.FALSE);
    }

    public void callJs(final String str, final String str2) {
        CustomWebView customWebView = this.wvMyInfo;
        if (customWebView != null) {
            customWebView.post(new Runnable() { // from class: com.mohen.edu.main.TaiWeiKeActivity.5
                @Override // java.lang.Runnable
                public void run() {
                    TaiWeiKeActivity.this.wvMyInfo.loadUrl(BridgeUtil.JAVASCRIPT_STR + str + "('" + str2 + "')");
                }
            });
        }
    }

    public void callJs(final String str, final String str2, final String str3) {
        CustomWebView customWebView = this.wvMyInfo;
        if (customWebView != null) {
            customWebView.post(new Runnable() { // from class: com.mohen.edu.main.TaiWeiKeActivity.6
                @Override // java.lang.Runnable
                public void run() {
                    TaiWeiKeActivity.this.wvMyInfo.loadUrl(BridgeUtil.JAVASCRIPT_STR + str + "('" + str2 + "','" + str3 + "')");
                }
            });
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        CustomWebView customWebView;
        if (i == 4 && (customWebView = this.wvMyInfo) != null && customWebView.canGoBack()) {
            this.executeBack = true;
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
        contentValues.put("name", ActionCFG.OtherType._NAME_TAI_WEIKE);
        contentValues.put("type", (Integer) 300);
        contentValues.put("kid", this.kid);
        contentValues.put("sid", this.sid);
        contentValues.put("cfg", jSONObject.toString());
        getContentResolver().insert(UserAction.CONTENT_URI, contentValues);
    }
}
