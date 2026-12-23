package com.mohen.edu.main.web;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.LoginChoiceActivity;
import com.mohen.edu.main.ManagerActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.ViewPagerLauncherActivity;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.core.ServerConfigInfo;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.NewCourse;
import com.mohen.edu.main.database.entity.NewPersonNoteBook;
import com.mohen.edu.main.database.entity.User;
import com.mohen.edu.main.login.LoginHelper;
import com.mohen.edu.main.login.LogoHelper;
import com.mohen.edu.main.phone.PhoneUtils;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.server.ForbidActivityService;
import com.mohen.edu.main.util.BroadcastUtil;
import com.mohen.edu.main.util.CFG;
import com.mohen.edu.main.util.EditTextUtil;
import com.mohen.edu.main.util.InputManagerUtil;
import com.mohen.edu.main.util.PasswordDialog;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.util.ServerException;
import com.mohen.edu.main.util.SystemUtil;
import com.mohen.edu.main.util.VersionUtils;
import com.mohen.edu.main.view.CommonProgressDialog;
import com.mohen.edu.main.view.MyLoginFrameLayout;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class NewLoginActivity extends BaseActivity implements View.OnClickListener, LoginHelper.LoginCallback, MyLoginFrameLayout.MeasureCallback {
    private static final int PERMISSIONS_OK = 10001;
    private static String[] PERMISSIONS_REQUEST = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_CALL_LOG", "android.permission.WRITE_CALL_LOG", "android.permission.CALL_PHONE", "android.permission.READ_PHONE_STATE", "android.permission.READ_CONTACTS", "android.permission.WRITE_CONTACTS", "android.permission.PROCESS_OUTGOING_CALLS", "android.permission.GET_ACCOUNTS"};
    public static final String SCHOOL_ID_KEY = "lingchuang";
    private EditText etAccount;
    private EditText etDomin;
    private EditText etPassword;
    private MyLoginFrameLayout flWholeBackground;
    private ImageView ivAccountLockSign;
    private ImageView ivDominLock;
    private ImageView ivLogo;
    private ImageView ivNetSettings;
    private ImageView ivPasswordShow;
    private ImageView ivRememberPassword;
    private RelativeLayout llLoginOperation;
    private RelativeLayout llRememberArea;
    private IntentFilter mFilter;
    private LoginHelper mLoginHelper;
    private DbManager mManager;
    private CommonProgressDialog mProgressDialog;
    private View managerView;
    private TextView tvLoginOperation;
    private TextView tvSerialNumber;
    private TextView tvVersion;
    protected String[] storagePermission = {"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};
    private boolean hidePassword = true;
    private int clickNumber = 0;
    private BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.web.NewLoginActivity.3
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().toString().equals(Configure.BroadcastKey.LOGO_CHANGED_SETTINGS_BROADCAST)) {
                LogoHelper.setLoginLogo(MoHenApplication.moHenSelf.getSettingsLogo(), NewLoginActivity.this.ivLogo);
                return;
            }
            if (intent.getAction().toString().equals(ProtectedEyesUtils.BRAODCAST_CHANGED_UI_MODEL)) {
                LogoHelper.setLoginLogo(MoHenApplication.moHenSelf.getSettingsLogo(), NewLoginActivity.this.ivLogo);
                NewLoginActivity.this.initView();
                return;
            }
            if (intent.getAction().toString().equals(Configure.BroadcastKey.LING_CHUANG_ACTION_INIT_USER_OK)) {
                if (intent.getBooleanExtra("isOK", false)) {
                    if (!NewLoginActivity.this.mProgressDialog.isShowing()) {
                        NewLoginActivity.this.mProgressDialog.show();
                    }
                    NewLoginActivity.this.mProgressDialog.setMessage(NewLoginActivity.this.getString(R.string.login_login_success_control_login_success));
                    NewLoginActivity.this.mProgressDialog.refreshView();
                    NewLoginActivity.this.executeLogin(Configure.getCurLoginUserInfo());
                    return;
                }
                if (!NewLoginActivity.this.mProgressDialog.isShowing()) {
                    NewLoginActivity.this.mProgressDialog.show();
                }
                NewLoginActivity.this.mProgressDialog.setMessage(NewLoginActivity.this.getString(R.string.login_login_success_control_login_fail));
                NewLoginActivity.this.mProgressDialog.refreshView();
                LoginHelper.setLoginStatus(false);
                return;
            }
            if (intent.getAction().toString().equals(Configure.BroadcastKey.DEFINE_ACTION_USER_LOGIN_RESULT)) {
                if (intent.getBooleanExtra("success", false)) {
                    if (!NewLoginActivity.this.mProgressDialog.isShowing()) {
                        NewLoginActivity.this.mProgressDialog.show();
                    }
                    NewLoginActivity.this.mProgressDialog.setMessage(NewLoginActivity.this.getString(R.string.login_login_success_control_login_success));
                    NewLoginActivity.this.mProgressDialog.refreshView();
                    NewLoginActivity.this.executeLogin(Configure.getCurLoginUserInfo());
                    return;
                }
                LoginHelper.setLoginStatus(false);
                String stringExtra = intent.getStringExtra("data");
                if (!NewLoginActivity.this.mProgressDialog.isShowing()) {
                    NewLoginActivity.this.mProgressDialog.show();
                }
                NewLoginActivity.this.mProgressDialog.setMessage(NewLoginActivity.this.getString(R.string.login_login_success_control_login_fail) + LatexConstant.Colon + stringExtra);
                NewLoginActivity.this.mProgressDialog.refreshView();
            }
        }
    };

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_new_login_layout);
        getWindow().setFlags(1024, 1024);
        initView();
        init();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        Log.d("johnson", "devices width is " + displayMetrics.widthPixels + ",height is " + displayMetrics.heightPixels);
    }

    private void init() {
        this.mLoginHelper = new LoginHelper(this, this);
        this.mManager = DbManager.getInstance(this);
        initBroadcast();
        initVersionInfo();
        loadData();
        initDialog();
        checkLockSign();
    }

    private void loadData() {
        this.etDomin.setText(MoHenApplication.moHenSelf.getVPNServerDomin());
        this.etAccount.setText(MoHenApplication.moHenSelf.getUserNumber());
        boolean remember = MoHenApplication.moHenSelf.getRemember();
        refreshRemember(remember);
        if (remember) {
            this.etPassword.setText(MoHenApplication.moHenSelf.getPassword());
        }
        LogoHelper.setLoginLogo(MoHenApplication.moHenSelf.getSettingsLogo(), this.ivLogo);
    }

    private void initBroadcast() {
        IntentFilter intentFilter = new IntentFilter();
        this.mFilter = intentFilter;
        intentFilter.addAction(Configure.BroadcastKey.LOGO_CHANGED_SETTINGS_BROADCAST);
        this.mFilter.addAction(Configure.BroadcastKey.LING_CHUANG_ACTION_INIT_USER_OK);
        this.mFilter.addAction(Configure.BroadcastKey.DEFINE_ACTION_USER_LOGIN_RESULT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initView() {
        MyLoginFrameLayout myLoginFrameLayout = (MyLoginFrameLayout) findViewById(R.id.flLoginMainBackground);
        this.flWholeBackground = myLoginFrameLayout;
        myLoginFrameLayout.setOnMeasureCallback(this);
        this.etDomin = (EditText) findViewById(R.id.etDominInput);
        this.etAccount = (EditText) findViewById(R.id.etAccountInput);
        this.etPassword = (EditText) findViewById(R.id.etPwdInput);
        EditTextUtil.setEditTextInhibitInputSpeChat(this.etDomin);
        EditTextUtil.setEditTextInhibitInputSpeChat(this.etAccount);
        EditTextUtil.setEditTextInhibitInputSpeChat(this.etPassword);
        this.etDomin.addTextChangedListener(new MyTextWatcher(this.etDomin));
        this.etAccount.addTextChangedListener(new MyTextWatcher(this.etAccount));
        this.etPassword.addTextChangedListener(new MyTextWatcher(this.etPassword));
        ImageView imageView = (ImageView) findViewById(R.id.ivDominLockSign);
        this.ivDominLock = imageView;
        imageView.setOnClickListener(this);
        this.ivPasswordShow = (ImageView) findViewById(R.id.ivPwdSign);
        this.ivAccountLockSign = (ImageView) findViewById(R.id.ivAccountLockSign);
        this.ivPasswordShow.setOnClickListener(this);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.llRememberArea);
        this.llRememberArea = relativeLayout;
        relativeLayout.setOnClickListener(this);
        ImageView imageView2 = (ImageView) findViewById(R.id.ivRemember);
        this.ivRememberPassword = imageView2;
        imageView2.setOnClickListener(this);
        this.llLoginOperation = (RelativeLayout) findViewById(R.id.llLoginOperation);
        this.tvLoginOperation = (TextView) findViewById(R.id.tvLoginOperation);
        this.llLoginOperation.setOnClickListener(this);
        this.tvLoginOperation.setOnClickListener(this);
        this.ivLogo = (ImageView) findViewById(R.id.image_login_logo);
        ImageView imageView3 = (ImageView) findViewById(R.id.wifiIcon);
        this.ivNetSettings = imageView3;
        imageView3.setOnClickListener(this);
        this.tvSerialNumber = (TextView) findViewById(R.id.tv_serial);
        this.tvVersion = (TextView) findViewById(R.id.tv_version);
        View viewFindViewById = findViewById(R.id.managerView);
        this.managerView = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
    }

    private void initVersionInfo() {
        Log.d("johnson", "initVersionInfo");
        if (DevicesModel.getDeviceStyle() == 34) {
            if (Build.VERSION.SDK_INT >= 26) {
                Log.d("johnson", "M6 devices serial number is " + Build.getSerial());
                this.tvSerialNumber.setText(Build.getSerial());
            } else {
                this.tvSerialNumber.setText(Build.SERIAL);
            }
        } else if (DevicesModel.getDeviceStyle() == 36) {
            Log.d("johnson", "this deivce is huawei c5 bzt4");
            this.tvSerialNumber.setText(Build.SERIAL);
        } else {
            this.tvSerialNumber.setText(Build.SERIAL);
        }
        this.tvVersion.setText("© Education " + getString(R.string.version_big_describe) + VersionUtils.getVersionCode(this) + " © " + VersionUtils.getVersionName(this).replace("Foxconn", "Sign"));
    }

    private void sureOverlayPermission() {
        if (Build.VERSION.SDK_INT < 23 || Settings.canDrawOverlays(this)) {
            return;
        }
        MoHenApplication.moHenSelf.showToast(getString(R.string.remind_overlay_permission));
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            startActivityForResult(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION"), 1);
        } else if (i >= 23) {
            Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
            intent.setData(Uri.parse("package:" + getPackageName()));
            startActivityForResult(intent, 1);
        }
    }

    private void sureWriteSettingsPermission() {
        if (Build.VERSION.SDK_INT < 23 || Settings.System.canWrite(this)) {
            return;
        }
        MoHenApplication.moHenSelf.showToast(getString(R.string.remind_write_settings_permission));
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(Uri.parse("package:" + getPackageName()));
        intent.addFlags(268435456);
        startActivity(intent);
    }

    private void refreshRemember(boolean z) {
        if (z) {
            this.ivRememberPassword.setImageResource(R.drawable.login_check_box_sel);
        } else {
            this.ivRememberPassword.setImageResource(R.drawable.login_check_box_nor);
        }
    }

    private void checkLockSign() {
        if (MoHenApplication.moHenSelf.getFunctionLockAccount()) {
            this.ivAccountLockSign.setVisibility(0);
            this.ivDominLock.setVisibility(0);
            this.mLoginHelper.disableEditTextNumber(this.etAccount);
            this.mLoginHelper.disableEditTextNumber(this.etDomin);
        } else {
            this.ivAccountLockSign.setVisibility(8);
            this.ivDominLock.setVisibility(8);
            this.mLoginHelper.enableEditTextNumber(this.etAccount);
            this.mLoginHelper.enableEditTextNumber(this.etDomin);
        }
        this.mLoginHelper.enableEditTextNumber(this.etPassword);
    }

    private void checkCloseHuaweiMenu() {
        if (MoHenApplication.moHenSelf.isControlLing()) {
            if (MoHenApplication.moHenSelf.getFunctionCloseHuaweiMenu()) {
                BroadcastUtil.sendBroadcast(this, Configure.BroadcastKey.LING_CHUANG_ACTION_DISABLE_RECENT);
            } else {
                BroadcastUtil.sendBroadcast(this, Configure.BroadcastKey.LING_CHUANG_ACTION_ENABLE_RECENT);
            }
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        MoHenApplication.moHenSelf.stopTimer();
        Log.d("johnson", "onResume");
        SystemUtil.hideAllBar(this);
        this.etDomin.setText(MoHenApplication.moHenSelf.getVPNServerDomin());
        this.etAccount.setText(MoHenApplication.moHenSelf.getUserNumber());
        if (DevicesModel.getDeviceStyle() == 34 && PhoneUtils.isSIMCardExist(this)) {
            String phoneLogoutMessage = MoHenApplication.moHenSelf.getPhoneLogoutMessage();
            if (!phoneLogoutMessage.equalsIgnoreCase("") && phoneLogoutMessage.contains("#")) {
                this.etDomin.setText(phoneLogoutMessage.split("#")[0]);
                this.etAccount.setText(phoneLogoutMessage.split("#")[1]);
            }
        }
        registerReceiver(this.mReceiver, this.mFilter);
        MoHenApplication.moHenSelf.setStudentLoginRange(0);
        if (DevicesModel.getDeviceStyle() == 0) {
            startListenForbidActivity();
        }
        if (Build.VERSION.SDK_INT < 23 || checkPermissionAllGranted(PERMISSIONS_REQUEST)) {
            return;
        }
        ActivityCompat.requestPermissions(this, PERMISSIONS_REQUEST, 10001);
    }

    private boolean checkPermissionAllGranted(String[] strArr) {
        for (String str : strArr) {
            if (ContextCompat.checkSelfPermission(this, str) != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        Log.d("johnson", "onPause");
        unregisterReceiver(this.mReceiver);
    }

    @Override // com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        switch (view.getId()) {
            case R.id.ivPwdSign /* 2131231372 */:
                if (this.hidePassword) {
                    this.hidePassword = false;
                    this.ivPasswordShow.setImageResource(R.drawable.login_pwd_show);
                    this.etPassword.setInputType(144);
                    Editable text = this.etPassword.getText();
                    Selection.setSelection(text, text.length());
                } else {
                    this.hidePassword = true;
                    this.ivPasswordShow.setImageResource(R.drawable.login_pwd_hide);
                    this.etPassword.setInputType(129);
                    Editable text2 = this.etPassword.getText();
                    Selection.setSelection(text2, text2.length());
                }
                break;
            case R.id.ivRemember /* 2131231394 */:
            case R.id.llRememberArea /* 2131231582 */:
                if (MoHenApplication.moHenSelf.getRemember()) {
                    MoHenApplication.moHenSelf.setRemember(false);
                } else {
                    MoHenApplication.moHenSelf.setRemember(true);
                }
                refreshRemember(MoHenApplication.moHenSelf.getRemember());
                break;
            case R.id.llLoginOperation /* 2131231552 */:
            case R.id.tvLoginOperation /* 2131232218 */:
                if (this.etDomin.getText().toString().trim().equalsIgnoreCase("")) {
                    parentToast("域名为空，请输入域名");
                } else if (this.etAccount.getText().toString().trim().equalsIgnoreCase("")) {
                    parentToast("账号为空，请输入账号");
                } else if (this.etPassword.getText().toString().trim().equalsIgnoreCase("")) {
                    parentToast("密码为空，请输入密码");
                } else if (DevicesModel.getDeviceStyle() == 34 && PhoneUtils.isTowSimCardExist(this)) {
                    MoHenApplication.moHenSelf.showToast("系统插入了两张SIM卡，不允许登录");
                    MoHenApplication.moHenSelf.executeLogout();
                } else {
                    LoginHelper loginHelper = this.mLoginHelper;
                    if (loginHelper != null) {
                        loginHelper.saveLoginInfo(this.etDomin.getText().toString().trim(), this.etAccount.getText().toString().trim(), this.etPassword.getText().toString().trim(), MoHenApplication.moHenSelf.getRemember());
                    }
                    if (Build.VERSION.SDK_INT >= 23) {
                        if (ContextCompat.checkSelfPermission(this, this.storagePermission[0]) != 0) {
                            ActivityCompat.requestPermissions(this, this.storagePermission, 100);
                        } else {
                            doLogin();
                        }
                    } else {
                        doLogin();
                    }
                }
                break;
            case R.id.managerView /* 2131231636 */:
                int i = this.clickNumber + 1;
                this.clickNumber = i;
                if (i >= 10) {
                    new PasswordDialog(this, new PasswordDialog.InputCallback() { // from class: com.mohen.edu.main.web.NewLoginActivity.1
                        @Override // com.mohen.edu.main.util.PasswordDialog.InputCallback
                        public void passwordWrong() {
                            NewLoginActivity newLoginActivity = NewLoginActivity.this;
                            Toast.makeText(newLoginActivity, newLoginActivity.getString(R.string.login_password_wrong), 1).show();
                            NewLoginActivity.this.clickNumber = 0;
                        }

                        @Override // com.mohen.edu.main.util.PasswordDialog.InputCallback
                        public void passwordRight() {
                            NewLoginActivity.this.clickNumber = 0;
                            NewLoginActivity.this.startActivity(new Intent(NewLoginActivity.this, (Class<?>) ManagerActivity.class));
                        }

                        @Override // com.mohen.edu.main.util.PasswordDialog.InputCallback
                        public void dialogCancel() {
                            NewLoginActivity.this.clickNumber = 0;
                        }
                    }).createSettingDialog();
                } else if (i > 6) {
                    MoHenApplication.moHenSelf.showToast(getString(R.string.login_you_have_click_number, new Object[]{this.clickNumber + ""}));
                }
                break;
            case R.id.wifiIcon /* 2131232466 */:
                startActivity(new Intent("android.settings.WIFI_SETTINGS"));
                break;
        }
    }

    private void doLogin() {
        sureOverlayPermission();
        sureWriteSettingsPermission();
        new PermissionManager();
        PermissionManager.checkPermission(this, new PermissionManager.PermissionManagerCallback() { // from class: com.mohen.edu.main.web.NewLoginActivity.2
            @Override // com.mohen.edu.main.util.PermissionManager.PermissionManagerCallback
            public void goOnDirect() {
                NewLoginActivity.this.loginGoOn();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loginGoOn() {
        if (DevicesModel.getDeviceStyle() == 0 || DevicesModel.getDeviceStyle() == 10 || DevicesModel.getDeviceStyle() == 13) {
            try {
                this.mLoginHelper.saveLoginInfo(this.etDomin.getText().toString().trim(), this.etAccount.getText().toString().trim(), this.etPassword.getText().toString().trim(), MoHenApplication.moHenSelf.getRemember());
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.mLoginHelper.executeLogin();
            return;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            if (Settings.canDrawOverlays(this) && Settings.System.canWrite(this)) {
                try {
                    this.mLoginHelper.saveLoginInfo(this.etDomin.getText().toString().trim(), this.etAccount.getText().toString().trim(), this.etPassword.getText().toString().trim(), MoHenApplication.moHenSelf.getRemember());
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                this.mLoginHelper.executeLogin();
                return;
            }
            return;
        }
        try {
            this.mLoginHelper.saveLoginInfo(this.etDomin.getText().toString().trim(), this.etAccount.getText().toString().trim(), this.etPassword.getText().toString().trim(), MoHenApplication.moHenSelf.getRemember());
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        this.mLoginHelper.executeLogin();
    }

    private void initDialog() {
        CommonProgressDialog commonProgressDialog = new CommonProgressDialog(this);
        this.mProgressDialog = commonProgressDialog;
        commonProgressDialog.setTitle(getString(R.string.status_is_logining));
        this.mProgressDialog.setMessage(getResources().getString(R.string.logining));
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i != 10001 || iArr.length <= 0) {
            return;
        }
        int i2 = iArr[0];
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i != 0) {
            if (i != 1 || Build.VERSION.SDK_INT < 23 || Settings.canDrawOverlays(this)) {
                return;
            }
            Toast.makeText(this, "悬浮窗权限已被拒绝", 0).show();
            return;
        }
        if (i2 == -1) {
            if (MoHenApplication.moHenSelf.getStudentLoginRange() == 0) {
                this.mLoginHelper.getSoftwareSettings();
            } else if (MoHenApplication.moHenSelf.getStudentLoginRange() == 1) {
                this.mLoginHelper.getSoftwareSettingsWithOutSchool();
            }
        }
    }

    private void sendLoginBroadcastByHuaWeiC5() {
        if (Configure.getCurLoginUserInfo() == null) {
            MoHenApplication.moHenSelf.showToast(getString(R.string.login_exist_unknown_error));
            return;
        }
        Log.d("johnson", "login success sendBroadcast com.linspirer.edu.loginapkfinish");
        Intent intent = new Intent(Configure.BroadcastKey.LING_CHUNAG_ACTION_LOGIN_FINISH);
        intent.putExtra(NewPersonNoteBook._USERID, "lingchuang" + MoHenApplication.moHenSelf.getVPNServerDomin() + Configure.getCurLoginUserInfo().getUserNumber());
        intent.putExtra("username", Configure.getCurLoginUserInfo().getUserName());
        intent.putExtra("schoolid", MoHenApplication.moHenSelf.getSchoolId());
        intent.putExtra("classname", Configure.getCurLoginUserInfo().getUserClassName());
        if (Build.VERSION.SDK_INT >= 28) {
            intent.setPackage("com.android.launcher3");
        }
        sendBroadcast(intent);
    }

    private void sendLoginBroadcastDefine() {
        if (Configure.getCurLoginUserInfo() == null) {
            MoHenApplication.moHenSelf.showToast(getString(R.string.login_exist_unknown_error));
            return;
        }
        Log.d("johnson", "login sendBroadcast define_action_login");
        ComponentName componentName = new ComponentName("com.mohen.edu.control", "com.mohen.edu.control.broadcast.SystemReceiver");
        Intent intent = new Intent(Configure.BroadcastKey.DEFINE_ACTION_LOGIN);
        intent.setComponent(componentName);
        intent.putExtra("id", Configure.getCurLoginUserInfo().getUserId());
        intent.putExtra("schoolid", MoHenApplication.moHenSelf.getSchoolId());
        intent.putExtra("number", Configure.getCurLoginUserInfo().getUserNumber());
        sendBroadcast(intent);
    }

    private void initAllCourses(JSONObject jSONObject) throws JSONException {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = jSONObject.getJSONArray("subjects");
        for (int i = 0; i < jSONArray.length(); i++) {
            NewCourse newCourse = new NewCourse();
            newCourse.setId(jSONArray.getJSONObject(i).getString("id"));
            newCourse.setName(jSONArray.getJSONObject(i).getString("name"));
            newCourse.setColor(jSONArray.getJSONObject(i).getString("color"));
            arrayList.add(newCourse);
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            this.mManager.updateOneCourse((NewCourse) arrayList.get(i2), this);
        }
    }

    private void readyLogin(String str) {
        try {
            if (new JSONObject(str).getJSONObject("info").getInt("type") != 3) {
                if (!this.mProgressDialog.isShowing()) {
                    this.mProgressDialog.show();
                }
                this.mProgressDialog.setMessage(getString(R.string.login_info_parser_user_type_wrong));
                this.mProgressDialog.refreshView();
                LoginHelper.setLoginStatus(false);
                return;
            }
            initAllCourses(new JSONObject(str));
            Configure.setCurLoginUserInfo(new UserInfo(new JSONObject(str)));
            MoHenApplication.moHenSelf.setUserEncoderData(new JSONObject(str).getString(CFG.OTHER.DownLoadByToken.PARAM1));
            String strCheckUserInfoValidity = ServerException.checkUserInfoValidity(getResources(), Configure.getCurLoginUserInfo());
            if (strCheckUserInfoValidity.equals(ServerException.VALIDITY)) {
                if (DevicesModel.getDeviceStyle() != 5 && DevicesModel.getDeviceStyle() != 26 && DevicesModel.getDeviceStyle() != 27 && DevicesModel.getDeviceStyle() != 16 && DevicesModel.getDeviceStyle() != 21 && DevicesModel.getDeviceStyle() != 9 && DevicesModel.getDeviceStyle() != 22 && DevicesModel.getDeviceStyle() != 6 && DevicesModel.getDeviceStyle() != 7 && DevicesModel.getDeviceStyle() != 8 && DevicesModel.getDeviceStyle() != 28 && DevicesModel.getDeviceStyle() != 37 && DevicesModel.getDeviceStyle() != 31 && DevicesModel.getDeviceStyle() != 34 && DevicesModel.getDeviceStyle() != 11 && DevicesModel.getDeviceStyle() != 23 && DevicesModel.getDeviceStyle() != 17 && DevicesModel.getDeviceStyle() != 19 && DevicesModel.getDeviceStyle() != 18 && DevicesModel.getDeviceStyle() != 20 && DevicesModel.getDeviceStyle() != 29 && DevicesModel.getDeviceStyle() != 30 && DevicesModel.getDeviceStyle() != 32 && DevicesModel.getDeviceStyle() != 36 && DevicesModel.getDeviceStyle() != 40 && DevicesModel.getDeviceStyle() != 45 && DevicesModel.getDeviceStyle() != 47 && DevicesModel.getDeviceStyle() != 33) {
                    executeLogin(Configure.getCurLoginUserInfo());
                    return;
                }
                if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33) {
                    if (MoHenApplication.moHenSelf.isControlLing()) {
                        if (Configure.isNoControl) {
                            executeLogin(Configure.getCurLoginUserInfo());
                        } else {
                            sendLoginBroadcastByHuaWeiC5();
                        }
                    }
                } else if (Configure.isNoControl) {
                    executeLogin(Configure.getCurLoginUserInfo());
                } else {
                    sendLoginBroadcastDefine();
                }
                if (!this.mProgressDialog.isShowing()) {
                    this.mProgressDialog.show();
                }
                this.mProgressDialog.setMessage(getString(R.string.login_login_success_control_logining));
                this.mProgressDialog.refreshView();
                return;
            }
            throw new Exception(strCheckUserInfoValidity);
        } catch (Exception e) {
            e.printStackTrace();
            LoginHelper.setLoginStatus(false);
        }
    }

    private void startListenForbidActivity() {
        if (MoHenApplication.isServiceWork(this, "com.mohen.edu.main.server.ForbidActivityService")) {
            return;
        }
        PermissionManager.startServiceByVersion(this, ForbidActivityService.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeLogin(UserInfo userInfo) {
        try {
            getContentResolver().delete(User.CONTENT_URI, null, null);
            ContentValues contentValues = new ContentValues();
            this.mLoginHelper.setUserInfo(contentValues, userInfo);
            getContentResolver().insert(User.CONTENT_URI, contentValues);
            contentValues.clear();
            if (this.mProgressDialog.isShowing()) {
                this.mProgressDialog.dismiss();
            }
            InputManagerUtil.checkSoftInput(this);
            MoHenApplication.moHenSelf.setUserExit(false);
            startMainActivity();
        } catch (Exception e) {
            e.printStackTrace();
            LoginHelper.setLoginStatus(false);
        }
    }

    private void startMainActivity() {
        Intent intent = new Intent();
        intent.putExtra("defPwd", MoHenApplication.moHenSelf.getPassword().equals("123456"));
        intent.setClass(this, ViewPagerLauncherActivity.class);
        startActivity(intent);
        finish();
        LoginHelper.setLoginStatus(false);
        Configure.setCurLoginUserInfo(null);
    }

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void openWifiCallback() {
        MoHenApplication.moHenSelf.showToast(getString(R.string.pls_open_wifi));
        startActivity(new Intent("android.settings.WIFI_SETTINGS"));
    }

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void inputValidCallback(String str) {
        MoHenApplication.moHenSelf.showToast(str);
    }

    @Override // com.mohen.edu.main.view.MyLoginFrameLayout.MeasureCallback
    public void onMeasure() {
        SystemUtil.hideAllBar(this);
    }

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void hasLoadServerSettings() {
        if (MoHenApplication.moHenSelf.getFunctionLockAccount()) {
            this.ivAccountLockSign.setVisibility(0);
            if (this.etAccount.getText().toString().trim().equals("")) {
                this.mLoginHelper.enableEditTextNumber(this.etAccount);
            } else {
                this.mLoginHelper.disableEditTextNumber(this.etAccount);
            }
            if (this.etDomin.getText().toString().trim().equalsIgnoreCase("")) {
                this.mLoginHelper.enableEditTextNumber(this.etDomin);
                return;
            } else {
                this.mLoginHelper.disableEditTextNumber(this.etDomin);
                return;
            }
        }
        this.ivAccountLockSign.setVisibility(8);
        this.mLoginHelper.enableEditTextNumber(this.etAccount);
        this.ivDominLock.setVisibility(8);
        this.mLoginHelper.enableEditTextNumber(this.etDomin);
    }

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void startSyncIp() {
        try {
            if (!this.mProgressDialog.isShowing()) {
                this.mProgressDialog.show();
            }
            this.mProgressDialog.setMessage(getString(R.string.login_is_sync_ip));
            this.mProgressDialog.refreshView();
        } catch (Exception e) {
            e.printStackTrace();
            LoginHelper.setLoginStatus(false);
        }
    }

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void syncIpResult(boolean z, String str, String str2) {
        try {
            if (!this.mProgressDialog.isShowing()) {
                this.mProgressDialog.show();
            }
            if (z) {
                JSONObject jSONObject = new JSONObject(str);
                this.mProgressDialog.setMessage(getString(R.string.login_sync_ip_success));
                this.mProgressDialog.refreshView();
                String string = jSONObject.getString("ipset");
                String string2 = jSONObject.getString("wip");
                String string3 = jSONObject.getString("id");
                Log.d("johnson", "schoolIp is " + string + ",vpnIp is " + string2 + ",schoolId is " + string3);
                LoginHelper.saveSyncInfo(this, string, string2, string3);
                return;
            }
            this.mProgressDialog.setMessage(getString(R.string.login_sync_ip_fail) + LatexConstant.Colon + str2);
            this.mProgressDialog.refreshView();
            LoginHelper.setLoginStatus(false);
        } catch (Exception e) {
            e.printStackTrace();
            LoginHelper.setLoginStatus(false);
        }
    }

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void syncError() {
        if (this.mProgressDialog.isShowing()) {
            this.mProgressDialog.dismiss();
        }
    }

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void startConnectServer() {
        try {
            if (!this.mProgressDialog.isShowing()) {
                this.mProgressDialog.show();
            }
            this.mProgressDialog.setMessage(getString(R.string.login_connect_server));
            this.mProgressDialog.refreshView();
        } catch (Exception e) {
            e.printStackTrace();
            LoginHelper.setLoginStatus(false);
        }
    }

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void startConnectServerResult(boolean z, String str, String str2) {
        try {
            if (!this.mProgressDialog.isShowing()) {
                this.mProgressDialog.show();
            }
            if (z) {
                this.mProgressDialog.setMessage(getString(R.string.login_connect_server_success));
                this.mProgressDialog.refreshView();
                return;
            }
            this.mProgressDialog.dismiss();
            if (MoHenApplication.moHenSelf.getVPNServerDomin().equals("")) {
                this.mProgressDialog.setMessage(getString(R.string.login_fail_by_connect_server_fail_not_set_vpn));
                this.mProgressDialog.refreshView();
                return;
            }
            Intent intent = new Intent(this, (Class<?>) LoginChoiceActivity.class);
            intent.putExtra("loginOrSwitch", 0);
            startActivityForResult(intent, 0);
            if (this.mProgressDialog.isShowing()) {
                this.mProgressDialog.dismiss();
            }
        } catch (Exception e) {
            e.printStackTrace();
            LoginHelper.setLoginStatus(false);
        }
    }

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void startGetSoftWareSettings() {
        try {
            if (!this.mProgressDialog.isShowing()) {
                this.mProgressDialog.show();
            }
            this.mProgressDialog.setMessage(getString(R.string.login_start_get_software_settings));
            this.mProgressDialog.refreshView();
        } catch (Exception e) {
            e.printStackTrace();
            LoginHelper.setLoginStatus(false);
        }
    }

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void getSoftWareSettingsResult(boolean z, String str, String str2) {
        try {
            if (!this.mProgressDialog.isShowing()) {
                this.mProgressDialog.show();
            }
            if (z) {
                this.mProgressDialog.setMessage(getString(R.string.login_get_software_settings_success));
                ServerConfigInfo.setSoftwareConfig(str);
                checkLockSign();
                checkCloseHuaweiMenu();
                LogoHelper.setLoginLogo(MoHenApplication.moHenSelf.getSettingsLogo(), this.ivLogo);
                if (DevicesModel.getDeviceStyle() == 0) {
                    this.mLoginHelper.getForbidActivityInfo();
                } else {
                    this.mLoginHelper.login();
                }
            } else {
                this.mProgressDialog.setMessage(getString(R.string.login_get_software_settings_fail));
                LoginHelper.setLoginStatus(false);
            }
            this.mProgressDialog.refreshView();
        } catch (Exception e) {
            e.printStackTrace();
            LoginHelper.setLoginStatus(false);
        }
    }

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void startGetSoftWareSettingsOutSchool() {
        try {
            if (!this.mProgressDialog.isShowing()) {
                this.mProgressDialog.show();
            }
            this.mProgressDialog.setMessage(getString(R.string.login_start_get_software_settings_out_school));
            this.mProgressDialog.refreshView();
        } catch (Exception e) {
            e.printStackTrace();
            LoginHelper.setLoginStatus(false);
        }
    }

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void getSoftwareSettingsOutSchoolResult(boolean z, String str, String str2) {
        try {
            if (!this.mProgressDialog.isShowing()) {
                this.mProgressDialog.show();
            }
            if (z) {
                this.mProgressDialog.setMessage(getString(R.string.login_get_software_settings_success_out_school));
                ServerConfigInfo.setSoftwareConfig(str);
                checkLockSign();
                checkCloseHuaweiMenu();
                LogoHelper.setLoginLogo(MoHenApplication.moHenSelf.getSettingsLogo(), this.ivLogo);
                MoHenApplication.moHenSelf.setStudentLoginRange(1);
                if (DevicesModel.getDeviceStyle() == 0) {
                    this.mLoginHelper.getForbidActivityInfo();
                } else {
                    this.mLoginHelper.login();
                }
            } else {
                this.mProgressDialog.setMessage(getString(R.string.login_get_software_settings_fail_out_school));
                LoginHelper.setLoginStatus(false);
            }
            this.mProgressDialog.refreshView();
        } catch (Exception e) {
            e.printStackTrace();
            LoginHelper.setLoginStatus(false);
        }
    }

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void startGetForbidActivitys() {
        try {
            if (!this.mProgressDialog.isShowing()) {
                this.mProgressDialog.show();
            }
            this.mProgressDialog.setMessage(getString(R.string.login_start_get_forbid_activitys));
            this.mProgressDialog.refreshView();
        } catch (Exception e) {
            e.printStackTrace();
            LoginHelper.setLoginStatus(false);
        }
    }

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void getForbidActivitysResult(boolean z, String str, String str2) {
        try {
            if (!this.mProgressDialog.isShowing()) {
                this.mProgressDialog.show();
            }
            if (z) {
                this.mProgressDialog.setMessage(getString(R.string.login_get_forbid_activity_success));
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
                this.mLoginHelper.login();
            } else {
                this.mProgressDialog.setMessage(getString(R.string.login_get_forbid_activity_fail));
                LoginHelper.setLoginStatus(false);
            }
            this.mProgressDialog.refreshView();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void startLogin() {
        try {
            if (!this.mProgressDialog.isShowing()) {
                this.mProgressDialog.show();
            }
            this.mProgressDialog.setMessage(getString(R.string.login_start_login));
            this.mProgressDialog.refreshView();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void loginResult(boolean z, String str, String str2) {
        try {
            if (!this.mProgressDialog.isShowing()) {
                this.mProgressDialog.show();
            }
            if (z) {
                if (DevicesModel.getDeviceStyle() == 0) {
                    this.mProgressDialog.setMessage(getString(R.string.login_login_success));
                } else {
                    this.mProgressDialog.setMessage(getString(R.string.login_login_success_wait_control));
                }
                Log.d("johnson", "login result is " + str);
                readyLogin(str);
            } else {
                this.mProgressDialog.setMessage(getString(R.string.login_login_fail) + LatexConstant.Colon + str2);
                LoginHelper.setLoginStatus(false);
            }
            this.mProgressDialog.refreshView();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private class MyTextWatcher implements TextWatcher {
        private EditText etInput;

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public MyTextWatcher(EditText editText) {
            this.etInput = editText;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            Log.d("johnson", "afterTextChanged text is " + this.etInput.getText().toString());
            if (this.etInput.getId() == R.id.etDominInput) {
                MoHenApplication.moHenSelf.setVPNServerDomin(this.etInput.getText().toString());
            } else if (this.etInput.getId() == R.id.etAccountInput) {
                MoHenApplication.moHenSelf.setUserNumber(this.etInput.getText().toString());
            } else if (this.etInput.getId() == R.id.etPwdInput) {
                MoHenApplication.moHenSelf.setPasswrod(this.etInput.getText().toString());
            }
        }
    }
}
