package com.google.zxing.camera;

import android.content.Context;
import android.graphics.Point;
import android.hardware.Camera;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: loaded from: classes.dex */
final class CameraConfigurationManager {
    private static final Pattern COMMA_PATTERN = Pattern.compile(LatexConstant.COMMA);
    private static final int DESIRED_SHARPNESS = 30;
    public static final int FIT_WIDTH = 2000;
    private static final String TAG = "CameraConfigurationManager";
    private static final int TEN_DESIRED_ZOOM = 27;
    private Point cameraResolution;
    private final Context context;
    private int previewFormat;
    private String previewFormatString;
    private Point screenResolution;

    public static int getDesiredSharpness() {
        return 30;
    }

    CameraConfigurationManager(Context context) {
        this.context = context;
    }

    void initFromCameraParameters(Camera camera) {
        Camera.Parameters parameters = camera.getParameters();
        this.previewFormat = parameters.getPreviewFormat();
        this.previewFormatString = parameters.get("preview-format");
        String str = TAG;
        Log.d(str, "Default preview format: " + this.previewFormat + '/' + this.previewFormatString);
        Display defaultDisplay = ((WindowManager) this.context.getSystemService("window")).getDefaultDisplay();
        this.screenResolution = new Point(defaultDisplay.getWidth(), defaultDisplay.getHeight());
        Log.d(str, "Screen resolution: " + this.screenResolution);
        Point point = new Point();
        point.x = this.screenResolution.x;
        point.y = this.screenResolution.y;
        if (this.screenResolution.x < this.screenResolution.y) {
            point.x = this.screenResolution.y;
            point.y = this.screenResolution.x;
        }
        this.cameraResolution = getCameraResolution(parameters, point);
        Log.d(str, "Camera resolution: " + this.screenResolution);
    }

    void setDesiredCameraParameters(Camera camera) {
        Camera.Parameters parameters = camera.getParameters();
        Log.d(TAG, "Setting preview size: " + this.cameraResolution);
        parameters.setPreviewSize(this.cameraResolution.x, this.cameraResolution.y);
        Point pointFindBestPictureSizeValue = findBestPictureSizeValue(parameters);
        Log.d("johnson", "will set picture size width is " + pointFindBestPictureSizeValue.x + ", height is " + pointFindBestPictureSizeValue.y);
        parameters.setPictureSize(pointFindBestPictureSizeValue.x, pointFindBestPictureSizeValue.y);
        setFlash(parameters);
        setZoom(parameters);
        camera.setDisplayOrientation(90);
        camera.setParameters(parameters);
    }

    Point getCameraResolution() {
        return this.cameraResolution;
    }

    Point getScreenResolution() {
        return this.screenResolution;
    }

    int getPreviewFormat() {
        return this.previewFormat;
    }

    String getPreviewFormatString() {
        return this.previewFormatString;
    }

    private static Point getCameraResolution(Camera.Parameters parameters, Point screenResolution) {
        String str = parameters.get("preview-size-values");
        if (str == null) {
            str = parameters.get("preview-size-value");
        }
        Point pointFindBestPreviewSizeValue = null;
        if (str != null) {
            Log.d(TAG, "preview-size-values parameter: " + str);
            pointFindBestPreviewSizeValue = findBestPreviewSizeValue(str, screenResolution);
        }
        return pointFindBestPreviewSizeValue == null ? new Point((screenResolution.x >> 3) << 3, (screenResolution.y >> 3) << 3) : pointFindBestPreviewSizeValue;
    }

    private static Point findBestPictureSizeValue(Camera.Parameters parameters) {
        Point point = new Point();
        List<Camera.Size> supportedPictureSizes = parameters.getSupportedPictureSizes();
        int i = 0;
        for (int i2 = 0; i2 < supportedPictureSizes.size(); i2++) {
            Log.d("johnson", "support width = " + supportedPictureSizes.get(i2).width + ", height = " + supportedPictureSizes.get(i2).height);
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < supportedPictureSizes.size(); i3++) {
            if (supportedPictureSizes.get(i3).width > 2000) {
                arrayList.add(supportedPictureSizes.get(i3));
            }
        }
        Log.d("johnson", "fitSizeLis size is " + arrayList.size());
        if (arrayList.size() == 0) {
            int i4 = 0;
            int i5 = 0;
            while (i < supportedPictureSizes.size()) {
                if (supportedPictureSizes.get(i).width > i5) {
                    i5 = supportedPictureSizes.get(i).width;
                    i4 = i;
                }
                i++;
            }
            point.set(supportedPictureSizes.get(i4).width, supportedPictureSizes.get(i4).height);
            Log.d("johnson", "choose width = " + point.x + ", height = " + point.y);
            return point;
        }
        int i6 = ((Camera.Size) arrayList.get(0)).width;
        int i7 = 0;
        while (i < arrayList.size()) {
            if (((Camera.Size) arrayList.get(i)).width < i6) {
                i6 = ((Camera.Size) arrayList.get(i)).width;
                i7 = i;
            }
            i++;
        }
        point.set(((Camera.Size) arrayList.get(i7)).width, ((Camera.Size) arrayList.get(i7)).height);
        Log.d("johnson", "else choose width = " + point.x + ", height = " + point.y);
        return point;
    }

