package com.mohen.edu.main.util;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.server.HttpService;

/* JADX INFO: loaded from: classes2.dex */
public class SyncServerTimeUtils {
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.util.SyncServerTimeUtils.1
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            SyncServerTimeUtils.this.iHttpService = null;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                MoHenApplication.moHenSelf.getApplicationContext().unbindService(SyncServerTimeUtils.this.conn);
            }
            SyncServerTimeUtils.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                SyncServerTimeUtils.this.iHttpService.registorCallback(SyncServerTimeUtils.this.iCallback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    };
    private ICallback.Stub iCallback = new ICallback.Stub() { // from class: com.mohen.edu.main.util.SyncServerTimeUtils.2
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
            if (i != 41 || SyncServerTimeUtils.this.mCallback == null) {
                return;
            }
            SyncServerTimeUtils.this.mCallback.startGetServerTime();
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            if (i != 41 || SyncServerTimeUtils.this.mCallback == null) {
                return;
            }
            SyncServerTimeUtils.this.mCallback.getServerTimeFail(str);
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (i == 41 && SyncServerTimeUtils.this.mCallback != null) {
                if (str.contains("T")) {
                    String[] strArrSplit = str.split("T");
                    String str2 = strArrSplit[0];
                    String strSubstring = strArrSplit[1].substring(0, 8);
                    Configure.setCurDate(str2);
                    Configure.setCurTime(strSubstring);
                }
                SyncServerTimeUtils.this.mCallback.getServerTimeSuccess();
            }
        }
    };
    private IHttpService iHttpService;
    private SyncCallback mCallback;
    private Context mContext;

    public interface SyncCallback {
        void getServerTimeFail(String str);

        void getServerTimeSuccess();

        void startGetServerTime();
    }

    public SyncServerTimeUtils(Context context, SyncCallback syncCallback) {
        this.mContext = context;
        this.mCallback = syncCallback;
    }

    public void getServerTime(String str) {
        Intent serviceIntent = PermissionManager.getServiceIntent(MoHenApplication.moHenSelf.getApplicationContext());
        serviceIntent.putExtra("cmd", Configure.transferUrl("School"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getTime"));
        serviceIntent.putExtra("key", Configure.transferUrl(str));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 41);
        MoHenApplication.moHenSelf.getApplicationContext().bindService(serviceIntent, this.conn, 1);
    }
}
