package com.mohen.edu.main.login;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.PermissionManager;

/* JADX INFO: loaded from: classes.dex */
public class LauncherHelper {
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.login.LauncherHelper.1
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            LauncherHelper.this.iHttpService = null;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                LauncherHelper.this.mContext.unbindService(LauncherHelper.this.conn);
            }
            LauncherHelper.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                LauncherHelper.this.iHttpService.registorCallback(LauncherHelper.this.iCallback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    };
    private ICallback.Stub iCallback = new ICallback.Stub() { // from class: com.mohen.edu.main.login.LauncherHelper.2
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
            if (i == 105) {
                if (LauncherHelper.this.mCallback != null) {
                    LauncherHelper.this.mCallback.startGetForbidActivitys();
                }
            } else {
                if (i != 89 || LauncherHelper.this.mCallback == null) {
                    return;
                }
                LauncherHelper.this.mCallback.startGetSoftWareSettings();
            }
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            if (i == 105) {
                if (LauncherHelper.this.mCallback != null) {
                    LauncherHelper.this.mCallback.getForbidActivitysResult(false, null, str);
                }
            } else {
                if (i != 89 || LauncherHelper.this.mCallback == null) {
                    return;
                }
                LauncherHelper.this.mCallback.getSoftwareSettingsResult(false, null, str);
            }
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (i != 89) {
                if (i == 105 && LauncherHelper.this.mCallback != null) {
                    LauncherHelper.this.mCallback.getForbidActivitysResult(true, str, null);
                    return;
                }
                return;
            }
            Log.d("johnson", "~~~~~~~~TYPE_GET_CLIENT_SETTINGS");
            if (LauncherHelper.this.mCallback != null) {
                LauncherHelper.this.mCallback.getSoftwareSettingsResult(true, str, null);
            }
        }
    };
    private IHttpService iHttpService;
    private LauncherCallback mCallback;
    private Context mContext;
    private UserInfo userInfo;

    public interface LauncherCallback {
        void getForbidActivitysResult(boolean z, String str, String str2);

        void getSoftwareSettingsResult(boolean z, String str, String str2);

        void startGetForbidActivitys();

        void startGetSoftWareSettings();
    }

    public void setLauncherCallback(LauncherCallback launcherCallback) {
        this.mCallback = launcherCallback;
    }

    public LauncherHelper(Context context, UserInfo userInfo) {
        this.mContext = context;
        this.userInfo = userInfo;
    }

    public LauncherHelper(Context context, LauncherCallback launcherCallback, UserInfo userInfo) {
        this.mContext = context;
        this.mCallback = launcherCallback;
        this.userInfo = userInfo;
    }

    public void getForbidActivityInfo() {
        Log.d("johnson", "getForbidActivityInfo ");
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("Manage"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getAppRules"));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 105);
        this.mContext.bindService(serviceIntent, this.conn, 1);
    }

    public void getSoftwareSettings() {
        Log.d("johnson", "~~~~~~~~getSoftwareSettings");
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("School"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getSetting"));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("firstTime", false);
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 89);
        this.mContext.bindService(serviceIntent, this.conn, 1);
    }
}
