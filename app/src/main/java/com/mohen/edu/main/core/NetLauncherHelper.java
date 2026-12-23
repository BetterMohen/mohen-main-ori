package com.mohen.edu.main.core;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import com.downloader.Error;
import com.downloader.OnDownloadListener;
import com.downloader.OnProgressListener;
import com.downloader.PRDownloader;
import com.downloader.Progress;
import com.mohen.edu.main.MyInforActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.login.LauncherHelper;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.server.CheckPhoneNumberService;
import com.mohen.edu.main.server.CommandService;
import com.mohen.edu.main.server.CorrectWifiService;
import com.mohen.edu.main.server.CrashLogService;
import com.mohen.edu.main.server.ForbidActivityService;
import com.mohen.edu.main.server.RemoteMicphotoServer;
import com.mohen.edu.main.server.SuspendWindowService;
import com.mohen.edu.main.server.SystemSpaceService;
import com.mohen.edu.main.server.UpgradeService;
import com.mohen.edu.main.util.IntentUtil;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.view.ModifyPasswordDialog;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONArray;
import org.mozilla.thirdparty.com.google.android.exoplayer2.DefaultRenderersFactory;

/* JADX INFO: loaded from: classes.dex */
public class NetLauncherHelper {
    public static final int MSG_CIRCLE = 0;
    private Intent intent;
    private Context mContext;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.core.NetLauncherHelper.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 0 || MoHenApplication.isServiceWork(NetLauncherHelper.this.mContext, "com.mohen.edu.main.server.UpgradeService")) {
                return;
            }
            PermissionManager.startServiceByVersion(NetLauncherHelper.this.mContext, UpgradeService.class);
            sendEmptyMessageDelayed(0, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
    };
    private LauncherHelper mLauncherHelper;
    private DbManager mManager;
    private UserInfo userInfo;

    public interface CheckUserCallback {
        void existNoUser();

        void existUser();
    }

    public interface DownloadWebCallback {
        void downloadWebFail(String str);

        void downloadWebProgress(int i);

        void downloadWebSuccess(String str);
    }

    public boolean isExistUpgradeWebLauncher() {
        return false;
    }

    public NetLauncherHelper(final Context context, UserInfo userInfo, Intent intent) {
        this.mContext = context;
        this.userInfo = userInfo;
        this.intent = intent;
        this.mManager = DbManager.getInstance(context);
        LauncherHelper launcherHelper = new LauncherHelper(context, userInfo);
        this.mLauncherHelper = launcherHelper;
        launcherHelper.setLauncherCallback(new LauncherHelper.LauncherCallback() { // from class: com.mohen.edu.main.core.NetLauncherHelper.2
            @Override // com.mohen.edu.main.login.LauncherHelper.LauncherCallback
            public void startGetForbidActivitys() {
            }

            @Override // com.mohen.edu.main.login.LauncherHelper.LauncherCallback
            public void startGetSoftWareSettings() {
            }

            @Override // com.mohen.edu.main.login.LauncherHelper.LauncherCallback
            public void getSoftwareSettingsResult(boolean z, String str, String str2) {
                if (z) {
                    try {
                        ServerConfigInfo.setSoftwareConfig(str);
                        if (!DevicesModel.isLingChuangControlSystem()) {
                            IntentUtil.resetService(context, "com.mohen.edu.main.server.UpgradeService", UpgradeService.class);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                }
                NetLauncherHelper.this.mHandler.sendEmptyMessage(0);
            }

            @Override // com.mohen.edu.main.login.LauncherHelper.LauncherCallback
            public void getForbidActivitysResult(boolean z, String str, String str2) {
                if (z) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        JSONArray jSONArray = new JSONArray(str);
                        for (int i = 0; i < jSONArray.length(); i++) {
                            arrayList.add(jSONArray.getJSONObject(i).getString("cfg"));
                        }
                        if (NetLauncherHelper.this.mManager != null) {
                            NetLauncherHelper.this.mManager.deleteAllForbidData();
                            NetLauncherHelper.this.mManager.insertForbidDataList(arrayList);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                }
                if (NetLauncherHelper.this.mLauncherHelper != null) {
                    NetLauncherHelper.this.mLauncherHelper.getSoftwareSettings();
                }
            }
        });
    }

    public void checkUser(CheckUserCallback checkUserCallback) {
        if (this.mManager.isExistLoginUserInfo(this.mContext)) {
            if (checkUserCallback != null) {
                checkUserCallback.existUser();
            }
        } else if (checkUserCallback != null) {
            checkUserCallback.existNoUser();
        }
    }

    public void init() {
        if (DevicesModel.isOldSystemBoard()) {
            Configure.setHasInitWhiteData(false);
            try {
                this.mContext.getContentResolver().delete(MyInforActivity.URI_WHITE, "start_time!=0", null);
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.mContext.sendBroadcast(new Intent("com.mohen.edu.store.AutoBroadcast"));
        }
        if (DevicesModel.isOurControlSystem()) {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.mohen.edu.control", "com.mohen.edu.control.broadcast.SystemReceiver"));
            intent.setAction(Configure.BroadcastKey.MOHEN_START_LAUNCHER);
            this.mContext.sendBroadcast(intent);
        }
        createPathIfNeccessary();
        beginListeningCommand();
        addDefaultPasswordHint(this.intent, this.userInfo);
    }

    public void downloadLauncherWeb(final DownloadWebCallback downloadWebCallback) {
        final String str = this.mContext.getFilesDir().getPath() + "dist.zip";
        PRDownloader.download("", this.mContext.getFilesDir().getPath(), "dist.zip").build().setOnProgressListener(new OnProgressListener() { // from class: com.mohen.edu.main.core.NetLauncherHelper.4
            @Override // com.downloader.OnProgressListener
            public void onProgress(Progress progress) {
                int i = (int) ((progress.currentBytes * 100) / progress.totalBytes);
                DownloadWebCallback downloadWebCallback2 = downloadWebCallback;
                if (downloadWebCallback2 != null) {
                    downloadWebCallback2.downloadWebProgress(i);
                }
            }
        }).start(new OnDownloadListener() { // from class: com.mohen.edu.main.core.NetLauncherHelper.3
            @Override // com.downloader.OnDownloadListener
            public void onDownloadComplete() {
                DownloadWebCallback downloadWebCallback2 = downloadWebCallback;
                if (downloadWebCallback2 != null) {
                    downloadWebCallback2.downloadWebSuccess(str);
                }
            }

            @Override // com.downloader.OnDownloadListener
            public void onError(Error error) {
                DownloadWebCallback downloadWebCallback2 = downloadWebCallback;
                if (downloadWebCallback2 != null) {
                    downloadWebCallback2.downloadWebFail(error.toString());
                }
            }
        });
    }

    public void addSuspendWindow() {
        IntentUtil.resetService(this.mContext, "com.mohen.edu.main.server.SuspendWindowService", SuspendWindowService.class);
    }

    public void removeSuspendWindow() {
        if (MoHenApplication.isServiceWork(this.mContext, "com.mohen.edu.main.server.SuspendWindowService")) {
            this.mContext.stopService(new Intent(this.mContext, (Class<?>) SuspendWindowService.class));
        }
    }

    private void createPathIfNeccessary() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Configure.SHOTSCREEN_PATH);
        arrayList.add(Configure.DOWNLOAD_PATH);
        arrayList.add(Configure.PRACTICE_METE);
        arrayList.add(Configure.CAPTURE_NOTE_METE);
        arrayList.add(Configure.GOOD_NOTE_METE);
        arrayList.add(Configure.LESSON_NOTE_METE);
        arrayList.add(Configure.PERSON_NOTE_METE);
        arrayList.add(Configure.COMPOSITION_METE);
        arrayList.add(Configure.DIARY_METE);
        arrayList.add(Configure.TEMP_PHOTO_METE);
        arrayList.add(Configure.LOCAL_PHOTO_METE);
        arrayList.add(Configure.SYNC_PHOTO_METE);
        arrayList.add(Configure.VOTE_FILE_METE);
        arrayList.add(Configure.GUIDANCE_METE);
        arrayList.add(Configure.LOG_METE);
        arrayList.add(Configure.BATCH_METE);
        for (int i = 0; i < arrayList.size(); i++) {
            File file = new File((String) arrayList.get(i));
            if (!file.exists()) {
                file.mkdirs();
            }
        }
    }

    private void beginListeningCommand() {
        if (DevicesModel.isOldSystemBoard()) {
            IntentUtil.resetService(this.mContext, "com.mohen.edu.main.server.ForbidActivityService", ForbidActivityService.class);
        }
        IntentUtil.resetService(this.mContext, "com.mohen.edu.main.server.CommandService", CommandService.class);
        IntentUtil.resetService(this.mContext, "com.mohen.edu.main.server.RemoteMicphotoServer", RemoteMicphotoServer.class);
        IntentUtil.resetService(this.mContext, "com.mohen.edu.main.server.SystemSpaceService", SystemSpaceService.class);
        IntentUtil.resetService(this.mContext, "com.mohen.edu.main.server.CorrectWifiService", CorrectWifiService.class);
        IntentUtil.resetService(this.mContext, "com.mohen.edu.main.server.CrashLogService", CrashLogService.class);
        if (DevicesModel.getDeviceStyle() == 34) {
            IntentUtil.resetService(this.mContext, "com.mohen.edu.main.server.CheckPhoneNumberService", CheckPhoneNumberService.class);
        }
        MoHenApplication.moHenSelf.startTimer(this.mContext, this.userInfo);
    }

    public void addDefaultPasswordHint(Intent intent, UserInfo userInfo) {
        int i;
        boolean booleanExtra = intent.getBooleanExtra("defPwd", false);
        try {
            i = Integer.parseInt(userInfo.getUserGrade());
        } catch (NumberFormatException e) {
            e.printStackTrace();
            i = 1;
        }
        if (!booleanExtra || i <= 6) {
            return;
        }
        new ModifyPasswordDialog(this.mContext, R.style.dialog_modify_password, userInfo).show();
    }

    public void getSoftWareSettings() {
        if (DevicesModel.isOldSystemBoard()) {
            this.mLauncherHelper.getForbidActivityInfo();
        } else {
            this.mLauncherHelper.getSoftwareSettings();
        }
    }
}
