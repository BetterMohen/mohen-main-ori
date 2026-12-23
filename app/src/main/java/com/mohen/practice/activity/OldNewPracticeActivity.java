package com.mohen.practice.activity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.TranslateAnimation;
import android.view.inputmethod.InputMethodManager;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.alibaba.fastjson.JSONObject;
import com.github.lzyzsd.jsbridge.BridgeUtil;
import com.itextpdf.text.html.HtmlTags;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.ClassGroupActivity;
import com.mohen.edu.main.CommonWrongBookActivity;
import com.mohen.edu.main.response.JSONDataFlag;
import com.mohen.edu.main.util.UpgradeConfig;
import com.mohen.ink.InkInputMode;
import com.mohen.ink.InkView;
import com.mohen.practice.MoHenPractice;
import com.mohen.practice.MyApplication;
import com.mohen.practice.R;
import com.mohen.practice.cfg.Config;
import com.mohen.practice.cfg.NetJSBridge;
import com.mohen.practice.cfg.PracticeHelper;
import com.mohen.practice.cfg.RecordMediaHelper;
import com.mohen.practice.cfg.SuiTangHelper;
import com.mohen.practice.entity.CallJsEntity;
import com.mohen.practice.entity.Info;
import com.mohen.practice.entity.WebUnit;
import com.mohen.practice.layout.ViewGroupLayout;
import com.mohen.practice.recorder.MP3Recorder;
import com.mohen.practice.utils.Base64Utils;
import com.mohen.practice.utils.BitmapUtil;
import com.mohen.practice.utils.DownloadUtils;
import com.mohen.practice.utils.FileUtil;
import com.mohen.practice.utils.HomeWatcher;
import com.mohen.practice.utils.MyCaptureHelper;
import com.mohen.practice.utils.PracticePenUtils;
import com.mohen.practice.utils.UriUtils;
import com.mohen.practice.utils.ViewUtil;
import com.mohen.practice.view.CloseFingerWirte;
import com.mohen.practice.view.CommonDialog;
import com.mohen.practice.view.MyWebView;
import com.tianshaokai.jlatexmath.core.AjLatexMath;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import com.tianshaokai.mathkeyboard.widget.CommonTextView;
import java.io.File;
import java.io.IOException;
import org.mozilla.thirdparty.com.google.android.exoplayer2.DefaultRenderersFactory;

