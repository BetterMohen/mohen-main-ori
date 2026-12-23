package com.mohen.edu.main;

import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.provider.Settings;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import com.mohen.edu.main.action.SubmitSysInfo;
import com.mohen.edu.main.action.SysInfo;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.bean.ActiveClass;
import com.mohen.edu.main.composition.CompositionEnterActivity;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.core.ServerConfigInfo;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.LingLongEntity;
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
import com.mohen.edu.main.sync.write.OldMyScoreResultActivity;
import com.mohen.edu.main.util.BitmapUtil;
import com.mohen.edu.main.util.BroadcastUtil;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.LoginUtils;
import com.mohen.edu.main.util.MD5Utils;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.util.SecretUtil;
import com.mohen.edu.main.util.StringUtil;
import com.mohen.edu.main.util.ToolsUtil;
import com.mohen.edu.main.video.VideoInfoActivity;
import com.mohen.edu.main.view.ModifyPasswordDialog;
import com.mohen.edu.main.view.MyToggleButton;
import com.mohen.edu.main.view.Win8ChildView;
import com.mohen.edu.main.vote.VoteListMainActivity;
import com.mohen.ink.InkView;
import com.mohen.practice.MoHenPractice;
import com.nostra13.universalimageloader.core.ImageLoader;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONArray;
import org.mozilla.thirdparty.com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;

