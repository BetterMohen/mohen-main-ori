package com.mohen.edu.main.broadcast;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.os.PowerManager;
import android.util.Log;
import android.view.KeyEvent;
import com.mohen.edu.main.R;
import com.mohen.edu.main.action.SysInfo;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class BroadcastActivity extends Activity {
    public static final int CLOSE_BROADCAST = 111;
    public static final int OPEN_BROADCAST = 110;
    private PowerManager.WakeLock mWakeLock;
    WifiManager.MulticastLock multicastLock;
    private PowerManager pManager;
    private BroadcastReceiver receiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.broadcast.BroadcastActivity.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals("com.mohen.broadcast.CLOSE")) {
                BroadcastActivity.this.close();
            } else if (action.equalsIgnoreCase("android.intent.action.SCREEN_OFF")) {
                BroadcastActivity.this.close();
            }
        }
    };
    private BroadcastUdpSocket udpSocket;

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
    }

    @Override // android.app.Activity
    protected void onResume() {
        try {
            PowerManager powerManager = (PowerManager) getSystemService("power");
            this.pManager = powerManager;
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(536870922, "MoHenLauncher:mohen");
            this.mWakeLock = wakeLockNewWakeLock;
            wakeLockNewWakeLock.acquire();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.mohen.broadcast.CLOSE");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            registerReceiver(this.receiver, intentFilter);
            super.onResume();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void close() {
        try {
            unregisterReceiver(this.receiver);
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
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void allowMulticast() {
        WifiManager.MulticastLock multicastLockCreateMulticastLock = ((WifiManager) getApplicationContext().getSystemService(SysInfo._NAME_WIFI)).createMulticastLock("multicast.test");
        this.multicastLock = multicastLockCreateMulticastLock;
        multicastLockCreateMulticastLock.acquire();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        Log.d("johnson", "onKeyDown " + i);
        if (i == 4) {
            close();
        }
        return super.onKeyDown(i, keyEvent);
    }
}