/* JADX INFO: loaded from: classes2.dex */
public class OldNewPracticeActivity extends BaseAppcompatActivity implements View.OnClickListener {
    public static final int DISSMISS_DIALOG_MSG = 0;
    public static final int MSG_CLEAR_PAINT = 2;
    public static final int MSG_DOWNLOAD_PDF_FAIL = 4;
    public static final int MSG_DOWNLOAD_PDF_PROGRESS = 6;
    public static final int MSG_DOWNLOAD_PDF_SUCCESS = 5;
    public static final int MSG_NO_APP = 3;
    public static final int SHOW_DIALOG_MSG = 1;
    public static final String TEST_URL = "http://192.168.60.141:8080";
    private Button btnSure;
    private Button btnTest;
    private CommonTextView cbEraser;
    private CloseFingerWirte closeFingerWrite;
    private InkView draftInkView;
    private EditText etKeyboardInput;
    private View handInputView;
    private InkView inkView;
    private ImageView ivBackground;
    private CommonDialog mCommonDialog;
    private IntentFilter mFilter;
    private HomeWatcher mHomeWatcher;
    private InkView mInkView;
    private NetJSBridge mJsBridge;
    private RecordMediaHelper mMediaHelper;
    private MP3Recorder mRecorder;
    private String practiceId;
    private String practiceInfo;
    private RelativeLayout rlChineseInputLayout;
    private RelativeLayout rlContentLayout;
    private RelativeLayout rlDraftEraser;
    private RelativeLayout rlDraftIcon;
    private RelativeLayout rlDraftLayout;
    private RelativeLayout rlDraftPen;
    private RelativeLayout rlHideDraftIcon;
    private RelativeLayout rlPenBig;
    private RelativeLayout rlPenMiddle;
    private RelativeLayout rlPenSmall;
    private RelativeLayout rlProgress;
    private RelativeLayout rlWebLyaout;
    private RelativeLayout rlWriteEraser;
    private RelativeLayout rlWritePen;
    private RelativeLayout rlWriteTools;
    private TextView tvDraftEraserText;
    private TextView tvDraftPenText;
    private TextView tvProgressHint;
    private TextView tvWriteEraserText;
    private TextView tvWritePenText;
    private String url;
    private ViewGroupLayout viewGroup;
    private MyWebView webview;
    private int type = 0;
    private boolean testType = false;
    private String answerSheetInfo = null;
    private String submitJson = null;
    private String picId = null;
    private String callbackName = null;
    private long screenCapTime = 0;
    private long clearInkTime = 0;
    private Handler mHandler = new Handler() { // from class: com.mohen.practice.activity.OldNewPracticeActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            if (msg.what == 2) {
                File file = new File(NetJSBridge.PATH_METE + ((String) msg.obj));
                if (file.exists()) {
                    file.delete();
                }
                if (OldNewPracticeActivity.this.inkView != null) {
                    Log.d("johnson", "thread is " + Thread.currentThread().getId());
                    OldNewPracticeActivity.this.inkView.clear();
                    return;
                }
                return;
            }
            if (msg.what == 0) {
                if (OldNewPracticeActivity.this.mCommonDialog != null) {
                    OldNewPracticeActivity.this.mCommonDialog.dismiss();
                    return;
                }
                return;
            }
            if (msg.what == 1) {
                Log.d("johnson", "show dialog msg");
                if (OldNewPracticeActivity.this.mCommonDialog == null || OldNewPracticeActivity.this.mCommonDialog.isShowing()) {
                    return;
                }
                OldNewPracticeActivity.this.mCommonDialog.show();
                return;
            }
            if (msg.what == 3) {
                Toast.makeText(OldNewPracticeActivity.this, "没有对应应用打开文件，请先安装wps软件", 0).show();
                return;
            }
            if (msg.what == 4) {
                OldNewPracticeActivity.this.rlProgress.setVisibility(8);
                Toast.makeText(OldNewPracticeActivity.this, "下载PDF文件失败：" + ((String) msg.obj), 0).show();
            } else if (msg.what == 5) {
                OldNewPracticeActivity.this.rlProgress.setVisibility(8);
            } else if (msg.what == 6) {
                int iIntValue = ((Integer) msg.obj).intValue();
                Log.d("johnson", "download progress is " + iIntValue);
                OldNewPracticeActivity.this.rlProgress.setVisibility(0);
                OldNewPracticeActivity.this.tvProgressHint.setText("正在下载pdf文件：" + iIntValue + "%, 请稍等...");
            }
        }
    };
    private BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.mohen.practice.activity.OldNewPracticeActivity.15
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equalsIgnoreCase("force commit answer to teacher")) {
                String stringExtra = intent.getStringExtra("id");
                Log.d("johnson", "receive broadcast id is " + stringExtra + ", practice id is " + OldNewPracticeActivity.this.getPracticeId());
                OldNewPracticeActivity.this.commit(stringExtra);
            }
        }
    };
    private long backTime = 0;

    @Override // com.mohen.practice.activity.BaseAppcompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_old_new_practice);
        Log.d("johnson", "OldNewPracticeActivity onCreate");
        MoHenPractice.recordPracticeActivity(this);
        initView();
        init(getIntent());
    }

    private void initView() {
        Button button = (Button) findViewById(R.id.btnTest);
        this.btnTest = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.practice.activity.OldNewPracticeActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
        this.rlWebLyaout = (RelativeLayout) findViewById(R.id.rlWebLayout);
        this.rlContentLayout = (RelativeLayout) findViewById(R.id.rlContentLayout);
        this.rlWriteTools = (RelativeLayout) findViewById(R.id.rlWriteTools);
        this.viewGroup = (ViewGroupLayout) findViewById(R.id.viewGroup);
        this.ivBackground = (ImageView) findViewById(R.id.ivBackground);
        InkView inkView = (InkView) findViewById(R.id.inkView);
        this.inkView = inkView;
        inkView.postDelayed(new Runnable() { // from class: com.mohen.practice.activity.OldNewPracticeActivity.3
            @Override // java.lang.Runnable
            public void run() {
                Log.d("johnson", "init inkView width = " + OldNewPracticeActivity.this.inkView.getWidth() + ", height = " + OldNewPracticeActivity.this.inkView.getHeight());
            }
        }, 500L);
        this.closeFingerWrite = (CloseFingerWirte) findViewById(R.id.closeFingerWrite);
        this.rlPenSmall = (RelativeLayout) findViewById(R.id.rlPenSmall);
        this.rlPenMiddle = (RelativeLayout) findViewById(R.id.rlPenMiddle);
        this.rlPenBig = (RelativeLayout) findViewById(R.id.rlPenBig);
        this.rlPenSmall.setOnClickListener(new MyClickListener());
        this.rlPenMiddle.setOnClickListener(new MyClickListener());
        this.rlPenBig.setOnClickListener(new MyClickListener());
        this.rlPenMiddle.setVisibility(8);
        this.rlPenBig.setVisibility(8);
        CommonTextView commonTextView = (CommonTextView) findViewById(R.id.cbEraser);
        this.cbEraser = commonTextView;
        commonTextView.setOnClickListener(new MyClickListener());
        this.webview = (MyWebView) findViewById(R.id.webview);
        this.rlProgress = (RelativeLayout) findViewById(R.id.rlLoadingProgress);
        this.tvProgressHint = (TextView) findViewById(R.id.tvProgressHint);
        if (MyApplication.getDeviceStyle() == 0) {
            this.webview.setLayerType(1, null);
        }
        this.rlChineseInputLayout = (RelativeLayout) findViewById(R.id.rlChineseInputLayout);
        Button button2 = (Button) findViewById(R.id.btnSure);
        this.btnSure = button2;
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.practice.activity.OldNewPracticeActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (OldNewPracticeActivity.this.btnSure.getText().toString().equals(OldNewPracticeActivity.this.getString(R.string.keyboard_input_sure))) {
                    try {
                        OldNewPracticeActivity.this.rlChineseInputLayout.setVisibility(8);
                        ((InputMethodManager) OldNewPracticeActivity.this.getSystemService("input_method")).hideSoftInputFromWindow(OldNewPracticeActivity.this.getWindow().getDecorView().getWindowToken(), 0);
                        JSONObject object = JSONObject.parseObject(OldNewPracticeActivity.this.mJsBridge.getJson());
                        String string = object.getJSONObject("info").getString("md5");
                        BitmapUtil.saveBitmap(new File(PracticeHelper.PRACTICE_METE + string).getPath(), BitmapUtil.textToBitmap(OldNewPracticeActivity.this.etKeyboardInput.getText().toString(), 32.0f));
                        object.getJSONObject("info").put("SubType", (Object) 4);
                        object.getJSONObject("info").put("newType", (Object) 2);
                        FileUtil.saveByteToFile(OldNewPracticeActivity.this.etKeyboardInput.getText().toString().getBytes(), NetJSBridge.PATH_METE + string + ".key");
                        OldNewPracticeActivity.this.callJs(object.getString("callback"), NetJSBridge.getWebJsonString(new WebUnit(1, 0, object, null)), "");
                        return;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                }
                if (OldNewPracticeActivity.this.btnSure.getText().toString().equals(OldNewPracticeActivity.this.getString(R.string.keyboard_input_cancel))) {
                    OldNewPracticeActivity.this.rlChineseInputLayout.setVisibility(8);
                    ((InputMethodManager) OldNewPracticeActivity.this.getSystemService("input_method")).hideSoftInputFromWindow(OldNewPracticeActivity.this.getWindow().getDecorView().getWindowToken(), 0);
                }
            }
        });
        EditText editText = (EditText) findViewById(R.id.etKeyboardInput);
        this.etKeyboardInput = editText;
        editText.setText("");
        this.etKeyboardInput.addTextChangedListener(new MyTextWatcher(this.etKeyboardInput));
        CommonDialog commonDialog = new CommonDialog(this, 0);
        this.mCommonDialog = commonDialog;
        commonDialog.setPositive("确定").setNegtive("取消").setTitle("提示").setMessage("确定要提交吗?").setOnClickBottomListener(new CommonDialog.OnClickBottomListener() { // from class: com.mohen.practice.activity.OldNewPracticeActivity.5
            @Override // com.mohen.practice.view.CommonDialog.OnClickBottomListener
            public void onPositiveClick() {
                try {
                    Log.d("johnson", "click ok to submit " + OldNewPracticeActivity.this.submitJson);
                    if (OldNewPracticeActivity.this.submitJson != null) {
                        JSONObject object = JSONObject.parseObject(OldNewPracticeActivity.this.submitJson);
                        String string = object.getString("callback");
                        Log.d("johnson", "callbackname is " + string);
                        object.getJSONObject("info").put("result", (Object) true);
                        OldNewPracticeActivity.this.callJs(string, NetJSBridge.getWebJsonString(new WebUnit(1, 0, object, null)), "");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                OldNewPracticeActivity.this.mHandler.sendEmptyMessage(0);
            }

            @Override // com.mohen.practice.view.CommonDialog.OnClickBottomListener
            public void onNegtiveClick() {
                try {
                    JSONObject object = JSONObject.parseObject(OldNewPracticeActivity.this.submitJson);
                    object.getJSONObject("info").put("result", (Object) false);
                    OldNewPracticeActivity.this.callJs(object.getString("callback"), NetJSBridge.getWebJsonString(new WebUnit(1, 0, object, null)), "");
                } catch (Exception e) {
                    e.printStackTrace();
                }
                OldNewPracticeActivity.this.mHandler.sendEmptyMessage(0);
            }
        });
        this.rlDraftLayout = (RelativeLayout) findViewById(R.id.rlDraftLayout);
        this.rlDraftIcon = (RelativeLayout) findViewById(R.id.rlDraftIcon);
        this.rlHideDraftIcon = (RelativeLayout) findViewById(R.id.rlHideDraftIcon);
        this.rlDraftIcon.setOnClickListener(this);
        this.rlHideDraftIcon.setOnClickListener(this);
        InkView inkView2 = (InkView) findViewById(R.id.draftInkView);
        this.draftInkView = inkView2;
        inkView2.setUserId(MyApplication.getUserId());
        this.draftInkView.setStrokeColor(-16777216);
        this.draftInkView.setStrokeWidth(4.0f);
        if (MyApplication.getDeviceStyle() == 47 || MyApplication.getDeviceStyle() == 32) {
            this.draftInkView.setStrokeWidth(20.0f);
        }
        this.rlDraftPen = (RelativeLayout) findViewById(R.id.rlDraftPen);
        this.tvDraftPenText = (TextView) findViewById(R.id.tvDraftPenText);
        this.rlDraftEraser = (RelativeLayout) findViewById(R.id.rlDraftEraser);
        this.tvDraftEraserText = (TextView) findViewById(R.id.tvDraftEraserText);
    }

    public void draftShowAnimation() {
        TranslateAnimation translateAnimation = new TranslateAnimation(-1720.0f, 0.0f, 0.0f, 0.0f);
        translateAnimation.setDuration(200L);
        translateAnimation.setRepeatCount(0);
        translateAnimation.setRepeatMode(-1);
        this.rlDraftLayout.startAnimation(translateAnimation);
        InkInputMode mode = InkView.getMode();
        Log.d("johnson", "show draft current mode is " + mode);
        if (mode == InkInputMode.INKING) {
            this.rlDraftPen.setBackgroundResource(R.drawable.common_background_select);
            this.tvDraftPenText.setTextColor(-1);
            this.rlDraftEraser.setBackgroundResource(R.drawable.common_background_normal);
            this.tvDraftEraserText.setTextColor(getResources().getColor(R.color.green));
            return;
        }
        this.rlDraftPen.setBackgroundResource(R.drawable.common_background_normal);
        this.tvDraftPenText.setTextColor(getResources().getColor(R.color.green));
        this.rlDraftEraser.setBackgroundResource(R.drawable.common_background_select);
        this.tvDraftEraserText.setTextColor(-1);
    }

    public void draftHideAnimation() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, -1720.0f, 0.0f, 0.0f);
        translateAnimation.setDuration(200L);
        translateAnimation.setRepeatCount(0);
        translateAnimation.setRepeatMode(-1);
        this.rlDraftLayout.startAnimation(translateAnimation);
    }

    public void showDialog(String json) {
        Log.d("johnson", "showDialog~");
        this.submitJson = json;
        String string = JSONObject.parseObject(json).getJSONObject("info").getString("contentStr");
        if (this.mCommonDialog != null) {
            if (string == null || string.equalsIgnoreCase("")) {
                this.mCommonDialog.setMessage("是否要进行提交?");
            } else {
                this.mCommonDialog.setMessage(string);
            }
        }
        this.mHandler.sendEmptyMessage(1);
    }

    @Override // com.mohen.practice.activity.BaseAppcompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        registerReceiver(this.mReceiver, this.mFilter);
        registerHomeListener();
        InkView.setMode(InkInputMode.INKING);
    }

    @Override // com.mohen.practice.activity.BaseAppcompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        try {
            unregisterReceiver(this.mReceiver);
            RelativeLayout relativeLayout = this.rlChineseInputLayout;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            MoHenPractice.me().onPause();
            View view = this.handInputView;
            if (view != null) {
                MyApplication.removeViewFromScreen(view);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        super.onPause();
    }

    private void registerHomeListener() {
        HomeWatcher homeWatcher = new HomeWatcher(this);
        this.mHomeWatcher = homeWatcher;
        homeWatcher.setOnHomePressedListener(new HomeWatcher.OnHomePressedListener() { // from class: com.mohen.practice.activity.OldNewPracticeActivity.6
            @Override // com.mohen.practice.utils.HomeWatcher.OnHomePressedListener
            public void onHomePressed() {
                boolean booleanValue;
                JSONObject object;
                Log.d("johnson", "home点击");
                try {
                    OldNewPracticeActivity.this.removeViewFromScreen();
                    if (OldNewPracticeActivity.this.answerSheetInfo != null) {
                        object = JSONObject.parseObject(OldNewPracticeActivity.this.answerSheetInfo);
                        booleanValue = object.getJSONObject("info").getBooleanValue("isShowAnswerSheet");
                    } else {
                        booleanValue = false;
                        object = null;
                    }
                    if (!booleanValue) {
                        if (OldNewPracticeActivity.this.webview != null) {
                            OldNewPracticeActivity.this.callJs(NetJSBridge.COMMIT_CALLBACK_WORDS, NetJSBridge.getWebJsonString(new WebUnit(1, 0, "", null)), "");
                        }
                        if (OldNewPracticeActivity.this.rlContentLayout == null || OldNewPracticeActivity.this.rlWriteTools == null) {
                            return;
                        }
                        OldNewPracticeActivity.this.rlContentLayout.setVisibility(8);
                        OldNewPracticeActivity.this.rlWriteTools.setVisibility(8);
                        return;
                    }
                    OldNewPracticeActivity.this.callJs(object.getString("callback"), NetJSBridge.getWebJsonString(new WebUnit(1, 0, object, null)), "");
                    OldNewPracticeActivity.this.setAnswerSheetInfo(null);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.mohen.practice.utils.HomeWatcher.OnHomePressedListener
            public void onHomeLongPressed() {
                Log.d("johnson", "home长按");
            }
        });
        this.mHomeWatcher.startWatch();
    }

    private void unregisterHomeListener() {
        HomeWatcher homeWatcher = this.mHomeWatcher;
        if (homeWatcher != null) {
            homeWatcher.stopWatch();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Log.d("johnson", "onNewIntent~");
        if (this.webview != null) {
            callJs(NetJSBridge.COMMIT_CALLBACK_WORDS, NetJSBridge.getWebJsonString(new WebUnit(1, 0, "", null)), "");
        }
        init(intent);
    }

    private void init(Intent intent) {
        OldNewPracticeActivity oldNewPracticeActivity;
        String debugUrl;
        String debugUrl2;
        String debugUrl3;
        String debugUrl4;
        this.mMediaHelper = RecordMediaHelper.getInstance();
        IntentFilter intentFilter = new IntentFilter();
        this.mFilter = intentFilter;
        intentFilter.addAction("force commit answer to teacher");
        this.type = intent.getIntExtra("type", 0);
        this.testType = intent.getBooleanExtra(MoHenPractice.KEY_TEST_TYPE, false);
        Log.d("johnson", "init TYPE is " + this.type);
        this.rlWebLyaout.setVisibility(0);
        int i = this.type;
        if (i == 0) {
            if (Config.debug) {
                debugUrl4 = MyApplication.getDebugUrl();
            } else {
                debugUrl4 = MyApplication.getBaseUrl().substring(0, MyApplication.getBaseUrl().lastIndexOf("/")) + "/exam/index.html";
            }
            RequestParams requestParams = new RequestParams();
            requestParams.add("key", MyApplication.getUserKey());
            requestParams.add("openType", LatexConstant.Num_2);
            requestParams.add("flag", LatexConstant.Num_2);
            if (this.testType) {
                this.url = debugUrl4 + "?" + requestParams.toString() + "#/work?tag=小测";
            } else {
                this.url = debugUrl4 + "?" + requestParams.toString() + "#/work?tag=周测";
            }
        } else {
            if (i == 1) {
                if (Config.debug) {
                    debugUrl3 = MyApplication.getDebugUrl();
                } else {
                    debugUrl3 = MyApplication.getBaseUrl().substring(0, MyApplication.getBaseUrl().lastIndexOf("/")) + "/exam/index.html";
                }
                Log.d("johnson", "suitang header is " + debugUrl3);
                RequestParams requestParams2 = new RequestParams();
                requestParams2.add("key", MyApplication.getUserKey());
                requestParams2.add("openType", LatexConstant.Num_2);
                requestParams2.add("docType", LatexConstant.Num_4);
                requestParams2.add("flag", LatexConstant.Num_0);
                this.url = debugUrl3 + "?" + requestParams2.toString() + CommonWrongBookActivity.CHAT_URL_FOOTER;
            } else if (i == 2) {
                if (Config.debug) {
                    debugUrl2 = MyApplication.getDebugUrl();
                } else {
                    debugUrl2 = MyApplication.getBaseUrl().substring(0, MyApplication.getBaseUrl().lastIndexOf("/")) + "/exam/index.html";
                }
                String stringExtra = intent.getStringExtra("id");
                Log.d("johnson", "init id is " + stringExtra);
                RequestParams requestParams3 = new RequestParams();
                requestParams3.add("key", MyApplication.getUserKey());
                requestParams3.add("examID", stringExtra);
                requestParams3.add("openType", LatexConstant.Num_2);
                requestParams3.add("docType", LatexConstant.Num_4);
                requestParams3.add("uid", MyApplication.getUserId());
                this.url = debugUrl2 + "?" + requestParams3.toString() + "#/exam";
                oldNewPracticeActivity = this;
            } else if (i == 3) {
                if (Config.debug) {
                    debugUrl = MyApplication.getDebugUrl();
                } else {
                    debugUrl = MyApplication.getBaseUrl().substring(0, MyApplication.getBaseUrl().lastIndexOf("/")) + "/exam/index.html";
                }
                String stringExtra2 = intent.getStringExtra("id");
                Log.d("johnson", "init id is " + stringExtra2);
                RequestParams requestParams4 = new RequestParams();
                requestParams4.add("key", MyApplication.getUserKey());
                requestParams4.add("examID", stringExtra2);
                requestParams4.add("openType", LatexConstant.Num_2);
                requestParams4.add("docType", LatexConstant.Num_4);
                requestParams4.add("uid", MyApplication.getUserId());
                String str = debugUrl + "?" + requestParams4.toString() + "#/correct";
                oldNewPracticeActivity = this;
                oldNewPracticeActivity.url = str;
            } else {
                oldNewPracticeActivity = this;
            }
            oldNewPracticeActivity.loadWebView(oldNewPracticeActivity.url);
        }
        oldNewPracticeActivity = this;
        oldNewPracticeActivity.loadWebView(oldNewPracticeActivity.url);
    }

    private void loadWebView(String url) {
        Log.d("johnson", "will load web url is " + url);
        WebSettings settings = this.webview.getSettings();
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptEnabled(true);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        if (Build.VERSION.SDK_INT >= 19) {
            MyWebView.setWebContentsDebuggingEnabled(true);
        }
        this.webview.setInitialScale(100);
        this.webview.setLayerType(2, null);
        this.webview.loadUrl(url);
        this.webview.clearCache(true);
        this.webview.clearHistory();
        this.webview.setWebChromeClient(new WebChromeClient() { // from class: com.mohen.practice.activity.OldNewPracticeActivity.7
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView view, int newProgress) {
                super.onProgressChanged(view, newProgress);
                Log.d("johnson", "newProgress is " + newProgress);
                if (newProgress == 100) {
                    OldNewPracticeActivity.this.rlProgress.setVisibility(8);
                } else {
                    OldNewPracticeActivity.this.tvProgressHint.setText(OldNewPracticeActivity.this.getString(R.string.load_progress, new Object[]{newProgress + "%"}));
                }
            }
        });
        NetJSBridge netJSBridge = new NetJSBridge(this, this, this.webview);
        this.mJsBridge = netJSBridge;
        this.webview.addJavascriptInterface(netJSBridge, "bridge");
        this.webview.setWebViewClient(new WebViewClient() { // from class: com.mohen.practice.activity.OldNewPracticeActivity.8
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                super.onReceivedError(view, errorCode, description, failingUrl);
                Log.d("johnson", "onReceive error, errorCode is " + errorCode + ", description is " + description + ", failingUrl is " + failingUrl);
                OldNewPracticeActivity.this.rlProgress.setVisibility(8);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
                super.onReceivedSslError(view, handler, error);
                if (Build.VERSION.SDK_INT >= 21) {
                    OldNewPracticeActivity.this.webview.getSettings().setMixedContentMode(0);
                }
                handler.proceed();
                Log.d("johnson", "onReceivedSslError " + error.toString());
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView view, String url2, Bitmap favicon) {
                super.onPageStarted(view, url2, favicon);
                Log.d("johnson", "onPageStarted");
                OldNewPracticeActivity.this.rlProgress.setVisibility(0);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url2) {
                super.onPageFinished(view, url2);
                Log.d("johnson", "onPageFinished");
                OldNewPracticeActivity.this.rlProgress.setVisibility(8);
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
                if (request.getUrl().toString().contains("simsunb")) {
                    try {
                        return new WebResourceResponse("application/octet-stream", "UTF-8", AjLatexMath.getContext().getAssets().open("fonts/simsunb.ttf"));
                    } catch (IOException e) {
                        e.printStackTrace();
                        Log.d("johnson", "return ttf exception");
                    }
                }
                return super.shouldInterceptRequest(view, request);
            }
        });
    }

    public void callJs(final String callbackName, final String param1, final String param2) {
        Log.d("johnson", "OldNewPracticeActivity callJs " + callbackName);
        MyWebView myWebView = this.webview;
        if (myWebView != null) {
            myWebView.post(new Runnable() { // from class: com.mohen.practice.activity.OldNewPracticeActivity.9
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Log.d("johnson", "webview will load url~");
                        String str = BridgeUtil.JAVASCRIPT_STR + callbackName + "('" + param1 + "','" + param2 + "')";
                        FileUtil.saveByteToFile(str.getBytes(), "/sdcard/mohen/data.txt");
                        OldNewPracticeActivity.this.webview.loadUrl(str);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    @Override // com.mohen.practice.activity.BaseAppcompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        NetJSBridge netJSBridge;
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 10001) {
            if (grantResults[0] == -1 && grantResults[1] == -1) {
                Toast.makeText(this, "用户未授权", 0).show();
                return;
            }
            if (grantResults[0] == 0 && grantResults[1] == -1) {
                Toast.makeText(this, "用户未授予读写存在空间权限", 0).show();
                return;
            }
            if (grantResults[0] == -1 && grantResults[1] == 0) {
                Toast.makeText(this, "用户未授予拍照权限", 0).show();
            } else if (grantResults[0] == 0 && grantResults[1] == 0 && (netJSBridge = this.mJsBridge) != null) {
                netJSBridge.callTakePicture();
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Log.d("johnson", "onActivityResult requestcode = " + requestCode + ",resultCode = " + resultCode);
        if (resultCode != -1) {
            if (requestCode == 109) {
                Log.d("johnson", "cancel draw pic");
                return;
            }
            return;
        }
        if (requestCode == 1) {
            try {
                String string = JSONObject.parseObject(this.mJsBridge.getJson()).getJSONObject("info").getString("md5");
                Intent intent = new Intent(this, (Class<?>) SingleCropImageActivity.class);
                intent.putExtra("path", NetJSBridge.PATH_METE + string + "_temp");
                intent.putExtra("savePath", NetJSBridge.PATH_METE + string);
                startActivityForResult(intent, 101);
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        if (requestCode == 2) {
            try {
                String string2 = JSONObject.parseObject(this.mJsBridge.getJson()).getJSONObject("info").getString("md5");
                Intent intent2 = new Intent(this, (Class<?>) SingleCropImageActivity.class);
                intent2.putExtra("path", NetJSBridge.PATH_METE + string2);
                intent2.putExtra("savePath", NetJSBridge.PATH_METE + string2);
                startActivityForResult(intent2, 101);
                return;
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        if (requestCode == 101) {
            try {
                JSONObject object = JSONObject.parseObject(this.mJsBridge.getJson());
                object.getJSONObject("info").put("SubType", (Object) 4);
                object.getJSONObject("info").put("newType", (Object) 3);
                callJs(object.getString("callback"), NetJSBridge.getWebJsonString(new WebUnit(1, 0, object, null)), "");
                NetJSBridge netJSBridge = this.mJsBridge;
                if (netJSBridge != null) {
                    netJSBridge.dismissKeyboard(true);
                    return;
                }
                return;
            } catch (Exception e3) {
                e3.printStackTrace();
                return;
            }
        }
        if (requestCode == 102) {
            File file = new File(PracticeHelper.PRACTICE_METE + this.picId + "_crop");
            if (file.exists()) {
                callJs(this.callbackName, this.picId, Base64Utils.bitmapToBase64(BitmapFactory.decodeFile(file.getPath())));
                return;
            } else {
                Toast.makeText(this, "未找到CROP后的照片", 1).show();
                return;
            }
        }
        if (requestCode == 109) {
            Log.d("johnosn", "has finish draw pic");
            JSONObject object2 = JSONObject.parseObject(this.mJsBridge.getJson());
            String string3 = object2.getJSONObject("info").getString("md5");
            object2.getJSONObject("info").put("SubType", (Object) 4);
            object2.getJSONObject("info").put("newType", (Object) 4);
            object2.getJSONObject("info").put("locus", (Object) Base64Utils.imageToBase64(MyCaptureHelper.getInkFilePath(string3)));
            object2.getJSONObject("info").put("crop", (Object) Base64Utils.imageToBase64(MyCaptureHelper.getCaptureCropFilePath(string3)));
            callJs(object2.getString("callback"), NetJSBridge.getWebJsonString(new WebUnit(1, 0, object2, null)), "");
            return;
        }
        if (requestCode == 3) {
            if (new File(PracticeHelper.PRACTICE_METE + this.picId).exists()) {
                Intent intent3 = new Intent(this, (Class<?>) SingleCropImageActivity.class);
                intent3.putExtra("path", PracticeHelper.PRACTICE_METE + this.picId);
                intent3.putExtra("savePath", PracticeHelper.PRACTICE_METE + this.picId + "_crop");
                startActivityForResult(intent3, 102);
                return;
            }
            Toast.makeText(this, "未找到拍照后的照片", 1).show();
        }
    }

    private class MyClickListener implements View.OnClickListener {
        private MyClickListener() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.getId() == R.id.rlPenSmall) {
                InkView.setMode(InkInputMode.INKING);
                PracticePenUtils.setPenStrokeSize(OldNewPracticeActivity.this.inkView);
                OldNewPracticeActivity.this.rlPenSmall.setBackgroundResource(R.drawable.keyboard_choice_background_sel);
                OldNewPracticeActivity.this.rlPenMiddle.setBackgroundResource(R.drawable.keyboard_choice_other_background_nor);
                OldNewPracticeActivity.this.rlPenBig.setBackgroundResource(R.drawable.keyboard_choice_other_background_nor);
                OldNewPracticeActivity.this.cbEraser.setBackgroundResource(R.drawable.keyboard_choice_other_background_nor);
                return;
            }
            if (view.getId() == R.id.rlPenMiddle) {
                InkView.setMode(InkInputMode.INKING);
                PracticePenUtils.setPenStrokeSizeMiddle(OldNewPracticeActivity.this.inkView);
                OldNewPracticeActivity.this.rlPenSmall.setBackgroundResource(R.drawable.keyboard_choice_other_background_nor);
                OldNewPracticeActivity.this.rlPenMiddle.setBackgroundResource(R.drawable.keyboard_choice_background_sel);
                OldNewPracticeActivity.this.rlPenBig.setBackgroundResource(R.drawable.keyboard_choice_other_background_nor);
                OldNewPracticeActivity.this.cbEraser.setBackgroundResource(R.drawable.keyboard_choice_other_background_nor);
                return;
            }
            if (view.getId() == R.id.rlPenBig) {
                InkView.setMode(InkInputMode.INKING);
                PracticePenUtils.setPenStrokeSizeBig(OldNewPracticeActivity.this.inkView);
                OldNewPracticeActivity.this.rlPenSmall.setBackgroundResource(R.drawable.keyboard_choice_other_background_nor);
                OldNewPracticeActivity.this.rlPenMiddle.setBackgroundResource(R.drawable.keyboard_choice_other_background_nor);
                OldNewPracticeActivity.this.rlPenBig.setBackgroundResource(R.drawable.keyboard_choice_background_sel);
                OldNewPracticeActivity.this.cbEraser.setBackgroundResource(R.drawable.keyboard_choice_other_background_nor);
                return;
            }
            if (view.getId() == R.id.cbEraser) {
                InkView.setMode(InkInputMode.ERASING);
                OldNewPracticeActivity.this.rlPenSmall.setBackgroundResource(R.drawable.keyboard_choice_other_background_nor);
                OldNewPracticeActivity.this.rlPenMiddle.setBackgroundResource(R.drawable.keyboard_choice_other_background_nor);
                OldNewPracticeActivity.this.rlPenBig.setBackgroundResource(R.drawable.keyboard_choice_other_background_nor);
                OldNewPracticeActivity.this.cbEraser.setBackgroundResource(R.drawable.keyboard_choice_background_sel);
            }
        }
    }

    public void setWriteProperties(int inkMode) {
        if (inkMode == -1) {
            InkView.setMode(InkInputMode.ERASING);
            return;
        }
        if (inkMode == 1) {
            InkView.setMode(InkInputMode.INKING);
            PracticePenUtils.setPenStrokeSize(this.inkView);
        } else if (inkMode == 2) {
            InkView.setMode(InkInputMode.INKING);
            PracticePenUtils.setPenStrokeSizeMiddle(this.inkView);
        } else if (inkMode == 3) {
            InkView.setMode(InkInputMode.INKING);
            PracticePenUtils.setPenStrokeSizeBig(this.inkView);
        } else {
            InkView.setMode(InkInputMode.INKING);
        }
    }

    public void showPenSettings() {
        MoHenPractice.me().showPenSettings(this.webview, this.inkView);
    }

    public void clearPaint(String json) {
        String string = JSONObject.parseObject(json).getJSONObject("info").getString("file");
        Message message = new Message();
        message.what = 2;
        message.obj = string;
        this.mHandler.sendMessage(message);
    }

    public void showSystemInput(final String data) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.practice.activity.OldNewPracticeActivity.10
            @Override // java.lang.Runnable
            public void run() {
                OldNewPracticeActivity.this.etKeyboardInput.setText(data);
                OldNewPracticeActivity.this.etKeyboardInput.setSelection(data.length());
                if (data.length() != 0 && OldNewPracticeActivity.this.btnSure != null) {
                    OldNewPracticeActivity.this.btnSure.setText(OldNewPracticeActivity.this.getString(R.string.keyboard_input_cancel));
                }
                OldNewPracticeActivity.this.etKeyboardInput.requestFocus();
                OldNewPracticeActivity.this.rlChineseInputLayout.setVisibility(0);
                ((InputMethodManager) OldNewPracticeActivity.this.getSystemService("input_method")).toggleSoftInput(0, 2);
            }
        });
    }

    public void showScreenCap(final String json) {
        if (System.currentTimeMillis() - this.screenCapTime < 1000) {
            return;
        }
        this.screenCapTime = System.currentTimeMillis();
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.practice.activity.OldNewPracticeActivity.11
            @Override // java.lang.Runnable
            public void run() {
                final String string = JSONObject.parseObject(json).getJSONObject("info").getString("md5");
                MyCaptureHelper.getInstance(OldNewPracticeActivity.this).getWebViewBitmap(OldNewPracticeActivity.this.webview, new MyCaptureHelper.WebViewBitmapCallback() { // from class: com.mohen.practice.activity.OldNewPracticeActivity.11.1
                    @Override // com.mohen.practice.utils.MyCaptureHelper.WebViewBitmapCallback
                    public void getWebViewBitmap(Bitmap bitmap) {
                        BitmapUtil.saveBitmap(MyCaptureHelper.getCaptureFilePath(string), bitmap);
                        Intent intent = new Intent(OldNewPracticeActivity.this, (Class<?>) DrawPicActivity.class);
                        intent.putExtra(MyCaptureHelper.KEY_USER_ID, MyApplication.getUserId());
                        intent.putExtra(MyCaptureHelper.KEY_MD5, string);
                        intent.putExtra("isNew", true);
                        OldNewPracticeActivity.this.startActivityForResult(intent, 109);
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void commit(String id) {
        try {
            CommonDialog commonDialog = this.mCommonDialog;
            if (commonDialog != null && commonDialog.isShowing()) {
                this.mHandler.sendEmptyMessage(0);
            }
            CallJsEntity callJsEntity = new CallJsEntity();
            callJsEntity.setCallback("handleToWeb_commit");
            callJsEntity.setCmd("");
            callJsEntity.setMode("");
            callJsEntity.setComment("");
            callJsEntity.setCallbackCfg("");
            callJsEntity.setCallbackID("");
            Info info = new Info();
            info.setId(id);
            callJsEntity.setInfo(info);
            callJs("handleToWeb_commit", NetJSBridge.getWebJsonString(new WebUnit(1, 0, JSONObject.toJSON(callJsEntity), null)), "");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void receiveSuitangTrailData(final String practiceInfo) {
        Log.d("johnson", "OldNewPracticeActivity receive practiceInfo");
        setPracticeInfo(practiceInfo);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.practice.activity.OldNewPracticeActivity.12
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject object = JSONObject.parseObject(practiceInfo);
                    if (!object.getJSONObject("info").getBooleanValue(ClassGroupActivity.KEY_SHOW)) {
                        if (OldNewPracticeActivity.this.rlContentLayout == null || OldNewPracticeActivity.this.rlWriteTools == null) {
                            return;
                        }
                        OldNewPracticeActivity.this.rlContentLayout.setVisibility(8);
                        OldNewPracticeActivity.this.rlWriteTools.setVisibility(8);
                        return;
                    }
                    String string = object.getJSONObject("info").getString("url");
                    String string2 = object.getJSONObject("info").getString("tid");
                    final String string3 = object.getJSONObject("info").getString("file");
                    final int iIntValue = object.getJSONObject("info").getInteger(HtmlTags.WIDTH).intValue();
                    final int iIntValue2 = object.getJSONObject("info").getInteger(HtmlTags.HEIGHT).intValue();
                    Log.d("johnson", "width = " + iIntValue + ", height = " + iIntValue2);
                    final int iIntValue3 = object.getJSONObject("info").getInteger("top").intValue();
                    final int iIntValue4 = object.getJSONObject("info").getInteger("left").intValue();
                    OldNewPracticeActivity.this.setPracticeId(string2);
                    new DownloadUtils().myDownload(string, SuiTangHelper.getPracticeBitmapPath(string2, MyApplication.getUserId()), object.getJSONObject("info").getJSONObject("examInfo").getString("md5"), new DownloadUtils.DownloadCallback() { // from class: com.mohen.practice.activity.OldNewPracticeActivity.12.1
                        @Override // com.mohen.practice.utils.DownloadUtils.DownloadCallback
                        public void downloadProgress(int progress) {
                        }

                        @Override // com.mohen.practice.utils.DownloadUtils.DownloadCallback
                        public void downloadFail(String error) {
                            Log.d("johnson", "download fail");
                        }

                        @Override // com.mohen.practice.utils.DownloadUtils.DownloadCallback
                        public void downloadSuccess(String path) {
                            Log.d("johnson", "download success:" + path);
                            int bitmapWidth = BitmapUtil.getBitmapWidth(path);
                            int bitmapHeight = BitmapUtil.getBitmapHeight(path);
                            Log.d("johnson", "picWidth = " + bitmapWidth + ", picHeight = " + bitmapHeight);
                            if (bitmapWidth == 1986 && bitmapHeight == 1018) {
                                Log.d("johnson", "decide proceed 1");
                                OldNewPracticeActivity.this.decideViewSize(true, 1700, 871, iIntValue, iIntValue2, iIntValue4, iIntValue3, string3);
                                OldNewPracticeActivity.this.ivBackground.setImageBitmap(BitmapFactory.decodeFile(path));
                            } else {
                                Log.d("johnson", "decide proceed 2");
                                OldNewPracticeActivity.this.decideViewSize(true, bitmapWidth, bitmapHeight, iIntValue, iIntValue2, iIntValue4, iIntValue3, string3);
                                OldNewPracticeActivity.this.ivBackground.setImageBitmap(BitmapFactory.decodeFile(path));
                            }
                            if (OldNewPracticeActivity.this.inkView != null) {
                                File file = new File(NetJSBridge.PATH_METE + string3);
                                if (file.exists()) {
                                    OldNewPracticeActivity.this.inkView.load(file.getPath());
                                }
                            }
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public void receiveSuitangPhotoData(final String practiceInfo) {
        setPracticeInfo(practiceInfo);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.practice.activity.OldNewPracticeActivity.13
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject object = JSONObject.parseObject(practiceInfo);
                    OldNewPracticeActivity.this.setPracticeId(object.getJSONObject("info").getString("tid"));
                    int iIntValue = object.getJSONObject("info").getInteger(HtmlTags.WIDTH).intValue();
                    int iIntValue2 = object.getJSONObject("info").getInteger(HtmlTags.HEIGHT).intValue();
                    int iIntValue3 = object.getJSONObject("info").getInteger("top").intValue();
                    OldNewPracticeActivity.this.decideViewSize(false, 0, 0, iIntValue, iIntValue2, object.getJSONObject("info").getInteger("left").intValue(), iIntValue3, null);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public void addDrawingBoard(final String json) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.practice.activity.OldNewPracticeActivity.14
            @Override // java.lang.Runnable
            public void run() {
                OldNewPracticeActivity.this.rlContentLayout.setVisibility(0);
                OldNewPracticeActivity.this.rlWriteTools.setVisibility(8);
                OldNewPracticeActivity.this.ivBackground.setVisibility(8);
                if (OldNewPracticeActivity.this.inkView != null && !OldNewPracticeActivity.this.inkView.isEmpty()) {
                    OldNewPracticeActivity.this.inkView.clear();
                }
                JSONObject object = JSONObject.parseObject(json);
                if (!object.getJSONObject("info").getBooleanValue(ClassGroupActivity.KEY_SHOW)) {
                    OldNewPracticeActivity.this.rlContentLayout.setVisibility(8);
                    OldNewPracticeActivity.this.rlWriteTools.setVisibility(8);
                    return;
                }
                int iIntValue = object.getJSONObject("info").getInteger(HtmlTags.WIDTH).intValue();
                int iIntValue2 = object.getJSONObject("info").getInteger(HtmlTags.HEIGHT).intValue();
                int iIntValue3 = object.getJSONObject("info").getInteger("top").intValue();
                int iIntValue4 = object.getJSONObject("info").getInteger("left").intValue();
                String string = object.getJSONObject("info").getString("penColor");
                final String string2 = object.getJSONObject("info").getString("file");
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) OldNewPracticeActivity.this.rlContentLayout.getLayoutParams();
                layoutParams.width = iIntValue;
                layoutParams.height = iIntValue2;
                layoutParams.topMargin = iIntValue3;
                layoutParams.leftMargin = iIntValue4;
                OldNewPracticeActivity.this.rlContentLayout.setLayoutParams(layoutParams);
                OldNewPracticeActivity.this.rlContentLayout.requestLayout();
                OldNewPracticeActivity oldNewPracticeActivity = OldNewPracticeActivity.this;
                oldNewPracticeActivity.scaleView(1.0f, oldNewPracticeActivity.rlContentLayout);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) OldNewPracticeActivity.this.rlWriteTools.getLayoutParams();
                int dimension = (int) (iIntValue - OldNewPracticeActivity.this.getResources().getDimension(R.dimen.write_button_width));
                layoutParams2.topMargin = iIntValue3;
                layoutParams2.leftMargin = dimension;
                OldNewPracticeActivity.this.rlWriteTools.setLayoutParams(layoutParams2);
                OldNewPracticeActivity.this.rlWriteTools.requestLayout();
                OldNewPracticeActivity.this.viewGroup.updateData(0, 0, iIntValue, iIntValue2);
                OldNewPracticeActivity.this.viewGroup.requestLayout();
                OldNewPracticeActivity.this.inkView.setAllowUseFinger(MyApplication.isUseFingerWrite());
                OldNewPracticeActivity.this.inkView.setUserId(MyApplication.getUserId());
                PracticePenUtils.setPenStrokeSize(OldNewPracticeActivity.this.inkView);
                OldNewPracticeActivity.this.inkView.setAllowEdit(true);
                OldNewPracticeActivity.this.inkView.setStrokeColor(Color.parseColor(string));
                OldNewPracticeActivity.this.inkView.clear();
                OldNewPracticeActivity.this.rlPenSmall.setBackgroundResource(R.drawable.keyboard_choice_background_sel);
                InkView.setMode(InkInputMode.INKING);
                OldNewPracticeActivity.this.inkView.setOnDrawListener(new InkView.OnDrawListener() { // from class: com.mohen.practice.activity.OldNewPracticeActivity.14.1
                    @Override // com.mohen.ink.InkView.OnDrawListener
                    public void down() {
                    }

                    @Override // com.mohen.ink.InkView.OnDrawListener
                    public void move() {
                    }

                    @Override // com.mohen.ink.InkView.OnDrawListener
                    public void end(boolean b) {
                        Log.d("johnson", "InkView end");
                        OldNewPracticeActivity.this.inkView.save(NetJSBridge.PATH_METE + string2);
                    }
                });
                File file = new File(NetJSBridge.PATH_METE + string2);
                if (file.exists()) {
                    OldNewPracticeActivity.this.inkView.load(file.getAbsolutePath());
                }
            }
        });
    }

    public String getPracticeInfo() {
        return this.practiceInfo;
    }

    public void setPracticeInfo(String practiceInfo) {
        this.practiceInfo = practiceInfo;
    }

    public String getPracticeId() {
        return this.practiceId;
    }

    public void setPracticeId(String practiceId) {
        this.practiceId = practiceId;
    }

    public void callTakePicture() {
        try {
            String string = JSONObject.parseObject(this.mJsBridge.getJson()).getJSONObject("info").getString("md5");
            if (MyApplication.getDeviceStyle() == 43) {
                String str = PracticeHelper.PRACTICE_METE + string;
                Intent intent = new Intent(this, (Class<?>) M10PhotoActivity.class);
                intent.putExtra(JSONDataFlag.JSON_FLAG_FILENAME, str);
                intent.putExtra("requestCode", 2);
                startActivityForResult(intent, 2);
                return;
            }
            Intent intent2 = new Intent();
            intent2.setAction("android.media.action.IMAGE_CAPTURE");
            intent2.addCategory("android.intent.category.DEFAULT");
            File file = new File(PracticeHelper.PRACTICE_METE + string);
            if (file.exists()) {
                Log.d("johnson", "will delete file " + file.getPath());
                file.delete();
            }
            intent2.putExtra("output", UriUtils.getUri(this, intent2, file));
            startActivityForResult(intent2, 2);
        } catch (Exception e) {
            e.printStackTrace();
            Log.d("johnson", "error info is " + e.getMessage());
            if (e.getMessage().contains("No Activity found")) {
                Toast.makeText(this, "相机异常，请联系工作人员", 0).show();
            }
        }
    }

    public void fuxiCallTakePicture(String id, String callbackName) {
        try {
            this.picId = id;
            this.callbackName = callbackName;
            if (MyApplication.getDeviceStyle() == 43) {
                String str = PracticeHelper.PRACTICE_METE + this.picId;
                Intent intent = new Intent(this, (Class<?>) M10PhotoActivity.class);
                intent.putExtra(JSONDataFlag.JSON_FLAG_FILENAME, str);
                intent.putExtra("requestCode", 3);
                startActivityForResult(intent, 3);
                return;
            }
            Intent intent2 = new Intent();
            intent2.setAction("android.media.action.IMAGE_CAPTURE");
            intent2.addCategory("android.intent.category.DEFAULT");
            File file = new File(PracticeHelper.PRACTICE_METE + this.picId);
            if (file.exists()) {
                Log.d("johnson", "will delete file " + file.getPath());
                file.delete();
            }
            intent2.putExtra("output", UriUtils.getUri(this, intent2, file));
            intent2.putExtra("return-data", false);
            startActivityForResult(intent2, 3);
        } catch (Exception e) {
            e.printStackTrace();
            Log.d("johnson", "error info is " + e.getMessage());
            if (e.getMessage().contains("No Activity found")) {
                Toast.makeText(this, "相机异常，请联系工作人员", 0).show();
            }
        }
    }

    public void callOpenHandWriteBoard() {
        try {
            JSONObject.parseObject(this.mJsBridge.getJson()).getJSONObject("info").getString("md5");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        JSONObject object;
        boolean booleanValue;
        Log.d("johnson", "onKeyDown keycode is " + keyCode);
        if (keyCode != 4) {
            return super.onKeyDown(keyCode, event);
        }
        if (MyApplication.getDeviceStyle() == 0) {
            if (this.backTime == 0) {
                this.backTime = System.currentTimeMillis();
            } else if (System.currentTimeMillis() - this.backTime <= 1500) {
                return true;
            }
        }
        try {
            String str = this.answerSheetInfo;
            if (str != null) {
                object = JSONObject.parseObject(str);
                booleanValue = object.getJSONObject("info").getBooleanValue("isShowAnswerSheet");
            } else {
                object = null;
                booleanValue = false;
            }
            if (booleanValue) {
                callJs(object.getString("callback"), NetJSBridge.getWebJsonString(new WebUnit(1, 0, object, null)), "");
                this.answerSheetInfo = null;
                return false;
            }
            if (this.webview != null) {
                callJs(NetJSBridge.COMMIT_CALLBACK_WORDS, NetJSBridge.getWebJsonString(new WebUnit(1, 0, "", null)), "");
            }
            RelativeLayout relativeLayout = this.rlContentLayout;
            if (relativeLayout != null && this.rlWriteTools != null) {
                relativeLayout.setVisibility(8);
                this.rlWriteTools.setVisibility(8);
            }
            MyWebView myWebView = this.webview;
            if (myWebView != null && myWebView.canGoBack()) {
                this.webview.goBack();
                if (this.rlChineseInputLayout.getVisibility() == 0) {
                    this.rlChineseInputLayout.setVisibility(8);
                }
                return true;
            }
            new Handler().postDelayed(new Runnable() { // from class: com.mohen.practice.activity.OldNewPracticeActivity.16
                @Override // java.lang.Runnable
                public void run() {
                    if (OldNewPracticeActivity.this.webview != null) {
                        Log.d("johnson", "will destroy webview");
                        OldNewPracticeActivity.this.webview.destroy();
                        OldNewPracticeActivity.this.finish();
                    }
                }
            }, 1500L);
            return super.onKeyDown(keyCode, event);
        } catch (Exception e) {
            e.printStackTrace();
            return super.onKeyDown(keyCode, event);
        }
    }

    public void end() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.practice.activity.OldNewPracticeActivity.17
            @Override // java.lang.Runnable
            public void run() {
                if (OldNewPracticeActivity.this.webview != null) {
                    OldNewPracticeActivity.this.webview.destroy();
                }
                OldNewPracticeActivity.this.finish();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void decideViewSize(boolean isTrail, int picWidth, int picHeight, int areaWidth, int areaHeight, int areaLeft, int areaTop, final String inkName) {
        int i;
        Log.d("johnson", "picWidth = " + picWidth + ", picHeight = " + picHeight + ", areaLeft = " + areaLeft + ", areaTop = " + areaTop + ", areaWidth = " + areaWidth + ", areaHeight = " + areaHeight);
        this.rlContentLayout.setVisibility(0);
        this.rlWriteTools.setVisibility(8);
        float f = 1.0f;
        if (picWidth > areaWidth || picHeight > areaHeight) {
            float f2 = areaWidth;
            float f3 = areaHeight;
            float fMax = Math.max(picWidth / f2, picHeight / f3);
            Log.d("johnson", "scale is " + fMax);
            i = (int) (f2 * fMax);
            areaHeight = (int) (f3 * fMax);
            Log.d("johnson", "actualWidth = " + i + ", actualHeight = " + areaHeight);
            f = 1.0f / fMax;
        } else {
            i = areaWidth;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.rlContentLayout.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = areaHeight;
        layoutParams.topMargin = areaTop;
        layoutParams.leftMargin = areaLeft;
        this.rlContentLayout.setLayoutParams(layoutParams);
        this.rlContentLayout.requestLayout();
        this.inkView.setLayoutParams(new FrameLayout.LayoutParams(i, areaHeight));
        this.inkView.requestLayout();
        this.inkView.postDelayed(new Runnable() { // from class: com.mohen.practice.activity.OldNewPracticeActivity.18
            @Override // java.lang.Runnable
            public void run() {
                Log.d("johnson", "after requestLayout inkview width = " + OldNewPracticeActivity.this.inkView.getWidth() + ", height = " + OldNewPracticeActivity.this.inkView.getHeight());
            }
        }, 500L);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.rlWriteTools.getLayoutParams();
        int dimension = (int) (areaWidth - getResources().getDimension(R.dimen.write_button_width));
        layoutParams2.topMargin = areaTop;
        layoutParams2.leftMargin = dimension;
        this.rlWriteTools.setLayoutParams(layoutParams2);
        this.rlWriteTools.requestLayout();
        this.viewGroup.updateData(picWidth, picHeight, i, areaHeight);
        this.viewGroup.requestLayout();
        scaleView(f, this.ivBackground, this.inkView);
        if (!isTrail) {
            ViewUtil.setViewGone(this.inkView, this.rlPenSmall, this.rlPenMiddle, this.rlPenBig, this.cbEraser);
            return;
        }
        this.inkView.setAllowUseFinger(MyApplication.isUseFingerWrite());
        this.inkView.setUserId(MyApplication.getUserId());
        PracticePenUtils.setPenStrokeSize(this.inkView);
        this.inkView.setAllowEdit(true);
        this.inkView.setStrokeColor(-16777216);
        this.inkView.clear();
        this.rlPenSmall.setBackgroundResource(R.drawable.keyboard_choice_background_sel);
        this.rlPenMiddle.setBackgroundResource(R.drawable.keyboard_choice_other_background_nor);
        this.rlPenBig.setBackgroundResource(R.drawable.keyboard_choice_other_background_nor);
        this.cbEraser.setBackgroundResource(R.drawable.keyboard_choice_other_background_nor);
        InkView.setMode(InkInputMode.INKING);
        this.inkView.setOnDrawListener(new InkView.OnDrawListener() { // from class: com.mohen.practice.activity.OldNewPracticeActivity.19
            @Override // com.mohen.ink.InkView.OnDrawListener
            public void down() {
            }

            @Override // com.mohen.ink.InkView.OnDrawListener
            public void move() {
            }

            @Override // com.mohen.ink.InkView.OnDrawListener
            public void end(boolean b) {
                Log.d("johnson", "ink end");
                OldNewPracticeActivity.this.inkView.save(NetJSBridge.PATH_METE + inkName);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scaleView(final float scale, View... views) {
        Log.d("johnson", "scaleView scale is " + scale);
        for (View view : views) {
            view.setPivotX(0.0f);
            view.setPivotY(0.0f);
            view.setScaleX(scale);
            view.setScaleY(scale);
            view.requestLayout();
            if (view.getId() == R.id.inkView) {
                this.inkView.postDelayed(new Runnable() { // from class: com.mohen.practice.activity.OldNewPracticeActivity.20
                    @Override // java.lang.Runnable
                    public void run() {
                        Log.d("johnson", "inkView width = " + OldNewPracticeActivity.this.inkView.getWidth() + ", height = " + OldNewPracticeActivity.this.inkView.getHeight() + ", scale is " + scale);
                    }
                }, 500L);
            }
        }
    }

    public void setAnswerSheetInfo(String json) {
        this.answerSheetInfo = json;
    }

    public void webBack() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.practice.activity.OldNewPracticeActivity.21
            @Override // java.lang.Runnable
            public void run() {
                if (OldNewPracticeActivity.this.rlContentLayout == null || OldNewPracticeActivity.this.rlWriteTools == null) {
                    return;
                }
                OldNewPracticeActivity.this.rlContentLayout.setVisibility(8);
                OldNewPracticeActivity.this.rlWriteTools.setVisibility(8);
            }
        });
    }

    private class MyTextWatcher implements TextWatcher {
        private EditText etInput;

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
        }

        public MyTextWatcher(EditText curEditText) {
            this.etInput = curEditText;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            Log.d("johnson", "afterTextChanged text is " + this.etInput.getText().toString());
            if (this.etInput.getText().toString().trim().equals("")) {
                OldNewPracticeActivity.this.btnSure.setText(OldNewPracticeActivity.this.getString(R.string.keyboard_input_cancel));
            } else {
                OldNewPracticeActivity.this.btnSure.setText(OldNewPracticeActivity.this.getString(R.string.keyboard_input_sure));
            }
        }
    }

    public void exitForWrongVersion() {
        Toast.makeText(this, "学生端与后台版本不匹配，请更新后台再使用试题功能", 1).show();
        finish();
    }

    public void startRecord(String json) {
        try {
            Log.d("johnson", "startRecord~");
            String string = JSONObject.parseObject(json).getJSONObject("info").getString("md5");
            Log.d("johnson", "will record file " + NetJSBridge.PATH_METE + string);
            MP3Recorder mP3Recorder = new MP3Recorder(new File(NetJSBridge.PATH_METE + string));
            this.mRecorder = mP3Recorder;
            mP3Recorder.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void stopRecord(String json) {
        MP3Recorder mP3Recorder = this.mRecorder;
        if (mP3Recorder == null || !mP3Recorder.isRecording()) {
            return;
        }
        this.mRecorder.stop();
    }

    public void startPlay(String json) {
        try {
            String string = JSONObject.parseObject(json).getJSONObject("info").getString("md5");
            Log.d("johnson", "startPlay " + NetJSBridge.PATH_METE + string);
            this.mMediaHelper.play(NetJSBridge.PATH_METE + string);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void pausePlay(String json) {
        if (this.mMediaHelper.isPlaying()) {
            this.mMediaHelper.pause();
        } else {
            this.mMediaHelper.restart();
        }
    }

    public void resetRecord(String json) {
        try {
            if (this.mMediaHelper.isPlaying()) {
                this.mMediaHelper.stop();
            }
            File file = new File(NetJSBridge.PATH_METE + JSONObject.parseObject(json).getJSONObject("info").getString("md5"));
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getAnswerSheetInfo() {
        return this.answerSheetInfo;
    }

    public void addViewToScreen() {
        View handInputView = getHandInputView();
        this.handInputView = handInputView;
        MyApplication.addViewToScreen(handInputView, this);
        if (InkView.getMode() == InkInputMode.INKING) {
            this.rlWritePen.setBackgroundResource(R.drawable.common_background_select);
            this.tvWritePenText.setTextColor(-1);
            this.rlWriteEraser.setBackgroundResource(R.drawable.common_background_normal);
            this.tvWriteEraserText.setTextColor(getResources().getColor(R.color.green));
        } else {
            this.rlWritePen.setBackgroundResource(R.drawable.common_background_normal);
            this.tvWritePenText.setTextColor(getResources().getColor(R.color.green));
            this.rlWriteEraser.setBackgroundResource(R.drawable.common_background_select);
            this.tvWriteEraserText.setTextColor(-1);
        }
        InkView inkView = this.mInkView;
        if (inkView != null) {
            inkView.clear();
            String string = JSONObject.parseObject(this.mJsBridge.getJson()).getJSONObject("info").getString("md5");
            if (new File(NetJSBridge.PATH_METE + string + PracticeHelper.HANDWRITE_INK_FORMAT).exists()) {
                this.mInkView.load(NetJSBridge.PATH_METE + string + PracticeHelper.HANDWRITE_INK_FORMAT);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeViewFromScreen() {
        MyApplication.removeViewFromScreen(this.handInputView);
    }

    private View getHandInputView() {
        if (this.handInputView == null) {
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.view_handwrite_input, (ViewGroup) null);
            this.handInputView = viewInflate;
            this.rlWritePen = (RelativeLayout) viewInflate.findViewById(R.id.rlWritePen);
            this.tvWritePenText = (TextView) this.handInputView.findViewById(R.id.tvWritePenText);
            this.rlWriteEraser = (RelativeLayout) this.handInputView.findViewById(R.id.rlWriteEraser);
            this.tvWriteEraserText = (TextView) this.handInputView.findViewById(R.id.tvWriteEraserText);
            RelativeLayout relativeLayout = (RelativeLayout) this.handInputView.findViewById(R.id.rlWriteClear);
            RelativeLayout relativeLayout2 = (RelativeLayout) this.handInputView.findViewById(R.id.rlWriteSettings);
            RelativeLayout relativeLayout3 = (RelativeLayout) this.handInputView.findViewById(R.id.rlWriteSave);
            RelativeLayout relativeLayout4 = (RelativeLayout) this.handInputView.findViewById(R.id.rlWriteCancel);
            this.rlWritePen.setOnClickListener(this);
            this.rlWriteEraser.setOnClickListener(this);
            relativeLayout.setOnClickListener(this);
            relativeLayout2.setOnClickListener(this);
            relativeLayout3.setOnClickListener(this);
            relativeLayout4.setOnClickListener(this);
            InkView inkView = (InkView) this.handInputView.findViewById(R.id.inkView);
            this.mInkView = inkView;
            inkView.setStrokeColor(-16777216);
            this.mInkView.setUserId(MyApplication.getUserId());
            this.mInkView.setStrokeWidth(4.0f);
            if (MyApplication.getDeviceStyle() == 47 || MyApplication.getDeviceStyle() == 32) {
                this.mInkView.setStrokeWidth(20.0f);
            }
        }
        return this.handInputView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        if (view.getId() == R.id.rlWritePen) {
            InkView.setMode(InkInputMode.INKING);
            this.rlWritePen.setBackgroundResource(R.drawable.common_background_select);
            this.tvWritePenText.setTextColor(-1);
            this.rlWriteEraser.setBackgroundResource(R.drawable.common_background_normal);
            this.tvWriteEraserText.setTextColor(getResources().getColor(R.color.green));
            return;
        }
        if (view.getId() == R.id.rlWriteEraser) {
            InkView.setMode(InkInputMode.ERASING);
            this.rlWritePen.setBackgroundResource(R.drawable.common_background_normal);
            this.tvWritePenText.setTextColor(getResources().getColor(R.color.green));
            this.rlWriteEraser.setBackgroundResource(R.drawable.common_background_select);
            this.tvWriteEraserText.setTextColor(-1);
            return;
        }
        if (view.getId() == R.id.rlWriteClear) {
            if (System.currentTimeMillis() - this.clearInkTime < DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
                InkView inkView = this.mInkView;
                if (inkView != null) {
                    inkView.clear();
                }
                this.clearInkTime = 0L;
                return;
            }
            Toast.makeText(this, "请再次点击'清除'来清除面板上的全部书写笔迹", 0).show();
            this.clearInkTime = System.currentTimeMillis();
            return;
        }
        if (view.getId() == R.id.rlWriteSettings) {
            MoHenPractice.me().showPenSettings(this.webview, this.mInkView);
            return;
        }
        if (view.getId() == R.id.rlWriteSave) {
            InkView inkView2 = this.mInkView;
            if (inkView2 != null && !inkView2.isEmpty()) {
                JSONObject object = JSONObject.parseObject(this.mJsBridge.getJson());
                String string = object.getJSONObject("info").getString("md5");
                String string2 = object.getString("callback");
                this.mInkView.save(NetJSBridge.PATH_METE + string + PracticeHelper.HANDWRITE_INK_FORMAT);
                this.mInkView.saveInkSizeThrumb(NetJSBridge.PATH_METE + string + PracticeHelper.HANDWRITE_INK_FORMAT, NetJSBridge.PATH_METE + string);
                object.getJSONObject("info").put("SubType", (Object) 1);
                object.getJSONObject("info").put("newType", (Object) 1);
                callJs(string2, NetJSBridge.getWebJsonString(new WebUnit(1, 0, object, null)), "");
            }
            removeViewFromScreen();
            return;
        }
        if (view.getId() == R.id.rlWriteCancel) {
            System.currentTimeMillis();
            removeViewFromScreen();
        } else if (view.getId() == R.id.rlDraftIcon) {
            this.rlDraftIcon.setVisibility(8);
            this.rlDraftLayout.setVisibility(0);
            draftShowAnimation();
        } else if (view.getId() == R.id.rlHideDraftIcon) {
            this.rlDraftIcon.setVisibility(0);
            this.rlDraftLayout.setVisibility(8);
            draftHideAnimation();
        }
    }

    public void showOrHideDraft(final boolean flag) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.practice.activity.OldNewPracticeActivity.22
            @Override // java.lang.Runnable
            public void run() {
                if (flag) {
                    if (OldNewPracticeActivity.this.rlDraftIcon != null) {
                        OldNewPracticeActivity.this.rlDraftIcon.setVisibility(0);
                    }
                } else if (OldNewPracticeActivity.this.rlDraftIcon != null) {
                    OldNewPracticeActivity.this.rlDraftIcon.setVisibility(8);
                    OldNewPracticeActivity.this.rlDraftLayout.setVisibility(8);
                }
            }
        });
    }

    public void draftPen(View view) {
        Log.d("johnson", "draft pen");
        InkView.setMode(InkInputMode.INKING);
        this.rlDraftPen.setBackgroundResource(R.drawable.common_background_select);
        this.tvDraftPenText.setTextColor(-1);
        this.rlDraftEraser.setBackgroundResource(R.drawable.common_background_normal);
        this.tvDraftEraserText.setTextColor(getResources().getColor(R.color.green));
    }

    public void draftEraser(View view) {
        InkView.setMode(InkInputMode.ERASING);
        this.rlDraftEraser.setBackgroundResource(R.drawable.common_background_select);
        this.tvDraftEraserText.setTextColor(-1);
        this.rlDraftPen.setBackgroundResource(R.drawable.common_background_normal);
        this.tvDraftPenText.setTextColor(getResources().getColor(R.color.green));
    }

    public void draftClear(View view) {
        if (System.currentTimeMillis() - this.clearInkTime < DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
            InkView inkView = this.draftInkView;
            if (inkView != null) {
                inkView.clear();
            }
            this.clearInkTime = 0L;
            return;
        }
        Toast.makeText(this, "请再次点击'清除'来清除面板上的全部书写笔迹", 0).show();
        this.clearInkTime = System.currentTimeMillis();
    }

    public void draftSettings(View view) {
        MoHenPractice.me().showPenSettings(this.webview, this.draftInkView);
    }

    public void showHandWriteReEdit(String md5) {
        addViewToScreen();
        if (new File(NetJSBridge.PATH_METE + md5).exists()) {
            InkView inkView = this.mInkView;
            if (inkView != null) {
                inkView.load(NetJSBridge.PATH_METE + md5);
                return;
            }
            return;
        }
        InkView inkView2 = this.mInkView;
        if (inkView2 != null) {
            inkView2.clear();
        }
    }

    public void showKeyboardReEdit(String md5) {
        if (new File(NetJSBridge.PATH_METE + md5 + ".key").exists()) {
            showSystemInput(FileUtil.readSaveNumber(NetJSBridge.PATH_METE + md5 + ".key"));
        } else {
            showSystemInput("");
        }
    }

    public void showPhotoReEdit(String md5) {
        Intent intent = new Intent();
        intent.setClass(this, PhotoLookActivity.class);
        intent.putExtra("path", NetJSBridge.PATH_METE + md5);
        startActivity(intent);
    }

    public void showCropReEdit(String md5) {
        Intent intent = new Intent(this, (Class<?>) DrawPicActivity.class);
        intent.putExtra(MyCaptureHelper.KEY_USER_ID, MyApplication.getUserId());
        intent.putExtra(MyCaptureHelper.KEY_MD5, md5);
        intent.putExtra("isNew", false);
        startActivityForResult(intent, 109);
    }

    public void startOpenFile(String file) {
        try {
            Intent intent = new Intent(UpgradeConfig._INSTALL_ACTION);
            intent.setFlags(268435456);
            Uri uri = UriUtils.getUri(this, intent, new File(file));
            intent.setAction(UpgradeConfig._INSTALL_ACTION);
            intent.setDataAndType(uri, "application/pdf");
            startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
            this.mHandler.sendEmptyMessage(3);
        }
    }

    public void downloadPdfSuccess() {
        this.mHandler.sendEmptyMessage(5);
    }

    public void downloadPdfProgress(int progress) {
        Message message = new Message();
        message.what = 6;
        message.obj = Integer.valueOf(progress);
        this.mHandler.sendMessage(message);
    }

    public void downloadPdfError(String message) {
        Message message2 = new Message();
        message2.what = 4;
        message2.obj = message;
        this.mHandler.sendMessage(message2);
    }

    @Override // com.mohen.practice.activity.BaseAppcompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        unregisterHomeListener();
    }
}
