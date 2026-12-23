package org.opencv.android;

import android.content.Context;
import android.graphics.ImageFormat;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.List;
import org.opencv.core.CvType;
import org.opencv.core.Mat;
import org.opencv.core.Size;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: loaded from: classes3.dex */
public class JavaCameraView extends CameraBridgeViewBase implements Camera.PreviewCallback {
    private static final int MAGIC_TEXTURE_ID = 10;
    private static final String TAG = "JavaCameraView";
    private byte[] mBuffer;
    protected Camera mCamera;
    protected JavaCameraFrame[] mCameraFrame;
    private boolean mCameraFrameReady;
    private int mChainIdx;
    private Mat[] mFrameChain;
    private boolean mStopThread;
    private SurfaceTexture mSurfaceTexture;
    private Thread mThread;

    public static class JavaCameraSizeAccessor implements CameraBridgeViewBase.ListItemAccessor {
        @Override // org.opencv.android.CameraBridgeViewBase.ListItemAccessor
        public int getWidth(Object obj) {
            return ((Camera.Size) obj).width;
        }

        @Override // org.opencv.android.CameraBridgeViewBase.ListItemAccessor
        public int getHeight(Object obj) {
            return ((Camera.Size) obj).height;
        }
    }

    public JavaCameraView(Context context, int i) {
        super(context, i);
        this.mChainIdx = 0;
        this.mCameraFrameReady = false;
    }

