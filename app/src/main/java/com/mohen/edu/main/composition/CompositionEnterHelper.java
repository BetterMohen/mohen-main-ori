package com.mohen.edu.main.composition;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.mohen.edu.main.R;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.note.NoteItem;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.Logger;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.ToolsUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CompositionEnterHelper {
    public static final String Composition_root_name = "composition_root";
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.composition.CompositionEnterHelper.1
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            CompositionEnterHelper.this.iHttpService = null;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                CompositionEnterHelper.this.mContext.unbindService(CompositionEnterHelper.this.conn);
            }
            CompositionEnterHelper.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                CompositionEnterHelper.this.iHttpService.registorCallback(CompositionEnterHelper.this.iCallback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    };
    private ICallback.Stub iCallback = new ICallback.Stub() { // from class: com.mohen.edu.main.composition.CompositionEnterHelper.2
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
            Logger.debug("login onstart");
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            if (i == 53 && CompositionEnterHelper.this.mCallback != null) {
                CompositionEnterHelper.this.mCallback.checkFail();
            }
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (i != 32) {
                if (i != 53) {
                    return;
                }
                try {
                    String string = new JSONObject(str).getString("_id");
                    NoteItem noteItem = new NoteItem();
                    noteItem.setParentId("composition_root");
                    noteItem.setCourse("语文");
                    noteItem.setNoteName("composition_root");
                    noteItem.setSingleNoteType(16);
                    noteItem.setPid(string);
                    noteItem.setShowProgress(false);
                    noteItem.setSync(1);
                    noteItem.setUuid("composition_root");
                    CompositionEnterHelper.this.mManager.insertCompositionBook(noteItem, CompositionEnterHelper.this.userId);
                    CompositionEnterHelper.this.getSyncCompositionBook();
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    String string2 = jSONObject.getString("uuid");
                    String string3 = jSONObject.getString("_id");
                    NoteItem noteItem2 = new NoteItem(CompositionEnterHelper.this.mManager.getCompositionRootId(CompositionEnterHelper.this.userId), CompositionEnterHelper.this.mContext.getString(R.string.course_chinese), jSONObject.getString("name"), 0, 16, string3, string2, 1, false, false, false);
                    if (CompositionEnterHelper.this.mManager.isCompositionBookExist(noteItem2)) {
                        CompositionEnterHelper.this.mManager.updateCompositionBook(noteItem2);
                    } else {
                        CompositionEnterHelper.this.mManager.insertCompositionBook(noteItem2, CompositionEnterHelper.this.userId);
                    }
                }
                if (CompositionEnterHelper.this.mCallback != null) {
                    CompositionEnterHelper.this.mCallback.checkSuccess();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };
    private IHttpService iHttpService;
    private CompositionEnterCallback mCallback;
    private Context mContext;
    private DbManager mManager;
    private String userId;
    private String userKey;

    public interface CompositionEnterCallback {
        void checkFail();

        void checkSuccess();
    }

    public CompositionEnterHelper(Context context, String str, String str2) {
        this.mContext = context;
        this.userKey = str;
        this.userId = str2;
        this.mManager = DbManager.getInstance(context);
    }

    public void setCompositionEnterCallback(CompositionEnterCallback compositionEnterCallback) {
        this.mCallback = compositionEnterCallback;
    }

    public void initCompositionEnter() {
        if (ToolsUtil.networkIsAvaliable(this.mContext)) {
            if (!this.mManager.isCompositionRootExist(this.userId)) {
                getCompositionRoot();
                return;
            } else {
                getSyncCompositionBook();
                return;
            }
        }
        if (!this.mManager.isCompositionRootExist(this.userId)) {
            this.mCallback.checkFail();
        } else {
            this.mCallback.checkSuccess();
        }
    }

    private void getCompositionRoot() {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("MySpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getEssayRoot"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.userKey));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 53);
        this.mContext.bindService(serviceIntent, this.conn, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getSyncCompositionBook() {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("MySpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getNotes"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.userKey));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("subid", Configure.transferUrl(this.mManager.getCompositionRootId(this.userId)));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 32);
        this.mContext.bindService(serviceIntent, this.conn, 1);
    }
}
