package com.mohen.edu.main.core;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.webkit.JavascriptInterface;
import android.widget.Toast;
import com.downloader.Error;
import com.downloader.OnDownloadListener;
import com.downloader.OnProgressListener;
import com.downloader.PRDownloader;
import com.downloader.Progress;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.OldGuidanceActivity;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.CFG;
import com.mohen.edu.main.util.CdnUtils;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.JsonUtil;
import com.mohen.edu.main.util.MD5Utils;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.util.QuestionBankHelper;
import com.mohen.edu.main.util.RichFile;
import com.mohen.edu.main.util.UpgradeConfig;
import com.mohen.edu.main.util.UriUtils;
import com.mohen.edu.main.util.xml.MimeTypesTools;
import com.mohen.edu.main.video.VideoData;
import com.mohen.edu.main.video.VideoPlayerActivity;
import com.mohen.practice.MoHenPractice;
import com.mohen.practice.cfg.PracticeHelper;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import org.apache.http.protocol.HTTP;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.thirdparty.com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes.dex */
public class JSBridge {
    public static final int ACTION_OPEN_PRACTICE = 0;
    public static final int ACTION_PARSER_PRACTICE = 1;
    public static final String BROADCAST_FROM_TAI = "broadcast_from_tai";
    public static final int EXT_COMMON = 0;
    public static final int EXT_TYPE_PDF = 25;
    public static final int EXT_TYPE_TAI = 29;
    public static final int MSG_DOWNLOAD_FAIL = 2;
    public static final int MSG_DOWNLOAD_PROGRESS = 1;
    public static final int MSG_END_DOWNLOAD = 0;
    private Activity activity;
    private String curChoiceVideoContent;
    private IHttpService iHttpService;
    private CallThridApplicationCallback mCallback;
    private Context mContext;
    private IntentFilter mFilter;
    private QuestionBankHelper mQuestionBankHelper;
    private int curExtType = 0;
    private int curAction = 0;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.core.JSBridge.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            try {
                if (message.what == 0 || message.what == 2) {
                    ((OldGuidanceActivity) JSBridge.this.mContext).showDownloadProgress(false, -1);
                } else if (message.what == 1) {
                    ((OldGuidanceActivity) JSBridge.this.mContext).showDownloadProgress(true, ((Integer) message.obj).intValue());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };
    BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.core.JSBridge.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Log.d("johnson", "receive broacast " + intent.getAction().toString());
            if (!intent.getAction().toString().equalsIgnoreCase(JSBridge.BROADCAST_FROM_TAI) || JSBridge.this.mCallback == null) {
                return;
            }
            JSBridge.this.mCallback.callSuccess();
        }
    };
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.core.JSBridge.10
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                JSBridge.this.mContext.unbindService(JSBridge.this.conn);
            }
            JSBridge.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                JSBridge.this.iHttpService.registorCallback(JSBridge.this.callback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            JSBridge.this.iHttpService = null;
        }
    };
    private ICallback.Stub callback = new ICallback.Stub() { // from class: com.mohen.edu.main.core.JSBridge.11
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
            if (i == 103) {
                Log.d("johnson", "error message is " + str);
                MoHenApplication.moHenSelf.showToast("获取微课视频url错误" + str + "，请检查网络");
                return;
            }
            if (i == 104) {
                Log.d("johnson", "submit data fail:" + str);
                return;
            }
            if (i != 114) {
                return;
            }
            if (JSBridge.this.curExtType != 25) {
                if (JSBridge.this.curExtType != 0) {
                    if (JSBridge.this.curExtType == 29) {
                        MoHenApplication.moHenSelf.showToast("获取微课信息失败：" + str);
                        return;
                    }
                    return;
                }
                MoHenApplication.moHenSelf.showToast("获取文件信息失败：" + str);
                return;
            }
            Log.d("johnson", "get item info onError " + str);
            MoHenApplication.moHenSelf.showToast("获取PDF试题信息失败：" + str);
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (i == 103) {
                Log.d("johnson", "success result is " + str);
                Intent intent = new Intent(JSBridge.this.mContext, (Class<?>) VideoPlayerActivity.class);
                intent.putExtra("content", JSBridge.this.curChoiceVideoContent);
                intent.putExtra("url", str);
                JSBridge.this.mContext.startActivity(intent);
                return;
            }
            if (i == 104) {
                Log.d("johnson", "submit data result is " + str);
                if (JSBridge.this.mCallback != null) {
                    JSBridge.this.mCallback.callSuccess();
                    return;
                }
                return;
            }
            if (i != 114) {
                return;
            }
            Log.d("johnson", "get item info success " + str);
            if (JSBridge.this.curExtType == 25) {
                if (JSBridge.this.curAction == 0) {
                    JSBridge.this.openPracticeModule(str);
                    return;
                } else {
                    if (JSBridge.this.curAction == 1) {
                        Log.d("johnson", "get practice Info is " + str);
                        FileUtil.saveByteToFile(str.getBytes(), "/sdcard/mohen/practiceInfo.txt");
                        return;
                    }
                    return;
                }
            }
            if (JSBridge.this.curExtType == 0) {
                JSBridge.this.openFile(str);
            } else if (JSBridge.this.curExtType == 29) {
                JSBridge.this.openVideoTai(str);
            }
        }
    };

    public interface CallThridApplicationCallback {
        void callSuccess();
    }

    public JSBridge(Activity activity, Context context, CallThridApplicationCallback callThridApplicationCallback) {
        this.activity = activity;
        this.mContext = context;
        this.mCallback = callThridApplicationCallback;
        this.mQuestionBankHelper = new QuestionBankHelper(context);
        initBroadcast();
    }

    private void initBroadcast() {
        IntentFilter intentFilter = new IntentFilter();
        this.mFilter = intentFilter;
        intentFilter.addAction(BROADCAST_FROM_TAI);
        this.mContext.registerReceiver(this.mReceiver, this.mFilter);
    }

    public void cancelRegister() {
        this.mContext.unregisterReceiver(this.mReceiver);
    }

    @JavascriptInterface
    public void startOpen(String str) {
        Log.d("johnson", "call javascript startOpen " + str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i = jSONObject.getInt("ExtType");
            String string = jSONObject.getString("RunID");
            jSONObject.getString("fid");
            jSONObject.getString("Name");
            if (i != 25 && i != 29) {
                this.curExtType = 0;
                getItemInfo(string);
            } else if (i == 25) {
                if (Configure.isOldVersion) {
                    this.curExtType = 25;
                    this.curAction = 0;
                    getItemInfo(string);
                } else {
                    MoHenApplication.hookWebView();
                    this.curExtType = 25;
                    this.curAction = 0;
                    UserInfo myInfo = ((BaseActivity) this.activity).getMyInfo();
                    MoHenPractice.init(this.mContext, "", ImportantUrl.getActualAddressPreURL(), myInfo.getUserKey(), myInfo.getUserId(), myInfo.getUserName(), myInfo.getUserSchool(), DevicesModel.getDeviceStyle(), DevicesModel.isUseFingerWrite(this.mContext, DevicesModel.getDeviceStyle()), Configure.isOldVersion, MoHenApplication.moHenSelf.isControlHand()).startSuiTangSingle(string);
                }
            } else if (i == 29) {
                this.curExtType = 29;
                getItemInfo(string);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @JavascriptInterface
    public void callPracticeByWrongKnowledge(String str) {
        Log.d("johnson", "callPracticeByWrongKnowledge json is " + str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i = jSONObject.getInt("ExtType");
            String string = jSONObject.getString("RunID");
            if (i == 25) {
                this.curExtType = 25;
                this.curAction = 1;
                getItemInfo(string);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void getItemInfo(String str) {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("ClassSpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl(CFG.CLASS_SPACE.getNode.myMode));
        serviceIntent.putExtra("key", Configure.transferUrl(((BaseActivity) this.mContext).getMyInfo().getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("id", Configure.transferUrl(str));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 114);
        this.mContext.bindService(serviceIntent, this.conn, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openPracticeModule(String str) {
        MoHenApplication.hookWebView();
        UserInfo myInfo = ((BaseActivity) this.activity).getMyInfo();
        MoHenPractice.init(this.mContext, 0, myInfo.getUserKey(), myInfo.getUserId(), ProtectedEyesUtils.getUIMode(), DevicesModel.getDeviceStyle(), MoHenApplication.moHenSelf.getFunctionHideCorrect(), Configure.isOldVersion, MoHenApplication.moHenSelf.isControlHand());
        MoHenPractice.setDomain(MoHenApplication.moHenSelf.getVPNServerDomin()).setHeader(ImportantUrl.getActualAddressPreURL()).setCdnHeader(Configure.CDN_DOWNLOAD_URL);
        MoHenPractice.setSchoolName(myInfo.getUserSchool());
        MoHenPractice title = MoHenPractice.setUserName(myInfo.getUserName()).setTitle("墨痕练习题");
        title.setSubmitCallback(new MoHenPractice.SubmitSuccessCallback() { // from class: com.mohen.edu.main.core.JSBridge.3
            @Override // com.mohen.practice.MoHenPractice.SubmitSuccessCallback
            public void submitSuccess(String str2, String str3) {
                Log.d("johnson", "callback listen submit success");
                if (JSBridge.this.mCallback != null) {
                    JSBridge.this.mCallback.callSuccess();
                }
            }
        });
        title.setRequestCallback(new MoHenPractice.RequestMoreTestCallback() { // from class: com.mohen.edu.main.core.JSBridge.4
            @Override // com.mohen.practice.MoHenPractice.RequestMoreTestCallback
            public void executeRequest(String str2) {
                JSBridge.this.mQuestionBankHelper.getKey(MoHenApplication.moHenSelf.getVPNServerDomin(), MoHenApplication.moHenSelf.getUserNumber(), MoHenApplication.moHenSelf.getPassword(), str2);
            }
        });
        title.setProgressDialogCallback(new MoHenPractice.ProgressDialogCallback() { // from class: com.mohen.edu.main.core.JSBridge.5
            @Override // com.mohen.practice.MoHenPractice.ProgressDialogCallback
            public void setMessage(String str2) {
                ((BaseActivity) JSBridge.this.mContext).showDialog(str2);
            }

            @Override // com.mohen.practice.MoHenPractice.ProgressDialogCallback
            public void dialogDismiss() {
                ((BaseActivity) JSBridge.this.mContext).dismissDialog();
            }
        });
        title.setPracticeTimeCallback(new MoHenPractice.PracticeTimeCallback() { // from class: com.mohen.edu.main.core.JSBridge.6
            @Override // com.mohen.practice.MoHenPractice.PracticeTimeCallback
            public void syncServerTimeFail(String str2) {
                MoHenApplication.moHenSelf.showToast("同步后台时间失败：" + str2);
            }

            @Override // com.mohen.practice.MoHenPractice.PracticeTimeCallback
            public void openForbidForNotArriveTime() {
                MoHenApplication.moHenSelf.showToast("试题已下载，尚未到达设定的试题作答时间，请稍候打开试题");
                ((BaseActivity) JSBridge.this.mContext).dismissDialog();
            }
        });
        title.listenSubmitResult();
        title.downloadPDFByInfo(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openVideoTai(String str) {
        try {
            this.curChoiceVideoContent = str;
            getVideoUrl(new JSONObject(str).getJSONObject("examInfo").getString("third_id"));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void getVideoUrl(String str) {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("Cloud"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getTaiWK"));
        serviceIntent.putExtra("key", Configure.transferUrl(((BaseActivity) this.mContext).getMyInfo().getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("id", Configure.transferUrl(str));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 103);
        this.mContext.bindService(serviceIntent, this.conn, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openFile(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("name");
            String string2 = jSONObject.getString("fid");
            String string3 = jSONObject.getString("MD5");
            String string4 = jSONObject.getString("_id");
            File file = new File(Configure.GUIDANCE_METE + string);
            if (file.exists()) {
                if (new MD5Utils().getFileMD5(file.getAbsolutePath()).equalsIgnoreCase(string3)) {
                    openFileByApplication(file, string4);
                } else {
                    file.delete();
                    downloadFile(file, string2, string, string4);
                }
            } else {
                downloadFile(file, string2, string, string4);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void downloadFile(final File file, String str, final String str2, final String str3) {
        if (CdnUtils.isUseOldDownload()) {
            RequestParams requestParams = new RequestParams();
            requestParams.put("cmd", Configure.transferUrl("ClassSpace"));
            requestParams.put("mode", Configure.transferUrl("downloadByFid"));
            requestParams.put("key", Configure.transferUrl(((BaseActivity) this.activity).getMyInfo().getUserKey()));
            requestParams.put("rid", Configure.transferUrl(Configure.getRandomString()));
            requestParams.put("id", Configure.transferUrl(str));
            executeDownload(ImportantUrl.getActualAddressPreURL() + "?" + requestParams.toString(), str2, file, str3);
            return;
        }
        CdnUtils.getPracticeLocus(str, ((BaseActivity) this.activity).getMyInfo().getUserKey(), new CdnUtils.CdnCallback() { // from class: com.mohen.edu.main.core.JSBridge.7
            @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
            public void getCdnUrlSuccess(String str4) {
                JSBridge.this.executeDownload(str4, str2, file, str3);
            }

            @Override // com.mohen.edu.main.util.CdnUtils.CdnCallback
            public void getCdnUrlFail(final String str4) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.core.JSBridge.7.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Toast.makeText(JSBridge.this.mContext, str4, 0).show();
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeDownload(String str, String str2, final File file, final String str3) {
        PRDownloader.download(str, Configure.GUIDANCE_METE, str2).build().setOnProgressListener(new OnProgressListener() { // from class: com.mohen.edu.main.core.JSBridge.9
            @Override // com.downloader.OnProgressListener
            public void onProgress(Progress progress) {
                Log.d("johnson", "download progress is " + (progress.currentBytes / progress.totalBytes));
                int i = (int) ((progress.currentBytes * 100) / progress.totalBytes);
                Message message = new Message();
                message.what = 1;
                message.obj = Integer.valueOf(i);
                JSBridge.this.mHandler.sendMessage(message);
            }
        }).start(new OnDownloadListener() { // from class: com.mohen.edu.main.core.JSBridge.8
            @Override // com.downloader.OnDownloadListener
            public void onError(Error error) {
                Log.d("johnson", "download error " + error.getServerErrorMessage() + LatexConstant.COMMA + error.getResponseCode());
                MoHenApplication.moHenSelf.showToast("下载出错，请联系技术人员");
                JSBridge.this.mHandler.sendEmptyMessage(2);
            }

            @Override // com.downloader.OnDownloadListener
            public void onDownloadComplete() {
                Log.d("johnson", "download complete");
                JSBridge.this.openFileByApplication(file, str3);
                JSBridge.this.mHandler.sendEmptyMessage(0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openFileByApplication(File file, String str) {
        try {
            Intent intent = new Intent(UpgradeConfig._INSTALL_ACTION);
            intent.setFlags(268435456);
            Uri uri = UriUtils.getUri(this.mContext, intent, file);
            intent.setAction(UpgradeConfig._INSTALL_ACTION);
            String mIMEType = MimeTypesTools.getMIMEType(file);
            Log.d("johnson", "file type is " + mIMEType);
            if (mIMEType == null || mIMEType.trim().length() == 0) {
                mIMEType = HTTP.PLAIN_TEXT_TYPE;
            }
            if (MimeTypesTools.isAudioType(mIMEType)) {
                mIMEType = MimeTypes.VIDEO_MP4;
            }
            Log.d("johnson", "file type is " + mIMEType);
            intent.setDataAndType(uri, mIMEType);
            this.mContext.startActivity(intent);
            VideoData videoData = new VideoData();
            videoData.setTimes(System.currentTimeMillis());
            videoData.setPlayTime(0L);
            videoData.setSeekTo(0L);
            saveData(videoData, str);
        } catch (Exception e) {
            e.printStackTrace();
            MoHenApplication.moHenSelf.showToast("没有应用程序可以打开此文件");
        }
    }

    private void saveData(VideoData videoData, String str) {
        try {
            String userId = ((BaseActivity) this.mContext).getMyInfo().getUserId();
            RichFile richFile = new RichFile();
            richFile.addFile(0, "MHURLVIDEO_ANS", null, PracticeHelper.SUBMIT_TYPE_SIGN);
            richFile.addFile(0, JsonUtil.transferVideoData(videoData), null, "data");
            richFile.outPut(ContentParser.getVideoUseDataPath(userId, str));
            Log.d("johnson", "needSubmit data " + richFile.toString());
            submitData(userId, str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void submitData(String str, String str2) {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("ClassSpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("subAnswer"));
        serviceIntent.putExtra("key", Configure.transferUrl(((BaseActivity) this.mContext).getMyInfo().getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("id", Configure.transferUrl(str2));
        serviceIntent.putExtra("file", ContentParser.getVideoUseDataPath(str, str2));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 104);
        this.mContext.bindService(serviceIntent, this.conn, 1);
    }
}
