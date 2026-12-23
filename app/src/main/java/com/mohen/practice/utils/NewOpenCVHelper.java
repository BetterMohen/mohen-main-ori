package com.mohen.practice.utils;

import android.content.Context;
import android.util.Log;
import org.opencv.android.BaseLoaderCallback;
import org.opencv.android.InstallCallbackInterface;
import org.opencv.android.OpenCVLoader;

/* JADX INFO: loaded from: classes2.dex */
public class NewOpenCVHelper {
    private void analysePic() {
    }

    public void deal(Context mContext, final String file) {
        BaseLoaderCallback baseLoaderCallback = new BaseLoaderCallback(mContext) { // from class: com.mohen.practice.utils.NewOpenCVHelper.1
            @Override // org.opencv.android.BaseLoaderCallback, org.opencv.android.LoaderCallbackInterface
            public void onPackageInstall(int operation, InstallCallbackInterface callback) {
            }

            @Override // org.opencv.android.BaseLoaderCallback, org.opencv.android.LoaderCallbackInterface
            public void onManagerConnected(int status) {
                if (status == 0) {
                    Log.e("johnson", "OpenCV loaded successfully");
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
}