    public JavaCameraView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mChainIdx = 0;
        this.mCameraFrameReady = false;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x015a A[Catch: all -> 0x02c6, EDGE_INSN: B:25:0x00a2->B:56:0x015a BREAK  A[LOOP:0: B:17:0x0049->B:26:0x00a4], TryCatch #1 {, blocks: (B:5:0x0009, B:7:0x0014, B:8:0x001b, B:12:0x003f, B:14:0x0043, B:17:0x0049, B:19:0x004f, B:20:0x0071, B:26:0x00a4, B:23:0x007a, B:56:0x015a, B:58:0x015e, B:60:0x0160, B:62:0x0171, B:64:0x01be, B:66:0x01c8, B:67:0x01cb, B:69:0x01d1, B:71:0x01d9, B:72:0x01de, B:74:0x0201, B:76:0x0209, B:78:0x021d, B:80:0x0221, B:81:0x022a, B:83:0x029e, B:85:0x02b2, B:84:0x02ad, B:77:0x021a, B:89:0x02c4, B:88:0x02c1, B:11:0x0023, B:27:0x00a7, B:29:0x00ab, B:31:0x00b5, B:32:0x00c2, B:34:0x00c8, B:37:0x00d0, B:48:0x00f8, B:50:0x0102, B:51:0x010a, B:52:0x012c, B:55:0x0134, B:38:0x00d3, B:40:0x00d7, B:41:0x00e4, B:43:0x00ea, B:46:0x00f3), top: B:96:0x0009, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x015e A[Catch: all -> 0x02c6, DONT_GENERATE, TRY_LEAVE, TryCatch #1 {, blocks: (B:5:0x0009, B:7:0x0014, B:8:0x001b, B:12:0x003f, B:14:0x0043, B:17:0x0049, B:19:0x004f, B:20:0x0071, B:26:0x00a4, B:23:0x007a, B:56:0x015a, B:58:0x015e, B:60:0x0160, B:62:0x0171, B:64:0x01be, B:66:0x01c8, B:67:0x01cb, B:69:0x01d1, B:71:0x01d9, B:72:0x01de, B:74:0x0201, B:76:0x0209, B:78:0x021d, B:80:0x0221, B:81:0x022a, B:83:0x029e, B:85:0x02b2, B:84:0x02ad, B:77:0x021a, B:89:0x02c4, B:88:0x02c1, B:11:0x0023, B:27:0x00a7, B:29:0x00ab, B:31:0x00b5, B:32:0x00c2, B:34:0x00c8, B:37:0x00d0, B:48:0x00f8, B:50:0x0102, B:51:0x010a, B:52:0x012c, B:55:0x0134, B:38:0x00d3, B:40:0x00d7, B:41:0x00e4, B:43:0x00ea, B:46:0x00f3), top: B:96:0x0009, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0171 A[Catch: Exception -> 0x02c0, all -> 0x02c6, TryCatch #0 {Exception -> 0x02c0, blocks: (B:60:0x0160, B:62:0x0171, B:64:0x01be, B:66:0x01c8, B:67:0x01cb, B:69:0x01d1, B:71:0x01d9, B:72:0x01de, B:74:0x0201, B:76:0x0209, B:78:0x021d, B:80:0x0221, B:81:0x022a, B:83:0x029e, B:85:0x02b2, B:84:0x02ad, B:77:0x021a), top: B:94:0x0160, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01be A[Catch: Exception -> 0x02c0, all -> 0x02c6, TryCatch #0 {Exception -> 0x02c0, blocks: (B:60:0x0160, B:62:0x0171, B:64:0x01be, B:66:0x01c8, B:67:0x01cb, B:69:0x01d1, B:71:0x01d9, B:72:0x01de, B:74:0x0201, B:76:0x0209, B:78:0x021d, B:80:0x0221, B:81:0x022a, B:83:0x029e, B:85:0x02b2, B:84:0x02ad, B:77:0x021a), top: B:94:0x0160, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01d1 A[Catch: Exception -> 0x02c0, all -> 0x02c6, TryCatch #0 {Exception -> 0x02c0, blocks: (B:60:0x0160, B:62:0x0171, B:64:0x01be, B:66:0x01c8, B:67:0x01cb, B:69:0x01d1, B:71:0x01d9, B:72:0x01de, B:74:0x0201, B:76:0x0209, B:78:0x021d, B:80:0x0221, B:81:0x022a, B:83:0x029e, B:85:0x02b2, B:84:0x02ad, B:77:0x021a), top: B:94:0x0160, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0201 A[Catch: Exception -> 0x02c0, all -> 0x02c6, TryCatch #0 {Exception -> 0x02c0, blocks: (B:60:0x0160, B:62:0x0171, B:64:0x01be, B:66:0x01c8, B:67:0x01cb, B:69:0x01d1, B:71:0x01d9, B:72:0x01de, B:74:0x0201, B:76:0x0209, B:78:0x021d, B:80:0x0221, B:81:0x022a, B:83:0x029e, B:85:0x02b2, B:84:0x02ad, B:77:0x021a), top: B:94:0x0160, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x021a A[Catch: Exception -> 0x02c0, all -> 0x02c6, TryCatch #0 {Exception -> 0x02c0, blocks: (B:60:0x0160, B:62:0x0171, B:64:0x01be, B:66:0x01c8, B:67:0x01cb, B:69:0x01d1, B:71:0x01d9, B:72:0x01de, B:74:0x0201, B:76:0x0209, B:78:0x021d, B:80:0x0221, B:81:0x022a, B:83:0x029e, B:85:0x02b2, B:84:0x02ad, B:77:0x021a), top: B:94:0x0160, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0221 A[Catch: Exception -> 0x02c0, all -> 0x02c6, TryCatch #0 {Exception -> 0x02c0, blocks: (B:60:0x0160, B:62:0x0171, B:64:0x01be, B:66:0x01c8, B:67:0x01cb, B:69:0x01d1, B:71:0x01d9, B:72:0x01de, B:74:0x0201, B:76:0x0209, B:78:0x021d, B:80:0x0221, B:81:0x022a, B:83:0x029e, B:85:0x02b2, B:84:0x02ad, B:77:0x021a), top: B:94:0x0160, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x029e A[Catch: Exception -> 0x02c0, all -> 0x02c6, TryCatch #0 {Exception -> 0x02c0, blocks: (B:60:0x0160, B:62:0x0171, B:64:0x01be, B:66:0x01c8, B:67:0x01cb, B:69:0x01d1, B:71:0x01d9, B:72:0x01de, B:74:0x0201, B:76:0x0209, B:78:0x021d, B:80:0x0221, B:81:0x022a, B:83:0x029e, B:85:0x02b2, B:84:0x02ad, B:77:0x021a), top: B:94:0x0160, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x02ad A[Catch: Exception -> 0x02c0, all -> 0x02c6, TryCatch #0 {Exception -> 0x02c0, blocks: (B:60:0x0160, B:62:0x0171, B:64:0x01be, B:66:0x01c8, B:67:0x01cb, B:69:0x01d1, B:71:0x01d9, B:72:0x01de, B:74:0x0201, B:76:0x0209, B:78:0x021d, B:80:0x0221, B:81:0x022a, B:83:0x029e, B:85:0x02b2, B:84:0x02ad, B:77:0x021a), top: B:94:0x0160, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0160 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    protected boolean initializeCamera(int i, int i2) {
        int i3;
        Camera camera;
        Camera.Parameters parameters;
        List<Camera.Size> supportedPreviewSizes;
        List<String> supportedFocusModes;
        Log.d(TAG, "Initialize java camera");
        synchronized (this) {
            this.mCamera = null;
            boolean z = false;
            if (this.mCameraIndex == -1) {
                Log.d(TAG, "Trying to open camera with old open()");
                try {
                    this.mCamera = Camera.open();
                } catch (Exception e) {
                    Log.e(TAG, "Camera is not available (in use or does not exist): " + e.getLocalizedMessage());
                }
                if (this.mCamera == null && Build.VERSION.SDK_INT >= 9) {
                    boolean z2 = false;
                    for (int i4 = 0; i4 < Camera.getNumberOfCameras(); i4++) {
                        Log.d(TAG, "Trying to open camera with new open(" + Integer.valueOf(i4) + LatexConstant.Parenthesis_Right);
                        try {
                            this.mCamera = Camera.open(i4);
                            z2 = true;
                        } catch (RuntimeException e2) {
                            Log.e(TAG, "Camera #" + i4 + "failed to open: " + e2.getLocalizedMessage());
                        }
                        if (z2) {
                            break;
                        }
                    }
                    camera = this.mCamera;
                    if (camera == null) {
                        return false;
                    }
                    parameters = camera.getParameters();
                    Log.d(TAG, "getSupportedPreviewSizes()");
                    supportedPreviewSizes = parameters.getSupportedPreviewSizes();
                    if (supportedPreviewSizes != null) {
                        Size sizeCalculateCameraFrameSize = calculateCameraFrameSize(supportedPreviewSizes, new JavaCameraSizeAccessor(), i, i2);
                        parameters.setPreviewFormat(17);
                        Log.d(TAG, "Set preview size to " + Integer.valueOf((int) sizeCalculateCameraFrameSize.width) + "x" + Integer.valueOf((int) sizeCalculateCameraFrameSize.height));
                        parameters.setPreviewSize((int) sizeCalculateCameraFrameSize.width, (int) sizeCalculateCameraFrameSize.height);
                        if (Build.VERSION.SDK_INT >= 14) {
                            parameters.setRecordingHint(true);
                        }
                        supportedFocusModes = parameters.getSupportedFocusModes();
                        if (supportedFocusModes != null) {
                            parameters.setFocusMode("continuous-video");
                        }
                        this.mCamera.setParameters(parameters);
                        Camera.Parameters parameters2 = this.mCamera.getParameters();
                        this.mFrameWidth = parameters2.getPreviewSize().width;
                        this.mFrameHeight = parameters2.getPreviewSize().height;
                        if (getLayoutParams().width != -1) {
                            this.mScale = 0.0f;
                        } else {
                            this.mScale = 0.0f;
                        }
                        if (this.mFpsMeter != null) {
                            this.mFpsMeter.setResolution(this.mFrameWidth, this.mFrameHeight);
                        }
                        byte[] bArr = new byte[((this.mFrameWidth * this.mFrameHeight) * ImageFormat.getBitsPerPixel(parameters2.getPreviewFormat())) / 8];
                        this.mBuffer = bArr;
                        this.mCamera.addCallbackBuffer(bArr);
                        this.mCamera.setPreviewCallbackWithBuffer(this);
                        Mat[] matArr = new Mat[2];
                        this.mFrameChain = matArr;
                        matArr[0] = new Mat(this.mFrameHeight + (this.mFrameHeight / 2), this.mFrameWidth, CvType.CV_8UC1);
                        this.mFrameChain[1] = new Mat(this.mFrameHeight + (this.mFrameHeight / 2), this.mFrameWidth, CvType.CV_8UC1);
                        AllocateCache();
                        JavaCameraFrame[] javaCameraFrameArr = new JavaCameraFrame[2];
                        this.mCameraFrame = javaCameraFrameArr;
                        javaCameraFrameArr[0] = new JavaCameraFrame(this.mFrameChain[0], this.mFrameWidth, this.mFrameHeight);
                        this.mCameraFrame[1] = new JavaCameraFrame(this.mFrameChain[1], this.mFrameWidth, this.mFrameHeight);
                        if (Build.VERSION.SDK_INT >= 11) {
                            SurfaceTexture surfaceTexture = new SurfaceTexture(10);
                            this.mSurfaceTexture = surfaceTexture;
                            this.mCamera.setPreviewTexture(surfaceTexture);
                        } else {
                            this.mCamera.setPreviewDisplay(null);
                        }
                        Log.d(TAG, "startPreview");
                        this.mCamera.startPreview();
                        z = true;
                    }
                    return z;
                }
                camera = this.mCamera;
                if (camera == null) {
                    return false;
                }
                try {
                    parameters = camera.getParameters();
                    Log.d(TAG, "getSupportedPreviewSizes()");
                    supportedPreviewSizes = parameters.getSupportedPreviewSizes();
                    if (supportedPreviewSizes != null) {
                        Size sizeCalculateCameraFrameSize2 = calculateCameraFrameSize(supportedPreviewSizes, new JavaCameraSizeAccessor(), i, i2);
                        parameters.setPreviewFormat(17);
                        Log.d(TAG, "Set preview size to " + Integer.valueOf((int) sizeCalculateCameraFrameSize2.width) + "x" + Integer.valueOf((int) sizeCalculateCameraFrameSize2.height));
                        parameters.setPreviewSize((int) sizeCalculateCameraFrameSize2.width, (int) sizeCalculateCameraFrameSize2.height);
                        if (Build.VERSION.SDK_INT >= 14 && !Build.MODEL.equals("GT-I9100")) {
                            parameters.setRecordingHint(true);
                        }
                        supportedFocusModes = parameters.getSupportedFocusModes();
                        if (supportedFocusModes != null && supportedFocusModes.contains("continuous-video")) {
                            parameters.setFocusMode("continuous-video");
                        }
                        this.mCamera.setParameters(parameters);
                        Camera.Parameters parameters3 = this.mCamera.getParameters();
                        this.mFrameWidth = parameters3.getPreviewSize().width;
                        this.mFrameHeight = parameters3.getPreviewSize().height;
                        if (getLayoutParams().width != -1 && getLayoutParams().height == -1) {
                            this.mScale = Math.min(i2 / this.mFrameHeight, i / this.mFrameWidth);
                        } else {
                            this.mScale = 0.0f;
                        }
                        if (this.mFpsMeter != null) {
                            this.mFpsMeter.setResolution(this.mFrameWidth, this.mFrameHeight);
                        }
                        byte[] bArr2 = new byte[((this.mFrameWidth * this.mFrameHeight) * ImageFormat.getBitsPerPixel(parameters3.getPreviewFormat())) / 8];
                        this.mBuffer = bArr2;
                        this.mCamera.addCallbackBuffer(bArr2);
                        this.mCamera.setPreviewCallbackWithBuffer(this);
                        Mat[] matArr2 = new Mat[2];
                        this.mFrameChain = matArr2;
                        matArr2[0] = new Mat(this.mFrameHeight + (this.mFrameHeight / 2), this.mFrameWidth, CvType.CV_8UC1);
                        this.mFrameChain[1] = new Mat(this.mFrameHeight + (this.mFrameHeight / 2), this.mFrameWidth, CvType.CV_8UC1);
                        AllocateCache();
                        JavaCameraFrame[] javaCameraFrameArr2 = new JavaCameraFrame[2];
                        this.mCameraFrame = javaCameraFrameArr2;
                        javaCameraFrameArr2[0] = new JavaCameraFrame(this.mFrameChain[0], this.mFrameWidth, this.mFrameHeight);
                        this.mCameraFrame[1] = new JavaCameraFrame(this.mFrameChain[1], this.mFrameWidth, this.mFrameHeight);
                        if (Build.VERSION.SDK_INT >= 11) {
                            SurfaceTexture surfaceTexture2 = new SurfaceTexture(10);
                            this.mSurfaceTexture = surfaceTexture2;
                            this.mCamera.setPreviewTexture(surfaceTexture2);
                        } else {
                            this.mCamera.setPreviewDisplay(null);
                        }
                        Log.d(TAG, "startPreview");
                        this.mCamera.startPreview();
                        z = true;
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                return z;
            }
            if (Build.VERSION.SDK_INT >= 9) {
                int i5 = this.mCameraIndex;
                if (this.mCameraIndex == 99) {
                    Log.i(TAG, "Trying to open back camera");
                    Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                    i3 = 0;
                    while (i3 < Camera.getNumberOfCameras()) {
                        Camera.getCameraInfo(i3, cameraInfo);
                        if (cameraInfo.facing == 0) {
                            i5 = i3;
                            break;
                        }
                        i3++;
                    }
                } else if (this.mCameraIndex == 98) {
                    Log.i(TAG, "Trying to open front camera");
                    Camera.CameraInfo cameraInfo2 = new Camera.CameraInfo();
                    i3 = 0;
                    while (i3 < Camera.getNumberOfCameras()) {
                        Camera.getCameraInfo(i3, cameraInfo2);
                        if (cameraInfo2.facing == 1) {
                            i5 = i3;
                            break;
                        }
                        i3++;
                    }
                }
                if (i5 == 99) {
                    Log.e(TAG, "Back camera not found!");
                } else if (i5 == 98) {
                    Log.e(TAG, "Front camera not found!");
                } else {
                    Log.d(TAG, "Trying to open camera with new open(" + Integer.valueOf(i5) + LatexConstant.Parenthesis_Right);
                    try {
                        this.mCamera = Camera.open(i5);
                    } catch (RuntimeException e4) {
                        Log.e(TAG, "Camera #" + i5 + "failed to open: " + e4.getLocalizedMessage());
                    }
                }
                camera = this.mCamera;
                if (camera == null) {
                    return false;
                }
                parameters = camera.getParameters();
                Log.d(TAG, "getSupportedPreviewSizes()");
                supportedPreviewSizes = parameters.getSupportedPreviewSizes();
                if (supportedPreviewSizes != null) {
                    Size sizeCalculateCameraFrameSize3 = calculateCameraFrameSize(supportedPreviewSizes, new JavaCameraSizeAccessor(), i, i2);
                    parameters.setPreviewFormat(17);
                    Log.d(TAG, "Set preview size to " + Integer.valueOf((int) sizeCalculateCameraFrameSize3.width) + "x" + Integer.valueOf((int) sizeCalculateCameraFrameSize3.height));
                    parameters.setPreviewSize((int) sizeCalculateCameraFrameSize3.width, (int) sizeCalculateCameraFrameSize3.height);
                    if (Build.VERSION.SDK_INT >= 14) {
                        parameters.setRecordingHint(true);
                    }
                    supportedFocusModes = parameters.getSupportedFocusModes();
                    if (supportedFocusModes != null) {
                        parameters.setFocusMode("continuous-video");
                    }
                    this.mCamera.setParameters(parameters);
                    Camera.Parameters parameters4 = this.mCamera.getParameters();
                    this.mFrameWidth = parameters4.getPreviewSize().width;
                    this.mFrameHeight = parameters4.getPreviewSize().height;
                    if (getLayoutParams().width != -1) {
                        this.mScale = 0.0f;
                    } else {
                        this.mScale = 0.0f;
                    }
                    if (this.mFpsMeter != null) {
                        this.mFpsMeter.setResolution(this.mFrameWidth, this.mFrameHeight);
                    }
                    byte[] bArr3 = new byte[((this.mFrameWidth * this.mFrameHeight) * ImageFormat.getBitsPerPixel(parameters4.getPreviewFormat())) / 8];
                    this.mBuffer = bArr3;
                    this.mCamera.addCallbackBuffer(bArr3);
                    this.mCamera.setPreviewCallbackWithBuffer(this);
                    Mat[] matArr3 = new Mat[2];
                    this.mFrameChain = matArr3;
                    matArr3[0] = new Mat(this.mFrameHeight + (this.mFrameHeight / 2), this.mFrameWidth, CvType.CV_8UC1);
                    this.mFrameChain[1] = new Mat(this.mFrameHeight + (this.mFrameHeight / 2), this.mFrameWidth, CvType.CV_8UC1);
                    AllocateCache();
                    JavaCameraFrame[] javaCameraFrameArr3 = new JavaCameraFrame[2];
                    this.mCameraFrame = javaCameraFrameArr3;
                    javaCameraFrameArr3[0] = new JavaCameraFrame(this.mFrameChain[0], this.mFrameWidth, this.mFrameHeight);
                    this.mCameraFrame[1] = new JavaCameraFrame(this.mFrameChain[1], this.mFrameWidth, this.mFrameHeight);
                    if (Build.VERSION.SDK_INT >= 11) {
                        SurfaceTexture surfaceTexture3 = new SurfaceTexture(10);
                        this.mSurfaceTexture = surfaceTexture3;
                        this.mCamera.setPreviewTexture(surfaceTexture3);
                    } else {
                        this.mCamera.setPreviewDisplay(null);
                    }
                    Log.d(TAG, "startPreview");
                    this.mCamera.startPreview();
                    z = true;
                }
                return z;
            }
            camera = this.mCamera;
            if (camera == null) {
                return false;
            }
            parameters = camera.getParameters();
            Log.d(TAG, "getSupportedPreviewSizes()");
            supportedPreviewSizes = parameters.getSupportedPreviewSizes();
            if (supportedPreviewSizes != null) {
                Size sizeCalculateCameraFrameSize4 = calculateCameraFrameSize(supportedPreviewSizes, new JavaCameraSizeAccessor(), i, i2);
                parameters.setPreviewFormat(17);
                Log.d(TAG, "Set preview size to " + Integer.valueOf((int) sizeCalculateCameraFrameSize4.width) + "x" + Integer.valueOf((int) sizeCalculateCameraFrameSize4.height));
                parameters.setPreviewSize((int) sizeCalculateCameraFrameSize4.width, (int) sizeCalculateCameraFrameSize4.height);
                if (Build.VERSION.SDK_INT >= 14) {
                    parameters.setRecordingHint(true);
                }
                supportedFocusModes = parameters.getSupportedFocusModes();
                if (supportedFocusModes != null) {
                    parameters.setFocusMode("continuous-video");
                }
                this.mCamera.setParameters(parameters);
                Camera.Parameters parameters5 = this.mCamera.getParameters();
                this.mFrameWidth = parameters5.getPreviewSize().width;
                this.mFrameHeight = parameters5.getPreviewSize().height;
                if (getLayoutParams().width != -1) {
                    this.mScale = 0.0f;
                } else {
                    this.mScale = 0.0f;
                }
                if (this.mFpsMeter != null) {
                    this.mFpsMeter.setResolution(this.mFrameWidth, this.mFrameHeight);
                }
                byte[] bArr4 = new byte[((this.mFrameWidth * this.mFrameHeight) * ImageFormat.getBitsPerPixel(parameters5.getPreviewFormat())) / 8];
                this.mBuffer = bArr4;
                this.mCamera.addCallbackBuffer(bArr4);
                this.mCamera.setPreviewCallbackWithBuffer(this);
                Mat[] matArr4 = new Mat[2];
                this.mFrameChain = matArr4;
                matArr4[0] = new Mat(this.mFrameHeight + (this.mFrameHeight / 2), this.mFrameWidth, CvType.CV_8UC1);
                this.mFrameChain[1] = new Mat(this.mFrameHeight + (this.mFrameHeight / 2), this.mFrameWidth, CvType.CV_8UC1);
                AllocateCache();
                JavaCameraFrame[] javaCameraFrameArr4 = new JavaCameraFrame[2];
                this.mCameraFrame = javaCameraFrameArr4;
                javaCameraFrameArr4[0] = new JavaCameraFrame(this.mFrameChain[0], this.mFrameWidth, this.mFrameHeight);
                this.mCameraFrame[1] = new JavaCameraFrame(this.mFrameChain[1], this.mFrameWidth, this.mFrameHeight);
                if (Build.VERSION.SDK_INT >= 11) {
                    SurfaceTexture surfaceTexture4 = new SurfaceTexture(10);
                    this.mSurfaceTexture = surfaceTexture4;
                    this.mCamera.setPreviewTexture(surfaceTexture4);
                } else {
                    this.mCamera.setPreviewDisplay(null);
                }
                Log.d(TAG, "startPreview");
                this.mCamera.startPreview();
                z = true;
            }
            return z;
            throw th;
        }
    }

    protected void releaseCamera() {
        synchronized (this) {
            Camera camera = this.mCamera;
            if (camera != null) {
                camera.stopPreview();
                this.mCamera.setPreviewCallback(null);
                this.mCamera.release();
            }
            this.mCamera = null;
            Mat[] matArr = this.mFrameChain;
            if (matArr != null) {
                matArr[0].release();
                this.mFrameChain[1].release();
            }
            JavaCameraFrame[] javaCameraFrameArr = this.mCameraFrame;
            if (javaCameraFrameArr != null) {
                javaCameraFrameArr[0].release();
                this.mCameraFrame[1].release();
            }
        }
    }

    @Override // org.opencv.android.CameraBridgeViewBase
    protected boolean connectCamera(int i, int i2) {
        Log.d(TAG, "Connecting to camera");
        if (!initializeCamera(i, i2)) {
            return false;
        }
        this.mCameraFrameReady = false;
        Log.d(TAG, "Starting processing thread");
        this.mStopThread = false;
        Thread thread = new Thread(new CameraWorker());
        this.mThread = thread;
        thread.start();
        return true;
    }

    @Override // org.opencv.android.CameraBridgeViewBase
    protected void disconnectCamera() {
        Log.d(TAG, "Disconnecting from camera");
        try {
            try {
                this.mStopThread = true;
                Log.d(TAG, "Notify thread");
                synchronized (this) {
                    notify();
                }
                Log.d(TAG, "Wating for thread");
                Thread thread = this.mThread;
                if (thread != null) {
                    thread.join();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            this.mThread = null;
            releaseCamera();
            this.mCameraFrameReady = false;
        } catch (Throwable th) {
            this.mThread = null;
            throw th;
        }
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        Log.d(TAG, "Preview Frame received. Frame size: " + bArr.length);
        synchronized (this) {
            this.mFrameChain[this.mChainIdx].put(0, 0, bArr);
            this.mCameraFrameReady = true;
            notify();
        }
        Camera camera2 = this.mCamera;
        if (camera2 != null) {
            camera2.addCallbackBuffer(this.mBuffer);
        }
    }

    private class JavaCameraFrame implements CameraBridgeViewBase.CvCameraViewFrame {
        private int mHeight;
        private Mat mRgba = new Mat();
        private int mWidth;
        private Mat mYuvFrameData;

        @Override // org.opencv.android.CameraBridgeViewBase.CvCameraViewFrame
        public Mat gray() {
            return this.mYuvFrameData.submat(0, this.mHeight, 0, this.mWidth);
        }

        @Override // org.opencv.android.CameraBridgeViewBase.CvCameraViewFrame
        public Mat rgba() {
            Imgproc.cvtColor(this.mYuvFrameData, this.mRgba, 96, 4);
            return this.mRgba;
        }

        public JavaCameraFrame(Mat mat, int i, int i2) {
            this.mWidth = i;
            this.mHeight = i2;
            this.mYuvFrameData = mat;
        }

        public void release() {
            this.mRgba.release();
        }
    }

    private class CameraWorker implements Runnable {
        private CameraWorker() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            do {
                synchronized (JavaCameraView.this) {
                    while (!JavaCameraView.this.mCameraFrameReady && !JavaCameraView.this.mStopThread) {
                        try {
                            JavaCameraView.this.wait();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    z = false;
                    if (JavaCameraView.this.mCameraFrameReady) {
                        JavaCameraView javaCameraView = JavaCameraView.this;
                        javaCameraView.mChainIdx = 1 - javaCameraView.mChainIdx;
                        JavaCameraView.this.mCameraFrameReady = false;
                        z = true;
                    }
                }
                if (!JavaCameraView.this.mStopThread && z && !JavaCameraView.this.mFrameChain[1 - JavaCameraView.this.mChainIdx].empty()) {
                    JavaCameraView javaCameraView2 = JavaCameraView.this;
                    javaCameraView2.deliverAndDrawFrame(javaCameraView2.mCameraFrame[1 - JavaCameraView.this.mChainIdx]);
                }
            } while (!JavaCameraView.this.mStopThread);
            Log.d(JavaCameraView.TAG, "Finish processing thread");
        }
    }
}
