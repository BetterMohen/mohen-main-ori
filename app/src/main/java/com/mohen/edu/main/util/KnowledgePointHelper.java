package com.mohen.edu.main.util;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.server.HttpService;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class KnowledgePointHelper {
    public static final String SAVE_KNOWLEDGE = Configure.MOHEN + "data.json";
    private IHttpService iHttpService;
    private KnowledgePointCallback mCallback;
    private Context mContext;
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.util.KnowledgePointHelper.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                KnowledgePointHelper.this.mContext.unbindService(KnowledgePointHelper.this.conn);
            }
            KnowledgePointHelper.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                KnowledgePointHelper.this.iHttpService.registorCallback(KnowledgePointHelper.this.callback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            KnowledgePointHelper.this.iHttpService = null;
        }
    };
    private ICallback.Stub callback = new ICallback.Stub() { // from class: com.mohen.edu.main.util.KnowledgePointHelper.2
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            if (i != 115) {
                if (i == 116 && KnowledgePointHelper.this.mCallback != null) {
                    KnowledgePointHelper.this.mCallback.getDataFail(str);
                    return;
                }
                return;
            }
            if (KnowledgePointHelper.this.mCallback != null) {
                KnowledgePointHelper.this.mCallback.getUUIDFail(str);
            }
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (i != 115) {
                if (i != 116) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    FileUtil.writeLogToFile(KnowledgePointHelper.SAVE_KNOWLEDGE, str);
                    String strOptString = jSONObject.optString("uuid");
                    if (strOptString.equalsIgnoreCase("")) {
                        KnowledgePointHelper.this.adapterOldVersion();
                    } else {
                        MoHenApplication.moHenSelf.setKnowledgeUUID(strOptString);
                        if (KnowledgePointHelper.this.mCallback != null) {
                            KnowledgePointHelper.this.mCallback.getDataSuccess();
                        }
                    }
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            try {
                String strOptString2 = new JSONObject(str).optString("uuid");
                if (KnowledgePointHelper.this.mCallback != null) {
                    KnowledgePointHelper.this.mCallback.getUUIDSuccess();
                }
                if (strOptString2.equalsIgnoreCase("")) {
                    KnowledgePointHelper.this.getKnowledgeData();
                    return;
                }
                if (strOptString2.equalsIgnoreCase(MoHenApplication.moHenSelf.getKnowledgeUUID())) {
                    if (KnowledgePointHelper.this.mCallback != null) {
                        KnowledgePointHelper.this.mCallback.getDataSuccess();
                    }
                } else {
                    File file = new File(KnowledgePointHelper.SAVE_KNOWLEDGE);
                    if (file.exists()) {
                        file.delete();
                    }
                    KnowledgePointHelper.this.getKnowledgeData();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    };

    public interface KnowledgePointCallback {
        void getDataFail(String str);

        void getDataSuccess();

        void getUUIDFail(String str);

        void getUUIDSuccess();
    }

    public KnowledgePointHelper(Context context, KnowledgePointCallback knowledgePointCallback) {
        this.mContext = context;
        this.mCallback = knowledgePointCallback;
    }

    public void init() {
        if (!new File(SAVE_KNOWLEDGE).exists()) {
            getKnowledgeData();
        } else {
            getKnowledgeUUID();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void adapterOldVersion() {
        if (new File(SAVE_KNOWLEDGE).exists()) {
            KnowledgePointCallback knowledgePointCallback = this.mCallback;
            if (knowledgePointCallback != null) {
                knowledgePointCallback.getDataSuccess();
                return;
            }
            return;
        }
        getKnowledgeData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getKnowledgeData() {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl(CFG.Ti.cmd));
        serviceIntent.putExtra("mode", Configure.transferUrl(CFG.Ti.mode));
        serviceIntent.putExtra("key", Configure.transferUrl(((BaseActivity) this.mContext).getMyInfo().getUserKey()));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 116);
        this.mContext.bindService(serviceIntent, this.conn, 1);
    }

    private void getKnowledgeUUID() {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl(CFG.Ti.cmd));
        serviceIntent.putExtra("mode", Configure.transferUrl(CFG.Ti.mode));
        serviceIntent.putExtra("key", Configure.transferUrl(((BaseActivity) this.mContext).getMyInfo().getUserKey()));
        serviceIntent.putExtra("type", Configure.transferUrl("1"));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 115);
        this.mContext.bindService(serviceIntent, this.conn, 1);
    }
}
