package com.mohen.edu.main.phone;

import android.app.Activity;
import android.os.Build;
import android.util.Log;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes.dex */
public class PermissionUtils {
    public static final int PERMISSION_APPLY = 0;
    private static PermissionUtils mUtils;
    private PermissionCallback mCallback;

    public interface PermissionCallback {
        void permissionFail();

        void permissionSuccess();
    }

    public static PermissionUtils getInstance() {
        if (mUtils == null) {
            mUtils = new PermissionUtils();
        }
        return mUtils;
    }

    public void setPermissionCallback(PermissionCallback permissionCallback) {
        this.mCallback = permissionCallback;
    }

    public void applyPermission(Activity activity) {
        if (Build.VERSION.SDK_INT >= 23) {
            if (ContextCompat.checkSelfPermission(activity, "android.permission.CALL_PHONE") != 0 || ContextCompat.checkSelfPermission(activity, "android.permission.READ_PHONE_STATE") != 0 || ContextCompat.checkSelfPermission(activity, "android.permission.READ_CONTACTS") != 0 || ContextCompat.checkSelfPermission(activity, "android.permission.WRITE_CONTACTS") != 0 || ContextCompat.checkSelfPermission(activity, "android.permission.READ_CALL_LOG") != 0 || ContextCompat.checkSelfPermission(activity, "android.permission.WRITE_CALL_LOG") != 0 || ContextCompat.checkSelfPermission(activity, "android.permission.PROCESS_OUTGOING_CALLS") != 0 || ContextCompat.checkSelfPermission(activity, "android.permission.GET_ACCOUNTS") != 0) {
                ActivityCompat.requestPermissions(activity, new String[]{"android.permission.CALL_PHONE", "android.permission.READ_PHONE_STATE", "android.permission.READ_CONTACTS", "android.permission.WRITE_CONTACTS", "android.permission.READ_CALL_LOG", "android.permission.WRITE_CALL_LOG", "android.permission.PROCESS_OUTGOING_CALLS", "android.permission.GET_ACCOUNTS", "android.permission.CALL_PHONE"}, 0);
                return;
            }
            PermissionCallback permissionCallback = this.mCallback;
            if (permissionCallback != null) {
                permissionCallback.permissionSuccess();
            }
        }
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i == 0) {
            for (String str : strArr) {
                Log.d("johnson", "permission is " + str);
            }
            boolean z = true;
            for (int i2 = 0; i2 < iArr.length; i2++) {
                Log.d("johnson", "grantResult is " + iArr[i2]);
                if (iArr[i2] != 0) {
                    z = false;
                }
            }
            if (z) {
                PermissionCallback permissionCallback = this.mCallback;
                if (permissionCallback != null) {
                    permissionCallback.permissionSuccess();
                    return;
                }
                return;
            }
            PermissionCallback permissionCallback2 = this.mCallback;
            if (permissionCallback2 != null) {
                permissionCallback2.permissionFail();
            }
        }
    }
}
