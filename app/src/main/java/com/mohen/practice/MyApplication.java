package com.mohen.practice;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.Toast;
import com.mohen.practice.utils.ToolsUtil;
import java.text.DecimalFormat;
import java.util.List;
import java.util.Vector;
import org.opencv.features2d.FeatureDetector;

/* JADX INFO: loaded from: classes2.dex */
public class MyApplication extends Application {
    public static final int OBJECTIVE_HEIGHT = 24;
    public static final int OBJECTIVE_WIDTH = 60;
    public static final int PDF_WIDTH = 1046;
    public static final int TYPE_YUANCHENGKETANG = 1;
    public static final int TYPE_ZHIHUIKETANG = 0;
    private static String baseUrl = null;
    private static String cdnUrlHeader = "http://cdn.mo-hen.com/mhcdn/";
    private static String debugUrl = null;
    private static int deviceStyle = 0;
    private static String domin = null;
    private static int from = 0;
    private static int height = 0;
    private static boolean hideCorrect = false;
    private static boolean isHang = false;
    private static boolean isOld = false;
    public static Context mContext = null;
    private static WindowManager.LayoutParams mLayoutParams = null;
    private static WindowManager mWindowManager = null;
    private static float practiceScale = 0.0f;
    private static String practiceTitle = "墨痕练习册";
    private static float scale = 0.0f;
    private static String schoolName = null;
    public static MyApplication self = null;
    private static int uiMode = 0;
    private static String urlHeader = "http://ti.mo-hen.com/mhChat/mpcmd.ashx";
    private static Context useContext = null;
    private static boolean useFingerWrite = false;
    private static String userId;
    private static String userKey;
    private static String userName;
    private static List<View> viewContainer;
    private static int width;

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        Log.d("johnson", "MohenPractice myapplication oncreate");
        mContext = getApplicationContext();
        self = this;
        if (Build.VERSION.SDK_INT >= 28) {
            ToolsUtil.closeAndroidPDialog();
        }
    }

    private static WindowManager getMyWindowManager(Context mContext2) {
        if (mWindowManager == null) {
            mWindowManager = (WindowManager) mContext2.getSystemService("window");
            if (viewContainer == null) {
                viewContainer = new Vector();
            }
        }
        return mWindowManager;
    }

    public static void addViewToScreen(View view, Context mContext2) {
        List<View> list = viewContainer;
        if (list == null || !list.contains(view)) {
            WindowManager.LayoutParams windowParams = getWindowParams(mContext2);
            if (getWindowScreenSize(mContext2)[0] > getWindowScreenSize(mContext2)[1]) {
                windowParams.width = getWindowScreenSize(mContext2)[0];
                windowParams.height = getWindowScreenSize(mContext2)[1];
            } else {
                windowParams.width = getWindowScreenSize(mContext2)[1];
                windowParams.height = getWindowScreenSize(mContext2)[0];
            }
            windowParams.screenOrientation = 0;
            getMyWindowManager(mContext2).addView(view, windowParams);
            Log.d("johnson", "will add view");
            viewContainer.add(view);
        }
    }

    public static void removeViewFromScreen(View view) {
        if (view == null || !viewContainer.contains(view)) {
            return;
        }
        viewContainer.remove(view);
        getMyWindowManager(mContext).removeView(view);
    }

    private static WindowManager.LayoutParams getWindowParams(Context mContext2) {
        int[] windowScreenSize = getWindowScreenSize(mContext2);
        if (mLayoutParams == null) {
            mLayoutParams = new WindowManager.LayoutParams();
            if (Build.VERSION.SDK_INT >= 26) {
                mLayoutParams.type = 2038;
            } else {
                mLayoutParams.type = FeatureDetector.PYRAMID_STAR;
            }
            mLayoutParams.gravity = 17;
            mLayoutParams.systemUiVisibility = 1;
            mLayoutParams.format = 1;
            mLayoutParams.flags = 32;
            mLayoutParams.width = windowScreenSize[0];
            mLayoutParams.height = windowScreenSize[1];
        }
        return mLayoutParams;
    }

    public static int[] getWindowScreenSize(Context mContext2) {
        WindowManager windowManager = (WindowManager) mContext2.getSystemService("window");
        return new int[]{windowManager.getDefaultDisplay().getWidth(), windowManager.getDefaultDisplay().getHeight()};
    }

    public void showToastLong(String message) {
        Toast.makeText(getUseContext(), message, 1).show();
    }

    public static int getCorrectSize() {
        return getDeviceStyle() == 22 ? 36 : 24;
    }

    public static int getSubjctiveSize() {
        return getDeviceStyle() == 22 ? 36 : 24;
    }

    private void initScale() {
        int navigationBarHeight;
        int navigationBarHeight2;
        DisplayMetrics displayMetrics = getApplicationContext().getResources().getDisplayMetrics();
        width = displayMetrics.widthPixels;
        height = displayMetrics.heightPixels;
        Log.d("johnson", "devices width = " + width + ", height = " + height);
        DecimalFormat decimalFormat = new DecimalFormat("0.0000");
        if (width >= height) {
            if (ToolsUtil.checkDeviceHasNavigationBar(this)) {
                navigationBarHeight2 = width - ToolsUtil.getNavigationBarHeight(this);
            } else {
                navigationBarHeight2 = width;
            }
            scale = Float.parseFloat(decimalFormat.format(navigationBarHeight2 / 1046.0f));
        } else {
            if (ToolsUtil.checkDeviceHasNavigationBar(this)) {
                navigationBarHeight = height - ToolsUtil.getNavigationBarHeight(this);
            } else {
                navigationBarHeight = height;
            }
            scale = Float.parseFloat(decimalFormat.format(((int) (navigationBarHeight - (getUseContext().getResources().getDimension(R.dimen.composition_left_bar_width) * 2.0f))) / 1046.0f));
        }
        Log.d("johnson", "count scale is " + scale);
    }

    public static void setPracticeScale(int maxWidth) {
        DisplayMetrics displayMetrics = getUseContext().getResources().getDisplayMetrics();
        width = displayMetrics.widthPixels;
        height = displayMetrics.heightPixels;
        DecimalFormat decimalFormat = new DecimalFormat("0.0000");
        int i = width;
        int i2 = height;
        if (i > i2) {
            practiceScale = Float.parseFloat(decimalFormat.format(((int) (i - getUseContext().getResources().getDimension(R.dimen.composition_left_bar_width))) / maxWidth));
        } else {
            practiceScale = Float.parseFloat(decimalFormat.format(((int) (i2 - getUseContext().getResources().getDimension(R.dimen.composition_left_bar_width))) / maxWidth));
        }
    }

    public static float getPracticeScale() {
        return practiceScale;
    }

    public static int getScreenWidth(Context mContext2) {
        Display defaultDisplay = ((WindowManager) mContext2.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        return i;
    }

    public static int getScreenHeight(Context mContext2) {
        Display defaultDisplay = ((WindowManager) mContext2.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        return displayMetrics.heightPixels;
    }

    public static int getWidth() {
        return width;
    }

    public static int getHeight() {
        return height;
    }

    public static int getFrom() {
        return from;
    }

    public static void setFrom(int from2) {
        from = from2;
    }

    public static String getDebugUrl() {
        return debugUrl;
    }

    public static void setDebugUrl(String debugUrl2) {
        debugUrl = debugUrl2;
    }

    public static String getBaseUrl() {
        return baseUrl;
    }

    public static void setBaseUrl(String baseUrl2) {
        baseUrl = baseUrl2;
    }

    public static String getDomin() {
        return domin;
    }

    public static void setDomin(String domin2) {
        domin = domin2;
    }

    public static String getUserKey() {
        return userKey;
    }

    public static void setUserKey(String userKey2) {
        userKey = userKey2;
    }

    public static String getUserId() {
        return userId;
    }

    public static void setUserId(String userId2) {
        userId = userId2;
    }

    public static String getUrlHeader() {
        return urlHeader;
    }

    public static void setUrlHeader(String urlHeader2) {
        urlHeader = urlHeader2;
    }

    public static String getCdnUrlHeader() {
        return cdnUrlHeader;
    }

    public static void setCdnUrlHeader(String cdnUrlHeader2) {
        cdnUrlHeader = cdnUrlHeader2;
    }

    public static String getPracticeTitle() {
        return practiceTitle;
    }

    public static void setPracticeTitle(String practiceTitle2) {
        practiceTitle = practiceTitle2;
    }

    public static String getSchoolName() {
        return schoolName;
    }

    public static void setSchoolName(String schoolName2) {
        schoolName = schoolName2;
    }

    public static String getUserName() {
        return userName;
    }

    public static void setUserName(String userName2) {
        userName = userName2;
    }

    public static boolean isUseFingerWrite() {
        return useFingerWrite;
    }

    public static void setUseFingerWrite(boolean useFingerWrite2) {
        useFingerWrite = useFingerWrite2;
    }

    public static boolean isIsOld() {
        return isOld;
    }

    public static void setIsOld(boolean isOld2) {
        isOld = isOld2;
    }

    public static boolean isIsHang() {
        return isHang;
    }

    public static void setIsHang(boolean isHang2) {
        isHang = isHang2;
    }

    public static Context getUseContext() {
        return useContext;
    }

    public static void setUseContext(Context useContext2) {
        useContext = useContext2;
    }

    public static int getUiMode() {
        return uiMode;
    }

    public static void setUiMode(int uiMode2) {
        uiMode = uiMode2;
    }

    public static int getDeviceStyle() {
        return deviceStyle;
    }

    public static void setDeviceStyle(int deviceStyle2) {
        deviceStyle = deviceStyle2;
        if (deviceStyle2 == 18 || deviceStyle2 == 16 || deviceStyle2 == 17 || deviceStyle2 == 19 || deviceStyle2 == 20 || deviceStyle2 == 21 || deviceStyle2 == 22 || deviceStyle2 == 24 || deviceStyle2 == 26 || deviceStyle2 == 27 || deviceStyle2 == 29 || deviceStyle2 == 30 || deviceStyle2 == 39) {
            setUseFingerWrite(true);
        } else {
            setUseFingerWrite(false);
        }
    }

    public static boolean isHideCorrect() {
        return hideCorrect;
    }

    public static void setHideCorrect(boolean hideCorrect2) {
        hideCorrect = hideCorrect2;
    }
}