/* JADX INFO: loaded from: classes.dex */
public class NewLauncherActivity extends BaseActivity implements ViewPager.OnPageChangeListener, LauncherHelper.LauncherCallback {
    public static final int MSG_CHECK_UPGRADE = 0;
    public static final int MSG_DOWNLOADED_USER_PHOTO = 1;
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
    private ImageView ivLessonNoteSign;
    private ImageView ivLoginStatus;
    private ImageView ivMicroVideoIcon;
    private ImageView ivPhone;
    private ImageView ivRangeSwitchSign;
    private ImageView ivwifiIcon;
    private Win8ChildView leftEightChild;
    private Win8ChildView leftFiveChild;
    private Win8ChildView leftFourChild;
    private Win8ChildView leftNineChild;
    private Win8ChildView leftOneChild;
    private Win8ChildView leftSevenChild;
    private Win8ChildView leftSixChild;
    private Win8ChildView leftThreeChild;
    private Win8ChildView leftTwoChild;
    private AppHelper mAppHelper;
    private IntentFilter mFilter;
    private JazzyViewPager mJazzy;
    private LauncherHelper mLauncherHelper;
    private DbManager mManager;
    private MyToggleButton mtbSwitchUiMode;
    private TextView name;
    private TextView newInfoToast;
    private Win8ChildView new_cv_1;
    private Win8ChildView new_cv_2;
    private Win8ChildView new_cv_3;
    private Win8ChildView new_cv_4;
    private Win8ChildView new_cv_5;
    private Win8ChildView new_cv_6;
    private Win8ChildView new_cv_7;
    private TextView num;
    protected NotePenSettingsView penSettingsParent;
    protected PopupWindow penSettingsWindow;
    private ImageView photo;
    private Win8ChildView rightFiveChild;
    private Win8ChildView rightFourChild;
    private Win8ChildView rightOneChild;
    private Win8ChildView rightSixChild;
    private Win8ChildView rightThreeChild;
    private Win8ChildView rightTwoChild;
    private RelativeLayout rlLauncherMainBackground;
    private RelativeLayout rlNetSettings;
    private ImageView[] tips;
    private TextView tvLauncherMainTitle;
    private ImageView tvLogoInfo;
    private TextView tvMicroVideoName;
    private TextView userClass;
    private UserInfo userInfo;
    private int childCount = 3;
    private BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.NewLauncherActivity.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Log.d("johnson", "receive broadcast BROADCAST_UPDATE_LOGIN_RANGE");
            if (intent.getAction().toString().equals(Configure.BroadcastKey.LOGO_CHANGED_SETTINGS_BROADCAST)) {
                LogoHelper.setLauncherLogo(MoHenApplication.moHenSelf.getSettingsLogo(), NewLauncherActivity.this.tvLogoInfo, NewLauncherActivity.this.tvLauncherMainTitle);
                return;
            }
            if (intent.getAction().toString().equals(ProtectedEyesUtils.BRAODCAST_CHANGED_UI_MODEL)) {
                NewLauncherActivity.this.getWindow().getDecorView().invalidate();
                return;
            }
            if (intent.getAction().toString().equals(Configure.BroadcastKey.BROADCAST_RECEIVE_CLASS_NOTE)) {
                if (NewLauncherActivity.this.ivLessonNoteSign != null) {
                    NewLauncherActivity.this.ivLessonNoteSign.setVisibility(0);
                    return;
                }
                return;
            }
            if (intent.getAction().toString().equals(Configure.BroadcastKey.BROADCAST_RECEIVE_HOMEWORK)) {
                return;
            }
            if (intent.getAction().toString().equals(Configure.BroadcastKey.BROADCAST_UPDATE_CLASS_INFO)) {
                ActiveClass activeClass = MoHenApplication.moHenSelf.getmCurActiveClass();
                if (activeClass == null || NewLauncherActivity.this.userClass == null) {
                    if (NewLauncherActivity.this.userClass != null) {
                        NewLauncherActivity.this.userClass.setText(NewLauncherActivity.this.getString(R.string.launcher_user_class_text, new Object[]{NewLauncherActivity.this.userInfo.getUserGradeName() + NewLauncherActivity.this.userInfo.getUserClassName()}));
                        return;
                    }
                    return;
                }
                NewLauncherActivity.this.userClass.setText(NewLauncherActivity.this.getString(R.string.launcher_user_class_text, new Object[]{NewLauncherActivity.this.userInfo.getUserGradeName() + activeClass.getName()}));
                return;
            }
            if (intent.getAction().toString().equalsIgnoreCase(Configure.BroadcastKey.BROADCAST_UPDATE_LOGIN_RANGE)) {
                NewLauncherActivity.this.setRangeStatus();
            }
        }
    };
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.NewLauncherActivity.2
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                if (!MoHenApplication.isServiceWork(NewLauncherActivity.this, "com.mohen.edu.main.server.UpgradeService")) {
                    NewLauncherActivity.this.checkPrepareInfo();
                    return;
                } else {
                    NewLauncherActivity.this.mHandler.removeMessages(0);
                    return;
                }
            }
            if (message.what == 1) {
                if (NewLauncherActivity.this.photo != null) {
                    NewLauncherActivity.this.photo.setImageBitmap(BitmapFactory.decodeFile("/sdcard/mohen/user_photo.png"));
                }
            } else if (message.what == 2) {
                if (PhoneUtils.isTowSimCardExist(NewLauncherActivity.this)) {
                    Log.d("johnson", "exist two sim card, will logout");
                    MoHenApplication.moHenSelf.showToast("系统不允许插入两张SIM卡，请知悉");
                    MoHenApplication.moHenSelf.executeLogout();
                } else {
                    final PhoneHelper phoneHelper = new PhoneHelper(NewLauncherActivity.this);
                    phoneHelper.setPhoneUtilCallback(new PhoneHelper.PhoneUtilCallback() { // from class: com.mohen.edu.main.NewLauncherActivity.2.1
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
                                if (PhoneUtils.getICCID(NewLauncherActivity.this).equalsIgnoreCase(str)) {
                                    Log.d("johnson", "getMyPhoneIccid is same with sim iccid");
                                    if (NewLauncherActivity.this.getMyInfo() != null) {
                                        phoneHelper.updatePhoneInfos(NewLauncherActivity.this.getMyInfo().getUserKey(), MoHenApplication.moHenSelf.getSchoolId());
                                        return;
                                    }
                                    return;
                                }
                                if (NewLauncherActivity.this.getMyInfo() != null) {
                                    phoneHelper.checkAccountByICCID(NewLauncherActivity.this.getMyInfo().getUserKey(), PhoneUtils.getICCID(NewLauncherActivity.this));
                                }
                            }
                        }

                        @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
                        public void hasSetIMEI(boolean z, String str) {
                            if (!z || NewLauncherActivity.this.getMyInfo() == null) {
                                return;
                            }
                            phoneHelper.getBindICCID(NewLauncherActivity.this.getMyInfo().getUserKey());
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
                    if (NewLauncherActivity.this.getMyInfo() != null) {
                        phoneHelper.checkHasSetImei(NewLauncherActivity.this.getMyInfo().getUserKey());
                    }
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
        Log.d("johnson", "NewLauncherActivity onCreate");
        requestWindowFeature(1);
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
        createPathIfNeccessary();
        UserInfo myInfo = getMyInfo();
        this.userInfo = myInfo;
        if (myInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
        } else {
            setContentView(R.layout.activity_launcher);
            initView(bundle);
            LogoHelper.setLauncherLogo(MoHenApplication.moHenSelf.getSettingsLogo(), this.tvLogoInfo, this.tvLauncherMainTitle);
            addSuspendWindow();
            findViewById(R.id.launcher_exit_tv).setOnClickListener(this);
            addDefaultPasswordHint();
        }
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
        TextView textView;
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
        if (MoHenApplication.moHenSelf.getmCurActiveClass() != null && (textView = this.userClass) != null) {
            textView.setText(getString(R.string.launcher_user_class_text, new Object[]{this.userInfo.getUserGradeName() + MoHenApplication.moHenSelf.getmCurActiveClass().getName()}));
        } else {
            TextView textView2 = this.userClass;
            if (textView2 != null) {
                textView2.setText(getString(R.string.launcher_user_class_text, new Object[]{this.userInfo.getUserGradeName() + this.userInfo.getUserClassName()}));
            }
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
        if (MoHenApplication.moHenSelf.getStudentLoginRange() == 1) {
            if (this.ivRangeSwitchSign != null) {
                if (ProtectedEyesUtils.getUIMode() == 0) {
                    this.ivRangeSwitchSign.setImageResource(R.drawable.login_range_switch_home);
                    return;
                } else {
                    if (ProtectedEyesUtils.getUIMode() == 1) {
                        this.ivRangeSwitchSign.setImageResource(R.drawable.login_range_switch_home_eyes);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (MoHenApplication.moHenSelf.getStudentLoginRange() != 0 || this.ivRangeSwitchSign == null) {
            return;
        }
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.ivRangeSwitchSign.setImageResource(R.drawable.login_range_switch_school);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            this.ivRangeSwitchSign.setImageResource(R.drawable.login_range_switch_school_eyes);
        }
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
        this.rlNetSettings = (RelativeLayout) findViewById(R.id.rlNetSettings);
        ImageView imageView = (ImageView) findViewById(R.id.wifiIcon);
        this.ivwifiIcon = imageView;
        imageView.setOnClickListener(this);
        if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 7 || DevicesModel.getDeviceStyle() == 6 || DevicesModel.getDeviceStyle() == 8 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 10 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 13 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 28 || DevicesModel.getDeviceStyle() == 37 || DevicesModel.getDeviceStyle() == 31 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33 || DevicesModel.getDeviceStyle() == 34 || DevicesModel.getDeviceStyle() == 38 || DevicesModel.getDeviceStyle() == 39 || DevicesModel.getDeviceStyle() == 41) {
            this.rlNetSettings.setVisibility(0);
        } else {
            this.rlNetSettings.setVisibility(8);
        }
        this.rlLauncherMainBackground = (RelativeLayout) findViewById(R.id.rlLauncherMainBackground);
        this.tvLogoInfo = (ImageView) findViewById(R.id.launcher_logo);
        this.tvLauncherMainTitle = (TextView) findViewById(R.id.launcher_main_title);
        this.mtbSwitchUiMode = (MyToggleButton) findViewById(R.id.mtbSwitchUiModel);
        if (Configure.isSupportProtectEyes) {
            this.mtbSwitchUiMode.setVisibility(0);
        } else {
            this.mtbSwitchUiMode.setVisibility(8);
        }
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.launcher_tips_ll);
        this.tips = new ImageView[this.childCount];
        for (int i = 0; i < this.childCount; i++) {
            this.tips[i] = new ImageView(this);
            if (i == 1) {
                this.tips[i].setImageResource(R.drawable.tip_sel);
            } else {
                this.tips[i].setImageResource(R.drawable.tip_nor);
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(new ViewGroup.LayoutParams((int) getResources().getDimension(R.dimen.launcher_tips_size), (int) getResources().getDimension(R.dimen.launcher_tips_size)));
            layoutParams.leftMargin = 5;
            layoutParams.rightMargin = 5;
            viewGroup.addView(this.tips[i], layoutParams);
        }
        refreshTop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshTop() {
        if (ProtectedEyesUtils.getUIMode() == 1) {
            this.tvLauncherMainTitle.setTextColor(Color.parseColor("#2e2d21"));
            this.rlLauncherMainBackground.setBackgroundResource(R.drawable.launcher_background_win8_eyes);
            this.mtbSwitchUiMode.setSlideBackground(R.drawable.toggle_background_eyes);
            this.mtbSwitchUiMode.setSlideImage(R.drawable.toggle_image_right_eyes);
            this.mtbSwitchUiMode.setOpened(true);
            LogoHelper.setLauncherLogo(MoHenApplication.moHenSelf.getSettingsLogo(), this.tvLogoInfo, this.tvLauncherMainTitle);
        } else if (ProtectedEyesUtils.getUIMode() == 0) {
            this.tvLauncherMainTitle.setTextColor(-1);
            this.rlLauncherMainBackground.setBackgroundResource(R.drawable.launcher_background_win8);
            this.mtbSwitchUiMode.setSlideBackground(R.drawable.toggle_background);
            this.mtbSwitchUiMode.setSlideImage(R.drawable.toggle_image_left_eyes);
            this.mtbSwitchUiMode.setOpened(false);
            LogoHelper.setLauncherLogo(MoHenApplication.moHenSelf.getSettingsLogo(), this.tvLogoInfo, this.tvLauncherMainTitle);
        }
        this.mtbSwitchUiMode.setOnToggleListener(new MyToggleButton.OnToggleListener() { // from class: com.mohen.edu.main.NewLauncherActivity.3
            @Override // com.mohen.edu.main.view.MyToggleButton.OnToggleListener
            public void onToggleChanged(MyToggleButton myToggleButton, boolean z) {
                if (z) {
                    ProtectedEyesUtils.setUIModel(1);
                    DbManager dbManager = NewLauncherActivity.this.mManager;
                    NewLauncherActivity newLauncherActivity = NewLauncherActivity.this;
                    dbManager.updateUserUIMode(newLauncherActivity, newLauncherActivity.userInfo.getUserKey(), 1);
                } else {
                    ProtectedEyesUtils.setUIModel(0);
                    DbManager dbManager2 = NewLauncherActivity.this.mManager;
                    NewLauncherActivity newLauncherActivity2 = NewLauncherActivity.this;
                    dbManager2.updateUserUIMode(newLauncherActivity2, newLauncherActivity2.userInfo.getUserKey(), 0);
                }
                NewLauncherActivity.this.refreshTop();
                NewLauncherActivity.this.updatePageOne();
                NewLauncherActivity.this.updatePageLeft();
                NewLauncherActivity.this.updatePageRight();
                NewLauncherActivity.this.updateSwitchLoginRangeUI(MoHenApplication.moHenSelf.getStudentLoginRange());
                NewLauncherActivity.this.mtbSwitchUiMode.setOpened(z);
                NewLauncherActivity.this.sendBroadcast(new Intent(ProtectedEyesUtils.BRAODCAST_CHANGED_UI_MODEL));
            }
        });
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
        this.mJazzy.setCurrentItem(1);
        this.mJazzy.setPageMargin(30);
        this.mJazzy.setOnPageChangeListener(this);
    }

    private class MainAdapter extends PagerAdapter {
        private MainAdapter() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i) {
            View viewInflate = null;
            if (i == 0) {
                viewInflate = LayoutInflater.from(NewLauncherActivity.this).inflate(R.layout.adapter_nineold_left, viewGroup, false);
                NewLauncherActivity.this.leftOneChild = (Win8ChildView) viewInflate.findViewById(R.id.leftOneChild);
                NewLauncherActivity.this.leftTwoChild = (Win8ChildView) viewInflate.findViewById(R.id.leftTwoChild);
                NewLauncherActivity.this.leftThreeChild = (Win8ChildView) viewInflate.findViewById(R.id.leftThreeChild);
                NewLauncherActivity.this.leftFourChild = (Win8ChildView) viewInflate.findViewById(R.id.leftFourChild);
                NewLauncherActivity.this.leftFiveChild = (Win8ChildView) viewInflate.findViewById(R.id.leftFiveChild);
                NewLauncherActivity.this.leftSixChild = (Win8ChildView) viewInflate.findViewById(R.id.leftSixChild);
                NewLauncherActivity.this.leftSevenChild = (Win8ChildView) viewInflate.findViewById(R.id.leftSevenChild);
                NewLauncherActivity.this.leftEightChild = (Win8ChildView) viewInflate.findViewById(R.id.leftEightChild);
                NewLauncherActivity.this.leftNineChild = (Win8ChildView) viewInflate.findViewById(R.id.leftNineChild);
                NewLauncherActivity.this.ivLessonNoteSign = (ImageView) viewInflate.findViewById(R.id.ivLeftOneNewSign);
                NewLauncherActivity.this.leftOneChild.setOnClickListener(NewLauncherActivity.this);
                NewLauncherActivity.this.leftTwoChild.setOnClickListener(NewLauncherActivity.this);
                NewLauncherActivity.this.leftThreeChild.setOnClickListener(NewLauncherActivity.this);
                NewLauncherActivity.this.leftFourChild.setOnClickListener(NewLauncherActivity.this);
                NewLauncherActivity.this.leftFiveChild.setOnClickListener(NewLauncherActivity.this);
                NewLauncherActivity.this.leftSixChild.setOnClickListener(NewLauncherActivity.this);
                NewLauncherActivity.this.leftSevenChild.setOnClickListener(NewLauncherActivity.this);
                NewLauncherActivity.this.leftEightChild.setOnClickListener(NewLauncherActivity.this);
                NewLauncherActivity.this.leftNineChild.setOnClickListener(NewLauncherActivity.this);
                NewLauncherActivity.this.updatePageLeft();
            } else if (i == 1) {
                viewInflate = LayoutInflater.from(NewLauncherActivity.this).inflate(R.layout.adapter_nineold, viewGroup, false);
                NewLauncherActivity.this.ivLoginStatus = (ImageView) viewInflate.findViewById(R.id.ivLoginStatus);
                NewLauncherActivity.this.updateLoginType();
                NewLauncherActivity.this.ivPhone = (ImageView) viewInflate.findViewById(R.id.ivPhone);
                if (DevicesModel.getDeviceStyle() == 34) {
                    NewLauncherActivity.this.ivPhone.setVisibility(0);
                } else {
                    NewLauncherActivity.this.ivPhone.setVisibility(8);
                }
                NewLauncherActivity.this.ivPhone.setOnClickListener(NewLauncherActivity.this);
                NewLauncherActivity.this.photo = (ImageView) viewInflate.findViewById(R.id.launcher_photo);
                NewLauncherActivity.this.name = (TextView) viewInflate.findViewById(R.id.launcher_tv_name);
                NewLauncherActivity.this.num = (TextView) viewInflate.findViewById(R.id.launcher_tv_num);
                NewLauncherActivity.this.userClass = (TextView) viewInflate.findViewById(R.id.launcher_tv_class);
                NewLauncherActivity.this.ivRangeSwitchSign = (ImageView) viewInflate.findViewById(R.id.ivRangeSwitchSign);
                TextView textView = (TextView) viewInflate.findViewById(R.id.tvEbookName);
                NewLauncherActivity.this.ivMicroVideoIcon = (ImageView) viewInflate.findViewById(R.id.ivMicroVideoIcon);
                NewLauncherActivity.this.tvMicroVideoName = (TextView) viewInflate.findViewById(R.id.tvMicroVideoName);
                NewLauncherActivity.this.ivRangeSwitchSign.setVisibility(0);
                if (Configure.isContainResourceShare) {
                    textView.setText(NewLauncherActivity.this.getString(R.string.nineold_share_resource));
                } else {
                    textView.setText(NewLauncherActivity.this.getString(R.string.nineold_local_resource));
                }
                NewLauncherActivity.this.ivRangeSwitchSign.setOnClickListener(NewLauncherActivity.this);
                NewLauncherActivity.this.name.setText(StringUtil.getBlankString(NewLauncherActivity.this.userInfo.getUserName()));
                TextView textView2 = NewLauncherActivity.this.num;
                NewLauncherActivity newLauncherActivity = NewLauncherActivity.this;
                textView2.setText(newLauncherActivity.getString(R.string.launcher_user_num_text, new Object[]{newLauncherActivity.userInfo.getUserNumber()}));
                if (MoHenApplication.moHenSelf.getmCurActiveClass() != null) {
                    NewLauncherActivity.this.userClass.setText(NewLauncherActivity.this.getString(R.string.launcher_user_class_text, new Object[]{NewLauncherActivity.this.userInfo.getUserGradeName() + MoHenApplication.moHenSelf.getmCurActiveClass().getName()}));
                } else {
                    NewLauncherActivity.this.userClass.setText(NewLauncherActivity.this.getString(R.string.launcher_user_class_text, new Object[]{NewLauncherActivity.this.userInfo.getUserGradeName() + NewLauncherActivity.this.userInfo.getUserClassName()}));
                }
                NewLauncherActivity.this.setRangeStatus();
                NewLauncherActivity.this.newInfoToast = (TextView) viewInflate.findViewById(R.id.text_newinfo_toast);
                NewLauncherActivity.this.newInfoToast.setVisibility(8);
                NewLauncherActivity.this.new_cv_1 = (Win8ChildView) viewInflate.findViewById(R.id.new_cv_1);
                NewLauncherActivity.this.new_cv_2 = (Win8ChildView) viewInflate.findViewById(R.id.new_cv_2);
                NewLauncherActivity.this.new_cv_3 = (Win8ChildView) viewInflate.findViewById(R.id.new_cv_3);
                NewLauncherActivity.this.new_cv_4 = (Win8ChildView) viewInflate.findViewById(R.id.new_cv_4);
                NewLauncherActivity.this.new_cv_5 = (Win8ChildView) viewInflate.findViewById(R.id.new_cv_5);
                NewLauncherActivity.this.new_cv_6 = (Win8ChildView) viewInflate.findViewById(R.id.new_cv_6);
                NewLauncherActivity.this.new_cv_7 = (Win8ChildView) viewInflate.findViewById(R.id.new_cv_7);
                NewLauncherActivity.this.new_cv_1.setOnClickListener(NewLauncherActivity.this);
                NewLauncherActivity.this.new_cv_2.setOnClickListener(NewLauncherActivity.this);
                NewLauncherActivity.this.new_cv_3.setOnClickListener(NewLauncherActivity.this);
                NewLauncherActivity.this.new_cv_4.setOnClickListener(NewLauncherActivity.this);
                NewLauncherActivity.this.new_cv_5.setOnClickListener(NewLauncherActivity.this);
                NewLauncherActivity.this.new_cv_6.setOnClickListener(NewLauncherActivity.this);
                NewLauncherActivity.this.new_cv_7.setOnClickListener(NewLauncherActivity.this);
                NewLauncherActivity.this.updatePageOne();
            } else if (i == 2) {
                viewInflate = LayoutInflater.from(NewLauncherActivity.this).inflate(R.layout.adapter_nineold_right, (ViewGroup) null);
                NewLauncherActivity.this.rightOneChild = (Win8ChildView) viewInflate.findViewById(R.id.rightOneChild);
                NewLauncherActivity.this.rightTwoChild = (Win8ChildView) viewInflate.findViewById(R.id.rightTwoChild);
                NewLauncherActivity.this.rightThreeChild = (Win8ChildView) viewInflate.findViewById(R.id.rightThreeChild);
                NewLauncherActivity.this.rightFourChild = (Win8ChildView) viewInflate.findViewById(R.id.rightFourChild);
                NewLauncherActivity.this.rightFiveChild = (Win8ChildView) viewInflate.findViewById(R.id.rightFiveChild);
                NewLauncherActivity.this.rightSixChild = (Win8ChildView) viewInflate.findViewById(R.id.rightSixChild);
                NewLauncherActivity.this.rightOneChild.setOnClickListener(NewLauncherActivity.this);
                NewLauncherActivity.this.rightTwoChild.setOnClickListener(NewLauncherActivity.this);
                NewLauncherActivity.this.rightThreeChild.setOnClickListener(NewLauncherActivity.this);
                NewLauncherActivity.this.rightFourChild.setOnClickListener(NewLauncherActivity.this);
                NewLauncherActivity.this.rightFiveChild.setOnClickListener(NewLauncherActivity.this);
                NewLauncherActivity.this.rightSixChild.setOnClickListener(NewLauncherActivity.this);
                NewLauncherActivity.this.updatePageRight();
            }
            viewGroup.addView(viewInflate);
            NewLauncherActivity.this.mJazzy.setObjectForPosition(viewInflate, i);
            return viewInflate;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView(NewLauncherActivity.this.mJazzy.findViewFromObject(i));
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return NewLauncherActivity.this.childCount;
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
    public void updatePageOne() {
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.name.setTextColor(-1);
            this.num.setTextColor(-1);
            this.userClass.setTextColor(-1);
            ImageLoader.getInstance().displayImage(ImportantUrl.getPhotoAddressPreDefine() + this.userInfo.getUserIcon(), this.photo, MoHenApplication.moHenSelf.optionsPhoto);
            BitmapUtil.rebackImageLayer(this.photo);
            updateLoginType();
            this.new_cv_1.setBackgroundResource(R.drawable.nine_person_info_background_win8);
            this.new_cv_2.setBackgroundResource(R.drawable.nine_micro_video_background_win8);
            this.new_cv_3.setBackgroundResource(R.drawable.nine_everyday_test_background_win8);
            this.new_cv_4.setBackgroundResource(R.drawable.nine_news_background_win8);
            this.new_cv_5.setBackgroundResource(R.drawable.nine_ebook_background_win8);
            this.new_cv_6.setBackgroundResource(R.drawable.nine_app_store_background_win8);
            this.new_cv_7.setBackgroundResource(R.drawable.nine_test_manager_background_win8);
            ((ImageView) this.new_cv_2.findViewById(R.id.ivMicroVideoIcon)).setImageResource(R.drawable.nine_micro_video_icon_win8);
            BitmapUtil.setImageLayer((ImageView) this.new_cv_2.findViewById(R.id.ivMicroVideoIcon));
            ((ImageView) this.new_cv_3.findViewById(R.id.ivEverydayTestIcon)).setImageResource(R.drawable.nine_homework_icon_win8);
            ((ImageView) this.new_cv_4.findViewById(R.id.ivNewsIcon)).setImageResource(R.drawable.nine_news_icon_win8);
            ((ImageView) this.new_cv_5.findViewById(R.id.ivEbookIcon)).setImageResource(R.drawable.nine_ebook_icon_win8);
            ((ImageView) this.new_cv_6.findViewById(R.id.ivAppstoreIcon)).setImageResource(R.drawable.nine_app_store_icon_win8);
            ((ImageView) this.new_cv_7.findViewById(R.id.ivTestManagerIcon)).setImageResource(R.drawable.nine_guidance_new);
            ((TextView) this.new_cv_2.findViewById(R.id.tvMicroVideoName)).setTextColor(-1);
            ((TextView) this.new_cv_3.findViewById(R.id.tvEverydayTestName)).setTextColor(-1);
            ((TextView) this.new_cv_4.findViewById(R.id.tvNewsName)).setTextColor(-1);
            ((TextView) this.new_cv_5.findViewById(R.id.tvEbookName)).setTextColor(-1);
            ((TextView) this.new_cv_6.findViewById(R.id.tvAppstoreName)).setTextColor(-1);
            ((TextView) this.new_cv_7.findViewById(R.id.tvTestManagerName)).setTextColor(-1);
            this.ivMicroVideoIcon.setImageResource(R.drawable.new_nine_achievement_icon_win8);
            if (Configure.isContainResourceShare) {
                this.tvMicroVideoName.setText(getString(R.string.nineold_paper_homework));
            } else {
                this.tvMicroVideoName.setText(getString(R.string.nineold_achieve_value));
            }
            setDefineResourceName((TextView) this.new_cv_6.findViewById(R.id.tvAppstoreName));
            return;
        }
        if (ProtectedEyesUtils.getUIMode() == 1) {
            this.name.setTextColor(Color.parseColor("#dfe0e1"));
            this.num.setTextColor(Color.parseColor("#dfe0e1"));
            this.userClass.setTextColor(Color.parseColor("#dfe0e1"));
            ImageLoader.getInstance().displayImage(ImportantUrl.getPhotoAddressPreDefine() + this.userInfo.getUserIcon(), this.photo, MoHenApplication.moHenSelf.optionsPhoto);
            BitmapUtil.setImageLayer(this.photo);
            updateLoginType();
            this.new_cv_1.setBackgroundResource(R.drawable.nine_person_info_background_win8_eyes);
            this.new_cv_2.setBackgroundResource(R.drawable.nine_micro_video_background_win8_eyes);
            this.new_cv_3.setBackgroundResource(R.drawable.nine_everyday_test_background_win8_eyes);
            this.new_cv_4.setBackgroundResource(R.drawable.nine_news_background_win8_eyes);
            this.new_cv_5.setBackgroundResource(R.drawable.nine_ebook_background_win8_eyes);
            this.new_cv_6.setBackgroundResource(R.drawable.nine_app_store_background_win8_eyes);
            this.new_cv_7.setBackgroundResource(R.drawable.nine_everyday_test_background_win8_eyes);
            ((ImageView) this.new_cv_2.findViewById(R.id.ivMicroVideoIcon)).setImageResource(R.drawable.nine_micro_video_icon_win8_eyes);
            ((ImageView) this.new_cv_3.findViewById(R.id.ivEverydayTestIcon)).setImageResource(R.drawable.nine_homework_icon_win8_eyes);
            ((ImageView) this.new_cv_4.findViewById(R.id.ivNewsIcon)).setImageResource(R.drawable.nine_news_icon_win8_eyes);
            ((ImageView) this.new_cv_5.findViewById(R.id.ivEbookIcon)).setImageResource(R.drawable.nine_ebook_icon_win8_eyes);
            ((ImageView) this.new_cv_6.findViewById(R.id.ivAppstoreIcon)).setImageResource(R.drawable.nine_app_store_icon_win8_eyes);
            ((ImageView) this.new_cv_7.findViewById(R.id.ivTestManagerIcon)).setImageResource(R.drawable.nine_guidance_new_eyes);
            ((TextView) this.new_cv_2.findViewById(R.id.tvMicroVideoName)).setTextColor(Color.parseColor("#dfe0e1"));
            ((TextView) this.new_cv_3.findViewById(R.id.tvEverydayTestName)).setTextColor(Color.parseColor("#dfe0e1"));
            ((TextView) this.new_cv_4.findViewById(R.id.tvNewsName)).setTextColor(Color.parseColor("#dfe0e1"));
            ((TextView) this.new_cv_5.findViewById(R.id.tvEbookName)).setTextColor(Color.parseColor("#dfe0e1"));
            ((TextView) this.new_cv_6.findViewById(R.id.tvAppstoreName)).setTextColor(Color.parseColor("#dfe0e1"));
            ((TextView) this.new_cv_7.findViewById(R.id.tvTestManagerName)).setTextColor(Color.parseColor("#dfe0e1"));
            this.ivMicroVideoIcon.setImageResource(R.drawable.new_nine_achievement_icon_win8_eyes);
            if (Configure.isContainResourceShare) {
                this.tvMicroVideoName.setText(getString(R.string.nineold_paper_homework));
            } else {
                this.tvMicroVideoName.setText(getString(R.string.nineold_achieve_value));
            }
            setDefineResourceName((TextView) this.new_cv_6.findViewById(R.id.tvAppstoreName));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateLoginType() {
        if (LoginUtils.getLoginMode() == 1) {
            this.ivLoginStatus.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePageLeft() {
        if (DevicesModel.getDeviceStyle() == 10 || MoHenApplication.moHenSelf.getSettingsLogo() == 10) {
            ((TextView) this.leftSevenChild.findViewById(R.id.tvLeftSevenName)).setText(R.string.nineold_weilai_micro_video);
        } else if (DevicesModel.getDeviceStyle() == 13) {
            ((TextView) this.leftSevenChild.findViewById(R.id.tvLeftSevenName)).setText(R.string.nineold_qinghong_micro_video);
        } else {
            ((TextView) this.leftSevenChild.findViewById(R.id.tvLeftSevenName)).setText(R.string.nineold_mohen_micro_video);
        }
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.leftOneChild.setBackgroundResource(R.drawable.nine_blue_background_win8_new);
            this.leftTwoChild.setBackgroundResource(R.drawable.nine_blue_background_win8_new);
            this.leftThreeChild.setBackgroundResource(R.drawable.nine_blue_background_win8_new);
            this.leftFourChild.setBackgroundResource(R.drawable.nine_blue_background_win8_new);
            this.leftFiveChild.setBackgroundResource(R.drawable.nine_blue_background_win8_new);
            this.leftSixChild.setBackgroundResource(R.drawable.nine_blue_background_win8_new);
            this.leftSevenChild.setBackgroundResource(R.drawable.nine_blue_background_win8_new);
            this.leftEightChild.setBackgroundResource(R.drawable.nine_blue_background_win8_new);
            this.leftNineChild.setBackgroundResource(R.drawable.nine_blue_background_win8_new);
            ((ImageView) this.leftOneChild.findViewById(R.id.ivLeftOneIcon)).setImageResource(R.drawable.nine_lesson_icon_win8);
            ((ImageView) this.leftTwoChild.findViewById(R.id.ivLeftTwoIcon)).setImageResource(R.drawable.nine_person_note_icon_win8);
            ((ImageView) this.leftThreeChild.findViewById(R.id.ivLeftThreeIcon)).setImageResource(R.drawable.nine_error_note_icon_win8);
            ((ImageView) this.leftFourChild.findViewById(R.id.ivLeftFourIcon)).setImageResource(R.drawable.nine_composition_icon_win8);
            ((ImageView) this.leftFiveChild.findViewById(R.id.ivLeftFiveIcon)).setImageResource(R.drawable.nine_error_book_icon_win8);
            ((ImageView) this.leftSixChild.findViewById(R.id.ivLeftSixIcon)).setImageResource(R.drawable.nine_everyday_test_icon_win8);
            ((ImageView) this.leftSevenChild.findViewById(R.id.ivLeftSevenIcon)).setImageResource(R.drawable.mohen_micro_vieo_icon);
            ((ImageView) this.leftEightChild.findViewById(R.id.ivLeftEightIcon)).setImageResource(R.drawable.nine_mind_file_icon_win8);
            ((ImageView) this.leftNineChild.findViewById(R.id.ivLeftNineIcon)).setImageResource(R.drawable.nine_vote_icon_win8);
            ((TextView) this.leftOneChild.findViewById(R.id.tvLeftOneName)).setTextColor(-1);
            ((TextView) this.leftTwoChild.findViewById(R.id.tvLeftTwoName)).setTextColor(-1);
            ((TextView) this.leftThreeChild.findViewById(R.id.tvLeftThreeName)).setTextColor(-1);
            ((TextView) this.leftFourChild.findViewById(R.id.tvLeftFourName)).setTextColor(-1);
            ((TextView) this.leftFiveChild.findViewById(R.id.tvLeftFiveName)).setTextColor(-1);
            ((TextView) this.leftSixChild.findViewById(R.id.tvLeftSixName)).setTextColor(-1);
            ((TextView) this.leftSixChild.findViewById(R.id.tvLeftSixName)).setText(getString(R.string.nineold_everyday_practice));
            ((TextView) this.leftSevenChild.findViewById(R.id.tvLeftSevenName)).setTextColor(-1);
            ((TextView) this.leftEightChild.findViewById(R.id.tvLeftEightName)).setTextColor(-1);
            ((TextView) this.leftNineChild.findViewById(R.id.tvLeftNineName)).setTextColor(-1);
            ImageView imageView = this.ivLessonNoteSign;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.module_new_sign);
            }
            if (MoHenApplication.moHenSelf.getSettingsLogo() == -1) {
                ((TextView) this.leftSevenChild.findViewById(R.id.tvLeftSevenName)).setText("我的微课");
            }
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            this.leftOneChild.setBackgroundResource(R.drawable.nine_blue_background_win8_new_eyes);
            this.leftTwoChild.setBackgroundResource(R.drawable.nine_blue_background_win8_new_eyes);
            this.leftThreeChild.setBackgroundResource(R.drawable.nine_blue_background_win8_new_eyes);
            this.leftFourChild.setBackgroundResource(R.drawable.nine_blue_background_win8_new_eyes);
            this.leftFiveChild.setBackgroundResource(R.drawable.nine_blue_background_win8_new_eyes);
            this.leftSixChild.setBackgroundResource(R.drawable.nine_blue_background_win8_new_eyes);
            this.leftSevenChild.setBackgroundResource(R.drawable.nine_blue_background_win8_new_eyes);
            this.leftEightChild.setBackgroundResource(R.drawable.nine_blue_background_win8_new_eyes);
            this.leftNineChild.setBackgroundResource(R.drawable.nine_blue_background_win8_new_eyes);
            ((ImageView) this.leftOneChild.findViewById(R.id.ivLeftOneIcon)).setImageResource(R.drawable.nine_lesson_icon_win8_eyes);
            ((ImageView) this.leftTwoChild.findViewById(R.id.ivLeftTwoIcon)).setImageResource(R.drawable.nine_person_note_icon_win8_eyes);
            ((ImageView) this.leftThreeChild.findViewById(R.id.ivLeftThreeIcon)).setImageResource(R.drawable.nine_error_note_icon_win8_eyes);
            ((ImageView) this.leftFourChild.findViewById(R.id.ivLeftFourIcon)).setImageResource(R.drawable.nine_composition_icon_win8_eyes);
            ((ImageView) this.leftFiveChild.findViewById(R.id.ivLeftFiveIcon)).setImageResource(R.drawable.nine_error_book_icon_win8_eyes);
            ((ImageView) this.leftSixChild.findViewById(R.id.ivLeftSixIcon)).setImageResource(R.drawable.nine_everyday_test_icon_win8_eyes);
            ((ImageView) this.leftSevenChild.findViewById(R.id.ivLeftSevenIcon)).setImageResource(R.drawable.mohen_micro_vieo_icon_eyes);
            ((ImageView) this.leftEightChild.findViewById(R.id.ivLeftEightIcon)).setImageResource(R.drawable.nine_mind_file_icon_win8_eyes);
            ((ImageView) this.leftNineChild.findViewById(R.id.ivLeftNineIcon)).setImageResource(R.drawable.nine_vote_icon_win8_eyes);
            ((TextView) this.leftOneChild.findViewById(R.id.tvLeftOneName)).setTextColor(Color.parseColor("#dfe0e1"));
            ((TextView) this.leftTwoChild.findViewById(R.id.tvLeftTwoName)).setTextColor(Color.parseColor("#dfe0e1"));
            ((TextView) this.leftThreeChild.findViewById(R.id.tvLeftThreeName)).setTextColor(Color.parseColor("#dfe0e1"));
            ((TextView) this.leftFourChild.findViewById(R.id.tvLeftFourName)).setTextColor(Color.parseColor("#dfe0e1"));
            ((TextView) this.leftFiveChild.findViewById(R.id.tvLeftFiveName)).setTextColor(Color.parseColor("#dfe0e1"));
            ((TextView) this.leftSixChild.findViewById(R.id.tvLeftSixName)).setTextColor(Color.parseColor("#dfe0e1"));
            ((TextView) this.leftSixChild.findViewById(R.id.tvLeftSixName)).setText(getString(R.string.nineold_everyday_practice));
            ((TextView) this.leftSevenChild.findViewById(R.id.tvLeftSevenName)).setTextColor(Color.parseColor("#dfe0e1"));
            ((TextView) this.leftEightChild.findViewById(R.id.tvLeftEightName)).setTextColor(Color.parseColor("#dfe0e1"));
            ((TextView) this.leftNineChild.findViewById(R.id.tvLeftNineName)).setTextColor(Color.parseColor("#dfe0e1"));
            ImageView imageView2 = this.ivLessonNoteSign;
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.module_new_sign_eyes);
            }
            if (MoHenApplication.moHenSelf.getSettingsLogo() == -1) {
                ((TextView) this.leftSevenChild.findViewById(R.id.tvLeftSevenName)).setText("我的微课");
            }
        }
        if (AppHelper.isDefineApplication()) {
            File file = new File("/sdcard/mohen/application.png");
            if (file.exists()) {
                ((ImageView) this.leftFiveChild.findViewById(R.id.ivLeftFiveIcon)).setImageBitmap(BitmapFactory.decodeFile(file.getPath()));
            }
            this.mAppHelper.downloadIcon(new AppHelper.DownloadCallback() { // from class: com.mohen.edu.main.NewLauncherActivity.4
                @Override // com.mohen.edu.main.login.AppHelper.DownloadCallback
                public void downloadIconFail(String str) {
                }

                @Override // com.mohen.edu.main.login.AppHelper.DownloadCallback
                public void downloadIconSuccess(String str) {
                    ((ImageView) NewLauncherActivity.this.leftFiveChild.findViewById(R.id.ivLeftFiveIcon)).setImageBitmap(BitmapFactory.decodeFile(str));
                }
            });
            ((TextView) this.leftFiveChild.findViewById(R.id.tvLeftFiveName)).setText(this.mAppHelper.getAppName());
            ((ImageView) this.leftSixChild.findViewById(R.id.ivLeftSixIcon)).setImageResource(R.drawable.nine_everyday_test_icon_win8);
            ((TextView) this.leftSixChild.findViewById(R.id.tvLeftSixName)).setText(getString(R.string.nineold_error_book));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePageRight() {
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.rightOneChild.setBackgroundResource(R.drawable.nine_blue_background_win8);
            this.rightTwoChild.setBackgroundResource(R.drawable.nine_blue_background_win8);
            this.rightThreeChild.setBackgroundResource(R.drawable.nine_blue_background_win8);
            this.rightFourChild.setBackgroundResource(R.drawable.nine_blue_background_win8);
            this.rightFiveChild.setBackgroundResource(R.drawable.nine_blue_background_win8);
            this.rightSixChild.setBackgroundResource(R.drawable.nine_blue_background_win8);
            ((ImageView) this.rightTwoChild.findViewById(R.id.ivRightTwoIcon)).setImageResource(R.drawable.nine_tai_micro_video_icon_win8);
            ((TextView) this.rightTwoChild.findViewById(R.id.tvRightTwoName)).setText(getString(R.string.nineold_tai_micro_video));
            ((ImageView) this.rightThreeChild.findViewById(R.id.ivRightThreeIcon)).setImageResource(R.drawable.nine_camera_new);
            ((TextView) this.rightThreeChild.findViewById(R.id.tvRightThreeName)).setText(getString(R.string.nineold_camera_value));
            ((ImageView) this.rightFourChild.findViewById(R.id.ivRightFourIcon)).setImageResource(R.drawable.nine_video_player_new);
            ((ImageView) this.rightFiveChild.findViewById(R.id.ivRightFiveIcon)).setImageResource(R.drawable.nine_apps_new);
            ((ImageView) this.rightSixChild.findViewById(R.id.ivRightSixIcon)).setImageResource(R.drawable.nine_file_manager_new);
            ((TextView) this.rightOneChild.findViewById(R.id.tvRightOneName)).setTextColor(-1);
            ((TextView) this.rightTwoChild.findViewById(R.id.tvRightTwoName)).setTextColor(-1);
            ((TextView) this.rightThreeChild.findViewById(R.id.tvRightThreeName)).setTextColor(-1);
            ((TextView) this.rightFourChild.findViewById(R.id.tvRightFourName)).setTextColor(-1);
            ((TextView) this.rightFiveChild.findViewById(R.id.tvRightFiveName)).setTextColor(-1);
            ((TextView) this.rightSixChild.findViewById(R.id.tvRightSixName)).setTextColor(-1);
            if (MoHenApplication.moHenSelf.getFunctionDailyLearn()) {
                ((ImageView) this.rightSixChild.findViewById(R.id.ivRightSixIcon)).setImageResource(R.drawable.nineold_rongjie_homework);
                ((TextView) this.rightSixChild.findViewById(R.id.tvRightSixName)).setText(getString(R.string.nineold_rongjie_homework));
            } else {
                ((ImageView) this.rightSixChild.findViewById(R.id.ivRightSixIcon)).setImageResource(R.drawable.nine_edu_yun);
                if (MoHenApplication.moHenSelf.getFunctionBrowser().equalsIgnoreCase("")) {
                    ((TextView) this.rightSixChild.findViewById(R.id.tvRightSixName)).setText(getString(R.string.nineold_edu_telegence));
                } else {
                    ((TextView) this.rightSixChild.findViewById(R.id.tvRightSixName)).setText(getString(R.string.nineold_mohen_browswer_value));
                }
            }
            int rightPageViewType = getRightPageViewType();
            if (rightPageViewType == 3) {
                ((ImageView) this.rightOneChild.findViewById(R.id.ivRightOneIcon)).setImageResource(R.drawable.nineold_gan_education);
                ((TextView) this.rightOneChild.findViewById(R.id.tvRightOneName)).setText(getString(R.string.nineold_gan_education));
                return;
            }
            if (rightPageViewType == 1) {
                ((ImageView) this.rightOneChild.findViewById(R.id.ivRightOneIcon)).setImageResource(R.drawable.nineold_rongjie_resource);
                ((TextView) this.rightOneChild.findViewById(R.id.tvRightOneName)).setText(getString(R.string.nineold_rongjie_resource));
                return;
            }
            if (rightPageViewType == 2) {
                ((ImageView) this.rightOneChild.findViewById(R.id.ivRightOneIcon)).setImageResource(R.drawable.nine_linglong_icon_win8);
                ((TextView) this.rightOneChild.findViewById(R.id.tvRightOneName)).setText(getString(R.string.nineold_linglong_education));
                return;
            } else if (rightPageViewType == 5) {
                ((ImageView) this.rightOneChild.findViewById(R.id.ivRightOneIcon)).setImageResource(R.drawable.nine_mohen_live);
                ((TextView) this.rightOneChild.findViewById(R.id.tvRightOneName)).setText(getString(R.string.nineold_mohen_live));
                return;
            } else if (MoHenApplication.moHenSelf.getFunctionUseWenXue()) {
                ((ImageView) this.rightOneChild.findViewById(R.id.ivRightOneIcon)).setImageResource(R.drawable.nineold_wenxue);
                ((TextView) this.rightOneChild.findViewById(R.id.tvRightOneName)).setText(getString(R.string.nineold_wen_xue_system));
                return;
            } else {
                ((ImageView) this.rightOneChild.findViewById(R.id.ivRightOneIcon)).setImageResource(R.drawable.nine_dongguan_resource_new);
                ((TextView) this.rightOneChild.findViewById(R.id.tvRightOneName)).setText(getString(R.string.nineold_dong_guan_education));
                return;
            }
        }
        if (ProtectedEyesUtils.getUIMode() == 1) {
            this.rightOneChild.setBackgroundResource(R.drawable.nine_purple_background_win8_new_top_eyes);
            this.rightTwoChild.setBackgroundResource(R.drawable.nine_purple_background_win8_new_top_eyes);
            this.rightThreeChild.setBackgroundResource(R.drawable.nine_purple_background_win8_new_top_eyes);
            this.rightFourChild.setBackgroundResource(R.drawable.nine_purple_background_win8_new_bottom_eyes);
            this.rightFiveChild.setBackgroundResource(R.drawable.nine_purple_background_win8_new_bottom_eyes);
            this.rightSixChild.setBackgroundResource(R.drawable.nine_purple_background_win8_new_bottom_eyes);
            ((ImageView) this.rightTwoChild.findViewById(R.id.ivRightTwoIcon)).setImageResource(R.drawable.nine_tai_micro_video_icon_win8_eyes);
            ((TextView) this.rightTwoChild.findViewById(R.id.tvRightTwoName)).setText(getString(R.string.nineold_tai_micro_video));
            ((ImageView) this.rightThreeChild.findViewById(R.id.ivRightThreeIcon)).setImageResource(R.drawable.nine_camera_new_eyes);
            ((TextView) this.rightThreeChild.findViewById(R.id.tvRightThreeName)).setText(getString(R.string.nineold_camera_value));
            ((ImageView) this.rightFourChild.findViewById(R.id.ivRightFourIcon)).setImageResource(R.drawable.nine_video_player_new_eyes);
            ((ImageView) this.rightFiveChild.findViewById(R.id.ivRightFiveIcon)).setImageResource(R.drawable.nine_apps_new_eyes);
            ((ImageView) this.rightSixChild.findViewById(R.id.ivRightSixIcon)).setImageResource(R.drawable.nine_file_manager_new_eyes);
            ((TextView) this.rightOneChild.findViewById(R.id.tvRightOneName)).setTextColor(Color.parseColor("#dfe0e1"));
            ((TextView) this.rightTwoChild.findViewById(R.id.tvRightTwoName)).setTextColor(Color.parseColor("#dfe0e1"));
            ((TextView) this.rightThreeChild.findViewById(R.id.tvRightThreeName)).setTextColor(Color.parseColor("#dfe0e1"));
            ((TextView) this.rightFourChild.findViewById(R.id.tvRightFourName)).setTextColor(Color.parseColor("#dfe0e1"));
            ((TextView) this.rightFiveChild.findViewById(R.id.tvRightFiveName)).setTextColor(Color.parseColor("#dfe0e1"));
            ((TextView) this.rightSixChild.findViewById(R.id.tvRightSixName)).setTextColor(Color.parseColor("#dfe0e1"));
            if (MoHenApplication.moHenSelf.getFunctionDailyLearn()) {
                ((ImageView) this.rightSixChild.findViewById(R.id.ivRightSixIcon)).setImageResource(R.drawable.nineold_rongjie_homework_eyes);
                ((TextView) this.rightSixChild.findViewById(R.id.tvRightSixName)).setText(getString(R.string.nineold_rongjie_homework));
            } else {
                ((ImageView) this.rightSixChild.findViewById(R.id.ivRightSixIcon)).setImageResource(R.drawable.nine_edu_yun_eyes);
                if (MoHenApplication.moHenSelf.getFunctionBrowser().equalsIgnoreCase("")) {
                    ((TextView) this.rightSixChild.findViewById(R.id.tvRightSixName)).setText(getString(R.string.nineold_edu_telegence));
                } else {
                    ((TextView) this.rightSixChild.findViewById(R.id.tvRightSixName)).setText(getString(R.string.nineold_mohen_browswer_value));
                }
            }
            int rightPageViewType2 = getRightPageViewType();
            if (rightPageViewType2 == 3) {
                ((ImageView) this.rightOneChild.findViewById(R.id.ivRightOneIcon)).setImageResource(R.drawable.nineold_gan_education_eyes);
                ((TextView) this.rightOneChild.findViewById(R.id.tvRightOneName)).setText(getString(R.string.nineold_gan_education));
                return;
            }
            if (rightPageViewType2 == 1) {
                ((ImageView) this.rightOneChild.findViewById(R.id.ivRightOneIcon)).setImageResource(R.drawable.nineold_rongjie_resource_eyes);
                ((TextView) this.rightOneChild.findViewById(R.id.tvRightOneName)).setText(getString(R.string.nineold_rongjie_resource));
                return;
            }
            if (rightPageViewType2 == 2) {
                ((ImageView) this.rightOneChild.findViewById(R.id.ivRightOneIcon)).setImageResource(R.drawable.nine_linglong_icon_win8_eyes);
                ((TextView) this.rightOneChild.findViewById(R.id.tvRightOneName)).setText(getString(R.string.nineold_linglong_education));
            } else if (rightPageViewType2 == 5) {
                ((ImageView) this.rightOneChild.findViewById(R.id.ivRightOneIcon)).setImageResource(R.drawable.nine_mohen_live_eyes);
                ((TextView) this.rightOneChild.findViewById(R.id.tvRightOneName)).setText(getString(R.string.nineold_mohen_live));
            } else if (MoHenApplication.moHenSelf.getFunctionUseWenXue()) {
                ((ImageView) this.rightOneChild.findViewById(R.id.ivRightOneIcon)).setImageResource(R.drawable.nineold_wenxue);
                ((TextView) this.rightOneChild.findViewById(R.id.tvRightOneName)).setText(getString(R.string.nineold_wen_xue_system));
            } else {
                ((ImageView) this.rightOneChild.findViewById(R.id.ivRightOneIcon)).setImageResource(R.drawable.nine_dongguan_resource_new_eyes);
                ((TextView) this.rightOneChild.findViewById(R.id.tvRightOneName)).setText(getString(R.string.nineold_dong_guan_education));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSwitchLoginRangeUI(int i) {
        if (i == 1) {
            if (ProtectedEyesUtils.getUIMode() == 0) {
                this.ivRangeSwitchSign.setImageResource(R.drawable.login_range_switch_home);
                return;
            } else {
                if (ProtectedEyesUtils.getUIMode() == 1) {
                    this.ivRangeSwitchSign.setImageResource(R.drawable.login_range_switch_home_eyes);
                    return;
                }
                return;
            }
        }
        if (i == 0) {
            if (ProtectedEyesUtils.getUIMode() == 0) {
                this.ivRangeSwitchSign.setImageResource(R.drawable.login_range_switch_school);
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                this.ivRangeSwitchSign.setImageResource(R.drawable.login_range_switch_school_eyes);
            }
        }
    }

    private void setTipsFocus(int i) {
        for (int i2 = 0; i2 < this.childCount; i2++) {
            if (i2 == i) {
                this.tips[i2].setImageResource(R.drawable.tip_sel);
            } else {
                this.tips[i2].setImageResource(R.drawable.tip_nor);
            }
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == R.id.launcher_exit_tv) {
            new AlertDialog.Builder(this).setTitle("注意").setMessage("是否确定注销？").setPositiveButton("确定", new DialogInterface.OnClickListener() { // from class: com.mohen.edu.main.NewLauncherActivity.6
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    MoHenApplication.moHenSelf.executeLogout();
                }
            }).setNegativeButton("取消", new DialogInterface.OnClickListener() { // from class: com.mohen.edu.main.NewLauncherActivity.5
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                }
            }).create().show();
            return;
        }
        if (view.getId() == R.id.wifiIcon) {
            startActivity(new Intent("android.settings.WIFI_SETTINGS"));
        } else if (view.getId() == R.id.ivPhone) {
            Log.d("johnson", "will switch to phone activity");
            startActivity(new Intent(this, (Class<?>) PhoneMainActivity.class));
        } else {
            clickMenu(view);
        }
    }

    private void clickMenu(View view) {
        if (DevicesModel.getDeviceStyle() != 5 && DevicesModel.getDeviceStyle() != 26 && DevicesModel.getDeviceStyle() != 27 && DevicesModel.getDeviceStyle() != 16 && DevicesModel.getDeviceStyle() != 21 && DevicesModel.getDeviceStyle() != 6 && DevicesModel.getDeviceStyle() != 7 && DevicesModel.getDeviceStyle() != 8 && DevicesModel.getDeviceStyle() != 28 && DevicesModel.getDeviceStyle() != 37 && DevicesModel.getDeviceStyle() != 31 && DevicesModel.getDeviceStyle() != 34 && DevicesModel.getDeviceStyle() != 38 && DevicesModel.getDeviceStyle() != 39 && DevicesModel.getDeviceStyle() != 41 && DevicesModel.getDeviceStyle() != 9 && DevicesModel.getDeviceStyle() != 22 && DevicesModel.getDeviceStyle() != 11 && DevicesModel.getDeviceStyle() != 23 && DevicesModel.getDeviceStyle() != 17 && DevicesModel.getDeviceStyle() != 19 && DevicesModel.getDeviceStyle() != 18 && DevicesModel.getDeviceStyle() != 20 && DevicesModel.getDeviceStyle() != 29 && DevicesModel.getDeviceStyle() != 30 && DevicesModel.getDeviceStyle() != 32 && DevicesModel.getDeviceStyle() != 36 && DevicesModel.getDeviceStyle() != 40 && DevicesModel.getDeviceStyle() != 45 && DevicesModel.getDeviceStyle() != 47 && DevicesModel.getDeviceStyle() != 33 && !ToolsUtil.networkIsAvaliable(this)) {
            MoHenApplication.moHenSelf.showToast("请打开wifi连接网络");
            return;
        }
        int id = view.getId();
        if (id != R.id.ivRangeSwitchSign) {
            switch (id) {
                case R.id.leftEightChild /* 2131231504 */:
                    if (DevicesModel.getDeviceStyle() == 1) {
                        parentToast(getString(R.string.limit_function));
                    } else {
                        MoHenApplication.moHenSelf.startDefineApplication(Configure.NEW_MIND_MANAGER[0], Configure.NEW_MIND_MANAGER[1], false);
                    }
                    break;
                case R.id.leftFiveChild /* 2131231505 */:
                    if (MoHenApplication.moHenSelf.isConnected()) {
                        Toast.makeText(this, "上课不允许使用", 0).show();
                    } else {
                        Log.d("johnson", "appHelper is " + AppHelper.isDefineApplication());
                        if (AppHelper.isDefineApplication()) {
                            Intent intent = new Intent();
                            intent.putExtra("url", this.mAppHelper.getNetAddress());
                            intent.setClass(this, PersonalLearningActivity.class);
                            startActivity(intent);
                        } else if (DevicesModel.getDeviceStyle() == 1) {
                            parentToast(getString(R.string.limit_function));
                        } else {
                            MoHenApplication.moHenSelf.startDefineApplication(Configure.NEW_ERROR_BOOK[0], Configure.NEW_ERROR_BOOK[1], false);
                        }
                    }
                    break;
                case R.id.leftFourChild /* 2131231506 */:
                    if (MoHenApplication.moHenSelf.getFunctionRelatedHardware()) {
                        parentToast(getString(R.string.limit_function));
                    } else {
                        startActivity(new Intent(this, (Class<?>) CompositionEnterActivity.class));
                    }
                    break;
                case R.id.leftNineChild /* 2131231507 */:
                    startActivity(new Intent(this, (Class<?>) VoteListMainActivity.class));
                    break;
                case R.id.leftOneChild /* 2131231508 */:
                    ImageView imageView = this.ivLessonNoteSign;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    if (MoHenApplication.moHenSelf.getFunctionRelatedHardware()) {
                        parentToast(getString(R.string.limit_function));
                    } else {
                        startActivity(new Intent(this, (Class<?>) LessonNoteActivity.class));
                    }
                    break;
                case R.id.leftSevenChild /* 2131231509 */:
                    startActivity(new Intent(this, (Class<?>) VideoInfoActivity.class));
                    break;
                case R.id.leftSixChild /* 2131231510 */:
                    if (MoHenApplication.moHenSelf.isConnected()) {
                        Toast.makeText(this, "上课不允许使用", 0).show();
                    } else if (AppHelper.isDefineApplication()) {
                        Intent intent2 = new Intent();
                        intent2.putExtra("url", this.mAppHelper.getNetAddress());
                        intent2.putExtra("isErrorBook", true);
                        intent2.setClass(this, PersonalLearningActivity.class);
                        startActivity(intent2);
                    } else {
                        MoHenApplication.moHenSelf.startDefineApplication(Configure.APP_EVERYDAY_TEST[0], Configure.APP_EVERYDAY_TEST[1], false);
                    }
                    break;
                case R.id.leftThreeChild /* 2131231511 */:
                    if (MoHenApplication.moHenSelf.getFunctionRelatedHardware()) {
                        parentToast(getString(R.string.limit_function));
                    } else {
                        Intent intent3 = new Intent(this, (Class<?>) CaptureNoteActivity.class);
                        intent3.putExtra("type", 0);
                        startActivity(intent3);
                    }
                    break;
                case R.id.leftTwoChild /* 2131231512 */:
                    if (MoHenApplication.moHenSelf.getFunctionRelatedHardware()) {
                        parentToast(getString(R.string.limit_function));
                    } else {
                        startActivity(new Intent(this, (Class<?>) PersonNoteActivity.class));
                    }
                    break;
                default:
                    switch (id) {
                        case R.id.new_cv_1 /* 2131231650 */:
                            if (Build.VERSION.SDK_INT >= 23) {
                                if (!Settings.System.canWrite(this)) {
                                    MoHenApplication.moHenSelf.showToast(getString(R.string.remind_write_settings_permission));
                                    Intent intent4 = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
                                    intent4.setData(Uri.parse("package:" + getPackageName()));
                                    intent4.addFlags(268435456);
                                    startActivity(intent4);
                                } else {
                                    if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33) {
                                        Log.d("johnson", "personal info send broadcast com.linspirer.edu.homeaction");
                                        if (MoHenApplication.moHenSelf.isControlLing()) {
                                            BroadcastUtil.sendBroadcast(this, Configure.BroadcastKey.LING_CHUANG_ACTION_HOME);
                                        }
                                    }
                                    startActivityForResult(new Intent(this, (Class<?>) MyInforActivity.class), 291);
                                }
                            } else {
                                if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33) {
                                    Log.d("johnson", "personal info send broadcast com.linspirer.edu.homeaction");
                                    if (MoHenApplication.moHenSelf.isControlLing()) {
                                        BroadcastUtil.sendBroadcast(this, Configure.BroadcastKey.LING_CHUANG_ACTION_HOME);
                                    }
                                }
                                startActivityForResult(new Intent(this, (Class<?>) MyInforActivity.class), 291);
                            }
                            break;
                        case R.id.new_cv_2 /* 2131231651 */:
                            MoHenApplication.hookWebView();
                            if (Configure.isContainResourceShare) {
                                startActivity(new Intent(this, (Class<?>) PaperHomeworkActivity.class));
                            } else {
                                startActivity(new Intent(this, (Class<?>) OldMyScoreResultActivity.class));
                            }
                            break;
                        case R.id.new_cv_3 /* 2131231652 */:
                            if (Configure.isOldVersion) {
                                startActivity(new Intent(this, (Class<?>) HomeworkActivity.class));
                            } else {
                                MoHenApplication.hookWebView();
                                MoHenPractice moHenPracticeInit = MoHenPractice.init(this, "", ImportantUrl.getActualAddressPreURL(), getMyInfo().getUserKey(), getMyInfo().getUserId(), getMyInfo().getUserName(), getMyInfo().getUserSchool(), DevicesModel.getDeviceStyle(), DevicesModel.isUseFingerWrite(this.mContext, DevicesModel.getDeviceStyle()), Configure.isOldVersion, MoHenApplication.moHenSelf.isControlHand());
                                Log.d("johnson", "url is " + ImportantUrl.getActualAddressPreURL() + ",userKey is" + getMyInfo().getUserKey() + ",userId is " + getMyInfo().getUserId() + ",userName is " + getMyInfo().getUserName() + ",school is " + getMyInfo().getUserSchool() + ",,style is " + DevicesModel.getDeviceStyle() + ",isFingerWrite is " + DevicesModel.isUseFingerWrite(this.mContext, DevicesModel.getDeviceStyle()) + ", isOld is " + Configure.isOldVersion);
                                moHenPracticeInit.startNewPractice(false);
                            }
                            break;
                        case R.id.new_cv_4 /* 2131231653 */:
                            if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33) {
                                Log.d("johnson", "message send broadcast com.linspirer.edu.homeaction");
                                if (MoHenApplication.moHenSelf.isControlLing()) {
                                    BroadcastUtil.sendBroadcast(this, Configure.BroadcastKey.LING_CHUANG_ACTION_HOME);
                                }
                            }
                            if (Configure.isOldVersion) {
                                startActivity(new Intent(this, (Class<?>) NewInformationActivity.class));
                            } else {
                                Log.d("johnson", "call suitang url is " + ImportantUrl.getActualAddressPreURL());
                                MoHenApplication.hookWebView();
                                MoHenPractice moHenPracticeInit2 = MoHenPractice.init(this, "", ImportantUrl.getActualAddressPreURL(), getMyInfo().getUserKey(), getMyInfo().getUserId(), getMyInfo().getUserName(), getMyInfo().getUserSchool(), DevicesModel.getDeviceStyle(), DevicesModel.isUseFingerWrite(this.mContext, DevicesModel.getDeviceStyle()), Configure.isOldVersion, MoHenApplication.moHenSelf.isControlHand());
                                moHenPracticeInit2.startSuiTangList();
                                moHenPracticeInit2.setPracticeShowPenSettingsCallback(new MoHenPractice.PracticeShowPenSettingsCallback() { // from class: com.mohen.edu.main.NewLauncherActivity.7
                                    @Override // com.mohen.practice.MoHenPractice.PracticeShowPenSettingsCallback
                                    public void callShowPenSettings(View view2, InkView inkView) {
                                        Log.d("johnson", "practice module call show pen settings");
                                        MoHenApplication.moHenSelf.setView(view2);
                                        MoHenApplication.moHenSelf.setInkView(inkView);
                                        NewLauncherActivity.this.showPenSettingsWindow();
                                    }

                                    @Override // com.mohen.practice.MoHenPractice.PracticeShowPenSettingsCallback
                                    public void onPause() {
                                        NewLauncherActivity.this.runOnUiThread(new Runnable() { // from class: com.mohen.edu.main.NewLauncherActivity.7.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                if (NewLauncherActivity.this.penSettingsWindow == null || !NewLauncherActivity.this.penSettingsWindow.isShowing()) {
                                                    return;
                                                }
                                                NewLauncherActivity.this.penSettingsWindow.dismiss();
                                            }
                                        });
                                    }
                                });
                            }
                            break;
                        case R.id.new_cv_5 /* 2131231654 */:
                            if (Configure.isContainResourceShare) {
                                startActivity(new Intent(this, (Class<?>) ResourceSharedActivity.class));
                            } else {
                                MoHenApplication.moHenSelf.startDefineApplication(Configure.LOCAL_RESOURCE[0], Configure.LOCAL_RESOURCE[1], true);
                            }
                            break;
                        case R.id.new_cv_6 /* 2131231655 */:
                            if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33) {
                                Log.d("johnson", "resource center info send broadcast com.linspirer.edu.homeaction");
                                if (MoHenApplication.moHenSelf.isControlLing()) {
                                    BroadcastUtil.sendBroadcast(this, Configure.BroadcastKey.LING_CHUANG_ACTION_HOME);
                                }
                            }
                            MoHenApplication.moHenSelf.startDefineApplication(Configure.NEW_STORE[0], Configure.NEW_STORE[1], false);
                            break;
                        case R.id.new_cv_7 /* 2131231656 */:
                            if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33) {
                                Log.d("johnson", "test manager send broadcast com.linspirer.edu.homeaction");
                                if (MoHenApplication.moHenSelf.isControlLing()) {
                                    BroadcastUtil.sendBroadcast(this, Configure.BroadcastKey.LING_CHUANG_ACTION_HOME);
                                }
                            }
                            startActivity(new Intent(this, (Class<?>) OldGuidanceActivity.class));
                            break;
                        default:
                            switch (id) {
                                case R.id.rightFiveChild /* 2131231773 */:
                                    if (MoHenApplication.moHenSelf.getFunctionRelatedHardware()) {
                                        parentToast(getString(R.string.limit_function));
                                    } else if (DevicesModel.getDeviceStyle() == 6 || DevicesModel.getDeviceStyle() == 7 || DevicesModel.getDeviceStyle() == 8 || DevicesModel.getDeviceStyle() == 28 || DevicesModel.getDeviceStyle() == 37 || DevicesModel.getDeviceStyle() == 31 || DevicesModel.getDeviceStyle() == 34 || DevicesModel.getDeviceStyle() == 38) {
                                        MoHenApplication.moHenSelf.startDefineApplication(Configure.NEW_CONTROL[0], Configure.NEW_CONTROL[1], false);
                                    } else if (DevicesModel.getDeviceStyle() == 39 || DevicesModel.getDeviceStyle() == 41) {
                                        MoHenApplication.moHenSelf.startDefineApplication(Configure.NEW_CONTROL_BUBUGAO[0], Configure.NEW_CONTROL_BUBUGAO[1], false);
                                    } else {
                                        MoHenApplication.moHenSelf.startDefineApplication(Configure.NEW_APPS[0], Configure.NEW_APPS[1], false);
                                    }
                                    break;
                                case R.id.rightFourChild /* 2131231774 */:
                                    MoHenApplication.moHenSelf.startDefineApplication(Configure.NEW_MEDIA_PLAYER[0], Configure.NEW_MEDIA_PLAYER[1], false);
                                    break;
                                case R.id.rightOneChild /* 2131231775 */:
                                    int rightPageViewType = getRightPageViewType();
                                    if (rightPageViewType == 3) {
                                        startActivity(new Intent(this, (Class<?>) GanEducationActivity.class));
                                    } else if (rightPageViewType == 1) {
                                        startActivity(new Intent(this, (Class<?>) RongJieResourceActivity.class));
                                    } else if (rightPageViewType == 2) {
                                        try {
                                            UserInfo myInfo = getMyInfo();
                                            LingLongEntity lingLongEntity = new LingLongEntity();
                                            lingLongEntity.setChannel("mohen");
                                            lingLongEntity.setMobile("13812341002");
                                            lingLongEntity.setUserId(myInfo.getUserId());
                                            lingLongEntity.setKidName(myInfo.getUserName());
                                            if (Integer.parseInt(myInfo.getUserSex()) == 1) {
                                                lingLongEntity.setSex("男");
                                            } else {
                                                lingLongEntity.setSex("女");
                                            }
                                            Log.d("johnson", "user name is " + myInfo.getUserName());
                                            Log.d("johnson", "userGrade is " + myInfo.getUserGrade() + ", grade name is " + myInfo.getUserGradeName());
                                            lingLongEntity.setGrade(myInfo.getUserGrade());
                                            lingLongEntity.setSchoolName(myInfo.getUserSchool());
                                            lingLongEntity.setClassName(myInfo.getUserClassName());
                                            lingLongEntity.setTimestamp(System.currentTimeMillis() + "");
                                            Log.d("johnson", "channel is " + lingLongEntity.getChannel());
                                            Log.d("johnson", "userId is " + lingLongEntity.getUserId());
                                            Log.d("johnson", "kidName is " + lingLongEntity.getKidName());
                                            Log.d("johnson", "garde is " + lingLongEntity.getGrade());
                                            Log.d("johnson", "timestamp is " + lingLongEntity.getTimestamp());
                                            String lowerCase = new MD5Utils().getStrMD5(lingLongEntity.getChannel() + lingLongEntity.getUserId() + lingLongEntity.getKidName() + lingLongEntity.getGrade() + lingLongEntity.getTimestamp()).toLowerCase();
                                            Log.d("johnson", "first md5 is " + lowerCase);
                                            String lowerCase2 = new MD5Utils().getStrMD5(lowerCase + "aoE2NuUgzMUAu5bTsD3fOPsj2FkHE1TQ").toLowerCase();
                                            lingLongEntity.setSign(lowerCase2);
                                            Log.d("johnson", "sign is " + lowerCase2);
                                            String jSONString = JSONObject.toJSONString(lingLongEntity);
                                            byte[] bytes = jSONString.getBytes("UTF-8");
                                            Log.d("johnson", "result is " + jSONString);
                                            String strEncodeToString = Base64.encodeToString(bytes, 2);
                                            Log.d("johnson", "base64 is " + strEncodeToString);
                                            ComponentName componentName = new ComponentName("com.linglongai.learn", "com.linglongai.learn.MainActivity");
                                            Intent intent5 = new Intent("com.linglongai.learn");
                                            intent5.putExtra("data", strEncodeToString);
                                            intent5.setFlags(268435456);
                                            intent5.setComponent(componentName);
                                            startActivity(intent5);
                                        } catch (Exception e) {
                                            e.printStackTrace();
                                            parentToast("未安装玲珑教育软件，请到百宝箱中查找玲珑教育软件并安装");
                                            return;
                                        }
                                    } else if (rightPageViewType == 5) {
                                        if (new File(Configure.MOHEN_SHARE).exists()) {
                                            if (SecretUtil.decryptPassword(FileUtil.readSaveNumber(Configure.MOHEN_SHARE)).split("&").length == 3) {
                                                MoHenApplication.moHenSelf.startDefineApplication(Configure.NEW_LIVE_PROJECT[0], Configure.NEW_LIVE_PROJECT[1], false);
                                            } else {
                                                MoHenApplication.moHenSelf.showToast("请退出主程序重新登录");
                                            }
                                        } else {
                                            MoHenApplication.moHenSelf.showToast("请退出主程序重新登录");
                                        }
                                    } else if (MoHenApplication.moHenSelf.getFunctionUseWenXue()) {
                                        startActivity(new Intent(this, (Class<?>) WenXueActivity.class));
                                    } else if (MoHenApplication.moHenSelf.getFunctionDongGuanResource()) {
                                        startActivity(new Intent(this, (Class<?>) DongGuanEducationActivity.class));
                                    } else {
                                        parentToast(getString(R.string.limit_function));
                                    }
                                    break;
                                case R.id.rightSixChild /* 2131231776 */:
                                    if (MoHenApplication.moHenSelf.getFunctionDailyLearn()) {
                                        MoHenApplication.moHenSelf.startDefineApplication(Configure.RONGJIE_HOMEWORK[0], Configure.RONGJIE_HOMEWORK[1], false);
                                    } else if (MoHenApplication.moHenSelf.isConnected()) {
                                        Toast.makeText(this, "上课不允许使用", 0).show();
                                    } else if (MoHenApplication.moHenSelf.getFunctionBrowser().equalsIgnoreCase("")) {
                                        if (MoHenApplication.moHenSelf.getFunctionCircleLearn()) {
                                            startActivity(new Intent(this, (Class<?>) EduYunActivity.class));
                                        } else {
                                            Toast.makeText(this, "禁用", 0).show();
                                        }
                                    } else {
                                        startActivity(new Intent(this, (Class<?>) MoHenBrowserActivity.class));
                                    }
                                    break;
                                case R.id.rightThreeChild /* 2131231777 */:
                                    Log.d("johnson", "open SyncPhotoActivity");
                                    startActivity(new Intent(this, (Class<?>) SyncPhotoActivity.class));
                                    break;
                                case R.id.rightTwoChild /* 2131231778 */:
                                    parentToast(getString(R.string.limit_function));
                                    break;
                            }
                            break;
                    }
                    break;
            }
            return;
        }
        parentToast("系统会自动切换登录域");
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        setTipsFocus(i);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 != -1) {
            return;
        }
        if (i != 291) {
            if (i == 1) {
                setRangeStatus();
            }
        } else {
            ImageLoader imageLoader = ImageLoader.getInstance();
            imageLoader.clearDiskCache();
            imageLoader.clearMemoryCache();
            imageLoader.displayImage(ImportantUrl.getPhotoAddressPreDefine() + this.userInfo.getUserIcon(), this.photo, MoHenApplication.moHenSelf.optionsPhoto);
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 3 || i == 4) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRangeStatus() {
        if (MoHenApplication.moHenSelf.getStudentLoginRange() == 1) {
            updateSwitchLoginRangeUI(1);
            UserInfo userInfo = this.userInfo;
            if (userInfo != null) {
                this.mManager.updateUserBaseUrlInfo(this, userInfo.getUserKey(), ImportantUrl.getActualAddressPreURL());
            }
        } else if (MoHenApplication.moHenSelf.getStudentLoginRange() == 0) {
            updateSwitchLoginRangeUI(0);
            UserInfo userInfo2 = this.userInfo;
            if (userInfo2 != null) {
                this.mManager.updateUserBaseUrlInfo(this, userInfo2.getUserKey(), ImportantUrl.getActualAddressPreURL());
            }
        }
        MoHenPractice.updateBaseUrl(ImportantUrl.getActualAddressPreURL());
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
                LogoHelper.setLauncherLogo(MoHenApplication.moHenSelf.getSettingsLogo(), this.tvLogoInfo, this.tvLauncherMainTitle);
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
        PRDownloader.download(ImportantUrl.getPhotoAddressPreDefine() + this.userInfo.getUserIcon(), "/sdcard/mohen/", "user_photo.png").build().setOnProgressListener(new OnProgressListener() { // from class: com.mohen.edu.main.NewLauncherActivity.9
            @Override // com.downloader.OnProgressListener
            public void onProgress(Progress progress) {
                long j = progress.currentBytes;
                long j2 = progress.totalBytes;
            }
        }).start(new OnDownloadListener() { // from class: com.mohen.edu.main.NewLauncherActivity.8
            @Override // com.downloader.OnDownloadListener
            public void onError(Error error) {
            }

            @Override // com.downloader.OnDownloadListener
            public void onDownloadComplete() {
                NewLauncherActivity.this.mHandler.sendEmptyMessage(1);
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
        this.penSettingsWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.mohen.edu.main.NewLauncherActivity.10
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                Log.d("johnson", "penSettings onDismiss");
                NewLauncherActivity newLauncherActivity = NewLauncherActivity.this;
                newLauncherActivity.fontAttr = newLauncherActivity.penSettingsParent.getFontAttr();
                MoHenApplication.moHenSelf.getInkView().setStrokeWidth(NewLauncherActivity.this.fontAttr.getThickness());
                MoHenApplication.moHenSelf.getInkView().setStrokeColor(NewLauncherActivity.this.fontAttr.getColor());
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
