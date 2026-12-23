package com.mohen.edu.main.server;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.app.csdk.CSDKManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.util.Log;
import com.downloader.Error;
import com.downloader.OnDownloadListener;
import com.downloader.OnProgressListener;
import com.downloader.PRDownloader;
import com.downloader.Progress;
import com.downloader.utils.Utils;
import com.itextpdf.text.pdf.PdfBoolean;
import com.knc.superhramanager.SuperHRAManager;
import com.mohen.edu.main.R;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.receiver.PackageListenReceiver;
import com.mohen.edu.main.util.M10Utils;
import com.mohen.edu.main.util.ProjectUpgradeUnit;
import com.mohen.edu.main.util.SystemPropertiesUtil;
import com.mohen.edu.main.util.UpgradeConfig;
import com.mohen.edu.main.util.UpgradeHelper;
import com.mohen.edu.main.util.UriUtils;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.apache.http.HttpHost;
import org.mozilla.geckoview.WebResponse;

/* JADX INFO: loaded from: classes.dex */
public class UpgradeService extends Service {
    public static final long FIVE_MINITE = 300000;
    public static final int MSG_BEGIN_DOWNLOAD = 1;
    public static final int MSG_RESTART = 0;
    public static final int MSG_RE_CHECK = 2;
    public static final int MSG_START = 3;
    private static final String NOTIFICATION_ID = "channedId";
    private static final String NOTIFICATION_NAME = "channedId";
    public static final long ONE_MINITE = 60000;
    public static final String TAG = "johnson";
    public static final long TWO_MINITE = 120000;
    private CSDKManager csdkManager;
    private IntentFilter mFilter;
    private UpgradeHelper mHelper;
    private IntentFilter mInstallFilter;
    private SuperHRAManager mSuperHRAManager;
    private NotificationManager notificationManager;
    private boolean achieveCheck = false;
    private List<ProjectUpgradeUnit> upgradeList = new ArrayList();
    private boolean isRegister = false;
    private boolean isInstallRegister = false;
    private boolean isScreenOn = true;
    private float locationProgress = 0.0f;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.server.UpgradeService.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                if (UpgradeService.this.mHelper != null) {
                    UpgradeService.this.mHelper.checkAllUpgrade();
                }
            } else {
                if (message.what == 1) {
                    UpgradeService.this.beginDownload();
                    return;
                }
                if (message.what == 2) {
                    if (UpgradeService.this.achieveCheck || UpgradeService.this.mHelper == null) {
                        return;
                    }
                    UpgradeService.this.mHelper.checkAllUpgrade();
                    UpgradeService.this.mHandler.sendEmptyMessageDelayed(2, UpgradeService.TWO_MINITE);
                    return;
                }
                if (message.what == 3) {
                    Log.d("johnson", "receive message, start check");
                    UpgradeService.this.init();
                }
            }
        }
    };
    private BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.server.UpgradeService.5
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().toString().equals(PackageListenReceiver.ACTION_PACKAGE_CHANGED)) {
                Log.d("johnson", "mReceiver UpgradeService install " + intent.getStringExtra("package") + " success");
                if (!intent.getStringExtra("package").equals("com.mohen.edu.main")) {
                    UpgradeService.this.beginDownload();
                    return;
                } else {
                    MoHenApplication.moHenSelf.executeLogout();
                    return;
                }
            }
            if (intent.getAction().toString().equals("android.intent.action.SCREEN_ON")) {
                UpgradeService.this.setScreenOn(true);
            } else if (intent.getAction().toString().equals("android.intent.action.SCREEN_OFF")) {
                UpgradeService.this.setScreenOn(false);
            }
        }
    };
    private BroadcastReceiver mInstallReceiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.server.UpgradeService.6
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().toString().equals("android.intent.action.PACKAGE_ADDED")) {
                String[] packagesForUid = context.getPackageManager().getPackagesForUid(intent.getExtras().getInt("android.intent.extra.UID"));
                String str = packagesForUid.length > 0 ? packagesForUid[0] : "";
                Log.d("johnson", "mInstallReceiver UpgradeService install " + str + " success");
                if (!str.equals("com.mohen.edu.main")) {
                    UpgradeService.this.beginDownload();
                } else {
                    MoHenApplication.moHenSelf.executeLogout();
                }
            }
        }
    };

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            this.notificationManager = (NotificationManager) getSystemService("notification");
            this.notificationManager.createNotificationChannel(new NotificationChannel("channedId", "channedId", 4));
            startForeground(1, getNotification());
        }
    }

    private Notification getNotification() {
        Notification.Builder contentText = new Notification.Builder(this).setSmallIcon(R.drawable.ic_launcher_background).setContentTitle(getString(R.string.service_title)).setContentText(getString(R.string.service_running));
        if (Build.VERSION.SDK_INT >= 26) {
            contentText.setChannelId("channedId");
        }
        return contentText.build();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        Log.d("johnson", "UpgradeService onStartCommand, after 30 second will start check upgrade");
        this.mHandler.sendEmptyMessageDelayed(3, WebResponse.DEFAULT_READ_TIMEOUT_MS);
        return super.onStartCommand(intent, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void init() {
        if (DevicesModel.isBelongHuaWeiSeries()) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        this.mFilter = intentFilter;
        intentFilter.addAction(PackageListenReceiver.ACTION_PACKAGE_CHANGED);
        this.mFilter.addAction("android.intent.action.SCREEN_ON");
        this.mFilter.addAction("android.intent.action.SCREEN_OFF");
        registerReceiver(this.mReceiver, this.mFilter);
        this.isRegister = true;
        if (Build.VERSION.SDK_INT >= 26) {
            IntentFilter intentFilter2 = new IntentFilter();
            this.mInstallFilter = intentFilter2;
            intentFilter2.addAction("android.intent.action.PACKAGE_ADDED");
            this.mInstallFilter.addDataScheme("package");
            registerReceiver(this.mInstallReceiver, this.mInstallFilter);
            this.isInstallRegister = true;
        }
        if (DevicesModel.getDeviceStyle() == 42) {
            this.csdkManager = new CSDKManager(this);
        } else if (DevicesModel.getDeviceStyle() == 46) {
            this.mSuperHRAManager = new SuperHRAManager(this);
        }
        UpgradeHelper upgradeHelper = new UpgradeHelper(this);
        this.mHelper = upgradeHelper;
        upgradeHelper.setCallback(new UpgradeHelper.UpgradeCallback() { // from class: com.mohen.edu.main.server.UpgradeService.2
            @Override // com.mohen.edu.main.util.UpgradeHelper.UpgradeCallback
            public void checkFail() {
                UpgradeService.this.upgradeList.clear();
                UpgradeService.this.mHandler.sendEmptyMessageDelayed(0, 60000L);
            }

            @Override // com.mohen.edu.main.util.UpgradeHelper.UpgradeCallback
            public void checkApplicationInfo(ProjectUpgradeUnit projectUpgradeUnit) {
                UpgradeService.this.upgradeList.add(projectUpgradeUnit);
            }

            @Override // com.mohen.edu.main.util.UpgradeHelper.UpgradeCallback
            public void checkAchieve() {
                Log.d("johnson", "chcek achieve");
                for (int i = 0; i < UpgradeService.this.upgradeList.size(); i++) {
                    Log.d("johnson", "upgrade is " + UpgradeService.this.upgradeList.get(i));
                }
                long jRandom = (long) (Math.random() * 300000.0d);
                Log.d("johnson", "after " + jRandom + " will begin download");
                UpgradeService.this.mHandler.sendEmptyMessageDelayed(1, jRandom);
                UpgradeService.this.achieveCheck = true;
            }
        });
        this.mHelper.checkAllUpgrade();
        this.mHandler.sendEmptyMessageDelayed(2, TWO_MINITE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void beginDownload() {
        Log.d("johnson", "begin download");
        for (int i = 0; i < this.upgradeList.size(); i++) {
            Log.d("johnson", "~~~upgradeList " + i + ", name is " + this.upgradeList.get(i).getPackageName());
            if (!this.upgradeList.get(i).isInstall() || this.upgradeList.get(i).isNeedUpdate()) {
                if (MoHenApplication.moHenSelf.getStudentLoginRange() == 0) {
                    String wholeUrl = UpgradeHelper.getWholeUrl(this.upgradeList.get(i).getUrlPre(), this.upgradeList.get(i).getUrlParams());
                    Log.d("johnson", "range school url is " + wholeUrl);
                    if (wholeUrl.startsWith(HttpHost.DEFAULT_SCHEME_NAME) || wholeUrl.startsWith("https")) {
                        executeDownload(wholeUrl, Configure.NEW_DOWNLOAD_PATH, this.upgradeList.get(i).getPackageName() + ".apk");
                        return;
                    }
                    return;
                }
                if (MoHenApplication.moHenSelf.getStudentLoginRange() == 1) {
                    String wholeUrl2 = UpgradeHelper.getWholeUrl(ImportantUrl.getVPNAddressPreURL(), this.upgradeList.get(i).getUrlParams());
                    Log.d("johnson", "range home url is " + wholeUrl2);
                    if (wholeUrl2.startsWith(HttpHost.DEFAULT_SCHEME_NAME) || wholeUrl2.startsWith("https")) {
                        executeDownload(wholeUrl2, Configure.NEW_DOWNLOAD_PATH, this.upgradeList.get(i).getPackageName() + ".apk");
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    private void executeDownload(final String str, final String str2, final String str3) {
        Log.d("johnson", "will download " + str);
        PRDownloader.download(str, str2, str3).build().setOnProgressListener(new OnProgressListener() { // from class: com.mohen.edu.main.server.UpgradeService.4
            @Override // com.downloader.OnProgressListener
            public void onProgress(Progress progress) {
                float f = progress.currentBytes / progress.totalBytes;
                Log.d("johnson", str3 + " download progress is " + f);
                if (f - UpgradeService.this.getLocationProgress() > 5.0f) {
                    Log.d("johnson", str3 + " download progress is " + f);
                    UpgradeService.this.setLocationProgress(f);
                }
            }
        }).start(new OnDownloadListener() { // from class: com.mohen.edu.main.server.UpgradeService.3
            @Override // com.downloader.OnDownloadListener
            public void onError(Error error) {
                Log.d("johnson", "download error " + error.getServerErrorMessage() + LatexConstant.COMMA + error.getResponseCode());
                UpgradeService.this.mHandler.sendEmptyMessageDelayed(1, 60000L);
            }

            @Override // com.downloader.OnDownloadListener
            public void onDownloadComplete() {
                Log.d("johnson", "download complete");
                UpgradeService.this.setLocationProgress(0.0f);
                UpgradeService.this.install(Utils.getPath(str2, str3));
                UpgradeService.this.removeData(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void install(String str) {
        try {
            Log.d("johnson", "will install " + str);
            if (DevicesModel.getDeviceStyle() != 6 && DevicesModel.getDeviceStyle() != 7 && DevicesModel.getDeviceStyle() != 8 && DevicesModel.getDeviceStyle() != 28 && DevicesModel.getDeviceStyle() != 37 && DevicesModel.getDeviceStyle() != 31 && DevicesModel.getDeviceStyle() != 34 && DevicesModel.getDeviceStyle() != 38) {
                if (DevicesModel.getDeviceStyle() != 39 && DevicesModel.getDeviceStyle() != 41) {
                    if (DevicesModel.getDeviceStyle() == 42) {
                        Log.d("johnson", "install three");
                        this.csdkManager.disableInstallation(false);
                        this.csdkManager.setPersistValue("persist.sys.csdk.installpackage.verification", PdfBoolean.TRUE);
                        this.csdkManager.installPackage(str);
                        return;
                    }
                    if (DevicesModel.getDeviceStyle() != 43 && DevicesModel.getDeviceStyle() != 48 && DevicesModel.getDeviceStyle() != 49) {
                        if (DevicesModel.getDeviceStyle() == 46) {
                            Log.d("johnson", "install five");
                            this.mSuperHRAManager.silentInstall(str);
                            return;
                        }
                        Log.d("johnson", "will install " + str);
                        Intent intent = new Intent(UpgradeConfig.getInstallAction());
                        intent.addFlags(268435456);
                        intent.setDataAndType(UriUtils.getUri(this, intent, new File(str)), UpgradeConfig.getInstallType());
                        startActivity(intent);
                        return;
                    }
                    Log.d("johnson", "install four");
                    M10Utils.m9InstallAppSilently(this, str);
                    return;
                }
                Log.d("johnson", "install two");
                if (DevicesModel.getDeviceStyle() == 41) {
                    boolean z = Configure.isS8HasPermission;
                }
                Intent intent2 = new Intent(Configure.BroadcastKey.INSTALLAPK_BROADCAST);
                intent2.putExtra("packagePath", str);
                sendBroadcast(intent2);
                return;
            }
            String systemPropString = SystemPropertiesUtil.getSystemPropString("ro.product.model", DevicesModel._FOXCONN_4_4_SIGN);
            Log.d("johnson", "install one model is " + systemPropString);
            if (!systemPropString.equals(DevicesModel._MOHEN_M9_SIGN) && !systemPropString.equals(DevicesModel._US828_SIGN1)) {
                Intent intent3 = new Intent(Configure.BroadcastKey.INSTALLAPK_BROADCAST);
                intent3.setComponent(new ComponentName(Configure.COMPONENT_NAME, Configure.COMPONENT_RECEIVER));
                intent3.putExtra("packagePath", str);
                sendBroadcast(intent3);
                return;
            }
            Log.d("johnson", "will m9 silence install");
            M10Utils.m9InstallAppSilently(this, str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeData(String str) {
        for (int i = 0; i < this.upgradeList.size(); i++) {
            if (str.contains(this.upgradeList.get(i).getUrlParams())) {
                this.upgradeList.remove(i);
            }
        }
    }

    public float getLocationProgress() {
        return this.locationProgress;
    }

    public void setLocationProgress(float f) {
        this.locationProgress = f;
    }

    public boolean isScreenOn() {
        return this.isScreenOn;
    }

    public void setScreenOn(boolean z) {
        this.isScreenOn = z;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeMessages(0);
            this.mHandler.removeMessages(1);
        }
        if (this.isRegister) {
            unregisterReceiver(this.mReceiver);
        }
        if (Build.VERSION.SDK_INT < 26 || !this.isInstallRegister) {
            return;
        }
        unregisterReceiver(this.mInstallReceiver);
    }
}
