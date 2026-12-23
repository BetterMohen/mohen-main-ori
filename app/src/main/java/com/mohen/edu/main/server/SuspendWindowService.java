package com.mohen.edu.main.server;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.ScreencapManager;
import android.app.Service;
import android.app.csdk.CSDKManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.fragment.app.FragmentTransaction;
import com.knc.superhramanager.SuperHRAManager;
import com.mohen.edu.main.DynamicLauncherActivity;
import com.mohen.edu.main.PhotoActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.RemindUserProtectEyesActivity;
import com.mohen.edu.main.ScreenOnlyCaptureActivity;
import com.mohen.edu.main.action.SubmitSysInfo;
import com.mohen.edu.main.action.SysInfo;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.command.MoHenCommandManger;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.database.entity.SysInfoEntity;
import com.mohen.edu.main.database.entity.User;
import com.mohen.edu.main.database.entity.UserAction;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.sync.write.NewWriteActivity;
import com.mohen.edu.main.util.ByteUtil;
import com.mohen.edu.main.util.CheckConnectSchoolServerHelper;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.IntentUtil;
import com.mohen.edu.main.util.Logger;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.util.ToolsUtil;
import com.mohen.practice.activity.CaptureActivity;
import java.io.IOException;
import java.text.SimpleDateFormat;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.thirdparty.com.google.android.exoplayer2.DefaultRenderersFactory;
import org.mozilla.thirdparty.com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import org.opencv.features2d.FeatureDetector;

