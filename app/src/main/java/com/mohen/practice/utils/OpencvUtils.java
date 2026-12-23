package com.mohen.practice.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.opencv.android.BaseLoaderCallback;
import org.opencv.android.InstallCallbackInterface;
import org.opencv.android.OpenCVLoader;
import org.opencv.core.Mat;
import org.opencv.core.MatOfPoint;
import org.opencv.core.MatOfPoint2f;
import org.opencv.core.Point;
import org.opencv.core.Scalar;
import org.opencv.core.Size;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;
import org.opencv.utils.Converters;

/* JADX INFO: loaded from: classes2.dex */
public class OpencvUtils {
    public static final int MSG_FIND_CORNER_SUCCESS = 0;
    public static final int MSG_TRANSFER_SUCCESS = 1;
    private OpencvCallback mCallback;
    private Handler mHandler = new Handler() { // from class: com.mohen.practice.utils.OpencvUtils.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            if (msg.what == 0) {
                Point[] pointArr = (Point[]) msg.obj;
                if (OpencvUtils.this.mCallback != null) {
                    OpencvUtils.this.mCallback.getEdge(pointArr);
                    return;
                }
                return;
            }
            if (msg.what == 1) {
                String str = (String) msg.obj;
                if (OpencvUtils.this.mTransCallback != null) {
                    OpencvUtils.this.mTransCallback.transferOver(str);
                }
            }
        }
    };
    private TransferCallback mTransCallback;

    public interface OpencvCallback {
        void getEdge(Point[] points);
    }

    public interface TransferCallback {
        void transferOver(String path);
    }

    public void setOpencvCallback(OpencvCallback mCallback) {
        this.mCallback = mCallback;
    }

    public void setTransferCallback(TransferCallback mTransCallback) {
        this.mTransCallback = mTransCallback;
    }

    public void findCorners(Context mContext, final String file) {
        BaseLoaderCallback baseLoaderCallback = new BaseLoaderCallback(mContext) { // from class: com.mohen.practice.utils.OpencvUtils.2
            @Override // org.opencv.android.BaseLoaderCallback, org.opencv.android.LoaderCallbackInterface
            public void onPackageInstall(int operation, InstallCallbackInterface callback) {
            }

            @Override // org.opencv.android.BaseLoaderCallback, org.opencv.android.LoaderCallbackInterface
            public void onManagerConnected(int status) {
                if (status == 0) {
                    Log.e("johnson", "OpenCV loaded successfully");
                    OpencvUtils.this.twoValueImg(file);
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
    public void twoValueImg(String file) {
        Mat matImread = Imgcodecs.imread(file, 0);
        Imgcodecs.imwrite("/sdcard/mohen/grey.png", matImread);
        Mat mat = new Mat();
        Imgproc.threshold(matImread, mat, 0.0d, 255.0d, 9);
        Imgcodecs.imwrite("/sdcard/mohen/twovalue.png", mat);
        getCorners(mat);
        matImread.release();
    }

    private void getCorners(Mat src) {
        Mat mat = new Mat();
        Imgproc.dilate(src, mat, new Mat(), new Point(-1.0d, -1.0d), 3, 1, new Scalar(1.0d));
        Mat matClone = mat.clone();
        Imgproc.Canny(mat, matClone, 40.0d, 200.0d);
        ArrayList arrayList = new ArrayList();
        Mat mat2 = new Mat();
        Imgproc.findContours(matClone, arrayList, mat2, 0, 1, new Point(0.0d, 0.0d));
        int i = -1;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            MatOfPoint matOfPoint = (MatOfPoint) arrayList.get(i3);
            int iWidth = matOfPoint.width() * matOfPoint.height();
            Log.d("johnson", i3 + ", size is " + iWidth + ", width = " + matOfPoint.width() + ", height = " + matOfPoint.height());
            if (iWidth > i2) {
                i = i3;
                i2 = iWidth;
            }
        }
        MatOfPoint2f matOfPoint2f = new MatOfPoint2f();
        Imgproc.approxPolyDP(new MatOfPoint2f(((MatOfPoint) arrayList.get(i)).toArray()), matOfPoint2f, 0.01d, true);
        Point[] array = matOfPoint2f.toArray();
        for (int i4 = 0; i4 < array.length; i4++) {
            Imgproc.drawMarker(mat, new Point(array[i4].x, array[i4].y), new Scalar(145.0d, 245.0d, 30.0d));
        }
        Imgcodecs.imwrite("/sdcard/mohen/mark.png", mat);
        Log.d("johnson", "src width = " + src.rows() + ", height = " + src.cols());
        Point[] pointArr = {findLeftTopEdge(array, src.cols(), src.rows()), findRightTopEdge(array, src.cols(), src.rows()), findLeftBottomEdge(array, src.cols(), src.rows()), findRightBottomEdge(array, src.cols(), src.rows())};
        Message message = new Message();
        message.what = 0;
        message.obj = pointArr;
        this.mHandler.sendMessage(message);
        src.release();
        mat.release();
        matClone.release();
        mat2.release();
    }

    public void transfer(String file, List<Point> edgePoints) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file);
        int width = bitmapDecodeFile.getWidth();
        int height = bitmapDecodeFile.getHeight();
        Log.d("johnson", "needWidth = " + height + ", needHeight = " + width);
        Mat matImread = Imgcodecs.imread(file);
        Mat matVector_Point_to_Mat = Converters.vector_Point_to_Mat(edgePoints, 5);
        double d = height;
        double d2 = width;
        Mat perspectiveTransform = Imgproc.getPerspectiveTransform(Converters.vector_Point_to_Mat(Arrays.asList(new Point(0.0d, 0.0d), new Point(d, 0.0d), new Point(0.0d, d2), new Point(d, d2)), 5), matVector_Point_to_Mat);
        Mat mat = new Mat();
        Imgproc.warpPerspective(matImread, mat, perspectiveTransform, new Size(d, d2), 17, 1, new Scalar(0.0d));
        Imgcodecs.imwrite("/sdcard/mohen/transfer.png", mat);
        Message message = new Message();
        message.what = 1;
        message.obj = "/sdcard/mohen/transfer.png";
        this.mHandler.sendMessage(message);
        if (!bitmapDecodeFile.isRecycled()) {
            bitmapDecodeFile.recycle();
        }
        matImread.release();
        matVector_Point_to_Mat.release();
        mat.release();
    }

    private Point findLeftTopEdge(Point[] points, int width, int height) {
        int i = Integer.MAX_VALUE;
        int i2 = -1;
        for (int i3 = 0; i3 < points.length; i3++) {
            int pointDis = getPointDis(points[i3], new Point(0.0d, 0.0d));
            if (pointDis < i) {
                i2 = i3;
                i = pointDis;
            }
        }
        return points[i2];
    }

    private Point findRightTopEdge(Point[] points, int width, int height) {
        int i = Integer.MAX_VALUE;
        int i2 = -1;
        for (int i3 = 0; i3 < points.length; i3++) {
            int pointDis = getPointDis(points[i3], new Point(width, 0.0d));
            if (pointDis < i) {
                i2 = i3;
                i = pointDis;
            }
        }
        return points[i2];
    }

    private Point findLeftBottomEdge(Point[] points, int width, int height) {
        int i = Integer.MAX_VALUE;
        int i2 = -1;
        for (int i3 = 0; i3 < points.length; i3++) {
            int pointDis = getPointDis(points[i3], new Point(0.0d, height));
            if (pointDis < i) {
                i2 = i3;
                i = pointDis;
            }
        }
        return points[i2];
    }

    private Point findRightBottomEdge(Point[] points, int width, int height) {
        int i = Integer.MAX_VALUE;
        int i2 = -1;
        for (int i3 = 0; i3 < points.length; i3++) {
            int pointDis = getPointDis(points[i3], new Point(width, height));
            if (pointDis < i) {
                i2 = i3;
                i = pointDis;
            }
        }
        return points[i2];
    }

    private double calcWhiteDist(double r, double g, double a2) {
        return Math.sqrt(Math.pow(255.0d - r, 2.0d) + Math.pow(255.0d - g, 2.0d) + Math.pow(255.0d - a2, 2.0d));
    }

    private int getPointDis(Point point1, Point point2) {
        return (int) Math.sqrt(Math.pow(((int) point1.x) - ((int) point2.x), 2.0d) + Math.pow(((int) point1.y) - ((int) point2.y), 2.0d));
    }
}
