package com.mohen.practice.common;

import android.content.Context;
import android.os.Build;
import android.view.WindowManager;
import com.mohen.practice.activity.PracticeMainActivity;
import org.opencv.features2d.FeatureDetector;

/* JADX INFO: loaded from: classes2.dex */
public class ObjectiveAnswerAuth {
    private static Context mContext;
    public static WindowManager mWindowManager;
    public static WindowManager.LayoutParams params;

    private static void initInputView(Context mContext2, PracticeMainActivity mInstance) {
    }

    public static void init(Context context, PracticeMainActivity mInstance) {
        mContext = context;
        initWindowManager(context);
        initParams(context);
        initInputView(context, mInstance);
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
}
