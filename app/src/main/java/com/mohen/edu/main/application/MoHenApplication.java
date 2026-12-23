package com.mohen.edu.main.application;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.drawable.AnimationDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;
import androidx.multidex.MultiDex;
import androidx.multidex.MultiDexApplication;
import com.downloader.PRDownloader;
import com.downloader.PRDownloaderConfig;
import com.itextpdf.text.io.PagedChannelRandomAccessSource;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.DynamicLauncherActivity;
import com.mohen.edu.main.LoginActivity;
import com.mohen.edu.main.MoreUserLoginActivity;
import com.mohen.edu.main.MyInforActivity;
import com.mohen.edu.main.NewLauncherActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.RemindActivity;
import com.mohen.edu.main.ViewPagerLauncherActivity;
import com.mohen.edu.main.action.ActionCollection;
import com.mohen.edu.main.action.ActionEntity;
import com.mohen.edu.main.action.SubmitSysInfo;
import com.mohen.edu.main.action.SysInfo;
import com.mohen.edu.main.bc.qiang.H264DecoderActivity;
import com.mohen.edu.main.bean.ActiveClass;
import com.mohen.edu.main.board.ObjectiveBoardItem;
import com.mohen.edu.main.board.SubjectiveBoardItem;
import com.mohen.edu.main.board.SuperBoardItem;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.NewCourse;
import com.mohen.edu.main.database.entity.User;
import com.mohen.edu.main.imagedata.ImageDataManager;
import com.mohen.edu.main.imagedata.ImageDataQueue;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.server.CheckPhoneNumberService;
import com.mohen.edu.main.server.CommandService;
import com.mohen.edu.main.server.CorrectWifiService;
import com.mohen.edu.main.server.CrashLogService;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.server.NotApplyWindowService;
import com.mohen.edu.main.server.RemoteMicphotoServer;
import com.mohen.edu.main.server.SuspendWindowService;
import com.mohen.edu.main.server.TCPReceiver;
import com.mohen.edu.main.server.UpgradeService;
import com.mohen.edu.main.timer.ActionTimer;
import com.mohen.edu.main.timer.CheckWipTimer;
import com.mohen.edu.main.timer.ControlTimer;
import com.mohen.edu.main.timer.KeepCheckServerIpTimer;
import com.mohen.edu.main.timer.ListenPortalNetworkTimer;
import com.mohen.edu.main.timer.SubmitNoteTimer;
import com.mohen.edu.main.timer.SyncPhotoTimer;
import com.mohen.edu.main.timer.UpdateServerSettingsTimer;
import com.mohen.edu.main.util.ByteUtil;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.IntentUtil;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.util.ScreenCaptureUtils;
import com.mohen.edu.main.util.StatusBarUtil;
import com.mohen.edu.main.util.StringUtil;
import com.mohen.edu.main.util.ToastUtils;
import com.mohen.edu.main.util.VersionUtils;
import com.mohen.ink.InkView;
import com.mohen.practice.utils.ToolsUtil;
import com.nostra13.universalimageloader.core.DisplayImageOptions;
import com.nostra13.universalimageloader.core.ImageLoader;
import com.nostra13.universalimageloader.core.ImageLoaderConfiguration;
import com.nostra13.universalimageloader.core.display.RoundedBitmapDisplayer;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import java.util.concurrent.LinkedBlockingQueue;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONObject;
import org.mozilla.geckoview.WebResponse;
import org.opencv.features2d.FeatureDetector;

/* JADX INFO: loaded from: classes.dex */
public class MoHenApplication extends MultiDexApplication {
    public static final String CONTROL_TYPE = "control_type";
    public static final String CON_TYPE_COM = "com";
    public static final String CON_TYPE_HANG = "hang";
    public static final String CON_TYPE_LING = "ling";
    public static final String SERVICE_ACTION = "com.mohen.edu.main.httpservice";
    public static final String USER_BROADCAST_KEY_ACTION = "action";
    public static final String USER_BROADCAST_KEY_IP = "ip";
    public static final String USER_BROADCAST_KEY_ISUDP = "isUdp";
    public static final String USER_BROADCAST_KEY_REMOTE = "REMOTEADDRESS";
    public static final String USER_QUA_TYPE = "user_qua_type";
    public static final String USER_QUA_TYPE_MULTI = "user_qua_type_multi";
    public static final String USER_QUA_TYPE_SINGLE = "user_qua_type_single";
    private static final String addressPre = "http://192.168.60.44";
    public static Activity launcherActivity = null;
    public static Context mContext = null;
    private static DbManager mDatabaseManager = null;
    private static ImageDataQueue mImageCache = null;
    private static ImageDataManager mImageDataManager = null;
    private static WindowManager.LayoutParams mLayoutParams = null;
    private static TCPReceiver mTCPReceiver = null;
    private static WindowManager mWindowManager = null;
    public static List<Activity> mainLauncherList = null;
    public static MoHenApplication moHenSelf = null;
    private static LinkedBlockingQueue<byte[]> queueTcpReceiveData = null;
    private static LinkedBlockingQueue<byte[]> queueTcpSendData = null;
    private static LinkedBlockingQueue<byte[]> queueUdpSendData = null;
    private static Intent sendTcpBroadcast = null;
    private static boolean stayUpgradeAactivity = false;
    private static List<View> viewContainer;
    private DynamicLauncherActivity dynamicLauncherActivity;
    private InkView inkView;
    private boolean isConnected;
    private ActionTimer mActionTimer;
    private BaseActivity mActivity;
    private CheckWipTimer mCheckWipTimer;
    private ControlTimer mControlTimer;
    private ActiveClass mCurActiveClass;
    private SharedPreferences.Editor mEditor;
    private KeepCheckServerIpTimer mKeepCheckServerIpTimer;
    private ListenPortalNetworkTimer mListenPortalNetworkTimer;
    private SharedPreferences mShared;
    private SubmitNoteTimer mSubmitNoteTimer;
    private SyncPhotoTimer mSyncPhotoTimer;
    private UpdateServerSettingsTimer mUpdateServerSettingsTimer;
    private NewLauncherActivity newLauncherActivity;
    public DisplayImageOptions optionsPhoto;
    private PopupWindow penSettingsWindow;
    private SharedPreferences.Editor sharedEditor;
    private SharedPreferences sharedPreferences;
    private String teacherId;
    private View view;
    private ViewPagerLauncherActivity viewPageActivity;
    private HashMap<Integer, SuperBoardItem> answerMap = new HashMap<>();
    private int width = 1280;
    private int height = 720;
    private boolean isUserExit = false;

    public SharedPreferences getSharedPreferences() {
        return this.sharedPreferences;
    }

