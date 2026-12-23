package com.mohen.edu.main.broadcast;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.os.PowerManager;
import android.util.Log;
import android.view.KeyEvent;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.R;
import com.mohen.edu.main.action.ActionEntity;
import com.mohen.edu.main.action.SysInfo;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.database.entity.User;
import com.mohen.edu.main.database.entity.UserAction;
import com.mohen.edu.main.server.CommandService;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.JsonUtil;
import com.mohen.edu.main.util.SystemUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class BroadcastMainActivity extends Activity {
    public static final int CLOSE_BROADCAST = 111;
    public static final int OPEN_BROADCAST = 110;
    private String courseId;
    private String kid;
    private String knowledgeId;
    private String localAddr;
    private PowerManager.WakeLock mWakeLock;
    WifiManager.MulticastLock multicastLock;
    private PowerManager pManager;
    private String sid;
    private int spendTime;
    private long startTime;
    private BroadcastUdpSocket udpSocket;
    private String userKey;
    private boolean isBroadcastRegister = false;
    private BroadcastReceiver receiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.broadcast.BroadcastMainActivity.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.mohen.broadcast.CLOSE")) {
                BroadcastMainActivity.this.close();
            }
        }
    };

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.remoteview_activity);
        allowMulticast();
        Intent intent = getIntent();
        if (intent.hasExtra(MoHenApplication.USER_BROADCAST_KEY_ISUDP)) {
            Configure.IS_UDP = intent.getBooleanExtra(MoHenApplication.USER_BROADCAST_KEY_ISUDP, false);
        }
        if (intent.hasExtra(MoHenApplication.USER_BROADCAST_KEY_REMOTE)) {
            Configure.REMOTEDESKTOP_ADDRESS = intent.getStringExtra(MoHenApplication.USER_BROADCAST_KEY_REMOTE);
        }
        try {
            this.udpSocket = new BroadcastUdpSocket(null, 21317, (RemoteDeskTopView) findViewById(R.id.remotedesktop));
        } catch (IOException e) {
            e.printStackTrace();
        }
        init();
        Configure.setStartTime(System.currentTimeMillis());
    }

    private void init() {
        Cursor cursorQuery = getContentResolver().query(Uri.parse(User.userContent), null, null, null, null);
        cursorQuery.moveToFirst();
        this.userKey = cursorQuery.getString(cursorQuery.getColumnIndex("key"));
        this.localAddr = cursorQuery.getString(cursorQuery.getColumnIndex("baseUrl"));
        this.courseId = cursorQuery.getString(cursorQuery.getColumnIndex("courseId"));
        this.knowledgeId = cursorQuery.getString(cursorQuery.getColumnIndex("knowledgeId"));
        if (cursorQuery.isClosed()) {
            return;
        }
        cursorQuery.close();
    }

    @Override // android.app.Activity
    protected void onResume() {
        if (!SystemUtil.isBroadcastRegister(this, "com.mohen.broadcast.CLOSE")) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.mohen.broadcast.CLOSE");
            registerReceiver(this.receiver, intentFilter);
            this.isBroadcastRegister = true;
            PowerManager powerManager = (PowerManager) getSystemService("power");
            this.pManager = powerManager;
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(536870922, "MoHenLauncher:mohen");
            this.mWakeLock = wakeLockNewWakeLock;
            wakeLockNewWakeLock.acquire();
        }
        this.startTime = System.currentTimeMillis();
        super.onResume();
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("time", DateUtil.getCurrentDetailTime());
            this.spendTime = (int) ((System.currentTimeMillis() - this.startTime) / 1000);
            ContentValues contentValues = new ContentValues();
            contentValues.put("v1", (Integer) 1);
            contentValues.put("v2", Integer.valueOf(this.spendTime));
            contentValues.put("name", "广播");
            contentValues.put("type", (Integer) 303);
            contentValues.put("kid", this.knowledgeId);
            contentValues.put("sid", this.courseId);
            contentValues.put("cfg", jSONObject.toString());
            getContentResolver().insert(UserAction.CONTENT_URI, contentValues);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void submitActionList(List<ActionEntity> list) {
        if (list.size() == 0 || MoHenApplication.moHenSelf.getmCurActiveClass() == null) {
            return;
        }
        byte[] bytes = JsonUtil.transferActions(list).getBytes();
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", "Report");
        requestParams.put("mode", "uploadReport");
        requestParams.put("key", this.userKey);
        requestParams.put("rid", Configure.getRandomString());
        requestParams.put("cid", MoHenApplication.moHenSelf.getmCurActiveClass().getClassId());
        try {
            URL url = new URL(this.localAddr + "?" + requestParams.toString());
            Log.d("johnson", "broadcast submit action url is " + url);
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setConnectTimeout(3000);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestProperty("Content-Type", "text/html");
            httpURLConnection.setRequestProperty("Content-Length", String.valueOf(bytes.length));
            httpURLConnection.getOutputStream().write(bytes);
            if (httpURLConnection.getResponseCode() == 200) {
                InputStream inputStream = httpURLConnection.getInputStream();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    try {
                        int i = inputStream.read(bArr);
                        if (i == -1) {
                            break;
                        } else {
                            byteArrayOutputStream.write(bArr, 0, i);
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
                try {
                    new JSONObject(new String(byteArrayOutputStream.toByteArray())).getInt("result");
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void close() {
        int spendTime = Configure.getSpendTime(System.currentTimeMillis());
        ActionEntity actionEntity = new ActionEntity();
        actionEntity.setName("广播");
        actionEntity.setV1(1);
        actionEntity.setV2(spendTime);
        actionEntity.setType(303);
        actionEntity.setSid(this.courseId);
        actionEntity.setKid(this.knowledgeId);
        actionEntity.setCfg("");
        final ArrayList arrayList = new ArrayList();
        if (!actionEntity.getKid().equals("") && !actionEntity.getSid().equals("")) {
            arrayList.add(actionEntity);
        }
        new Thread(new Runnable() { // from class: com.mohen.edu.main.broadcast.BroadcastMainActivity.1
            @Override // java.lang.Runnable
            public void run() {
                BroadcastMainActivity.this.submitActionList(arrayList);
            }
        }).start();
        if (SystemUtil.isBroadcastRegister(this, "com.mohen.broadcast.CLOSE")) {
            unregisterReceiver(this.receiver);
        }
        BroadcastUdpSocket broadcastUdpSocket = this.udpSocket;
        if (broadcastUdpSocket != null) {
            broadcastUdpSocket.onDestory();
        }
        WifiManager.MulticastLock multicastLock = this.multicastLock;
        if (multicastLock != null && multicastLock.isHeld()) {
            this.multicastLock.release();
        }
        PowerManager.WakeLock wakeLock = this.mWakeLock;
        if (wakeLock != null && wakeLock.isHeld()) {
            this.mWakeLock.release();
        }
        Log.d("johnson", "will send broadcast close command");
        MoHenApplication.sendTCPData(this, new byte[]{111});
        finish();
    }

    private void allowMulticast() {
        WifiManager.MulticastLock multicastLockCreateMulticastLock = ((WifiManager) getApplicationContext().getSystemService(SysInfo._NAME_WIFI)).createMulticastLock("multicast.test");
        this.multicastLock = multicastLockCreateMulticastLock;
        multicastLockCreateMulticastLock.acquire();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        Log.d("johnson", "onKeyDown " + i);
        if (i == 26) {
            Intent intent = new Intent(CommandService.BROADCASTRECEIVER);
            intent.putExtra("command", new byte[]{1, 0, 0, 0, 0});
            sendBroadcast(intent);
        } else if (i == 4) {
            close();
        }
        return super.onKeyDown(i, keyEvent);
    }
}
