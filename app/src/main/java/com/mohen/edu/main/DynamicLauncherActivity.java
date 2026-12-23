package com.mohen.edu.main;

import android.app.csdk.CSDKManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.fastjson.JSONObject;
import com.downloader.Error;
import com.downloader.OnDownloadListener;
import com.downloader.OnProgressListener;
import com.downloader.PRDownloader;
import com.downloader.Progress;
import com.github.lzyzsd.jsbridge.BridgeUtil;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.control.service.IMyAidlInterface;
import com.mohen.edu.main.action.SubmitSysInfo;
import com.mohen.edu.main.action.SysInfo;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.core.ServerConfigInfo;
import com.mohen.edu.main.core.ViewPagerJsBridge;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.error.note.CaptureNoteActivity;
import com.mohen.edu.main.login.AppHelper;
import com.mohen.edu.main.login.LauncherHelper;
import com.mohen.edu.main.login.LogoHelper;
import com.mohen.edu.main.nine.JazzyViewPager;
import com.mohen.edu.main.nine.OutlineContainer;
import com.mohen.edu.main.note.FontAttr;
import com.mohen.edu.main.note.NotePenSettingsView;
import com.mohen.edu.main.person.note.PersonNoteActivity;
import com.mohen.edu.main.phone.PhoneHelper;
import com.mohen.edu.main.phone.PhoneMainActivity;
import com.mohen.edu.main.phone.PhoneUtils;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.server.CheckPhoneNumberService;
import com.mohen.edu.main.server.CommandService;
import com.mohen.edu.main.server.CorrectWifiService;
import com.mohen.edu.main.server.CrashLogService;
import com.mohen.edu.main.server.ForbidActivityService;
import com.mohen.edu.main.server.RemoteMicphotoServer;
import com.mohen.edu.main.server.SuspendWindowService;
import com.mohen.edu.main.server.SystemSpaceService;
import com.mohen.edu.main.server.UpgradeService;
import com.mohen.edu.main.util.BroadcastUtil;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.IntentUtil;
import com.mohen.edu.main.util.LoginUtils;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.util.ScreenCaptureUtils;
import com.mohen.edu.main.util.StringUtil;
import com.mohen.edu.main.util.ToolsUtil;
import com.mohen.edu.main.util.WebViewChecker;
import com.mohen.edu.main.video.VideoInfoActivity;
import com.mohen.edu.main.view.CustomWebView;
import com.mohen.edu.main.view.ModifyPasswordDialog;
import com.mohen.edu.main.vote.VoteListMainActivity;
import com.mohen.ink.InkView;
import com.mohen.practice.MoHenPractice;
import com.mohen.webview.library.MohenWebViewActivity;
import com.nostra13.universalimageloader.core.ImageLoader;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONArray;
import org.mozilla.thirdparty.com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;

