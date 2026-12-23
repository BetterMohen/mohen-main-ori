package com.mohen.edu.main.control;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import android.util.Log;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.util.BroadcastUtil;

/* JADX INFO: loaded from: classes.dex */
public class PhysicalKeySettings {
    public static void enableHome(Context context) {
        if (DevicesModel.isOldSystemBoard()) {
            Settings.System.putInt(context.getContentResolver(), "set_home", 0);
            return;
        }
        if (DevicesModel.isOurControlSystem()) {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(Configure.COMPONENT_NAME, Configure.COMPONENT_RECEIVER));
            intent.setAction("com.mohen.edu.setting.broadcast.HOME_MENU");
            intent.putExtra("isEnabled", true);
            context.sendBroadcast(intent);
            return;
        }
        if (DevicesModel.isLingChuangControlSystem() && MoHenApplication.moHenSelf.isControlLing()) {
            BroadcastUtil.sendBroadcast(context, Configure.BroadcastKey.LING_CHUANG_ACTION_ENABLE_HOME);
        }
    }

    public static void disableHome(Context context) {
        if (DevicesModel.isOldSystemBoard()) {
            Settings.System.putInt(context.getContentResolver(), "set_home", 2);
            return;
        }
        if (DevicesModel.isOurControlSystem()) {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(Configure.COMPONENT_NAME, Configure.COMPONENT_RECEIVER));
            intent.setAction("com.mohen.edu.setting.broadcast.HOME_MENU");
            intent.putExtra("isEnabled", false);
            context.sendBroadcast(intent);
            return;
        }
        if (DevicesModel.isLingChuangControlSystem() && MoHenApplication.moHenSelf.isControlLing()) {
            BroadcastUtil.sendBroadcast(context, Configure.BroadcastKey.LING_CHUANG_ACTION_DISABLE_HOME);
        }
    }

    public static void enableRecent(Context context) {
        if (DevicesModel.isOldSystemBoard()) {
            Log.d("johnson", "Physical set_recent 0");
            return;
        }
        if (DevicesModel.isOurControlSystem()) {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(Configure.COMPONENT_NAME, Configure.COMPONENT_RECEIVER));
            intent.setAction("ccom.mohen.edu.setting.broadcast.BOTTOM_MENU");
            intent.putExtra("isEnabled", true);
            context.sendBroadcast(intent);
            return;
        }
        if (DevicesModel.isLingChuangControlSystem()) {
            Log.d("johnson", "will enable huawei recent " + Log.getStackTraceString(new Throwable()));
            if (!MoHenApplication.moHenSelf.isControlLing() || MoHenApplication.moHenSelf.getFunctionCloseHuaweiMenu()) {
                return;
            }
            BroadcastUtil.sendBroadcast(context, Configure.BroadcastKey.LING_CHUANG_ACTION_ENABLE_RECENT);
        }
    }

    public static void disableRecent(Context context) {
        if (DevicesModel.isOldSystemBoard()) {
            Settings.System.putInt(context.getContentResolver(), "set_recent", 2);
            return;
        }
        if (DevicesModel.isOurControlSystem()) {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(Configure.COMPONENT_NAME, Configure.COMPONENT_RECEIVER));
            intent.setAction("ccom.mohen.edu.setting.broadcast.BOTTOM_MENU");
            intent.putExtra("isEnabled", false);
            context.sendBroadcast(intent);
            return;
        }
        if (DevicesModel.isLingChuangControlSystem() && MoHenApplication.moHenSelf.isControlLing() && !MoHenApplication.moHenSelf.getFunctionCloseHuaweiMenu()) {
            BroadcastUtil.sendBroadcast(context, Configure.BroadcastKey.LING_CHUANG_ACTION_DISABLE_RECENT);
        }
    }

    public static void enableBack(Context context) {
        if (DevicesModel.isOldSystemBoard()) {
            Settings.System.putInt(context.getContentResolver(), "set_back", 0);
            return;
        }
        if (DevicesModel.isOurControlSystem()) {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(Configure.COMPONENT_NAME, Configure.COMPONENT_RECEIVER));
            intent.setAction("com.mohen.edu.setting.broadcast.BACK_MENU");
            intent.putExtra("isEnabled", true);
            context.sendBroadcast(intent);
            return;
        }
        if (DevicesModel.isLingChuangControlSystem() && MoHenApplication.moHenSelf.isControlLing()) {
            BroadcastUtil.sendBroadcast(context, Configure.BroadcastKey.LING_CHUANG_ACTION_ENABLE_BACK);
        }
    }

    public static void disableBack(Context context) {
        if (DevicesModel.isOldSystemBoard()) {
            Settings.System.putInt(context.getContentResolver(), "set_back", 2);
            return;
        }
        if (DevicesModel.isOurControlSystem()) {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(Configure.COMPONENT_NAME, Configure.COMPONENT_RECEIVER));
            intent.setAction("com.mohen.edu.setting.broadcast.BACK_MENU");
            intent.putExtra("isEnabled", false);
            context.sendBroadcast(intent);
            return;
        }
        if (DevicesModel.isLingChuangControlSystem() && MoHenApplication.moHenSelf.isControlLing()) {
            BroadcastUtil.sendBroadcast(context, Configure.BroadcastKey.LING_CHUANG_ACTION_DISABLE_BACK);
        }
    }
}
