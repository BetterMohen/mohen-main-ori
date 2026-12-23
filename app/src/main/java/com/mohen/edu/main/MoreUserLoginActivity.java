package com.mohen.edu.main;

import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.alibaba.fastjson.JSONArray;
import com.mohen.edu.control.service.IMyAidlInterface;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.core.ServerConfigInfo;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.NewCourse;
import com.mohen.edu.main.database.entity.NewPersonNoteBook;
import com.mohen.edu.main.database.entity.User;
import com.mohen.edu.main.login.LoginHelper;
import com.mohen.edu.main.phone.PhoneUtils;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.util.BroadcastUtil;
import com.mohen.edu.main.util.CFG;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.InputManagerUtil;
import com.mohen.edu.main.util.PasswordDialog;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.SecretUtil;
import com.mohen.edu.main.util.ServerException;
import com.mohen.edu.main.util.StringUtil;
import com.mohen.edu.main.util.VersionUtils;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class MoreUserLoginActivity extends BaseActivity implements LoginHelper.LoginCallback {
    public static final String SCHOOL_ID_KEY = "lingchuang";
    private AccountAdapter accountAdapter;
    private AutoCompleteTextView actAccount;
    private TextView btnLogin;
    private CheckBox cbAutoLogin;
    private EditText etPassword;
    private EditText etServer;
    private IMyAidlInterface iMyAidlInterface;
    private ImageView ivAccountArrow;
    private ImageView ivLogo;
    private ImageView ivPwdEye;
    private ImageView ivWifiIcon;
    private IntentFilter mFilter;
    private LoginHelper mLoginHelper;
    private DbManager mManager;
    private Dialog progressDialog;
    private LinearLayout rowAccount;
    private LinearLayout rowPassword;
    private LinearLayout rowServer;
    private TextView tvFooter;
    private TextView tvProgressStep;
    protected String[] storagePermission = {"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};
    private Handler handler = new Handler(Looper.getMainLooper());
    private boolean isLoginRunning = false;
    private List<String> accountList = new ArrayList();
    private int clickNumber = 0;
    private ServiceConnection serviceConnection = new ServiceConnection() { // from class: com.mohen.edu.main.MoreUserLoginActivity.16
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                MoreUserLoginActivity.this.mContext.unbindService(MoreUserLoginActivity.this.serviceConnection);
            }
            MoreUserLoginActivity.this.iMyAidlInterface = IMyAidlInterface.Stub.asInterface(iBinder);
            Log.d("johnson", "aidl sync bind service success");
            try {
                if (MoreUserLoginActivity.this.iMyAidlInterface != null) {
                    Log.d("johnson", "aidl sync will call syncCloudData");
                    MoreUserLoginActivity.this.iMyAidlInterface.syncCloudData();
                }
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Log.d("johnson", "aidl sync unbind service success");
            if (MoreUserLoginActivity.this.iMyAidlInterface != null) {
                MoreUserLoginActivity.this.iMyAidlInterface = null;
            }
        }
    };
    private BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.MoreUserLoginActivity.17
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().toString().equals(Configure.BroadcastKey.LING_CHUANG_ACTION_INIT_USER_OK)) {
                if (intent.getBooleanExtra("isOK", false)) {
                    if (MoreUserLoginActivity.this.tvProgressStep != null) {
                        MoreUserLoginActivity.this.tvProgressStep.setText(MoreUserLoginActivity.this.getString(R.string.login_login_success_control_login_success));
                    }
                    MoreUserLoginActivity.this.executeLogin(Configure.getCurLoginUserInfo());
                    return;
                } else {
                    if (MoreUserLoginActivity.this.tvProgressStep != null) {
                        MoreUserLoginActivity.this.tvProgressStep.setText(MoreUserLoginActivity.this.getString(R.string.login_login_success_control_login_fail));
                    }
                    LoginHelper.setLoginStatus(false);
                    return;
                }
            }
            if (intent.getAction().toString().equals(Configure.BroadcastKey.DEFINE_ACTION_USER_LOGIN_RESULT)) {
                if (intent.getBooleanExtra("success", false)) {
                    if (MoreUserLoginActivity.this.tvProgressStep != null) {
                        MoreUserLoginActivity.this.tvProgressStep.setText(MoreUserLoginActivity.this.getString(R.string.login_login_success_control_login_success));
                    }
                    MoreUserLoginActivity.this.executeLogin(Configure.getCurLoginUserInfo());
                } else {
                    LoginHelper.setLoginStatus(false);
                    String stringExtra = intent.getStringExtra("data");
                    if (MoreUserLoginActivity.this.tvProgressStep != null) {
                        MoreUserLoginActivity.this.tvProgressStep.setText(MoreUserLoginActivity.this.getString(R.string.login_login_success_control_login_fail) + LatexConstant.Colon + stringExtra);
                    }
                }
            }
        }
    };

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void hasLoadServerSettings() {
    }

    static /* synthetic */ int access$108(MoreUserLoginActivity moreUserLoginActivity) {
        int i = moreUserLoginActivity.clickNumber;
        moreUserLoginActivity.clickNumber = i + 1;
        return i;
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setFlags(1024, 1024);
        getWindow().setSoftInputMode(32);
        setContentView(R.layout.activity_more_user_login);
        MoHenApplication.moHenSelf.setmActivity(this);
        initViews();
        setupAccountInput();
        setupListeners();
        init();
        initBroadcast();
    }

    private void initViews() {
        this.ivWifiIcon = (ImageView) findViewById(R.id.ivWifiIcon);
        this.ivLogo = (ImageView) findViewById(R.id.ivLogo);
        this.etServer = (EditText) findViewById(R.id.etServer);
        this.actAccount = (AutoCompleteTextView) findViewById(R.id.actAccount);
        this.ivAccountArrow = (ImageView) findViewById(R.id.ivAccountArrow);
        this.etPassword = (EditText) findViewById(R.id.etPassword);
        this.ivPwdEye = (ImageView) findViewById(R.id.ivPwdEye);
        this.btnLogin = (TextView) findViewById(R.id.btnLogin);
        this.cbAutoLogin = (CheckBox) findViewById(R.id.cbAutoLogin);
        this.tvFooter = (TextView) findViewById(R.id.tvFooter);
        this.rowServer = (LinearLayout) findViewById(R.id.rowServer);
        this.rowAccount = (LinearLayout) findViewById(R.id.rowAccount);
        this.rowPassword = (LinearLayout) findViewById(R.id.rowPassword);
        View.OnFocusChangeListener onFocusChangeListener = new View.OnFocusChangeListener() { // from class: com.mohen.edu.main.MoreUserLoginActivity.1
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                MoreUserLoginActivity.this.updateRowHighlights();
            }
        };
        this.etServer.setOnFocusChangeListener(onFocusChangeListener);
        this.actAccount.setOnFocusChangeListener(onFocusChangeListener);
        this.etPassword.setOnFocusChangeListener(onFocusChangeListener);
    }

    private void init() {
        this.mLoginHelper = new LoginHelper(this, this);
        this.mManager = DbManager.getInstance(this);
        this.tvFooter.setText("墨痕教育 v" + VersionUtils.getVersionCode(this) + " © " + VersionUtils.getVersionName(this).replace("Foxconn", "Sign"));
        this.tvFooter.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.MoreUserLoginActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MoreUserLoginActivity.access$108(MoreUserLoginActivity.this);
                if (MoreUserLoginActivity.this.clickNumber < 10) {
                    if (MoreUserLoginActivity.this.clickNumber > 6) {
                        MoHenApplication.moHenSelf.showToast(MoreUserLoginActivity.this.getString(R.string.login_you_have_click_number, new Object[]{MoreUserLoginActivity.this.clickNumber + ""}));
                        return;
                    }
                    return;
                }
                new PasswordDialog(MoreUserLoginActivity.this, new PasswordDialog.InputCallback() { // from class: com.mohen.edu.main.MoreUserLoginActivity.2.1
                    @Override // com.mohen.edu.main.util.PasswordDialog.InputCallback
                    public void passwordWrong() {
                        Toast.makeText(MoreUserLoginActivity.this, MoreUserLoginActivity.this.getString(R.string.login_password_wrong), 1).show();
                        MoreUserLoginActivity.this.clickNumber = 0;
                    }

                    @Override // com.mohen.edu.main.util.PasswordDialog.InputCallback
                    public void passwordRight() {
                        MoreUserLoginActivity.this.clickNumber = 0;
                        MoreUserLoginActivity.this.startActivity(new Intent(MoreUserLoginActivity.this, (Class<?>) ControlVersionSettingsActivity.class));
                    }

                    @Override // com.mohen.edu.main.util.PasswordDialog.InputCallback
                    public void dialogCancel() {
                        MoreUserLoginActivity.this.clickNumber = 0;
                    }
                }).createSettingDialog();
            }
        });
        this.ivWifiIcon.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.MoreUserLoginActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MoreUserLoginActivity.this.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
            }
        });
    }

    private void initBroadcast() {
        IntentFilter intentFilter = new IntentFilter();
        this.mFilter = intentFilter;
        intentFilter.addAction(Configure.BroadcastKey.LOGO_CHANGED_SETTINGS_BROADCAST);
        this.mFilter.addAction(Configure.BroadcastKey.LING_CHUANG_ACTION_INIT_USER_OK);
        this.mFilter.addAction(Configure.BroadcastKey.DEFINE_ACTION_USER_LOGIN_RESULT);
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

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRowHighlights() {
        LinearLayout linearLayout = this.rowServer;
        boolean zHasFocus = hasFocus(this.etServer);
        int i = R.drawable.bg_login_input_focused;
        linearLayout.setBackgroundResource(zHasFocus ? R.drawable.bg_login_input_focused : R.drawable.bg_login_input);
        this.rowAccount.setBackgroundResource(hasFocus(this.actAccount) ? R.drawable.bg_login_input_focused : R.drawable.bg_login_input);
        LinearLayout linearLayout2 = this.rowPassword;
        if (!hasFocus(this.etPassword)) {
            i = R.drawable.bg_login_input;
        }
        linearLayout2.setBackgroundResource(i);
    }

    private boolean hasFocus(View view) {
        return view.hasFocus();
    }

    private void setupAccountInput() {
        if (new File(Configure.MOHEN_MORE_SHARE).exists()) {
            JSONArray array = JSONArray.parseArray(SecretUtil.decryptPassword(FileUtil.readSaveNumber(Configure.MOHEN_MORE_SHARE)));
            for (int i = 0; i < array.size(); i++) {
                this.accountList.add(array.getJSONObject(i).getString("number"));
            }
            if (array.size() > 0) {
                this.etServer.setText(array.getJSONObject(array.size() - 1).getString("domain"));
            }
        }
        AccountAdapter accountAdapter = new AccountAdapter(this, this.accountList);
        this.accountAdapter = accountAdapter;
        this.actAccount.setAdapter(accountAdapter);
        this.actAccount.setThreshold(1);
        this.actAccount.setDropDownBackgroundResource(R.drawable.bg_login_input);
    }

    private void setupListeners() {
        this.etServer.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.mohen.edu.main.MoreUserLoginActivity.4
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (!(keyEvent != null && keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66) && i != 5 && i != 0) {
                    return false;
                }
                MoreUserLoginActivity.this.moveToAccount();
                return true;
            }
        });
        this.actAccount.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.mohen.edu.main.MoreUserLoginActivity.5
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (!(keyEvent != null && keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 66) && i != 5 && i != 0) {
                    return false;
                }
                MoreUserLoginActivity.this.moveToPassword();
                return true;
            }
        });
        this.actAccount.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.mohen.edu.main.MoreUserLoginActivity.6
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                String item = MoreUserLoginActivity.this.accountAdapter.getItem(i);
                MoreUserLoginActivity.this.actAccount.setText(item);
                MoreUserLoginActivity.this.actAccount.setSelection(item.length());
                MoreUserLoginActivity.this.moveToPassword();
            }
        });
        this.etPassword.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.mohen.edu.main.MoreUserLoginActivity.7
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i != 6 && i != 2) {
                    return false;
                }
                InputMethodManager inputMethodManager = (InputMethodManager) MoreUserLoginActivity.this.getSystemService("input_method");
                if (inputMethodManager == null) {
                    return true;
                }
                inputMethodManager.hideSoftInputFromWindow(textView.getWindowToken(), 0);
                return true;
            }
        });
        this.ivPwdEye.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.MoreUserLoginActivity.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MoreUserLoginActivity.this.togglePasswordVisibility();
            }
        });
        this.ivAccountArrow.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.MoreUserLoginActivity.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MoreUserLoginActivity.this.actAccount.requestFocus();
                MoreUserLoginActivity.this.actAccount.showDropDown();
            }
        });
        this.ivLogo.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.MoreUserLoginActivity.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MoreUserLoginActivity.access$108(MoreUserLoginActivity.this);
                if (MoreUserLoginActivity.this.clickNumber < 10) {
                    if (MoreUserLoginActivity.this.clickNumber > 6) {
                        MoHenApplication.moHenSelf.showToast(MoreUserLoginActivity.this.getString(R.string.login_you_have_click_number, new Object[]{MoreUserLoginActivity.this.clickNumber + ""}));
                        return;
                    }
                    return;
                }
                new PasswordDialog(MoreUserLoginActivity.this, new PasswordDialog.InputCallback() { // from class: com.mohen.edu.main.MoreUserLoginActivity.10.1
                    @Override // com.mohen.edu.main.util.PasswordDialog.InputCallback
                    public void passwordWrong() {
                        Toast.makeText(MoreUserLoginActivity.this, MoreUserLoginActivity.this.getString(R.string.login_password_wrong), 1).show();
                        MoreUserLoginActivity.this.clickNumber = 0;
                    }

                    @Override // com.mohen.edu.main.util.PasswordDialog.InputCallback
                    public void passwordRight() {
                        MoreUserLoginActivity.this.clickNumber = 0;
                        MoreUserLoginActivity.this.startActivity(new Intent(MoreUserLoginActivity.this, (Class<?>) ManagerActivity.class));
                    }

                    @Override // com.mohen.edu.main.util.PasswordDialog.InputCallback
                    public void dialogCancel() {
                        MoreUserLoginActivity.this.clickNumber = 0;
                    }
                }).createSettingDialog();
            }
        });
        this.btnLogin.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.MoreUserLoginActivity.11
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MoreUserLoginActivity.this.isLoginRunning) {
                    return;
                }
                MoreUserLoginActivity.this.performLogin();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void moveToAccount() {
        this.actAccount.requestFocus();
        this.actAccount.setCursorVisible(true);
        if (this.actAccount.getText().length() > 0) {
            AutoCompleteTextView autoCompleteTextView = this.actAccount;
            autoCompleteTextView.setSelection(autoCompleteTextView.getText().length());
        }
        showKeyboardOn(this.actAccount);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void moveToPassword() {
        this.actAccount.dismissDropDown();
        this.etPassword.requestFocus();
        this.etPassword.setCursorVisible(true);
        if (this.etPassword.getText().length() > 0) {
            EditText editText = this.etPassword;
            editText.setSelection(editText.getText().length());
        }
        showKeyboardOn(this.etPassword);
    }

    private void showKeyboardOn(final View view) {
        view.post(new Runnable() { // from class: com.mohen.edu.main.MoreUserLoginActivity.12
            @Override // java.lang.Runnable
            public void run() {
                InputMethodManager inputMethodManager = (InputMethodManager) MoreUserLoginActivity.this.getSystemService("input_method");
                if (inputMethodManager == null || !view.hasFocus()) {
                    return;
                }
                inputMethodManager.showSoftInput(view, 1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void togglePasswordVisibility() {
        if (this.etPassword.getInputType() == 129) {
            this.etPassword.setInputType(145);
            this.ivPwdEye.setImageResource(android.R.drawable.ic_menu_view);
        } else {
            this.etPassword.setInputType(129);
            this.ivPwdEye.setImageResource(android.R.drawable.ic_menu_close_clear_cancel);
        }
        EditText editText = this.etPassword;
        editText.setSelection(editText.getText().length());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void performLogin() {
        if (this.etServer.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "请输入域名", 0).show();
            return;
        }
        if (this.actAccount.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "请输入或选择账号", 0).show();
            return;
        }
        if (this.etPassword.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "请输入密码", 0).show();
            return;
        }
        LoginHelper loginHelper = this.mLoginHelper;
        if (loginHelper != null) {
            loginHelper.saveMoreLoginInfo(this.etServer.getText().toString().trim(), this.actAccount.getText().toString().trim());
        }
        this.isLoginRunning = true;
        showProgressDialog();
        runLoginSteps();
    }

    private void showProgressDialog() {
        Dialog dialog = new Dialog(this);
        this.progressDialog = dialog;
        dialog.requestWindowFeature(1);
        this.progressDialog.setContentView(R.layout.dialog_login_progress);
        this.progressDialog.setCancelable(true);
        this.progressDialog.setCanceledOnTouchOutside(false);
        this.progressDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.mohen.edu.main.MoreUserLoginActivity.13
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                MoreUserLoginActivity.this.isLoginRunning = false;
                if (MoreUserLoginActivity.this.handler != null) {
                    MoreUserLoginActivity.this.handler.removeCallbacksAndMessages(null);
                }
                Toast.makeText(MoreUserLoginActivity.this, "登录已取消", 0).show();
            }
        });
        Window window = this.progressDialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setDimAmount(0.5f);
        }
        this.tvProgressStep = (TextView) this.progressDialog.findViewById(R.id.tvProgressStep);
        this.progressDialog.show();
    }

    private void dismissProgressDialog() {
        Dialog dialog = this.progressDialog;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.progressDialog.dismiss();
        this.progressDialog = null;
    }

    private void runLoginSteps() {
        checkOverlayPermission(new BaseActivity.OverlayPermissionCallback() { // from class: com.mohen.edu.main.MoreUserLoginActivity.14
            @Override // com.mohen.edu.main.BaseActivity.OverlayPermissionCallback
            public void permissionOk() {
            }

            @Override // com.mohen.edu.main.BaseActivity.OverlayPermissionCallback
            public void permissionFail() {
                Log.d("johnson", "未授权允许运行在其他应用上");
            }
        });
        if (DevicesModel.getDeviceStyle() == 34 && PhoneUtils.isTowSimCardExist(this)) {
            MoHenApplication.moHenSelf.showToast("系统插入了两张SIM卡，不允许登录");
            MoHenApplication.moHenSelf.executeLogout();
            return;
        }
        if (DevicesModel.isOurControlSystem()) {
            bindControlService();
        }
        LoginHelper loginHelper = this.mLoginHelper;
        if (loginHelper != null) {
            loginHelper.saveLoginInfo(this.etServer.getText().toString().trim(), this.actAccount.getText().toString().trim(), this.etPassword.getText().toString().trim(), MoHenApplication.moHenSelf.getRemember());
        }
        if (Build.VERSION.SDK_INT >= 23) {
            if (ContextCompat.checkSelfPermission(this, this.storagePermission[0]) != 0) {
                ActivityCompat.requestPermissions(this, this.storagePermission, 100);
                return;
            } else {
                doLogin();
                return;
            }
        }
        doLogin();
    }

    private void doLogin() {
        sureOverlayPermission();
        sureWriteSettingsPermission();
        new PermissionManager();
        PermissionManager.checkPermission(this, new PermissionManager.PermissionManagerCallback() { // from class: com.mohen.edu.main.MoreUserLoginActivity.15
            @Override // com.mohen.edu.main.util.PermissionManager.PermissionManagerCallback
            public void goOnDirect() {
                MoreUserLoginActivity.this.loginGoOn();
            }
        });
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

    /* JADX INFO: Access modifiers changed from: private */
    public void loginGoOn() {
        Log.d("johnson", "loginGoon");
        if (DevicesModel.getDeviceStyle() == 0 || DevicesModel.getDeviceStyle() == 10 || DevicesModel.getDeviceStyle() == 13) {
            try {
                this.mLoginHelper.saveLoginInfo(this.etServer.getText().toString().trim(), this.actAccount.getText().toString().trim(), this.etPassword.getText().toString().trim(), MoHenApplication.moHenSelf.getRemember());
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.mLoginHelper.executeLogin();
            return;
        }
        Log.d("johnson", "other devices");
        if (Build.VERSION.SDK_INT >= 23) {
            Log.d("johnson", "version M above");
            if (Settings.canDrawOverlays(this) && Settings.System.canWrite(this)) {
                try {
                    this.mLoginHelper.saveLoginInfo(this.etServer.getText().toString().trim(), this.actAccount.getText().toString().trim(), this.etPassword.getText().toString().trim(), MoHenApplication.moHenSelf.getRemember());
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                this.mLoginHelper.executeLogin();
                return;
            }
            Log.d("johnson", "no overlay permission");
            return;
        }
        try {
            this.mLoginHelper.saveLoginInfo(this.etServer.getText().toString().trim(), this.actAccount.getText().toString().trim(), this.etPassword.getText().toString().trim(), MoHenApplication.moHenSelf.getRemember());
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        this.mLoginHelper.executeLogin();
    }

    private void onLoginSuccess() {
        this.isLoginRunning = false;
        dismissProgressDialog();
        String strTrim = this.actAccount.getText().toString().trim();
        Toast.makeText(this, "登录成功: " + strTrim, 0).show();
        if (this.accountList.contains(strTrim)) {
            return;
        }
        this.accountList.add(strTrim);
        this.accountAdapter.notifyDataSetChanged();
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.isLoginRunning = false;
        this.handler.removeCallbacksAndMessages(null);
        dismissProgressDialog();
    }

    private class AccountAdapter extends ArrayAdapter<String> {
        AccountAdapter(Context context, List<String> list) {
            super(context, 0, list);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(final int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = LayoutInflater.from(getContext()).inflate(R.layout.item_account_dropdown, viewGroup, false);
            }
            String item = getItem(i);
            TextView textView = (TextView) view.findViewById(R.id.tvAccountName);
            ImageView imageView = (ImageView) view.findViewById(R.id.ivDeleteAccount);
            textView.setText(item);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.MoreUserLoginActivity.AccountAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    String item2 = AccountAdapter.this.getItem(i);
                    MoreUserLoginActivity.this.accountList.remove(item2);
                    if (MoreUserLoginActivity.this.mLoginHelper != null) {
                        MoreUserLoginActivity.this.mLoginHelper.removeMoreLoginInfo(item2);
                    }
                    AccountAdapter.this.notifyDataSetChanged();
                    MoreUserLoginActivity.this.actAccount.dismissDropDown();
                    Toast.makeText(MoreUserLoginActivity.this, "已删除账号: " + item2, 0).show();
                }
            });
            return view;
        }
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

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void startSyncIp() {
        TextView textView;
        if (this.isLoginRunning && (textView = this.tvProgressStep) != null) {
            textView.setText(getString(R.string.login_is_sync_ip));
        }
    }

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void syncIpResult(boolean z, String str, String str2) {
        try {
            if (z) {
                JSONObject jSONObject = new JSONObject(str);
                TextView textView = this.tvProgressStep;
                if (textView != null) {
                    textView.setText(getString(R.string.login_sync_ip_success));
                }
                String string = jSONObject.getString("ipset");
                String string2 = jSONObject.getString("wip");
                String string3 = jSONObject.getString("id");
                Log.d("johnson", "schoolIp is " + string + ",vpnIp is " + string2 + ",schoolId is " + string3);
                LoginHelper.saveSyncInfo(this, string, string2, string3);
                return;
            }
            TextView textView2 = this.tvProgressStep;
            if (textView2 != null) {
                textView2.setText(getString(R.string.login_sync_ip_fail) + LatexConstant.Colon + str2);
            }
            LoginHelper.setLoginStatus(false);
        } catch (Exception e) {
            e.printStackTrace();
            LoginHelper.setLoginStatus(false);
        }
    }

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void syncError() {
        Dialog dialog = this.progressDialog;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void startConnectServer() {
        TextView textView = this.tvProgressStep;
        if (textView != null) {
            textView.setText(getString(R.string.login_connect_server));
        }
    }

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void startConnectServerResult(boolean z, String str, String str2) {
        try {
            if (z) {
                TextView textView = this.tvProgressStep;
                if (textView != null) {
                    textView.setText(getString(R.string.login_connect_server_success));
                }
            } else if (MoHenApplication.moHenSelf.getVPNServerDomin().equals("")) {
                TextView textView2 = this.tvProgressStep;
                if (textView2 != null) {
                    textView2.setText(getString(R.string.login_fail_by_connect_server_fail_not_set_vpn));
                }
            } else {
                Intent intent = new Intent(this, (Class<?>) LoginChoiceActivity.class);
                intent.putExtra("loginOrSwitch", 0);
                startActivityForResult(intent, 0);
                Dialog dialog = this.progressDialog;
                if (dialog != null) {
                    dialog.dismiss();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void startGetSoftWareSettings() {
        TextView textView = this.tvProgressStep;
        if (textView != null) {
            textView.setText(getString(R.string.login_start_get_software_settings));
        }
    }

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void getSoftWareSettingsResult(boolean z, String str, String str2) {
        try {
            if (z) {
                TextView textView = this.tvProgressStep;
                if (textView != null) {
                    textView.setText(getString(R.string.login_get_software_settings_success));
                }
                ServerConfigInfo.setSoftwareConfig(str);
                checkCloseHuaweiMenu();
                if (DevicesModel.getDeviceStyle() == 0) {
                    this.mLoginHelper.getForbidActivityInfo();
                    return;
                } else {
                    this.mLoginHelper.login();
                    return;
                }
            }
            TextView textView2 = this.tvProgressStep;
            if (textView2 != null) {
                textView2.setText(getString(R.string.login_get_software_settings_fail));
            }
            LoginHelper.setLoginStatus(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void startGetSoftWareSettingsOutSchool() {
        TextView textView = this.tvProgressStep;
        if (textView != null) {
            textView.setText(getString(R.string.login_start_get_software_settings_out_school));
        }
    }

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void getSoftwareSettingsOutSchoolResult(boolean z, String str, String str2) {
        try {
            if (z) {
                TextView textView = this.tvProgressStep;
                if (textView != null) {
                    textView.setText(getString(R.string.login_get_software_settings_success_out_school));
                }
                ServerConfigInfo.setSoftwareConfig(str);
                checkCloseHuaweiMenu();
                MoHenApplication.moHenSelf.setStudentLoginRange(1);
                if (DevicesModel.getDeviceStyle() == 0) {
                    this.mLoginHelper.getForbidActivityInfo();
                    return;
                } else {
                    this.mLoginHelper.login();
                    return;
                }
            }
            TextView textView2 = this.tvProgressStep;
            if (textView2 != null) {
                textView2.setText(getString(R.string.login_get_software_settings_fail_out_school));
            }
            LoginHelper.setLoginStatus(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void startGetForbidActivitys() {
        TextView textView = this.tvProgressStep;
        if (textView != null) {
            textView.setText(getString(R.string.login_start_get_forbid_activitys));
        }
    }

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void getForbidActivitysResult(boolean z, String str, String str2) {
        try {
            if (z) {
                TextView textView = this.tvProgressStep;
                if (textView != null) {
                    textView.setText(getString(R.string.login_get_forbid_activity_success));
                }
                ArrayList arrayList = new ArrayList();
                org.json.JSONArray jSONArray = new org.json.JSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.getJSONObject(i).getString("cfg"));
                }
                this.mLoginHelper.login();
                return;
            }
            TextView textView2 = this.tvProgressStep;
            if (textView2 != null) {
                textView2.setText(getString(R.string.login_get_forbid_activity_fail));
            }
            LoginHelper.setLoginStatus(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void startLogin() {
        TextView textView = this.tvProgressStep;
        if (textView != null) {
            textView.setText(getString(R.string.login_start_login));
        }
    }

    @Override // com.mohen.edu.main.login.LoginHelper.LoginCallback
    public void loginResult(boolean z, String str, String str2) {
        try {
            Log.d("johnson", "loginResult~");
            if (z) {
                if (DevicesModel.getDeviceStyle() == 27) {
                    Log.d("johnson", "_HUAWEI_C5_BZT3");
                    Log.d("johnson", "control type is " + MoHenApplication.moHenSelf.getSharedPreferences().getString(MoHenApplication.CONTROL_TYPE, ""));
                    if (MoHenApplication.moHenSelf.isControlHand()) {
                        readyLogin(str);
                        return;
                    }
                    return;
                }
                if (DevicesModel.getDeviceStyle() == 0) {
                    TextView textView = this.tvProgressStep;
                    if (textView != null) {
                        textView.setText(getString(R.string.login_login_success));
                    }
                } else {
                    TextView textView2 = this.tvProgressStep;
                    if (textView2 != null) {
                        textView2.setText(getString(R.string.login_login_success_wait_control));
                    }
                }
                Log.d("johnson", "login result is " + str);
                readyLogin(str);
                return;
            }
            TextView textView3 = this.tvProgressStep;
            if (textView3 != null) {
                textView3.setText(getString(R.string.login_login_fail) + LatexConstant.Colon + str2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void readyLogin(String str) {
        Log.d("johnson", "readyLogin~");
        try {
            if (new JSONObject(str).getJSONObject("info").getInt("type") != 3) {
                TextView textView = this.tvProgressStep;
                if (textView != null) {
                    textView.setText(getString(R.string.login_info_parser_user_type_wrong));
                    return;
                }
                return;
            }
            initAllCourses(new JSONObject(str));
            Configure.setCurLoginUserInfo(new UserInfo(new JSONObject(str)));
            MoHenApplication.moHenSelf.setUserEncoderData(new JSONObject(str).getString(CFG.OTHER.DownLoadByToken.PARAM1));
            String strCheckUserInfoValidity = ServerException.checkUserInfoValidity(getResources(), Configure.getCurLoginUserInfo());
            if (strCheckUserInfoValidity.equals(ServerException.VALIDITY)) {
                if (DevicesModel.getDeviceStyle() != 5 && DevicesModel.getDeviceStyle() != 26 && DevicesModel.getDeviceStyle() != 27 && DevicesModel.getDeviceStyle() != 16 && DevicesModel.getDeviceStyle() != 21 && DevicesModel.getDeviceStyle() != 9 && DevicesModel.getDeviceStyle() != 22 && DevicesModel.getDeviceStyle() != 6 && DevicesModel.getDeviceStyle() != 7 && DevicesModel.getDeviceStyle() != 8 && DevicesModel.getDeviceStyle() != 28 && DevicesModel.getDeviceStyle() != 37 && DevicesModel.getDeviceStyle() != 31 && DevicesModel.getDeviceStyle() != 34 && DevicesModel.getDeviceStyle() != 38 && DevicesModel.getDeviceStyle() != 39 && DevicesModel.getDeviceStyle() != 41 && DevicesModel.getDeviceStyle() != 11 && DevicesModel.getDeviceStyle() != 23 && DevicesModel.getDeviceStyle() != 17 && DevicesModel.getDeviceStyle() != 19 && DevicesModel.getDeviceStyle() != 18 && DevicesModel.getDeviceStyle() != 20 && DevicesModel.getDeviceStyle() != 29 && DevicesModel.getDeviceStyle() != 30 && DevicesModel.getDeviceStyle() != 32 && DevicesModel.getDeviceStyle() != 36 && DevicesModel.getDeviceStyle() != 40 && DevicesModel.getDeviceStyle() != 45 && DevicesModel.getDeviceStyle() != 47 && DevicesModel.getDeviceStyle() != 33 && DevicesModel.getDeviceStyle() != 42 && DevicesModel.getDeviceStyle() != 46 && DevicesModel.getDeviceStyle() != 43 && DevicesModel.getDeviceStyle() != 49 && DevicesModel.getDeviceStyle() != 48) {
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
                    } else if (MoHenApplication.moHenSelf.isControlHand()) {
                        executeLogin(Configure.getCurLoginUserInfo());
                    }
                } else if (Configure.isNoControl) {
                    executeLogin(Configure.getCurLoginUserInfo());
                } else {
                    sendLoginBroadcastDefine();
                }
                TextView textView2 = this.tvProgressStep;
                if (textView2 != null) {
                    textView2.setText(getString(R.string.login_login_success_control_logining));
                    return;
                }
                return;
            }
            throw new Exception(strCheckUserInfoValidity);
        } catch (Exception e) {
            e.printStackTrace();
            LoginHelper.setLoginStatus(false);
        }
    }

    private void initAllCourses(JSONObject jSONObject) throws JSONException {
        Log.d("johnson", "initAllCourse " + jSONObject.toString());
        ArrayList arrayList = new ArrayList();
        org.json.JSONArray jSONArray = jSONObject.getJSONArray("subjects");
        Log.d("johnson", "initAllCourse array length is " + jSONArray.length());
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

    private void bindControlService() {
        Log.d("johnson", "aidl sync bind service");
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.mohen.edu.control", "com.mohen.edu.control.service.RegisterReceiverService"));
        this.mContext.bindService(intent, this.serviceConnection, 1);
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

    /* JADX INFO: Access modifiers changed from: private */
    public void executeLogin(UserInfo userInfo) {
        try {
            getContentResolver().delete(User.CONTENT_URI, null, null);
            ContentValues contentValues = new ContentValues();
            this.mLoginHelper.setUserInfo(contentValues, userInfo);
            getContentResolver().insert(User.CONTENT_URI, contentValues);
            contentValues.clear();
            Dialog dialog = this.progressDialog;
            if (dialog != null) {
                dialog.dismiss();
            }
            InputManagerUtil.checkSoftInput(this);
            MoHenApplication.moHenSelf.setUserExit(false);
            startMainActivity(1);
        } catch (Exception e) {
            e.printStackTrace();
            LoginHelper.setLoginStatus(false);
        }
    }

    private void startMainActivity(int i) {
        Intent intent = new Intent();
        intent.putExtra(LoginActivity.LAUNCHER_TYPE, i);
        intent.setClass(this, MoreUserLauncherActivity.class);
        startActivity(intent);
        finish();
        LoginHelper.setLoginStatus(false);
        Configure.setCurLoginUserInfo(null);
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
        String userClassName;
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
        intent.putExtra("domain", MoHenApplication.moHenSelf.getVPNServerDomin());
        intent.putExtra("stuName", Configure.getCurLoginUserInfo().getUserName());
        String userGrade = Configure.getCurLoginUserInfo().getUserGrade();
        if (StringUtil.isNumber(userGrade)) {
            userClassName = StringUtil.getGradeText(Integer.parseInt(userGrade)) + Configure.getCurLoginUserInfo().getUserClassName();
        } else {
            userClassName = getMyInfo().getUserClassName();
        }
        intent.putExtra("className", userClassName);
        Log.d("johnson", "~~~~send control domain is " + MoHenApplication.moHenSelf.getVPNServerDomin() + ", clsName is " + userClassName);
        sendBroadcast(intent);
    }
}