    public SharedPreferences.Editor getSharedEditor() {
        return this.sharedEditor;
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        initScreenInfo();
        moHenSelf = this;
        mContext = getApplicationContext();
        mImageCache = new ImageDataQueue();
        mTCPReceiver = TCPReceiver.getInstance(mContext);
        queueUdpSendData = new LinkedBlockingQueue<>();
        File file = new File(Configure.LOG_METE);
        if (!file.exists()) {
            file.mkdirs();
        }
        SharedPreferences sharedPreferences = getSharedPreferences("mohen", 0);
        this.mShared = sharedPreferences;
        this.mEditor = sharedPreferences.edit();
        if (Build.VERSION.SDK_INT >= 24) {
            this.sharedPreferences = getSharedPreferences(Configure.SharedPreferencesKeys.MAIN_SHARE, 0);
        } else {
            this.sharedPreferences = getSharedPreferences(Configure.SharedPreferencesKeys.MAIN_SHARE, 1);
        }
        this.sharedEditor = this.sharedPreferences.edit();
        ImageLoader.getInstance().init(new ImageLoaderConfiguration.Builder(this).build());
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.optionsPhoto = new DisplayImageOptions.Builder().showImageOnLoading(R.drawable.default_photo).showImageForEmptyUri(R.drawable.default_photo).showImageOnFail(R.drawable.default_photo).displayer(new RoundedBitmapDisplayer(2)).cacheInMemory(false).build();
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            this.optionsPhoto = new DisplayImageOptions.Builder().showImageOnLoading(R.drawable.default_photo_eyes).showImageForEmptyUri(R.drawable.default_photo_eyes).showImageOnFail(R.drawable.default_photo_eyes).displayer(new RoundedBitmapDisplayer(2)).cacheInMemory(false).build();
        }
        PRDownloader.initialize(getApplicationContext());
        PRDownloader.initialize(getApplicationContext(), PRDownloaderConfig.newBuilder().setDatabaseEnabled(true).setReadTimeout(30000).setConnectTimeout(30000).build());
        if (Build.VERSION.SDK_INT >= 28) {
            ToolsUtil.closeAndroidPDialog();
        }
        Log.d("MohenApplication", "onCreate");
        String string = getSharedPreferences().getString(CONTROL_TYPE, "");
        Log.d("johnson", "~~~~~~~~~~~~~~~~~~current controlType is " + string);
        if (string == null || string.equalsIgnoreCase("")) {
            getSharedPreferences().edit().putString(CONTROL_TYPE, CON_TYPE_COM).commit();
        }
    }

    private void restartApp() {
        Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
        launchIntentForPackage.addFlags(PagedChannelRandomAccessSource.DEFAULT_TOTAL_BUFSIZE);
        startActivity(launchIntentForPackage);
        Process.killProcess(Process.myPid());
    }

    public boolean isControlCom() {
        return DevicesModel.isOurControlSystem() || moHenSelf.getSharedPreferences().getString(CONTROL_TYPE, CON_TYPE_COM).equals(CON_TYPE_COM);
    }

    public boolean isControlLing() {
        return !DevicesModel.isOurControlSystem() && moHenSelf.getSharedPreferences().getString(CONTROL_TYPE, CON_TYPE_COM).equals(CON_TYPE_LING);
    }

    public boolean isControlHand() {
        return !DevicesModel.isOurControlSystem() && moHenSelf.getSharedPreferences().getString(CONTROL_TYPE, CON_TYPE_COM).equals(CON_TYPE_HANG);
    }

    public boolean isUserQuaTypeSingle() {
        return moHenSelf.getSharedPreferences().getString(USER_QUA_TYPE, USER_QUA_TYPE_SINGLE).equals(USER_QUA_TYPE_SINGLE);
    }

    public boolean isUserQuaTypeMulti() {
        return moHenSelf.getSharedPreferences().getString(USER_QUA_TYPE, USER_QUA_TYPE_SINGLE).equals(USER_QUA_TYPE_MULTI);
    }

    @Override // androidx.multidex.MultiDexApplication, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        MultiDex.install(this);
    }

    public String currentDate(String str) {
        return new SimpleDateFormat(str).format((Date) new java.sql.Date(System.currentTimeMillis()));
    }

    public static void addViewToScreen(View view, int i, int i2) {
        List<View> list = viewContainer;
        if (list == null || !list.contains(view)) {
            WindowManager.LayoutParams windowParams = getWindowParams();
            int i3 = windowParams.width;
            int i4 = windowParams.height;
            windowParams.width = i;
            windowParams.height = i2;
            getWindowParams().gravity = 3;
            getMyWindowManager().addView(view, windowParams);
            windowParams.gravity = 3;
            windowParams.width = i3;
            windowParams.height = i4;
            viewContainer.add(view);
        }
    }

    public SharedPreferences getShared() {
        return this.mShared;
    }

    public static DbManager getDatabaseManager() {
        if (mDatabaseManager == null) {
            mDatabaseManager = DbManager.getInstance(getContext());
        }
        return mDatabaseManager;
    }

    public static void registerTCPReciver(TCPReceiver.ReceiveListener receiveListener) {
        mTCPReceiver.registerReveiverListener(receiveListener);
    }

    public static void unRegisterTCPReciver(TCPReceiver.ReceiveListener receiveListener) {
        mTCPReceiver.unRegisterTcpReciver(receiveListener);
    }

    public static void addViewToScreen(View view, int i) {
        List<View> list = viewContainer;
        if (list == null || !list.contains(view)) {
            WindowManager.LayoutParams windowParams = getWindowParams();
            windowParams.width /= i;
            windowParams.height /= i;
            getMyWindowManager().addView(view, windowParams);
            viewContainer.add(view);
        }
    }

    public SharedPreferences.Editor getEditor() {
        return this.mEditor;
    }

    public static int[] getWindowScreenSize() {
        WindowManager windowManager = (WindowManager) mContext.getApplicationContext().getSystemService("window");
        return new int[]{windowManager.getDefaultDisplay().getWidth() / 1, windowManager.getDefaultDisplay().getHeight() / 1};
    }

    public static void addViewToScreen(View view) {
        Log.d("johnson", "viewContainer is " + viewContainer);
        List<View> list = viewContainer;
        if (list == null || !list.contains(view)) {
            WindowManager.LayoutParams windowParams = getWindowParams();
            if (getWindowScreenSize()[0] > getWindowScreenSize()[1]) {
                windowParams.width = getWindowScreenSize()[0];
                windowParams.height = getWindowScreenSize()[1];
            } else {
                windowParams.width = getWindowScreenSize()[1];
                windowParams.height = getWindowScreenSize()[0];
            }
            windowParams.screenOrientation = 0;
            getMyWindowManager().addView(view, windowParams);
            Log.d("johnson", "will add view");
            viewContainer.add(view);
        }
    }

    public static void addWrongWifiLockViewToScreen(View view) {
        List<View> list = viewContainer;
        if (list == null || !list.contains(view)) {
            WindowManager.LayoutParams windowParams = getWindowParams();
            windowParams.width = getWindowScreenSize()[0];
            windowParams.height = getWindowScreenSize()[1];
            Log.d(CorrectWifiService.TAG, "lock~");
            getMyWindowManager().addView(view, windowParams);
            viewContainer.add(view);
        }
    }

    @Override // android.app.Application
    public void onTerminate() {
        super.onTerminate();
    }

    private static WindowManager.LayoutParams getWindowParams() {
        int[] windowScreenSize = getWindowScreenSize();
        if (mLayoutParams == null) {
            mLayoutParams = new WindowManager.LayoutParams();
            if (Build.VERSION.SDK_INT >= 26) {
                mLayoutParams.type = 2038;
            } else {
                mLayoutParams.type = FeatureDetector.PYRAMID_STAR;
            }
            mLayoutParams.gravity = 17;
            mLayoutParams.systemUiVisibility = 1;
            mLayoutParams.format = 1;
            mLayoutParams.flags = 32;
            mLayoutParams.width = windowScreenSize[0];
            mLayoutParams.height = windowScreenSize[1];
        }
        return mLayoutParams;
    }

    private static WindowManager getMyWindowManager() {
        if (mWindowManager == null) {
            mWindowManager = (WindowManager) mContext.getApplicationContext().getSystemService("window");
            if (viewContainer == null) {
                viewContainer = new Vector();
            }
        }
        return mWindowManager;
    }

    public static void removeViewFromScreen(View view) {
        if (view == null || !viewContainer.contains(view)) {
            return;
        }
        viewContainer.remove(view);
        getMyWindowManager().removeView(view);
    }

    public static void addImageToCache(byte[][] bArr) {
        mImageCache.offer(bArr);
    }

    public static byte[][] getImageFromCache() {
        ImageDataQueue imageDataQueue = mImageCache;
        if (imageDataQueue == null || imageDataQueue.isEmpty()) {
            return null;
        }
        return mImageCache.poll();
    }

    public static ImageDataManager getImageDataManager() {
        ImageDataManager imageDataManager = mImageDataManager;
        return imageDataManager == null ? new ImageDataManager() : imageDataManager;
    }

    public static void askSoftwareIsApply(Context context) {
        if (moHenSelf.isConnected()) {
            sendTCPData(context, new byte[]{100});
        } else {
            moHenSelf.showToast("未连接到教师端，无法获悉软件是否注册。");
        }
    }

    public static void stopRunningService(Context context, String str, Class cls) {
        if (launcherActivity == null || !isServiceWork(context, str)) {
            return;
        }
        launcherActivity.stopService(new Intent(launcherActivity, (Class<?>) cls));
    }

    public static boolean isServiceWork(Context context, String str) {
        if (context == null) {
            return false;
        }
        List<ActivityManager.RunningServiceInfo> runningServices = ((ActivityManager) context.getSystemService("activity")).getRunningServices(40);
        if (runningServices.size() <= 0) {
            return false;
        }
        for (int i = 0; i < runningServices.size(); i++) {
            if (runningServices.get(i).service.getClassName().toString().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isExistActivity(Context context, String str, String str2) {
        Intent intent = new Intent();
        intent.setClassName(str, str2);
        return intent.resolveActivity(context.getPackageManager()) != null;
    }

    public static void sendTCPData(Context context, byte[] bArr) {
        if (sendTcpBroadcast == null) {
            sendTcpBroadcast = new Intent(CommandService.BROADCAST_RECEIVE_DATA);
        }
        sendTcpBroadcast.putExtra("datas", bArr);
        context.sendBroadcast(sendTcpBroadcast);
    }

    public static void removeViewFromScreen() {
        List<View> list = viewContainer;
        if (list == null || list.size() <= 0) {
            return;
        }
        removeViewFromScreen(viewContainer.get(viewContainer.size() - 1));
    }

    public static void addDataToTCPSendDataQueue(byte[] bArr) {
        queueTcpSendData.add(bArr);
    }

    public static byte[] getDataFromTCPSendDataQueue() {
        return queueTcpSendData.poll();
    }

    public static void clearViewFromScreen() {
        Log.d("johnson", "clear view from screen");
        List<View> list = viewContainer;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (int i = 0; i < viewContainer.size(); i++) {
            View view = viewContainer.get(i);
            viewContainer.remove(view);
            getMyWindowManager().removeView(view);
        }
        viewContainer.clear();
    }

    public static byte[] getDataFromTcpReceiveDataQueue() {
        return queueTcpReceiveData.poll();
    }

    public static void addDataToTcpReceiveDataQuue(byte[] bArr) {
        queueTcpReceiveData.offer(bArr);
    }

    public static void addDataToUDPSendDataQueue(byte[] bArr) {
        queueUdpSendData.offer(bArr);
    }

    public static byte[] getDataFromUDPSendDataQueue() {
        return queueUdpSendData.poll();
    }

    public static ImageDataQueue getImageCache() {
        return mImageCache;
    }

    public static Context getContext() {
        return mContext;
    }

    public static void keepBaseActivity(Activity activity) {
        launcherActivity = activity;
    }

    public static Activity getBaseActivity() {
        return launcherActivity;
    }

    public static void keepMainLauncherActivity(Activity activity) {
        if (mainLauncherList == null) {
            mainLauncherList = new ArrayList();
        }
        mainLauncherList.add(activity);
    }

    public void executeLogout() {
        Log.d("johnson", "MohenApplication executeLogout");
        if (getMyInfo() != null) {
            moHenSelf.setPhoneUserKey(getMyInfo().getUserKey());
        }
        FileUtil.saveSysLog(DateUtil.getCurrentDetailTime() + " execute logout\n");
        moHenSelf.setTeacherId("");
        SysInfo.saveSysInfo(getApplicationContext(), moHenSelf.getTeacherId());
        new SubmitSysInfo(getApplicationContext()).submit();
        if (isUserExit()) {
            return;
        }
        removeViewFromScreen();
        StatusBarUtil.enableStatusBar(mContext);
        getContext().getContentResolver().delete(User.CONTENT_URI, null, null);
        if (!DevicesModel.isControlSystem()) {
            try {
                getContext().getContentResolver().delete(MyInforActivity.URI_WHITE, "start_time!=0", null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        moHenSelf.setStudentLoginRange(0);
        if (moHenSelf.isUserQuaTypeSingle()) {
            stopRunningService(launcherActivity, "com.mohen.edu.main.server.HttpService", HttpService.class);
            stopRunningService(launcherActivity, "com.mohen.edu.main.server.CommandService", CommandService.class);
            stopRunningService(launcherActivity, "com.mohen.edu.main.server.RemoteMicphotoServer", RemoteMicphotoServer.class);
            stopRunningService(launcherActivity, "com.mohen.edu.main.server.SuspendWindowService", SuspendWindowService.class);
            stopRunningService(launcherActivity, "com.mohen.edu.main.server.NotApplyWindowService", NotApplyWindowService.class);
            stopRunningService(launcherActivity, "com.mohen.edu.main.server.CrashLogService", CrashLogService.class);
            stopRunningService(launcherActivity, "com.mohen.edu.main.server.CorrectWifiService", CorrectWifiService.class);
            stopRunningService(launcherActivity, "com.mohen.edu.main.server.UpgradeService", UpgradeService.class);
            if (DevicesModel.getDeviceStyle() == 34) {
                stopRunningService(launcherActivity, "com.mohen.edu.main.server.CheckPhoneNumberService", CheckPhoneNumberService.class);
            }
        }
        Log.d("johnson", "MohenApplication will stopTimer");
        moHenSelf.stopTimer();
        ScreenCaptureUtils.getInstance(mContext).end();
        setUserExit(true);
        Log.d("johnson", "launcherActivity is " + launcherActivity);
        if (launcherActivity != null) {
            Intent intent = new Intent();
            if (isUserQuaTypeSingle()) {
                intent.setClass(launcherActivity, LoginActivity.class);
            } else if (isUserQuaTypeMulti()) {
                intent.setClass(launcherActivity, MoreUserLoginActivity.class);
            }
            intent.addFlags(335544320);
            launcherActivity.startActivity(intent);
            launcherActivity.finish();
            if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33) {
                Log.d("johnson", "executeLogout will send logout broadcast");
                if (isControlLing()) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        Intent intent2 = new Intent(Configure.BroadcastKey.LING_CHUANG_ACTION_LOGOUT);
                        intent2.setPackage("com.android.launcher3");
                        getContext().sendBroadcast(intent2);
                    } else {
                        getContext().sendBroadcast(new Intent(Configure.BroadcastKey.LING_CHUANG_ACTION_LOGOUT));
                    }
                }
            } else if (DevicesModel.getDeviceStyle() == 6 || DevicesModel.getDeviceStyle() == 7 || DevicesModel.getDeviceStyle() == 8 || DevicesModel.getDeviceStyle() == 28 || DevicesModel.getDeviceStyle() == 37 || DevicesModel.getDeviceStyle() == 31 || DevicesModel.getDeviceStyle() == 34 || DevicesModel.getDeviceStyle() == 38 || DevicesModel.getDeviceStyle() == 39 || DevicesModel.getDeviceStyle() == 41 || DevicesModel.getDeviceStyle() == 42) {
                Log.d("johnson", "executeLogout will send define logout broadcast");
                Intent intent3 = new Intent(Configure.BroadcastKey.DEFINE_ACTION_LOGOUT);
                intent3.setComponent(new ComponentName("com.mohen.edu.control", "com.mohen.edu.control.broadcast.SystemReceiver"));
                getContext().sendBroadcast(intent3);
                if (Configure.isS8HasPermission) {
                    DevicesModel.getDeviceStyle();
                }
            }
            List<Activity> list = mainLauncherList;
            if (list == null || list.size() == 0) {
                return;
            }
            for (int i = 0; i < mainLauncherList.size(); i++) {
                mainLauncherList.get(i).finish();
            }
        }
    }

    public void executeLogoutNoUserInfo() {
        if (isUserExit()) {
            return;
        }
        try {
            getContext().getContentResolver().delete(MyInforActivity.URI_WHITE, "start_time!=0", null);
        } catch (Exception e) {
            e.printStackTrace();
        }
        moHenSelf.setStudentLoginRange(0);
        stopRunningService(launcherActivity, "com.mohen.edu.main.server.HttpService", HttpService.class);
        stopRunningService(launcherActivity, "com.mohen.edu.main.server.CommandService", CommandService.class);
        stopRunningService(launcherActivity, "com.mohen.edu.main.server.RemoteMicphotoServer", RemoteMicphotoServer.class);
        stopRunningService(launcherActivity, "com.mohen.edu.main.server.SuspendWindowService", SuspendWindowService.class);
        stopRunningService(launcherActivity, "com.mohen.edu.main.server.NotApplyWindowService", NotApplyWindowService.class);
        stopRunningService(launcherActivity, "com.mohen.edu.main.server.CrashLogService", CrashLogService.class);
        stopRunningService(launcherActivity, "com.mohen.edu.main.server.CorrectWifiService", CorrectWifiService.class);
        stopRunningService(launcherActivity, "com.mohen.edu.main.server.UpgradeService", UpgradeService.class);
        if (DevicesModel.getDeviceStyle() == 34) {
            stopRunningService(launcherActivity, "com.mohen.edu.main.server.CheckPhoneNumberService", CheckPhoneNumberService.class);
        }
        moHenSelf.stopTimer();
        ScreenCaptureUtils.getInstance(mContext).end();
        setUserExit(true);
        if (launcherActivity != null) {
            Intent intent = new Intent();
            intent.setClass(launcherActivity, LoginActivity.class);
            intent.addFlags(335544320);
            launcherActivity.startActivity(intent);
            launcherActivity.finish();
            if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33) {
                Log.d("johnson", "executeLogoutNoUserInfo will send logout broadcast");
                if (isControlLing()) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        Intent intent2 = new Intent(Configure.BroadcastKey.LING_CHUANG_ACTION_LOGOUT);
                        intent2.setPackage("com.android.launcher3");
                        getContext().sendBroadcast(intent2);
                        return;
                    }
                    getContext().sendBroadcast(new Intent(Configure.BroadcastKey.LING_CHUANG_ACTION_LOGOUT));
                    return;
                }
                return;
            }
            if (DevicesModel.getDeviceStyle() == 6 || DevicesModel.getDeviceStyle() == 7 || DevicesModel.getDeviceStyle() == 8 || DevicesModel.getDeviceStyle() == 28 || DevicesModel.getDeviceStyle() == 37 || DevicesModel.getDeviceStyle() == 31 || DevicesModel.getDeviceStyle() == 34 || DevicesModel.getDeviceStyle() == 38 || DevicesModel.getDeviceStyle() == 39 || DevicesModel.getDeviceStyle() == 41) {
                Log.d("johnson", "executeLogout will send define logout broadcast");
                Intent intent3 = new Intent(Configure.BroadcastKey.DEFINE_ACTION_LOGOUT);
                intent3.setComponent(new ComponentName("com.mohen.edu.control", "com.mohen.edu.control.broadcast.SystemReceiver"));
                getContext().sendBroadcast(intent3);
            }
        }
    }

    public boolean isUserHasLogin() {
        Cursor cursorQuery = getContentResolver().query(User.CONTENT_URI, null, null, null, null);
        cursorQuery.moveToFirst();
        boolean z = cursorQuery.getCount() != 0;
        if (!cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        return z;
    }

    public void remind() {
        Log.d("johnson", "application remind");
        Intent intent = new Intent();
        intent.setClass(launcherActivity, RemindActivity.class);
        intent.addFlags(PagedChannelRandomAccessSource.DEFAULT_TOTAL_BUFSIZE);
        launcherActivity.startActivity(intent);
    }

    public int getWidth() {
        return this.width;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public int getHeight() {
        return this.height;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    private void initScreenInfo() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        setWidth(i);
        setHeight(i2);
    }

    public boolean isUserExit() {
        return this.isUserExit;
    }

    public void setUserExit(boolean z) {
        this.isUserExit = z;
    }

    public void startDefineApplication(String str, String str2, boolean z) {
        if (checkApplicationIsInstalled(str)) {
            ComponentName componentName = new ComponentName(str, str2);
            Intent intent = new Intent(str);
            if (z) {
                intent.putExtra("flag", "my_resource");
            }
            intent.setFlags(268435456);
            intent.setComponent(componentName);
            try {
                startActivity(intent);
                launcherActivity.overridePendingTransition(R.anim.check_in, R.anim.check_out);
                return;
            } catch (ActivityNotFoundException e) {
                e.printStackTrace();
                showToast(getResources().getString(R.string.application_not_install));
                return;
            }
        }
        showToast(getResources().getString(R.string.application_not_install));
    }

    public boolean checkApplicationIsInstalled(String str) {
        try {
            return getPackageManager().getApplicationInfo(str, 8192) != null;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean checkActivityIsRunning(Context context, String str, String str2) {
        ActivityManager.RunningTaskInfo runningTaskInfo = ((ActivityManager) context.getSystemService("activity")).getRunningTasks(1).get(0);
        if (runningTaskInfo != null) {
            return TextUtils.equals(runningTaskInfo.topActivity.getPackageName(), str) && TextUtils.equals(runningTaskInfo.topActivity.getClassName(), str2);
        }
        return false;
    }

    public void openUserBroadcastFunction() {
        if (IntentUtil.isActivityTop(this, "ScreenOnlyShowLandScapeActivity")) {
            Toast.makeText(this, "当前处于截屏状态，无法广播，请退出截屏后发起广播", 0).show();
            return;
        }
        if (!moHenSelf.isConnected()) {
            Toast.makeText(mContext, "未与教师端建立连接，无法广播", 0).show();
            return;
        }
        if (isBroadcastTop()) {
            Toast.makeText(this, "已在广播状态", 0).show();
        } else {
            if (DevicesModel.getDeviceStyle() == 24) {
                showToast("此设备无法使用广播");
                return;
            }
            Intent intent = new Intent(getApplicationContext(), (Class<?>) H264DecoderActivity.class);
            intent.setFlags(268435456);
            startActivity(intent);
        }
    }

    public void closeUserBroadcastFunction() {
        if (isBroadcastTop()) {
            sendBroadcast(new Intent("com.mohen.broadcast.CLOSE"));
        }
    }

    public boolean isBroadcastTop() {
        return IntentUtil.isActivityTop(this, "com.mohen.edu.main.bc.qiang.H264DecoderActivity");
    }

    public void closeNewBroadcast() {
        sendBroadcast(new Intent("com.mohen.broadcast.CLOSE"));
    }

    public void closeCaptureActivity() {
        Log.d("johnson", "send broadcast to finish capture");
        sendBroadcast(new Intent("com.mohen.broadcast.CLOSE.CAPTURE"));
    }

    public void setServerAddressPrelude(String str) {
        this.mEditor.putString(Configure.SharedPreferencesKeys.IPADDRESS_PRE, str).commit();
    }

    public void setSchoolId(String str) {
        this.mEditor.putString(Configure.SharedPreferencesKeys.SCHOOL_ID, str).commit();
    }

    public void setTeacherIp(String str) {
        this.mEditor.putString(Configure.SharedPreferencesKeys.TEACHER_IP, str).commit();
    }

    public String getTeacherIp() {
        return this.mShared.getString(Configure.SharedPreferencesKeys.TEACHER_IP, "");
    }

    public void setVPNServerAddressPrelude(String str) {
        this.mEditor.putString(Configure.SharedPreferencesKeys.VPN_IP_ADDRESS, str).commit();
    }

    public void setVPNServerDomin(String str) {
        this.mEditor.putString(Configure.SharedPreferencesKeys.VPN_IP_DOMIN, str).commit();
    }

    public void setPasswrod(String str) {
        this.mEditor.putString(Configure.SharedPreferencesKeys.PASSWORD, str).commit();
    }

    public void setUserNumber(String str) {
        this.mEditor.putString("user_number", str).commit();
    }

    public void setRemember(boolean z) {
        this.mEditor.putBoolean(Configure.SharedPreferencesKeys.REMENBER, z).commit();
    }

    public void setApplicationSettingsName(String str) {
        this.mEditor.putString("application", str).commit();
    }

    public void setStudentLoginRange(int i) {
        this.mEditor.putInt(Configure.SharedPreferencesKeys.LOGIN_RANGE, i).commit();
    }

    public void setUserEncoderData(String str) {
        this.mEditor.putString(Configure.SharedPreferencesKeys.USER_ENCODER_DATA, str).commit();
    }

    public void setSettingsLogo(int i) {
        this.mEditor.putInt(Configure.SharedPreferencesKeys.SETTINGS_LOGO, i).commit();
    }

    public void setFunctionSupportHomeModel(boolean z) {
        this.mEditor.putBoolean(Configure.SharedPreferencesKeys.FUNCTION_SUPPORT_HOME_MODEL, z).commit();
    }

    public void setFunctionCircleLearn(boolean z) {
        this.mEditor.putBoolean(Configure.SharedPreferencesKeys.FUNCTION_CIRCLE_LEARN, z).commit();
    }

    public void setFunctionDailyLearn(boolean z) {
        this.mEditor.putBoolean(Configure.SharedPreferencesKeys.FUNCTION_DAILY_LEARN, z).commit();
    }

    public void setFunctionRelateHardware(boolean z) {
        this.mEditor.putBoolean(Configure.SharedPreferencesKeys.FUNCTION_RELATED_HARDWARE, z).commit();
    }

    public void setFunctionSwitchSchool(boolean z) {
        this.mEditor.putBoolean(Configure.SharedPreferencesKeys.FUNCTION_SUPPORT_SWITCH_SCHOOL, z).commit();
    }

    public void setFunctionCapClean(boolean z) {
        this.mEditor.putBoolean(Configure.SharedPreferencesKeys.FUNCTION_SUPPORT_CAP_CLEAN, z).commit();
    }

    public void setFunctionDongGuanResource(boolean z) {
        this.mEditor.putBoolean(Configure.SharedPreferencesKeys.FUNCTION_SUPPORT_DONGGUAN_RESOURCE, z).commit();
    }

    public void setFunctionLockAccount(boolean z) {
        this.mEditor.putBoolean(Configure.SharedPreferencesKeys.FUNCTION_LOCK_ACCOUNT, z).commit();
    }

    public void setFunctionHideCorrect(boolean z) {
        this.mEditor.putBoolean(Configure.SharedPreferencesKeys.FUNCTION_HIDE_CORRECT, z).commit();
    }

    public void setFunctionOpenLive(boolean z) {
        this.mEditor.putBoolean(Configure.SharedPreferencesKeys.FUNCTION_OPEN_LIEV, z).commit();
    }

    public void setKnowledgeUUID(String str) {
        this.mEditor.putString(Configure.SharedPreferencesKeys.KNOWLEDGE_UUID, str).commit();
    }

    public String getKnowledgeUUID() {
        return this.mShared.getString(Configure.SharedPreferencesKeys.KNOWLEDGE_UUID, "");
    }

    public void setLimitSettings(String str) {
        this.mEditor.putString(Configure.SharedPreferencesKeys.LIMIT_SETTINGS, str).commit();
    }

    public String getLimitSettings() {
        return this.mShared.getString(Configure.SharedPreferencesKeys.LIMIT_SETTINGS, "");
    }

    public String getNewServerIpPre() {
        return getServerAddressPrelude() + "/wuhen/interface/";
    }

    public String getServerAddressPrelude() {
        String string = this.mShared.getString(Configure.SharedPreferencesKeys.IPADDRESS_PRE, "");
        return StringUtil.isNull(string) ? addressPre : string;
    }

    public String getSchoolId() {
        return this.mShared.getString(Configure.SharedPreferencesKeys.SCHOOL_ID, "");
    }

    public String getVPNServerAddressPredule() {
        return this.mShared.getString(Configure.SharedPreferencesKeys.VPN_IP_ADDRESS, "");
    }

    public String getApplicationSettingsName() {
        return this.mShared.getString("application", "home");
    }

    public String getVPNServerDomin() {
        return this.mShared.getString(Configure.SharedPreferencesKeys.VPN_IP_DOMIN, "");
    }

    public String getUserNumber() {
        return this.mShared.getString("user_number", "");
    }

    public String getPassword() {
        return this.mShared.getString(Configure.SharedPreferencesKeys.PASSWORD, "123456");
    }

    public boolean getRemember() {
        return this.mShared.getBoolean(Configure.SharedPreferencesKeys.REMENBER, false);
    }

    public int getStudentLoginRange() {
        return this.mShared.getInt(Configure.SharedPreferencesKeys.LOGIN_RANGE, 0);
    }

    public String getUserEncoderData() {
        return this.mShared.getString(Configure.SharedPreferencesKeys.USER_ENCODER_DATA, "");
    }

    public void setPhoneLogoutMessage(String str) {
        this.mEditor.putString(Configure.SharedPreferencesKeys.PHONE_LOGOUT_MESSAGE, str).commit();
    }

    public String getPhoneLogoutMessage() {
        return this.mShared.getString(Configure.SharedPreferencesKeys.PHONE_LOGOUT_MESSAGE, "");
    }

    public void setPhoneUserKey(String str) {
        this.mEditor.putString(Configure.SharedPreferencesKeys.PHONE_USER_KEY_TEMP, str).commit();
    }

    public String getPhoneUserKey() {
        return this.mShared.getString(Configure.SharedPreferencesKeys.PHONE_USER_KEY_TEMP, "");
    }

    public void setCDNURLHeader(String str) {
        this.mEditor.putString(Configure.SharedPreferencesKeys.CDN_URL_HEADER, str).commit();
    }

    public String getCDNURLHeader() {
        return this.mShared.getString(Configure.SharedPreferencesKeys.CDN_URL_HEADER, "");
    }

    public int getSettingsLogo() {
        return this.mShared.getInt(Configure.SharedPreferencesKeys.SETTINGS_LOGO, -1);
    }

    public boolean getFunctionSupportHomeModel() {
        return this.mShared.getBoolean(Configure.SharedPreferencesKeys.FUNCTION_SUPPORT_HOME_MODEL, false);
    }

    public boolean getFunctionCircleLearn() {
        return this.mShared.getBoolean(Configure.SharedPreferencesKeys.FUNCTION_CIRCLE_LEARN, false);
    }

    public boolean getFunctionDailyLearn() {
        return this.mShared.getBoolean(Configure.SharedPreferencesKeys.FUNCTION_DAILY_LEARN, false);
    }

    public boolean getFunctionRelatedHardware() {
        return this.mShared.getBoolean(Configure.SharedPreferencesKeys.FUNCTION_RELATED_HARDWARE, false);
    }

    public boolean getFunctionSupportSwitchSchool() {
        return this.mShared.getBoolean(Configure.SharedPreferencesKeys.FUNCTION_SUPPORT_SWITCH_SCHOOL, false);
    }

    public boolean getFunctionSupportCapClean() {
        return this.mShared.getBoolean(Configure.SharedPreferencesKeys.FUNCTION_SUPPORT_CAP_CLEAN, false);
    }

    public boolean getFunctionDongGuanResource() {
        return this.mShared.getBoolean(Configure.SharedPreferencesKeys.FUNCTION_SUPPORT_DONGGUAN_RESOURCE, false);
    }

    public boolean getFunctionLockAccount() {
        return this.mShared.getBoolean(Configure.SharedPreferencesKeys.FUNCTION_LOCK_ACCOUNT, false);
    }

    public boolean getFunctionHideCorrect() {
        return this.mShared.getBoolean(Configure.SharedPreferencesKeys.FUNCTION_HIDE_CORRECT, false);
    }

    public boolean getFunctionOpenLive() {
        return this.mShared.getBoolean(Configure.SharedPreferencesKeys.FUNCTION_OPEN_LIEV, false);
    }

    public void setFunctionDefineResource(String str) {
        this.mEditor.putString(Configure.SharedPreferencesKeys.FUNCTION_SET_DEFINE_RESOURCE, str).commit();
    }

    public String getFunctionDefineResource() {
        return this.mShared.getString(Configure.SharedPreferencesKeys.FUNCTION_SET_DEFINE_RESOURCE, "");
    }

    public void setFunctionApplication(String str) {
        this.mEditor.putString(Configure.SharedPreferencesKeys.FUNCTION_SET_APPLICATION, str).commit();
    }

    public String getFunctionApplication() {
        return this.mShared.getString(Configure.SharedPreferencesKeys.FUNCTION_SET_APPLICATION, "");
    }

    public void setFunctionWifi(String str) {
        this.mEditor.putString(Configure.SharedPreferencesKeys.FUNCTION_SET_WIFI, str).commit();
    }

    public String getFunctionWifi() {
        return this.mShared.getString(Configure.SharedPreferencesKeys.FUNCTION_SET_WIFI, "");
    }

    public void setFunctionBrowser(String str) {
        this.mEditor.putString(Configure.SharedPreferencesKeys.FUNCTION_SET_BROWSWER, str).commit();
    }

    public String getFunctionBrowser() {
        return this.mShared.getString(Configure.SharedPreferencesKeys.FUNCTION_SET_BROWSWER, "");
    }

    public void setFunctionIllegalFile(String str) {
        this.mEditor.putString(Configure.SharedPreferencesKeys.FUNCTION_SET_ILLEGAL_FILE, str).commit();
    }

    public String getFunctionIllegalFile() {
        return this.mShared.getString(Configure.SharedPreferencesKeys.FUNCTION_SET_ILLEGAL_FILE, "");
    }

    public void setFunctionHasSetDeleteFile(boolean z) {
        this.mEditor.putBoolean(Configure.SharedPreferencesKeys.FUNCTION_HAS_SET_DELETE_FILE, z).commit();
    }

    public boolean getFunctionHasSetDeleteFile() {
        return this.mShared.getBoolean(Configure.SharedPreferencesKeys.FUNCTION_HAS_SET_DELETE_FILE, false);
    }

    public void setFunctionDeleteFileConfig(String str) {
        this.mEditor.putString(Configure.SharedPreferencesKeys.FUNCTION_SET_DELETE_FILE_CONFIG, str).commit();
    }

    public String getFunctionDeleteFileConfig() {
        return this.mShared.getString(Configure.SharedPreferencesKeys.FUNCTION_SET_DELETE_FILE_CONFIG, "");
    }

    public void setFunctionDeleteFileTime(String str) {
        this.mEditor.putString(Configure.SharedPreferencesKeys.FUNCTION_DELETE_FILE_TIME, str).commit();
    }

    public String getFunctionDeleteFileTime() {
        return this.mShared.getString(Configure.SharedPreferencesKeys.FUNCTION_DELETE_FILE_TIME, "");
    }

    public void setFunctionDeleteCircle(int i) {
        this.mEditor.putInt(Configure.SharedPreferencesKeys.FUNCTION_DELETE_CIRCLE, i).commit();
    }

    public int getFunctionDeleteCircle() {
        return this.mShared.getInt(Configure.SharedPreferencesKeys.FUNCTION_DELETE_CIRCLE, 0);
    }

    public void setFunctionSetManualHand(int i) {
        this.mEditor.putInt(Configure.SharedPreferencesKeys.FUNCTION_MANUAL_SET_HAND, i).commit();
    }

    public int getFunctionSetManualHand() {
        return this.mShared.getInt(Configure.SharedPreferencesKeys.FUNCTION_MANUAL_SET_HAND, 0);
    }

    public void setFunctionHasSetModuleAddr(boolean z) {
        this.mEditor.putBoolean(Configure.SharedPreferencesKeys.FUNCTION_HAS_SET_MODULE_ADDR, z).commit();
    }

    public boolean getFunctionHasSetModuleAddr() {
        return this.mShared.getBoolean(Configure.SharedPreferencesKeys.FUNCTION_HAS_SET_MODULE_ADDR, false);
    }

    public void setFunctionModuleAddrData(String str) {
        this.mEditor.putString(Configure.SharedPreferencesKeys.FUNCTION_MODULE_ADDR_DATA, str).commit();
    }

    public String getFunctionModuleAddrData() {
        return this.mShared.getString(Configure.SharedPreferencesKeys.FUNCTION_MODULE_ADDR_DATA, "");
    }

    public void setFunctionWifiManager(boolean z) {
        this.mEditor.putBoolean(Configure.SharedPreferencesKeys.FUNCTION_UNUSE_WIFI_MANAGER, z).commit();
    }

    public boolean getFunctionWifiManager() {
        return this.mShared.getBoolean(Configure.SharedPreferencesKeys.FUNCTION_UNUSE_WIFI_MANAGER, true);
    }

    public void setFunctionWifiManagerWifiTimes(int i) {
        this.mEditor.putInt(Configure.SharedPreferencesKeys.FUNCTION_NOT_ALLOW_WIFI_TIMES, i).commit();
    }

    public int getFunctionWifiManagerWifiTimes() {
        return this.mShared.getInt(Configure.SharedPreferencesKeys.FUNCTION_NOT_ALLOW_WIFI_TIMES, 0);
    }

    public void setFunctionCloseHuaweiMenu(boolean z) {
        this.mEditor.putBoolean(Configure.SharedPreferencesKeys.FUNCTION_CLOSE_HUAWEI_MENU, z).commit();
    }

    public boolean getFunctionCloseHuaweiMenu() {
        return this.mShared.getBoolean(Configure.SharedPreferencesKeys.FUNCTION_CLOSE_HUAWEI_MENU, false);
    }

    public void setFunctionUseWenXue(boolean z) {
        this.mEditor.putBoolean(Configure.SharedPreferencesKeys.FUNCTION_USE_WEN_XUE, z).commit();
    }

    public boolean getFunctionUseWenXue() {
        return this.mShared.getBoolean(Configure.SharedPreferencesKeys.FUNCTION_USE_WEN_XUE, false);
    }

    public void setFunctionWrongBookSwitch(int i) {
        this.mEditor.putInt(Configure.SharedPreferencesKeys.FUNCTION_WRONG_BOOK_SWITCH, i).commit();
    }

    public int getFunctionWrongBookSwitch() {
        return this.mShared.getInt(Configure.SharedPreferencesKeys.FUNCTION_WRONG_BOOK_SWITCH, 0);
    }

    public void setFunctionVacationShow(int i) {
        this.mEditor.putInt(Configure.SharedPreferencesKeys.FUNCTION_VACATION_SHOW, i).commit();
    }

    public int getFunctionVacationShow() {
        return this.mShared.getInt(Configure.SharedPreferencesKeys.FUNCTION_VACATION_SHOW, 0);
    }

    public void setFunctionHandCorrect(int i) {
        this.mEditor.putInt(Configure.SharedPreferencesKeys.FUNCTION_HAND_CORRECT, i).commit();
    }

    public int getFunctionHandCorrect() {
        return this.mShared.getInt(Configure.SharedPreferencesKeys.FUNCTION_HAND_CORRECT, 0);
    }

    public void setFunctionVideoSwitch(int i) {
        this.mEditor.putInt(Configure.SharedPreferencesKeys.FUNCTION_VIDEO_SWITCH, i).commit();
    }

    public int getFunctionShowDirectCar() {
        return this.mShared.getInt(Configure.SharedPreferencesKeys.FUNCTION_DIRECT_CAR_SHOW, 0);
    }

    public void setFunctionShowDirectCar(int i) {
        this.mEditor.putInt(Configure.SharedPreferencesKeys.FUNCTION_DIRECT_CAR_SHOW, i).commit();
    }

    public int getFunctionHideWifiSettings() {
        return this.mShared.getInt(Configure.SharedPreferencesKeys.FUNCTION_HIDE_WIFI_SETTINGS, 0);
    }

    public void setFunctionHideWifiSettings(int i) {
        this.mEditor.putInt(Configure.SharedPreferencesKeys.FUNCTION_HIDE_WIFI_SETTINGS, i).commit();
    }

    public int getFunctionShowVideo() {
        return this.mShared.getInt(Configure.SharedPreferencesKeys.FUNCTION_SHOW_VIDEO, 0);
    }

    public void setFunctionShowVideo(int i) {
        this.mEditor.putInt(Configure.SharedPreferencesKeys.FUNCTION_SHOW_VIDEO, i).commit();
    }

    public int getFunctionRestrantDate() {
        return this.mShared.getInt(Configure.SharedPreferencesKeys.FUNCTION_RESTRANT_DATE, 0);
    }

    public void setFunctionRestrantDate(int i) {
        this.mEditor.putInt(Configure.SharedPreferencesKeys.FUNCTION_RESTRANT_DATE, i).commit();
    }

    public int getFunctionVideoSwitch() {
        return this.mShared.getInt(Configure.SharedPreferencesKeys.FUNCTION_VIDEO_SWITCH, 0);
    }

    public void setFunctionClassControl(int i) {
        this.mEditor.putInt(Configure.SharedPreferencesKeys.FUNCTION_CLASS_CONTROL, i).commit();
    }

    public int getFunctionClassControl() {
        return this.mShared.getInt(Configure.SharedPreferencesKeys.FUNCTION_CLASS_CONTROL, 0);
    }

    public void setUsefulCloudUrl(String str) {
        this.mEditor.putString(Configure.SharedPreferencesKeys.USEFUL_CLOUD_URL, str).commit();
    }

    public String getUsefulCloudUrl() {
        return this.mShared.getString(Configure.SharedPreferencesKeys.USEFUL_CLOUD_URL, ImportantUrl.getCloudAddressPreUrl2());
    }

    public String getServerFileAddress() {
        return getServerAddressPrelude() + "/wuhen/";
    }

    public boolean isConnected() {
        return this.isConnected;
    }

    public void setConnected(boolean z) {
        this.isConnected = z;
    }

    public String getTeacherId() {
        return this.teacherId;
    }

    public void setTeacherId(String str) {
        this.teacherId = str;
    }

    public static String getCourseId(String str, List<NewCourse> list) {
        if (list == null) {
            return null;
        }
        for (int i = 0; i < list.size(); i++) {
            if (str.equals(list.get(i).getName())) {
                return list.get(i).getId();
            }
        }
        return null;
    }

    public void showCustomToast(int i, int i2, int i3, int i4, int i5) {
        View viewInflate = LayoutInflater.from(getApplicationContext()).inflate(R.layout.toast_scroe, (ViewGroup) null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.image_qiangda);
        imageView.setImageResource(i);
        ((AnimationDrawable) imageView.getDrawable()).start();
        ToastUtils.showToast(getApplicationContext(), viewInflate, i2, i3, i4, i5);
        ActionCollection actionCollection = ActionCollection.getInstance();
        ActionEntity actionEntity = new ActionEntity();
        actionEntity.setName("抢答");
        actionEntity.setV1(0);
        actionEntity.setV2(1);
        actionEntity.setType(304);
        actionEntity.setSid(actionCollection.getCurCourseId());
        actionEntity.setKid(actionCollection.getCurKnowledgeId());
        actionEntity.setCfg("");
        actionCollection.addAction(actionEntity);
    }

    public void showScoreNotify(int i, String str, int i2) {
        if (i == 0) {
            return;
        }
        View viewInflate = LayoutInflater.from(getApplicationContext()).inflate(R.layout.score_notify_layout, (ViewGroup) null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.ivScoreNotifyAnim);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tvScoreDetail);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.tvScoreObject);
        if (i > 0) {
            textView.setText(LatexConstant.PLUS + i);
            if (ProtectedEyesUtils.getUIMode() == 0) {
                imageView.setImageResource(R.drawable.notify_add_score);
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                imageView.setImageResource(R.drawable.notify_add_score_eyes);
            }
        } else {
            textView.setText(i + "");
            if (ProtectedEyesUtils.getUIMode() == 0) {
                imageView.setImageResource(R.drawable.notify_reduce_score);
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                imageView.setImageResource(R.drawable.notify_reduce_score_eyes);
            }
        }
        if (i2 == 0) {
            textView2.setText(str);
        } else if (i2 == 1) {
            if (str.endsWith("组")) {
                textView2.setText(str);
            } else {
                textView2.setText(str + "组");
            }
        }
        ((AnimationDrawable) imageView.getDrawable()).start();
        Toast toast = new Toast(getApplicationContext());
        toast.setDuration(0);
        toast.setView(viewInflate);
        toast.setGravity(16, 0, 0);
        toast.show();
    }

    public void showToast(final String str) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mohen.edu.main.application.MoHenApplication.1
            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(MoHenApplication.mContext, str, 0).show();
            }
        });
    }

    public static void sendUserAction(Context context, String str, int i) {
        if (moHenSelf.isConnected()) {
            HashMap map = new HashMap();
            map.put("appName", str);
            map.put("appType", i + "");
            byte[] bytes = new JSONObject(map).toString().getBytes();
            byte[] bArr = new byte[bytes.length + 1];
            bArr[0] = 117;
            System.arraycopy(bytes, 0, bArr, 1, bytes.length);
            sendTCPData(context, bArr);
        }
    }

    public static void sendQiangdaResult(Context context, int i) {
        byte[] bArrIntToByte = ByteUtil.intToByte(i);
        byte[] bArr = new byte[5];
        bArr[0] = 27;
        System.arraycopy(bArrIntToByte, 0, bArr, 1, bArrIntToByte.length);
        sendTCPData(context, bArr);
    }

    public HashMap<Integer, SuperBoardItem> getAnswerMap() {
        return this.answerMap;
    }

    public void setAnswerMap(HashMap<Integer, SuperBoardItem> map) {
        this.answerMap = map;
        printHashMap();
    }

    private void printHashMap() {
        for (Map.Entry<Integer, SuperBoardItem> entry : this.answerMap.entrySet()) {
            SuperBoardItem value = entry.getValue();
            if (value instanceof ObjectiveBoardItem) {
                Log.d("johnson", "key is " + entry.getKey() + ", value is " + ((ObjectiveBoardItem) value).getAnswer());
            } else if (value instanceof SubjectiveBoardItem) {
                Log.d("johnson", "key is " + entry.getKey() + ", value is " + ((SubjectiveBoardItem) value).getThrumbPath());
            }
        }
    }

    public static void recordBugInfor(String str) {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append(Configure.getCurDate() + " " + Configure.getCurTime() + StringUtils.LF);
            sb.append(VersionUtils.getVersionName(mContext).replace("Foxconn", "Sign") + StringUtils.LF);
            sb.append(str + StringUtils.LF);
            sb.append("\r\n");
            FileUtil.writeLogToFile(Configure.BUG_REPORT, sb.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void hookWebView() {
        Method declaredMethod;
        int i = Build.VERSION.SDK_INT;
        try {
            Class<?> cls = Class.forName("android.webkit.WebViewFactory");
            Field declaredField = cls.getDeclaredField("sProviderInstance");
            declaredField.setAccessible(true);
            if (declaredField.get(null) != null) {
                return;
            }
            if (i > 22) {
                declaredMethod = cls.getDeclaredMethod("getProviderClass", new Class[0]);
            } else if (i != 22) {
                return;
            } else {
                declaredMethod = cls.getDeclaredMethod("getFactoryClass", new Class[0]);
            }
            declaredMethod.setAccessible(true);
            Class cls2 = (Class) declaredMethod.invoke(cls, new Object[0]);
            Class<?> cls3 = Class.forName("android.webkit.WebViewDelegate");
            Constructor constructor = cls2.getConstructor(cls3);
            if (constructor != null) {
                constructor.setAccessible(true);
                Constructor<?> declaredConstructor = cls3.getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                declaredField.set("sProviderInstance", constructor.newInstance(declaredConstructor.newInstance(new Object[0])));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static int[] getWindowViewSize() {
        WindowManager windowManager = (WindowManager) mContext.getApplicationContext().getSystemService("window");
        int[] iArr = {windowManager.getDefaultDisplay().getWidth() / 1, windowManager.getDefaultDisplay().getHeight() / 1};
        Log.d("johnson", "get window view size " + iArr[0] + LatexConstant.COMMA + iArr[1]);
        return iArr;
    }

    public ActiveClass getmCurActiveClass() {
        return this.mCurActiveClass;
    }

    public void setmCurActiveClass(ActiveClass activeClass) {
        this.mCurActiveClass = activeClass;
    }

    public static boolean isStayUpgradeAactivity() {
        return stayUpgradeAactivity;
    }

    public static void setStayUpgradeAactivity(boolean z) {
        stayUpgradeAactivity = z;
    }

    public void startTimer(Context context, UserInfo userInfo) {
        try {
            ActionTimer actionTimer = new ActionTimer();
            this.mActionTimer = actionTimer;
            actionTimer.init(context);
            this.mActionTimer.start(10000L);
            ControlTimer controlTimer = new ControlTimer();
            this.mControlTimer = controlTimer;
            controlTimer.init(context);
            this.mControlTimer.start(60000L);
            if (DevicesModel.getDeviceStyle() != 41) {
                ListenPortalNetworkTimer listenPortalNetworkTimer = new ListenPortalNetworkTimer();
                this.mListenPortalNetworkTimer = listenPortalNetworkTimer;
                listenPortalNetworkTimer.init(context);
                this.mListenPortalNetworkTimer.start(500L);
            }
            UpdateServerSettingsTimer updateServerSettingsTimer = new UpdateServerSettingsTimer();
            this.mUpdateServerSettingsTimer = updateServerSettingsTimer;
            updateServerSettingsTimer.init(context);
            this.mUpdateServerSettingsTimer.start(UpgradeService.TWO_MINITE);
            CheckWipTimer checkWipTimer = new CheckWipTimer();
            this.mCheckWipTimer = checkWipTimer;
            checkWipTimer.init(context);
            this.mCheckWipTimer.start(UpgradeService.FIVE_MINITE);
            KeepCheckServerIpTimer keepCheckServerIpTimer = new KeepCheckServerIpTimer();
            this.mKeepCheckServerIpTimer = keepCheckServerIpTimer;
            keepCheckServerIpTimer.init(context);
            this.mKeepCheckServerIpTimer.start(WebResponse.DEFAULT_READ_TIMEOUT_MS);
            SyncPhotoTimer syncPhotoTimer = new SyncPhotoTimer();
            this.mSyncPhotoTimer = syncPhotoTimer;
            syncPhotoTimer.init(context);
            this.mSyncPhotoTimer.start(UpgradeService.FIVE_MINITE);
            SubmitNoteTimer submitNoteTimer = new SubmitNoteTimer();
            this.mSubmitNoteTimer = submitNoteTimer;
            submitNoteTimer.init(context);
            this.mSubmitNoteTimer.start(UpgradeService.FIVE_MINITE);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void stopTimer() {
        ListenPortalNetworkTimer listenPortalNetworkTimer;
        try {
            ActionTimer actionTimer = this.mActionTimer;
            if (actionTimer != null) {
                actionTimer.stop();
            }
            ControlTimer controlTimer = this.mControlTimer;
            if (controlTimer != null) {
                controlTimer.stop();
            }
            if (DevicesModel.getDeviceStyle() != 41 && (listenPortalNetworkTimer = this.mListenPortalNetworkTimer) != null) {
                listenPortalNetworkTimer.stop();
            }
            UpdateServerSettingsTimer updateServerSettingsTimer = this.mUpdateServerSettingsTimer;
            if (updateServerSettingsTimer != null) {
                updateServerSettingsTimer.stop();
            }
            CheckWipTimer checkWipTimer = this.mCheckWipTimer;
            if (checkWipTimer != null) {
                checkWipTimer.stop();
            }
            KeepCheckServerIpTimer keepCheckServerIpTimer = this.mKeepCheckServerIpTimer;
            if (keepCheckServerIpTimer != null) {
                keepCheckServerIpTimer.stop();
            }
            SyncPhotoTimer syncPhotoTimer = this.mSyncPhotoTimer;
            if (syncPhotoTimer != null) {
                syncPhotoTimer.stop();
            }
            SubmitNoteTimer submitNoteTimer = this.mSubmitNoteTimer;
            if (submitNoteTimer != null) {
                submitNoteTimer.stop();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public UserInfo getMyInfo() {
        Cursor cursorQuery = getContentResolver().query(Uri.parse(User.userContent), null, null, null, null);
        if (cursorQuery.getCount() == 0) {
            if (cursorQuery.isClosed()) {
                return null;
            }
            cursorQuery.close();
            return null;
        }
        cursorQuery.moveToFirst();
        UserInfo userInfo = new UserInfo(cursorQuery);
        if (!cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        return userInfo;
    }

    public View getView() {
        return this.view;
    }

    public void setView(View view) {
        this.view = view;
    }

    public InkView getInkView() {
        return this.inkView;
    }

    public void setInkView(InkView inkView) {
        this.inkView = inkView;
    }

    public PopupWindow getPenSettingsWindow() {
        return this.penSettingsWindow;
    }

    public void setPenSettingsWindow(PopupWindow popupWindow) {
        this.penSettingsWindow = popupWindow;
    }

    public NewLauncherActivity getNewLauncherActivity() {
        return this.newLauncherActivity;
    }

    public void setNewLauncherActivity(NewLauncherActivity newLauncherActivity) {
        this.newLauncherActivity = newLauncherActivity;
    }

    public ViewPagerLauncherActivity getViewPageActivity() {
        return this.viewPageActivity;
    }

    public void setViewPageActivity(ViewPagerLauncherActivity viewPagerLauncherActivity) {
        this.viewPageActivity = viewPagerLauncherActivity;
    }

    public DynamicLauncherActivity getDynamicLauncherActivity() {
        return this.dynamicLauncherActivity;
    }

    public void setDynamicLauncherActivity(DynamicLauncherActivity dynamicLauncherActivity) {
        this.dynamicLauncherActivity = dynamicLauncherActivity;
    }

    public BaseActivity getmActivity() {
        return this.mActivity;
    }

    public void setmActivity(BaseActivity baseActivity) {
        this.mActivity = baseActivity;
    }
}
