package com.mohen.edu.main.practice;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.bean.CorrectBean;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.BitmapUtil;
import com.mohen.edu.main.util.JsonUtil;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.RichFile;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class CommitModel {
    private int bitmapHeight;
    private String content;
    private IHttpService iHttpService;
    private Context mContext;
    private SubmitListener mSubmitListener;
    private UserInfo myInfo;
    private int practiceFormat;
    private int practiceType;
    private int viewHeight;
    private int viewWidth;
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.practice.CommitModel.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                CommitModel.this.mContext.getApplicationContext().unbindService(CommitModel.this.conn);
            }
            CommitModel.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                CommitModel.this.iHttpService.registorCallback(CommitModel.this.callback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            CommitModel.this.iHttpService = null;
        }
    };
    private ICallback.Stub callback = new ICallback.Stub() { // from class: com.mohen.edu.main.practice.CommitModel.2
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            CommitModel.this.mSubmitListener.submitAchieve(i, str);
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            CommitModel.this.mSubmitListener.submitFail(i, str);
        }
    };

    public interface SubmitListener {
        void submitAchieve(int i, String str);

        void submitFail(int i, String str);
    }

    public CommitModel(Context context, UserInfo userInfo) {
        this.mContext = context;
        this.myInfo = userInfo;
    }

    public CommitModel(Context context, UserInfo userInfo, int i, String str, int i2, int i3) {
        this.mContext = context;
        this.myInfo = userInfo;
        this.content = str;
        this.bitmapHeight = i;
        this.viewWidth = i2;
        this.viewHeight = i3;
    }

    public CommitModel(Context context, UserInfo userInfo, int i, int i2, String str, int i3) {
        this.mContext = context;
        this.myInfo = userInfo;
        this.practiceType = i;
        this.practiceFormat = i2;
        this.content = str;
        this.bitmapHeight = i3;
    }

    public void updateBitmapHeight(int i) {
        this.bitmapHeight = i;
    }

    public void setSubmitListener(SubmitListener submitListener) {
        this.mSubmitListener = submitListener;
    }

    public void submit(String str, PracticeBoardView practiceBoardView) {
        int practiceStatus = PracticeHelper.getPracticeStatus(str);
        int practiceType = PracticeHelper.getPracticeType(str);
        if (practiceStatus != 0) {
            if (practiceStatus == 2 || practiceStatus == 1) {
                submitCorrect(practiceBoardView);
                return;
            }
            return;
        }
        if (practiceType == 1) {
            submitAnswer(0, ContentParser.getMyLocusPath(this.content, this.myInfo.getUserId()), "", this.viewWidth + "*" + this.viewHeight);
            return;
        }
        if (practiceType == 3) {
            submitAnswer(3, ContentParser.getAnswerTotalLocus(this.content), "", "");
        } else if (practiceType == 2) {
            if (!new File(ContentParser.getPracticeRealCapturePhotoPath(this.content, this.myInfo.getUserId())).exists()) {
                BitmapUtil.saveDrawableResource(this.mContext, ContentParser.getPracticeRealCapturePhotoPath(this.content, this.myInfo.getUserId()), R.drawable.photo_practice_default);
            }
            submitAnswer(1, ContentParser.getPracticeRealCapturePhotoPath(this.content, this.myInfo.getUserId()), "", this.viewWidth + "*" + this.viewHeight);
        }
    }

    public void submitNoteLocus(String str, String str2) {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("ClassSpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("subAnswer"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.myInfo.getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("id", Configure.transferUrl(ContentParser.parserBmpId(str2)));
        serviceIntent.putExtra("cfg", "");
        serviceIntent.putExtra("file", str);
        serviceIntent.putExtra("type", 0);
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 22);
        this.mContext.getApplicationContext().bindService(serviceIntent, this.conn, 1);
    }

    private void submitCorrect(PracticeBoardView practiceBoardView) {
        String strCollectScoreInfo = practiceBoardView.collectScoreInfo();
        RichFile richFile = new RichFile();
        CorrectBean correctBean = new CorrectBean();
        correctBean.setFileName(ContentParser.getMyCorretPath(this.content, this.myInfo.getUserId()));
        richFile.addFile(1, JsonUtil.editJsonMessageConfig(correctBean), ContentParser.getMyCorretPath(this.content, this.myInfo.getUserId()));
        richFile.addFile(0, strCollectScoreInfo, null);
        richFile.outPut(ContentParser.getFileTotalCorrect(this.content, this.myInfo.getUserId()));
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("ClassSpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("subEach"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.myInfo.getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("id", Configure.transferUrl(ContentParser.parserBmpId(this.content)));
        serviceIntent.putExtra("type", Configure.transferUrl("1"));
        serviceIntent.putExtra("file", ContentParser.getFileTotalCorrect(this.content, this.myInfo.getUserId()));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 23);
        this.mContext.getApplicationContext().bindService(serviceIntent, this.conn, 1);
    }

    private void submitAnswer(int i, String str, String str2, String str3) {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("ClassSpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("subAnswer"));
        if (this.myInfo == null) {
            Context context = this.mContext;
            ((BaseActivity) context).parentToast(context.getString(R.string.lost_user_info_login_again));
            MoHenApplication.moHenSelf.executeLogout();
        }
        serviceIntent.putExtra("key", Configure.transferUrl(this.myInfo.getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("id", Configure.transferUrl(ContentParser.parserBmpId(this.content)));
        serviceIntent.putExtra("cfg", Configure.transferUrl(str2));
        serviceIntent.putExtra("file", str);
        serviceIntent.putExtra("type", i);
        serviceIntent.putExtra("solution", str3);
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 22);
        this.mContext.getApplicationContext().bindService(serviceIntent, this.conn, 1);
    }
}
