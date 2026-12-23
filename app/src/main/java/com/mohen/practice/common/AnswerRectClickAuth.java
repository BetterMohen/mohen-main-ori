package com.mohen.practice.common;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.util.Log;
import android.view.WindowManager;
import com.mohen.ink.InkView;
import com.mohen.practice.activity.PracticeMainActivity;
import com.mohen.practice.cfg.Constant;
import com.mohen.practice.utils.MD5Utils;
import com.mohen.practice.view.AnswerRectExpandInputView;
import org.opencv.features2d.FeatureDetector;

/* JADX INFO: loaded from: classes2.dex */
public class AnswerRectClickAuth {
    private static boolean allowMakeThrumb = true;
    private static Context mContext = null;
    public static AnswerRectExpandInputView mInputView = null;
    public static WindowManager mWindowManager = null;
    private static boolean openStatus = false;
    public static WindowManager.LayoutParams params;
    private static InkView tempSurface;

    public static void init(Context context, PracticeMainActivity mInstance) {
        mContext = context;
        initWindowManager(context);
        initParams(context);
        initInputView(context, mInstance);
        setOpenStatus(false);
    }

    public static void addOrUpdate() {
        if (Build.VERSION.SDK_INT >= 23) {
            if (!Settings.canDrawOverlays(mContext)) {
                Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
                intent.setData(Uri.parse("package:" + mContext.getPackageName()));
                Context context = mContext;
                if (context instanceof Activity) {
                    ((Activity) context).startActivityForResult(intent, Constant.REQ_ALLPY_OVERLAY_PERMISSION);
                    return;
                }
                return;
            }
            if (isOpenStatus()) {
                mWindowManager.updateViewLayout(mInputView, params);
                return;
            }
            mWindowManager.addView(mInputView, params);
            Log.d("johnson", "addOrUpdate width = " + params.width + ", height = " + params.height);
            setOpenStatus(true);
            return;
        }
        if (isOpenStatus()) {
            Log.d("johnson", "window update width = " + params.width + ", height = " + params.height);
            mWindowManager.updateViewLayout(mInputView, params);
        } else {
            mWindowManager.addView(mInputView, params);
            setOpenStatus(true);
        }
    }

    public static void remove() {
        if (isOpenStatus()) {
            mWindowManager.removeView(mInputView);
            setOpenStatus(false);
        }
    }

    public static void release() {
        mWindowManager = null;
        params = null;
        mInputView = null;
        setOpenStatus(false);
    }

    private static void initWindowManager(Context mContext2) {
        if (mWindowManager == null) {
            mWindowManager = (WindowManager) mContext2.getSystemService("window");
        }
    }

    private static void initParams(Context mContext2) {
        if (params == null) {
            params = new WindowManager.LayoutParams();
            if (Build.VERSION.SDK_INT >= 26) {
                params.type = 2038;
            } else {
                params.type = FeatureDetector.PYRAMID_STAR;
            }
            params.flags = 40;
            params.format = -3;
            params.width = 0;
            params.height = 0;
            params.alpha = 1.0f;
            params.gravity = 17;
            params.token = ((PracticeMainActivity) mContext2).getWindow().getDecorView().getWindowToken();
            params.x = 0;
            params.y = 0;
        }
    }

    private static void initInputView(Context mContext2, PracticeMainActivity mInstance) {
        if (mInputView == null) {
            mInputView = new AnswerRectExpandInputView(mContext2);
        }
    }

    public static boolean isOpenStatus() {
        return openStatus;
    }

    public static void setOpenStatus(boolean openStatus2) {
        openStatus = openStatus2;
    }

    public static InkView getTempSurface() {
        return tempSurface;
    }

    public static void setTempSurface(InkView mSurface) {
        tempSurface = mSurface;
    }

    public static boolean isAllowMakeThrumb() {
        return allowMakeThrumb;
    }

    public static void setAllowMakeThrumb(boolean allowMakeThrumb2) {
        allowMakeThrumb = allowMakeThrumb2;
    }

    public static String getSign(int i, int j) {
        return MD5Utils.stringToMD5(i + "@" + j);
    }
}
