package com.mohen.practice.utils;

import android.app.Activity;
import android.os.Build;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes2.dex */
public class PracticePermissionManager {
    public static final int PERMISSION_BEGIN_RECORD = 10002;
    public static final int PERMISSION_GET_PHOTO = 10001;

    public interface PermissionManagerCallback {
        void goOnDirect();
    }

    public static void checkPhotoPermission(Activity activity, PermissionManagerCallback mCallback) {
        if (Build.VERSION.SDK_INT >= 23) {
            if (ContextCompat.checkSelfPermission(activity, "android.permission.WRITE_EXTERNAL_STORAGE") != 0 || ContextCompat.checkSelfPermission(activity, "android.permission.READ_EXTERNAL_STORAGE") != 0 || ContextCompat.checkSelfPermission(activity, "android.permission.CAMERA") != 0) {
                ActivityCompat.requestPermissions(activity, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.CAMERA"}, 10001);
                return;
            } else {
                mCallback.goOnDirect();
                return;
            }
        }
        mCallback.goOnDirect();
    }

    public static void checkRecordPermission(Activity activity, PermissionManagerCallback mCallback) {
        if (Build.VERSION.SDK_INT >= 23) {
            if (ContextCompat.checkSelfPermission(activity, "android.permission.RECORD_AUDIO") != 0 || ContextCompat.checkSelfPermission(activity, "android.permission.WRITE_EXTERNAL_STORAGE") != 0 || ContextCompat.checkSelfPermission(activity, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
                ActivityCompat.requestPermissions(activity, new String[]{"android.permission.RECORD_AUDIO", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}, 10002);
                return;
            } else {
                mCallback.goOnDirect();
                return;
            }
        }
        mCallback.goOnDirect();
    }
}