    private static Point findBestPreviewSizeValue(CharSequence previewSizeValueString, Point screenResolution) {
        int i = Integer.MAX_VALUE;
        int i2 = 0;
        int i3 = 0;
        for (String str : COMMA_PATTERN.split(previewSizeValueString)) {
            String strTrim = str.trim();
            int iIndexOf = strTrim.indexOf(120);
            if (iIndexOf < 0) {
                Log.w(TAG, "Bad preview-size: " + strTrim);
            } else {
                try {
                    int i4 = Integer.parseInt(strTrim.substring(0, iIndexOf));
                    int i5 = Integer.parseInt(strTrim.substring(iIndexOf + 1));
                    int iAbs = Math.abs(i4 - screenResolution.x) + Math.abs(i5 - screenResolution.y);
                    if (iAbs == 0) {
                        i3 = i5;
                        i2 = i4;
                        break;
                    }
                    if (iAbs < i) {
                        i3 = i5;
                        i = iAbs;
                        i2 = i4;
                    }
                } catch (NumberFormatException unused) {
                    Log.w(TAG, "Bad preview-size: " + strTrim);
                }
            }
        }
        if (i2 <= 0 || i3 <= 0) {
            return null;
        }
        return new Point(i2, i3);
    }

    private static int findBestMotZoomValue(CharSequence stringValues, int tenDesiredZoom) {
        int i = 0;
        for (String str : COMMA_PATTERN.split(stringValues)) {
            try {
                double d = Double.parseDouble(str.trim());
                int i2 = (int) (10.0d * d);
                if (Math.abs(((double) tenDesiredZoom) - d) < Math.abs(tenDesiredZoom - i)) {
                    i = i2;
                }
            } catch (NumberFormatException unused) {
                return tenDesiredZoom;
            }
        }
        return i;
    }

    private void setFlash(Camera.Parameters parameters) {
        if (Build.MODEL.contains("Behold II") && CameraManager.SDK_INT == 3) {
            parameters.set("flash-value", 1);
        } else {
            parameters.set("flash-value", 2);
        }
        parameters.set("flash-mode", DebugKt.DEBUG_PROPERTY_VALUE_OFF);
    }

    private void setZoom(Camera.Parameters parameters) {
        String str = parameters.get("zoom-supported");
        if (str == null || Boolean.parseBoolean(str)) {
            int iFindBestMotZoomValue = 27;
            String str2 = parameters.get("max-zoom");
            if (str2 != null) {
                try {
                    int i = (int) (Double.parseDouble(str2) * 10.0d);
                    if (27 > i) {
                        iFindBestMotZoomValue = i;
                    }
                } catch (NumberFormatException unused) {
                    Log.w(TAG, "Bad max-zoom: " + str2);
                }
            }
            String str3 = parameters.get("taking-picture-zoom-max");
            if (str3 != null) {
                try {
                    int i2 = Integer.parseInt(str3);
                    if (iFindBestMotZoomValue > i2) {
                        iFindBestMotZoomValue = i2;
                    }
                } catch (NumberFormatException unused2) {
                    Log.w(TAG, "Bad taking-picture-zoom-max: " + str3);
                }
            }
            String str4 = parameters.get("mot-zoom-values");
            if (str4 != null) {
                iFindBestMotZoomValue = findBestMotZoomValue(str4, iFindBestMotZoomValue);
            }
            String str5 = parameters.get("mot-zoom-step");
            if (str5 != null) {
                try {
                    int i3 = (int) (Double.parseDouble(str5.trim()) * 10.0d);
                    if (i3 > 1) {
                        iFindBestMotZoomValue -= iFindBestMotZoomValue % i3;
                    }
                } catch (NumberFormatException unused3) {
                }
            }
            if (str2 != null || str4 != null) {
                parameters.set("zoom", String.valueOf(((double) iFindBestMotZoomValue) / 10.0d));
            }
            if (str3 != null) {
                parameters.set("taking-picture-zoom", iFindBestMotZoomValue);
            }
        }
    }
}
