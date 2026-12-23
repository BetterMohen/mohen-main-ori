package com.mohen.edu.main.control;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.itextpdf.text.pdf.PdfBoolean;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.control.service.IMyAidlInterface;
import com.mohen.edu.main.R;
import com.mohen.edu.main.TranstionActivity;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.client.MoHenHttpClient;
import com.mohen.edu.main.command.JumpCommand;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.core.ImportantUrl;
import com.mohen.edu.main.database.entity.User;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.HangUtils;
import com.mohen.edu.main.util.IntentUtil;
import com.mohen.edu.main.util.StringUtil;
import com.mohen.edu.main.view.htextview.HTextView;
import com.mohen.edu.main.view.htextview.HTextViewType;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONObject;
import org.mozilla.geckoview.WebResponse;
import org.mozilla.thirdparty.com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;

/* JADX INFO: loaded from: classes.dex */
public class ControlPageHelper {
    public static final String BASE_URL = "https://wuhen-weike.com/control/limit/getUserPloy";
    public static final String DEBUG_URL = "http://192.168.60.178:8091/limit/getUserPloy";
    public static final int MSG_CLOSE = 4;
    public static final int MSG_CLOSE_BUBUGAO = 7;
    public static final int MSG_DELEY = 0;
    public static final int MSG_IS_WIFI_SETTINGS = 5;
    public static final int MSG_RESHOW = 1;
    public static final int MSG_SHOW = 3;
    public static final int MSG_SHOW_BUBUGAO = 6;
    public static final int MSG_UPDATE_CLICK = 2;
    private static final boolean debug = false;
    private static ControlPageHelper mControlHelper;
    private static UserInfo user;
    private ImageView btnUpdate;
    private ImageView btnWifiSettings;
    private View controlPage;
    private IMyAidlInterface iMyAidlInterface;
    private Context mContext;
    private TimerTask mTimerTask;
    private Timer timer;
    private HTextView tvHintInfo;
    private TextView tvManager;
    private boolean startTimerControl = false;
    private int clickNumber = 0;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.control.ControlPageHelper.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                ControlPageHelper.this.startTimer();
                return;
            }
            if (message.what == 1) {
                try {
                    Log.d("johnson", "will show control page");
                    ControlPageHelper.this.show();
                    ControlPageHelper.this.stopTimer();
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (message.what == 2) {
                ControlPageHelper.this.clickNumber = 0;
                return;
            }
            if (message.what == 3) {
                ControlPageHelper.this.show();
                return;
            }
            if (message.what == 4) {
                ControlPageHelper.this.close();
                return;
            }
            if (message.what == 6) {
                if (DevicesModel.getDeviceStyle() != 41 || MoHenApplication.moHenSelf.isConnected()) {
                    return;
                }
                ControlPageHelper.this.mContext.sendBroadcast(new Intent(Configure.BroadcastKey.BROADCAST_SHOW_SWITCH_BUBUGAO));
                return;
            }
            if (message.what == 7) {
                if (DevicesModel.getDeviceStyle() != 41 || MoHenApplication.moHenSelf.isConnected()) {
                    return;
                }
                if (!IntentUtil.isPackageOnTop(ControlPageHelper.this.mContext, JumpCommand.packageNames)) {
                    IntentUtil.forceStopPackage(ControlPageHelper.this.mContext, IntentUtil.getTopPackageName(ControlPageHelper.this.mContext));
                    Intent intent = new Intent();
                    intent.setPackage("com.mohen.edu.main");
                    intent.setAction("android.intent.action.MAIN");
                    intent.addCategory("android.intent.category.HOME");
                    intent.addFlags(268435456);
                    ControlPageHelper.this.mContext.startActivity(intent);
                }
                ControlPageHelper.this.mContext.sendBroadcast(new Intent(Configure.BroadcastKey.BROADCAST_CLOSE_SWITCH_BUBUGAO));
                return;
            }
            if (message.what == 5) {
                if (((Boolean) message.obj).booleanValue()) {
                    Toast.makeText(ControlPageHelper.this.mContext, "当前网络正常", 0).show();
                    return;
                }
                ControlPageHelper.this.close();
                ControlPageHelper.this.mHandler.sendEmptyMessageDelayed(0, AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
                Intent intent2 = new Intent(ControlPageHelper.this.mContext, (Class<?>) TranstionActivity.class);
                intent2.putExtra("type", 0);
                intent2.setFlags(268435456);
                ControlPageHelper.this.mContext.startActivity(intent2);
            }
        }
    };
    private ServiceConnection serviceConnection = new ServiceConnection() { // from class: com.mohen.edu.main.control.ControlPageHelper.6
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                ControlPageHelper.this.mContext.unbindService(ControlPageHelper.this.serviceConnection);
            }
            ControlPageHelper.this.iMyAidlInterface = IMyAidlInterface.Stub.asInterface(iBinder);
            Log.d("johnson", "aidl sync bind service success");
            try {
                if (ControlPageHelper.this.iMyAidlInterface != null) {
                    Log.d("johnson", "aidl sync will call syncCloudData");
                    ControlPageHelper.this.iMyAidlInterface.syncCloudData();
                }
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Log.d("johnson", "aidl sync unbind service success");
            if (ControlPageHelper.this.iMyAidlInterface != null) {
                ControlPageHelper.this.iMyAidlInterface = null;
            }
        }
    };

    static /* synthetic */ int access$208(ControlPageHelper controlPageHelper) {
        int i = controlPageHelper.clickNumber;
        controlPageHelper.clickNumber = i + 1;
        return i;
    }

    public ControlPageHelper(Context context) {
        this.mContext = context;
    }

    public static ControlPageHelper getInstance(Context context) {
        if (mControlHelper == null) {
            mControlHelper = new ControlPageHelper(context);
        }
        Cursor cursorQuery = context.getContentResolver().query(Uri.parse(User.userContent), null, null, null, null);
        if (cursorQuery.getCount() == 0) {
            if (!cursorQuery.isClosed()) {
                cursorQuery.close();
            }
            MoHenApplication.moHenSelf.executeLogout();
        } else {
            cursorQuery.moveToFirst();
            user = new UserInfo(cursorQuery);
            if (!cursorQuery.isClosed()) {
                cursorQuery.close();
            }
        }
        return mControlHelper;
    }

    public void show() {
        Log.d("johnson", "show~");
        if (this.controlPage == null) {
            View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.control_page_layout, (ViewGroup) null);
            this.controlPage = viewInflate;
            this.btnWifiSettings = (ImageView) viewInflate.findViewById(R.id.btnWifiSetting);
            this.btnUpdate = (ImageView) this.controlPage.findViewById(R.id.btnUpdate);
            this.tvManager = (TextView) this.controlPage.findViewById(R.id.tvManager);
            this.btnWifiSettings.setOnClickListener(new MyOnClickListener());
            this.btnUpdate.setOnClickListener(new MyOnClickListener());
            this.tvManager.setOnClickListener(new MyOnClickListener());
            HTextView hTextView = (HTextView) this.controlPage.findViewById(R.id.tvHintInfo);
            this.tvHintInfo = hTextView;
            hTextView.setOnClickListener(null);
            this.tvHintInfo.setTextColor(-1);
            this.tvHintInfo.setBackgroundColor(-16777216);
            this.tvHintInfo.setTypeface(null);
            this.tvHintInfo.setAnimateType(HTextViewType.LINE);
            this.tvHintInfo.animateText("当前是平板的禁用时间，请安心学习");
            if (MoHenApplication.moHenSelf.isControlHand()) {
                HangUtils.hideBack(this.mContext, PdfBoolean.TRUE);
                HangUtils.hideHome(this.mContext, PdfBoolean.TRUE);
                HangUtils.hideMenu(this.mContext, PdfBoolean.TRUE);
            }
        }
        MoHenApplication.addViewToScreen(this.controlPage);
    }

    public void close() {
        MoHenApplication.removeViewFromScreen(this.controlPage);
        if (MoHenApplication.moHenSelf.isControlHand()) {
            HangUtils.hideBack(this.mContext, PdfBoolean.FALSE);
            HangUtils.hideHome(this.mContext, PdfBoolean.FALSE);
            HangUtils.hideMenu(this.mContext, PdfBoolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startTimer() {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.timer == null) {
            this.timer = new Timer();
        }
        if (this.mTimerTask == null) {
            this.mTimerTask = new TimerTask() { // from class: com.mohen.edu.main.control.ControlPageHelper.2
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    if (System.currentTimeMillis() - jCurrentTimeMillis > WebResponse.DEFAULT_READ_TIMEOUT_MS) {
                        ControlPageHelper.this.mHandler.sendEmptyMessage(1);
                        return;
                    }
                    boolean zIsActivityTop = IntentUtil.isActivityTop(ControlPageHelper.this.mContext, "TranstionActivity", "WifiSettingsActivity");
                    Log.d("johnson", "timer~ isWifiTop is " + zIsActivityTop);
                    if (zIsActivityTop) {
                        return;
                    }
                    ControlPageHelper.this.mHandler.sendEmptyMessage(1);
                }
            };
        }
        this.startTimerControl = true;
        this.timer.schedule(this.mTimerTask, 0L, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopTimer() {
        Timer timer = this.timer;
        if (timer != null) {
            timer.cancel();
            this.timer = null;
        }
        TimerTask timerTask = this.mTimerTask;
        if (timerTask != null) {
            timerTask.cancel();
            this.mTimerTask = null;
        }
        this.startTimerControl = false;
    }

    private class MyOnClickListener implements View.OnClickListener {
        private MyOnClickListener() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.getId() == R.id.btnWifiSetting) {
                ControlPageHelper.this.close();
                ControlPageHelper.this.mHandler.sendEmptyMessageDelayed(0, AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
                Intent intent = new Intent(ControlPageHelper.this.mContext, (Class<?>) TranstionActivity.class);
                intent.putExtra("type", 0);
                intent.setFlags(268435456);
                ControlPageHelper.this.mContext.startActivity(intent);
                return;
            }
            if (view.getId() == R.id.btnUpdate) {
                Log.d("johnson", "click update");
                ControlPageHelper.this.newUpdateCategary(false);
                if (DevicesModel.isOurControlSystem()) {
                    ControlPageHelper.this.bindControlService();
                    return;
                }
                return;
            }
            if (view.getId() == R.id.tvManager) {
                Log.d("johnson", "click manager");
                if (ControlPageHelper.this.clickNumber == 0) {
                    ControlPageHelper.this.mHandler.sendEmptyMessageDelayed(2, 10000L);
                }
                if (ControlPageHelper.this.clickNumber > 50) {
                    ControlPageHelper.this.clickNumber = 0;
                    return;
                }
                ControlPageHelper.access$208(ControlPageHelper.this);
                if (ControlPageHelper.this.clickNumber == 50) {
                    ControlPageHelper.this.close();
                    ControlPageHelper.this.mHandler.sendEmptyMessageDelayed(0, AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
                    Intent intent2 = new Intent(ControlPageHelper.this.mContext, (Class<?>) TranstionActivity.class);
                    intent2.putExtra("type", 1);
                    intent2.setFlags(268435456);
                    ControlPageHelper.this.mContext.startActivity(intent2);
                }
            }
        }
    }

    public void updateCategary(final boolean z) {
        if (z || !this.startTimerControl) {
            RequestParams requestParams = new RequestParams();
            requestParams.put("userId", MoHenApplication.moHenSelf.getSchoolId() + MoHenApplication.moHenSelf.getUserNumber());
            MoHenHttpClient.okHttpGet(BASE_URL, requestParams, new MoHenHttpClient.OkHttpCallBack() { // from class: com.mohen.edu.main.control.ControlPageHelper.3
                @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
                public void onResponse(String str, String str2) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        if (jSONObject.getInt("status") == 0) {
                            MoHenApplication.moHenSelf.setLimitSettings(jSONObject.getJSONArray("result").toString());
                        }
                        if (!z) {
                            ControlPageHelper.this.decideToGetTime();
                            return;
                        }
                        Message message = new Message();
                        message.what = 5;
                        message.obj = true;
                        ControlPageHelper.this.mHandler.sendMessage(message);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
                public void onFailure(String str, String str2) {
                    if (!z) {
                        ControlPageHelper.this.decideToGetTime();
                        return;
                    }
                    Message message = new Message();
                    message.what = 5;
                    message.obj = false;
                    ControlPageHelper.this.mHandler.sendMessage(message);
                }
            });
        }
    }

    public void newUpdateCategary(final boolean z) {
        if (z || !this.startTimerControl) {
            RequestParams requestParams = new RequestParams();
            requestParams.put("userId", MoHenApplication.moHenSelf.getSchoolId() + MoHenApplication.moHenSelf.getUserNumber());
            MoHenHttpClient.okHttpGet(BASE_URL, requestParams, new MoHenHttpClient.OkHttpCallBack() { // from class: com.mohen.edu.main.control.ControlPageHelper.4
                @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
                public void onResponse(String str, String str2) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        if (jSONObject.getInt("status") == 0) {
                            MoHenApplication.moHenSelf.setLimitSettings(jSONObject.toString());
                        }
                        if (!z) {
                            ControlPageHelper.this.decideToGetTime();
                            return;
                        }
                        Message message = new Message();
                        message.what = 5;
                        message.obj = true;
                        ControlPageHelper.this.mHandler.sendMessage(message);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
                public void onFailure(String str, String str2) {
                    Log.d("johnson", "updateCategary fail " + str);
                    if (!z) {
                        ControlPageHelper.this.decideToGetTime();
                        return;
                    }
                    Message message = new Message();
                    message.what = 5;
                    message.obj = false;
                    ControlPageHelper.this.mHandler.sendMessage(message);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void decideToGetTime() {
        if (MoHenApplication.moHenSelf.getLimitSettings().equalsIgnoreCase("")) {
            return;
        }
        getServerTime();
    }

    private void getServerTime() {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", "School");
        requestParams.put("mode", "getTime");
        requestParams.put("key", user.getUserKey());
        MoHenHttpClient.okHttpGet(ImportantUrl.getActualAddressPreURL(), requestParams, new MoHenHttpClient.OkHttpCallBack() { // from class: com.mohen.edu.main.control.ControlPageHelper.5
            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onResponse(String str, String str2) {
                try {
                    Log.d("johnson", "get time info is " + str);
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.getInt("result") != 0) {
                        ControlPageHelper.this.judgeTime(false, "");
                    } else {
                        ControlPageHelper.this.judgeTime(true, jSONObject.getString("data"));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onFailure(String str, String str2) {
                ControlPageHelper.this.judgeTime(false, "");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void judgeTime(boolean z, String str) {
        Log.d("johnson", "judge time is " + str);
        try {
            if (z) {
                newCompareTime(str);
            } else {
                newCompareTime(DateUtil.getSystemTime());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void newCompareTime(String str) {
        Log.d("johnson", "newCompareTime");
        try {
            JSONObject jSONObject = new JSONObject(MoHenApplication.moHenSelf.getLimitSettings());
            if (jSONObject.getInt("status") == 0) {
                JSONArray jSONArray = new JSONArray(jSONObject.getJSONObject("result").getString("sys"));
                Log.d("johnson", "sysArray is " + jSONArray.toString());
                boolean zIsTimeBelongToSector = false;
                for (int i = 0; i < jSONArray.length(); i++) {
                    if (jSONArray.getJSONObject(i).isNull("limitType")) {
                        zIsTimeBelongToSector = DateUtil.isTimeBelongToSector(str, jSONArray.getJSONObject(i).getJSONObject("limit").getString("start"), jSONArray.getJSONObject(i).getJSONObject("limit").getString("end"));
                        Log.d("johnson", "needforbid " + i + ", sys is " + zIsTimeBelongToSector);
                        if (zIsTimeBelongToSector) {
                            break;
                        }
                    }
                }
                boolean zIsTimeBelongToSector2 = false;
                for (int i2 = 0; i2 < jSONArray.length() && (jSONArray.getJSONObject(i2).isNull("limitType") || !(zIsTimeBelongToSector2 = DateUtil.isTimeBelongToSector(str, jSONArray.getJSONObject(i2).getJSONObject("limit").getString("start"), jSONArray.getJSONObject(i2).getJSONObject("limit").getString("end")))); i2++) {
                }
                JSONArray jSONArray2 = new JSONArray(jSONObject.getJSONObject("result").getString("per"));
                Log.d("johnson", "perArray is " + jSONArray2.toString());
                for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                    int i4 = jSONArray2.getJSONObject(i3).getInt("isRepeat");
                    Log.d("johnson", "isRepeat is " + i4);
                    if (i4 == 1) {
                        if (jSONArray2.getJSONObject(i3).getInt("repeatActive") != 0) {
                            String string = jSONArray2.getJSONObject(i3).getString("repeatPloy");
                            String string2 = jSONArray2.getJSONObject(i3).getString("startTime");
                            String string3 = jSONArray2.getJSONObject(i3).getString("endTime");
                            if (StringUtil.isContainsToday(string, str)) {
                                int i5 = jSONArray2.getJSONObject(i3).getInt("usePloy");
                                if (i5 == 1) {
                                    if (DateUtil.isTimeBelongToSector(str, string2, string3)) {
                                        Log.d("johnson", "needForbid 2 is " + zIsTimeBelongToSector);
                                        zIsTimeBelongToSector = false;
                                    }
                                } else if (i5 == 0 && DateUtil.isTimeBelongToSector(str, string2, string3)) {
                                    Log.d("johnson", "needForbid 3 is " + zIsTimeBelongToSector);
                                    zIsTimeBelongToSector = true;
                                }
                            }
                        }
                    } else {
                        String string4 = jSONArray2.getJSONObject(i3).getString("startTime");
                        String string5 = jSONArray2.getJSONObject(i3).getString("endTime");
                        if (StringUtil.isToday(jSONArray2.getJSONObject(i3).getString("activeDate"), str)) {
                            Log.d("johnson", "isToday is true");
                            int i6 = jSONArray2.getJSONObject(i3).getInt("usePloy");
                            if (i6 == 1) {
                                if (DateUtil.isTimeBelongToSector(str, string4, string5)) {
                                    Log.d("johnson", "needForbid 4 is " + zIsTimeBelongToSector);
                                    zIsTimeBelongToSector = false;
                                } else {
                                    Log.d("johnson", "needForbid 4 not between time");
                                }
                            } else if (i6 == 0) {
                                if (DateUtil.isTimeBelongToSector(str, string4, string5)) {
                                    Log.d("johnson", "needForbid 5 is " + zIsTimeBelongToSector);
                                    zIsTimeBelongToSector = true;
                                } else {
                                    Log.d("johnson", "needForbid 5 not between time");
                                }
                            }
                        }
                    }
                }
                Log.d("johnson", "will judge needForbid is " + zIsTimeBelongToSector);
                if (zIsTimeBelongToSector) {
                    this.mHandler.sendEmptyMessage(3);
                } else {
                    this.mHandler.sendEmptyMessage(4);
                }
                if (zIsTimeBelongToSector2) {
                    this.mHandler.sendEmptyMessage(6);
                } else {
                    this.mHandler.sendEmptyMessage(7);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bindControlService() {
        Log.d("johnson", "aidl sync bind service");
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.mohen.edu.control", "com.mohen.edu.control.service.RegisterReceiverService"));
        this.mContext.bindService(intent, this.serviceConnection, 1);
    }
}
