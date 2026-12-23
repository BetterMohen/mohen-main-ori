package com.mohen.edu.main.login;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.R;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.CFG;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.SecretUtil;
import com.mohen.edu.main.util.StringUtil;
import com.mohen.edu.main.util.ToolsUtil;
import java.io.File;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public class LoginHelper {
    public static final int MSG_RESET = 0;
    private static final int SYNC_TIME = 4;
    private static boolean isLoginStatus = false;
    private static boolean isManagerSetServerIp = false;
    private IHttpService iHttpService;
    private LoginCallback mCallback;
    private Context mContext;
    private int nowSyncTimes = 0;
    private boolean syncDomain = true;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.login.LoginHelper.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                LoginHelper.setLoginStatus(false);
            }
        }
    };
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.login.LoginHelper.2
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            LoginHelper.this.iHttpService = null;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                LoginHelper.this.mContext.unbindService(LoginHelper.this.conn);
            }
            LoginHelper.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                LoginHelper.this.iHttpService.registorCallback(LoginHelper.this.iCallback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    };
    private ICallback.Stub iCallback = new ICallback.Stub() { // from class: com.mohen.edu.main.login.LoginHelper.3
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
            if (i == 1) {
                if (LoginHelper.this.mCallback != null) {
                    LoginHelper.this.mCallback.startLogin();
                    return;
                }
                return;
            }
            if (i == 37) {
                if (LoginHelper.this.mCallback != null) {
                    LoginHelper.this.mCallback.startSyncIp();
                    return;
                }
                return;
            }
            if (i == 100) {
                if (LoginHelper.this.mCallback != null) {
                    LoginHelper.this.mCallback.startConnectServer();
                }
            } else if (i == 89) {
                if (LoginHelper.this.mCallback != null) {
                    LoginHelper.this.mCallback.startGetSoftWareSettings();
                }
            } else if (i == 101) {
                if (LoginHelper.this.mCallback != null) {
                    LoginHelper.this.mCallback.startGetSoftWareSettingsOutSchool();
                }
            } else {
                if (i != 105 || LoginHelper.this.mCallback == null) {
                    return;
                }
                LoginHelper.this.mCallback.startGetForbidActivitys();
            }
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            if (i == 37) {
                if (LoginHelper.this.mCallback != null) {
                    LoginHelper.this.mCallback.syncIpResult(false, null, str);
                    LoginHelper.this.syncIp(false);
                    return;
                }
                return;
            }
            if (i == 1) {
                if (LoginHelper.this.mCallback != null) {
                    LoginHelper.this.mCallback.loginResult(false, null, str);
                    return;
                }
                return;
            }
            if (i == 100) {
                if (LoginHelper.this.mCallback != null) {
                    Log.d("johnson", "connect server result is " + str);
                    LoginHelper.this.mCallback.startConnectServerResult(false, null, str);
                    return;
                }
                return;
            }
            if (i == 89) {
                if (LoginHelper.this.mCallback != null) {
                    LoginHelper.this.mCallback.getSoftWareSettingsResult(false, null, str);
                }
            } else if (i == 101) {
                if (LoginHelper.this.mCallback != null) {
                    LoginHelper.this.mCallback.getSoftwareSettingsOutSchoolResult(false, null, str);
                }
            } else {
                if (i != 105 || LoginHelper.this.mCallback == null) {
                    return;
                }
                LoginHelper.this.mCallback.getForbidActivitysResult(false, null, str);
            }
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (i == 1) {
                if (LoginHelper.this.mCallback != null) {
                    LoginHelper.this.mCallback.loginResult(true, str, null);
                    return;
                }
                return;
            }
            if (i == 37) {
                if (LoginHelper.this.syncDomain) {
                    MoHenApplication.moHenSelf.setUsefulCloudUrl(ImportantUrl.getCloudAddressPreURL());
                } else {
                    MoHenApplication.moHenSelf.setUsefulCloudUrl(ImportantUrl.getCloudAddressPreUrl2());
                }
                if (LoginHelper.this.mCallback != null) {
                    LoginHelper.this.mCallback.syncIpResult(true, str, null);
                    LoginHelper.this.judgeCanConnectServer();
                    return;
                }
                return;
            }
            if (i == 89) {
                if (LoginHelper.this.mCallback != null) {
                    LoginHelper.this.mCallback.getSoftWareSettingsResult(true, str, null);
                    return;
                }
                return;
            }
            if (i == 105) {
                if (LoginHelper.this.mCallback != null) {
                    LoginHelper.this.mCallback.getForbidActivitysResult(true, str, null);
                    return;
                }
                return;
            }
            if (i != 100) {
                if (i == 101 && LoginHelper.this.mCallback != null) {
                    LoginHelper.this.mCallback.getSoftwareSettingsOutSchoolResult(true, str, null);
                    return;
                }
                return;
            }
            Log.d("johnson", "connect server result is " + str);
            try {
                if (str.contains("T")) {
                    String[] strArrSplit = str.split("T");
                    String str2 = strArrSplit[0];
                    String strSubstring = strArrSplit[1].substring(0, 8);
                    Configure.setCurDate(str2);
                    Configure.setCurTime(strSubstring);
                }
                if (LoginHelper.this.mCallback != null) {
                    LoginHelper.this.mCallback.startConnectServerResult(true, str, null);
                    LoginHelper.this.getSoftwareSettings();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };

    public interface LoginCallback {
        void getForbidActivitysResult(boolean z, String str, String str2);

        void getSoftWareSettingsResult(boolean z, String str, String str2);

        void getSoftwareSettingsOutSchoolResult(boolean z, String str, String str2);

        void hasLoadServerSettings();

        void inputValidCallback(String str);

        void loginResult(boolean z, String str, String str2);

        void openWifiCallback();

        void startConnectServer();

        void startConnectServerResult(boolean z, String str, String str2);

        void startGetForbidActivitys();

        void startGetSoftWareSettings();

        void startGetSoftWareSettingsOutSchool();

        void startLogin();

        void startSyncIp();

        void syncError();

        void syncIpResult(boolean z, String str, String str2);
    }

    public LoginHelper(Context context, LoginCallback loginCallback) {
        this.mContext = context;
        this.mCallback = loginCallback;
    }

    public void executeLogin() {
        if (!ToolsUtil.networkIsAvaliable(this.mContext)) {
            LoginCallback loginCallback = this.mCallback;
            if (loginCallback != null) {
                loginCallback.openWifiCallback();
                return;
            }
            return;
        }
        if (MoHenApplication.moHenSelf.getVPNServerDomin().equals("")) {
            LoginCallback loginCallback2 = this.mCallback;
            if (loginCallback2 != null) {
                loginCallback2.inputValidCallback(this.mContext.getString(R.string.pls_input_domin));
                return;
            }
            return;
        }
        if (MoHenApplication.moHenSelf.getUserNumber().equals("")) {
            LoginCallback loginCallback3 = this.mCallback;
            if (loginCallback3 != null) {
                loginCallback3.inputValidCallback(this.mContext.getString(R.string.pls_input_number));
                return;
            }
            return;
        }
        if (MoHenApplication.moHenSelf.getPassword().equals("")) {
            LoginCallback loginCallback4 = this.mCallback;
            if (loginCallback4 != null) {
                loginCallback4.inputValidCallback(this.mContext.getString(R.string.pls_input_password));
                return;
            }
            return;
        }
        if (isLoginStatus()) {
            MoHenApplication.moHenSelf.showToast(this.mContext.getString(R.string.login_dupcli_login_status));
            return;
        }
        if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33) {
            Log.d("johnson", "before login send logout broadcast com.linspirer.edu.logout");
            if (MoHenApplication.moHenSelf.isControlLing() && !Configure.isNoControl) {
                if (Build.VERSION.SDK_INT >= 28) {
                    Intent intent = new Intent(Configure.BroadcastKey.LING_CHUANG_ACTION_LOGOUT);
                    intent.setPackage("com.android.launcher3");
                    this.mContext.sendBroadcast(intent);
                } else {
                    this.mContext.sendBroadcast(new Intent(Configure.BroadcastKey.LING_CHUANG_ACTION_LOGOUT));
                }
            }
        }
        setLoginStatus(true);
        this.mHandler.sendEmptyMessageDelayed(0, 20000L);
        if (isManagerSetServerIp()) {
            judgeCanConnectServer();
            setManagerSetServerIp(false);
        } else {
            syncIp(true);
        }
    }

    public void setUserInfo(ContentValues contentValues, UserInfo userInfo) {
        contentValues.put("id", userInfo.getUserId());
        contentValues.put("name", userInfo.getUserName());
        contentValues.put("key", userInfo.getUserKey());
        contentValues.put("number", userInfo.getUserNumber());
        contentValues.put("mark_name", userInfo.getUserMarkName());
        contentValues.put("phone", userInfo.getUserPhone());
        contentValues.put("account", userInfo.getUserAccount());
        contentValues.put("login_count", userInfo.getUserLoginCount());
        contentValues.put("cfg", userInfo.getUserCfg());
        contentValues.put("gpId", userInfo.getUserGpId());
        contentValues.put("last_login_date", userInfo.getUserLastLoginDate());
        contentValues.put("year", userInfo.getUserYear());
        contentValues.put("type", userInfo.getUserType());
        contentValues.put("sublist", userInfo.getUserSublist());
        contentValues.put("classlist", userInfo.getUserClasslist());
        contentValues.put("sex", userInfo.getUserSex());
        contentValues.put("isreg", userInfo.getUserIsreg());
        contentValues.put("config", userInfo.getUserConfig());
        contentValues.put("rights", userInfo.getUserRights());
        contentValues.put("grade_name", userInfo.getUserGradeName());
        contentValues.put("grade", userInfo.getUserGrade());
        contentValues.put("job", userInfo.getUserJob());
        contentValues.put("icon", userInfo.getUserIcon());
        contentValues.put("classname", userInfo.getUserClassName());
        contentValues.put("classid", userInfo.getUserClassId());
        contentValues.put("baseUrl", userInfo.getUserBaseUrl());
        contentValues.put("cdnUrl", userInfo.getUserCdnUrl());
        contentValues.put("connect", Integer.valueOf(userInfo.getUserConnectStatus()));
        contentValues.put("lock", Integer.valueOf(userInfo.getUserLockStatus()));
        contentValues.put("broadcast", Integer.valueOf(userInfo.getUserBroadcastStatus()));
        contentValues.put("black", Integer.valueOf(userInfo.getUserBlackStatus()));
        contentValues.put("teacherIP", userInfo.getUserTeacherIP());
        contentValues.put("courseId", userInfo.getUserCourseId());
        contentValues.put("knowledgeId", userInfo.getUserKnowledgeId());
        contentValues.put("uiMode", Integer.valueOf(userInfo.getUIMode()));
        contentValues.put("content", userInfo.getContent());
    }

    public void saveLoginInfo(String str, String str2, String str3, boolean z) {
        try {
            if (!str.trim().equalsIgnoreCase("") && !str2.trim().equalsIgnoreCase("") && !str3.trim().equalsIgnoreCase("")) {
                MoHenApplication.moHenSelf.setVPNServerDomin(str);
                MoHenApplication.moHenSelf.setUserNumber(str2);
                MoHenApplication.moHenSelf.setPasswrod(str3);
                MoHenApplication.moHenSelf.setRemember(z);
                FileUtil.saveByteToFile(SecretUtil.encryptPassword(str + "&" + str2 + "&" + str3).getBytes(), Configure.MOHEN_SHARE);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void saveMoreLoginInfo(String str, String str2) {
        JSONArray jSONArray;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("domain", (Object) str);
        jSONObject.put("number", (Object) str2);
        if (new File(Configure.MOHEN_MORE_SHARE).exists()) {
            jSONArray = JSONArray.parseArray(SecretUtil.decryptPassword(FileUtil.readSaveNumber(Configure.MOHEN_MORE_SHARE)));
            for (int i = 0; i < jSONArray.size(); i++) {
                if (jSONArray.getJSONObject(i).getString("number").equals(str2)) {
                    jSONArray.remove(i);
                    break;
                }
            }
        } else {
            jSONArray = new JSONArray();
        }
        jSONArray.add(jSONObject);
        FileUtil.saveByteToFile(SecretUtil.encryptPassword(jSONArray.toString()).getBytes(StandardCharsets.UTF_8), Configure.MOHEN_MORE_SHARE);
    }

    public void removeMoreLoginInfo(String str) {
        if (new File(Configure.MOHEN_MORE_SHARE).exists()) {
            JSONArray array = JSONArray.parseArray(SecretUtil.decryptPassword(FileUtil.readSaveNumber(Configure.MOHEN_MORE_SHARE)));
            for (int i = 0; i < array.size(); i++) {
                if (array.getJSONObject(i).getString("number").equals(str)) {
                    array.remove(i);
                    break;
                }
            }
            FileUtil.saveByteToFile(SecretUtil.encryptPassword(array.toString()).getBytes(StandardCharsets.UTF_8), Configure.MOHEN_MORE_SHARE);
        }
    }

    public void setLoginInfo(EditText editText, EditText editText2, EditText editText3) {
        editText.setText(MoHenApplication.moHenSelf.getVPNServerDomin());
        editText2.setText(MoHenApplication.moHenSelf.getUserNumber());
        editText3.setText(MoHenApplication.moHenSelf.getPassword());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncIp(boolean z) {
        int i = this.nowSyncTimes + 1;
        this.nowSyncTimes = i;
        if (i >= 4) {
            Toast.makeText(this.mContext, "同步ip出错，请检测域名是否输入正确", 0).show();
            this.nowSyncTimes = 0;
            LoginCallback loginCallback = this.mCallback;
            if (loginCallback != null) {
                loginCallback.syncError();
                return;
            }
            return;
        }
        this.syncDomain = z;
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("Sync"));
        serviceIntent.putExtra("mode", Configure.transferUrl("SyncIPExt"));
        serviceIntent.putExtra("domain", Configure.transferUrl(MoHenApplication.moHenSelf.getVPNServerDomin()));
        serviceIntent.putExtra(CFG.SyncIPExt.useDominLogin, z);
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 37);
        this.mContext.bindService(serviceIntent, this.conn, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void judgeCanConnectServer() {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("School"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getTime"));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 100);
        this.mContext.bindService(serviceIntent, this.conn, 1);
    }

    public void getSoftwareSettings() {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("School"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getSetting"));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("firstTime", true);
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 89);
        this.mContext.bindService(serviceIntent, this.conn, 1);
    }

    public void getSoftwareSettingsWithOutSchool() {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("School"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getSetting"));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 101);
        this.mContext.bindService(serviceIntent, this.conn, 1);
    }

    public void login() {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("School"));
        serviceIntent.putExtra("mode", Configure.transferUrl("login"));
        serviceIntent.putExtra("key", "");
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("name", Configure.transferUrl(MoHenApplication.moHenSelf.getUserNumber()));
        serviceIntent.putExtra("pwd", Configure.transferUrl(MoHenApplication.moHenSelf.getPassword()));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 1);
        this.mContext.bindService(serviceIntent, this.conn, 1);
    }

    public void getForbidActivityInfo() {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("Manage"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getAppRules"));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 105);
        this.mContext.bindService(serviceIntent, this.conn, 1);
    }

    private RequestParams getControlParams(String str, String str2) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("openId", str + str2);
        return requestParams;
    }

    public void disableEditTextNumber(final EditText editText) {
        if (editText != null) {
            editText.setFocusable(false);
            editText.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.login.LoginHelper.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (editText.getId() == R.id.etAccountInput) {
                        Toast.makeText(LoginHelper.this.mContext, LoginHelper.this.mContext.getString(R.string.lock_number_remind), 0).show();
                    } else if (editText.getId() == R.id.etDominInput) {
                        Toast.makeText(LoginHelper.this.mContext, LoginHelper.this.mContext.getString(R.string.lock_domin_remind), 0).show();
                    }
                }
            });
        }
    }

    public void enableEditTextNumber(EditText editText) {
        editText.setOnClickListener(null);
        editText.setFocusableInTouchMode(true);
        editText.setFocusable(true);
        editText.requestFocus();
    }

    public static void enableEditText(EditText editText) {
        editText.setOnClickListener(null);
        editText.setFocusableInTouchMode(true);
        editText.setFocusable(true);
        editText.requestFocus();
    }

    public static boolean isManagerSetServerIp() {
        return isManagerSetServerIp;
    }

    public static void setManagerSetServerIp(boolean z) {
        isManagerSetServerIp = z;
    }

    public static boolean isLoginStatus() {
        return isLoginStatus;
    }

    public static void setLoginStatus(boolean z) {
        isLoginStatus = z;
    }

    public static void saveSyncInfo(Context context, String str, String str2, String str3) {
        Log.d("johnson", "save base url schoolIp is " + str + ", vpnIp is " + str2 + ", schoolId is " + str3);
        if (str.equals("")) {
            Log.d("johnson", "save base url 1");
            MoHenApplication.moHenSelf.showToast(context.getString(R.string.school_domin_is_not_set));
            return;
        }
        Log.d("johnson", "save base url 2");
        if (str2.equals("")) {
            Log.d("johnson", "save base url 21");
            if (StringUtil.isContainIp(str)) {
                Log.d("johnson", "save base url 211");
                Log.d("johnson", "save base url is http://" + str);
                MoHenApplication.moHenSelf.setServerAddressPrelude("http://" + str);
            } else {
                Log.d("johnson", "save base url 212");
                Log.d("johnson", "save base url is https://" + str);
                MoHenApplication.moHenSelf.setServerAddressPrelude("https://" + str);
            }
            MoHenApplication.moHenSelf.setVPNServerAddressPrelude(str2);
            MoHenApplication.moHenSelf.showToast(context.getString(R.string.ip_sync_success));
        } else {
            Log.d("johnson", "save base url 22");
            if (StringUtil.isIpAddr(str)) {
                Log.d("johnson", "save base url 221");
                Log.d("johnson", "save base url is http://" + str);
                MoHenApplication.moHenSelf.setServerAddressPrelude("http://" + str);
            } else {
                Log.d("johnson", "save base url 222");
                Log.d("johnson", "save base url is https://" + str);
                MoHenApplication.moHenSelf.setServerAddressPrelude("https://" + str);
            }
            MoHenApplication.moHenSelf.setVPNServerAddressPrelude("http://" + str2);
            MoHenApplication.moHenSelf.showToast(context.getString(R.string.ip_sync_success));
        }
        MoHenApplication.moHenSelf.setSchoolId(str3);
    }
}
