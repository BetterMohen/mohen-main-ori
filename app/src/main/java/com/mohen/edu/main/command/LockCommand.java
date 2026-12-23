package com.mohen.edu.main.command;

import android.app.csdk.CSDKManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.provider.Settings;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.itextpdf.text.pdf.PdfBoolean;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.User;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.util.BroadcastUtil;
import com.mohen.edu.main.util.HangUtils;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.util.StatusBarUtil;

/* JADX INFO: loaded from: classes.dex */
public class LockCommand extends StateCommand {
    public static final int MSG_CHECK_LOCK = 0;
    private CSDKManager csdkManager;
    private View lockView;
    private Context mContext;
    private DbManager mManager;
    private UserInfo userInfo;
    private int commandInt = 1;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.command.LockCommand.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
        }
    };

    @Override // com.mohen.edu.main.command.MoHenCommand
    protected int getCommandInd() {
        return this.commandInt;
    }

    @Override // com.mohen.edu.main.command.MoHenCommand, com.mohen.edu.main.command.MoHenCommandInterface
    public boolean open(Context context) {
        this.mContext = context;
        UserInfo myInfo = ((BaseActivity) context).getMyInfo();
        this.userInfo = myInfo;
        if (myInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
            return true;
        }
        updateManager(this.mContext);
        lock();
        return true;
    }

    @Override // com.mohen.edu.main.command.MoHenCommand, com.mohen.edu.main.command.MoHenCommandInterface
    public boolean close(Context context) {
        this.mContext = context;
        updateManager(context);
        unLock();
        return true;
    }

    private void updateManager(Context context) {
        this.mManager = DbManager.getInstance(context);
        if (DevicesModel.getDeviceStyle() == 42) {
            this.csdkManager = new CSDKManager(context);
        }
        Log.d("johnson", "init csdkManager is " + this.csdkManager);
    }

    private void lock() {
        addViewToScreen(this.mContext);
        StatusBarUtil.disableStatusBar(this.mContext);
        this.mContext.sendBroadcast(new Intent(Configure.BroadcastKey.READY_TO_LOCK_SCREEN));
        DbManager dbManager = this.mManager;
        if (dbManager != null) {
            dbManager.updateUserLockStatus(this.mContext, this.userInfo.getUserKey(), 1);
        }
        checkSetHomeStatus(this.mContext);
        if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33) {
            if (MoHenApplication.moHenSelf.isControlLing()) {
                BroadcastUtil.sendBroadcast(this.mContext, Configure.BroadcastKey.LING_CHUANG_ACTION_DISABLE_HOME);
                if (!MoHenApplication.moHenSelf.getFunctionCloseHuaweiMenu()) {
                    BroadcastUtil.sendBroadcast(this.mContext, Configure.BroadcastKey.LING_CHUANG_ACTION_DISABLE_RECENT);
                }
                BroadcastUtil.sendBroadcast(this.mContext, Configure.BroadcastKey.LING_CHUANG_ACTION_DISABLE_BACK);
                return;
            }
            HangUtils.hideHome(this.mContext, PdfBoolean.TRUE);
            HangUtils.hideBack(this.mContext, PdfBoolean.TRUE);
            HangUtils.hideMenu(this.mContext, PdfBoolean.TRUE);
            return;
        }
        if (DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30) {
            if (MoHenApplication.moHenSelf.isControlLing()) {
                if (!MoHenApplication.moHenSelf.getFunctionCloseHuaweiMenu()) {
                    BroadcastUtil.sendBroadcast(this.mContext, Configure.BroadcastKey.LING_CHUANG_ACTION_DISABLE_RECENT);
                }
                BroadcastUtil.sendBroadcast(this.mContext, Configure.BroadcastKey.LING_CHUANG_ACTION_DISABLE_BACK);
                return;
            }
            return;
        }
        if (DevicesModel.getDeviceStyle() == 42) {
            Log.d("johnson", "csdkManager lock is " + this.csdkManager);
            CSDKManager cSDKManager = this.csdkManager;
            if (cSDKManager != null) {
                cSDKManager.hideHomeSoftKey(true);
            }
        }
    }

    private void addViewToScreen(Context context) {
        View lockView = getLockView();
        this.lockView = lockView;
        MoHenApplication.addViewToScreen(lockView);
    }

    private void removeFromScreen(Context context) {
        MoHenApplication.removeViewFromScreen(this.lockView);
        this.lockView = null;
    }

    private View getLockView() {
        if (this.lockView == null) {
            View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.lock, (ViewGroup) null);
            this.lockView = viewInflate;
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.ivLockIcon);
            if (ProtectedEyesUtils.getUIMode() == 0) {
                imageView.setImageResource(R.drawable.lock);
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                imageView.setImageResource(R.drawable.lock_eyes);
            }
        }
        return this.lockView;
    }

    private void unLock() {
        UserInfo userInfo;
        removeFromScreen(this.mContext);
        StatusBarUtil.enableStatusBar(this.mContext);
        this.mContext.sendBroadcast(new Intent(Configure.BroadcastKey.END_TO_LOCK_SCREEN));
        DbManager dbManager = this.mManager;
        if (dbManager != null && (userInfo = this.userInfo) != null) {
            dbManager.updateUserLockStatus(this.mContext, userInfo.getUserKey(), 0);
        }
        checkSetHomeStatus(this.mContext);
        if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33) {
            if (MoHenApplication.moHenSelf.isControlLing()) {
                BroadcastUtil.sendBroadcast(this.mContext, Configure.BroadcastKey.LING_CHUANG_ACTION_ENABLE_HOME);
                if (!MoHenApplication.moHenSelf.getFunctionCloseHuaweiMenu()) {
                    BroadcastUtil.sendBroadcast(this.mContext, Configure.BroadcastKey.LING_CHUANG_ACTION_ENABLE_RECENT);
                }
                BroadcastUtil.sendBroadcast(this.mContext, Configure.BroadcastKey.LING_CHUANG_ACTION_ENABLE_BACK);
                return;
            }
            HangUtils.hideHome(this.mContext, PdfBoolean.FALSE);
            HangUtils.hideBack(this.mContext, PdfBoolean.FALSE);
            HangUtils.hideMenu(this.mContext, PdfBoolean.FALSE);
            return;
        }
        if (DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30) {
            if (MoHenApplication.moHenSelf.isControlLing()) {
                if (!MoHenApplication.moHenSelf.getFunctionCloseHuaweiMenu()) {
                    BroadcastUtil.sendBroadcast(this.mContext, Configure.BroadcastKey.LING_CHUANG_ACTION_ENABLE_RECENT);
                }
                BroadcastUtil.sendBroadcast(this.mContext, Configure.BroadcastKey.LING_CHUANG_ACTION_ENABLE_BACK);
                return;
            }
            return;
        }
        if (DevicesModel.getDeviceStyle() == 42) {
            Log.d("johnson", "csdkManager unlock is " + this.csdkManager);
            CSDKManager cSDKManager = this.csdkManager;
            if (cSDKManager != null) {
                cSDKManager.hideHomeSoftKey(false);
            }
        }
    }

    private void checkSetHomeStatus(Context context) {
        try {
            Cursor cursorQuery = context.getContentResolver().query(Uri.parse(User.userContent), null, null, null, null);
            if (cursorQuery.getCount() == 0) {
                if (!cursorQuery.isClosed()) {
                    cursorQuery.close();
                }
                MoHenApplication.moHenSelf.executeLogout();
                return;
            }
            cursorQuery.moveToFirst();
            int i = cursorQuery.getInt(cursorQuery.getColumnIndex("lock"));
            int i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("broadcast"));
            int i3 = cursorQuery.getInt(cursorQuery.getColumnIndex("black"));
            if (!cursorQuery.isClosed()) {
                cursorQuery.close();
            }
            if (!DevicesModel.isControlSystem()) {
                if (DevicesModel.isOldSystemBoard()) {
                    if (i == 1 && i2 == 1) {
                        Settings.System.putInt(context.getContentResolver(), "set_home", 1);
                        Settings.System.putInt(context.getContentResolver(), "set_recent", 2);
                        return;
                    } else {
                        Log.d("johnson", "lock command set_recent 0");
                        Settings.System.putInt(context.getContentResolver(), "set_home", 0);
                        return;
                    }
                }
                return;
            }
            if (i == 1) {
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(Configure.COMPONENT_NAME, Configure.COMPONENT_RECEIVER));
                intent.setAction("com.mohen.edu.setting.broadcast.HOME_MENU");
                intent.putExtra("isEnabled", false);
                context.sendBroadcast(intent);
                return;
            }
            if (i3 == 1) {
                Intent intent2 = new Intent();
                intent2.setComponent(new ComponentName(Configure.COMPONENT_NAME, Configure.COMPONENT_RECEIVER));
                intent2.setAction("com.mohen.edu.setting.broadcast.HOME_MENU");
                intent2.putExtra("isEnabled", false);
                context.sendBroadcast(intent2);
                return;
            }
            Intent intent3 = new Intent();
            intent3.setComponent(new ComponentName(Configure.COMPONENT_NAME, Configure.COMPONENT_RECEIVER));
            intent3.setAction("com.mohen.edu.setting.broadcast.HOME_MENU");
            intent3.putExtra("isEnabled", true);
            context.sendBroadcast(intent3);
        } catch (Exception unused) {
        }
    }
}