/* JADX INFO: loaded from: classes.dex */
public class SuspendWindowService extends Service implements View.OnTouchListener, View.OnClickListener, View.OnLongClickListener {
    public static final String BROADCAST_CLOSE_BLACK_SCREEN = "close_black_screen";
    public static final String BROADCAST_GET_SETTINGS = "broadcast_get_settings";
    public static final String BROADCAST_OPEN_BLACK_SCREEN = "open_black_screen";
    public static final String BROADCAST_USER_CONFIRM_REMIND = "user_confirm_remind";
    public static final int MSG_CONNECT_SCHOOL_SERVER = 3;
    public static final int MSG_COUNT = 0;
    public static final int MSG_SCREEN_OFF = 2;
    public static final int MSG_SCREEN_ON = 1;
    public static final int MSG_START_CAPTURE = 4;
    private static final String NOTIFICATION_ID = "channedId";
    private static final String NOTIFICATION_NAME = "channedId";
    public static final int REMIND_TIME = 900;
    public static final int REST_TIME = 180;
    private CSDKManager csdkManager;
    private int historyX;
    private int historyY;
    private LayoutInflater inflater;
    private ImageView ivSuspendIcon;
    private String kid;
    private ScreencapManager mCapManager;
    private SuperHRAManager mSuperHRAManager;
    private View menuView;
    private NotificationManager notificationManager;
    private WindowManager.LayoutParams params;
    private String sid;
    private WindowManager suspendWM;
    private UserInfo user;
    private View view;
    private final int viewId = FragmentTransaction.TRANSIT_FRAGMENT_OPEN;
    private boolean lockStatus = false;
    private long useTime = 0;
    private long restTime = 0;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.server.SuspendWindowService.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                SuspendWindowService.access$008(SuspendWindowService.this);
                if (SuspendWindowService.this.useTime >= 900) {
                    SuspendWindowService.this.startRemindActivity();
                    return;
                } else {
                    SuspendWindowService.this.mHandler.sendEmptyMessageDelayed(0, 1000L);
                    return;
                }
            }
            if (message.what == 2) {
                SuspendWindowService.this.mHandler.removeMessages(0);
                SuspendWindowService.this.mHandler.removeMessages(2);
                SuspendWindowService.access$308(SuspendWindowService.this);
                if (SuspendWindowService.this.restTime >= 180) {
                    SuspendWindowService.this.useTime = 0L;
                    return;
                } else {
                    SuspendWindowService.this.mHandler.sendEmptyMessageDelayed(2, 1000L);
                    return;
                }
            }
            if (message.what == 1) {
                SuspendWindowService.this.restTime = 0L;
                SuspendWindowService.this.mHandler.removeMessages(2);
                SuspendWindowService.this.mHandler.removeMessages(0);
                SuspendWindowService.this.mHandler.sendEmptyMessage(0);
                return;
            }
            if (message.what == 3) {
                if (MoHenApplication.moHenSelf.getStudentLoginRange() == 1) {
                    new CheckConnectSchoolServerHelper().check(SuspendWindowService.this.user.getUserKey(), new CheckConnectSchoolServerHelper.CheckCallback() { // from class: com.mohen.edu.main.server.SuspendWindowService.1.1
                        @Override // com.mohen.edu.main.util.CheckConnectSchoolServerHelper.CheckCallback
                        public void connectSuccess(String str) {
                            Log.d("johnson", "connect success");
                            SuspendWindowService.this.sendBroadcast(new Intent(Configure.BroadcastKey.CONNECT_TEACHER_MACHINE));
                        }

                        @Override // com.mohen.edu.main.util.CheckConnectSchoolServerHelper.CheckCallback
                        public void connectFail(String str) {
                            sendEmptyMessageDelayed(3, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                        }
                    });
                }
            } else if (message.what == 4) {
                SuspendWindowService.this.startToCapture();
            }
        }
    };
    private BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.server.SuspendWindowService.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().toString().equals(Configure.BroadcastKey.READY_TO_CAPTURE_SCREEN)) {
                Log.d("johnson", "view will set gone");
                SuspendWindowService.this.view.setVisibility(8);
                return;
            }
            if (intent.getAction().toString().equals(Configure.BroadcastKey.END_TO_CAPTURE_SCREEN)) {
                Log.d("johnson", "view will set visible");
                SuspendWindowService.this.view.setVisibility(0);
                return;
            }
            if (intent.getAction().toString().equals(Configure.BroadcastKey.READY_TO_LOCK_SCREEN)) {
                SuspendWindowService.this.lockStatus = true;
                SuspendWindowService.this.hideMenu();
                SuspendWindowService.this.showButton();
                return;
            }
            if (intent.getAction().toString().equals(Configure.BroadcastKey.END_TO_LOCK_SCREEN)) {
                SuspendWindowService.this.lockStatus = false;
                return;
            }
            if (intent.getAction().toString().equals(SuspendWindowService.BROADCAST_GET_SETTINGS)) {
                SuspendWindowService.this.updateSuspendIcon();
                return;
            }
            if (intent.getAction().toString().equals(ProtectedEyesUtils.BRAODCAST_CHANGED_UI_MODEL)) {
                SuspendWindowService.this.updateMenuItems();
                SuspendWindowService.this.updateSuspendIcon();
                return;
            }
            if (intent.getAction().toString().equals("android.intent.action.SCREEN_ON")) {
                if (Configure.isOpenRemindUser) {
                    SuspendWindowService.this.mHandler.sendEmptyMessage(1);
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("time", DateUtil.getCurrentDetailTime());
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("v1", (Integer) 1);
                    contentValues.put("v2", (Integer) 0);
                    contentValues.put("name", "亮屏");
                    contentValues.put("type", (Integer) 300);
                    contentValues.put("kid", SuspendWindowService.this.kid);
                    contentValues.put("sid", SuspendWindowService.this.sid);
                    contentValues.put("cfg", jSONObject.toString());
                    SuspendWindowService.this.getContentResolver().insert(UserAction.CONTENT_URI, contentValues);
                    return;
                } catch (JSONException e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (intent.getAction().toString().equals("android.intent.action.SCREEN_OFF")) {
                if (Configure.isOpenRemindUser) {
                    SuspendWindowService.this.mHandler.sendEmptyMessage(2);
                }
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("time", DateUtil.getCurrentDetailTime());
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("v1", (Integer) 1);
                    contentValues2.put("v2", (Integer) 0);
                    contentValues2.put("name", "黑屏");
                    contentValues2.put("type", (Integer) 300);
                    contentValues2.put("kid", SuspendWindowService.this.kid);
                    contentValues2.put("sid", SuspendWindowService.this.sid);
                    contentValues2.put("cfg", jSONObject2.toString());
                    SuspendWindowService.this.getContentResolver().insert(UserAction.CONTENT_URI, contentValues2);
                    return;
                } catch (JSONException e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            if (intent.getAction().toString().equals(SuspendWindowService.BROADCAST_OPEN_BLACK_SCREEN)) {
                if (Configure.isOpenRemindUser) {
                    SuspendWindowService.this.mHandler.sendEmptyMessage(2);
                    return;
                }
                return;
            }
            if (intent.getAction().toString().equals(SuspendWindowService.BROADCAST_CLOSE_BLACK_SCREEN)) {
                if (Configure.isOpenRemindUser) {
                    SuspendWindowService.this.mHandler.sendEmptyMessage(1);
                    return;
                }
                return;
            }
            if (intent.getAction().toString().equals(SuspendWindowService.BROADCAST_USER_CONFIRM_REMIND)) {
                if (Configure.isOpenRemindUser) {
                    SuspendWindowService.this.useTime = 0L;
                    SuspendWindowService.this.mHandler.removeMessages(0);
                    SuspendWindowService.this.mHandler.sendEmptyMessage(0);
                    return;
                }
                return;
            }
            if (intent.getAction().toString().equals(Configure.BroadcastKey.CONNECT_TEACHER_MACHINE)) {
                Log.d("johnson", "receive broadcast CONNECT_TEACHER_MACHINE");
                if (MoHenApplication.moHenSelf.isConnected()) {
                    SuspendWindowService.this.ivSuspendIcon.setImageResource(R.drawable.suspend_icon_connected);
                    return;
                }
                return;
            }
            if (intent.getAction().toString().equals(Configure.BroadcastKey.DISCONNECT_TEACHER_MACHINE)) {
                if (MoHenApplication.moHenSelf.isConnected()) {
                    return;
                }
                SuspendWindowService.this.ivSuspendIcon.setImageResource(R.drawable.suspend_icon_disconnected);
                return;
            }
            if (intent.getAction().toString().equals(Configure.BroadcastKey.DEFINE_ACTION_FORCE_LOGOUT)) {
                MoHenApplication.moHenSelf.executeLogout();
                return;
            }
            if (intent.getAction().toString().equalsIgnoreCase("android.intent.action.BATTERY_CHANGED")) {
                try {
                    int intExtra = intent.getIntExtra("level", 0);
                    StringBuilder sb = new StringBuilder();
                    sb.append(DateUtil.getCurrentDetailTime() + "   ");
                    sb.append("当前电量:" + intExtra + StringUtils.LF);
                    FileUtil.writeLogToFile(Configure.TEMP_PHOTO_METE + DateUtil.getCurrentDate() + ".txt", sb.toString());
                    return;
                } catch (IOException e3) {
                    e3.printStackTrace();
                    return;
                }
            }
            if (intent.getAction().toString().equalsIgnoreCase("android.net.wifi.STATE_CHANGE")) {
                try {
                    Log.d("johnson", "SuspendWindowService wifi is connected");
                    if (((NetworkInfo) intent.getParcelableExtra("networkInfo")).getState().equals(NetworkInfo.State.CONNECTED)) {
                        Cursor cursorQuery = SuspendWindowService.this.getContentResolver().query(SysInfoEntity.CONTENT_URI, null, null, null, null);
                        cursorQuery.moveToLast();
                        if (cursorQuery.getCount() == 0) {
                            if (!cursorQuery.isClosed()) {
                                cursorQuery.close();
                            }
                        } else {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("data"));
                            if (!cursorQuery.isClosed()) {
                                cursorQuery.close();
                            }
                            if (Math.abs(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(new JSONObject(string).getString("time")).getTime() - System.currentTimeMillis()) >= AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS) {
                                FileUtil.saveSysLog(DateUtil.getCurrentDetailTime() + " wifi switch\n");
                                SysInfo.saveSysInfo(SuspendWindowService.this, MoHenApplication.moHenSelf.getTeacherId());
                                new SubmitSysInfo(SuspendWindowService.this).submit();
                            }
                        }
                        Log.d("johnson", "net has connected");
                        Intent intent2 = new Intent(MoHenApplication.moHenSelf.getApplicationContext(), (Class<?>) DynamicLauncherActivity.class);
                        intent2.setFlags(268435456);
                        SuspendWindowService.this.startActivity(intent2);
                    }
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
        }
    };

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    static /* synthetic */ long access$008(SuspendWindowService suspendWindowService) {
        long j = suspendWindowService.useTime;
        suspendWindowService.useTime = 1 + j;
        return j;
    }

    static /* synthetic */ long access$308(SuspendWindowService suspendWindowService) {
        long j = suspendWindowService.restTime;
        suspendWindowService.restTime = 1 + j;
        return j;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Log.d("johnson", "SuspendWindowService onCreate~ begin time is " + jCurrentTimeMillis);
        if (Build.VERSION.SDK_INT >= 26) {
            this.notificationManager = (NotificationManager) getSystemService("notification");
            this.notificationManager.createNotificationChannel(new NotificationChannel("channedId", "channedId", 4));
            startForeground(1, getNotification());
        }
        initSuspendWindow();
        showButton();
        addRegisterBroadcast();
        initCaptureManager();
        if (Configure.isOpenRemindUser) {
            this.mHandler.sendEmptyMessage(0);
        }
        Cursor cursorQuery = getContentResolver().query(Uri.parse(User.userContent), null, null, null, null);
        if (cursorQuery.getCount() == 0) {
            if (!cursorQuery.isClosed()) {
                cursorQuery.close();
            }
            MoHenApplication.moHenSelf.executeLogout();
        } else {
            cursorQuery.moveToFirst();
            this.sid = cursorQuery.getString(cursorQuery.getColumnIndex("courseId"));
            this.kid = cursorQuery.getString(cursorQuery.getColumnIndex("knowledgeId"));
            this.user = new UserInfo(cursorQuery);
            if (!cursorQuery.isClosed()) {
                cursorQuery.close();
            }
        }
        this.mHandler.sendEmptyMessageDelayed(3, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        Log.d("johnson", "SuspendWindowService onCreate spend time is " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    private void initCaptureManager() {
        if (DevicesModel.getDeviceStyle() == 6 || DevicesModel.getDeviceStyle() == 7 || DevicesModel.getDeviceStyle() == 8 || DevicesModel.getDeviceStyle() == 28) {
            this.mCapManager = (ScreencapManager) getSystemService("screencap_service");
            return;
        }
        if (DevicesModel.getDeviceStyle() == 31 || DevicesModel.getDeviceStyle() == 37) {
            this.mCapManager = (ScreencapManager) getSystemService("screencap");
            return;
        }
        if (DevicesModel.getDeviceStyle() == 34) {
            this.mCapManager = (ScreencapManager) getSystemService("screencap");
        } else if (DevicesModel.getDeviceStyle() == 42) {
            this.csdkManager = new CSDKManager(this);
        } else if (DevicesModel.getDeviceStyle() == 46) {
            this.mSuperHRAManager = new SuperHRAManager(this);
        }
    }

    private Notification getNotification() {
        Notification.Builder contentText = new Notification.Builder(this).setSmallIcon(R.drawable.ic_launcher_background).setContentTitle(getString(R.string.service_title)).setContentText(getString(R.string.service_running));
        if (Build.VERSION.SDK_INT >= 26) {
            contentText.setChannelId("channedId");
        }
        return contentText.build();
    }

    private void initSuspendWindow() {
        this.suspendWM = (WindowManager) getApplicationContext().getSystemService("window");
        this.params = new WindowManager.LayoutParams();
        if (Build.VERSION.SDK_INT >= 26) {
            this.params.type = 2038;
        } else {
            this.params.type = FeatureDetector.PYRAMID_STAR;
        }
        this.params.format = 1;
        this.params.flags = 40;
        this.params.gravity = 51;
        this.historyX = this.suspendWM.getDefaultDisplay().getWidth() - 72;
        this.historyY = (this.suspendWM.getDefaultDisplay().getHeight() - 72) / 2;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getApplication());
        this.inflater = layoutInflaterFrom;
        View viewInflate = layoutInflaterFrom.inflate(R.layout.suspend, (ViewGroup) null);
        this.view = viewInflate;
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.iv_suspend_button);
        this.ivSuspendIcon = imageView;
        imageView.setImageResource(R.drawable.suspend_icon_disconnected);
        updateSuspendIcon();
        this.view.setId(FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.view.setOnClickListener(this);
        this.view.setOnLongClickListener(this);
        View viewInflate2 = this.inflater.inflate(R.layout.suspend_menu, (ViewGroup) null);
        this.menuView = viewInflate2;
        viewInflate2.findViewById(R.id.iv_menu_broadcast).setOnClickListener(this);
        this.menuView.findViewById(R.id.iv_menu_cap).setOnClickListener(this);
        this.menuView.findViewById(R.id.iv_menu_home).setOnClickListener(this);
        this.menuView.findViewById(R.id.iv_menu_show).setOnClickListener(this);
        this.menuView.findViewById(R.id.iv_menu_photo).setOnClickListener(this);
        this.menuView.findViewById(R.id.rlayour_menu_parent).setOnClickListener(this);
        updateMenuItems();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateMenuItems() {
        ((RelativeLayout) this.menuView.findViewById(R.id.rlSuspendBackground)).setBackgroundResource(R.drawable.new_suspend_menu_background_win8);
        ((ImageView) this.menuView.findViewById(R.id.iv_menu_broadcast)).setImageResource(R.drawable.new_suspend_menu_broadcast_win8);
        if (MoHenApplication.moHenSelf.getFunctionVideoSwitch() == 1) {
            ((ImageView) this.menuView.findViewById(R.id.iv_menu_show)).setImageResource(R.drawable.new_suspend_menu_scan_win8);
        } else {
            ((ImageView) this.menuView.findViewById(R.id.iv_menu_show)).setImageResource(R.drawable.new_suspend_menu_show_win8);
        }
        ((ImageView) this.menuView.findViewById(R.id.iv_menu_home)).setImageResource(R.drawable.new_suspend_menu_home_win8);
        if (Configure.isOpenSameScreen) {
            ((ImageView) this.menuView.findViewById(R.id.iv_menu_photo)).setImageResource(R.drawable.new_suspend_menu_group);
        } else {
            ((ImageView) this.menuView.findViewById(R.id.iv_menu_photo)).setImageResource(R.drawable.new_suspend_menu_camera_win8);
        }
        ((ImageView) this.menuView.findViewById(R.id.iv_menu_cap)).setImageResource(R.drawable.new_suspend_menu_capture_win8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSuspendIcon() {
        Log.d("johnson", "updateSuspendIcon " + MoHenApplication.moHenSelf.isConnected());
        if (MoHenApplication.moHenSelf.isConnected()) {
            this.ivSuspendIcon.setImageResource(R.drawable.suspend_icon_connected);
        } else {
            this.ivSuspendIcon.setImageResource(R.drawable.suspend_icon_disconnected);
        }
        View view = this.menuView;
        if (view == null || view.findViewById(R.id.iv_menu_show) == null) {
            return;
        }
        if (MoHenApplication.moHenSelf.getFunctionVideoSwitch() == 1) {
            ((ImageView) this.menuView.findViewById(R.id.iv_menu_show)).setImageResource(R.drawable.new_suspend_menu_scan_win8);
        } else {
            ((ImageView) this.menuView.findViewById(R.id.iv_menu_show)).setImageResource(R.drawable.new_suspend_menu_show_win8);
        }
    }

    private void addRegisterBroadcast() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(Configure.BroadcastKey.READY_TO_CAPTURE_SCREEN);
        intentFilter.addAction(Configure.BroadcastKey.END_TO_CAPTURE_SCREEN);
        intentFilter.addAction(Configure.BroadcastKey.READY_TO_LOCK_SCREEN);
        intentFilter.addAction(Configure.BroadcastKey.END_TO_LOCK_SCREEN);
        intentFilter.addAction(ProtectedEyesUtils.BRAODCAST_CHANGED_UI_MODEL);
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction(BROADCAST_GET_SETTINGS);
        intentFilter.addAction(BROADCAST_OPEN_BLACK_SCREEN);
        intentFilter.addAction(BROADCAST_CLOSE_BLACK_SCREEN);
        intentFilter.addAction(BROADCAST_USER_CONFIRM_REMIND);
        intentFilter.addAction(Configure.BroadcastKey.CONNECT_TEACHER_MACHINE);
        intentFilter.addAction(Configure.BroadcastKey.DISCONNECT_TEACHER_MACHINE);
        intentFilter.addAction(Configure.BroadcastKey.DEFINE_ACTION_FORCE_LOGOUT);
        intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        registerReceiver(this.mReceiver, intentFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showButton() {
        this.params.width = (int) getResources().getDimension(R.dimen.suspend_button_size);
        this.params.height = (int) getResources().getDimension(R.dimen.suspend_button_size);
        this.params.x = this.historyX;
        this.params.y = this.historyY;
        try {
            this.suspendWM.addView(this.view, this.params);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showMenu() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        if (Build.VERSION.SDK_INT >= 26) {
            layoutParams.type = 2038;
        } else {
            layoutParams.type = FeatureDetector.PYRAMID_STAR;
        }
        layoutParams.format = 1;
        layoutParams.flags = 40;
        layoutParams.gravity = 51;
        layoutParams.width = -1;
        layoutParams.height = -1;
        layoutParams.x = 0;
        layoutParams.y = 0;
        Logger.debug("x is " + layoutParams.x + "; y is " + layoutParams.y);
        try {
            this.suspendWM.addView(this.menuView, layoutParams);
        } catch (Exception unused) {
        }
    }

    private void hideButton() {
        try {
            this.suspendWM.removeView(this.view);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideMenu() {
        try {
            this.suspendWM.removeView(this.menuView);
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        try {
            this.suspendWM.removeView(this.view);
        } catch (Exception unused) {
        }
        try {
            this.suspendWM.removeView(this.menuView);
        } catch (Exception unused2) {
        }
        unregisterReceiver(this.mReceiver);
        Handler handler = this.mHandler;
        if (handler != null) {
            this.useTime = 0L;
            handler.removeMessages(0);
        }
        super.onDestroy();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z = false;
        if (action == 0) {
            this.historyX = this.params.x;
            this.historyY = this.params.y;
        } else if (action == 1) {
            float fAbs = Math.abs(this.historyX - motionEvent.getRawX()) - view.getWidth();
            float fAbs2 = Math.abs(this.historyY - motionEvent.getRawY()) - view.getHeight();
            if (this.historyY >= 0 ? this.historyX >= 0 ? fAbs >= 0.0f || fAbs2 >= 0.0f : fAbs2 >= 0.0f : fAbs >= 0.0f) {
                z = true;
            }
            this.historyX = ((int) motionEvent.getRawX()) - (this.view.getWidth() / 2);
            this.historyY = ((int) motionEvent.getRawY()) - (this.view.getHeight() / 2);
            this.view.setOnTouchListener(null);
        } else if (action == 2) {
            this.params.x = ((int) motionEvent.getRawX()) - (this.view.getWidth() / 2);
            this.params.y = ((int) motionEvent.getRawY()) - (this.view.getHeight() / 2);
            if (!this.lockStatus) {
                this.suspendWM.updateViewLayout(this.view, this.params);
            }
        }
        return z;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        view.setOnTouchListener(this);
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!ToolsUtil.networkIsAvaliable(this)) {
            MoHenApplication.moHenSelf.showToast("请打开wifi连接网络");
            return;
        }
        int id = view.getId();
        if (id == 4097) {
            if (this.lockStatus) {
                return;
            }
            hideButton();
            showMenu();
            return;
        }
        if (id != R.id.rlayour_menu_parent) {
            switch (id) {
                case R.id.iv_menu_broadcast /* 2131231478 */:
                    hideMenu();
                    showButton();
                    if (DevicesModel.getDeviceStyle() == 24) {
                        MoHenApplication.moHenSelf.showToast("此设备无法使用广播");
                    } else if (IntentUtil.isActivityTop(this, "ScreenOnlyShowLandScapeActivity")) {
                        Toast.makeText(this, "当前处于截屏状态，无法广播，请退出截屏后发起广播", 0).show();
                    } else if (MoHenApplication.moHenSelf.isBroadcastTop()) {
                        Toast.makeText(this, "已在广播状态", 0).show();
                    } else if (Configure.isTeacherControl()) {
                        MoHenApplication.sendTCPData(this, new byte[]{110});
                        Intent intent = new Intent(CommandService.BROADCASTRECEIVER);
                        intent.putExtra("command", new byte[]{1, 0, 0, 0, 0});
                        sendBroadcast(intent);
                        Intent intent2 = new Intent(CommandService.BROADCASTRECEIVER);
                        intent2.putExtra("command", new byte[]{1, 2, 0, 0, 0});
                        sendBroadcast(intent2);
                    } else {
                        Toast.makeText(this, getString(R.string.broadcast_fail), 0).show();
                    }
                    break;
                case R.id.iv_menu_cap /* 2131231479 */:
                    if (DevicesModel.getDeviceStyle() == 10) {
                        hideMenu();
                        showButton();
                        this.view.setVisibility(8);
                        this.mHandler.sendEmptyMessageDelayed(4, 100L);
                    } else if (DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 23) {
                        hideMenu();
                        showButton();
                        this.view.setVisibility(8);
                        this.mHandler.sendEmptyMessageDelayed(4, 100L);
                    } else if (DevicesModel.getDeviceStyle() == 42) {
                        hideMenu();
                        showButton();
                        this.view.setVisibility(8);
                        this.mHandler.sendEmptyMessageDelayed(4, 100L);
                    } else if (DevicesModel.getDeviceStyle() == 46) {
                        hideMenu();
                        showButton();
                        this.view.setVisibility(8);
                        this.mHandler.sendEmptyMessageDelayed(4, 100L);
                    } else if (DevicesModel.getDeviceStyle() == 12 || DevicesModel.getDeviceStyle() == 13 || DevicesModel.getDeviceStyle() == 14 || DevicesModel.getDeviceStyle() == 24 || DevicesModel.getDeviceStyle() == 38) {
                        MoHenApplication.moHenSelf.showToast("不支持截屏");
                    } else if (DevicesModel.getDeviceStyle() == -1) {
                        MoHenApplication.moHenSelf.showToast("不支持截屏");
                    } else {
                        hideMenu();
                        showButton();
                        if (MoHenApplication.moHenSelf.getFunctionRelatedHardware()) {
                            MoHenApplication.moHenSelf.showToast(getString(R.string.limit_function));
                        } else {
                            this.view.setVisibility(8);
                            this.mHandler.sendEmptyMessageDelayed(4, 500L);
                        }
                    }
                    break;
                case R.id.iv_menu_home /* 2131231480 */:
                    if (!this.lockStatus) {
                        hideMenu();
                        showButton();
                    }
                    break;
                case R.id.iv_menu_photo /* 2131231481 */:
                    hideMenu();
                    showButton();
                    if (IntentUtil.isActivityTop(this, "ScreenOnlyShowLandScapeActivity")) {
                        Toast.makeText(this, "当前处于截屏状态，无法拍照，请退出截屏后再拍照", 0).show();
                    } else if (Configure.isOpenSameScreen) {
                        MoHenApplication.sendTCPData(this, ByteUtil.intToByte(118));
                        if (!MoHenApplication.checkActivityIsRunning(this, "com.mohen.edu.main", MoHenCommandManger.SAME_SCREEN_CLASS_NAME)) {
                            Intent intent3 = new Intent();
                            intent3.setClass(getApplicationContext(), NewWriteActivity.class);
                            intent3.setFlags(268435456);
                            startActivity(intent3);
                        }
                    } else if (MoHenApplication.moHenSelf.getFunctionRelatedHardware()) {
                        MoHenApplication.moHenSelf.showToast(getString(R.string.limit_function));
                    } else if (!Configure.isPhotoCapture()) {
                        Intent intent4 = new Intent(this, (Class<?>) PhotoActivity.class);
                        intent4.setFlags(268435456);
                        startActivity(intent4);
                    }
                    break;
                case R.id.iv_menu_show /* 2131231482 */:
                    hideMenu();
                    showButton();
                    if (MoHenApplication.moHenSelf.getFunctionVideoSwitch() == 1) {
                        if (!IntentUtil.isActivityTop(this, "CaptureActivity") && !IntentUtil.isActivityTop(this, "VideoOnlyPlayerActivity")) {
                            PermissionManager.checkPhotoPermission(MoHenApplication.launcherActivity, new PermissionManager.PermissionManagerCallback() { // from class: com.mohen.edu.main.server.SuspendWindowService.3
                                @Override // com.mohen.edu.main.util.PermissionManager.PermissionManagerCallback
                                public void goOnDirect() {
                                    MoHenApplication.launcherActivity.startActivityForResult(new Intent(SuspendWindowService.this, (Class<?>) CaptureActivity.class), 10);
                                }
                            });
                            break;
                        }
                    } else {
                        if (MoHenApplication.moHenSelf.isConnected()) {
                            MoHenApplication.sendTCPData(this, new byte[]{116});
                            try {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("time", DateUtil.getCurrentDetailTime());
                                ContentValues contentValues = new ContentValues();
                                contentValues.put("v1", (Integer) 1);
                                contentValues.put("v2", (Integer) 0);
                                contentValues.put("name", "展示");
                                contentValues.put("type", (Integer) 300);
                                contentValues.put("kid", this.kid);
                                contentValues.put("sid", this.sid);
                                contentValues.put("cfg", jSONObject.toString());
                                getContentResolver().insert(UserAction.CONTENT_URI, contentValues);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                        } else {
                            MoHenApplication.moHenSelf.showToast("未连接到教师端，请尝试退出账号重新登录后再进行展示。");
                        }
                        break;
                    }
                    break;
            }
            return;
        }
        Logger.debug("click menu outside");
        hideMenu();
        showButton();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startToCapture() {
        Log.d("johnson", "startToCapture~");
        if (IntentUtil.isActivityTop(this, "ScreenOnlyShowLandScapeActivity")) {
            sendBroadcast(new Intent(Configure.BroadcastKey.END_TO_CAPTURE_SCREEN));
            Toast.makeText(this, "当前已经处于截屏页面，请退出截屏页面后再重新截屏", 0).show();
        } else {
            Intent intent = new Intent(this, (Class<?>) ScreenOnlyCaptureActivity.class);
            intent.setFlags(268435456);
            startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startRemindActivity() {
        if (Configure.isOpenRemindUser) {
            Intent intent = new Intent(this, (Class<?>) RemindUserProtectEyesActivity.class);
            intent.setFlags(268435456);
            startActivity(intent);
        }
    }

    private void checkLiveExist() {
        if (MoHenApplication.moHenSelf.checkApplicationIsInstalled(Configure.NEW_LIVE_PROJECT[0])) {
            if (DevicesModel.getDeviceStyle() == 0) {
                Intent intent = new Intent("android.intent.action.DELETE.Hide", Uri.parse("package:" + Configure.NEW_LIVE_PROJECT[0]));
                intent.addFlags(268435456);
                startActivity(intent);
            } else if (DevicesModel.getDeviceStyle() == 6) {
                ComponentName componentName = new ComponentName(Configure.COMPONENT_NAME, Configure.COMPONENT_RECEIVER);
                Intent intent2 = new Intent(Configure.UNINSTALLAPK_BROADCAST);
                intent2.putExtra("packageName", Configure.NEW_LIVE_PROJECT[0]);
                intent2.setComponent(componentName);
                sendBroadcast(intent2);
            }
        }
    }
}