/* JADX INFO: loaded from: classes.dex */
public class DynamicLauncherActivity extends BaseActivity implements ViewPager.OnPageChangeListener, LauncherHelper.LauncherCallback {
    public static final String CHAT_URL_FOOTER = "#/app/group";
    public static final String CHAT_URL_HEADER = "home/chat2/";
    public static final int MSG_ADD_SUSPEND_SERVICE = 10;
    public static final int MSG_CHECK_SUSPEND_SERVICE = 20;
    public static final int MSG_CHECK_UPGRADE = 0;
    public static final int MSG_DOWNLOADED_USER_PHOTO = 1;
    public static final int MSG_OPEN_CLASS_GROUP_ERROR = 3;
    public static final int MSG_START_SERVICE = 30;
    public static final int MSG_UPDATE_PHONE_INFO = 2;
    private static final String[] PERMISSIONS_STORAGE = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
    private static final int REQUEST_EXTERNAL_STORAGE = 1;
    public static final int TYPE_DONGGUAN = 4;
    public static final int TYPE_LINGLONG = 2;
    public static final int TYPE_QINGHONG = 3;
    public static final int TYPE_RONGJIE = 1;
    public static final int TYPE_ZHIBO = 5;
    public static final String dirPath = "/sdcard/mohen/";
    public static final String photoName = "user_photo.png";
    private Button btnTest;
    private CSDKManager csdkManager;
    protected FontAttr fontAttr;
    private IMyAidlInterface iMyAidlInterface;
    private ImageView ivDayNight;
    private ImageView ivDayNightTwo;
    private ImageView ivErrorBook;
    private ImageView ivLogo;
    private ImageView ivPhone;
    private ImageView ivPhoneTwo;
    private ImageView ivPlay;
    private ImageView ivSettings;
    private ImageView ivSettingsTwo;
    private ImageView ivSuitang;
    private ImageView ivUserLevel;
    private ImageView ivUserLevelTwo;
    private ImageView ivUserPhoto;
    private ImageView ivUserPhotoTwo;
    private LinearLayout llPageOne;
    private LinearLayout llPageTwo;
    private AppHelper mAppHelper;
    private IntentFilter mFilter;
    private JazzyViewPager mJazzy;
    private ViewPagerJsBridge mJsBridge;
    private LauncherHelper mLauncherHelper;
    private DbManager mManager;
    protected NotePenSettingsView penSettingsParent;
    protected PopupWindow penSettingsWindow;
    private RelativeLayout rlBox;
    private RelativeLayout rlBubugao;
    private RelativeLayout rlBubugaoTwo;
    private RelativeLayout rlChatLayout;
    private RelativeLayout rlErrorBook;
    private RelativeLayout rlItemFiveBack;
    private RelativeLayout rlItemFour;
    private RelativeLayout rlItemFourBack;
    private RelativeLayout rlItemOne;
    private RelativeLayout rlItemOneBack;
    private RelativeLayout rlItemSixBack;
    private RelativeLayout rlItemThree;
    private RelativeLayout rlItemThreeBack;
    private RelativeLayout rlItemTwo;
    private RelativeLayout rlItemTwoBack;
    private RelativeLayout rlLauncherMainBackground;
    private RelativeLayout rlLoadingProgress;
    private RelativeLayout rlNoUseLayout;
    private RelativeLayout rlPersonLearn;
    private RelativeLayout rlPhone;
    private RelativeLayout rlPhoneTwo;
    private RelativeLayout rlPhoto;
    private RelativeLayout rlPlay;
    private RelativeLayout rlRefresh;
    private RelativeLayout rlResource;
    private RelativeLayout rlSet;
    private RelativeLayout rlSettings;
    private RelativeLayout rlSettingsTwo;
    private RelativeLayout rlSuitang;
    private RelativeLayout rlUserInfoOne;
    private RelativeLayout rlUserInfoTwo;
    private ImageView[] tips;
    private TextView tvBox;
    private TextView tvBoxDesc;
    private TextView tvBubuGaoTwo;
    private TextView tvDayNight;
    private TextView tvDayNightTwo;
    private TextView tvErrorBook;
    private TextView tvErrorBookDesc;
    private TextView tvPersonLearn;
    private TextView tvPersonLearnDesc;
    private TextView tvPhone;
    private TextView tvPhoneTwo;
    private TextView tvPhoto;
    private TextView tvPhotoDesc;
    private TextView tvPlay;
    private TextView tvPlayDesc;
    private TextView tvProgressHint;
    private TextView tvResource;
    private TextView tvResourceDesc;
    private TextView tvSet;
    private TextView tvSetDesc;
    private TextView tvSettings;
    private TextView tvSettingsTwo;
    private TextView tvSuitang;
    private TextView tvSuitangDesc;
    private TextView tvSwitchConnect;
    private TextView tvToBubuGao;
    private TextView tvUserCls;
    private TextView tvUserClsTwo;
    private TextView tvUserLoginRange;
    private TextView tvUserLoginRangeTwo;
    private TextView tvUserName;
    private TextView tvUserNameTwo;
    private TextView tvUserNo;
    private TextView tvUserNoTwo;
    private UserInfo userInfo;
    private CustomWebView wvChatWebview;
    private int childCount = 2;
    private boolean isWhiteDay = true;
    private int pageIndex = 0;
    private boolean hasInitWebView = false;
    private boolean forbidBack = false;
    private boolean needRefreshWebView = false;
    private boolean isInSchool = false;
    private BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.DynamicLauncherActivity.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Log.d("johnson", "Dynamic receive broadcast " + intent.getAction().toString());
            if (intent.getAction().toString().equals(Configure.BroadcastKey.LOGO_CHANGED_SETTINGS_BROADCAST)) {
                LogoHelper.setNewLogo(MoHenApplication.moHenSelf.getSettingsLogo(), DynamicLauncherActivity.this.ivLogo, DynamicLauncherActivity.this.isWhiteDay);
                DynamicLauncherActivity.this.switchMainView();
                Log.d("johnson", "class control is " + MoHenApplication.moHenSelf.getFunctionClassControl());
                if (MoHenApplication.moHenSelf.getFunctionClassControl() == 0) {
                    if (DynamicLauncherActivity.this.wvChatWebview != null) {
                        DynamicLauncherActivity.this.wvChatWebview.setVisibility(0);
                    }
                    if (DynamicLauncherActivity.this.rlNoUseLayout != null) {
                        DynamicLauncherActivity.this.rlNoUseLayout.setVisibility(8);
                        return;
                    }
                    return;
                }
                if (DynamicLauncherActivity.this.wvChatWebview != null) {
                    DynamicLauncherActivity.this.wvChatWebview.setVisibility(8);
                }
                if (DynamicLauncherActivity.this.rlNoUseLayout != null) {
                    DynamicLauncherActivity.this.rlNoUseLayout.setVisibility(0);
                    return;
                }
                return;
            }
            if (intent.getAction().toString().equalsIgnoreCase(Configure.BroadcastKey.BROADCAST_UPDATE_LOGIN_RANGE)) {
                DynamicLauncherActivity.this.updateLoginRange();
                return;
            }
            if (intent.getAction().toString().equalsIgnoreCase("android.net.conn.CONNECTIVITY_CHANGE")) {
                Log.d("johnson", "receive net changed broadcast");
                DynamicLauncherActivity.this.updateLoginRange();
                return;
            }
            if (intent.getAction().toString().equalsIgnoreCase(Configure.BroadcastKey.MODULE_CHANGED_BROADCAST)) {
                DynamicLauncherActivity.this.switchModule();
                return;
            }
            if (intent.getAction().toString().equalsIgnoreCase(Configure.BroadcastKey.BROADCAST_SHOW_SWITCH_BUBUGAO)) {
                Log.d("bubugao", "receive broadcast show bubugao");
                if (DynamicLauncherActivity.this.rlBubugao != null) {
                    DynamicLauncherActivity.this.rlBubugao.setVisibility(0);
                }
                if (DynamicLauncherActivity.this.rlBubugaoTwo != null) {
                    DynamicLauncherActivity.this.rlBubugaoTwo.setVisibility(0);
                    return;
                }
                return;
            }
            if (intent.getAction().toString().equalsIgnoreCase(Configure.BroadcastKey.BROADCAST_CLOSE_SWITCH_BUBUGAO)) {
                Log.d("bubugao", "receive broadcast close bubugao");
                if (DynamicLauncherActivity.this.rlBubugao != null) {
                    DynamicLauncherActivity.this.rlBubugao.setVisibility(8);
                }
                if (DynamicLauncherActivity.this.rlBubugaoTwo != null) {
                    DynamicLauncherActivity.this.rlBubugaoTwo.setVisibility(8);
                }
            }
        }
    };
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.DynamicLauncherActivity.2
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                Log.d("johnson", "~~~~ receive msg MSG_CHECK_UPGRADE:" + MoHenApplication.isServiceWork(DynamicLauncherActivity.this, "com.mohen.edu.main.server.UpgradeService"));
                if (!MoHenApplication.isServiceWork(DynamicLauncherActivity.this, "com.mohen.edu.main.server.UpgradeService")) {
                    DynamicLauncherActivity.this.checkPrepareInfo();
                    return;
                } else {
                    DynamicLauncherActivity.this.mHandler.removeMessages(0);
                    return;
                }
            }
            if (message.what == 1) {
                return;
            }
            if (message.what == 2) {
                if (PhoneUtils.isTowSimCardExist(DynamicLauncherActivity.this)) {
                    Log.d("johnson", "exist two sim card, will logout");
                    MoHenApplication.moHenSelf.showToast("系统不允许插入两张SIM卡，请知悉");
                    MoHenApplication.moHenSelf.executeLogout();
                    return;
                } else {
                    final PhoneHelper phoneHelper = new PhoneHelper(DynamicLauncherActivity.this);
                    phoneHelper.setPhoneUtilCallback(new PhoneHelper.PhoneUtilCallback() { // from class: com.mohen.edu.main.DynamicLauncherActivity.2.1
                        @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
                        public void clearPhoneIccidInfo(boolean z, String str) {
                        }

                        @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
                        public void updatePhoneInfoFail(String str) {
                        }

                        @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
                        public void updatePhoneInfoSuccess() {
                        }

                        @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
                        public void getMyPhoneICCID(boolean z, String str) {
                            if (z) {
                                if (PhoneUtils.getICCID(DynamicLauncherActivity.this).equalsIgnoreCase(str)) {
                                    Log.d("johnson", "getMyPhoneIccid is same with sim iccid");
                                    if (DynamicLauncherActivity.this.getMyInfo() != null) {
                                        phoneHelper.updatePhoneInfos(DynamicLauncherActivity.this.getMyInfo().getUserKey(), MoHenApplication.moHenSelf.getSchoolId());
                                        return;
                                    }
                                    return;
                                }
                                if (DynamicLauncherActivity.this.getMyInfo() != null) {
                                    phoneHelper.checkAccountByICCID(DynamicLauncherActivity.this.getMyInfo().getUserKey(), PhoneUtils.getICCID(DynamicLauncherActivity.this));
                                }
                            }
                        }

                        @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
                        public void hasSetIMEI(boolean z, String str) {
                            if (!z || DynamicLauncherActivity.this.getMyInfo() == null) {
                                return;
                            }
                            phoneHelper.getBindICCID(DynamicLauncherActivity.this.getMyInfo().getUserKey());
                        }

                        @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
                        public void setIMEIResult(boolean z, String str) {
                            if (z) {
                                return;
                            }
                            MoHenApplication.moHenSelf.showToast("绑定SIM卡失败：" + str);
                        }

                        @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
                        public void getIMEIAccountResult(boolean z, String str) {
                            MoHenApplication.moHenSelf.showToast("系统检查到您的卡与登录的账号不匹配，请更换SIM卡或重新登录正确的账号");
                            MoHenApplication.moHenSelf.setPhoneUserKey(MoHenApplication.moHenSelf.getMyInfo().getUserKey());
                            if (z) {
                                MoHenApplication.moHenSelf.setPhoneLogoutMessage(MoHenApplication.moHenSelf.getVPNServerDomin() + "#" + str);
                                MoHenApplication.moHenSelf.executeLogout();
                                return;
                            }
                            MoHenApplication.moHenSelf.executeLogout();
                        }
                    });
                    if (DynamicLauncherActivity.this.getMyInfo() != null) {
                        phoneHelper.checkHasSetImei(DynamicLauncherActivity.this.getMyInfo().getUserKey());
                        return;
                    }
                    return;
                }
            }
            if (message.what == 3) {
                if (DynamicLauncherActivity.this.rlRefresh != null) {
                    DynamicLauncherActivity.this.rlRefresh.setVisibility(0);
                }
            } else if (message.what == 10) {
                DynamicLauncherActivity.this.addSuspendWindow2();
                DynamicLauncherActivity.this.addCommandService();
            } else if (message.what == 20) {
                DynamicLauncherActivity.this.checkSuspendWindow();
                DynamicLauncherActivity.this.checkCommandService();
            } else if (message.what == 30) {
                DynamicLauncherActivity.this.beginListeningCommand2();
            }
        }
    };
    private ServiceConnection serviceConnection = new ServiceConnection() { // from class: com.mohen.edu.main.DynamicLauncherActivity.3
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                DynamicLauncherActivity.this.mContext.unbindService(DynamicLauncherActivity.this.serviceConnection);
            }
            DynamicLauncherActivity.this.iMyAidlInterface = IMyAidlInterface.Stub.asInterface(iBinder);
            Log.d("johnson", "aidl sync bind service success");
            try {
                if (DynamicLauncherActivity.this.iMyAidlInterface != null) {
                    Log.d("johnson", "aidl sync will call syncCloudData");
                    DynamicLauncherActivity.this.iMyAidlInterface.syncCloudData();
                }
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Log.d("johnson", "aidl sync unbind service success");
            if (DynamicLauncherActivity.this.iMyAidlInterface != null) {
                DynamicLauncherActivity.this.iMyAidlInterface = null;
            }
        }
    };

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
    }

    @Override // com.mohen.edu.main.login.LauncherHelper.LauncherCallback
    public void startGetForbidActivitys() {
    }

    @Override // com.mohen.edu.main.login.LauncherHelper.LauncherCallback
    public void startGetSoftWareSettings() {
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        if (DevicesModel.getDeviceStyle() != 42) {
            setTheme(R.style.transparentTheme);
        }
        super.onCreate(bundle);
        Log.d("johnson", "~~~~~~~~~~~~~~~~~~DynamicLauncher onCreate");
        if ((getIntent().getFlags() & 4194304) != 0) {
            finish();
            return;
        }
        requestWindowFeature(1);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        Log.d("johnson", "devices width is " + displayMetrics.widthPixels + ",height is " + displayMetrics.heightPixels);
        MoHenApplication.moHenSelf.setWidth(displayMetrics.widthPixels);
        MoHenApplication.moHenSelf.setHeight(displayMetrics.heightPixels);
        Configure.setNewEnterLauncher(true);
        DevicesModel.initSetHome(this);
        Configure.setHasInitWhiteData(false);
        this.mManager = DbManager.getInstance(this);
        if (DevicesModel.getDeviceStyle() == 42) {
            this.csdkManager = new CSDKManager(this);
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.mohen.edu.control", "com.mohen.edu.control.broadcast.SystemReceiver"));
        intent.setAction(Configure.BroadcastKey.MOHEN_START_LAUNCHER);
        sendBroadcast(intent);
        Log.d("johnson", "~~~~~~~isOpenWifi is " + ToolsUtil.networkIsAvaliable(this));
        int intExtra = getIntent().getIntExtra(LoginActivity.LAUNCHER_TYPE, 0);
        if (intExtra == 0) {
            if (this.mManager.isExistLoginUserInfo(this)) {
                LoginUtils.setLoginMode(1);
                start(bundle);
            } else {
                executeLogin();
            }
        } else if (intExtra == 1) {
            LoginUtils.setLoginMode(1);
            start(bundle);
        }
        FileUtil.saveSysLog(DateUtil.getCurrentDetailTime() + " login launcher \n");
        SysInfo.saveSysInfo(this, MoHenApplication.moHenSelf.getTeacherId());
        new SubmitSysInfo(this).submit();
        downloadUserIcon();
    }

    private void start(Bundle bundle) {
        MoHenApplication.moHenSelf.setFunctionWifiManager(true);
        FileUtil.removeLog();
        if (!DevicesModel.isControlSystem()) {
            try {
                getContentResolver().delete(MyInforActivity.URI_WHITE, "start_time!=0", null);
            } catch (Exception e) {
                e.printStackTrace();
            }
            sendBroadcast(new Intent("com.mohen.edu.store.AutoBroadcast"));
        }
        ScreenCaptureUtils.getInstance(this.mContext);
        createPathIfNeccessary();
        this.mJsBridge = new ViewPagerJsBridge(this, this);
        UserInfo myInfo = getMyInfo();
        this.userInfo = myInfo;
        if (myInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
        } else {
            setContentView(R.layout.view_pager_launcher_layout);
            initView(bundle);
            this.mHandler.sendEmptyMessage(10);
            addDefaultPasswordHint();
        }
        this.rlLauncherMainBackground = (RelativeLayout) findViewById(R.id.rlLauncherMainBackground);
        Log.d("johnson", "launcher start will send MSG_CHECK_UPGRADE");
        this.mLauncherHelper = new LauncherHelper(this, this, this.userInfo);
        this.mHandler.sendEmptyMessageDelayed(0, AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
        Log.d("johnson", "launcher appHelper info is " + MoHenApplication.moHenSelf.getFunctionApplication());
        this.mAppHelper = new AppHelper(MoHenApplication.moHenSelf.getFunctionApplication());
        if (DevicesModel.getDeviceStyle() == 34) {
            if (PhoneUtils.isSIMCardExist(this)) {
                this.mHandler.sendEmptyMessageDelayed(2, 3000L);
            }
            MoHenApplication.moHenSelf.setPhoneLogoutMessage("");
        }
        initSelectPenWindow();
        this.fontAttr = FontAttr.getDefaultFontAttr();
        MoHenApplication.moHenSelf.setDynamicLauncherActivity(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkPrepareInfo() {
        if (MoHenApplication.isServiceWork(this, "com.mohen.edu.main.server.UpgradeService") || this.mLauncherHelper == null) {
            return;
        }
        if (DevicesModel.getDeviceStyle() == 0) {
            this.mLauncherHelper.getForbidActivityInfo();
        } else {
            this.mLauncherHelper.getSoftwareSettings();
        }
    }

    private void addDefaultPasswordHint() {
        int i;
        boolean booleanExtra = getIntent().getBooleanExtra("defPwd", false);
        try {
            i = Integer.parseInt(this.userInfo.getUserGrade());
        } catch (NumberFormatException e) {
            e.printStackTrace();
            i = 1;
        }
        if (!booleanExtra || i <= 6) {
            return;
        }
        new ModifyPasswordDialog(this, R.style.dialog_modify_password, this.userInfo).show();
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Log.d("johnson", "NewLauncherActivity onResume");
        if (DevicesModel.getDeviceStyle() == 0) {
            startListenForbidActivity();
        }
        IntentFilter intentFilter = new IntentFilter();
        this.mFilter = intentFilter;
        intentFilter.addAction(Configure.BroadcastKey.CONNECT_TEACHER_MACHINE);
        this.mFilter.addAction(Configure.BroadcastKey.DISCONNECT_TEACHER_MACHINE);
        this.mFilter.addAction(Configure.BroadcastKey.LOGO_CHANGED_SETTINGS_BROADCAST);
        this.mFilter.addAction(ProtectedEyesUtils.BRAODCAST_CHANGED_UI_MODEL);
        this.mFilter.addAction(Configure.BroadcastKey.BROADCAST_RECEIVE_CLASS_NOTE);
        this.mFilter.addAction(Configure.BroadcastKey.BROADCAST_RECEIVE_HOMEWORK);
        this.mFilter.addAction(Configure.BroadcastKey.BROADCAST_UPDATE_CLASS_INFO);
        this.mFilter.addAction(Configure.BroadcastKey.BROADCAST_UPDATE_LOGIN_RANGE);
        this.mFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        this.mFilter.addAction(Configure.BroadcastKey.MODULE_CHANGED_BROADCAST);
        this.mFilter.addAction(Configure.BroadcastKey.BROADCAST_SHOW_SWITCH_BUBUGAO);
        this.mFilter.addAction(Configure.BroadcastKey.BROADCAST_CLOSE_SWITCH_BUBUGAO);
        registerReceiver(this.mReceiver, this.mFilter);
        this.mHandler.sendEmptyMessage(20);
        this.needRefreshWebView = true;
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (iArr == null || iArr.length == 0) {
            return;
        }
        if (i == 1 && iArr[0] == 0) {
            Log.d("johnson", "LoginActivity onRequestPermissionResult permission success");
        } else {
            applyPermission();
        }
    }

    private void applyPermission() {
        if (Build.VERSION.SDK_INT >= 23) {
            String[] strArr = PERMISSIONS_STORAGE;
            if (ActivityCompat.checkSelfPermission(this, strArr[1]) != 0) {
                ActivityCompat.requestPermissions(this, strArr, 1);
            } else {
                Log.d("johnson", "loginActivity permission success");
            }
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        Log.d("johnson", "NewLauncherActivity onPause");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        try {
            unregisterReceiver(this.mReceiver);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void createPathIfNeccessary() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Configure.SHOTSCREEN_PATH);
        arrayList.add(Configure.DOWNLOAD_PATH);
        arrayList.add(Configure.PRACTICE_METE);
        arrayList.add(Configure.CAPTURE_NOTE_METE);
        arrayList.add(Configure.GOOD_NOTE_METE);
        arrayList.add(Configure.LESSON_NOTE_METE);
        arrayList.add(Configure.PERSON_NOTE_METE);
        arrayList.add(Configure.COMPOSITION_METE);
        arrayList.add(Configure.DIARY_METE);
        arrayList.add(Configure.TEMP_PHOTO_METE);
        arrayList.add(Configure.LOCAL_PHOTO_METE);
        arrayList.add(Configure.SYNC_PHOTO_METE);
        arrayList.add(Configure.PHOTO_GALLERY_METE);
        arrayList.add(Configure.VOTE_FILE_METE);
        arrayList.add(Configure.GUIDANCE_METE);
        arrayList.add(Configure.LOG_METE);
        arrayList.add(Configure.BATCH_METE);
        arrayList.add(Configure.SHARE_PATH);
        arrayList.add(Configure.NET_FILE_PATH);
        arrayList.add(Configure.NET_MESSAGE_PATH);
        for (int i = 0; i < arrayList.size(); i++) {
            File file = new File((String) arrayList.get(i));
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        this.mHandler.sendEmptyMessage(30);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSuspendWindow2() {
        Log.d("johnson", "addSuspendWindow~");
        try {
            stopService(new Intent(this, (Class<?>) SuspendWindowService.class));
        } catch (Exception e) {
            e.printStackTrace();
        }
        PermissionManager.startServiceByVersion(this, SuspendWindowService.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addCommandService() {
        Log.d("johnson", "addCommandService~");
        try {
            stopService(new Intent(this, (Class<?>) CommandService.class));
        } catch (Exception e) {
            e.printStackTrace();
        }
        PermissionManager.startServiceByVersion(this, CommandService.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkSuspendWindow() {
        if (MoHenApplication.isServiceWork(this, "com.mohen.edu.main.server.SuspendWindowService")) {
            return;
        }
        PermissionManager.startServiceByVersion(this, SuspendWindowService.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkCommandService() {
        if (MoHenApplication.isServiceWork(this, "com.mohen.edu.main.server.CommandService")) {
            return;
        }
        PermissionManager.startServiceByVersion(this, CommandService.class);
    }

    private void removeSuspendWindow() {
        Log.d("johnson", "removeSuspendWindow~");
        try {
            stopService(new Intent(this, (Class<?>) SuspendWindowService.class));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void removeCommandService() {
        Log.d("johnson", "removeSuspendWindow~");
        try {
            stopService(new Intent(this, (Class<?>) CommandService.class));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void initView(Bundle bundle) {
        setupJazziness(JazzyViewPager.TransitionEffect.Tablet);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.launcher_tips_ll);
        this.tips = new ImageView[this.childCount];
        for (int i = 0; i < this.childCount; i++) {
            this.tips[i] = new ImageView(this);
            if (this.isWhiteDay) {
                if (i == 0) {
                    this.tips[i].setImageResource(R.drawable.page_tab_background_sel);
                } else {
                    this.tips[i].setImageResource(R.drawable.page_tab_background_nor);
                }
            } else if (i == 0) {
                this.tips[i].setImageResource(R.drawable.page_tab_background_nor);
            } else {
                this.tips[i].setImageResource(R.drawable.page_tab_background_sel);
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(new ViewGroup.LayoutParams(-2, -2));
            layoutParams.leftMargin = 5;
            layoutParams.rightMargin = 5;
            viewGroup.addView(this.tips[i], layoutParams);
        }
    }

    private void executeLogin() {
        startActivity(new Intent(this, (Class<?>) LoginActivity.class));
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void beginListeningCommand2() {
        if (MoHenApplication.isServiceWork(this, "com.mohen.edu.main.server.RemoteMicphotoServer")) {
            stopService(new Intent(this, (Class<?>) RemoteMicphotoServer.class));
        }
        PermissionManager.startServiceByVersion(this, RemoteMicphotoServer.class);
        if (MoHenApplication.isServiceWork(this, "com.mohen.edu.main.server.SystemSpaceService")) {
            stopService(new Intent(this, (Class<?>) SystemSpaceService.class));
        }
        PermissionManager.startServiceByVersion(this, SystemSpaceService.class);
        if (MoHenApplication.isServiceWork(this, "com.mohen.edu.main.server.CorrectWifiService")) {
            stopService(new Intent(this, (Class<?>) CorrectWifiService.class));
        }
        PermissionManager.startServiceByVersion(this, CorrectWifiService.class);
        if (MoHenApplication.isServiceWork(this, "com.mohen.edu.main.server.CrashLogService")) {
            stopService(new Intent(this, (Class<?>) CrashLogService.class));
        }
        PermissionManager.startServiceByVersion(this, CrashLogService.class);
        if (DevicesModel.getDeviceStyle() == 34) {
            if (MoHenApplication.isServiceWork(this, "com.mohen.edu.main.server.CheckPhoneNumberService")) {
                stopService(new Intent(this, (Class<?>) CheckPhoneNumberService.class));
            }
            PermissionManager.startServiceByVersion(this, CheckPhoneNumberService.class);
        }
        MoHenApplication.moHenSelf.startTimer(this, getMyInfo());
    }

    private void setupJazziness(JazzyViewPager.TransitionEffect transitionEffect) {
        JazzyViewPager jazzyViewPager = (JazzyViewPager) findViewById(R.id.jazzy_pager);
        this.mJazzy = jazzyViewPager;
        jazzyViewPager.setTransitionEffect(transitionEffect);
        this.mJazzy.setAdapter(new MainAdapter());
        this.mJazzy.setCurrentItem(0);
        this.mJazzy.setPageMargin(30);
        this.mJazzy.setOnPageChangeListener(this);
    }

    private class MainAdapter extends PagerAdapter {
        private MainAdapter() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i) {
            View viewInflate;
            View view;
            if (i == 0) {
                viewInflate = LayoutInflater.from(DynamicLauncherActivity.this).inflate(R.layout.dynamic_page_layout_one, viewGroup, false);
                DynamicLauncherActivity.this.llPageOne = (LinearLayout) viewInflate.findViewById(R.id.llPageOne);
                DynamicLauncherActivity.this.rlChatLayout = (RelativeLayout) viewInflate.findViewById(R.id.rlChatLayout);
                Log.d("johnson", "~~~~~~~~wvChatWebView enable is " + WebViewChecker.tryCreateWebView(DynamicLauncherActivity.this.mContext));
                if (WebViewChecker.tryCreateWebView(DynamicLauncherActivity.this.mContext)) {
                    DynamicLauncherActivity.this.wvChatWebview = (CustomWebView) viewInflate.findViewById(R.id.wvChatWebview);
                    DynamicLauncherActivity dynamicLauncherActivity = DynamicLauncherActivity.this;
                    dynamicLauncherActivity.addCustomWebview(dynamicLauncherActivity.rlChatLayout);
                } else {
                    ((TextView) viewInflate.findViewById(R.id.tvWebViewError)).setVisibility(0);
                }
                DynamicLauncherActivity.this.rlNoUseLayout = (RelativeLayout) viewInflate.findViewById(R.id.rlNoUseLayout);
                DynamicLauncherActivity.this.rlLoadingProgress = (RelativeLayout) viewInflate.findViewById(R.id.rlLoadingProgress);
                DynamicLauncherActivity.this.tvProgressHint = (TextView) viewInflate.findViewById(R.id.tvProgressHint);
                DynamicLauncherActivity.this.rlRefresh = (RelativeLayout) viewInflate.findViewById(R.id.rlRefresh);
                DynamicLauncherActivity.this.rlRefresh.setOnClickListener(DynamicLauncherActivity.this);
                DynamicLauncherActivity.this.ivUserPhoto = (ImageView) viewInflate.findViewById(R.id.ivUserPhoto);
                DynamicLauncherActivity.this.tvUserName = (TextView) viewInflate.findViewById(R.id.tvUserName);
                DynamicLauncherActivity.this.ivUserLevel = (ImageView) viewInflate.findViewById(R.id.ivUserLevel);
                DynamicLauncherActivity.this.tvUserLoginRange = (TextView) viewInflate.findViewById(R.id.tvUserRange);
                DynamicLauncherActivity.this.tvUserCls = (TextView) viewInflate.findViewById(R.id.tvUserCls);
                DynamicLauncherActivity.this.tvUserNo = (TextView) viewInflate.findViewById(R.id.tvUserNo);
                DynamicLauncherActivity.this.rlItemOne = (RelativeLayout) viewInflate.findViewById(R.id.rlItemOne);
                DynamicLauncherActivity.this.rlItemTwo = (RelativeLayout) viewInflate.findViewById(R.id.rlItemTwo);
                DynamicLauncherActivity.this.rlItemThree = (RelativeLayout) viewInflate.findViewById(R.id.rlItemThree);
                DynamicLauncherActivity.this.rlItemFour = (RelativeLayout) viewInflate.findViewById(R.id.rlItemFour);
                DynamicLauncherActivity.this.rlItemOne.setOnClickListener(DynamicLauncherActivity.this);
                DynamicLauncherActivity.this.rlItemTwo.setOnClickListener(DynamicLauncherActivity.this);
                DynamicLauncherActivity.this.rlItemThree.setOnClickListener(DynamicLauncherActivity.this);
                DynamicLauncherActivity.this.rlItemFour.setOnClickListener(DynamicLauncherActivity.this);
                DynamicLauncherActivity.this.rlItemOneBack = (RelativeLayout) viewInflate.findViewById(R.id.rlItemOneBack);
                DynamicLauncherActivity.this.rlItemTwoBack = (RelativeLayout) viewInflate.findViewById(R.id.rlItemTwoBack);
                DynamicLauncherActivity.this.rlItemFiveBack = (RelativeLayout) viewInflate.findViewById(R.id.rlItemFiveBack);
                DynamicLauncherActivity.this.rlItemOneBack.setOnClickListener(DynamicLauncherActivity.this);
                DynamicLauncherActivity.this.rlItemTwoBack.setOnClickListener(DynamicLauncherActivity.this);
                DynamicLauncherActivity.this.rlItemFiveBack.setOnClickListener(DynamicLauncherActivity.this);
                DynamicLauncherActivity.this.rlItemThreeBack = (RelativeLayout) viewInflate.findViewById(R.id.rlItemThreeBack);
                DynamicLauncherActivity.this.rlItemFourBack = (RelativeLayout) viewInflate.findViewById(R.id.rlItemFourBack);
                DynamicLauncherActivity.this.rlItemSixBack = (RelativeLayout) viewInflate.findViewById(R.id.rlItemSixBack);
                DynamicLauncherActivity.this.rlItemThreeBack.setOnClickListener(DynamicLauncherActivity.this);
                DynamicLauncherActivity.this.rlItemFourBack.setOnClickListener(DynamicLauncherActivity.this);
                DynamicLauncherActivity.this.rlItemSixBack.setOnClickListener(DynamicLauncherActivity.this);
                DynamicLauncherActivity.this.rlUserInfoOne = (RelativeLayout) viewInflate.findViewById(R.id.rlUserInfoOne);
                DynamicLauncherActivity.this.rlUserInfoOne.setOnClickListener(DynamicLauncherActivity.this);
                DynamicLauncherActivity.this.rlPhone = (RelativeLayout) viewInflate.findViewById(R.id.rlPhoneArea);
                DynamicLauncherActivity.this.ivPhone = (ImageView) viewInflate.findViewById(R.id.ivPhoneIcon);
                DynamicLauncherActivity.this.tvPhone = (TextView) viewInflate.findViewById(R.id.tvPhone);
                DynamicLauncherActivity.this.rlSettings = (RelativeLayout) viewInflate.findViewById(R.id.rlSettingsArea);
                DynamicLauncherActivity.this.ivSettings = (ImageView) viewInflate.findViewById(R.id.ivSettingsIcon);
                DynamicLauncherActivity.this.tvSettings = (TextView) viewInflate.findViewById(R.id.tvSettings);
                DynamicLauncherActivity.this.ivDayNight = (ImageView) viewInflate.findViewById(R.id.ivDayNight);
                DynamicLauncherActivity.this.tvDayNight = (TextView) viewInflate.findViewById(R.id.tvDayNight);
                DynamicLauncherActivity.this.rlPhone.setOnClickListener(DynamicLauncherActivity.this);
                DynamicLauncherActivity.this.rlSettings.setOnClickListener(DynamicLauncherActivity.this);
                DynamicLauncherActivity.this.ivDayNight.setOnClickListener(DynamicLauncherActivity.this);
                DynamicLauncherActivity.this.ivLogo = (ImageView) viewInflate.findViewById(R.id.ivLogo);
                if (MoHenApplication.moHenSelf.getFunctionHideWifiSettings() == 1) {
                    DynamicLauncherActivity.this.rlSettings.setVisibility(8);
                } else {
                    DynamicLauncherActivity.this.rlSettings.setVisibility(0);
                }
                DynamicLauncherActivity.this.btnTest = (Button) viewInflate.findViewById(R.id.btnTestAidl);
                DynamicLauncherActivity.this.btnTest.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.DynamicLauncherActivity.MainAdapter.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Log.d("johnson", "aidl sync click");
                        DynamicLauncherActivity.this.bindControlService();
                    }
                });
                DynamicLauncherActivity.this.rlBubugao = (RelativeLayout) viewInflate.findViewById(R.id.rlBubugao);
                DynamicLauncherActivity.this.tvToBubuGao = (TextView) viewInflate.findViewById(R.id.tvToBubuGao);
                if (DevicesModel.getDeviceStyle() == 41) {
                    DynamicLauncherActivity.this.rlBubugao.setVisibility(8);
                    DynamicLauncherActivity.this.tvToBubuGao.setVisibility(0);
                } else {
                    DynamicLauncherActivity.this.rlBubugao.setVisibility(8);
                    DynamicLauncherActivity.this.tvToBubuGao.setVisibility(8);
                }
                DynamicLauncherActivity.this.tvToBubuGao.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.DynamicLauncherActivity.MainAdapter.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (Configure.isS8HasPermission) {
                            Settings.System.putInt(DynamicLauncherActivity.this.getContentResolver(), "mohen_mode_on", 0);
                            Log.d("johnson", "value is 0, click to bbk");
                            Settings.System.putInt(DynamicLauncherActivity.this.getContentResolver(), "mohen_mode_on", 0);
                            Intent intent = new Intent();
                            intent.setPackage("com.bbk.studyos.launcher");
                            intent.setAction("android.intent.action.MAIN");
                            intent.addCategory("android.intent.category.HOME");
                            intent.addFlags(268435456);
                            DynamicLauncherActivity.this.startActivity(intent);
                        }
                    }
                });
                DynamicLauncherActivity.this.tvSwitchConnect = (TextView) viewInflate.findViewById(R.id.tvSwitchConnect);
                if (DevicesModel.getDeviceStyle() != 41 || Configure.isS8HasPermission) {
                    DynamicLauncherActivity.this.tvSwitchConnect.setVisibility(8);
                } else {
                    DynamicLauncherActivity.this.tvSwitchConnect.setVisibility(8);
                }
                int i2 = Settings.System.getInt(DynamicLauncherActivity.this.getContentResolver(), "mohen_mode_on", 0);
                if (i2 == 0) {
                    DynamicLauncherActivity.this.tvSwitchConnect.setText("连接：" + i2);
                } else {
                    DynamicLauncherActivity.this.tvSwitchConnect.setText("断开连接：" + i2);
                }
                DynamicLauncherActivity.this.tvSwitchConnect.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.DynamicLauncherActivity.MainAdapter.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                    }
                });
                DynamicLauncherActivity dynamicLauncherActivity2 = DynamicLauncherActivity.this;
                dynamicLauncherActivity2.switchPhone(dynamicLauncherActivity2.rlPhone);
                DynamicLauncherActivity.this.loadUserInfo();
                if (MoHenApplication.moHenSelf.getFunctionClassControl() == 0) {
                    if (DynamicLauncherActivity.this.wvChatWebview != null) {
                        DynamicLauncherActivity.this.wvChatWebview.setVisibility(0);
                        DynamicLauncherActivity.this.loadChat();
                    }
                    DynamicLauncherActivity.this.rlNoUseLayout.setVisibility(8);
                } else {
                    if (DynamicLauncherActivity.this.wvChatWebview != null) {
                        DynamicLauncherActivity.this.wvChatWebview.setVisibility(8);
                    }
                    DynamicLauncherActivity.this.rlNoUseLayout.setVisibility(0);
                }
                LogoHelper.setNewLogo(MoHenApplication.moHenSelf.getSettingsLogo(), DynamicLauncherActivity.this.ivLogo, DynamicLauncherActivity.this.isWhiteDay);
            } else {
                if (i != 1) {
                    view = null;
                } else {
                    viewInflate = LayoutInflater.from(DynamicLauncherActivity.this).inflate(R.layout.dynamic_page_layout_two, viewGroup, false);
                    DynamicLauncherActivity.this.ivUserPhotoTwo = (ImageView) viewInflate.findViewById(R.id.ivUserPhotoTwo);
                    DynamicLauncherActivity.this.tvUserNameTwo = (TextView) viewInflate.findViewById(R.id.tvUserNameTwo);
                    DynamicLauncherActivity.this.ivUserLevelTwo = (ImageView) viewInflate.findViewById(R.id.ivUserLevelTwo);
                    DynamicLauncherActivity.this.tvUserLoginRangeTwo = (TextView) viewInflate.findViewById(R.id.tvUserRangeTwo);
                    DynamicLauncherActivity.this.tvUserClsTwo = (TextView) viewInflate.findViewById(R.id.tvUserClsTwo);
                    DynamicLauncherActivity.this.tvUserNoTwo = (TextView) viewInflate.findViewById(R.id.tvUserNoTwo);
                    DynamicLauncherActivity.this.llPageTwo = (LinearLayout) viewInflate.findViewById(R.id.llPageTwo);
                    DynamicLauncherActivity.this.rlSuitang = (RelativeLayout) viewInflate.findViewById(R.id.rlSuitang);
                    DynamicLauncherActivity.this.rlPersonLearn = (RelativeLayout) viewInflate.findViewById(R.id.rlPersonLearn);
                    DynamicLauncherActivity.this.rlErrorBook = (RelativeLayout) viewInflate.findViewById(R.id.rlErrorBook);
                    DynamicLauncherActivity.this.rlResource = (RelativeLayout) viewInflate.findViewById(R.id.rlResource);
                    DynamicLauncherActivity.this.rlBox = (RelativeLayout) viewInflate.findViewById(R.id.rlBox);
                    DynamicLauncherActivity.this.rlPhoto = (RelativeLayout) viewInflate.findViewById(R.id.rlPhoto);
                    DynamicLauncherActivity.this.rlPlay = (RelativeLayout) viewInflate.findViewById(R.id.rlPlay);
                    DynamicLauncherActivity.this.ivPlay = (ImageView) viewInflate.findViewById(R.id.ivPlay);
                    DynamicLauncherActivity.this.rlSet = (RelativeLayout) viewInflate.findViewById(R.id.rlSet);
                    DynamicLauncherActivity.this.rlSuitang.setOnClickListener(DynamicLauncherActivity.this);
                    DynamicLauncherActivity.this.rlPersonLearn.setOnClickListener(DynamicLauncherActivity.this);
                    DynamicLauncherActivity.this.rlErrorBook.setOnClickListener(DynamicLauncherActivity.this);
                    DynamicLauncherActivity.this.rlResource.setOnClickListener(DynamicLauncherActivity.this);
                    DynamicLauncherActivity.this.rlBox.setOnClickListener(DynamicLauncherActivity.this);
                    DynamicLauncherActivity.this.rlPhoto.setOnClickListener(DynamicLauncherActivity.this);
                    DynamicLauncherActivity.this.rlPlay.setOnClickListener(DynamicLauncherActivity.this);
                    DynamicLauncherActivity.this.rlSet.setOnClickListener(DynamicLauncherActivity.this);
                    DynamicLauncherActivity.this.rlUserInfoTwo = (RelativeLayout) viewInflate.findViewById(R.id.rlUserInfoTwo);
                    DynamicLauncherActivity.this.rlUserInfoTwo.setOnClickListener(DynamicLauncherActivity.this);
                    DynamicLauncherActivity.this.ivSuitang = (ImageView) viewInflate.findViewById(R.id.ivSuitang);
                    DynamicLauncherActivity.this.tvSuitang = (TextView) viewInflate.findViewById(R.id.tvSuitang);
                    DynamicLauncherActivity.this.tvSuitangDesc = (TextView) viewInflate.findViewById(R.id.tvSuitangDesc);
                    DynamicLauncherActivity.this.tvPersonLearn = (TextView) viewInflate.findViewById(R.id.tvPersonLearn);
                    DynamicLauncherActivity.this.tvPersonLearnDesc = (TextView) viewInflate.findViewById(R.id.tvPersonLearnDesc);
                    DynamicLauncherActivity.this.ivErrorBook = (ImageView) viewInflate.findViewById(R.id.ivErrorBook);
                    DynamicLauncherActivity.this.tvErrorBook = (TextView) viewInflate.findViewById(R.id.tvErrorBook);
                    DynamicLauncherActivity.this.tvErrorBookDesc = (TextView) viewInflate.findViewById(R.id.tvErrorBookDesc);
                    DynamicLauncherActivity.this.tvResource = (TextView) viewInflate.findViewById(R.id.tvResource);
                    DynamicLauncherActivity.this.tvResourceDesc = (TextView) viewInflate.findViewById(R.id.tvResourceDesc);
                    DynamicLauncherActivity.this.tvBox = (TextView) viewInflate.findViewById(R.id.tvBox);
                    DynamicLauncherActivity.this.tvBoxDesc = (TextView) viewInflate.findViewById(R.id.tvBoxDesc);
                    DynamicLauncherActivity.this.tvPhoto = (TextView) viewInflate.findViewById(R.id.tvPhoto);
                    DynamicLauncherActivity.this.tvPhotoDesc = (TextView) viewInflate.findViewById(R.id.tvPhotoDesc);
                    DynamicLauncherActivity.this.tvPlay = (TextView) viewInflate.findViewById(R.id.tvPlay);
                    DynamicLauncherActivity.this.tvPlayDesc = (TextView) viewInflate.findViewById(R.id.tvPlayDesc);
                    DynamicLauncherActivity.this.tvSet = (TextView) viewInflate.findViewById(R.id.tvSetTitle);
                    DynamicLauncherActivity.this.tvSetDesc = (TextView) viewInflate.findViewById(R.id.tvSetDesc);
                    DynamicLauncherActivity.this.rlPhoneTwo = (RelativeLayout) viewInflate.findViewById(R.id.rlPhoneAreaTwo);
                    DynamicLauncherActivity.this.ivPhoneTwo = (ImageView) viewInflate.findViewById(R.id.ivPhoneIconTwo);
                    DynamicLauncherActivity.this.tvPhoneTwo = (TextView) viewInflate.findViewById(R.id.tvPhoneTwo);
                    DynamicLauncherActivity.this.rlSettingsTwo = (RelativeLayout) viewInflate.findViewById(R.id.rlSettingsAreaTwo);
                    DynamicLauncherActivity.this.ivSettingsTwo = (ImageView) viewInflate.findViewById(R.id.ivSettingsIconTwo);
                    DynamicLauncherActivity.this.tvSettingsTwo = (TextView) viewInflate.findViewById(R.id.tvSettingsTwo);
                    DynamicLauncherActivity.this.ivDayNightTwo = (ImageView) viewInflate.findViewById(R.id.ivDayNightTwo);
                    DynamicLauncherActivity.this.tvDayNightTwo = (TextView) viewInflate.findViewById(R.id.tvDayNightTwo);
                    DynamicLauncherActivity.this.rlPhoneTwo.setOnClickListener(DynamicLauncherActivity.this);
                    DynamicLauncherActivity.this.rlSettingsTwo.setOnClickListener(DynamicLauncherActivity.this);
                    DynamicLauncherActivity.this.ivDayNightTwo.setOnClickListener(DynamicLauncherActivity.this);
                    DynamicLauncherActivity.this.rlBubugaoTwo = (RelativeLayout) viewInflate.findViewById(R.id.rlBubugaoTwo);
                    DynamicLauncherActivity.this.tvBubuGaoTwo = (TextView) viewInflate.findViewById(R.id.tvToBubuGaoTwo);
                    if (DevicesModel.getDeviceStyle() == 41) {
                        DynamicLauncherActivity.this.rlBubugaoTwo.setVisibility(8);
                        DynamicLauncherActivity.this.tvBubuGaoTwo.setVisibility(0);
                    } else {
                        DynamicLauncherActivity.this.rlBubugaoTwo.setVisibility(8);
                        DynamicLauncherActivity.this.tvBubuGaoTwo.setVisibility(8);
                    }
                    DynamicLauncherActivity.this.tvBubuGaoTwo.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.DynamicLauncherActivity.MainAdapter.4
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            if (Configure.isS8HasPermission) {
                                Settings.System.putInt(DynamicLauncherActivity.this.getContentResolver(), "mohen_mode_on", 0);
                                Log.d("johnson", "value is 0, click to bbk");
                                Settings.System.putInt(DynamicLauncherActivity.this.getContentResolver(), "mohen_mode_on", 0);
                                Intent intent = new Intent();
                                intent.setPackage("com.bbk.studyos.launcher");
                                intent.setAction("android.intent.action.MAIN");
                                intent.addCategory("android.intent.category.HOME");
                                intent.addFlags(268435456);
                                DynamicLauncherActivity.this.startActivity(intent);
                            }
                        }
                    });
                    if (MoHenApplication.moHenSelf.getFunctionHideWifiSettings() == 1) {
                        DynamicLauncherActivity.this.rlSettingsTwo.setVisibility(8);
                    } else {
                        DynamicLauncherActivity.this.rlSettingsTwo.setVisibility(0);
                    }
                    DynamicLauncherActivity dynamicLauncherActivity3 = DynamicLauncherActivity.this;
                    dynamicLauncherActivity3.switchPhone(dynamicLauncherActivity3.rlPhoneTwo);
                    DynamicLauncherActivity.this.loadUserInfo();
                    DynamicLauncherActivity.this.switchAllBackground();
                    DynamicLauncherActivity.this.switchMainView();
                    DynamicLauncherActivity.this.switchModule();
                }
                viewGroup.addView(view);
                DynamicLauncherActivity.this.mJazzy.setObjectForPosition(view, i);
                return view;
            }
            view = viewInflate;
            viewGroup.addView(view);
            DynamicLauncherActivity.this.mJazzy.setObjectForPosition(view, i);
            return view;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView(DynamicLauncherActivity.this.mJazzy.findViewFromObject(i));
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return DynamicLauncherActivity.this.childCount;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            if (view instanceof OutlineContainer) {
                return ((OutlineContainer) view).getChildAt(0) == obj;
            }
            return view == obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addCustomWebview(RelativeLayout relativeLayout) {
        CustomWebView customWebView = new CustomWebView(this);
        this.wvChatWebview = customWebView;
        customWebView.setId(R.id.wvChatWebview);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        int iDp2px = dp2px(this, 25.0f);
        layoutParams.setMargins(iDp2px, iDp2px, iDp2px, iDp2px);
        this.wvChatWebview.setLayoutParams(layoutParams);
        relativeLayout.addView(this.wvChatWebview);
    }

    private int dp2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bindControlService() {
        Log.d("johnson", "aidl sync bind service");
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.mohen.edu.control", "com.mohen.edu.control.service.RegisterReceiverService"));
        bindService(intent, this.serviceConnection, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadUserInfo() {
        TextView textView = this.tvUserName;
        if (textView != null) {
            textView.setText(this.userInfo.getUserName());
        }
        TextView textView2 = this.tvUserCls;
        if (textView2 != null) {
            textView2.setText(this.userInfo.getUserClassName());
        }
        TextView textView3 = this.tvUserNo;
        if (textView3 != null) {
            textView3.setText(this.userInfo.getUserNumber());
        }
        TextView textView4 = this.tvUserNameTwo;
        if (textView4 != null) {
            textView4.setText(this.userInfo.getUserName());
        }
        TextView textView5 = this.tvUserClsTwo;
        if (textView5 != null) {
            textView5.setText(this.userInfo.getUserClassName());
        }
        TextView textView6 = this.tvUserNoTwo;
        if (textView6 != null) {
            textView6.setText(this.userInfo.getUserNumber());
        }
        updateLoginRange();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateLoginRange() {
        if (MoHenApplication.moHenSelf.getStudentLoginRange() == 1) {
            TextView textView = this.tvUserLoginRange;
            if (textView != null) {
                textView.setText(getString(R.string.login_range_new_home));
            }
            TextView textView2 = this.tvUserLoginRangeTwo;
            if (textView2 != null) {
                textView2.setText(getString(R.string.login_range_new_home));
            }
            this.isInSchool = false;
            return;
        }
        TextView textView3 = this.tvUserLoginRange;
        if (textView3 != null) {
            textView3.setText(getString(R.string.login_range_new_school));
        }
        TextView textView4 = this.tvUserLoginRangeTwo;
        if (textView4 != null) {
            textView4.setText(getString(R.string.login_range_new_school));
        }
        if (!this.isInSchool) {
            loadChat();
        }
        this.isInSchool = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void switchPhone(View view) {
        if (DevicesModel.getDeviceStyle() == 34) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadChat() {
        if (this.wvChatWebview == null) {
            return;
        }
        if (!this.hasInitWebView) {
            initWebView();
            this.hasInitWebView = true;
        }
        if (ToolsUtil.networkIsAvaliable(this.mContext)) {
            Log.d("johnson", "user baseurl is " + ImportantUrl.getActualAddressPreURL());
            String str = ImportantUrl.getActualAddressPreURL().substring(0, ImportantUrl.getActualAddressPreURL().lastIndexOf("home")) + "home/chat2/?" + getChatUrlParams(this.userInfo.getUserKey()) + "#/app/group";
            if (!str.startsWith("https")) {
                StringUtil.isContainIp(str);
            }
            Log.d("johnson", "class group url is " + str);
            this.wvChatWebview.loadUrl(str);
            this.rlLoadingProgress.setVisibility(0);
            return;
        }
        Toast.makeText(this, "系统网络异常，无法加载班级消息", 0).show();
        RelativeLayout relativeLayout = this.rlRefresh;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void switchAllBackground() {
        if (this.isWhiteDay) {
            RelativeLayout relativeLayout = this.rlLauncherMainBackground;
            if (relativeLayout != null) {
                relativeLayout.setBackgroundResource(R.mipmap.launcher_background);
            }
            LinearLayout linearLayout = this.llPageOne;
            if (linearLayout != null) {
                linearLayout.setBackgroundColor(getResources().getColor(R.color.transparent));
            }
            LinearLayout linearLayout2 = this.llPageTwo;
            if (linearLayout2 != null) {
                linearLayout2.setBackgroundColor(getResources().getColor(R.color.transparent));
            }
            TextView textView = this.tvUserName;
            if (textView != null) {
                textView.setTextColor(getResources().getColor(R.color.black));
            }
            TextView textView2 = this.tvUserCls;
            if (textView2 != null) {
                textView2.setTextColor(getResources().getColor(R.color.black));
            }
            TextView textView3 = this.tvUserNo;
            if (textView3 != null) {
                textView3.setTextColor(getResources().getColor(R.color.black));
            }
            TextView textView4 = this.tvUserNameTwo;
            if (textView4 != null) {
                textView4.setTextColor(getResources().getColor(R.color.black));
            }
            TextView textView5 = this.tvUserClsTwo;
            if (textView5 != null) {
                textView5.setTextColor(getResources().getColor(R.color.black));
            }
            TextView textView6 = this.tvUserNoTwo;
            if (textView6 != null) {
                textView6.setTextColor(getResources().getColor(R.color.black));
            }
            RelativeLayout relativeLayout2 = this.rlSuitang;
            if (relativeLayout2 != null) {
                relativeLayout2.setBackgroundResource(R.drawable.two_page_item_background_one);
            }
            RelativeLayout relativeLayout3 = this.rlPersonLearn;
            if (relativeLayout3 != null) {
                relativeLayout3.setBackgroundResource(R.drawable.two_page_item_background_two);
            }
            RelativeLayout relativeLayout4 = this.rlErrorBook;
            if (relativeLayout4 != null) {
                relativeLayout4.setBackgroundResource(R.drawable.two_page_item_background_three);
            }
            RelativeLayout relativeLayout5 = this.rlResource;
            if (relativeLayout5 != null) {
                relativeLayout5.setBackgroundResource(R.drawable.two_page_item_background_four);
            }
            RelativeLayout relativeLayout6 = this.rlBox;
            if (relativeLayout6 != null) {
                relativeLayout6.setBackgroundResource(R.drawable.two_page_item_background_five);
            }
            RelativeLayout relativeLayout7 = this.rlPhoto;
            if (relativeLayout7 != null) {
                relativeLayout7.setBackgroundResource(R.drawable.two_page_item_background_six);
            }
            RelativeLayout relativeLayout8 = this.rlPlay;
            if (relativeLayout8 != null) {
                relativeLayout8.setBackgroundResource(R.drawable.two_page_item_background_seven);
            }
            RelativeLayout relativeLayout9 = this.rlSet;
            if (relativeLayout9 != null) {
                relativeLayout9.setBackgroundResource(R.drawable.two_page_item_background_eight);
            }
            TextView textView7 = this.tvSuitang;
            if (textView7 != null) {
                textView7.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView8 = this.tvPersonLearn;
            if (textView8 != null) {
                textView8.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView9 = this.tvErrorBook;
            if (textView9 != null) {
                textView9.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView10 = this.tvResource;
            if (textView10 != null) {
                textView10.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView11 = this.tvBox;
            if (textView11 != null) {
                textView11.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView12 = this.tvPhoto;
            if (textView12 != null) {
                textView12.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView13 = this.tvPlay;
            if (textView13 != null) {
                textView13.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView14 = this.tvSet;
            if (textView14 != null) {
                textView14.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView15 = this.tvSuitangDesc;
            if (textView15 != null) {
                textView15.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView16 = this.tvPersonLearnDesc;
            if (textView16 != null) {
                textView16.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView17 = this.tvErrorBookDesc;
            if (textView17 != null) {
                textView17.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView18 = this.tvResourceDesc;
            if (textView18 != null) {
                textView18.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView19 = this.tvBoxDesc;
            if (textView19 != null) {
                textView19.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView20 = this.tvPhotoDesc;
            if (textView20 != null) {
                textView20.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView21 = this.tvPlayDesc;
            if (textView21 != null) {
                textView21.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView22 = this.tvSetDesc;
            if (textView22 != null) {
                textView22.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            ImageView imageView = this.ivPhone;
            if (imageView != null) {
                imageView.setImageResource(R.mipmap.user_phone_pic_day);
            }
            TextView textView23 = this.tvPhone;
            if (textView23 != null) {
                textView23.setTextColor(getResources().getColor(R.color.black));
            }
            ImageView imageView2 = this.ivSettings;
            if (imageView2 != null) {
                imageView2.setImageResource(R.mipmap.launcher_settings_icon_day);
            }
            TextView textView24 = this.tvSettings;
            if (textView24 != null) {
                textView24.setTextColor(getResources().getColor(R.color.black));
            }
            ImageView imageView3 = this.ivDayNight;
            if (imageView3 != null) {
                imageView3.setImageResource(R.mipmap.status_day);
            }
            TextView textView25 = this.tvDayNight;
            if (textView25 != null) {
                textView25.setVisibility(0);
            }
            ImageView imageView4 = this.ivPhoneTwo;
            if (imageView4 != null) {
                imageView4.setImageResource(R.mipmap.user_phone_pic_day);
            }
            TextView textView26 = this.tvPhoneTwo;
            if (textView26 != null) {
                textView26.setTextColor(getResources().getColor(R.color.black));
            }
            ImageView imageView5 = this.ivSettingsTwo;
            if (imageView5 != null) {
                imageView5.setImageResource(R.mipmap.launcher_settings_icon_day);
            }
            TextView textView27 = this.tvSettingsTwo;
            if (textView27 != null) {
                textView27.setTextColor(getResources().getColor(R.color.black));
            }
            ImageView imageView6 = this.ivDayNightTwo;
            if (imageView6 != null) {
                imageView6.setImageResource(R.mipmap.status_day);
            }
            TextView textView28 = this.tvDayNightTwo;
            if (textView28 != null) {
                textView28.setVisibility(0);
                return;
            }
            return;
        }
        RelativeLayout relativeLayout10 = this.rlLauncherMainBackground;
        if (relativeLayout10 != null) {
            relativeLayout10.setBackgroundColor(getResources().getColor(R.color.launcher_background_night));
        }
        LinearLayout linearLayout3 = this.llPageOne;
        if (linearLayout3 != null) {
            linearLayout3.setBackgroundColor(getResources().getColor(R.color.launcher_background_night));
        }
        LinearLayout linearLayout4 = this.llPageTwo;
        if (linearLayout4 != null) {
            linearLayout4.setBackgroundColor(getResources().getColor(R.color.launcher_background_night));
        }
        TextView textView29 = this.tvUserName;
        if (textView29 != null) {
            textView29.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView30 = this.tvUserCls;
        if (textView30 != null) {
            textView30.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView31 = this.tvUserNo;
        if (textView31 != null) {
            textView31.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView32 = this.tvUserNameTwo;
        if (textView32 != null) {
            textView32.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView33 = this.tvUserClsTwo;
        if (textView33 != null) {
            textView33.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView34 = this.tvUserNoTwo;
        if (textView34 != null) {
            textView34.setTextColor(getResources().getColor(R.color.white));
        }
        RelativeLayout relativeLayout11 = this.rlSuitang;
        if (relativeLayout11 != null) {
            relativeLayout11.setBackgroundResource(R.drawable.two_page_item_background_one_night);
        }
        RelativeLayout relativeLayout12 = this.rlPersonLearn;
        if (relativeLayout12 != null) {
            relativeLayout12.setBackgroundResource(R.drawable.two_page_item_background_two_night);
        }
        RelativeLayout relativeLayout13 = this.rlErrorBook;
        if (relativeLayout13 != null) {
            relativeLayout13.setBackgroundResource(R.drawable.two_page_item_background_three_night);
        }
        RelativeLayout relativeLayout14 = this.rlResource;
        if (relativeLayout14 != null) {
            relativeLayout14.setBackgroundResource(R.drawable.two_page_item_background_four_night);
        }
        RelativeLayout relativeLayout15 = this.rlBox;
        if (relativeLayout15 != null) {
            relativeLayout15.setBackgroundResource(R.drawable.two_page_item_background_five_night);
        }
        RelativeLayout relativeLayout16 = this.rlPhoto;
        if (relativeLayout16 != null) {
            relativeLayout16.setBackgroundResource(R.drawable.two_page_item_background_six_night);
        }
        RelativeLayout relativeLayout17 = this.rlPlay;
        if (relativeLayout17 != null) {
            relativeLayout17.setBackgroundResource(R.drawable.two_page_item_background_seven_night);
        }
        RelativeLayout relativeLayout18 = this.rlSet;
        if (relativeLayout18 != null) {
            relativeLayout18.setBackgroundResource(R.drawable.two_page_item_background_eight_night);
        }
        TextView textView35 = this.tvSuitang;
        if (textView35 != null) {
            textView35.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView36 = this.tvPersonLearn;
        if (textView36 != null) {
            textView36.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView37 = this.tvErrorBook;
        if (textView37 != null) {
            textView37.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView38 = this.tvResource;
        if (textView38 != null) {
            textView38.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView39 = this.tvBox;
        if (textView39 != null) {
            textView39.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView40 = this.tvPhoto;
        if (textView40 != null) {
            textView40.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView41 = this.tvPlay;
        if (textView41 != null) {
            textView41.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView42 = this.tvSet;
        if (textView42 != null) {
            textView42.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView43 = this.tvSuitangDesc;
        if (textView43 != null) {
            textView43.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView44 = this.tvPersonLearnDesc;
        if (textView44 != null) {
            textView44.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView45 = this.tvErrorBookDesc;
        if (textView45 != null) {
            textView45.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView46 = this.tvResourceDesc;
        if (textView46 != null) {
            textView46.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView47 = this.tvBoxDesc;
        if (textView47 != null) {
            textView47.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView48 = this.tvPhotoDesc;
        if (textView48 != null) {
            textView48.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView49 = this.tvPlayDesc;
        if (textView49 != null) {
            textView49.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView50 = this.tvSetDesc;
        if (textView50 != null) {
            textView50.setTextColor(getResources().getColor(R.color.white));
        }
        ImageView imageView7 = this.ivPhone;
        if (imageView7 != null) {
            imageView7.setImageResource(R.mipmap.user_phone_pic_night);
        }
        TextView textView51 = this.tvPhone;
        if (textView51 != null) {
            textView51.setTextColor(getResources().getColor(R.color.white));
        }
        ImageView imageView8 = this.ivSettings;
        if (imageView8 != null) {
            imageView8.setImageResource(R.mipmap.launcher_settings_icon_night);
        }
        TextView textView52 = this.tvSettings;
        if (textView52 != null) {
            textView52.setTextColor(getResources().getColor(R.color.white));
        }
        ImageView imageView9 = this.ivDayNight;
        if (imageView9 != null) {
            imageView9.setImageResource(R.mipmap.status_night);
        }
        TextView textView53 = this.tvDayNight;
        if (textView53 != null) {
            textView53.setVisibility(8);
        }
        ImageView imageView10 = this.ivPhoneTwo;
        if (imageView10 != null) {
            imageView10.setImageResource(R.mipmap.user_phone_pic_night);
        }
        TextView textView54 = this.tvPhoneTwo;
        if (textView54 != null) {
            textView54.setTextColor(getResources().getColor(R.color.white));
        }
        ImageView imageView11 = this.ivSettingsTwo;
        if (imageView11 != null) {
            imageView11.setImageResource(R.mipmap.launcher_settings_icon_night);
        }
        TextView textView55 = this.tvSettingsTwo;
        if (textView55 != null) {
            textView55.setTextColor(getResources().getColor(R.color.white));
        }
        ImageView imageView12 = this.ivDayNightTwo;
        if (imageView12 != null) {
            imageView12.setImageResource(R.mipmap.status_night);
        }
        TextView textView56 = this.tvDayNightTwo;
        if (textView56 != null) {
            textView56.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void switchMainView() {
        if (MoHenApplication.moHenSelf.getSettingsLogo() == 14) {
            ImageView imageView = this.ivPlay;
            if (imageView != null) {
                imageView.setImageResource(R.mipmap.icon_wen);
            }
            TextView textView = this.tvPlay;
            if (textView != null) {
                textView.setText("问学");
            }
            TextView textView2 = this.tvPlayDesc;
            if (textView2 != null) {
                textView2.setText("问学习、问生活、问人生");
                return;
            }
            return;
        }
        ImageView imageView2 = this.ivPlay;
        if (imageView2 != null) {
            imageView2.setImageResource(R.mipmap.icon_play);
        }
        TextView textView3 = this.tvPlay;
        if (textView3 != null) {
            textView3.setText(getString(R.string.player_title));
        }
        TextView textView4 = this.tvPlayDesc;
        if (textView4 != null) {
            textView4.setText(getString(R.string.player_desc));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void switchModule() {
        BaseActivity.VideoSwitchType videoSwitchType = getVideoSwitchType();
        if (videoSwitchType == BaseActivity.VideoSwitchType.NOT_ALLOW_VIDEO || videoSwitchType == BaseActivity.VideoSwitchType.ALLOW_HIGH_LEVEL) {
            this.ivSuitang.setImageResource(R.mipmap.icon_buyiyang);
            this.tvSuitang.setText(getString(R.string.nineold_not_same));
            this.tvSuitangDesc.setText(getString(R.string.not_same_video_desc));
            this.ivErrorBook.setImageResource(R.mipmap.icon_error);
            this.tvErrorBook.setText(getString(R.string.review_title));
            this.tvErrorBookDesc.setText(getString(R.string.review_desc));
            return;
        }
        if (videoSwitchType == BaseActivity.VideoSwitchType.ALLOW_LOW_LEVEL) {
            this.ivSuitang.setImageResource(R.mipmap.page_item_sync_learn);
            this.tvSuitang.setText(getString(R.string.video_sync_learn));
            this.tvSuitangDesc.setText(getString(R.string.video_sync_learn_desc));
            this.ivErrorBook.setImageResource(R.mipmap.page_item_accurate_learn);
            this.tvErrorBook.setText(getString(R.string.video_accurate_learn));
            this.tvErrorBookDesc.setText(getString(R.string.video_accurate_learn_desc));
        }
    }

    private void initWebView() {
        WebSettings settings = this.wvChatWebview.getSettings();
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptEnabled(true);
        settings.setPluginState(WebSettings.PluginState.ON);
        settings.setUseWideViewPort(true);
        settings.setAllowFileAccess(true);
        settings.setLoadWithOverviewMode(true);
        settings.setCacheMode(2);
        settings.setCacheMode(-1);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(0);
        }
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        CustomWebView.setWebContentsDebuggingEnabled(true);
        this.wvChatWebview.addJavascriptInterface(this.mJsBridge, "bridge");
        this.wvChatWebview.clearCache(true);
        this.wvChatWebview.clearHistory();
        this.wvChatWebview.setWebChromeClient(new WebChromeClient() { // from class: com.mohen.edu.main.DynamicLauncherActivity.4
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                Log.d("johnson", "newProgress is " + i);
                if (i == 100) {
                    DynamicLauncherActivity.this.rlLoadingProgress.setVisibility(8);
                    if (DynamicLauncherActivity.this.rlRefresh != null) {
                        DynamicLauncherActivity.this.rlRefresh.setVisibility(8);
                    }
                    if (DynamicLauncherActivity.this.needRefreshWebView) {
                        DynamicLauncherActivity.this.callJs("reload", null, null);
                        DynamicLauncherActivity.this.needRefreshWebView = false;
                        return;
                    }
                    return;
                }
                DynamicLauncherActivity.this.tvProgressHint.setText(DynamicLauncherActivity.this.getString(R.string.chat_load_progress, new Object[]{i + "%"}));
            }
        });
        this.wvChatWebview.setWebViewClient(new WebViewClient() { // from class: com.mohen.edu.main.DynamicLauncherActivity.5
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
                Log.d("johnson", "onReceiverError:" + i + ", description is " + str + ", url is " + str2);
                DynamicLauncherActivity.this.rlLoadingProgress.setVisibility(8);
                DynamicLauncherActivity.this.rlRefresh.setVisibility(0);
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                DynamicLauncherActivity.this.rlLoadingProgress.setVisibility(8);
            }
        });
    }

    public void callOpenClassGroup(String str) {
        if (ToolsUtil.networkIsAvaliable(this)) {
            Intent intent = new Intent();
            intent.putExtra(ClassGroupActivity.KEY_SHOW, false);
            intent.putExtra("gid", str);
            intent.setClass(this, ClassGroupActivity.class);
            startActivity(intent);
            return;
        }
        Toast.makeText(this, "检查到系统网络异常，请先连接网络", 0).show();
    }

    public void callOpenClassGroupWithMsg(JSONObject jSONObject) {
        String string = jSONObject.getString("gid");
        Intent intent = new Intent();
        intent.putExtra(ClassGroupActivity.KEY_SHOW, false);
        intent.putExtra("gid", string);
        intent.putExtra(ClassGroupActivity.KEY_MSG, jSONObject.toString());
        intent.setClass(this, ClassGroupActivity.class);
        startActivity(intent);
    }

    public void callJs(final String str, final String str2, final String str3) {
        Log.d("johnson", "ViewPagerLauncher callJs " + str);
        CustomWebView customWebView = this.wvChatWebview;
        if (customWebView != null) {
            customWebView.post(new Runnable() { // from class: com.mohen.edu.main.DynamicLauncherActivity.6
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        DynamicLauncherActivity.this.wvChatWebview.loadUrl(BridgeUtil.JAVASCRIPT_STR + str + "('" + str2 + "','" + str3 + "')");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    public void openClassGroupError() {
        this.mHandler.sendEmptyMessage(3);
    }

    private String getChatUrlParams(String str) {
        RequestParams requestParams = new RequestParams();
        requestParams.add("key", str);
        requestParams.add("openType", LatexConstant.Num_2);
        requestParams.add("devid", "");
        return requestParams.toString();
    }

    private void setTipsFocus(int i) {
        int i2 = 0;
        if (this.isWhiteDay) {
            while (i2 < this.childCount) {
                if (i2 == i) {
                    this.tips[i2].setImageResource(R.drawable.page_tab_background_sel);
                } else {
                    this.tips[i2].setImageResource(R.drawable.page_tab_background_nor);
                }
                i2++;
            }
            return;
        }
        while (i2 < this.childCount) {
            if (i2 == i) {
                this.tips[i2].setImageResource(R.drawable.page_tab_background_nor);
            } else {
                this.tips[i2].setImageResource(R.drawable.page_tab_background_sel);
            }
            i2++;
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == R.id.rlSettingsArea || view.getId() == R.id.rlSettingsAreaTwo || view.getId() == R.id.rlSettingsAreaThree) {
            if (DevicesModel.isOurControlSystem()) {
                startActivity(new Intent("android.settings.WIFI_SETTINGS"));
                return;
            }
            if (MoHenApplication.moHenSelf.isControlLing()) {
                startActivity(new Intent("android.settings.WIFI_SETTINGS"));
                return;
            }
            if (MoHenApplication.moHenSelf.isControlHand()) {
                if (DevicesModel.getDeviceStyle() == 32) {
                    startActivity(new Intent("android.settings.WIFI_SETTINGS"));
                    return;
                } else {
                    MoHenApplication.moHenSelf.startDefineApplication(Configure.HAND_SETTINGS[0], Configure.HAND_SETTINGS[1], false);
                    return;
                }
            }
            startActivity(new Intent("android.settings.WIFI_SETTINGS"));
            return;
        }
        if (view.getId() == R.id.rlPhoneArea || view.getId() == R.id.rlPhoneAreaTwo || view.getId() == R.id.rlPhoneAreaThree) {
            Log.d("johnson", "will switch to phone activity");
            startActivity(new Intent(this, (Class<?>) PhoneMainActivity.class));
            return;
        }
        if (view.getId() == R.id.ivDayNight || view.getId() == R.id.ivDayNightTwo || view.getId() == R.id.ivDayNightThree) {
            this.isWhiteDay = !this.isWhiteDay;
            switchAllBackground();
            setTipsFocus(this.pageIndex);
            LogoHelper.setNewLogo(MoHenApplication.moHenSelf.getSettingsLogo(), this.ivLogo, this.isWhiteDay);
            if (this.isWhiteDay) {
                ProtectedEyesUtils.setUIModel(0);
            } else {
                ProtectedEyesUtils.setUIModel(1);
            }
            this.mManager.updateUserUIMode(this, this.userInfo.getUserKey(), 0);
            return;
        }
        clickMenu(view);
    }

    private void clickMenu(View view) {
        if (view.getId() == R.id.rlRefresh) {
            this.wvChatWebview.setVisibility(0);
            this.rlRefresh.setVisibility(8);
            loadChat();
            return;
        }
        if (view.getId() == R.id.rlItemOne || view.getId() == R.id.rlItemOneBack) {
            MoHenApplication.hookWebView();
            MoHenPractice.init(this, "", ImportantUrl.getActualAddressPreURL(), getMyInfo().getUserKey(), getMyInfo().getUserId(), getMyInfo().getUserName(), getMyInfo().getUserSchool(), DevicesModel.getDeviceStyle(), DevicesModel.isUseFingerWrite(this.mContext, DevicesModel.getDeviceStyle()), Configure.isOldVersion, MoHenApplication.moHenSelf.isControlHand()).startNewPractice(true);
            return;
        }
        if (view.getId() == R.id.rlItemTwo || view.getId() == R.id.rlItemTwoBack) {
            MoHenApplication.hookWebView();
            MoHenPractice.init(this, "", ImportantUrl.getActualAddressPreURL(), getMyInfo().getUserKey(), getMyInfo().getUserId(), getMyInfo().getUserName(), getMyInfo().getUserSchool(), DevicesModel.getDeviceStyle(), DevicesModel.isUseFingerWrite(this.mContext, DevicesModel.getDeviceStyle()), Configure.isOldVersion, MoHenApplication.moHenSelf.isControlHand()).startNewPractice(false);
            return;
        }
        if (view.getId() == R.id.rlItemThree || view.getId() == R.id.rlItemThreeBack) {
            if (MoHenApplication.moHenSelf.isControlLing()) {
                BroadcastUtil.sendBroadcast(this, Configure.BroadcastKey.LING_CHUANG_ACTION_HOME);
            }
            if (Configure.isOldVersion) {
                startActivity(new Intent(this, (Class<?>) NewInformationActivity.class));
                return;
            }
            MoHenApplication.hookWebView();
            MoHenPractice moHenPracticeInit = MoHenPractice.init(this, "", ImportantUrl.getActualAddressPreURL(), getMyInfo().getUserKey(), getMyInfo().getUserId(), getMyInfo().getUserName(), getMyInfo().getUserSchool(), DevicesModel.getDeviceStyle(), DevicesModel.isUseFingerWrite(this.mContext, DevicesModel.getDeviceStyle()), Configure.isOldVersion, MoHenApplication.moHenSelf.isControlHand());
            moHenPracticeInit.startSuiTangList();
            moHenPracticeInit.setPracticeShowPenSettingsCallback(new MoHenPractice.PracticeShowPenSettingsCallback() { // from class: com.mohen.edu.main.DynamicLauncherActivity.7
                @Override // com.mohen.practice.MoHenPractice.PracticeShowPenSettingsCallback
                public void callShowPenSettings(View view2, InkView inkView) {
                    Log.d("johnson", "practice module call show pen settings");
                    MoHenApplication.moHenSelf.setView(view2);
                    MoHenApplication.moHenSelf.setInkView(inkView);
                    DynamicLauncherActivity.this.showPenSettingsWindow();
                }

                @Override // com.mohen.practice.MoHenPractice.PracticeShowPenSettingsCallback
                public void onPause() {
                    DynamicLauncherActivity.this.runOnUiThread(new Runnable() { // from class: com.mohen.edu.main.DynamicLauncherActivity.7.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (DynamicLauncherActivity.this.penSettingsWindow == null || !DynamicLauncherActivity.this.penSettingsWindow.isShowing()) {
                                return;
                            }
                            DynamicLauncherActivity.this.penSettingsWindow.dismiss();
                        }
                    });
                }
            });
            return;
        }
        if (view.getId() == R.id.rlItemFour || view.getId() == R.id.rlItemFourBack) {
            MoHenApplication.moHenSelf.startDefineApplication(Configure.ASSI_SYSTEM[0], Configure.ASSI_SYSTEM[1], false);
            return;
        }
        if (view.getId() == R.id.rlItemFiveBack) {
            startActivity(new Intent(this, (Class<?>) PaperHomeworkActivity.class));
            return;
        }
        if (view.getId() == R.id.rlItemSixBack) {
            startActivity(new Intent(this, (Class<?>) MicroVideoAccurateActivity.class));
            return;
        }
        if (view.getId() == R.id.rlPersonNote) {
            if (MoHenApplication.moHenSelf.getFunctionRelatedHardware()) {
                parentToast(getString(R.string.limit_function));
                return;
            } else {
                startActivity(new Intent(this, (Class<?>) PersonNoteActivity.class));
                return;
            }
        }
        if (view.getId() == R.id.rlCaptrueNote) {
            if (MoHenApplication.moHenSelf.getFunctionRelatedHardware()) {
                parentToast(getString(R.string.limit_function));
                return;
            }
            Intent intent = new Intent(this, (Class<?>) CaptureNoteActivity.class);
            intent.putExtra("type", 0);
            startActivity(intent);
            return;
        }
        if (view.getId() == R.id.rlSuitang) {
            BaseActivity.VideoSwitchType videoSwitchType = getVideoSwitchType();
            if (videoSwitchType == BaseActivity.VideoSwitchType.NOT_ALLOW_VIDEO || videoSwitchType == BaseActivity.VideoSwitchType.ALLOW_HIGH_LEVEL) {
                if (DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 5) {
                    MohenWebViewActivity.start(this, "http://129.204.60.251:18084/");
                    return;
                } else {
                    startActivity(new Intent(this, (Class<?>) MicroVideoNotSameActivity.class));
                    return;
                }
            }
            if (videoSwitchType == BaseActivity.VideoSwitchType.ALLOW_LOW_LEVEL) {
                startActivity(new Intent(this, (Class<?>) MicroVideoSyncActivity.class));
                return;
            }
            return;
        }
        if (view.getId() == R.id.rlMhVideo) {
            startActivity(new Intent(this, (Class<?>) VideoInfoActivity.class));
            return;
        }
        if (view.getId() == R.id.rlPersonLearn) {
            if (MoHenApplication.moHenSelf.isConnected()) {
                Toast.makeText(this, "上课不允许使用", 0).show();
                return;
            }
            Log.d("johnson", "appHelper is " + AppHelper.isDefineApplication());
            if (AppHelper.isDefineApplication()) {
                Intent intent2 = new Intent();
                intent2.putExtra("url", this.mAppHelper.getNetAddress());
                intent2.putExtra("isErrorBook", false);
                intent2.setClass(this, PersonalLearningActivity.class);
                startActivity(intent2);
                return;
            }
            if (DevicesModel.getDeviceStyle() == 1) {
                parentToast(getString(R.string.limit_function));
                return;
            } else {
                MoHenApplication.moHenSelf.startDefineApplication(Configure.NEW_ERROR_BOOK[0], Configure.NEW_ERROR_BOOK[1], false);
                return;
            }
        }
        if (view.getId() == R.id.rlVote) {
            startActivity(new Intent(this, (Class<?>) VoteListMainActivity.class));
            return;
        }
        if (view.getId() == R.id.rlMind) {
            if (DevicesModel.getDeviceStyle() == 1) {
                parentToast(getString(R.string.limit_function));
                return;
            } else {
                MoHenApplication.moHenSelf.startDefineApplication(Configure.NEW_MIND_MANAGER[0], Configure.NEW_MIND_MANAGER[1], false);
                return;
            }
        }
        if (view.getId() == R.id.rlErrorBook) {
            BaseActivity.VideoSwitchType videoSwitchType2 = getVideoSwitchType();
            if (videoSwitchType2 == BaseActivity.VideoSwitchType.NOT_ALLOW_VIDEO || videoSwitchType2 == BaseActivity.VideoSwitchType.ALLOW_HIGH_LEVEL) {
                if (MoHenApplication.moHenSelf.isConnected()) {
                    Toast.makeText(this, "上课不允许使用", 0).show();
                    return;
                }
                if (AppHelper.isDefineApplication()) {
                    Intent intent3 = new Intent();
                    intent3.putExtra("url", this.mAppHelper.getNetAddress());
                    intent3.putExtra("isErrorBook", true);
                    intent3.setClass(this, PersonalLearningActivity.class);
                    startActivity(intent3);
                    return;
                }
                MoHenApplication.moHenSelf.startDefineApplication(Configure.APP_EVERYDAY_TEST[0], Configure.APP_EVERYDAY_TEST[1], false);
                return;
            }
            if (videoSwitchType2 == BaseActivity.VideoSwitchType.ALLOW_LOW_LEVEL) {
                startActivity(new Intent(this, (Class<?>) MicroVideoAccurateActivity.class));
                return;
            }
            return;
        }
        if (view.getId() == R.id.rlResource) {
            if (MoHenApplication.moHenSelf.isControlLing()) {
                BroadcastUtil.sendBroadcast(this, Configure.BroadcastKey.LING_CHUANG_ACTION_HOME);
            }
            MoHenApplication.moHenSelf.startDefineApplication(Configure.NEW_STORE[0], Configure.NEW_STORE[1], false);
            return;
        }
        if (view.getId() == R.id.rlBox) {
            if (MoHenApplication.moHenSelf.getFunctionRelatedHardware()) {
                parentToast(getString(R.string.limit_function));
                return;
            }
            if (DevicesModel.isOurControlSystem()) {
                MoHenApplication.moHenSelf.startDefineApplication(Configure.NEW_CONTROL[0], Configure.NEW_CONTROL[1], false);
                return;
            }
            if (MoHenApplication.moHenSelf.isControlLing()) {
                IntentUtil.startIntentByPackageName(this, "com.ndwill.swd.appstore");
                return;
            }
            if (MoHenApplication.moHenSelf.isControlHand()) {
                if (DevicesModel.getDeviceStyle() == 32) {
                    IntentUtil.startIntentByPackageName(this, "com.ndwill.swd.appstore");
                    return;
                } else {
                    MoHenApplication.moHenSelf.startDefineApplication(Configure.HANG_APPS[0], Configure.HANG_APPS[1], false);
                    return;
                }
            }
            MoHenApplication.moHenSelf.startDefineApplication(Configure.NEW_APPS[0], Configure.NEW_APPS[1], false);
            return;
        }
        if (view.getId() == R.id.rlWen) {
            if (MoHenApplication.moHenSelf.isConnected()) {
                Toast.makeText(this, "上课不允许使用", 0).show();
                return;
            } else {
                startActivity(new Intent(this, (Class<?>) WenXueActivity.class));
                return;
            }
        }
        if (view.getId() == R.id.rlTai) {
            startActivity(new Intent(this, (Class<?>) NewTaiVideoActivity.class));
            return;
        }
        if (view.getId() == R.id.rlPlay) {
            if (MoHenApplication.moHenSelf.getSettingsLogo() == 14) {
                startActivity(new Intent(this, (Class<?>) WenXueActivity.class));
                return;
            } else {
                MoHenApplication.moHenSelf.startDefineApplication(Configure.NEW_MEDIA_PLAYER[0], Configure.NEW_MEDIA_PLAYER[1], false);
                return;
            }
        }
        if (view.getId() == R.id.rlPhoto) {
            startActivity(new Intent(this, (Class<?>) ResourceSharedActivity.class));
            return;
        }
        if (view.getId() == R.id.rlGuidence) {
            if (MoHenApplication.moHenSelf.isControlLing()) {
                BroadcastUtil.sendBroadcast(this, Configure.BroadcastKey.LING_CHUANG_ACTION_HOME);
            }
            startActivity(new Intent(this, (Class<?>) OldGuidanceActivity.class));
            return;
        }
        if (view.getId() == R.id.rlEdu) {
            Log.d("johnson", "click edu module");
            if (MoHenApplication.moHenSelf.isConnected()) {
                Toast.makeText(this, "上课不允许使用", 0).show();
                return;
            }
            Log.d("johnson", "1 " + MoHenApplication.moHenSelf.getFunctionBrowser().equalsIgnoreCase(""));
            Log.d("johnson", "2 " + MoHenApplication.moHenSelf.getFunctionCircleLearn());
            if (MoHenApplication.moHenSelf.getFunctionBrowser().equalsIgnoreCase("")) {
                if (MoHenApplication.moHenSelf.getFunctionCircleLearn()) {
                    startActivity(new Intent(this, (Class<?>) EduYunActivity.class));
                    return;
                } else {
                    Toast.makeText(this, "禁用", 0).show();
                    return;
                }
            }
            startActivity(new Intent(this, (Class<?>) MoHenBrowserActivity.class));
            return;
        }
        if (view.getId() == R.id.rlSet) {
            startActivity(new Intent(this, (Class<?>) ShowSetActivity.class));
            return;
        }
        if (view.getId() == R.id.rlUserInfoOne || view.getId() == R.id.rlUserInfoTwo || view.getId() == R.id.rlUserInfoThree) {
            if (Build.VERSION.SDK_INT >= 23) {
                if (!Settings.System.canWrite(this)) {
                    MoHenApplication.moHenSelf.showToast(getString(R.string.remind_write_settings_permission));
                    Intent intent4 = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
                    intent4.setData(Uri.parse("package:" + getPackageName()));
                    intent4.addFlags(268435456);
                    startActivity(intent4);
                    return;
                }
                if (MoHenApplication.moHenSelf.isControlLing()) {
                    BroadcastUtil.sendBroadcast(this, Configure.BroadcastKey.LING_CHUANG_ACTION_HOME);
                }
                startActivityForResult(new Intent(this, (Class<?>) MyInforActivity.class), 291);
                return;
            }
            if (MoHenApplication.moHenSelf.isControlLing()) {
                BroadcastUtil.sendBroadcast(this, Configure.BroadcastKey.LING_CHUANG_ACTION_HOME);
            }
            startActivityForResult(new Intent(this, (Class<?>) MyInforActivity.class), 291);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        this.pageIndex = i;
        setTipsFocus(i);
        if (i == 0) {
            loadUserInfo();
            loadChat();
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 291) {
            ImageLoader imageLoader = ImageLoader.getInstance();
            imageLoader.clearDiskCache();
            imageLoader.clearMemoryCache();
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 3 || i == 4) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    private void checkCloseHuaweiMenu() {
        Log.d("johnson", "will check close huawei menu");
        if (MoHenApplication.moHenSelf.isControlLing()) {
            if (MoHenApplication.moHenSelf.getFunctionCloseHuaweiMenu()) {
                BroadcastUtil.sendBroadcast(this, Configure.BroadcastKey.LING_CHUANG_ACTION_DISABLE_RECENT);
            } else {
                BroadcastUtil.sendBroadcast(this, Configure.BroadcastKey.LING_CHUANG_ACTION_ENABLE_RECENT);
            }
        }
    }

    private void startListenForbidActivity() {
        if (MoHenApplication.isServiceWork(this, "com.mohen.edu.main.server.ForbidActivityService")) {
            return;
        }
        PermissionManager.startServiceByVersion(this, ForbidActivityService.class);
    }

    @Override // com.mohen.edu.main.login.LauncherHelper.LauncherCallback
    public void getSoftwareSettingsResult(boolean z, String str, String str2) {
        if (z) {
            try {
                Log.d("johnson", "~~~~~~~~~~~~~getSoftwareSettingsResult success");
                ServerConfigInfo.setSoftwareConfig(str);
                checkCloseHuaweiMenu();
                sendBroadcast(new Intent(SuspendWindowService.BROADCAST_GET_SETTINGS));
                sendBroadcast(new Intent(Configure.BroadcastKey.MODULE_CHANGED_BROADCAST));
                if (DevicesModel.isBelongHuaWeiSeries()) {
                    this.mHandler.removeMessages(0);
                } else {
                    Log.d("johnson", "~~~~~~~~~~~will start UpgradeService");
                    if (!MoHenApplication.isServiceWork(this, "com.mohen.edu.main.server.UpgradeService")) {
                        PermissionManager.startServiceByVersion(this, UpgradeService.class);
                    }
                }
                if (MoHenApplication.moHenSelf.getFunctionWrongBookSwitch() == 0) {
                    return;
                }
                MoHenApplication.moHenSelf.getFunctionWrongBookSwitch();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.mohen.edu.main.login.LauncherHelper.LauncherCallback
    public void getForbidActivitysResult(boolean z, String str, String str2) {
        if (z) {
            try {
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArray = new JSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.getJSONObject(i).getString("cfg"));
                }
                DbManager dbManager = this.mManager;
                if (dbManager != null) {
                    dbManager.deleteAllForbidData();
                    this.mManager.insertForbidDataList(arrayList);
                }
                startListenForbidActivity();
                LauncherHelper launcherHelper = this.mLauncherHelper;
                if (launcherHelper != null) {
                    launcherHelper.getSoftwareSettings();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void downloadUserIcon() {
        if (this.userInfo == null) {
            return;
        }
        PRDownloader.download(ImportantUrl.getPhotoAddressPreDefine() + this.userInfo.getUserIcon(), "/sdcard/mohen/", "user_photo.png").build().setOnProgressListener(new OnProgressListener() { // from class: com.mohen.edu.main.DynamicLauncherActivity.9
            @Override // com.downloader.OnProgressListener
            public void onProgress(Progress progress) {
                long j = progress.currentBytes;
                long j2 = progress.totalBytes;
            }
        }).start(new OnDownloadListener() { // from class: com.mohen.edu.main.DynamicLauncherActivity.8
            @Override // com.downloader.OnDownloadListener
            public void onError(Error error) {
            }

            @Override // com.downloader.OnDownloadListener
            public void onDownloadComplete() {
                DynamicLauncherActivity.this.mHandler.sendEmptyMessage(1);
            }
        });
    }

    public void initSelectPenWindow() {
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.note_pen_adjust_view_layout, (ViewGroup) null);
        this.penSettingsWindow = new PopupWindow(viewInflate, (int) getResources().getDimension(R.dimen.note_pen_settings_width), (int) getResources().getDimension(R.dimen.note_pen_settings_height));
        this.penSettingsParent = (NotePenSettingsView) viewInflate.findViewById(R.id.fsv_root);
        MoHenApplication.moHenSelf.setPenSettingsWindow(this.penSettingsWindow);
        this.penSettingsWindow.setTouchable(true);
        this.penSettingsWindow.setOutsideTouchable(true);
        this.penSettingsWindow.setBackgroundDrawable(new BitmapDrawable(getResources(), (Bitmap) null));
        this.penSettingsWindow.setAnimationStyle(R.style.note_pen_select_animation);
        this.penSettingsWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.mohen.edu.main.DynamicLauncherActivity.10
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                Log.d("johnson", "penSettings onDismiss");
                DynamicLauncherActivity dynamicLauncherActivity = DynamicLauncherActivity.this;
                dynamicLauncherActivity.fontAttr = dynamicLauncherActivity.penSettingsParent.getFontAttr();
                MoHenApplication.moHenSelf.getInkView().setStrokeWidth(DynamicLauncherActivity.this.fontAttr.getThickness());
                if (DevicesModel.getDeviceStyle() == 47) {
                    MoHenApplication.moHenSelf.getInkView().setStrokeWidth(DynamicLauncherActivity.this.fontAttr.getThickness() + 20);
                }
                MoHenApplication.moHenSelf.getInkView().setStrokeColor(DynamicLauncherActivity.this.fontAttr.getColor());
            }
        });
    }

    public void showPenSettingsWindow() {
        Log.d("johnson", "showPenSettingsWindow");
        NotePenSettingsView notePenSettingsView = this.penSettingsParent;
        if (notePenSettingsView == null || this.penSettingsWindow == null) {
            return;
        }
        notePenSettingsView.initFontView(this.fontAttr);
        this.penSettingsWindow.showAtLocation(MoHenApplication.moHenSelf.getView(), 53, 5, 72);
    }
}
