package com.mohen.practice.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import org.opencv.android.BaseLoaderCallback;
import org.opencv.android.InstallCallbackInterface;
import org.opencv.android.OpenCVLoader;
import org.opencv.android.Utils;
import org.opencv.core.Mat;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: loaded from: classes2.dex */
public class OpencvTwoValueUtils {
    private TwoValueCallback mCallback;

    public interface TwoValueCallback {
        void achieve(Bitmap result);
    }

    public void setCallback(TwoValueCallback mCallback) {
        this.mCallback = mCallback;
    }

    public void twoValue(Context mContext, final Bitmap source) {
        BaseLoaderCallback baseLoaderCallback = new BaseLoaderCallback(mContext) { // from class: com.mohen.practice.utils.OpencvTwoValueUtils.1
            @Override // org.opencv.android.BaseLoaderCallback, org.opencv.android.LoaderCallbackInterface
            public void onPackageInstall(int operation, InstallCallbackInterface callback) {
            }

            @Override // org.opencv.android.BaseLoaderCallback, org.opencv.android.LoaderCallbackInterface
            public void onManagerConnected(int status) {
                if (status == 0) {
                    Log.e("johnson", "OpenCV loaded successfully");
                    OpencvTwoValueUtils.this.setPicTwoValue(source);
                } else {
                    super.onManagerConnected(status);
                }
            }
        };
        if (!OpenCVLoader.initDebug()) {
            Log.e("johnson", "Internal OpenCV library not found. Using OpenCV Manager for initialization");
            OpenCVLoader.initAsync("3.1.0", mContext, baseLoaderCallback);
        } else {
            Log.e("johnson", "OpenCV library found inside package. Using it!");
            baseLoaderCallback.onManagerConnected(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPicTwoValue(Bitmap source) {
        Mat mat = new Mat();
        Utils.bitmapToMat(source, mat);
        Mat mat2 = new Mat();
        Imgproc.cvtColor(mat, mat2, 6);
        Mat mat3 = new Mat();
        Imgproc.threshold(mat2, mat3, 0.0d, 255.0d, 8);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(source.getWidth(), source.getHeight(), Bitmap.Config.ARGB_8888);
        Utils.matToBitmap(mat3, bitmapCreateBitmap);
        TwoValueCallback twoValueCallback = this.mCallback;
        if (twoValueCallback != null) {
            twoValueCallback.achieve(bitmapCreateBitmap);
        }
    }
}
