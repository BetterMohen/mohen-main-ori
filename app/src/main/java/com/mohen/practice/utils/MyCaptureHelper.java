package com.mohen.practice.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.view.View;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes2.dex */
public class MyCaptureHelper {
    public static final int CAPTURE_CROP_RESULT = 108;
    public static final String CAPTURE_CROP_SAVE_PATH = "/sdcard/mohen/photo/capture_crop_temp";
    public static final String CAPTURE_SAVE_PATH = "/sdcard/mohen/photo/capture_temp";
    public static final int DRAW_PIC_RESULT = 109;
    public static final String FILE_CAP_SUFFIX = ".cap";
    public static final String FILE_COMBINE = "";
    public static final String FILE_CROP_SUFFIX = ".crop";
    public static final String FILE_INK_DATA = ".crop.ink";
    public static final String KEY_MD5 = "KEY_MD5";
    public static final String KEY_USER_ID = "KEY_USER_ID";
    public static final String PATH_METE = "/sdcard/mohen/practice/";
    private static MyCaptureHelper mInstance;
    private Context mContext;

    public interface WebViewBitmapCallback {
        void getWebViewBitmap(Bitmap bitmap);
    }

    public MyCaptureHelper(Context mContext) {
        this.mContext = mContext;
    }

    public static MyCaptureHelper getInstance(Context mContext) {
        if (mInstance == null) {
            mInstance = new MyCaptureHelper(mContext);
        }
        return mInstance;
    }

    public static Bitmap getViewBitmap(View v) {
        int width = v.getWidth();
        int height = v.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        v.layout(0, 0, width, height);
        v.draw(canvas);
        return bitmapCreateBitmap;
    }

    public void getWebViewBitmap(View view, final WebViewBitmapCallback mCallback) {
        final WebView webView = (WebView) view;
        webView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        webView.layout(0, 0, webView.getMeasuredWidth(), webView.getMeasuredHeight());
        webView.buildDrawingCache(true);
        webView.setDrawingCacheEnabled(true);
        webView.setVerticalScrollBarEnabled(false);
        webView.buildDrawingCache();
        new Handler().postDelayed(new Runnable() { // from class: com.mohen.practice.utils.MyCaptureHelper$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MyCaptureHelper.lambda$getWebViewBitmap$0(webView, mCallback);
            }
        }, 500L);
    }

    static /* synthetic */ void lambda$getWebViewBitmap$0(WebView webView, WebViewBitmapCallback webViewBitmapCallback) {
        Bitmap bitmapConvertViewToBitmap = convertViewToBitmap(webView, webView.getMeasuredWidth(), webView.getMeasuredHeight());
        Canvas canvas = new Canvas(bitmapConvertViewToBitmap);
        canvas.drawBitmap(bitmapConvertViewToBitmap, 0.0f, webView.getMeasuredHeight(), new Paint());
        webView.draw(canvas);
        if (webViewBitmapCallback != null) {
            try {
                webViewBitmapCallback.getWebViewBitmap(bitmapConvertViewToBitmap);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private static Bitmap convertViewToBitmap(View view, int bitmapWidth, int bitmapHeight) {
        Bitmap bitmapCreateBitmap = null;
        try {
            bitmapCreateBitmap = Bitmap.createBitmap(bitmapWidth, bitmapHeight, Bitmap.Config.ARGB_4444);
            view.draw(new Canvas(bitmapCreateBitmap));
            return bitmapCreateBitmap;
        } catch (OutOfMemoryError unused) {
            System.gc();
            return bitmapCreateBitmap;
        }
    }

    public static String getCaptureFilePath(String md5) {
        return "/sdcard/mohen/practice/" + md5 + FILE_CAP_SUFFIX;
    }

    public static String getCaptureCropFilePath(String md5) {
        return "/sdcard/mohen/practice/" + md5 + FILE_CROP_SUFFIX;
    }

    public static String getInkFilePath(String md5) {
        return "/sdcard/mohen/practice/" + md5 + FILE_INK_DATA;
    }

    public static String getCombineFilePath(String md5) {
        return "/sdcard/mohen/practice/" + md5 + "";
    }
}
