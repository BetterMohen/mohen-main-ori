package com.mohen.edu.main;

import android.app.csdk.CSDKManager;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.alibaba.fastjson.JSONObject;
import com.downloader.Error;
import com.downloader.OnDownloadListener;
import com.downloader.OnProgressListener;
import com.downloader.PRDownloader;
import com.downloader.Progress;
import com.downloader.utils.Utils;
import com.itextpdf.text.pdf.PdfBoolean;
import com.knc.superhramanager.SuperHRAManager;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.client.MoHenHttpClient;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.login.LoginHelper;
import com.mohen.edu.main.phone.PhoneHelper;
import com.mohen.edu.main.phone.PhoneUtils;
import com.mohen.edu.main.server.CorrectWifiService;
import com.mohen.edu.main.server.ForbidActivityService;
import com.mohen.edu.main.util.CFG;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.IntentUtil;
import com.mohen.edu.main.util.M10Utils;
import com.mohen.edu.main.util.MD5Utils;
import com.mohen.edu.main.util.PostUtils;
import com.mohen.edu.main.util.SystemPropertiesUtil;
import com.mohen.edu.main.util.UpgradeConfig;
import com.mohen.edu.main.util.UriUtils;
import com.mohen.edu.main.util.VersionUtils;
import java.io.File;
import org.apache.commons.lang.time.DateUtils;

