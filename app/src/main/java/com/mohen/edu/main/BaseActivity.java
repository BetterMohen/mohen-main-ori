package com.mohen.edu.main;

import android.app.AlertDialog;
import android.app.AppOpsManager;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.PowerManager;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.command.MoHenCommand;
import com.mohen.edu.main.command.MoHenCommandManger;
import com.mohen.edu.main.control.PhysicalKeySettings;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.database.entity.User;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.util.MD5Utils;
import com.mohen.edu.main.util.RootUtil;
import com.mohen.edu.main.util.StringUtil;
import com.mohen.edu.main.util.SystemPropertiesUtil;
import com.mohen.edu.main.util.UncaughtException;
import com.mohen.edu.main.video.VideoOnlyPlayerActivity;
import com.mohen.edu.main.view.CommonProgressDialog;
import java.util.ArrayList;
import java.util.List;
import org.opencv.android.BaseLoaderCallback;

/* JADX INFO: loaded from: classes.dex */
public class BaseActivity extends FragmentActivity implements View.OnClickListener {
    private static final String[] PERMISSIONS_STORAGE = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
    public static final int REQUEST_DIALOG_PERMISSION = 1;
    private static final int REQUEST_EXTERNAL_STORAGE = 2;
    public static final int REQUEST_SCAN = 10;
    protected String kid;
    public Context mContext;
    private OverlayPermissionCallback mPermissionCallback;
    private StoragePermissionCallback mStoragePermissionCallback;
    private CommonProgressDialog progressDialog;
    protected String sid;
    protected int spendTime;
    protected long startTime;
    private MoHenCommand mCommand = null;
    private PowerManager mPowerManager = null;
    private PowerManager.WakeLock mWakeLock = null;
    private List<String> packageList = new ArrayList();
    private boolean mHasRequestedStorage = false;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.BaseActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                try {
                    String str = (String) message.obj;
                    ContentValues contentValues = new ContentValues();
                    Cursor cursorQuery = BaseActivity.this.mContext.getContentResolver().query(MyInforActivity.URI_WHITE, null, "name=?", new String[]{str}, null);
                    if (cursorQuery == null || cursorQuery.getCount() == 0) {
                        contentValues.put("name", str);
                        contentValues.put("start_time", (Integer) 0);
                        BaseActivity.this.mContext.getContentResolver().insert(MyInforActivity.URI_WHITE, contentValues);
                    } else {
                        cursorQuery.close();
                    }
                    Intent intent = new Intent("android.intent.action.customer.Access_net_control");
                    intent.putExtra("customer.Install.appName", str);
                    BaseActivity.this.mContext.sendBroadcast(intent);
                    BaseActivity.this.packageList.remove(str);
                    if (BaseActivity.this.packageList.size() != 0) {
                        Message message2 = new Message();
                        message2.what = 0;
                        message2.obj = BaseActivity.this.packageList.get(0);
                        sendMessageDelayed(message2, 200L);
                        return;
                    }
                    Configure.setHasInitWhiteData(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    };
    private BaseLoaderCallback mLoaderCallback = new BaseLoaderCallback(this) { // from class: com.mohen.edu.main.BaseActivity.2
        @Override // org.opencv.android.BaseLoaderCallback, org.opencv.android.LoaderCallbackInterface
        public void onManagerConnected(int i) {
            if (i == 0) {
                Log.i("johnson", "成功加载");
            } else {
                super.onManagerConnected(i);
                Log.i("johnson", "加载失败");
            }
        }
    };

    public interface OverlayPermissionCallback {
        void permissionFail();

        void permissionOk();
    }

    public interface StoragePermissionCallback {
        void permissionFail();

        void permissionOk();
    }

    public enum VideoSwitchType {
        NOT_ALLOW_VIDEO,
        ALLOW_LOW_LEVEL,
        ALLOW_HIGH_LEVEL
    }

    protected void getFeedback() {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Thread.setDefaultUncaughtExceptionHandler(new UncaughtException(this));
        MoHenCommandManger.getCommandManager(this);
        MoHenCommand moHenCommand = this.mCommand;
        if (moHenCommand != null) {
            moHenCommand.open(this);
        }
        this.mContext = this;
        getOEMInformation();
        addDefaultWhitePackage();
        initDialog(this);
        if (DevicesModel.getDeviceStyle() == 0) {
            PhysicalKeySettings.disableRecent(this);
        }
        Log.d("johnson", "phone vCode is " + new MD5Utils().getStrMD5("898600821921C5659717mohen").toUpperCase());
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        Log.d("johnson", "devices width is " + displayMetrics.widthPixels + ",height is " + displayMetrics.heightPixels);
    }

    private void getOEMInformation() {
        String systemPropString = SystemPropertiesUtil.getSystemPropString("ro.product.oem", "mohen");
        String systemPropString2 = SystemPropertiesUtil.getSystemPropString("ro.product.model", DevicesModel._FOXCONN_4_4_SIGN);
        String systemPropString3 = SystemPropertiesUtil.getSystemPropString("ro.product.name", DevicesModel.FOXCONN_NO_KEYBOARD_NAME);
        String systemPropString4 = SystemPropertiesUtil.getSystemPropString("ro.product.hardnewname", "");
        Log.d("johnson", "the device oem is " + systemPropString + ",devices model is " + systemPropString2 + ",device name is " + systemPropString3);
        Log.d("johnson", "hareware name is " + systemPropString4);
        DevicesModel.setFoxconnDeviceName(systemPropString3);
        DevicesModel.setDeviceModelName(systemPropString2);
        if (systemPropString2.equals(DevicesModel._FOXCONN_4_4_SIGN)) {
            DevicesModel.setDeviceStyle(0);
        } else if (systemPropString2.equals(DevicesModel._DONGXIANG_4_2_SIGN)) {
            DevicesModel.setDeviceStyle(1);
        } else if (systemPropString2.equals("")) {
            DevicesModel.setDeviceStyle(2);
        } else if (systemPropString2.equals(DevicesModel._DONGXIANG_5_1_SIGN)) {
            DevicesModel.setDeviceStyle(3);
        } else if (systemPropString2.equals(DevicesModel._HUARUIAN_7_1_SIGN)) {
            DevicesModel.setDeviceStyle(4);
        } else if (systemPropString2.equalsIgnoreCase("BZT-AL00") || systemPropString2.equalsIgnoreCase(DevicesModel.HUAWEI_C5_MODEL_1) || systemPropString2.equalsIgnoreCase(DevicesModel.HUAWEI_C5_MODEL_2)) {
            DevicesModel.setDeviceStyle(5);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._FOXCONN_8_1_SIGN)) {
            DevicesModel.setDeviceStyle(6);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._MS101S_7_1_SIGN) || systemPropString2.equalsIgnoreCase(DevicesModel._MS101S_7_1_SIGN_1)) {
            DevicesModel.setDeviceStyle(7);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._M110_8_1_SIGN)) {
            DevicesModel.setDeviceStyle(8);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._HUAWEI_M5_SIGN)) {
            DevicesModel.setDeviceStyle(9);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._XKP_SIGN) || systemPropString2.equalsIgnoreCase(DevicesModel._XKP_SIGN_1) || systemPropString2.equalsIgnoreCase(DevicesModel._XKP_SIGN_2) || systemPropString2.contains(DevicesModel._XKP_FUZZY)) {
            DevicesModel.setDeviceStyle(10);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._XIWO_SIGN) || systemPropString2.contains(DevicesModel._XIWO_SIGN_1)) {
            DevicesModel.setDeviceStyle(11);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._LENOVO_TB_SIGN)) {
            DevicesModel.setDeviceStyle(12);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._QING_HONG_SIGN) || systemPropString4.equalsIgnoreCase(DevicesModel._QING_HONG_HARDWARE)) {
            DevicesModel.setDeviceStyle(13);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._LENOVO_TB_2_SIGN)) {
            DevicesModel.setDeviceStyle(14);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._INDIA_TABLET_SIGN)) {
            DevicesModel.setDeviceStyle(15);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._HUAWEI_8_C5_SIGN)) {
            DevicesModel.setDeviceStyle(16);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._HUAWEI_AGS2_SIGN)) {
            DevicesModel.setDeviceStyle(17);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._HUAWEI_AGS3_SIGN)) {
            DevicesModel.setDeviceStyle(19);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._HUAWEI_MATEPAD_SIGN)) {
            DevicesModel.setDeviceStyle(18);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._LENOVO_TB_X605FC_SIGN)) {
            DevicesModel.setDeviceStyle(20);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._HUAWEI_JDN2_W09_SIGN)) {
            DevicesModel.setDeviceStyle(21);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._HUAWEI_SCM_W09_SIGN)) {
            DevicesModel.setDeviceStyle(22);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._XIWO_CAIDAO_S11_SIGN) || systemPropString2.equalsIgnoreCase(DevicesModel._XIWO_CAIDAO_S11_SIGN2)) {
            DevicesModel.setDeviceStyle(23);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._XUECHUANG_PA61_SIGN)) {
            DevicesModel.setDeviceStyle(24);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._HAIER_PAD_M7_SIGN)) {
            DevicesModel.setDeviceStyle(25);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._HUAWEI_C3_SIGN)) {
            DevicesModel.setDeviceStyle(26);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._HUAWEI_C5_BZT3_SIGN) || systemPropString2.equalsIgnoreCase(DevicesModel._HUAWEI_C5_BZT3_SIGN1) || systemPropString2.equalsIgnoreCase(DevicesModel._HUAWEI_C5_BZT3_SIGN2)) {
            DevicesModel.setDeviceStyle(27);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._HAO_CHENG_SIGN)) {
            DevicesModel.setDeviceStyle(28);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._MOHEN_C6_PLUS_SIGN)) {
            DevicesModel.setDeviceStyle(37);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._LENOVO_TB_X616M_SIGN)) {
            DevicesModel.setDeviceStyle(29);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._LENOVO_TB_X616F_SIGN)) {
            DevicesModel.setDeviceStyle(30);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._US828_SIGN) || systemPropString2.equalsIgnoreCase(DevicesModel._UMS512_SIGN) || systemPropString2.equalsIgnoreCase(DevicesModel._US828_SIGN1)) {
            DevicesModel.setDeviceStyle(31);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._HUAWEI_T7_SIGN) || systemPropString2.equalsIgnoreCase(DevicesModel._HUAWEI_Z3_SIGN)) {
            DevicesModel.setDeviceStyle(32);
        } else if (systemPropString2.equalsIgnoreCase("AGS2-AL00") || systemPropString2.equalsIgnoreCase(DevicesModel._HUAWEI_AGS2_AL00_SIGN2)) {
            DevicesModel.setDeviceStyle(33);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._MOHEN_M6_SIGN) || systemPropString2.equalsIgnoreCase(DevicesModel._MOHEN_M9_SIGN) || systemPropString2.equalsIgnoreCase(DevicesModel._M9_C6) || systemPropString2.equalsIgnoreCase(DevicesModel._M9_C6_M)) {
            DevicesModel.setDeviceStyle(34);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._HUAWEI_M2_A01_SIGN)) {
            DevicesModel.setDeviceStyle(35);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._HUAWEI_C5_BZT4_SIGN)) {
            DevicesModel.setDeviceStyle(36);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._HUAWEI_C5E_SIGN)) {
            DevicesModel.setDeviceStyle(40);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._HUAWEI_BLF5_W00_SIGN)) {
            DevicesModel.setDeviceStyle(45);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._HUAWEI_BZH5_W00_SIGN)) {
            DevicesModel.setDeviceStyle(47);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._BUBUGAO_A6_SIGN)) {
            DevicesModel.setDeviceStyle(38);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._BUBUGAO_S6_SIGN)) {
            DevicesModel.setDeviceStyle(39);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._BUBUGAO_S8_SIGN)) {
            DevicesModel.setDeviceStyle(41);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._LEVEON_TB330FU_SIGN)) {
            DevicesModel.setDeviceStyle(42);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._M10_PRO_SIGN)) {
            DevicesModel.setDeviceStyle(43);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._ZLLM01_SIGN)) {
            DevicesModel.setDeviceStyle(44);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._HUARUIAN_G1096_SIGN)) {
            DevicesModel.setDeviceStyle(46);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._M9_PRO14_SIGN)) {
            DevicesModel.setDeviceStyle(48);
        } else if (systemPropString2.equalsIgnoreCase(DevicesModel._M11_PRO_SIGN)) {
            DevicesModel.setDeviceStyle(49);
        } else {
            DevicesModel.setDeviceStyle(-1);
        }
        Log.d("johnson", "device is " + DevicesModel.getDeviceStyle());
    }

    private void addDefaultWhitePackage() {
        this.packageList.add("com.mohen.edu.main");
        this.packageList.add("com.mohen.broadcast");
        this.packageList.add("com.wuhen.everyday.test");
        this.packageList.add("com.mohen.edu.store");
        this.packageList.add("com.mohen.edu.books");
        this.packageList.add("com.mohen.edu.apps2");
        this.packageList.add("com.mohen.edu.smicrovideo");
        this.packageList.add("com.mohen.edu.videoplayer");
        this.packageList.add("com.mohen.edu.learningcircle");
        this.packageList.add("com.help_teens.school");
        this.packageList.add("com.mohen.thinkmap");
        this.packageList.add("com.mohen.collect.exercise");
        this.packageList.add("com.devil.remotecontroll");
        this.packageList.add("com.mohen.ClassAssistant");
        this.packageList.add("com.mohen.practice.share");
    }

    private void initWhiteData() {
        if (DevicesModel.isControlSystem() || this.packageList.size() == 0) {
            return;
        }
        Message message = new Message();
        message.obj = this.packageList.get(0);
        message.what = 0;
        this.mHandler.sendMessageDelayed(message, 200L);
    }

    public void parentToast(String str) {
        Toast.makeText(this, str, 0).show();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        if (this.mPowerManager == null) {
            this.mPowerManager = (PowerManager) getSystemService("power");
        }
        if (this.mWakeLock == null) {
            this.mWakeLock = this.mPowerManager.newWakeLock(536870922, "BaseActivity:mohen");
        }
        this.mWakeLock.acquire();
        MoHenApplication.keepBaseActivity(this);
        updateRootInfo();
        if (Configure.nowLauncherType == 1) {
            if (this instanceof NewLauncherActivity) {
                MoHenApplication.keepMainLauncherActivity(this);
            }
        } else if (Configure.nowLauncherType == 2) {
            if (this instanceof ViewPagerLauncherActivity) {
                MoHenApplication.keepMainLauncherActivity(this);
            }
        } else if (Configure.nowLauncherType == 3 && (this instanceof DynamicLauncherActivity)) {
            MoHenApplication.keepMainLauncherActivity(this);
        }
        if (!Configure.isHasInitWhiteData()) {
            initWhiteData();
        }
        this.startTime = System.currentTimeMillis();
        if (Configure.isS8HasPermission && DevicesModel.getDeviceStyle() == 41) {
            Log.d("johnson", "BaseActivity set mohen_mode_on is 1");
            Settings.System.putInt(getContentResolver(), "mohen_mode_on", 1);
        }
        super.onResume();
    }

    public void updateRootInfo() {
        RootUtil.getInstance(this).getRootInfo();
    }

    public UserInfo getMyInfo() {
        Cursor cursorQuery = getContentResolver().query(Uri.parse(User.userContent), null, null, null, null);
        if (cursorQuery.getCount() == 0) {
            if (cursorQuery.isClosed()) {
                return null;
            }
            cursorQuery.close();
            return null;
        }
        cursorQuery.moveToFirst();
        this.sid = cursorQuery.getString(cursorQuery.getColumnIndex("courseId"));
        this.kid = cursorQuery.getString(cursorQuery.getColumnIndex("knowledgeId"));
        UserInfo userInfo = new UserInfo(cursorQuery);
        if (!cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        return userInfo;
    }

    public boolean isExistLoginInfo() {
        Cursor cursorQuery = getContentResolver().query(Uri.parse(User.userContent), null, null, null, null);
        if (cursorQuery == null || cursorQuery.getCount() == 0) {
            return false;
        }
        if (cursorQuery.isClosed()) {
            return true;
        }
        cursorQuery.close();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        MoHenCommand moHenCommand = this.mCommand;
        if (moHenCommand != null) {
            moHenCommand.close(this);
        }
        PowerManager.WakeLock wakeLock = this.mWakeLock;
        if (wakeLock != null) {
            wakeLock.release();
        }
    }

    public void showBaseDialog(String str, String str2) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(str);
        builder.setMessage(str2);
        builder.setPositiveButton(R.string.yes, new DialogInterface.OnClickListener() { // from class: com.mohen.edu.main.BaseActivity.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                BaseActivity.this.finish();
            }
        });
        builder.setNegativeButton(R.string.no, new DialogInterface.OnClickListener() { // from class: com.mohen.edu.main.BaseActivity.4
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
            }
        });
        builder.create();
        builder.show();
    }

    private void initDialog(Context context) {
        CommonProgressDialog commonProgressDialog = new CommonProgressDialog(context);
        this.progressDialog = commonProgressDialog;
        commonProgressDialog.setTitle(context.getString(R.string.opening_practice_title));
        this.progressDialog.setMessage(context.getString(R.string.opening_practice_message));
    }

    public void showDialog(String str) {
        try {
            this.progressDialog.setMessage(str);
            if (!this.progressDialog.isShowing()) {
                this.progressDialog.show();
            }
            this.progressDialog.refreshView();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void dismissDialog() {
        try {
            CommonProgressDialog commonProgressDialog = this.progressDialog;
            if (commonProgressDialog == null || !commonProgressDialog.isShowing()) {
                return;
            }
            this.progressDialog.dismiss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void checkOverlayPermission(OverlayPermissionCallback overlayPermissionCallback) {
        this.mPermissionCallback = overlayPermissionCallback;
        Log.d("johnson", "checkOverlayPermission ~~~");
        if (Build.VERSION.SDK_INT < 23) {
            if (overlayPermissionCallback != null) {
                overlayPermissionCallback.permissionOk();
                return;
            }
            return;
        }
        Log.d("johnson", "higher 6.0 ~~~");
        if (!Settings.canDrawOverlays(this)) {
            Log.d("johnson", "not allow");
            MoHenApplication.moHenSelf.showToast(getString(R.string.remind_overlay_permission));
            int i = Build.VERSION.SDK_INT;
            if (i >= 26) {
                startActivityForResult(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION"), 1);
                return;
            } else {
                if (i >= 23) {
                    Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
                    intent.setData(Uri.parse("package:" + getPackageName()));
                    startActivityForResult(intent, 1);
                    return;
                }
                return;
            }
        }
        Log.d("johnson", CommonWebViewActivity.KEY_ALLOW);
        if (overlayPermissionCallback != null) {
            overlayPermissionCallback.permissionOk();
        }
    }

    public static boolean hasRealOverlayPermission(Context context) {
        if (!Settings.canDrawOverlays(context)) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            int iCheckOpNoThrow = ((AppOpsManager) context.getSystemService("appops")).checkOpNoThrow("android:system_alert_window", Binder.getCallingUid(), context.getPackageName());
            Log.d("johnson", "mode is " + iCheckOpNoThrow);
            if (iCheckOpNoThrow != 0) {
                return false;
            }
        }
        return !isVendorRestricted(context);
    }

    private static boolean isVendorRestricted(Context context) {
        try {
            int i = Settings.Global.getInt(context.getContentResolver(), "lenovo_floating_window_enabled", 1);
            Log.d("johnson", "global is " + i);
            return i == 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void gotoLenovoOverlaySetting(Context context) {
        Intent intent = new Intent();
        intent.setAction("com.lenovo.settings.action.FLOATING_WINDOW_SETTING");
        if (intent.resolveActivity(context.getPackageManager()) == null) {
            intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + context.getPackageName()));
        }
        context.startActivity(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        Log.d("johnson", "BaseActivity onRequestPermissionsResult");
        if (iArr == null || iArr.length == 0) {
            Log.d("johnson", "exception grantResult is " + iArr);
            if (iArr != null) {
                Log.d("johnson", "exception grantResult length is " + iArr.length);
                return;
            }
            return;
        }
        if (i == 2) {
            Log.d("johnson", "baseactivity request external storage:" + iArr[0]);
            if (iArr[0] == 0) {
                Log.d("johnson", "BaseActivity onRequestPermissionResult permission storage success");
                this.mStoragePermissionCallback.permissionOk();
                return;
            } else {
                this.mStoragePermissionCallback.permissionFail();
                return;
            }
        }
        if (iArr[0] == -1 && iArr[1] == -1) {
            Log.d("johnson", "all refuse");
            return;
        }
        if (iArr[0] == 0 && iArr[1] == -1) {
            Log.d("johnson", "0 yes 1 refuse");
            return;
        }
        if (iArr[0] == -1 && iArr[1] == 0) {
            Log.d("johnson", "0 refuse 1 yes");
        } else if (iArr[0] == 0 && iArr[1] == 0) {
            Log.d("johnson", "all yes");
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i != 1) {
                if (i == 10) {
                    try {
                        String stringExtra = intent.getStringExtra("result");
                        Log.d("johnson", "baseActivity scan result is " + stringExtra);
                        Intent intent2 = new Intent(this, (Class<?>) VideoOnlyPlayerActivity.class);
                        intent2.putExtra("url", stringExtra);
                        startActivity(intent2);
                        return;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                }
                return;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                if (!Settings.canDrawOverlays(this)) {
                    OverlayPermissionCallback overlayPermissionCallback = this.mPermissionCallback;
                    if (overlayPermissionCallback != null) {
                        overlayPermissionCallback.permissionFail();
                        return;
                    }
                    return;
                }
                OverlayPermissionCallback overlayPermissionCallback2 = this.mPermissionCallback;
                if (overlayPermissionCallback2 != null) {
                    overlayPermissionCallback2.permissionOk();
                }
            }
        }
    }

    public VideoSwitchType getVideoSwitchType() {
        if (MoHenApplication.moHenSelf.getFunctionShowVideo() == 1) {
            String userGrade = getMyInfo().getUserGrade();
            Log.d("johnson", "grade is " + userGrade);
            if (StringUtil.isNumber(userGrade)) {
                if (Integer.parseInt(userGrade) >= 10) {
                    return VideoSwitchType.ALLOW_HIGH_LEVEL;
                }
                return VideoSwitchType.ALLOW_LOW_LEVEL;
            }
            return VideoSwitchType.ALLOW_LOW_LEVEL;
        }
        return VideoSwitchType.NOT_ALLOW_VIDEO;
    }

    public void applyStoragePermission(StoragePermissionCallback storagePermissionCallback) {
        this.mStoragePermissionCallback = storagePermissionCallback;
        if (Build.VERSION.SDK_INT >= 23) {
            String[] strArr = PERMISSIONS_STORAGE;
            if (ActivityCompat.checkSelfPermission(this, strArr[1]) != 0) {
                if (ActivityCompat.shouldShowRequestPermissionRationale(this, strArr[0])) {
                    ActivityCompat.requestPermissions(this, strArr, 2);
                    this.mHasRequestedStorage = true;
                    return;
                } else if (this.mHasRequestedStorage) {
                    Toast.makeText(this, "因系统已经拒绝了存储权限，无法正常登录，请联系管理员", 1).show();
                    return;
                } else {
                    ActivityCompat.requestPermissions(this, strArr, 2);
                    this.mHasRequestedStorage = true;
                    return;
                }
            }
            storagePermissionCallback.permissionOk();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.spendTime = (int) ((System.currentTimeMillis() - this.startTime) / 1000);
    }
}
