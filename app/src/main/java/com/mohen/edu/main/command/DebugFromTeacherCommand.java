package com.mohen.edu.main.command;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.CFG;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.view.CommonProgressDialog;
import com.mohen.practice.MoHenPractice;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class DebugFromTeacherCommand extends MoHenCommand {
    private Context context;
    private IHttpService iHttpService;
    private CommonProgressDialog progressDialog;
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.command.DebugFromTeacherCommand.3
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                DebugFromTeacherCommand.this.context.getApplicationContext().unbindService(DebugFromTeacherCommand.this.conn);
            }
            DebugFromTeacherCommand.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                DebugFromTeacherCommand.this.iHttpService.registorCallback(DebugFromTeacherCommand.this.callback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            DebugFromTeacherCommand.this.iHttpService = null;
        }
    };
    private ICallback.Stub callback = new ICallback.Stub() { // from class: com.mohen.edu.main.command.DebugFromTeacherCommand.4
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            if (i != 114) {
                return;
            }
            Log.d("johnson", "get item info onError " + str);
            MoHenApplication.moHenSelf.showToast("获取PDF试题信息失败：" + str);
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (i != 114) {
                return;
            }
            Log.d("johnson", "get item info success " + str);
            DebugFromTeacherCommand.this.openPractice(str);
        }
    };

    public boolean open(Context context, String str) {
        Log.d("johnson", "DebugFromTeacherCommand open");
        try {
            this.context = context;
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("cmd");
            String string2 = jSONObject.getString("mode");
            if (string.equalsIgnoreCase("Launcher") && string2.equalsIgnoreCase("OpenTi")) {
                Log.d("johnson", "will open practice");
                String string3 = jSONObject.getString("oid");
                Intent serviceIntent = PermissionManager.getServiceIntent(this.context);
                serviceIntent.putExtra("cmd", Configure.transferUrl("ClassSpace"));
                serviceIntent.putExtra("mode", Configure.transferUrl(CFG.CLASS_SPACE.getNode.myMode));
                serviceIntent.putExtra("key", Configure.transferUrl(((BaseActivity) this.context).getMyInfo().getUserKey()));
                serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
                serviceIntent.putExtra("id", Configure.transferUrl(string3));
                serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 114);
                this.context.getApplicationContext().bindService(serviceIntent, this.conn, 1);
                Log.d("johnson", "bind service to get practice");
            } else if (string.equalsIgnoreCase(CFG.Ti.cmd) && string2.equalsIgnoreCase("SubCurrentTi")) {
                sendForceCommitBroadcast();
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return super.open(context);
    }

    private void sendForceCommitBroadcast() {
        Intent intent = new Intent();
        intent.setAction("auto create answer commit");
        this.context.sendBroadcast(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openPractice(String str) {
        Log.d("johnson", "DebugFromTeacherCommand execute open practice");
        MoHenApplication.hookWebView();
        UserInfo myInfo = ((BaseActivity) this.context).getMyInfo();
        MoHenPractice.init(this.context.getApplicationContext(), 0, myInfo.getUserKey(), myInfo.getUserId(), ProtectedEyesUtils.getUIMode(), DevicesModel.getDeviceStyle(), MoHenApplication.moHenSelf.getFunctionHideCorrect(), Configure.isOldVersion, MoHenApplication.moHenSelf.isControlHand());
        MoHenPractice.setDomain(MoHenApplication.moHenSelf.getVPNServerDomin()).setHeader(ImportantUrl.getActualAddressPreURL()).setCdnHeader(Configure.CDN_DOWNLOAD_URL);
        MoHenPractice.setSchoolName(myInfo.getUserSchool());
        MoHenPractice title = MoHenPractice.setUserName(myInfo.getUserName()).setTitle("debug");
        title.setProgressDialogCallback(new MoHenPractice.ProgressDialogCallback() { // from class: com.mohen.edu.main.command.DebugFromTeacherCommand.1
            @Override // com.mohen.practice.MoHenPractice.ProgressDialogCallback
            public void setMessage(String str2) {
                ((BaseActivity) DebugFromTeacherCommand.this.context).showDialog(str2);
            }

            @Override // com.mohen.practice.MoHenPractice.ProgressDialogCallback
            public void dialogDismiss() {
                ((BaseActivity) DebugFromTeacherCommand.this.context).dismissDialog();
            }
        });
        title.setPracticeTimeCallback(new MoHenPractice.PracticeTimeCallback() { // from class: com.mohen.edu.main.command.DebugFromTeacherCommand.2
            @Override // com.mohen.practice.MoHenPractice.PracticeTimeCallback
            public void syncServerTimeFail(String str2) {
                MoHenApplication.moHenSelf.showToast("同步后台时间失败：" + str2);
            }

            @Override // com.mohen.practice.MoHenPractice.PracticeTimeCallback
            public void openForbidForNotArriveTime() {
                MoHenApplication.moHenSelf.showToast("试题已下载，尚未到达设定的试题作答时间，请稍候打开试题");
                ((BaseActivity) DebugFromTeacherCommand.this.context).dismissDialog();
            }
        });
        title.downloadPDFByInfo(str);
    }
}
