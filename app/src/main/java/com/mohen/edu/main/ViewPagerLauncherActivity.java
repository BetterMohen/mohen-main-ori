package com.mohen.edu.main;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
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
import com.mohen.edu.main.lesson.note.LessonNoteActivity;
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
import com.mohen.edu.main.util.LoginUtils;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.util.ScreenCaptureUtils;
import com.mohen.edu.main.util.ToolsUtil;
import com.mohen.edu.main.video.VideoInfoActivity;
import com.mohen.edu.main.view.CustomWebView;
import com.mohen.edu.main.view.ModifyPasswordDialog;
import com.mohen.edu.main.vote.VoteListMainActivity;
import com.mohen.ink.InkView;
import com.mohen.practice.MoHenPractice;
import com.nostra13.universalimageloader.core.ImageLoader;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONArray;
import org.mozilla.thirdparty.com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;

/* JADX INFO: loaded from: classes.dex */
public class ViewPagerLauncherActivity extends BaseActivity implements ViewPager.OnPageChangeListener, LauncherHelper.LauncherCallback {
    public static final String CHAT_URL_FOOTER = "#/app/group";
    public static final String CHAT_URL_HEADER = "home/chat2/";
    public static final int MSG_CHECK_UPGRADE = 0;
    public static final int MSG_DOWNLOADED_USER_PHOTO = 1;
    public static final int MSG_OPEN_CLASS_GROUP_ERROR = 3;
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
    protected FontAttr fontAttr;
    private ImageView ivDayNight;
    private ImageView ivDayNightThree;
    private ImageView ivDayNightTwo;
    private ImageView ivLogo;
    private ImageView ivPhone;
    private ImageView ivPhoneThree;
    private ImageView ivPhoneTwo;
    private ImageView ivSettings;
    private ImageView ivSettingsThree;
    private ImageView ivSettingsTwo;
    private ImageView ivUserLevel;
    private ImageView ivUserLevelThree;
    private ImageView ivUserLevelTwo;
    private ImageView ivUserPhoto;
    private ImageView ivUserPhotoThree;
    private ImageView ivUserPhotoTwo;
    private LinearLayout llPageOne;
    private LinearLayout llPageThree;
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
    private RelativeLayout rlCaptureNote;
    private RelativeLayout rlComposition;
    private RelativeLayout rlEdu;
    private RelativeLayout rlErrorBook;
    private RelativeLayout rlGuidence;
    private RelativeLayout rlItemFour;
    private RelativeLayout rlItemOne;
    private RelativeLayout rlItemThree;
    private RelativeLayout rlItemTwo;
    private RelativeLayout rlLauncherMainBackground;
    private RelativeLayout rlLoadingProgress;
    private RelativeLayout rlMhVideo;
    private RelativeLayout rlMind;
    private RelativeLayout rlPersonNote;
    private RelativeLayout rlPhone;
    private RelativeLayout rlPhoneThree;
    private RelativeLayout rlPhoneTwo;
    private RelativeLayout rlPhoto;
    private RelativeLayout rlPlay;
    private RelativeLayout rlRefresh;
    private RelativeLayout rlResource;
    private RelativeLayout rlSelfLearn;
    private RelativeLayout rlSettings;
    private RelativeLayout rlSettingsThree;
    private RelativeLayout rlSettingsTwo;
    private RelativeLayout rlTai;
    private RelativeLayout rlUserInfoOne;
    private RelativeLayout rlUserInfoThree;
    private RelativeLayout rlUserInfoTwo;
    private RelativeLayout rlVote;
    private RelativeLayout rlWen;
    private ImageView[] tips;
    private TextView tvBox;
    private TextView tvBoxDesc;
    private TextView tvCaptureNote;
    private TextView tvCaptureNoteDesc;
    private TextView tvComposition;
    private TextView tvCompositionDesc;
    private TextView tvDayNight;
    private TextView tvDayNightThree;
    private TextView tvDayNightTwo;
    private TextView tvEdu;
    private TextView tvEduDesc;
    private TextView tvErrorBook;
    private TextView tvErrorBookDesc;
    private TextView tvGuidence;
    private TextView tvGuidenceDesc;
    private TextView tvMhVideo;
    private TextView tvMhVideoDesc;
    private TextView tvMind;
    private TextView tvMindDesc;
    private TextView tvPersonNote;
    private TextView tvPersonNoteDesc;
    private TextView tvPhone;
    private TextView tvPhoneThree;
    private TextView tvPhoneTwo;
    private TextView tvPhoto;
    private TextView tvPhotoDesc;
    private TextView tvPlay;
    private TextView tvPlayDesc;
    private TextView tvProgressHint;
    private TextView tvResource;
    private TextView tvResourceDesc;
    private TextView tvSelfLearn;
    private TextView tvSelfLearnDesc;
    private TextView tvSettings;
    private TextView tvSettingsThree;
    private TextView tvSettingsTwo;
    private TextView tvTai;
    private TextView tvTaiDesc;
    private TextView tvUserCls;
    private TextView tvUserClsThree;
    private TextView tvUserClsTwo;
    private TextView tvUserLoginRange;
    private TextView tvUserLoginRangeThree;
    private TextView tvUserLoginRangeTwo;
    private TextView tvUserName;
    private TextView tvUserNameThree;
    private TextView tvUserNameTwo;
    private TextView tvUserNo;
    private TextView tvUserNoThree;
    private TextView tvUserNoTwo;
    private TextView tvVote;
    private TextView tvVoteDesc;
    private TextView tvWen;
    private TextView tvWenDesc;
    private UserInfo userInfo;
    private CustomWebView wvChatWebview;
    private int childCount = 3;
    private boolean isWhiteDay = true;
    private int pageIndex = 0;
    private boolean hasInitWebView = false;
    private BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.ViewPagerLauncherActivity.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Log.d("johnson", "receive broadcast BROADCAST_UPDATE_LOGIN_RANGE");
            if (intent.getAction().toString().equals(Configure.BroadcastKey.LOGO_CHANGED_SETTINGS_BROADCAST)) {
                LogoHelper.setNewLogo(MoHenApplication.moHenSelf.getSettingsLogo(), ViewPagerLauncherActivity.this.ivLogo, ViewPagerLauncherActivity.this.isWhiteDay);
            } else if (intent.getAction().toString().equalsIgnoreCase(Configure.BroadcastKey.BROADCAST_UPDATE_LOGIN_RANGE)) {
                ViewPagerLauncherActivity.this.updateLoginRange();
            }
        }
    };
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.ViewPagerLauncherActivity.2
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                if (!MoHenApplication.isServiceWork(ViewPagerLauncherActivity.this, "com.mohen.edu.main.server.UpgradeService")) {
                    ViewPagerLauncherActivity.this.checkPrepareInfo();
                    return;
                } else {
                    ViewPagerLauncherActivity.this.mHandler.removeMessages(0);
                    return;
                }
            }
            if (message.what == 1) {
                return;
            }
            if (message.what == 2) {
                if (PhoneUtils.isTowSimCardExist(ViewPagerLauncherActivity.this)) {
                    Log.d("johnson", "exist two sim card, will logout");
                    MoHenApplication.moHenSelf.showToast("系统不允许插入两张SIM卡，请知悉");
                    MoHenApplication.moHenSelf.executeLogout();
                    return;
                } else {
                    final PhoneHelper phoneHelper = new PhoneHelper(ViewPagerLauncherActivity.this);
                    phoneHelper.setPhoneUtilCallback(new PhoneHelper.PhoneUtilCallback() { // from class: com.mohen.edu.main.ViewPagerLauncherActivity.2.1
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
                                if (PhoneUtils.getICCID(ViewPagerLauncherActivity.this).equalsIgnoreCase(str)) {
                                    Log.d("johnson", "getMyPhoneIccid is same with sim iccid");
                                    if (ViewPagerLauncherActivity.this.getMyInfo() != null) {
                                        phoneHelper.updatePhoneInfos(ViewPagerLauncherActivity.this.getMyInfo().getUserKey(), MoHenApplication.moHenSelf.getSchoolId());
                                        return;
                                    }
                                    return;
                                }
                                if (ViewPagerLauncherActivity.this.getMyInfo() != null) {
                                    phoneHelper.checkAccountByICCID(ViewPagerLauncherActivity.this.getMyInfo().getUserKey(), PhoneUtils.getICCID(ViewPagerLauncherActivity.this));
                                }
                            }
                        }

                        @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
                        public void hasSetIMEI(boolean z, String str) {
                            if (!z || ViewPagerLauncherActivity.this.getMyInfo() == null) {
                                return;
                            }
                            phoneHelper.getBindICCID(ViewPagerLauncherActivity.this.getMyInfo().getUserKey());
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
                    if (ViewPagerLauncherActivity.this.getMyInfo() != null) {
                        phoneHelper.checkHasSetImei(ViewPagerLauncherActivity.this.getMyInfo().getUserKey());
                        return;
                    }
                    return;
                }
            }
            if (message.what == 3) {
                Log.d("johnson", "rlRefresh is " + ViewPagerLauncherActivity.this.rlRefresh);
                if (ViewPagerLauncherActivity.this.rlRefresh != null) {
                    ViewPagerLauncherActivity.this.rlRefresh.setVisibility(0);
                }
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
        super.onCreate(bundle);
        Log.d("johnson", "ViewPagerLauncherActivity onCreate");
        if ((getIntent().getFlags() & 4194304) != 0) {
            finish();
            return;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        Log.d("johnson", "devices width is " + displayMetrics.widthPixels + ",height is " + displayMetrics.heightPixels);
        FileUtil.saveByteToFile(("devices width is " + displayMetrics.widthPixels + ",height is " + displayMetrics.heightPixels).getBytes(), "/sdcard/mohen/size.txt");
        MoHenApplication.moHenSelf.setWidth(displayMetrics.widthPixels);
        MoHenApplication.moHenSelf.setHeight(displayMetrics.heightPixels);
        Configure.setNewEnterLauncher(true);
        DevicesModel.initSetHome(this);
        Configure.setHasInitWhiteData(false);
        this.mManager = DbManager.getInstance(this);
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
            addSuspendWindow();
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
        MoHenApplication.moHenSelf.setViewPageActivity(this);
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
        if (Build.VERSION.SDK_INT >= 23) {
            String[] strArr = PERMISSIONS_STORAGE;
            if (ActivityCompat.checkSelfPermission(this, strArr[1]) != 0) {
                ActivityCompat.requestPermissions(this, strArr, 1);
            } else {
                Log.d("johnson", "loginActivity permission success");
            }
        }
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
        registerReceiver(this.mReceiver, this.mFilter);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (iArr == null || iArr.length == 0 || i != 1 || iArr[0] != 0) {
            return;
        }
        Log.d("johnson", "LoginActivity onRequestPermissionResult permission success");
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        Log.d("johnson", "NewLauncherActivity onPause");
        unregisterReceiver(this.mReceiver);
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
        for (int i = 0; i < arrayList.size(); i++) {
            File file = new File((String) arrayList.get(i));
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        beginListeningCommand();
    }

    private void addSuspendWindow() {
        Log.d("johnson", "addSuspendWindow~");
        try {
            stopService(new Intent(this, (Class<?>) SuspendWindowService.class));
        } catch (Exception e) {
            e.printStackTrace();
        }
        PermissionManager.startServiceByVersion(this, SuspendWindowService.class);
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

    private void beginListeningCommand() {
        if (MoHenApplication.isServiceWork(this, "com.mohen.edu.main.server.CommandService")) {
            stopService(new Intent(this, (Class<?>) CommandService.class));
        }
        PermissionManager.startServiceByVersion(this, CommandService.class);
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
            if (i == 0) {
                viewInflate = LayoutInflater.from(ViewPagerLauncherActivity.this).inflate(R.layout.view_page_layout_one, viewGroup, false);
                ViewPagerLauncherActivity.this.llPageOne = (LinearLayout) viewInflate.findViewById(R.id.llPageOne);
                ViewPagerLauncherActivity.this.wvChatWebview = (CustomWebView) viewInflate.findViewById(R.id.wvChatWebview);
                ViewPagerLauncherActivity.this.rlLoadingProgress = (RelativeLayout) viewInflate.findViewById(R.id.rlLoadingProgress);
                ViewPagerLauncherActivity.this.tvProgressHint = (TextView) viewInflate.findViewById(R.id.tvProgressHint);
                ViewPagerLauncherActivity.this.rlRefresh = (RelativeLayout) viewInflate.findViewById(R.id.rlRefresh);
                ViewPagerLauncherActivity.this.rlRefresh.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.ivUserPhoto = (ImageView) viewInflate.findViewById(R.id.ivUserPhoto);
                ViewPagerLauncherActivity.this.tvUserName = (TextView) viewInflate.findViewById(R.id.tvUserName);
                ViewPagerLauncherActivity.this.ivUserLevel = (ImageView) viewInflate.findViewById(R.id.ivUserLevel);
                ViewPagerLauncherActivity.this.tvUserLoginRange = (TextView) viewInflate.findViewById(R.id.tvUserRange);
                ViewPagerLauncherActivity.this.tvUserCls = (TextView) viewInflate.findViewById(R.id.tvUserCls);
                ViewPagerLauncherActivity.this.tvUserNo = (TextView) viewInflate.findViewById(R.id.tvUserNo);
                ViewPagerLauncherActivity.this.rlItemOne = (RelativeLayout) viewInflate.findViewById(R.id.rlItemOne);
                ViewPagerLauncherActivity.this.rlItemTwo = (RelativeLayout) viewInflate.findViewById(R.id.rlItemTwo);
                ViewPagerLauncherActivity.this.rlItemThree = (RelativeLayout) viewInflate.findViewById(R.id.rlItemThree);
                ViewPagerLauncherActivity.this.rlItemFour = (RelativeLayout) viewInflate.findViewById(R.id.rlItemFour);
                ViewPagerLauncherActivity.this.rlItemOne.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.rlItemTwo.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.rlItemThree.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.rlItemFour.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.rlUserInfoOne = (RelativeLayout) viewInflate.findViewById(R.id.rlUserInfoOne);
                ViewPagerLauncherActivity.this.rlUserInfoOne.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.rlPhone = (RelativeLayout) viewInflate.findViewById(R.id.rlPhoneArea);
                ViewPagerLauncherActivity.this.ivPhone = (ImageView) viewInflate.findViewById(R.id.ivPhoneIcon);
                ViewPagerLauncherActivity.this.tvPhone = (TextView) viewInflate.findViewById(R.id.tvPhone);
                ViewPagerLauncherActivity.this.rlSettings = (RelativeLayout) viewInflate.findViewById(R.id.rlSettingsArea);
                ViewPagerLauncherActivity.this.ivSettings = (ImageView) viewInflate.findViewById(R.id.ivSettingsIcon);
                ViewPagerLauncherActivity.this.tvSettings = (TextView) viewInflate.findViewById(R.id.tvSettings);
                ViewPagerLauncherActivity.this.ivDayNight = (ImageView) viewInflate.findViewById(R.id.ivDayNight);
                ViewPagerLauncherActivity.this.tvDayNight = (TextView) viewInflate.findViewById(R.id.tvDayNight);
                ViewPagerLauncherActivity.this.rlPhone.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.rlSettings.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.ivDayNight.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.ivLogo = (ImageView) viewInflate.findViewById(R.id.ivLogo);
                ViewPagerLauncherActivity viewPagerLauncherActivity = ViewPagerLauncherActivity.this;
                viewPagerLauncherActivity.switchPhone(viewPagerLauncherActivity.rlPhone);
                ViewPagerLauncherActivity.this.loadUserInfo();
                ViewPagerLauncherActivity.this.loadChat();
                LogoHelper.setNewLogo(MoHenApplication.moHenSelf.getSettingsLogo(), ViewPagerLauncherActivity.this.ivLogo, ViewPagerLauncherActivity.this.isWhiteDay);
            } else if (i == 1) {
                viewInflate = LayoutInflater.from(ViewPagerLauncherActivity.this).inflate(R.layout.view_page_layout_two, viewGroup, false);
                ViewPagerLauncherActivity.this.ivUserPhotoTwo = (ImageView) viewInflate.findViewById(R.id.ivUserPhotoTwo);
                ViewPagerLauncherActivity.this.tvUserNameTwo = (TextView) viewInflate.findViewById(R.id.tvUserNameTwo);
                ViewPagerLauncherActivity.this.ivUserLevelTwo = (ImageView) viewInflate.findViewById(R.id.ivUserLevelTwo);
                ViewPagerLauncherActivity.this.tvUserLoginRangeTwo = (TextView) viewInflate.findViewById(R.id.tvUserRangeTwo);
                ViewPagerLauncherActivity.this.tvUserClsTwo = (TextView) viewInflate.findViewById(R.id.tvUserClsTwo);
                ViewPagerLauncherActivity.this.tvUserNoTwo = (TextView) viewInflate.findViewById(R.id.tvUserNoTwo);
                ViewPagerLauncherActivity.this.llPageTwo = (LinearLayout) viewInflate.findViewById(R.id.llPageTwo);
                ViewPagerLauncherActivity.this.rlPersonNote = (RelativeLayout) viewInflate.findViewById(R.id.rlPersonNote);
                ViewPagerLauncherActivity.this.rlCaptureNote = (RelativeLayout) viewInflate.findViewById(R.id.rlCaptrueNote);
                ViewPagerLauncherActivity.this.rlComposition = (RelativeLayout) viewInflate.findViewById(R.id.rlComposition);
                ViewPagerLauncherActivity.this.rlMhVideo = (RelativeLayout) viewInflate.findViewById(R.id.rlMhVideo);
                ViewPagerLauncherActivity.this.rlSelfLearn = (RelativeLayout) viewInflate.findViewById(R.id.rlPersonLearn);
                ViewPagerLauncherActivity.this.rlVote = (RelativeLayout) viewInflate.findViewById(R.id.rlVote);
                ViewPagerLauncherActivity.this.rlMind = (RelativeLayout) viewInflate.findViewById(R.id.rlMind);
                ViewPagerLauncherActivity.this.rlErrorBook = (RelativeLayout) viewInflate.findViewById(R.id.rlErrorBook);
                ViewPagerLauncherActivity.this.rlPersonNote.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.rlCaptureNote.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.rlComposition.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.rlMhVideo.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.rlSelfLearn.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.rlVote.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.rlMind.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.rlErrorBook.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.rlUserInfoTwo = (RelativeLayout) viewInflate.findViewById(R.id.rlUserInfoTwo);
                ViewPagerLauncherActivity.this.rlUserInfoTwo.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.tvPersonNote = (TextView) viewInflate.findViewById(R.id.tvPersonNote);
                ViewPagerLauncherActivity.this.tvCaptureNote = (TextView) viewInflate.findViewById(R.id.tvCaptrueNote);
                ViewPagerLauncherActivity.this.tvComposition = (TextView) viewInflate.findViewById(R.id.tvComposition);
                ViewPagerLauncherActivity.this.tvMhVideo = (TextView) viewInflate.findViewById(R.id.tvMhVideo);
                ViewPagerLauncherActivity.this.tvSelfLearn = (TextView) viewInflate.findViewById(R.id.tvPersonLearn);
                ViewPagerLauncherActivity.this.tvVote = (TextView) viewInflate.findViewById(R.id.tvVote);
                ViewPagerLauncherActivity.this.tvMind = (TextView) viewInflate.findViewById(R.id.tvMind);
                ViewPagerLauncherActivity.this.tvErrorBook = (TextView) viewInflate.findViewById(R.id.tvErrorBook);
                ViewPagerLauncherActivity.this.tvPersonNoteDesc = (TextView) viewInflate.findViewById(R.id.tvPersonNoteDesc);
                ViewPagerLauncherActivity.this.tvCaptureNoteDesc = (TextView) viewInflate.findViewById(R.id.tvCaptureNoteDesc);
                ViewPagerLauncherActivity.this.tvCompositionDesc = (TextView) viewInflate.findViewById(R.id.tvCompositionDesc);
                ViewPagerLauncherActivity.this.tvMhVideoDesc = (TextView) viewInflate.findViewById(R.id.tvMhVideoDesc);
                ViewPagerLauncherActivity.this.tvSelfLearnDesc = (TextView) viewInflate.findViewById(R.id.tvPersonLearnDesc);
                ViewPagerLauncherActivity.this.tvVoteDesc = (TextView) viewInflate.findViewById(R.id.tvVoteDesc);
                ViewPagerLauncherActivity.this.tvMindDesc = (TextView) viewInflate.findViewById(R.id.tvMindDesc);
                ViewPagerLauncherActivity.this.tvErrorBookDesc = (TextView) viewInflate.findViewById(R.id.tvErrorBookDesc);
                ViewPagerLauncherActivity.this.rlPhoneTwo = (RelativeLayout) viewInflate.findViewById(R.id.rlPhoneAreaTwo);
                ViewPagerLauncherActivity.this.ivPhoneTwo = (ImageView) viewInflate.findViewById(R.id.ivPhoneIconTwo);
                ViewPagerLauncherActivity.this.tvPhoneTwo = (TextView) viewInflate.findViewById(R.id.tvPhoneTwo);
                ViewPagerLauncherActivity.this.rlSettingsTwo = (RelativeLayout) viewInflate.findViewById(R.id.rlSettingsAreaTwo);
                ViewPagerLauncherActivity.this.ivSettingsTwo = (ImageView) viewInflate.findViewById(R.id.ivSettingsIconTwo);
                ViewPagerLauncherActivity.this.tvSettingsTwo = (TextView) viewInflate.findViewById(R.id.tvSettingsTwo);
                ViewPagerLauncherActivity.this.ivDayNightTwo = (ImageView) viewInflate.findViewById(R.id.ivDayNightTwo);
                ViewPagerLauncherActivity.this.tvDayNightTwo = (TextView) viewInflate.findViewById(R.id.tvDayNightTwo);
                ViewPagerLauncherActivity.this.rlPhoneTwo.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.rlSettingsTwo.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.ivDayNightTwo.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity viewPagerLauncherActivity2 = ViewPagerLauncherActivity.this;
                viewPagerLauncherActivity2.switchPhone(viewPagerLauncherActivity2.rlPhoneTwo);
                ViewPagerLauncherActivity.this.loadUserInfo();
                ViewPagerLauncherActivity.this.switchAllBackground();
            } else if (i != 2) {
                viewInflate = null;
            } else {
                viewInflate = LayoutInflater.from(ViewPagerLauncherActivity.this).inflate(R.layout.view_page_layout_three, viewGroup, false);
                ViewPagerLauncherActivity.this.ivUserPhotoThree = (ImageView) viewInflate.findViewById(R.id.ivUserPhotoThree);
                ViewPagerLauncherActivity.this.tvUserNameThree = (TextView) viewInflate.findViewById(R.id.tvUserNameThree);
                ViewPagerLauncherActivity.this.ivUserLevelThree = (ImageView) viewInflate.findViewById(R.id.ivUserLevelThree);
                ViewPagerLauncherActivity.this.tvUserLoginRangeThree = (TextView) viewInflate.findViewById(R.id.tvUserRangeThree);
                ViewPagerLauncherActivity.this.tvUserClsThree = (TextView) viewInflate.findViewById(R.id.tvUserClsThree);
                ViewPagerLauncherActivity.this.tvUserNoThree = (TextView) viewInflate.findViewById(R.id.tvUserNoThree);
                ViewPagerLauncherActivity.this.llPageThree = (LinearLayout) viewInflate.findViewById(R.id.llPageThree);
                ViewPagerLauncherActivity.this.rlResource = (RelativeLayout) viewInflate.findViewById(R.id.rlResource);
                ViewPagerLauncherActivity.this.rlBox = (RelativeLayout) viewInflate.findViewById(R.id.rlBox);
                ViewPagerLauncherActivity.this.rlWen = (RelativeLayout) viewInflate.findViewById(R.id.rlWen);
                ViewPagerLauncherActivity.this.rlTai = (RelativeLayout) viewInflate.findViewById(R.id.rlTai);
                ViewPagerLauncherActivity.this.rlPlay = (RelativeLayout) viewInflate.findViewById(R.id.rlPlay);
                ViewPagerLauncherActivity.this.rlPhoto = (RelativeLayout) viewInflate.findViewById(R.id.rlPhoto);
                ViewPagerLauncherActivity.this.rlGuidence = (RelativeLayout) viewInflate.findViewById(R.id.rlGuidence);
                ViewPagerLauncherActivity.this.rlEdu = (RelativeLayout) viewInflate.findViewById(R.id.rlEdu);
                ViewPagerLauncherActivity.this.rlResource.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.rlBox.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.rlWen.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.rlTai.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.rlPlay.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.rlPhoto.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.rlGuidence.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.rlEdu.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.rlUserInfoThree = (RelativeLayout) viewInflate.findViewById(R.id.rlUserInfoThree);
                ViewPagerLauncherActivity.this.rlUserInfoThree.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.tvResource = (TextView) viewInflate.findViewById(R.id.tvResource);
                ViewPagerLauncherActivity.this.tvBox = (TextView) viewInflate.findViewById(R.id.tvBox);
                ViewPagerLauncherActivity.this.tvWen = (TextView) viewInflate.findViewById(R.id.tvWen);
                ViewPagerLauncherActivity.this.tvTai = (TextView) viewInflate.findViewById(R.id.tvTai);
                ViewPagerLauncherActivity.this.tvPlay = (TextView) viewInflate.findViewById(R.id.tvPlay);
                ViewPagerLauncherActivity.this.tvPhoto = (TextView) viewInflate.findViewById(R.id.tvPhoto);
                ViewPagerLauncherActivity.this.tvGuidence = (TextView) viewInflate.findViewById(R.id.tvGuidence);
                ViewPagerLauncherActivity.this.tvEdu = (TextView) viewInflate.findViewById(R.id.tvEdu);
                ViewPagerLauncherActivity.this.tvResourceDesc = (TextView) viewInflate.findViewById(R.id.tvResourceDesc);
                ViewPagerLauncherActivity.this.tvBoxDesc = (TextView) viewInflate.findViewById(R.id.tvBoxDesc);
                ViewPagerLauncherActivity.this.tvWenDesc = (TextView) viewInflate.findViewById(R.id.tvWenDesc);
                ViewPagerLauncherActivity.this.tvTaiDesc = (TextView) viewInflate.findViewById(R.id.tvTaiDesc);
                ViewPagerLauncherActivity.this.tvPlayDesc = (TextView) viewInflate.findViewById(R.id.tvPlayDesc);
                ViewPagerLauncherActivity.this.tvPhotoDesc = (TextView) viewInflate.findViewById(R.id.tvPhotoDesc);
                ViewPagerLauncherActivity.this.tvGuidenceDesc = (TextView) viewInflate.findViewById(R.id.tvGuidenceDesc);
                ViewPagerLauncherActivity.this.tvEduDesc = (TextView) viewInflate.findViewById(R.id.tvEduDesc);
                ViewPagerLauncherActivity.this.rlPhoneThree = (RelativeLayout) viewInflate.findViewById(R.id.rlPhoneAreaThree);
                ViewPagerLauncherActivity.this.ivPhoneThree = (ImageView) viewInflate.findViewById(R.id.ivPhoneIconThree);
                ViewPagerLauncherActivity.this.tvPhoneThree = (TextView) viewInflate.findViewById(R.id.tvPhoneThree);
                ViewPagerLauncherActivity.this.rlSettingsThree = (RelativeLayout) viewInflate.findViewById(R.id.rlSettingsAreaThree);
                ViewPagerLauncherActivity.this.ivSettingsThree = (ImageView) viewInflate.findViewById(R.id.ivSettingsIconThree);
                ViewPagerLauncherActivity.this.tvSettingsThree = (TextView) viewInflate.findViewById(R.id.tvSettingsThree);
                ViewPagerLauncherActivity.this.ivDayNightThree = (ImageView) viewInflate.findViewById(R.id.ivDayNightThree);
                ViewPagerLauncherActivity.this.tvDayNightThree = (TextView) viewInflate.findViewById(R.id.tvDayNightThree);
                ViewPagerLauncherActivity.this.rlPhoneThree.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.rlSettingsThree.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity.this.ivDayNightThree.setOnClickListener(ViewPagerLauncherActivity.this);
                ViewPagerLauncherActivity viewPagerLauncherActivity3 = ViewPagerLauncherActivity.this;
                viewPagerLauncherActivity3.switchPhone(viewPagerLauncherActivity3.rlPhoneThree);
                ViewPagerLauncherActivity.this.loadUserInfo();
                ViewPagerLauncherActivity.this.switchAllBackground();
            }
            viewGroup.addView(viewInflate);
            ViewPagerLauncherActivity.this.mJazzy.setObjectForPosition(viewInflate, i);
            return viewInflate;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView(ViewPagerLauncherActivity.this.mJazzy.findViewFromObject(i));
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return ViewPagerLauncherActivity.this.childCount;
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
        TextView textView7 = this.tvUserNameThree;
        if (textView7 != null) {
            textView7.setText(this.userInfo.getUserName());
        }
        TextView textView8 = this.tvUserClsThree;
        if (textView8 != null) {
            textView8.setText(this.userInfo.getUserClassName());
        }
        TextView textView9 = this.tvUserNoThree;
        if (textView9 != null) {
            textView9.setText(this.userInfo.getUserNumber());
        }
        updateLoginRange();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateLoginRange() {
        if (MoHenApplication.moHenSelf.getStudentLoginRange() == 1) {
            TextView textView = this.tvUserLoginRange;
            if (textView != null) {
                textView.setText("家里");
            }
            TextView textView2 = this.tvUserLoginRangeTwo;
            if (textView2 != null) {
                textView2.setText("家里");
            }
            TextView textView3 = this.tvUserLoginRangeThree;
            if (textView3 != null) {
                textView3.setText("家里");
                return;
            }
            return;
        }
        TextView textView4 = this.tvUserLoginRange;
        if (textView4 != null) {
            textView4.setText("学校");
        }
        TextView textView5 = this.tvUserLoginRangeTwo;
        if (textView5 != null) {
            textView5.setText("学校");
        }
        TextView textView6 = this.tvUserLoginRangeThree;
        if (textView6 != null) {
            textView6.setText("学校");
        }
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
            String str = this.userInfo.getUserBaseUrl().substring(0, this.userInfo.getUserBaseUrl().lastIndexOf("home")) + "home/chat2/?" + getChatUrlParams(this.userInfo.getUserKey()) + "#/app/group";
            Log.d("johnson", "url is " + str);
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
            LinearLayout linearLayout3 = this.llPageThree;
            if (linearLayout3 != null) {
                linearLayout3.setBackgroundColor(getResources().getColor(R.color.transparent));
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
            TextView textView7 = this.tvUserNameThree;
            if (textView7 != null) {
                textView7.setTextColor(getResources().getColor(R.color.black));
            }
            TextView textView8 = this.tvUserClsThree;
            if (textView8 != null) {
                textView8.setTextColor(getResources().getColor(R.color.black));
            }
            TextView textView9 = this.tvUserNoThree;
            if (textView9 != null) {
                textView9.setTextColor(getResources().getColor(R.color.black));
            }
            RelativeLayout relativeLayout2 = this.rlPersonNote;
            if (relativeLayout2 != null) {
                relativeLayout2.setBackgroundResource(R.drawable.two_page_item_background_one);
            }
            RelativeLayout relativeLayout3 = this.rlCaptureNote;
            if (relativeLayout3 != null) {
                relativeLayout3.setBackgroundResource(R.drawable.two_page_item_background_two);
            }
            RelativeLayout relativeLayout4 = this.rlComposition;
            if (relativeLayout4 != null) {
                relativeLayout4.setBackgroundResource(R.drawable.two_page_item_background_three);
            }
            RelativeLayout relativeLayout5 = this.rlMhVideo;
            if (relativeLayout5 != null) {
                relativeLayout5.setBackgroundResource(R.drawable.two_page_item_background_four);
            }
            RelativeLayout relativeLayout6 = this.rlSelfLearn;
            if (relativeLayout6 != null) {
                relativeLayout6.setBackgroundResource(R.drawable.two_page_item_background_five);
            }
            RelativeLayout relativeLayout7 = this.rlVote;
            if (relativeLayout7 != null) {
                relativeLayout7.setBackgroundResource(R.drawable.two_page_item_background_six);
            }
            RelativeLayout relativeLayout8 = this.rlMind;
            if (relativeLayout8 != null) {
                relativeLayout8.setBackgroundResource(R.drawable.two_page_item_background_seven);
            }
            RelativeLayout relativeLayout9 = this.rlErrorBook;
            if (relativeLayout9 != null) {
                relativeLayout9.setBackgroundResource(R.drawable.two_page_item_background_eight);
            }
            RelativeLayout relativeLayout10 = this.rlResource;
            if (relativeLayout10 != null) {
                relativeLayout10.setBackgroundResource(R.drawable.two_page_item_background_two);
            }
            RelativeLayout relativeLayout11 = this.rlBox;
            if (relativeLayout11 != null) {
                relativeLayout11.setBackgroundResource(R.drawable.two_page_item_background_one);
            }
            RelativeLayout relativeLayout12 = this.rlWen;
            if (relativeLayout12 != null) {
                relativeLayout12.setBackgroundResource(R.drawable.two_page_item_background_four);
            }
            RelativeLayout relativeLayout13 = this.rlTai;
            if (relativeLayout13 != null) {
                relativeLayout13.setBackgroundResource(R.drawable.two_page_item_background_three);
            }
            RelativeLayout relativeLayout14 = this.rlPlay;
            if (relativeLayout14 != null) {
                relativeLayout14.setBackgroundResource(R.drawable.two_page_item_background_six);
            }
            RelativeLayout relativeLayout15 = this.rlPhoto;
            if (relativeLayout15 != null) {
                relativeLayout15.setBackgroundResource(R.drawable.two_page_item_background_five);
            }
            RelativeLayout relativeLayout16 = this.rlGuidence;
            if (relativeLayout16 != null) {
                relativeLayout16.setBackgroundResource(R.drawable.two_page_item_background_eight);
            }
            RelativeLayout relativeLayout17 = this.rlEdu;
            if (relativeLayout17 != null) {
                relativeLayout17.setBackgroundResource(R.drawable.two_page_item_background_seven);
            }
            TextView textView10 = this.tvPersonNote;
            if (textView10 != null) {
                textView10.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView11 = this.tvCaptureNote;
            if (textView11 != null) {
                textView11.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView12 = this.tvComposition;
            if (textView12 != null) {
                textView12.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView13 = this.tvMhVideo;
            if (textView13 != null) {
                textView13.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView14 = this.tvSelfLearn;
            if (textView14 != null) {
                textView14.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView15 = this.tvVote;
            if (textView15 != null) {
                textView15.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView16 = this.tvMind;
            if (textView16 != null) {
                textView16.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView17 = this.tvErrorBook;
            if (textView17 != null) {
                textView17.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView18 = this.tvResource;
            if (textView18 != null) {
                textView18.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView19 = this.tvBox;
            if (textView19 != null) {
                textView19.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView20 = this.tvWen;
            if (textView20 != null) {
                textView20.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView21 = this.tvTai;
            if (textView21 != null) {
                textView21.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView22 = this.tvPlay;
            if (textView22 != null) {
                textView22.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView23 = this.tvPhoto;
            if (textView23 != null) {
                textView23.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView24 = this.tvGuidence;
            if (textView24 != null) {
                textView24.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView25 = this.tvEdu;
            if (textView25 != null) {
                textView25.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView26 = this.tvPersonNoteDesc;
            if (textView26 != null) {
                textView26.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView27 = this.tvCaptureNoteDesc;
            if (textView27 != null) {
                textView27.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView28 = this.tvCompositionDesc;
            if (textView28 != null) {
                textView28.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView29 = this.tvMhVideoDesc;
            if (textView29 != null) {
                textView29.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView30 = this.tvSelfLearnDesc;
            if (textView30 != null) {
                textView30.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView31 = this.tvVoteDesc;
            if (textView31 != null) {
                textView31.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView32 = this.tvMindDesc;
            if (textView32 != null) {
                textView32.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView33 = this.tvErrorBookDesc;
            if (textView33 != null) {
                textView33.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView34 = this.tvResourceDesc;
            if (textView34 != null) {
                textView34.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView35 = this.tvBoxDesc;
            if (textView35 != null) {
                textView35.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView36 = this.tvWenDesc;
            if (textView36 != null) {
                textView36.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView37 = this.tvTaiDesc;
            if (textView37 != null) {
                textView37.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView38 = this.tvPlayDesc;
            if (textView38 != null) {
                textView38.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView39 = this.tvPhotoDesc;
            if (textView39 != null) {
                textView39.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView40 = this.tvGuidenceDesc;
            if (textView40 != null) {
                textView40.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            TextView textView41 = this.tvEduDesc;
            if (textView41 != null) {
                textView41.setTextColor(getResources().getColor(R.color.launcher_text_grey));
            }
            ImageView imageView = this.ivPhone;
            if (imageView != null) {
                imageView.setImageResource(R.mipmap.user_phone_pic_day);
            }
            TextView textView42 = this.tvPhone;
            if (textView42 != null) {
                textView42.setTextColor(getResources().getColor(R.color.black));
            }
            ImageView imageView2 = this.ivSettings;
            if (imageView2 != null) {
                imageView2.setImageResource(R.mipmap.launcher_settings_icon_day);
            }
            TextView textView43 = this.tvSettings;
            if (textView43 != null) {
                textView43.setTextColor(getResources().getColor(R.color.black));
            }
            ImageView imageView3 = this.ivDayNight;
            if (imageView3 != null) {
                imageView3.setImageResource(R.mipmap.status_day);
            }
            TextView textView44 = this.tvDayNight;
            if (textView44 != null) {
                textView44.setVisibility(0);
            }
            ImageView imageView4 = this.ivPhoneTwo;
            if (imageView4 != null) {
                imageView4.setImageResource(R.mipmap.user_phone_pic_day);
            }
            TextView textView45 = this.tvPhoneTwo;
            if (textView45 != null) {
                textView45.setTextColor(getResources().getColor(R.color.black));
            }
            ImageView imageView5 = this.ivSettingsTwo;
            if (imageView5 != null) {
                imageView5.setImageResource(R.mipmap.launcher_settings_icon_day);
            }
            TextView textView46 = this.tvSettingsTwo;
            if (textView46 != null) {
                textView46.setTextColor(getResources().getColor(R.color.black));
            }
            ImageView imageView6 = this.ivDayNightTwo;
            if (imageView6 != null) {
                imageView6.setImageResource(R.mipmap.status_day);
            }
            TextView textView47 = this.tvDayNightTwo;
            if (textView47 != null) {
                textView47.setVisibility(0);
            }
            ImageView imageView7 = this.ivPhoneThree;
            if (imageView7 != null) {
                imageView7.setImageResource(R.mipmap.user_phone_pic_day);
            }
            TextView textView48 = this.tvPhoneThree;
            if (textView48 != null) {
                textView48.setTextColor(getResources().getColor(R.color.black));
            }
            ImageView imageView8 = this.ivSettingsThree;
            if (imageView8 != null) {
                imageView8.setImageResource(R.mipmap.launcher_settings_icon_day);
            }
            TextView textView49 = this.tvSettingsThree;
            if (textView49 != null) {
                textView49.setTextColor(getResources().getColor(R.color.black));
            }
            ImageView imageView9 = this.ivDayNightThree;
            if (imageView9 != null) {
                imageView9.setImageResource(R.mipmap.status_day);
            }
            TextView textView50 = this.tvDayNightThree;
            if (textView50 != null) {
                textView50.setVisibility(0);
                return;
            }
            return;
        }
        RelativeLayout relativeLayout18 = this.rlLauncherMainBackground;
        if (relativeLayout18 != null) {
            relativeLayout18.setBackgroundColor(getResources().getColor(R.color.launcher_background_night));
        }
        LinearLayout linearLayout4 = this.llPageOne;
        if (linearLayout4 != null) {
            linearLayout4.setBackgroundColor(getResources().getColor(R.color.launcher_background_night));
        }
        LinearLayout linearLayout5 = this.llPageTwo;
        if (linearLayout5 != null) {
            linearLayout5.setBackgroundColor(getResources().getColor(R.color.launcher_background_night));
        }
        LinearLayout linearLayout6 = this.llPageThree;
        if (linearLayout6 != null) {
            linearLayout6.setBackgroundColor(getResources().getColor(R.color.launcher_background_night));
        }
        TextView textView51 = this.tvUserName;
        if (textView51 != null) {
            textView51.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView52 = this.tvUserCls;
        if (textView52 != null) {
            textView52.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView53 = this.tvUserNo;
        if (textView53 != null) {
            textView53.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView54 = this.tvUserNameTwo;
        if (textView54 != null) {
            textView54.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView55 = this.tvUserClsTwo;
        if (textView55 != null) {
            textView55.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView56 = this.tvUserNoTwo;
        if (textView56 != null) {
            textView56.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView57 = this.tvUserNameThree;
        if (textView57 != null) {
            textView57.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView58 = this.tvUserClsThree;
        if (textView58 != null) {
            textView58.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView59 = this.tvUserNoThree;
        if (textView59 != null) {
            textView59.setTextColor(getResources().getColor(R.color.white));
        }
        RelativeLayout relativeLayout19 = this.rlPersonNote;
        if (relativeLayout19 != null) {
            relativeLayout19.setBackgroundResource(R.drawable.two_page_item_background_one_night);
        }
        RelativeLayout relativeLayout20 = this.rlCaptureNote;
        if (relativeLayout20 != null) {
            relativeLayout20.setBackgroundResource(R.drawable.two_page_item_background_two_night);
        }
        RelativeLayout relativeLayout21 = this.rlComposition;
        if (relativeLayout21 != null) {
            relativeLayout21.setBackgroundResource(R.drawable.two_page_item_background_three_night);
        }
        RelativeLayout relativeLayout22 = this.rlMhVideo;
        if (relativeLayout22 != null) {
            relativeLayout22.setBackgroundResource(R.drawable.two_page_item_background_four_night);
        }
        RelativeLayout relativeLayout23 = this.rlSelfLearn;
        if (relativeLayout23 != null) {
            relativeLayout23.setBackgroundResource(R.drawable.two_page_item_background_five_night);
        }
        RelativeLayout relativeLayout24 = this.rlVote;
        if (relativeLayout24 != null) {
            relativeLayout24.setBackgroundResource(R.drawable.two_page_item_background_six_night);
        }
        RelativeLayout relativeLayout25 = this.rlMind;
        if (relativeLayout25 != null) {
            relativeLayout25.setBackgroundResource(R.drawable.two_page_item_background_seven_night);
        }
        RelativeLayout relativeLayout26 = this.rlErrorBook;
        if (relativeLayout26 != null) {
            relativeLayout26.setBackgroundResource(R.drawable.two_page_item_background_eight_night);
        }
        RelativeLayout relativeLayout27 = this.rlResource;
        if (relativeLayout27 != null) {
            relativeLayout27.setBackgroundResource(R.drawable.two_page_item_background_two_night);
        }
        RelativeLayout relativeLayout28 = this.rlBox;
        if (relativeLayout28 != null) {
            relativeLayout28.setBackgroundResource(R.drawable.two_page_item_background_one_night);
        }
        RelativeLayout relativeLayout29 = this.rlWen;
        if (relativeLayout29 != null) {
            relativeLayout29.setBackgroundResource(R.drawable.two_page_item_background_four_night);
        }
        RelativeLayout relativeLayout30 = this.rlTai;
        if (relativeLayout30 != null) {
            relativeLayout30.setBackgroundResource(R.drawable.two_page_item_background_three_night);
        }
        RelativeLayout relativeLayout31 = this.rlPlay;
        if (relativeLayout31 != null) {
            relativeLayout31.setBackgroundResource(R.drawable.two_page_item_background_six_night);
        }
        RelativeLayout relativeLayout32 = this.rlPhoto;
        if (relativeLayout32 != null) {
            relativeLayout32.setBackgroundResource(R.drawable.two_page_item_background_five_night);
        }
        RelativeLayout relativeLayout33 = this.rlGuidence;
        if (relativeLayout33 != null) {
            relativeLayout33.setBackgroundResource(R.drawable.two_page_item_background_eight_night);
        }
        RelativeLayout relativeLayout34 = this.rlEdu;
        if (relativeLayout34 != null) {
            relativeLayout34.setBackgroundResource(R.drawable.two_page_item_background_seven_night);
        }
        TextView textView60 = this.tvPersonNote;
        if (textView60 != null) {
            textView60.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView61 = this.tvCaptureNote;
        if (textView61 != null) {
            textView61.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView62 = this.tvComposition;
        if (textView62 != null) {
            textView62.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView63 = this.tvMhVideo;
        if (textView63 != null) {
            textView63.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView64 = this.tvSelfLearn;
        if (textView64 != null) {
            textView64.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView65 = this.tvVote;
        if (textView65 != null) {
            textView65.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView66 = this.tvMind;
        if (textView66 != null) {
            textView66.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView67 = this.tvErrorBook;
        if (textView67 != null) {
            textView67.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView68 = this.tvResource;
        if (textView68 != null) {
            textView68.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView69 = this.tvBox;
        if (textView69 != null) {
            textView69.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView70 = this.tvWen;
        if (textView70 != null) {
            textView70.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView71 = this.tvTai;
        if (textView71 != null) {
            textView71.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView72 = this.tvPlay;
        if (textView72 != null) {
            textView72.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView73 = this.tvPhoto;
        if (textView73 != null) {
            textView73.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView74 = this.tvGuidence;
        if (textView74 != null) {
            textView74.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView75 = this.tvEdu;
        if (textView75 != null) {
            textView75.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView76 = this.tvPersonNoteDesc;
        if (textView76 != null) {
            textView76.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView77 = this.tvCaptureNoteDesc;
        if (textView77 != null) {
            textView77.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView78 = this.tvCompositionDesc;
        if (textView78 != null) {
            textView78.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView79 = this.tvMhVideoDesc;
        if (textView79 != null) {
            textView79.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView80 = this.tvSelfLearnDesc;
        if (textView80 != null) {
            textView80.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView81 = this.tvVoteDesc;
        if (textView81 != null) {
            textView81.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView82 = this.tvMindDesc;
        if (textView82 != null) {
            textView82.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView83 = this.tvErrorBookDesc;
        if (textView83 != null) {
            textView83.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView84 = this.tvResourceDesc;
        if (textView84 != null) {
            textView84.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView85 = this.tvBoxDesc;
        if (textView85 != null) {
            textView85.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView86 = this.tvWenDesc;
        if (textView86 != null) {
            textView86.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView87 = this.tvTaiDesc;
        if (textView87 != null) {
            textView87.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView88 = this.tvPlayDesc;
        if (textView88 != null) {
            textView88.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView89 = this.tvPhotoDesc;
        if (textView89 != null) {
            textView89.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView90 = this.tvGuidenceDesc;
        if (textView90 != null) {
            textView90.setTextColor(getResources().getColor(R.color.white));
        }
        TextView textView91 = this.tvEduDesc;
        if (textView91 != null) {
            textView91.setTextColor(getResources().getColor(R.color.white));
        }
        ImageView imageView10 = this.ivPhone;
        if (imageView10 != null) {
            imageView10.setImageResource(R.mipmap.user_phone_pic_night);
        }
        TextView textView92 = this.tvPhone;
        if (textView92 != null) {
            textView92.setTextColor(getResources().getColor(R.color.white));
        }
        ImageView imageView11 = this.ivSettings;
        if (imageView11 != null) {
            imageView11.setImageResource(R.mipmap.launcher_settings_icon_night);
        }
        TextView textView93 = this.tvSettings;
        if (textView93 != null) {
            textView93.setTextColor(getResources().getColor(R.color.white));
        }
        ImageView imageView12 = this.ivDayNight;
        if (imageView12 != null) {
            imageView12.setImageResource(R.mipmap.status_night);
        }
        TextView textView94 = this.tvDayNight;
        if (textView94 != null) {
            textView94.setVisibility(8);
        }
        ImageView imageView13 = this.ivPhoneTwo;
        if (imageView13 != null) {
            imageView13.setImageResource(R.mipmap.user_phone_pic_night);
        }
        TextView textView95 = this.tvPhoneTwo;
        if (textView95 != null) {
            textView95.setTextColor(getResources().getColor(R.color.white));
        }
        ImageView imageView14 = this.ivSettingsTwo;
        if (imageView14 != null) {
            imageView14.setImageResource(R.mipmap.launcher_settings_icon_night);
        }
        TextView textView96 = this.tvSettingsTwo;
        if (textView96 != null) {
            textView96.setTextColor(getResources().getColor(R.color.white));
        }
        ImageView imageView15 = this.ivDayNightTwo;
        if (imageView15 != null) {
            imageView15.setImageResource(R.mipmap.status_night);
        }
        TextView textView97 = this.tvDayNightTwo;
        if (textView97 != null) {
            textView97.setVisibility(8);
        }
        ImageView imageView16 = this.ivPhoneThree;
        if (imageView16 != null) {
            imageView16.setImageResource(R.mipmap.user_phone_pic_night);
        }
        TextView textView98 = this.tvPhoneThree;
        if (textView98 != null) {
            textView98.setTextColor(getResources().getColor(R.color.white));
        }
        ImageView imageView17 = this.ivSettingsThree;
        if (imageView17 != null) {
            imageView17.setImageResource(R.mipmap.launcher_settings_icon_night);
        }
        TextView textView99 = this.tvSettingsThree;
        if (textView99 != null) {
            textView99.setTextColor(getResources().getColor(R.color.white));
        }
        ImageView imageView18 = this.ivDayNightThree;
        if (imageView18 != null) {
            imageView18.setImageResource(R.mipmap.status_night);
        }
        TextView textView100 = this.tvDayNightThree;
        if (textView100 != null) {
            textView100.setVisibility(8);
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
        this.wvChatWebview.addJavascriptInterface(this.mJsBridge, "bridge");
        this.wvChatWebview.clearCache(false);
        this.wvChatWebview.clearHistory();
        this.wvChatWebview.setWebChromeClient(new WebChromeClient() { // from class: com.mohen.edu.main.ViewPagerLauncherActivity.3
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                Log.d("johnson", "newProgress is " + i);
                if (i == 100) {
                    ViewPagerLauncherActivity.this.rlLoadingProgress.setVisibility(8);
                } else {
                    ViewPagerLauncherActivity.this.tvProgressHint.setText(ViewPagerLauncherActivity.this.getString(R.string.chat_load_progress, new Object[]{i + "%"}));
                }
            }
        });
        this.wvChatWebview.setWebViewClient(new WebViewClient() { // from class: com.mohen.edu.main.ViewPagerLauncherActivity.4
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
                ViewPagerLauncherActivity.this.rlLoadingProgress.setVisibility(8);
                ViewPagerLauncherActivity.this.rlRefresh.setVisibility(0);
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                ViewPagerLauncherActivity.this.rlLoadingProgress.setVisibility(8);
            }
        });
    }

    public void callOpenClassGroup(String str) {
        Intent intent = new Intent();
        intent.putExtra(ClassGroupActivity.KEY_SHOW, false);
        intent.putExtra("gid", str);
        intent.setClass(this, ClassGroupActivity.class);
        startActivity(intent);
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
        Log.d("johnson", "ViewPagerLauncher callJs " + str + ", param1 is " + str2 + ", param2 is " + str3);
        CustomWebView customWebView = this.wvChatWebview;
        if (customWebView != null) {
            customWebView.post(new Runnable() { // from class: com.mohen.edu.main.ViewPagerLauncherActivity.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ViewPagerLauncherActivity.this.wvChatWebview.loadUrl(BridgeUtil.JAVASCRIPT_STR + str + "('" + str2 + "','" + str3 + "')");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    public void openClassGroupError() {
        Log.d("johnson", "openClassGroupError");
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
            startActivity(new Intent("android.settings.WIFI_SETTINGS"));
            return;
        }
        if (view.getId() == R.id.rlPhoneArea || view.getId() == R.id.rlPhoneAreaTwo || view.getId() == R.id.rlPhoneAreaThree) {
            Log.d("johnson", "will switch to phone activity");
            startActivity(new Intent(this, (Class<?>) PhoneMainActivity.class));
        } else {
            if (view.getId() == R.id.ivDayNight || view.getId() == R.id.ivDayNightTwo || view.getId() == R.id.ivDayNightThree) {
                this.isWhiteDay = !this.isWhiteDay;
                switchAllBackground();
                setTipsFocus(this.pageIndex);
                LogoHelper.setNewLogo(MoHenApplication.moHenSelf.getSettingsLogo(), this.ivLogo, this.isWhiteDay);
                return;
            }
            clickMenu(view);
        }
    }

    private void clickMenu(View view) {
        if (view.getId() == R.id.rlRefresh) {
            this.rlRefresh.setVisibility(8);
            loadChat();
            return;
        }
        if (view.getId() == R.id.rlItemOne) {
            MoHenApplication.hookWebView();
            MoHenPractice.init(this, "", ImportantUrl.getActualAddressPreURL(), getMyInfo().getUserKey(), getMyInfo().getUserId(), getMyInfo().getUserName(), getMyInfo().getUserSchool(), DevicesModel.getDeviceStyle(), DevicesModel.isUseFingerWrite(this.mContext, DevicesModel.getDeviceStyle()), Configure.isOldVersion, MoHenApplication.moHenSelf.isControlHand()).startNewPractice(false);
            return;
        }
        if (view.getId() == R.id.rlItemTwo) {
            startActivity(new Intent(this, (Class<?>) PaperHomeworkActivity.class));
            return;
        }
        if (view.getId() == R.id.rlItemThree) {
            startActivity(new Intent(this, (Class<?>) LessonNoteActivity.class));
            return;
        }
        if (view.getId() == R.id.rlItemFour) {
            startActivity(new Intent(this, (Class<?>) ResourceSharedActivity.class));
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
        if (view.getId() == R.id.rlComposition) {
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
            moHenPracticeInit.setPracticeShowPenSettingsCallback(new MoHenPractice.PracticeShowPenSettingsCallback() { // from class: com.mohen.edu.main.ViewPagerLauncherActivity.6
                @Override // com.mohen.practice.MoHenPractice.PracticeShowPenSettingsCallback
                public void callShowPenSettings(View view2, InkView inkView) {
                    Log.d("johnson", "practice module call show pen settings");
                    MoHenApplication.moHenSelf.setView(view2);
                    MoHenApplication.moHenSelf.setInkView(inkView);
                    ViewPagerLauncherActivity.this.showPenSettingsWindow();
                }

                @Override // com.mohen.practice.MoHenPractice.PracticeShowPenSettingsCallback
                public void onPause() {
                    ViewPagerLauncherActivity.this.runOnUiThread(new Runnable() { // from class: com.mohen.edu.main.ViewPagerLauncherActivity.6.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (ViewPagerLauncherActivity.this.penSettingsWindow == null || !ViewPagerLauncherActivity.this.penSettingsWindow.isShowing()) {
                                return;
                            }
                            ViewPagerLauncherActivity.this.penSettingsWindow.dismiss();
                        }
                    });
                }
            });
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
            if (DevicesModel.getDeviceStyle() == 6 || DevicesModel.getDeviceStyle() == 7 || DevicesModel.getDeviceStyle() == 8 || DevicesModel.getDeviceStyle() == 28 || DevicesModel.getDeviceStyle() == 37 || DevicesModel.getDeviceStyle() == 31 || DevicesModel.getDeviceStyle() == 34 || DevicesModel.getDeviceStyle() == 38 || DevicesModel.getDeviceStyle() == 39 || DevicesModel.getDeviceStyle() == 41) {
                MoHenApplication.moHenSelf.startDefineApplication(Configure.NEW_CONTROL[0], Configure.NEW_CONTROL[1], false);
                return;
            } else {
                MoHenApplication.moHenSelf.startDefineApplication(Configure.NEW_APPS[0], Configure.NEW_APPS[1], false);
                return;
            }
        }
        if (view.getId() == R.id.rlWen) {
            startActivity(new Intent(this, (Class<?>) WenXueActivity.class));
            return;
        }
        if (view.getId() == R.id.rlTai) {
            startActivity(new Intent(this, (Class<?>) NewTaiVideoActivity.class));
            return;
        }
        if (view.getId() == R.id.rlPlay) {
            MoHenApplication.moHenSelf.startDefineApplication(Configure.NEW_MEDIA_PLAYER[0], Configure.NEW_MEDIA_PLAYER[1], false);
            return;
        }
        if (view.getId() == R.id.rlPhoto) {
            startActivity(new Intent(this, (Class<?>) SyncPhotoActivity.class));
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
                ServerConfigInfo.setSoftwareConfig(str);
                checkCloseHuaweiMenu();
                sendBroadcast(new Intent(SuspendWindowService.BROADCAST_GET_SETTINGS));
                if (DevicesModel.isBelongHuaWeiSeries()) {
                    this.mHandler.removeMessages(0);
                } else if (!MoHenApplication.isServiceWork(this, "com.mohen.edu.main.server.UpgradeService")) {
                    PermissionManager.startServiceByVersion(this, UpgradeService.class);
                }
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

    private void setDefineResourceName(TextView textView) {
        String functionDefineResource = MoHenApplication.moHenSelf.getFunctionDefineResource();
        if (functionDefineResource == null || functionDefineResource.equalsIgnoreCase("")) {
            textView.setText(getResources().getString(R.string.nineold_app_store_value));
        } else if (functionDefineResource.trim().equalsIgnoreCase(getString(R.string.nineold_app_store_value_class))) {
            textView.setText(functionDefineResource);
        } else {
            textView.setText(getResources().getString(R.string.nineold_app_store_value));
        }
    }

    private int getRightPageViewType() {
        UserInfo myInfo = getMyInfo();
        if (myInfo == null) {
            return 4;
        }
        if (DevicesModel.getDeviceStyle() == 13) {
            return 3;
        }
        if (MoHenApplication.moHenSelf.getFunctionDailyLearn()) {
            return 1;
        }
        if (Integer.parseInt(myInfo.getUserGrade()) > 6 || DevicesModel.getDeviceStyle() == 0 || DevicesModel.getDeviceStyle() == 24 || !Configure.openLinglongEdu) {
            return MoHenApplication.moHenSelf.getFunctionOpenLive() ? 5 : 4;
        }
        return 2;
    }

    private void downloadUserIcon() {
        if (this.userInfo == null) {
            return;
        }
        PRDownloader.download(ImportantUrl.getPhotoAddressPreDefine() + this.userInfo.getUserIcon(), "/sdcard/mohen/", "user_photo.png").build().setOnProgressListener(new OnProgressListener() { // from class: com.mohen.edu.main.ViewPagerLauncherActivity.8
            @Override // com.downloader.OnProgressListener
            public void onProgress(Progress progress) {
                long j = progress.currentBytes;
                long j2 = progress.totalBytes;
            }
        }).start(new OnDownloadListener() { // from class: com.mohen.edu.main.ViewPagerLauncherActivity.7
            @Override // com.downloader.OnDownloadListener
            public void onError(Error error) {
            }

            @Override // com.downloader.OnDownloadListener
            public void onDownloadComplete() {
                ViewPagerLauncherActivity.this.mHandler.sendEmptyMessage(1);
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
        this.penSettingsWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.mohen.edu.main.ViewPagerLauncherActivity.9
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                Log.d("johnson", "penSettings onDismiss");
                ViewPagerLauncherActivity viewPagerLauncherActivity = ViewPagerLauncherActivity.this;
                viewPagerLauncherActivity.fontAttr = viewPagerLauncherActivity.penSettingsParent.getFontAttr();
                MoHenApplication.moHenSelf.getInkView().setStrokeWidth(ViewPagerLauncherActivity.this.fontAttr.getThickness());
                MoHenApplication.moHenSelf.getInkView().setStrokeColor(ViewPagerLauncherActivity.this.fontAttr.getColor());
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
