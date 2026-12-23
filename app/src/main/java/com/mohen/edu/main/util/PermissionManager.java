package com.mohen.edu.main.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;

/* JADX INFO: loaded from: classes2.dex */
public class PermissionManager {
    public static final int PERMISSION_INIT = 10001;
    public static final int PERMISSION_TAKE_PICTURE = 10002;

    public interface PermissionManagerCallback {
        void goOnDirect();
    }

    public static void checkPermission(Activity activity, PermissionManagerCallback permissionManagerCallback) {
        if (Build.VERSION.SDK_INT < 23) {
            if (permissionManagerCallback != null) {
                permissionManagerCallback.goOnDirect();
                return;
            }
            return;
        }
        Log.d("johnson", "will check permission");
        Log.d("johnson", "storage permission is " + ContextCompat.checkSelfPermission(activity, "android.permission.WRITE_EXTERNAL_STORAGE"));
        if (ContextCompat.checkSelfPermission(activity, "android.permission.WRITE_EXTERNAL_STORAGE") != 0 || ContextCompat.checkSelfPermission(activity, "android.permission.READ_EXTERNAL_STORAGE") != 0 || ContextCompat.checkSelfPermission(activity, "android.permission.CAMERA") != 0 || ContextCompat.checkSelfPermission(activity, "android.permission.RECORD_AUDIO") != 0) {
            Log.d("johnson", "application need permission");
            ActivityCompat.requestPermissions(activity, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.CAMERA", "android.permission.RECORD_AUDIO"}, 10001);
        } else if (permissionManagerCallback != null) {
            permissionManagerCallback.goOnDirect();
        }
    }

    public static void checkPhotoPermission(Activity activity, PermissionManagerCallback permissionManagerCallback) {
        if (Build.VERSION.SDK_INT < 23) {
            if (permissionManagerCallback != null) {
                permissionManagerCallback.goOnDirect();
            }
        } else if (ContextCompat.checkSelfPermission(activity, "android.permission.WRITE_EXTERNAL_STORAGE") != 0 || ContextCompat.checkSelfPermission(activity, "android.permission.READ_EXTERNAL_STORAGE") != 0 || ContextCompat.checkSelfPermission(activity, "android.permission.CAMERA") != 0) {
            ActivityCompat.requestPermissions(activity, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.CAMERA"}, 10002);
        } else if (permissionManagerCallback != null) {
            permissionManagerCallback.goOnDirect();
        }
    }

    public static Intent getServiceIntent(Context context) {
        if (Build.VERSION.SDK_INT >= 21) {
            Intent intent = new Intent();
            intent.setAction(MoHenApplication.SERVICE_ACTION);
            return new Intent(Configure.createExplicitFromImplicitIntent(context, intent));
        }
        return new Intent(MoHenApplication.SERVICE_ACTION);
    }

    public static void startServiceByVersion(Context context, Class cls) {
        Log.d("johnson", "~~~~~~~~~~~~~~~startServiceByVersion " + cls.toString());
        if (Build.VERSION.SDK_INT >= 26) {
            context.startForegroundService(new Intent(context, (Class<?>) cls));
        } else {
            context.startService(new Intent(context, (Class<?>) cls));
        }
    }
}
