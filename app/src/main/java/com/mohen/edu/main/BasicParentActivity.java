package com.mohen.edu.main;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.PowerManager;
import android.view.View;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.mohen.edu.main.command.MoHenCommand;
import com.mohen.edu.main.command.MoHenCommandManger;
import com.mohen.edu.main.control.PhysicalKeySettings;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DeviceDistinct;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.core.OldDeviceInit;
import com.mohen.edu.main.database.entity.User;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.util.UncaughtException;

/* JADX INFO: loaded from: classes.dex */
public class BasicParentActivity extends FragmentActivity implements View.OnClickListener {
    public Context mContext;
    private IntentFilter mFilter;
    private MoHenCommand mCommand = null;
    private PowerManager mPowerManager = null;
    private PowerManager.WakeLock mWakeLock = null;
    private BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.BasicParentActivity.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().toString().equalsIgnoreCase(Configure.BroadcastKey.BROADCAST_UPDATE_CLASS_INFO)) {
                PhysicalKeySettings.disableBack(BasicParentActivity.this);
                PhysicalKeySettings.disableHome(BasicParentActivity.this);
                PhysicalKeySettings.disableRecent(BasicParentActivity.this);
            } else if (intent.getAction().toString().equalsIgnoreCase(Configure.BroadcastKey.DISCONNECT_TEACHER_MACHINE)) {
                PhysicalKeySettings.enableBack(BasicParentActivity.this);
                PhysicalKeySettings.enableHome(BasicParentActivity.this);
                PhysicalKeySettings.enableRecent(BasicParentActivity.this);
            }
        }
    };

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Thread.setDefaultUncaughtExceptionHandler(new UncaughtException(this));
        MoHenCommandManger.getCommandManager(this);
        MoHenCommand moHenCommand = this.mCommand;
        if (moHenCommand != null) {
            moHenCommand.open(this);
        }
        this.mContext = this;
        DeviceDistinct.regnizeDevice();
        IntentFilter intentFilter = new IntentFilter();
        this.mFilter = intentFilter;
        intentFilter.addAction(Configure.BroadcastKey.BROADCAST_UPDATE_CLASS_INFO);
        this.mFilter.addAction(Configure.BroadcastKey.DISCONNECT_TEACHER_MACHINE);
    }

    public void parentToast(String str) {
        Toast.makeText(this, str, 0).show();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        if (this.mPowerManager == null) {
            this.mPowerManager = (PowerManager) getSystemService("power");
        }
        if (this.mWakeLock == null) {
            this.mWakeLock = this.mPowerManager.newWakeLock(536870922, "BasicParentActivity:mohen");
        }
        this.mWakeLock.acquire();
        registerReceiver(this.mReceiver, this.mFilter);
        if (DevicesModel.isOldSystemBoard()) {
            new OldDeviceInit(this).init();
        }
        super.onResume();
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

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        MoHenCommand moHenCommand = this.mCommand;
        if (moHenCommand != null) {
            moHenCommand.close(this);
        }
        PowerManager.WakeLock wakeLock = this.mWakeLock;
        if (wakeLock != null) {
            wakeLock.release();
        }
        unregisterReceiver(this.mReceiver);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }
}
