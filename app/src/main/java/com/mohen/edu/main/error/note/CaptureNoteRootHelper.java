package com.mohen.edu.main.error.note;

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
import com.mohen.edu.main.database.entity.CaptureNoteBook;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.PermissionManager;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CaptureNoteRootHelper {
    private String course;
    private String courseId;
    private IHttpService iHttpService;
    private Context mContext;
    private GetRootListener mListener;
    private DbManager mManager;
    private int position;
    private String userId;
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.error.note.CaptureNoteRootHelper.1
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            CaptureNoteRootHelper.this.iHttpService = null;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                CaptureNoteRootHelper.this.mContext.unbindService(CaptureNoteRootHelper.this.conn);
            }
            CaptureNoteRootHelper.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                CaptureNoteRootHelper.this.iHttpService.registorCallback(CaptureNoteRootHelper.this.iCallback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    };
    private ICallback.Stub iCallback = new ICallback.Stub() { // from class: com.mohen.edu.main.error.note.CaptureNoteRootHelper.2
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            if (i != 83) {
                return;
            }
            CaptureNoteRootHelper.this.mListener.getRootFail(str, CaptureNoteRootHelper.this.position);
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (i != 83) {
                return;
            }
            Log.d("johnson", "result is " + str);
            try {
                String string = new JSONObject(str).getString("_id");
                CaptureNoteBook captureNoteBook = new CaptureNoteBook();
                captureNoteBook.setCourse(CaptureNoteRootHelper.this.course);
                captureNoteBook.setCourseId(CaptureNoteRootHelper.this.courseId);
                captureNoteBook.setId(string);
                captureNoteBook.setUserId(CaptureNoteRootHelper.this.userId);
                CaptureNoteRootHelper.this.mManager.insertCaptureNote(captureNoteBook);
                CaptureNoteRootHelper.this.mListener.getRootSuccess(string, CaptureNoteRootHelper.this.position);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };

    public interface GetRootListener {
        void getRootFail(String str, int i);

        void getRootSuccess(String str, int i);
    }

    public CaptureNoteRootHelper(Context context) {
        this.mContext = context;
        this.mManager = DbManager.getInstance(context);
    }

    public void setGetRootListener(GetRootListener getRootListener) {
        this.mListener = getRootListener;
    }

    public void checkNoteRoot(String str, String str2, String str3, String str4, int i) {
        if (isNoteRootExist(str2, str4)) {
            String captureNoteRootId = this.mManager.getCaptureNoteRootId(str2, str4);
            if (captureNoteRootId.equals("")) {
                this.mListener.getRootFail("unknown error", i);
                return;
            } else {
                this.mListener.getRootSuccess(captureNoteRootId, i);
                return;
            }
        }
        getNoteRoot(str, str2, str4, str3, i);
    }

    public boolean isNoteRootExist(String str, String str2) {
        return this.mManager.isCaptureNoteBookExist(str, str2);
    }

    public void getNoteRoot(String str, String str2, String str3, String str4, int i) {
        this.course = str;
        this.courseId = str2;
        this.userId = str3;
        this.position = i;
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("MySpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getPicNoteRoot"));
        serviceIntent.putExtra("key", Configure.transferUrl(str4));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("subid", Configure.transferUrl(str2));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 83);
        this.mContext.bindService(serviceIntent, this.conn, 1);
    }
}
