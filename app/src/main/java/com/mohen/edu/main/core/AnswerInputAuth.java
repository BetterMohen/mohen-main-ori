package com.mohen.edu.main.core;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.util.Log;
import android.view.WindowManager;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.view.WriteInputView;
import com.mohen.ink.InkView;
import com.mohen.practice.cfg.Constant;
import org.opencv.features2d.FeatureDetector;

/* JADX INFO: loaded from: classes.dex */
public class AnswerInputAuth {
    private static boolean allowMakeThrumb = true;
    private static Context mContext = null;
    public static WriteInputView mInputView = null;
    public static WindowManager mWindowManager = null;
    private static boolean openStatus = false;
    public static WindowManager.LayoutParams params;
    private static InkView tempSurface;

    public static void init(Context context) {
        mContext = context;
        initWindowManager(context);
        initParams(context);
        initInputView(context);
        setOpenStatus(false);
    }

    public static void addOrUpdate() {
        if (Build.VERSION.SDK_INT >= 23) {
            if (!Settings.canDrawOverlays(mContext)) {
                Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
                intent.setData(Uri.parse("package:" + mContext.getPackageName()));
                Context context = mContext;
                if (context instanceof BaseActivity) {
                    ((BaseActivity) context).startActivityForResult(intent, Constant.REQ_ALLPY_OVERLAY_PERMISSION);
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

    private static void initWindowManager(Context context) {
        if (mWindowManager == null) {
            mWindowManager = (WindowManager) context.getSystemService("window");
        }
    }

    private static void initParams(Context context) {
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
            params.token = ((BaseActivity) context).getWindow().getDecorView().getWindowToken();
            params.x = 0;
            params.y = 0;
            Log.d("johnson", "param is " + params);
        }
    }

    private static void initInputView(Context context) {
        if (mInputView == null) {
            mInputView = new WriteInputView(context);
        }
    }

    public static boolean isOpenStatus() {
        return openStatus;
    }

    public static void setOpenStatus(boolean z) {
        openStatus = z;
    }

    public static InkView getTempSurface() {
        return tempSurface;
    }

    public static void setTempSurface(InkView inkView) {
        tempSurface = inkView;
    }

    public static boolean isAllowMakeThrumb() {
        return allowMakeThrumb;
    }

    public static void setAllowMakeThrumb(boolean z) {
        allowMakeThrumb = z;
    }
}
