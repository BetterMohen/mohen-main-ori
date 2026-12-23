package com.mohen.edu.main.command;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.core.PracticeTool;
import com.mohen.edu.main.core.ServerFileProcessor;
import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.NewInformationData;
import com.mohen.edu.main.practice.PracticeHelper;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.util.SyncServerTimeUtils;
import com.mohen.ink.InkView;
import com.mohen.practice.MoHenPractice;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class OpenNewNote extends MoHenCommand implements ServerFileProcessor.ServerFileListener {
    private int curDate;
    private IHttpService iHttpService;
    private String id;
    private Context mContext;
    private DbManager mManager;
    private PracticeHelper mPracticeHelper;
    private int practiceOrNote;
    private UserInfo userInfo;
    private List<NewInformationData> curMessages = null;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.command.OpenNewNote.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 8) {
                MoHenApplication.moHenSelf.showToast(OpenNewNote.this.mContext.getString(R.string.load_fail_note_bitmap));
            } else if (message.what == 1) {
                MoHenApplication.moHenSelf.showToast(OpenNewNote.this.mContext.getString(R.string.load_fail_practice_bitmap));
            }
        }
    };
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.command.OpenNewNote.4
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                OpenNewNote.this.mContext.getApplicationContext().unbindService(OpenNewNote.this.conn);
            }
            OpenNewNote.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                OpenNewNote.this.iHttpService.registorCallback(OpenNewNote.this.callback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            OpenNewNote.this.iHttpService = null;
        }
    };
    private ICallback.Stub callback = new ICallback.Stub() { // from class: com.mohen.edu.main.command.OpenNewNote.5
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            ((BaseActivity) OpenNewNote.this.mContext).parentToast(str);
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            Log.d("johnson", "onCompelete:" + str);
            if (i == 21) {
                MoHenApplication.getDatabaseManager().deleteNewInformationDataByDate(OpenNewNote.this.curDate, 0);
                try {
                    ArrayList<NewInformationData> arrayListOptInformation = NewInformationData.optInformation(new JSONArray(str), 0, OpenNewNote.this.userInfo.getUserId());
                    if (arrayListOptInformation != null && arrayListOptInformation.size() > 0) {
                        OpenNewNote.this.mManager.insertInformationData(arrayListOptInformation);
                    }
                    if (MoHenApplication.moHenSelf.getFunctionRelatedHardware()) {
                        OpenNewNote openNewNote = OpenNewNote.this;
                        openNewNote.curMessages = openNewNote.mManager.queryAllObjectiveInformation(OpenNewNote.this.curDate);
                    } else {
                        OpenNewNote openNewNote2 = OpenNewNote.this;
                        openNewNote2.curMessages = openNewNote2.mManager.queryAllNewInformationDataByDate(OpenNewNote.this.curDate, 0);
                    }
                    for (int i2 = 0; i2 < OpenNewNote.this.curMessages.size(); i2++) {
                        if (OpenNewNote.this.id.equals(((NewInformationData) OpenNewNote.this.curMessages.get(i2)).getId())) {
                            if (ContentParser.parserPracticeFormat(((NewInformationData) OpenNewNote.this.curMessages.get(i2)).getContent()) != 0) {
                                try {
                                    String content = ((NewInformationData) OpenNewNote.this.curMessages.get(i2)).getContent();
                                    JSONObject jSONObject = new JSONObject(content);
                                    int i3 = jSONObject.getInt("exttype");
                                    int i4 = jSONObject.getInt("flag");
                                    if (i3 == 25 && i4 == 0 && ContentParser.parserPracticeFormat(content) == 6) {
                                        Log.d("johnson", "open pdf");
                                        if (Configure.getNowManagerPractice() != null) {
                                            Configure.getNowManagerPractice().finish();
                                        }
                                        OpenNewNote.this.openPracticeModule(content);
                                    } else if (ContentParser.parserChangeExist(content)) {
                                        Log.d("johnson", "command look");
                                        OpenNewNote.this.mPracticeHelper = new PracticeHelper(OpenNewNote.this.mContext, OpenNewNote.this.userInfo, content, 0, Configure.getCurDate());
                                        OpenNewNote.this.mPracticeHelper.openPractice();
                                    } else if (ContentParser.parserCorretExist(content)) {
                                        Log.d("johnson", "command correct");
                                        OpenNewNote.this.mPracticeHelper = new PracticeHelper(OpenNewNote.this.mContext, OpenNewNote.this.userInfo, content, 1, Configure.getCurDate());
                                        OpenNewNote.this.mPracticeHelper.openPractice();
                                    } else {
                                        Log.d("johnson", "command do");
                                        OpenNewNote.this.mPracticeHelper = new PracticeHelper(OpenNewNote.this.mContext, OpenNewNote.this.userInfo, content, 0, Configure.getCurDate());
                                        OpenNewNote.this.mPracticeHelper.openPractice();
                                    }
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            } else {
                                OpenNewNote openNewNote3 = OpenNewNote.this;
                                ServerFileProcessor.loadNotePic(openNewNote3, openNewNote3.userInfo, ((NewInformationData) OpenNewNote.this.curMessages.get(i2)).getId(), ((NewInformationData) OpenNewNote.this.curMessages.get(i2)).getContent(), -1, 0);
                            }
                        }
                    }
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        }
    };

    enum SERVER_TYPE {
        Teach,
        Service
    }

    public void setWorkId(String str, int i) {
        Log.d("johnson", "this practice id is " + str);
        this.id = str;
        this.practiceOrNote = i;
    }

    @Override // com.mohen.edu.main.command.MoHenCommand, com.mohen.edu.main.command.MoHenCommandInterface
    public boolean open(Context context) {
        Log.d("johnson", "OpenNewNote open~");
        this.mContext = context;
        this.userInfo = ((BaseActivity) context).getMyInfo();
        if (Configure.isOldVersion) {
            if (this.userInfo == null) {
                MoHenApplication.moHenSelf.executeLogout();
            } else {
                new SyncServerTimeUtils(this.mContext, new SyncServerTimeUtils.SyncCallback() { // from class: com.mohen.edu.main.command.OpenNewNote.2
                    @Override // com.mohen.edu.main.util.SyncServerTimeUtils.SyncCallback
                    public void startGetServerTime() {
                    }

                    @Override // com.mohen.edu.main.util.SyncServerTimeUtils.SyncCallback
                    public void getServerTimeSuccess() {
                        MoHenApplication.moHenSelf.showToast("同步时间成功");
                        OpenNewNote.this.getCurPractice();
                    }

                    @Override // com.mohen.edu.main.util.SyncServerTimeUtils.SyncCallback
                    public void getServerTimeFail(String str) {
                        MoHenApplication.moHenSelf.showToast("同步后台时间失败，使用平板日期加载试题");
                        OpenNewNote.this.getCurPractice();
                    }
                }).getServerTime(this.userInfo.getUserKey());
            }
        } else if (this.userInfo != null) {
            MoHenApplication.hookWebView();
            MoHenPractice moHenPracticeInit = MoHenPractice.init(this.mContext, "", ImportantUrl.getActualAddressPreURL(), this.userInfo.getUserKey(), this.userInfo.getUserId(), this.userInfo.getUserName(), this.userInfo.getUserSchool(), DevicesModel.getDeviceStyle(), DevicesModel.isUseFingerWrite(this.mContext, DevicesModel.getDeviceStyle()), Configure.isOldVersion, MoHenApplication.moHenSelf.isControlHand());
            moHenPracticeInit.startSuiTangSingle(this.id);
            moHenPracticeInit.setPracticeShowPenSettingsCallback(new MoHenPractice.PracticeShowPenSettingsCallback() { // from class: com.mohen.edu.main.command.OpenNewNote.3
                @Override // com.mohen.practice.MoHenPractice.PracticeShowPenSettingsCallback
                public void callShowPenSettings(View view, InkView inkView) {
                    Log.d("johnson", "openNewNote callShowSettings");
                    MoHenApplication.moHenSelf.setView(view);
                    MoHenApplication.moHenSelf.setInkView(inkView);
                    if (MoHenApplication.moHenSelf.getViewPageActivity() != null) {
                        MoHenApplication.moHenSelf.getViewPageActivity().showPenSettingsWindow();
                    }
                }

                @Override // com.mohen.practice.MoHenPractice.PracticeShowPenSettingsCallback
                public void onPause() {
                    MoHenApplication.moHenSelf.getViewPageActivity().runOnUiThread(new Runnable() { // from class: com.mohen.edu.main.command.OpenNewNote.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (MoHenApplication.moHenSelf.getPenSettingsWindow() == null || !MoHenApplication.moHenSelf.getPenSettingsWindow().isShowing()) {
                                return;
                            }
                            MoHenApplication.moHenSelf.getPenSettingsWindow().dismiss();
                        }
                    });
                }
            });
            PracticeTool.startSingleSuitang(this.mContext, this.userInfo, this.id);
        }
        return super.open(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getCurPractice() {
        this.curDate = DateUtil.transferDateOfYear(Configure.getCurDate());
        this.mManager = DbManager.getInstance(this.mContext);
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("ClassSpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getMyDoc"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.userInfo.getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("type", Configure.transferUrl(LatexConstant.Num_4));
        serviceIntent.putExtra("top", LatexConstant.Num_0);
        serviceIntent.putExtra("date", Configure.transferUrl(this.curDate + ""));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 21);
        this.mContext.getApplicationContext().bindService(serviceIntent, this.conn, 1);
    }

    @Override // com.mohen.edu.main.core.ServerFileProcessor.ServerFileListener
    public void loadSuccess(int i, int i2, String str, Object obj, int i3) {
        if (obj instanceof String) {
        }
    }

    @Override // com.mohen.edu.main.core.ServerFileProcessor.ServerFileListener
    public void loadFail(int i, int i2, String str, Object obj, int i3) {
        if (i == 8) {
            this.mHandler.sendEmptyMessage(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openPracticeModule(String str) {
        if (MoHenPractice.isIsOpen()) {
            MoHenPractice.closeCurPractice();
        }
        MoHenApplication.hookWebView();
        UserInfo myInfo = ((BaseActivity) this.mContext).getMyInfo();
        MoHenPractice.init(this.mContext, 0, myInfo.getUserKey(), myInfo.getUserId(), ProtectedEyesUtils.getUIMode(), DevicesModel.getDeviceStyle(), MoHenApplication.moHenSelf.getFunctionHideCorrect(), Configure.isOldVersion, MoHenApplication.moHenSelf.isControlHand());
        MoHenPractice.setDomain(MoHenApplication.moHenSelf.getVPNServerDomin()).setHeader(ImportantUrl.getActualAddressPreURL()).setCdnHeader(Configure.CDN_DOWNLOAD_URL);
        MoHenPractice.setSchoolName(myInfo.getUserSchool());
        MoHenPractice title = MoHenPractice.setUserName(myInfo.getUserName()).setTitle(this.mContext.getString(R.string.practice_mohen_title));
        title.setProgressDialogCallback(new MoHenPractice.ProgressDialogCallback() { // from class: com.mohen.edu.main.command.OpenNewNote.6
            @Override // com.mohen.practice.MoHenPractice.ProgressDialogCallback
            public void setMessage(String str2) {
                ((BaseActivity) OpenNewNote.this.mContext).showDialog(str2);
            }

            @Override // com.mohen.practice.MoHenPractice.ProgressDialogCallback
            public void dialogDismiss() {
                ((BaseActivity) OpenNewNote.this.mContext).dismissDialog();
            }
        });
        title.setPracticeTimeCallback(new MoHenPractice.PracticeTimeCallback() { // from class: com.mohen.edu.main.command.OpenNewNote.7
            @Override // com.mohen.practice.MoHenPractice.PracticeTimeCallback
            public void syncServerTimeFail(String str2) {
                MoHenApplication.moHenSelf.showToast("同步后台时间失败：" + str2);
            }

            @Override // com.mohen.practice.MoHenPractice.PracticeTimeCallback
            public void openForbidForNotArriveTime() {
                MoHenApplication.moHenSelf.showToast("试题已下载，尚未到达设定的试题作答时间，请稍候打开试题");
                ((BaseActivity) OpenNewNote.this.mContext).dismissDialog();
            }
        });
        title.downloadPDFByInfo(str);
    }
}
