package com.mohen.edu.main.composition;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.NewCompositionData;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.Logger;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.ToolsUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CompositionListHelper {
    private String bookId;
    private String bookUUID;
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.composition.CompositionListHelper.1
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            CompositionListHelper.this.iHttpService = null;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                CompositionListHelper.this.mContext.unbindService(CompositionListHelper.this.conn);
            }
            CompositionListHelper.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                CompositionListHelper.this.iHttpService.registorCallback(CompositionListHelper.this.iCallback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    };
    private ICallback.Stub iCallback = new ICallback.Stub() { // from class: com.mohen.edu.main.composition.CompositionListHelper.2
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
            Logger.debug("login onstart");
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            if (i != 32) {
                return;
            }
            CompositionListHelper.this.mCallback.checkSuccess();
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (i != 32) {
                return;
            }
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    String string = jSONObject.getString("uuid");
                    String string2 = jSONObject.getString("_id");
                    String string3 = jSONObject.getString("name");
                    String string4 = jSONObject.getString("updateDate");
                    NewCompositionData newCompositionData = new NewCompositionData();
                    newCompositionData.setId(string2);
                    newCompositionData.setUid(CompositionListHelper.this.userId);
                    newCompositionData.setLocalCreateTime(DateUtil.getCurrentDetailTime());
                    newCompositionData.setMd5("");
                    newCompositionData.setName(string3);
                    newCompositionData.setNoteId(CompositionListHelper.this.bookUUID);
                    newCompositionData.setNumber(1);
                    newCompositionData.setSync(1);
                    newCompositionData.setSyncCreateTime(string4);
                    newCompositionData.setUuid(string);
                    if (CompositionListHelper.this.mManager.isCompositionDataExist(newCompositionData)) {
                        CompositionListHelper.this.mManager.updateCompositionData(newCompositionData);
                    } else {
                        CompositionListHelper.this.mManager.insertLocalCompostionData(newCompositionData);
                    }
                }
                CompositionListHelper.this.mCallback.checkSuccess();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };
    private IHttpService iHttpService;
    private CompositionListCallback mCallback;
    private Context mContext;
    private DbManager mManager;
    private String userId;
    private String userKey;

    public interface CompositionListCallback {
        void checkFail();

        void checkSuccess();
    }

    public CompositionListHelper(Context context, String str, String str2, String str3, String str4) {
        this.mContext = context;
        this.userId = str2;
        this.userKey = str;
        this.bookId = str3;
        this.bookUUID = str4;
        this.mManager = DbManager.getInstance(context);
    }

    public void setCompositionListCallback(CompositionListCallback compositionListCallback) {
        this.mCallback = compositionListCallback;
    }

    public void initCompositionList() {
        if (ToolsUtil.networkIsAvaliable(this.mContext)) {
            if (this.bookId.equals("")) {
                this.mCallback.checkSuccess();
                return;
            } else {
                getSyncCompositionData();
                return;
            }
        }
        if (this.bookUUID.equals("")) {
            this.mCallback.checkFail();
        } else {
            this.mCallback.checkSuccess();
        }
    }

    private void getSyncCompositionData() {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("MySpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getNotes"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.userKey));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("subid", Configure.transferUrl(this.bookId));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 32);
        this.mContext.bindService(serviceIntent, this.conn, 1);
    }
}
