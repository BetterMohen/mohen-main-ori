package com.mohen.edu.main.command;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.provider.Settings;
import android.util.Log;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.User;
import com.mohen.edu.main.response.UserInfo;

/* JADX INFO: loaded from: classes.dex */
public class RemoteDesktopCommand extends StateCommand {
    private int commandInd = 2;
    private DbManager mManager;
    private UserInfo userInfo;

    @Override // com.mohen.edu.main.command.MoHenCommand
    protected int getCommandInd() {
        return this.commandInd;
    }

    private void initManager(Context context) {
        this.mManager = DbManager.getInstance(context);
    }

    @Override // com.mohen.edu.main.command.MoHenCommand, com.mohen.edu.main.command.MoHenCommandInterface
    public boolean open(Context context) {
        UserInfo myInfo = ((BaseActivity) context).getMyInfo();
        this.userInfo = myInfo;
        if (myInfo == null) {
            MoHenApplication.moHenSelf.executeLogout();
        } else {
            initManager(context);
            this.mManager.updateUserBroadcastStatus(context, this.userInfo.getUserKey(), 1);
            checkSetHomeStatus(context);
            MoHenApplication.moHenSelf.openUserBroadcastFunction();
        }
        return true;
    }

    @Override // com.mohen.edu.main.command.MoHenCommand, com.mohen.edu.main.command.MoHenCommandInterface
    public boolean close(Context context) {
        initManager(context);
        UserInfo userInfo = this.userInfo;
        if (userInfo != null) {
            this.mManager.updateUserBroadcastStatus(context, userInfo.getUserKey(), 0);
        }
        checkSetHomeStatus(context);
        context.sendBroadcast(new Intent("com.mohen.broadcast.CLOSE"));
        return true;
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
                        Log.d("johnson", "RemoteDesktop set_recent 0");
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
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
