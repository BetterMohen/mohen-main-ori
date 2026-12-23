package com.mohen.edu.main;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.itextpdf.text.pdf.PdfBoolean;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.client.MoHenHttpClient;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.BitmapUtil;
import com.mohen.edu.main.util.DataUtils;
import com.mohen.edu.main.util.PasswordDialog;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.util.ToolsUtil;
import com.mohen.edu.main.util.VersionUtils;
import com.mohen.edu.main.view.CommonDialog;
import com.mohen.edu.main.view.ModifyPasswordDialog;
import com.mohen.edu.main.view.PasswordManagerDialog;
import com.mohen.edu.main.view.RippleLinearLayoutView;
import com.nostra13.universalimageloader.core.ImageLoader;
import java.io.File;
import java.util.HashMap;
import org.apache.commons.lang.time.DateUtils;
import org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.ts.PsExtractor;

/* JADX INFO: loaded from: classes.dex */
public class MyInforActivity extends BaseActivity {
    public static final int REQUEST_CODE = 291;
    public static final Uri URI_WHITE = Uri.parse("content://com.android.settings.applimit/white_list");
    public static final String _PHOTO_SAVE = "/sdcard/phototemp.png";
    private Button btnClearCache;
    private IHttpService iHttpService;
    private ImageView ivExit;
    private ImageView ivInfoCoder;
    private View ivMyInfoSperate;
    private ImageView ivPhoto;
    private ImageView ivRefreshEncoder;
    private LinearLayout llBrightnesslayout;
    private LinearLayout llModifyPwd;
    private LinearLayout llMyInformationLayoutAll;
    private LinearLayout llScreenTimeLayout;
    private LinearLayout llShowPhotoNumber;
    private LinearLayout llVersionCheck;
    private File mFile;
    private UserInfo myInfo;
    private ProgressBar pbProgress;
    private Uri photoUri;
    private RadioButton rb30;
    private RadioButton rb300;
    private RadioButton rb60;
    private RadioButton rb600;
    private RelativeLayout rlMyInfoCoderArea;
    private RippleLinearLayoutView rvSoftwareIntro;
    private SeekBar sbBrightness;
    private TextView tvClass;
    private TextView tvCompanyVersion;
    private TextView tvGrade;
    private TextView tvInfoHint;
    private TextView tvName;
    private TextView tvNumber;
    private TextView tvPhoneNumber;
    private TextView tvPhoneTitle;
    private TextView tvPrivate;
    private TextView tvQQNumber;
    private RippleLinearLayoutView tv_modify_photo;
    private final int RESULT_ALBUM = 100;
    private int clickNumber = 0;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.MyInforActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                MyInforActivity.this.clickNumber = 0;
            }
        }
    };
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.MyInforActivity.6
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            MyInforActivity.this.iHttpService = null;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                MyInforActivity myInforActivity = MyInforActivity.this;
                myInforActivity.unbindService(myInforActivity.conn);
            }
            MyInforActivity.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                MyInforActivity.this.iHttpService.registorCallback(MyInforActivity.this.iCallback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    };
    private ICallback iCallback = new ICallback.Stub() { // from class: com.mohen.edu.main.MyInforActivity.7
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            if (i == 9) {
                return;
            }
            if (i == 97) {
                MyInforActivity.this.getUserCoderStringFromSchool();
            } else if (i == 99) {
                MyInforActivity.this.getUserEncoderFail();
            }
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (i == 9) {
                MyInforActivity myInforActivity = MyInforActivity.this;
                myInforActivity.parentToast(myInforActivity.getString(R.string.user_photo_sync_success));
                MyInforActivity.this.setResult(-1);
            } else if (i == 97) {
                MyInforActivity.this.getUserEncoderSuccess(str);
            } else if (i == 99) {
                MyInforActivity.this.getUserEncoderSuccess(str);
            }
        }
    };

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.my_infomation_layout);
        UserInfo myInfo = getMyInfo();
        this.myInfo = myInfo;
        if (myInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
            return;
        }
        this.photoUri = Uri.parse("file:///sdcard/phototemp.png");
        initVersionInfo();
        initView();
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
            }
        } catch (Settings.SettingNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void initVersionInfo() {
        RippleLinearLayoutView rippleLinearLayoutView = (RippleLinearLayoutView) findViewById(R.id.ll_software_introduce);
        this.rvSoftwareIntro = rippleLinearLayoutView;
        rippleLinearLayoutView.setOnClickListener(this);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.rvSoftwareIntro.setBackgroundResource(R.drawable.software_introduce);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            this.rvSoftwareIntro.setBackgroundResource(R.drawable.software_introduce_eyes);
        }
    }

    private void initView() {
        this.llMyInformationLayoutAll = (LinearLayout) findViewById(R.id.llMyInformationLayoutAll);
        ((TextView) findViewById(R.id.tv_personal_version)).setText(getString(R.string.version_pre_info) + getString(R.string.version_big_describe) + VersionUtils.getVersionCode(this));
        this.tv_modify_photo = (RippleLinearLayoutView) findViewById(R.id.tv_modify_photo);
        this.rlMyInfoCoderArea = (RelativeLayout) findViewById(R.id.rlMyInfoCoderArea);
        this.ivMyInfoSperate = findViewById(R.id.ivMyInfoSperate);
        this.ivPhoto = (ImageView) findViewById(R.id.personal_img);
        this.ivExit = (ImageView) findViewById(R.id.launcher_exit_tv);
        this.llVersionCheck = (LinearLayout) findViewById(R.id.ll_software_checkversion);
        this.llModifyPwd = (LinearLayout) findViewById(R.id.ll_modify_password);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.ll_show_photo_number);
        this.llShowPhotoNumber = linearLayout;
        linearLayout.setOnClickListener(this);
        this.tvPhoneTitle = (TextView) findViewById(R.id.tvPhoneTitle);
        this.tvPhoneNumber = (TextView) findViewById(R.id.tvPhoneNumber);
        this.tvQQNumber = (TextView) findViewById(R.id.tvQQNumber);
        TextView textView = (TextView) findViewById(R.id.tvPrivate);
        this.tvPrivate = textView;
        textView.setOnClickListener(this);
        this.llScreenTimeLayout = (LinearLayout) findViewById(R.id.llScreenTimeLayout);
        this.rb30 = (RadioButton) findViewById(R.id.rb30);
        this.rb60 = (RadioButton) findViewById(R.id.rb60);
        this.rb300 = (RadioButton) findViewById(R.id.rb300);
        this.rb600 = (RadioButton) findViewById(R.id.rb600);
        this.rb30.setOnCheckedChangeListener(new MyOnCheckChangedListener());
        this.rb60.setOnCheckedChangeListener(new MyOnCheckChangedListener());
        this.rb300.setOnCheckedChangeListener(new MyOnCheckChangedListener());
        this.rb600.setOnCheckedChangeListener(new MyOnCheckChangedListener());
        this.tvCompanyVersion = (TextView) findViewById(R.id.tvCompanyVersion);
        if (DevicesModel.getDeviceStyle() == 10 || MoHenApplication.moHenSelf.getSettingsLogo() == 10 || DevicesModel.getDeviceStyle() == 13) {
            this.tvPrivate.setVisibility(8);
            this.tvCompanyVersion.setVisibility(8);
        }
        if (MoHenApplication.moHenSelf.getSettingsLogo() == -1) {
            this.tvPrivate.setVisibility(8);
            this.tvCompanyVersion.setVisibility(8);
            this.tvPhoneNumber.setVisibility(8);
            this.tvPhoneTitle.setVisibility(8);
            this.tvQQNumber.setVisibility(8);
        }
        if (MoHenApplication.moHenSelf.getSettingsLogo() == 16) {
            this.tvPrivate.setVisibility(8);
            this.tvCompanyVersion.setVisibility(8);
            this.llShowPhotoNumber.setVisibility(8);
        }
        SeekBar seekBar = (SeekBar) findViewById(R.id.sbBrightness);
        this.sbBrightness = seekBar;
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.mohen.edu.main.MyInforActivity.2
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i, boolean z) {
                MyInforActivity.this.setBrightnessProgress(i);
            }
        });
        this.llBrightnesslayout = (LinearLayout) findViewById(R.id.llBrightnesslayout);
        if (DevicesModel.getDeviceStyle() == 6 || DevicesModel.getDeviceStyle() == 7 || DevicesModel.getDeviceStyle() == 8 || DevicesModel.getDeviceStyle() == 49 || DevicesModel.getDeviceStyle() == 43 || DevicesModel.getDeviceStyle() == 28 || DevicesModel.getDeviceStyle() == 37 || DevicesModel.getDeviceStyle() == 31 || DevicesModel.getDeviceStyle() == 34 || DevicesModel.getDeviceStyle() == 38 || DevicesModel.getDeviceStyle() == 39 || DevicesModel.getDeviceStyle() == 41 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 14 || DevicesModel.getDeviceStyle() == 46 || DevicesModel.getDeviceStyle() == 42) {
            if (DevicesModel.getDeviceStyle() == 46) {
                this.llBrightnesslayout.setVisibility(8);
            } else {
                this.llBrightnesslayout.setVisibility(0);
            }
            this.sbBrightness.setVisibility(0);
            this.llScreenTimeLayout.setVisibility(0);
        } else {
            this.llBrightnesslayout.setVisibility(8);
            this.sbBrightness.setVisibility(8);
            this.llScreenTimeLayout.setVisibility(8);
        }
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.ivExit.setImageResource(R.drawable.icon_shutdown_person);
            this.llVersionCheck.setBackgroundResource(R.drawable.software_checkversion);
            this.llModifyPwd.setBackgroundResource(R.drawable.modify_password);
            this.llShowPhotoNumber.setBackgroundResource(R.drawable.new_show_photo_number);
            this.tv_modify_photo.setBackgroundColor(Color.parseColor("#ffffff"));
            this.tvPhoneTitle.setTextColor(Color.parseColor("#708296"));
            this.tvPhoneNumber.setTextColor(Color.parseColor("#708296"));
            this.tvQQNumber.setTextColor(Color.parseColor("#708296"));
            this.tvPrivate.setTextColor(getResources().getColor(R.color.blue));
            this.tvCompanyVersion.setTextColor(Color.parseColor("#a8a8a8"));
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            this.ivExit.setImageResource(R.drawable.icon_shutdown_person_eyes);
            this.llVersionCheck.setBackgroundResource(R.drawable.software_checkversion_eyes);
            this.llModifyPwd.setBackgroundResource(R.drawable.modify_password_eyes);
            this.llShowPhotoNumber.setBackgroundResource(R.drawable.new_show_photo_number_eyes);
            this.tv_modify_photo.setBackgroundColor(Color.parseColor("#dfdccc"));
            this.tvPhoneTitle.setTextColor(Color.parseColor("#807f7b"));
            this.tvPhoneNumber.setTextColor(Color.parseColor("#807f7b"));
            this.tvQQNumber.setTextColor(Color.parseColor("#807f7b"));
            this.tvPrivate.setTextColor(Color.parseColor("#999999"));
            this.tvCompanyVersion.setTextColor(Color.parseColor("#999999"));
        }
        TextView textView2 = (TextView) findViewById(R.id.personal_name);
        this.tvName = textView2;
        textView2.setText(getResources().getString(R.string.info_personal_name) + this.myInfo.getUserName());
        TextView textView3 = (TextView) findViewById(R.id.personal_num);
        this.tvNumber = textView3;
        textView3.setText(getResources().getString(R.string.info_personal_num) + this.myInfo.getUserNumber());
        TextView textView4 = (TextView) findViewById(R.id.personal_grade);
        this.tvGrade = textView4;
        textView4.setText(getResources().getString(R.string.info_personal_grade) + this.myInfo.getUserGradeName());
        TextView textView5 = (TextView) findViewById(R.id.personal_class);
        this.tvClass = textView5;
        textView5.setText(getResources().getString(R.string.info_personal_class) + this.myInfo.getUserClassName());
        findViewById(R.id.ll_software_checkversion).setOnClickListener(this);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.llMyInformationLayoutAll.setBackgroundColor(Color.parseColor("#D5E3EF"));
            this.rlMyInfoCoderArea.setBackgroundResource(R.drawable.my_info_coder_background);
            this.tvName.setTextColor(-16777216);
            this.tvNumber.setTextColor(-16777216);
            this.tvGrade.setTextColor(-16777216);
            this.tvClass.setTextColor(-16777216);
            this.ivMyInfoSperate.setBackgroundResource(R.drawable.my_info_line);
            Log.d("johnson", "image url is " + ImportantUrl.getPhotoAddressPreDefine() + this.myInfo.getUserIcon());
            File file = new File("/sdcard/mohen/user_photo.png");
            if (file.exists()) {
                this.ivPhoto.setImageBitmap(BitmapFactory.decodeFile(file.getPath()));
            } else {
                ImageLoader.getInstance().displayImage(ImportantUrl.getPhotoAddressPreDefine() + this.myInfo.getUserIcon(), this.ivPhoto, MoHenApplication.moHenSelf.optionsPhoto);
            }
            BitmapUtil.rebackImageLayer(this.ivPhoto);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            this.llMyInformationLayoutAll.setBackgroundResource(R.drawable.launcher_background_win8_eyes);
            this.rlMyInfoCoderArea.setBackgroundResource(R.drawable.my_info_coder_background_eyes);
            this.tvName.setTextColor(Color.parseColor("#4C4B37"));
            this.tvNumber.setTextColor(Color.parseColor("#4C4B37"));
            this.tvGrade.setTextColor(Color.parseColor("#4C4B37"));
            this.tvClass.setTextColor(Color.parseColor("#4C4B37"));
            this.ivMyInfoSperate.setBackgroundResource(R.drawable.my_info_line_eyes);
            File file2 = new File("/sdcard/mohen/user_photo.png");
            if (file2.exists()) {
                this.ivPhoto.setImageBitmap(BitmapFactory.decodeFile(file2.getPath()));
            } else {
                ImageLoader.getInstance().displayImage(ImportantUrl.getPhotoAddressPreDefine() + this.myInfo.getUserIcon(), this.ivPhoto, MoHenApplication.moHenSelf.optionsPhoto);
            }
            BitmapUtil.setImageLayer(this.ivPhoto);
        }
        findViewById(R.id.ll_modify_password).setOnClickListener(this);
        findViewById(R.id.launcher_exit_tv).setOnClickListener(this);
        this.ivInfoCoder = (ImageView) findViewById(R.id.ivInfoCoder);
        this.pbProgress = (ProgressBar) findViewById(R.id.pbProgress);
        ImageView imageView = (ImageView) findViewById(R.id.ivRefreshCoder);
        this.ivRefreshEncoder = imageView;
        imageView.setOnClickListener(this);
        this.tvInfoHint = (TextView) findViewById(R.id.tvInfoHint);
        initEncoder();
        initBrightnessProgress();
        findViewById(R.id.btnClearCache).setOnClickListener(this);
    }

    private void initEncoder() {
        this.tvInfoHint.setVisibility(8);
        this.ivRefreshEncoder.setVisibility(8);
        this.ivInfoCoder.setVisibility(8);
        this.pbProgress.setVisibility(0);
        if (!MoHenApplication.moHenSelf.getUserEncoderData().equals("")) {
            getUserEncoderSuccess(MoHenApplication.moHenSelf.getUserEncoderData());
        } else {
            getUserCoderStringFromSchool();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getUserEncoderSuccess(String str) {
        this.pbProgress.setVisibility(8);
        this.ivRefreshEncoder.setVisibility(8);
        this.ivInfoCoder.setVisibility(0);
        this.ivInfoCoder.setImageBitmap(generateBitmap("mohen@" + str, 150, 150));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getUserEncoderFail() {
        this.pbProgress.setVisibility(8);
        this.ivInfoCoder.setVisibility(8);
        this.ivRefreshEncoder.setVisibility(0);
    }

    @Override // com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btnClearCache /* 2131230839 */:
                String[] strArr = {Configure.DATABASE_PATH, Configure.GUIDANCE_METE, Configure.DOWNLOAD_PATH, Configure.DOWNLOAD_PATH_DX4_2, Configure.NOTE_METE, Configure.PHOTO_METE, Configure.SHEET_METE, Configure.PRACTICE_METE, Configure.VOTE_FILE_METE, "/sdcard/mohen/mind/", "/sdcard/mohen/pic/", "/sdcard/mohen/path/", "/sdcard/mohen/voice", "/sdcard/Android/data/com.mohen.edu.store/files/"};
                for (int i = 0; i < 14; i++) {
                    deleteAllFiles(new File(strArr[i]));
                }
                break;
            case R.id.ivRefreshCoder /* 2131231392 */:
                initEncoder();
                break;
            case R.id.launcher_exit_tv /* 2131231493 */:
                loginout();
                break;
            case R.id.ll_modify_password /* 2131231597 */:
                new ModifyPasswordDialog(this, R.style.dialog_modify_password, this.myInfo).show();
                break;
            case R.id.ll_show_photo_number /* 2131231598 */:
                int i2 = this.clickNumber + 1;
                this.clickNumber = i2;
                if (i2 >= 10) {
                    PasswordManagerDialog passwordManagerDialog = new PasswordManagerDialog(this);
                    passwordManagerDialog.setOnPasswordDialogListener(new PasswordManagerDialog.OnPasswordDialogListener() { // from class: com.mohen.edu.main.MyInforActivity.4
                        @Override // com.mohen.edu.main.view.PasswordManagerDialog.OnPasswordDialogListener
                        public void onConfirm(String str) {
                            if (str.equals(DataUtils.generateSixDigitPwd()) || str.equals(DataUtils.generateSixDigitPwdReduce())) {
                                MyInforActivity.this.clickNumber = 0;
                                MyInforActivity.this.startActivity(new Intent(MyInforActivity.this, (Class<?>) ManagerActivity.class));
                            } else {
                                MyInforActivity myInforActivity = MyInforActivity.this;
                                Toast.makeText(myInforActivity, myInforActivity.getString(R.string.login_password_wrong), 1).show();
                                MyInforActivity.this.clickNumber = 0;
                            }
                        }

                        @Override // com.mohen.edu.main.view.PasswordManagerDialog.OnPasswordDialogListener
                        public void onCancel() {
                            MyInforActivity.this.clickNumber = 0;
                        }
                    });
                    passwordManagerDialog.show();
                } else if (i2 > 6) {
                    MoHenApplication.moHenSelf.showToast(getString(R.string.login_you_have_click_number, new Object[]{this.clickNumber + ""}));
                }
                break;
            case R.id.ll_software_checkversion /* 2131231599 */:
                if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33) {
                    Log.d("johnson", "will enter for manager page");
                    int i3 = this.clickNumber;
                    if (i3 > 10) {
                        this.clickNumber = 0;
                        return;
                    }
                    int i4 = i3 + 1;
                    this.clickNumber = i4;
                    if (i4 > 7) {
                        Toast.makeText(this, "已点击了" + this.clickNumber + "次", 0).show();
                        if (this.clickNumber == 10) {
                            new PasswordDialog(this, new PasswordDialog.InputCallback() { // from class: com.mohen.edu.main.MyInforActivity.3
                                @Override // com.mohen.edu.main.util.PasswordDialog.InputCallback
                                public void passwordWrong() {
                                    Toast.makeText(MyInforActivity.this, "密码错误", 1).show();
                                    MyInforActivity.this.mHandler.sendEmptyMessage(0);
                                }

                                @Override // com.mohen.edu.main.util.PasswordDialog.InputCallback
                                public void passwordRight() {
                                    MyInforActivity.this.clickNumber = 0;
                                    if (MoHenApplication.moHenSelf.isControlLing()) {
                                        MyInforActivity.this.startActivity(new Intent(MyInforActivity.this, (Class<?>) HuaWeiBoardSettingsActivity.class));
                                    } else {
                                        Toast.makeText(MyInforActivity.this, "无法进入", 1).show();
                                    }
                                }

                                @Override // com.mohen.edu.main.util.PasswordDialog.InputCallback
                                public void dialogCancel() {
                                    MyInforActivity.this.mHandler.sendEmptyMessage(0);
                                }
                            }).createSettingDialog();
                        }
                    }
                } else {
                    startActivity(new Intent(this, (Class<?>) UpgradePageActivity.class));
                }
                break;
            case R.id.ll_software_introduce /* 2131231600 */:
                if (MoHenApplication.moHenSelf.getSettingsLogo() != 16) {
                    Intent intent = new Intent();
                    intent.setClass(this, ProtectEyesDocumentActivity.class);
                    startActivity(intent);
                }
                break;
            case R.id.personal_img /* 2131231687 */:
                callGallery(view);
                break;
            case R.id.tvPrivate /* 2131232295 */:
                startActivity(new Intent(this, (Class<?>) PrivateCategaryActivity.class));
                break;
            case R.id.tv_modify_photo /* 2131232438 */:
                File file = this.mFile;
                if (file != null && file.exists()) {
                    Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
                    serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 9);
                    serviceIntent.putExtra(HttpService.KEY_USER_KEY, this.myInfo.getUserKey());
                    serviceIntent.putExtra(HttpService.KEY_PHOTO, ToolsUtil.filePath2Byte(this.mFile.getPath()));
                    serviceIntent.putExtra("filename", this.mFile.getName());
                    bindService(serviceIntent, this.conn, 1);
                }
                break;
        }
        super.onClick(view);
    }

    private void deleteAllFiles(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    deleteAllFiles(file2);
                } else if (file2.exists()) {
                    try {
                        file2.delete();
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    private void loginout() {
        final CommonDialog commonDialog = new CommonDialog(this, 0);
        commonDialog.setTitle("注意");
        commonDialog.setMessage("是否确定注销？");
        commonDialog.setPositive("确定");
        commonDialog.setNegtive("取消");
        commonDialog.setOnClickBottomListener(new CommonDialog.OnClickBottomListener() { // from class: com.mohen.edu.main.MyInforActivity.5
            @Override // com.mohen.edu.main.view.CommonDialog.OnClickBottomListener
            public void onPositiveClick() {
                MoHenApplication.moHenSelf.executeLogout();
            }

            @Override // com.mohen.edu.main.view.CommonDialog.OnClickBottomListener
            public void onNegtiveClick() {
                commonDialog.dismiss();
            }
        });
        commonDialog.show();
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 100) {
            ImageLoader.getInstance().displayImage(this.photoUri.toString(), this.ivPhoto, MoHenApplication.moHenSelf.optionsPhoto);
            this.mFile = new File(_PHOTO_SAVE);
        }
    }

    private void callGallery(View view) {
        File file = new File(this.photoUri.getPath());
        if (file.exists()) {
            file.delete();
        }
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("image/*");
        intent.putExtra("crop", PdfBoolean.TRUE);
        intent.putExtra("outputX", 200);
        intent.putExtra("outputY", PsExtractor.VIDEO_STREAM_MASK);
        intent.putExtra("return-data", false);
        intent.putExtra("output", this.photoUri);
        intent.putExtra("outputFormat", Bitmap.CompressFormat.PNG.toString());
        startActivityForResult(intent, 100);
    }

    private Bitmap generateBitmap(String str, int i, int i2) {
        QRCodeWriter qRCodeWriter = new QRCodeWriter();
        new HashMap().put(EncodeHintType.CHARACTER_SET, "utf-8");
        try {
            BitMatrix bitMatrixEncode = qRCodeWriter.encode(str, BarcodeFormat.QR_CODE, i, i2);
            int[] iArr = new int[i * i2];
            for (int i3 = 0; i3 < i2; i3++) {
                for (int i4 = 0; i4 < i; i4++) {
                    if (bitMatrixEncode.get(i4, i3)) {
                        iArr[(i3 * i) + i4] = 0;
                    } else if (ProtectedEyesUtils.getUIMode() == 0) {
                        iArr[(i3 * i) + i4] = -1;
                    } else if (ProtectedEyesUtils.getUIMode() == 1) {
                        iArr[(i3 * i) + i4] = -2106164;
                    }
                }
            }
            return Bitmap.createBitmap(iArr, 0, i, i, i2, Bitmap.Config.RGB_565);
        } catch (WriterException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getUserCoderStringFromSchool() {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("School"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getMyBindCode"));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("key", getMyInfo().getUserKey());
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 99);
        bindService(serviceIntent, this.conn, 1);
    }

    private void initBrightnessProgress() {
        int i;
        try {
            i = Settings.System.getInt(getContentResolver(), "screen_brightness");
        } catch (Exception e) {
            e.printStackTrace();
            i = 0;
        }
        this.sbBrightness.setProgress(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBrightnessProgress(int i) {
        ContentResolver contentResolver = getContentResolver();
        Uri uriFor = Settings.System.getUriFor("screen_brightness");
        Settings.System.putInt(contentResolver, "screen_brightness", i);
        contentResolver.notifyChange(uriFor, null);
    }

    private class MyOnCheckChangedListener implements CompoundButton.OnCheckedChangeListener {
        private MyOnCheckChangedListener() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.getId() == R.id.rb30) {
                if (z) {
                    Settings.System.putInt(MyInforActivity.this.getContentResolver(), "screen_off_timeout", 30000);
                }
            } else if (compoundButton.getId() == R.id.rb60) {
                if (z) {
                    Settings.System.putInt(MyInforActivity.this.getContentResolver(), "screen_off_timeout", DateUtils.MILLIS_IN_MINUTE);
                }
            } else if (compoundButton.getId() == R.id.rb300) {
                if (z) {
                    Settings.System.putInt(MyInforActivity.this.getContentResolver(), "screen_off_timeout", 300000);
                }
            } else if (compoundButton.getId() == R.id.rb600 && z) {
                Settings.System.putInt(MyInforActivity.this.getContentResolver(), "screen_off_timeout", 600000);
            }
        }
    }

    private void testOkHttp() {
        RequestParams requestParams = new RequestParams();
        requestParams.add("cmd", "tool");
        requestParams.add("mode", "getTime");
        MoHenHttpClient.okHttpGet("https://jsp.mo-hen.com/bank/", requestParams, new MoHenHttpClient.OkHttpCallBack() { // from class: com.mohen.edu.main.MyInforActivity.8
            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onResponse(String str, String str2) {
                Log.d("johnson", "response result is " + str);
            }

            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onFailure(String str, String str2) {
                Log.d("johnson", "failure message is " + str);
            }
        });
    }
}