/* JADX INFO: loaded from: classes.dex */
public class ManagerActivity extends BaseActivity implements PostUtils.ExecutePostResult {
    private Button btnBindSimInfo;
    private Button btnCheckControlUpdate;
    private Button btnCheckMainUpdate;
    private Button btnClearPhoneIccid;
    private Button btnClearPhoneIccid2;
    private Button btnControlApplicationSettings;
    private Button btnControlCategary;
    private Button btnControlManager;
    private Button btnControlSettings;
    private Button btnControlStore;
    private Button btnEnterApplicationSettings;
    private Button btnEnterSettings;
    private Button btnHuaweiModifyDomin;
    private Button btnHuaweiModifyServerIp;
    private Button btnHuaweiModifyUserNumber;
    private Button btnHuaweiRestoreLoginStatus;
    private Button btnHuaweiSureInputUserNumber;
    private Button btnHuaweiSureModifyDomin;
    private Button btnHuaweiSureModifyServerIp;
    private Button btnLookBattery;
    private Button btnModifyDomin;
    private Button btnModifyServerIp;
    private Button btnModifyUserNumber;
    private Button btnNote;
    private Button btnRestoreLoginStatus;
    private Button btnSubmitLog;
    private Button btnSureInputUserNumber;
    private Button btnSureModifyDomin;
    private Button btnSureModifyServerIp;
    private CSDKManager csdkManager;
    private EditText etHuaweiInputDomin;
    private EditText etHuaweiInputServerIp;
    private EditText etHuaweiInputUserNumber;
    private EditText etInputDomin;
    private EditText etInputServerIp;
    private EditText etInputUserNumber;
    private LinearLayout llCommonSettings;
    private LinearLayout llHuaweiSettings;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.ManagerActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                MoHenApplication.moHenSelf.showToast((String) message.obj);
            } else if (message.what == -1) {
                MoHenApplication.moHenSelf.showToast((String) message.obj);
            }
        }
    };
    private PhoneHelper mPhoneHelper;
    private PostUtils mPostUtils;
    private SuperHRAManager mSuperHRAManager;
    private ProgressBar pbMainProgress;
    private RadioButton rb30;
    private RadioButton rb300;
    private RadioButton rb60;
    private RadioButton rb600;
    private RadioButton rbAlways;
    private RadioButton rbClose;
    private RadioButton rbCloseWifiManager;
    private RadioButton rbMulti;
    private RadioButton rbNotSupportHand;
    private RadioButton rbOpen;
    private RadioButton rbOpenWifiManager;
    private RadioButton rbSingle;
    private RadioButton rbSupportHand;
    private RadioGroup rgGroupLauncher;
    private RadioGroup rgSetScreenTimeout;
    private RadioGroup rgWifiControl;
    private TextView tvControlVersion;
    private TextView tvCurrentActualUrl;
    private TextView tvMainDesc;
    private TextView tvMainVersion;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_manager_layout);
        initView();
        init();
    }

    private void init() {
        if (DevicesModel.getDeviceStyle() == 42) {
            this.csdkManager = new CSDKManager(this);
        } else if (DevicesModel.getDeviceStyle() == 46) {
            this.mSuperHRAManager = new SuperHRAManager(this);
        }
        if (DevicesModel.isBelongHuaWeiSeries()) {
            this.llHuaweiSettings.setVisibility(0);
            this.llCommonSettings.setVisibility(8);
            this.btnHuaweiModifyDomin.setVisibility(0);
            this.etHuaweiInputDomin.setVisibility(0);
            this.btnHuaweiModifyServerIp.setVisibility(0);
            this.etHuaweiInputServerIp.setVisibility(0);
            this.btnHuaweiModifyUserNumber.setVisibility(0);
            this.etHuaweiInputUserNumber.setVisibility(0);
            this.rbNotSupportHand.setVisibility(0);
            this.rbSupportHand.setVisibility(0);
        } else {
            this.llCommonSettings.setVisibility(0);
            this.llHuaweiSettings.setVisibility(8);
        }
        PostUtils postUtils = new PostUtils();
        this.mPostUtils = postUtils;
        postUtils.setExecutePostResult(this);
        PhoneHelper phoneHelper = new PhoneHelper(this);
        this.mPhoneHelper = phoneHelper;
        phoneHelper.setPhoneUtilCallback(new PhoneHelper.PhoneUtilCallback() { // from class: com.mohen.edu.main.ManagerActivity.2
            @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
            public void getIMEIAccountResult(boolean z, String str) {
            }

            @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
            public void getMyPhoneICCID(boolean z, String str) {
            }

            @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
            public void hasSetIMEI(boolean z, String str) {
            }

            @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
            public void updatePhoneInfoFail(String str) {
            }

            @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
            public void updatePhoneInfoSuccess() {
            }

            @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
            public void setIMEIResult(boolean z, String str) {
                if (z) {
                    Toast.makeText(ManagerActivity.this, "设置SIM卡绑定用户成功", 0).show();
                } else {
                    Toast.makeText(ManagerActivity.this, "设置SIM卡绑定用户失败:" + str, 0).show();
                }
            }

            @Override // com.mohen.edu.main.phone.PhoneHelper.PhoneUtilCallback
            public void clearPhoneIccidInfo(boolean z, String str) {
                if (z) {
                    MoHenApplication.moHenSelf.showToast("清除绑定的SIM卡信息成功");
                } else {
                    MoHenApplication.moHenSelf.showToast("清除绑定的SIM卡信息失败：" + str);
                }
            }
        });
    }

    private void initView() {
        this.llCommonSettings = (LinearLayout) findViewById(R.id.llCommonSettings);
        this.llHuaweiSettings = (LinearLayout) findViewById(R.id.llHuaweiSettings);
        this.btnModifyDomin = (Button) findViewById(R.id.btnModifyDomin);
        this.etInputDomin = (EditText) findViewById(R.id.etInputDomin);
        if (!MoHenApplication.moHenSelf.getVPNServerDomin().equalsIgnoreCase("")) {
            this.etInputDomin.setText(MoHenApplication.moHenSelf.getVPNServerDomin());
        }
        this.btnSureModifyDomin = (Button) findViewById(R.id.btnSureModifyDomin);
        this.btnModifyServerIp = (Button) findViewById(R.id.btnModifyServerIp);
        this.etInputServerIp = (EditText) findViewById(R.id.etInputServerIp);
        if (!MoHenApplication.moHenSelf.getServerAddressPrelude().equals("")) {
            this.etInputServerIp.setText(MoHenApplication.moHenSelf.getServerAddressPrelude().replace("http://", ""));
        }
        this.btnSureModifyServerIp = (Button) findViewById(R.id.btnSureModifyServerIp);
        this.btnModifyUserNumber = (Button) findViewById(R.id.btnModifyUserNumber);
        this.etInputUserNumber = (EditText) findViewById(R.id.etInputUserNumber);
        if (!MoHenApplication.moHenSelf.getUserNumber().equals("")) {
            this.etInputUserNumber.setText(MoHenApplication.moHenSelf.getUserNumber());
        }
        LoginHelper.enableEditText(this.etInputUserNumber);
        LoginHelper.enableEditText(this.etInputServerIp);
        this.btnSureInputUserNumber = (Button) findViewById(R.id.btnSureModifyUserNumber);
        this.btnEnterApplicationSettings = (Button) findViewById(R.id.btnEnterApplicationSettings);
        this.btnEnterSettings = (Button) findViewById(R.id.btnEnterSettings);
        this.btnRestoreLoginStatus = (Button) findViewById(R.id.btnRestoreLoginStatus);
        this.btnModifyDomin.setOnClickListener(this);
        this.btnSureModifyDomin.setOnClickListener(this);
        this.btnModifyServerIp.setOnClickListener(this);
        this.btnSureModifyServerIp.setOnClickListener(this);
        this.btnModifyUserNumber.setOnClickListener(this);
        this.btnSureInputUserNumber.setOnClickListener(this);
        this.btnEnterApplicationSettings.setOnClickListener(this);
        this.btnEnterSettings.setOnClickListener(this);
        this.btnRestoreLoginStatus.setOnClickListener(this);
        this.rgWifiControl = (RadioGroup) findViewById(R.id.rgWifiControl);
        this.rbOpen = (RadioButton) findViewById(R.id.rbOpen);
        this.rbClose = (RadioButton) findViewById(R.id.rbClose);
        this.rbOpen.setOnCheckedChangeListener(new MyOnCheckChangedListener());
        this.rbClose.setOnCheckedChangeListener(new MyOnCheckChangedListener());
        this.rgSetScreenTimeout = (RadioGroup) findViewById(R.id.rgSetScreenTimeout);
        this.rb30 = (RadioButton) findViewById(R.id.rb30);
        this.rb60 = (RadioButton) findViewById(R.id.rb60);
        this.rb300 = (RadioButton) findViewById(R.id.rb300);
        this.rb600 = (RadioButton) findViewById(R.id.rb600);
        this.rbAlways = (RadioButton) findViewById(R.id.rbOn);
        this.rb30.setOnCheckedChangeListener(new MyOnCheckChangedListener());
        this.rb60.setOnCheckedChangeListener(new MyOnCheckChangedListener());
        this.rb300.setOnCheckedChangeListener(new MyOnCheckChangedListener());
        this.rb600.setOnCheckedChangeListener(new MyOnCheckChangedListener());
        this.rbAlways.setOnCheckedChangeListener(new MyOnCheckChangedListener());
        this.btnHuaweiModifyDomin = (Button) findViewById(R.id.btnHuaweiModifyDomin);
        this.etHuaweiInputDomin = (EditText) findViewById(R.id.etHuaweiInputDomin);
        if (!MoHenApplication.moHenSelf.getVPNServerDomin().equalsIgnoreCase("")) {
            this.etHuaweiInputDomin.setText(MoHenApplication.moHenSelf.getVPNServerDomin());
        }
        this.btnHuaweiSureModifyDomin = (Button) findViewById(R.id.btnHuaweiSureModifyDomin);
        this.btnHuaweiModifyServerIp = (Button) findViewById(R.id.btnHuaweiModifyServerIp);
        this.etHuaweiInputServerIp = (EditText) findViewById(R.id.etHuaweiInputServerIp);
        if (!MoHenApplication.moHenSelf.getServerAddressPrelude().equals("")) {
            this.etHuaweiInputServerIp.setText(MoHenApplication.moHenSelf.getServerAddressPrelude().replace("http://", ""));
        }
        this.btnHuaweiSureModifyServerIp = (Button) findViewById(R.id.btnHuaweiSureModifyServerIp);
        this.btnHuaweiModifyUserNumber = (Button) findViewById(R.id.btnHuaweiModifyUserNumber);
        this.etHuaweiInputUserNumber = (EditText) findViewById(R.id.etHuaweiInputUserNumber);
        if (!MoHenApplication.moHenSelf.getUserNumber().equals("")) {
            this.etHuaweiInputUserNumber.setText(MoHenApplication.moHenSelf.getUserNumber());
        }
        LoginHelper.enableEditText(this.etHuaweiInputServerIp);
        LoginHelper.enableEditText(this.etHuaweiInputUserNumber);
        this.btnHuaweiSureInputUserNumber = (Button) findViewById(R.id.btnHuaweiSureModifyUserNumber);
        this.btnControlStore = (Button) findViewById(R.id.btnControlStore);
        this.btnControlSettings = (Button) findViewById(R.id.btnControlSettings);
        this.btnControlApplicationSettings = (Button) findViewById(R.id.btnControlApplicationSettings);
        this.btnControlCategary = (Button) findViewById(R.id.btnControlCategary);
        this.btnControlManager = (Button) findViewById(R.id.btnControlManager);
        this.btnHuaweiRestoreLoginStatus = (Button) findViewById(R.id.btnHuaweiRestoreLoginStatus);
        this.btnHuaweiModifyDomin.setOnClickListener(this);
        this.btnHuaweiSureModifyDomin.setOnClickListener(this);
        this.btnHuaweiModifyServerIp.setOnClickListener(this);
        this.btnHuaweiSureModifyServerIp.setOnClickListener(this);
        this.btnHuaweiModifyUserNumber.setOnClickListener(this);
        this.btnHuaweiSureInputUserNumber.setOnClickListener(this);
        this.btnControlStore.setOnClickListener(this);
        this.btnControlSettings.setOnClickListener(this);
        this.btnControlApplicationSettings.setOnClickListener(this);
        this.btnControlCategary.setOnClickListener(this);
        this.btnControlManager.setOnClickListener(this);
        this.btnHuaweiRestoreLoginStatus.setOnClickListener(this);
        this.rbNotSupportHand = (RadioButton) findViewById(R.id.rbNotSupportHand);
        this.rbSupportHand = (RadioButton) findViewById(R.id.rbSupportHand);
        if (MoHenApplication.moHenSelf.getFunctionSetManualHand() == 1) {
            this.rbSupportHand.setChecked(true);
        } else {
            this.rbNotSupportHand.setChecked(true);
        }
        this.rbNotSupportHand.setOnCheckedChangeListener(new MyOnCheckChangedListener());
        this.rbSupportHand.setOnCheckedChangeListener(new MyOnCheckChangedListener());
        this.etInputDomin.setVisibility(8);
        this.btnSureModifyDomin.setVisibility(8);
        this.etInputServerIp.setVisibility(8);
        this.btnSureModifyServerIp.setVisibility(8);
        this.etInputUserNumber.setVisibility(8);
        this.btnSureInputUserNumber.setVisibility(8);
        this.etHuaweiInputDomin.setVisibility(8);
        this.btnHuaweiModifyDomin.setVisibility(8);
        this.etHuaweiInputServerIp.setVisibility(8);
        this.btnHuaweiModifyServerIp.setVisibility(8);
        this.etHuaweiInputUserNumber.setVisibility(8);
        this.btnHuaweiModifyUserNumber.setVisibility(8);
        this.rbNotSupportHand.setVisibility(8);
        this.rbSupportHand.setVisibility(8);
        Button button = (Button) findViewById(R.id.btnClearPhoneIccid);
        this.btnClearPhoneIccid = button;
        button.setOnClickListener(this);
        Button button2 = (Button) findViewById(R.id.btnBindSimInfo);
        this.btnBindSimInfo = button2;
        button2.setOnClickListener(this);
        Button button3 = (Button) findViewById(R.id.btnClearPhoneIccid2);
        this.btnClearPhoneIccid2 = button3;
        button3.setOnClickListener(this);
        if (DevicesModel.getDeviceStyle() == 34) {
            this.btnClearPhoneIccid.setVisibility(0);
            this.btnBindSimInfo.setVisibility(0);
            this.btnClearPhoneIccid2.setVisibility(0);
        } else {
            this.btnClearPhoneIccid.setVisibility(8);
            this.btnBindSimInfo.setVisibility(8);
            this.btnClearPhoneIccid2.setVisibility(8);
        }
        Button button4 = (Button) findViewById(R.id.btnSubmitLog);
        this.btnSubmitLog = button4;
        button4.setOnClickListener(this);
        Button button5 = (Button) findViewById(R.id.btnLookBattery);
        this.btnLookBattery = button5;
        button5.setOnClickListener(this);
        Button button6 = (Button) findViewById(R.id.btnNote);
        this.btnNote = button6;
        button6.setOnClickListener(this);
        if (MoHenApplication.moHenSelf.getFunctionWifi().equals("")) {
            this.rgWifiControl.setVisibility(8);
        } else {
            this.rgWifiControl.setVisibility(0);
        }
        this.rbOpenWifiManager = (RadioButton) findViewById(R.id.rbOpenManagerWifi);
        this.rbCloseWifiManager = (RadioButton) findViewById(R.id.rbCloseManagerWifi);
        this.rbOpenWifiManager.setOnCheckedChangeListener(new MyOnCheckChangedListener());
        this.rbCloseWifiManager.setOnCheckedChangeListener(new MyOnCheckChangedListener());
        this.rgGroupLauncher = (RadioGroup) findViewById(R.id.rgGroupLauncher);
        this.rbSingle = (RadioButton) findViewById(R.id.rbSingle);
        this.rbMulti = (RadioButton) findViewById(R.id.rbMulti);
        Log.d("johnson", "userQuaType is " + MoHenApplication.moHenSelf.getSharedPreferences().getString(MoHenApplication.USER_QUA_TYPE, MoHenApplication.USER_QUA_TYPE_SINGLE));
        if (MoHenApplication.moHenSelf.isUserQuaTypeSingle()) {
            this.rbSingle.setChecked(true);
        } else if (MoHenApplication.moHenSelf.isUserQuaTypeMulti()) {
            this.rbMulti.setChecked(true);
        }
        this.rgGroupLauncher.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.mohen.edu.main.ManagerActivity.3
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                if (i == R.id.rbSingle) {
                    Log.d("johnson", "set user qua type is single");
                    MoHenApplication.moHenSelf.getSharedEditor().putString(MoHenApplication.USER_QUA_TYPE, MoHenApplication.USER_QUA_TYPE_SINGLE).commit();
                } else if (i == R.id.rbMulti) {
                    Log.d("johnson", "set user qua type is multi");
                    MoHenApplication.moHenSelf.getSharedEditor().putString(MoHenApplication.USER_QUA_TYPE, MoHenApplication.USER_QUA_TYPE_MULTI).commit();
                }
                ManagerActivity.this.startActivity(new Intent(ManagerActivity.this, (Class<?>) CommonMainActivity.class));
                ManagerActivity.this.finish();
            }
        });
        Button button7 = (Button) findViewById(R.id.btnCheckMainUpdate);
        this.btnCheckMainUpdate = button7;
        button7.setOnClickListener(this);
        TextView textView = (TextView) findViewById(R.id.tvMainVersion);
        this.tvMainVersion = textView;
        textView.setText("版本号：" + VersionUtils.getVersionCode(this) + "");
        this.pbMainProgress = (ProgressBar) findViewById(R.id.pbMainProgress);
        this.tvMainDesc = (TextView) findViewById(R.id.tvMainDesc);
        this.tvCurrentActualUrl = (TextView) findViewById(R.id.tvCurrentActualUrl);
        Button button8 = (Button) findViewById(R.id.btnCheckControlUpdate);
        this.btnCheckControlUpdate = button8;
        button8.setOnClickListener(this);
        this.tvControlVersion = (TextView) findViewById(R.id.tvControlVersion);
    }

    private class MyOnCheckChangedListener implements CompoundButton.OnCheckedChangeListener {
        private MyOnCheckChangedListener() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.getId() == R.id.rbOpen) {
                if (z) {
                    Log.d("johnson", "open switch wifi");
                    return;
                }
                return;
            }
            if (compoundButton.getId() == R.id.rbClose) {
                if (z) {
                    Log.d("johnson", "close switch wifi");
                    ManagerActivity.this.sendBroadcast(new Intent(CorrectWifiService.BROADCAST_TEMP_CLOSE));
                    return;
                }
                return;
            }
            if (compoundButton.getId() == R.id.rb30) {
                if (z) {
                    Settings.System.putInt(ManagerActivity.this.getContentResolver(), "screen_off_timeout", 30000);
                    return;
                }
                return;
            }
            if (compoundButton.getId() == R.id.rb60) {
                if (z) {
                    Settings.System.putInt(ManagerActivity.this.getContentResolver(), "screen_off_timeout", DateUtils.MILLIS_IN_MINUTE);
                    return;
                }
                return;
            }
            if (compoundButton.getId() == R.id.rb300) {
                if (z) {
                    Settings.System.putInt(ManagerActivity.this.getContentResolver(), "screen_off_timeout", 300000);
                    return;
                }
                return;
            }
            if (compoundButton.getId() == R.id.rb600) {
                if (z) {
                    Settings.System.putInt(ManagerActivity.this.getContentResolver(), "screen_off_timeout", 600000);
                    return;
                }
                return;
            }
            if (compoundButton.getId() == R.id.rbOn) {
                if (z) {
                    Settings.System.putInt(ManagerActivity.this.getContentResolver(), "screen_off_timeout", Integer.MAX_VALUE);
                    return;
                }
                return;
            }
            if (compoundButton.getId() == R.id.rbNotSupportHand) {
                if (z) {
                    MoHenApplication.moHenSelf.setFunctionSetManualHand(0);
                    return;
                }
                return;
            }
            if (compoundButton.getId() == R.id.rbSupportHand) {
                if (z) {
                    MoHenApplication.moHenSelf.setFunctionSetManualHand(1);
                }
            } else if (compoundButton.getId() == R.id.rbOpenManagerWifi) {
                if (z) {
                    MoHenApplication.moHenSelf.setFunctionWifiManager(true);
                }
            } else if (compoundButton.getId() == R.id.rbCloseManagerWifi && z) {
                MoHenApplication.moHenSelf.setFunctionWifiManager(false);
                MoHenApplication.moHenSelf.setFunctionWifiManagerWifiTimes(0);
            }
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        int id = view.getId();
        switch (id) {
            case R.id.btnBindSimInfo /* 2131230825 */:
                bindSimInfo();
                break;
            case R.id.btnCheckMainUpdate /* 2131230836 */:
                String actualAddressPreURL = ImportantUrl.getActualAddressPreURL();
                if (actualAddressPreURL == null || actualAddressPreURL.trim().equals("")) {
                    this.tvMainDesc.setText("未保存学校后台访问地址，无法检查版本更新");
                } else {
                    this.tvCurrentActualUrl.setText("当前访问地址：" + actualAddressPreURL);
                    checkMainUpgrade();
                    this.tvMainDesc.setVisibility(0);
                    this.pbMainProgress.setVisibility(0);
                    this.tvMainDesc.setText("开始检查主程序更新...");
                }
                break;
            case R.id.btnLookBattery /* 2131230902 */:
                startActivity(new Intent(this, (Class<?>) BatteryInfoActivity.class));
                break;
            case R.id.btnNote /* 2131230915 */:
                Log.d("johnson", "click btnNote");
                startActivity(new Intent(this, (Class<?>) NoteRestoreActivity.class));
                break;
            case R.id.btnRestoreLoginStatus /* 2131230929 */:
                LoginHelper.setLoginStatus(false);
                break;
            case R.id.btnSubmitLog /* 2131230948 */:
                submitLog();
                break;
            default:
                switch (id) {
                    case R.id.btnClearPhoneIccid /* 2131230842 */:
                        clearBindSimInfo();
                        break;
                    case R.id.btnClearPhoneIccid2 /* 2131230843 */:
                        clearBindSimInfo2();
                        break;
                    default:
                        switch (id) {
                            case R.id.btnControlApplicationSettings /* 2131230847 */:
                                Intent intent = new Intent("com.android.settings");
                                ComponentName componentName = new ComponentName("com.android.settings", "com.android.settings.Settings$ManageApplicationsActivity");
                                intent.setFlags(268435456);
                                intent.setComponent(componentName);
                                startActivity(intent);
                                break;
                            case R.id.btnControlCategary /* 2131230848 */:
                                IntentUtil.startIntentByPackageName(this, "com.android.launcher3");
                                break;
                            case R.id.btnControlManager /* 2131230849 */:
                                if (Build.VERSION.SDK_INT >= 28) {
                                    Intent intent2 = new Intent(Configure.BroadcastKey.LING_CHUANG_ACTION_OPEN_ADMIN);
                                    intent2.setPackage("com.android.launcher3");
                                    sendBroadcast(intent2);
                                } else {
                                    sendBroadcast(new Intent(Configure.BroadcastKey.LING_CHUANG_ACTION_OPEN_ADMIN));
                                }
                                break;
                            case R.id.btnControlSettings /* 2131230850 */:
                                IntentUtil.startIntentByPackageName(this, "com.android.settings");
                                break;
                            case R.id.btnControlStore /* 2131230851 */:
                                IntentUtil.startIntentByPackageName(this, "com.ndwill.swd.appstore");
                                break;
                            default:
                                switch (id) {
                                    case R.id.btnEnterApplicationSettings /* 2131230857 */:
                                        if (DevicesModel.getDeviceStyle() == 0 && MoHenApplication.isServiceWork(this, "com.mohen.edu.main.server.ForbidActivityService")) {
                                            stopService(new Intent(this, (Class<?>) ForbidActivityService.class));
                                        }
                                        try {
                                            if (DevicesModel.getDeviceStyle() == 7) {
                                                Intent intent3 = new Intent();
                                                intent3.addFlags(268435456);
                                                intent3.setAction("android.settings.MANAGE_ALL_APPLICATIONS_SETTINGS");
                                                startActivity(intent3);
                                            } else {
                                                Intent intent4 = new Intent("com.android.settings");
                                                ComponentName componentName2 = new ComponentName("com.android.settings", "com.android.settings.Settings$ManageApplicationsActivity");
                                                intent4.setFlags(268435456);
                                                intent4.setComponent(componentName2);
                                                startActivity(intent4);
                                            }
                                        } catch (Exception e) {
                                            e.printStackTrace();
                                            return;
                                        }
                                        break;
                                    case R.id.btnEnterSettings /* 2131230858 */:
                                        startActivity(new Intent("android.settings.WIFI_SETTINGS"));
                                        break;
                                    default:
                                        switch (id) {
                                            case R.id.btnHuaweiModifyDomin /* 2131230864 */:
                                                this.etHuaweiInputDomin.setVisibility(0);
                                                this.btnHuaweiSureModifyDomin.setVisibility(0);
                                                break;
                                            case R.id.btnHuaweiModifyServerIp /* 2131230865 */:
                                                this.etHuaweiInputServerIp.setVisibility(0);
                                                this.btnHuaweiSureModifyServerIp.setVisibility(0);
                                                break;
                                            case R.id.btnHuaweiModifyUserNumber /* 2131230866 */:
                                                this.etHuaweiInputUserNumber.setVisibility(0);
                                                this.btnHuaweiSureInputUserNumber.setVisibility(0);
                                                break;
                                            case R.id.btnHuaweiRestoreLoginStatus /* 2131230867 */:
                                                LoginHelper.setLoginStatus(false);
                                                break;
                                            case R.id.btnHuaweiSureModifyDomin /* 2131230868 */:
                                                MoHenApplication.moHenSelf.setVPNServerDomin(this.etHuaweiInputDomin.getText().toString().trim());
                                                MoHenApplication.moHenSelf.showToast("管理员修改域名成功");
                                                break;
                                            case R.id.btnHuaweiSureModifyServerIp /* 2131230869 */:
                                                MoHenApplication.moHenSelf.setServerAddressPrelude("http://" + this.etHuaweiInputServerIp.getText().toString().trim());
                                                MoHenApplication.moHenSelf.setVPNServerAddressPrelude("");
                                                LoginHelper.setManagerSetServerIp(true);
                                                MoHenApplication.moHenSelf.showToast("管理员修改后台地址成功");
                                                break;
                                            case R.id.btnHuaweiSureModifyUserNumber /* 2131230870 */:
                                                MoHenApplication.moHenSelf.setUserNumber(this.etHuaweiInputUserNumber.getText().toString().trim());
                                                MoHenApplication.moHenSelf.showToast("管理员修改用户账号成功");
                                                break;
                                            default:
                                                switch (id) {
                                                    case R.id.btnModifyDomin /* 2131230906 */:
                                                        this.etInputDomin.setVisibility(0);
                                                        this.etInputDomin.setClickable(true);
                                                        this.btnSureModifyDomin.setVisibility(0);
                                                        break;
                                                    case R.id.btnModifyServerIp /* 2131230907 */:
                                                        this.etInputServerIp.setVisibility(0);
                                                        this.etInputServerIp.setClickable(true);
                                                        this.btnSureModifyServerIp.setVisibility(0);
                                                        break;
                                                    case R.id.btnModifyUserNumber /* 2131230908 */:
                                                        this.etInputUserNumber.setVisibility(0);
                                                        this.btnSureInputUserNumber.setVisibility(0);
                                                        break;
                                                    default:
                                                        switch (id) {
                                                            case R.id.btnSureModifyDomin /* 2131230950 */:
                                                                MoHenApplication.moHenSelf.setVPNServerDomin(this.etInputDomin.getText().toString().trim());
                                                                MoHenApplication.moHenSelf.showToast("管理员修改域名成功");
                                                                break;
                                                            case R.id.btnSureModifyServerIp /* 2131230951 */:
                                                                MoHenApplication.moHenSelf.setServerAddressPrelude("http://" + this.etInputServerIp.getText().toString().trim());
                                                                MoHenApplication.moHenSelf.setVPNServerAddressPrelude("");
                                                                LoginHelper.setManagerSetServerIp(true);
                                                                MoHenApplication.moHenSelf.showToast("管理员修改后台地址成功");
                                                                break;
                                                            case R.id.btnSureModifyUserNumber /* 2131230952 */:
                                                                MoHenApplication.moHenSelf.setUserNumber(this.etInputUserNumber.getText().toString().trim());
                                                                MoHenApplication.moHenSelf.showToast("管理员修改用户账号成功");
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        try {
            int i = Settings.System.getInt(getContentResolver(), "screen_off_timeout");
            Log.d("johnson", "current timeout is " + i);
            if (i == 30000) {
                this.rb30.setChecked(true);
            } else if (i == 60000) {
                this.rb60.setChecked(true);
            } else if (i == 300000) {
                this.rb300.setChecked(true);
            } else if (i == 600000) {
                this.rb600.setChecked(true);
            } else if (i == Integer.MAX_VALUE) {
                this.rbAlways.setChecked(true);
            }
        } catch (Settings.SettingNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void clearBindSimInfo() {
        if (PhoneUtils.isSIMCardExist(this)) {
            this.mPhoneHelper.clearPhoneICCID(PhoneUtils.getICCID(this));
        }
    }

    private void bindSimInfo() {
        if (PhoneUtils.isSIMCardExist(this)) {
            if (getMyInfo() != null) {
                this.mPhoneHelper.setSIMCardIMEIToAccount(getMyInfo().getUserKey(), PhoneUtils.getICCID(this));
                return;
            }
            String phoneUserKey = MoHenApplication.moHenSelf.getPhoneUserKey();
            if (phoneUserKey != null && !phoneUserKey.equals("") && !phoneUserKey.equalsIgnoreCase("null")) {
                this.mPhoneHelper.setSIMCardIMEIToAccount(phoneUserKey, PhoneUtils.getICCID(this));
                return;
            } else {
                Toast.makeText(this, "当前无用户信息，请重新登录一下再执行此操作", 0).show();
                return;
            }
        }
        Toast.makeText(this, "未检测到SIM卡，请插入SIM卡后重试", 1).show();
    }

    private void clearBindSimInfo2() {
        if (getMyInfo() == null) {
            Toast.makeText(this, "用户信息为空，请登录后再操作", 0).show();
        }
        MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), getPhoneDataParams(getMyInfo().getUserKey()), new MoHenHttpClient.OkHttpCallBack() { // from class: com.mohen.edu.main.ManagerActivity.4
            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onResponse(String str, String str2) {
                try {
                    JSONObject object = JSONObject.parseObject(str);
                    if (object.getInteger("result").intValue() == 0) {
                        ManagerActivity.this.clearUserBindSimInfo(object.getJSONObject("data").getString("IMEI"));
                    } else {
                        Toast.makeText(ManagerActivity.this, "获取用户的绑定SIM卡信息失败" + object.getString("data"), 0).show();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onFailure(String str, String str2) {
                Log.d("johnson", "get phone info fail, error is " + str);
                Toast.makeText(ManagerActivity.this.mContext, "获取用户的绑定SIM卡信息失败" + str, 0).show();
            }
        });
    }

    private RequestParams getPhoneDataParams(String str) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", "School");
        requestParams.put("mode", CFG.SCHOOL.getContacters.myMode);
        requestParams.put("key", str);
        return requestParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUserBindSimInfo(String str) {
        MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), getClearPhoneIccidParams(str), new MoHenHttpClient.OkHttpCallBack() { // from class: com.mohen.edu.main.ManagerActivity.5
            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onResponse(String str2, String str3) {
                try {
                    JSONObject object = JSONObject.parseObject(str2);
                    if (object.getInteger("result").intValue() == 0) {
                        Toast.makeText(ManagerActivity.this, "清除用户绑定的SIM卡信息成功", 0).show();
                    } else {
                        Toast.makeText(ManagerActivity.this, "清除用户绑定的SIM卡信息成功" + object.getString("data"), 0).show();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onFailure(String str2, String str3) {
                Toast.makeText(ManagerActivity.this, "清除用户绑定的SIM卡信息成功" + str2, 0).show();
            }
        });
    }

    private RequestParams getClearPhoneIccidParams(String str) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", "School");
        requestParams.put("mode", "UnSetIMEI");
        requestParams.put("vcode", new MD5Utils().getStrMD5(str + "mohen").toUpperCase());
        requestParams.put("number", str);
        return requestParams;
    }

    private void submitLog() {
        File[] fileArrListFiles = new File(Configure.LOG_METE).listFiles();
        StringBuilder sb = new StringBuilder();
        for (File file : fileArrListFiles) {
            sb.append(FileUtil.ReadTxtFile(file.getPath()));
        }
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", "Log");
        requestParams.put("mode", "SubLogStu");
        requestParams.put("name", Configure.transferUrl("bug"));
        requestParams.put("ck", Configure.transferUrl(new MD5Utils().getStrMD5("mohen" + sb.toString())));
        requestParams.put("_uuid", Configure.transferUrl(Configure.getRandomUUID()));
        this.mPostUtils.submitPostData(MoHenApplication.moHenSelf.getUsefulCloudUrl() + "?" + requestParams.toString(), sb.toString());
    }

    @Override // com.mohen.edu.main.util.PostUtils.ExecutePostResult
    public void postSuccess(String str) {
        Message message = new Message();
        message.what = 0;
        message.obj = "log提交成功";
        this.mHandler.sendMessage(message);
    }

    @Override // com.mohen.edu.main.util.PostUtils.ExecutePostResult
    public void postFail(String str) {
        Message message = new Message();
        message.what = -1;
        message.obj = "log提交失败，请重新提交";
        this.mHandler.sendMessage(message);
    }

    private void checkMainUpgrade() {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", "Load");
        requestParams.put("mode", "getAPK");
        requestParams.put("package", getPackageName());
        requestParams.put("self", VersionUtils.getVersionCode(this) + "");
        requestParams.put("vname", VersionUtils.getVersionName(this) + "");
        MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, new MoHenHttpClient.OkHttpCallBack() { // from class: com.mohen.edu.main.ManagerActivity.6
            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onResponse(String str, String str2) {
                try {
                    Log.d("johnson", "content is " + str);
                    final JSONObject object = JSONObject.parseObject(str);
                    if (object.getInteger("result").intValue() == 0) {
                        final int iIntValue = object.getJSONObject("data").getInteger("ver").intValue();
                        final String string = object.getJSONObject("data").getString("vname");
                        final int iIntValue2 = object.getJSONObject("data").getInteger("size").intValue();
                        final String string2 = object.getJSONObject("data").getString("package");
                        if (VersionUtils.getVersionCode(ManagerActivity.this) >= iIntValue) {
                            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.ManagerActivity.6.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    ManagerActivity.this.tvMainDesc.setText("检查主程序版本更新成功,已经是最新版本");
                                }
                            });
                        } else {
                            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.ManagerActivity.6.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    ManagerActivity.this.tvMainDesc.setText("检查主程序版本更新成功，即将下载升级包");
                                    ManagerActivity.this.downloadApk(iIntValue2, string, iIntValue, string2);
                                }
                            });
                        }
                    } else {
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.ManagerActivity.6.3
                            @Override // java.lang.Runnable
                            public void run() {
                                ManagerActivity.this.tvMainDesc.setText("检查主程序版本更新失败：" + object.getString("data"));
                            }
                        });
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onFailure(final String str, String str2) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.ManagerActivity.6.4
                    @Override // java.lang.Runnable
                    public void run() {
                        ManagerActivity.this.tvMainDesc.setText("检查主程序版本更新失败：" + str);
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downloadApk(final int i, String str, int i2, String str2) {
        String str3 = ImportantUrl.getActualAddressPreURL() + "?cmd=Load&mode=downStu&package=" + str2 + "&vname=" + str + "&vcode=" + i2;
        Log.d("johnson", "download url is " + str3);
        final String str4 = Configure.NEW_DOWNLOAD_PATH;
        final String str5 = str2 + ".apk";
        PRDownloader.download(str3, str4, str5).build().setOnProgressListener(new OnProgressListener() { // from class: com.mohen.edu.main.ManagerActivity.8
            @Override // com.downloader.OnProgressListener
            public void onProgress(Progress progress) {
                double d;
                double d2;
                if (i == 0) {
                    d = progress.currentBytes;
                    d2 = progress.totalBytes;
                } else {
                    d = progress.currentBytes;
                    d2 = i;
                }
                final int i3 = (int) ((d / d2) * 100.0d);
                Log.d("johnson", "progress currentBytes = " + progress.currentBytes + ", totalBytes = " + progress.totalBytes + ", size = " + i);
                Log.d("johnson", "download progress is " + i3);
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.ManagerActivity.8.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ManagerActivity.this.tvMainDesc.setText("下载进度：" + i3 + "%");
                    }
                });
            }
        }).start(new OnDownloadListener() { // from class: com.mohen.edu.main.ManagerActivity.7
            @Override // com.downloader.OnDownloadListener
            public void onError(final Error error) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.ManagerActivity.7.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ManagerActivity.this.tvMainDesc.setText("下载错误：" + error.getServerErrorMessage());
                    }
                });
            }

            @Override // com.downloader.OnDownloadListener
            public void onDownloadComplete() {
                Log.d("johnson", "download complete");
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.ManagerActivity.7.2
                    @Override // java.lang.Runnable
                    public void run() {
                        ManagerActivity.this.tvMainDesc.setText("正在安装...");
                    }
                });
                ManagerActivity.this.install(Utils.getPath(str4, str5));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void install(String str) {
        try {
            if (DevicesModel.getDeviceStyle() != 6 && DevicesModel.getDeviceStyle() != 7 && DevicesModel.getDeviceStyle() != 8 && DevicesModel.getDeviceStyle() != 28 && DevicesModel.getDeviceStyle() != 37 && DevicesModel.getDeviceStyle() != 31 && DevicesModel.getDeviceStyle() != 34 && DevicesModel.getDeviceStyle() != 38) {
                if (DevicesModel.getDeviceStyle() != 39 && DevicesModel.getDeviceStyle() != 41) {
                    if (DevicesModel.getDeviceStyle() == 42) {
                        this.csdkManager.disableInstallation(false);
                        this.csdkManager.setPersistValue("persist.sys.csdk.installpackage.verification", PdfBoolean.TRUE);
                        this.csdkManager.installPackage(str);
                        return;
                    }
                    if (DevicesModel.getDeviceStyle() != 43 && DevicesModel.getDeviceStyle() != 48 && DevicesModel.getDeviceStyle() != 49) {
                        if (DevicesModel.getDeviceStyle() == 46) {
                            this.mSuperHRAManager.silentInstall(str);
                            return;
                        }
                        Intent intent = new Intent(UpgradeConfig.getInstallAction());
                        intent.addFlags(268435456);
                        intent.setDataAndType(UriUtils.getUri(this.mContext, intent, new File(str)), UpgradeConfig.getInstallType());
                        this.mContext.startActivity(intent);
                        return;
                    }
                    M10Utils.m9InstallAppSilently(this, str);
                    return;
                }
                if (DevicesModel.getDeviceStyle() == 41) {
                    boolean z = Configure.isS8HasPermission;
                }
                Intent intent2 = new Intent(Configure.BroadcastKey.INSTALLAPK_BROADCAST);
                intent2.putExtra("packagePath", str);
                this.mContext.sendBroadcast(intent2);
                Log.d("johnson", "will send broadcast com.mohen.edu.setting.broadcast.Install_Third_App_Control, file is " + str);
                return;
            }
            String systemPropString = SystemPropertiesUtil.getSystemPropString("ro.product.model", DevicesModel._FOXCONN_4_4_SIGN);
            Log.d("johnson", "install one model is " + systemPropString);
            if (!systemPropString.equals(DevicesModel._MOHEN_M9_SIGN) && !systemPropString.equals(DevicesModel._US828_SIGN1)) {
                Intent intent3 = new Intent(Configure.BroadcastKey.INSTALLAPK_BROADCAST);
                intent3.setComponent(new ComponentName(Configure.COMPONENT_NAME, Configure.COMPONENT_RECEIVER));
                intent3.putExtra("packagePath", str);
                this.mContext.sendBroadcast(intent3);
                return;
            }
            Log.d("johnson", "will m9 silence install");
            M10Utils.m9InstallAppSilently(this, str);
        } catch (Exception e) {
            e.printStackTrace();
            MoHenApplication.moHenSelf.showToast(getString(R.string.install_error));
        }
    }
}
