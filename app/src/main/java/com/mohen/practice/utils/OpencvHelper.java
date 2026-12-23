package com.mohen.practice.utils;

import android.content.Context;
import android.graphics.RectF;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import org.opencv.android.BaseLoaderCallback;
import org.opencv.android.InstallCallbackInterface;
import org.opencv.android.OpenCVLoader;
import org.opencv.core.Mat;
import org.opencv.core.MatOfPoint;
import org.opencv.core.MatOfPoint2f;
import org.opencv.core.Point;
import org.opencv.core.Rect;
import org.opencv.core.Scalar;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: loaded from: classes2.dex */
public class OpencvHelper {
    private List<List<Point>> allEdges = new ArrayList();
    private List<RectF> allRects = new ArrayList();
    private OpencvHelperCallback mCallback;

    public interface OpencvHelperCallback {
        void findAllEdges(List<RectF> rects, int width, int height);
    }

    public void setCallback(OpencvHelperCallback mCallback) {
        this.mCallback = mCallback;
    }

    public void deal(Context mContext, final String file) {
        BaseLoaderCallback baseLoaderCallback = new BaseLoaderCallback(mContext) { // from class: com.mohen.practice.utils.OpencvHelper.1
            @Override // org.opencv.android.BaseLoaderCallback, org.opencv.android.LoaderCallbackInterface
            public void onPackageInstall(int operation, InstallCallbackInterface callback) {
            }

            @Override // org.opencv.android.BaseLoaderCallback, org.opencv.android.LoaderCallbackInterface
            public void onManagerConnected(int status) {
                if (status == 0) {
                    Log.e("johnson", "OpenCV loaded successfully");
                    OpencvHelper.this.init(file);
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
    public void init(String file) {
        Mat matImread = Imgcodecs.imread(file, 0);
        Mat mat = new Mat();
        Imgproc.threshold(matImread, mat, 0.0d, 255.0d, 9);
        Imgcodecs.imwrite("/sdcard/mohen/real.png", mat);
        Mat mat2 = new Mat();
        Imgproc.dilate(mat, mat2, new Mat(), new Point(-1.0d, -1.0d), 5, 1, new Scalar(1.0d));
        Imgcodecs.imwrite("/sdcard/mohen/dali.png", mat2);
        Mat matClone = mat2.clone();
        Imgproc.Canny(mat2, matClone, 40.0d, 200.0d);
        Imgcodecs.imwrite("/sdcard/mohen/canny.png", matClone);
        ArrayList arrayList = new ArrayList();
        Mat mat3 = new Mat();
        Imgproc.findContours(matClone, arrayList, mat3, 1, 1, new Point(0.0d, 0.0d));
        Log.d("johnson", "contours size is " + arrayList.size());
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            double dArea = Imgproc.boundingRect((MatOfPoint) arrayList.get(size)).area();
            Rect rectBoundingRect = Imgproc.boundingRect((MatOfPoint) arrayList.get(size));
            int i = rectBoundingRect.width;
            int i2 = rectBoundingRect.height;
            Log.d("johnson", "Rect width = " + i + ", height = " + i2);
            Log.d("johnson", "area is " + dArea);
            if (i > 300) {
                if ((i2 > 60) & (dArea < 3000000.0d)) {
                    MatOfPoint2f matOfPoint2f = new MatOfPoint2f();
                    Imgproc.approxPolyDP(new MatOfPoint2f(((MatOfPoint) arrayList.get(size)).toArray()), matOfPoint2f, 0.01d, true);
                    Point[] array = matOfPoint2f.toArray();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(findLeftTopEdge(array, matImread.cols(), matImread.rows()));
                    arrayList2.add(findRightTopEdge(array, matImread.cols(), matImread.rows()));
                    arrayList2.add(findLeftBottomEdge(array, matImread.cols(), matImread.rows()));
                    arrayList2.add(findRightBottomEdge(array, matImread.cols(), matImread.rows()));
                    this.allEdges.add(arrayList2);
                }
            }
        }
        checkAllEdges();
        removeDupliData();
        modifyEdgeToRect();
        OpencvHelperCallback opencvHelperCallback = this.mCallback;
        if (opencvHelperCallback != null) {
            opencvHelperCallback.findAllEdges(this.allRects, matImread.cols(), matImread.rows());
        }
        matImread.release();
        mat.release();
        mat2.release();
        matClone.release();
        mat3.release();
    }

    private void checkAllEdges() {
        for (int i = 0; i < this.allEdges.size(); i++) {
            int iAbs = Math.abs(getPointDis(this.allEdges.get(i).get(0), this.allEdges.get(i).get(3))) - Math.abs(getPointDis(this.allEdges.get(i).get(1), this.allEdges.get(i).get(2)));
            Log.d("johnson", "edge " + i + " distance is " + Math.abs(iAbs));
            if (Math.abs(iAbs) > 50) {
                this.allEdges.remove(i);
            }
        }
    }

    private void removeDupliData() {
        boolean z = true;
        while (z) {
            if (!removeDupliEdge()) {
                z = false;
            }
        }
    }

    private boolean removeDupliEdge() {
        int i = 0;
        while (i < this.allEdges.size()) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < this.allEdges.size(); i3++) {
                if (getPointDis(this.allEdges.get(i).get(0), this.allEdges.get(i3).get(0)) < 100) {
                    this.allEdges.remove(i);
                    return true;
                }
                if (getPointDis(this.allEdges.get(i).get(1), this.allEdges.get(i3).get(1)) < 100) {
                    this.allEdges.remove(i);
                    return true;
                }
                if (getPointDis(this.allEdges.get(i).get(2), this.allEdges.get(i3).get(2)) < 100) {
                    this.allEdges.remove(i);
                    return true;
                }
                if (getPointDis(this.allEdges.get(i).get(3), this.allEdges.get(i3).get(3)) < 100) {
                    this.allEdges.remove(i);
                    return true;
                }
            }
            i = i2;
        }
        return false;
    }

    private void modifyEdgeToRect() {
        for (int i = 0; i < this.allEdges.size(); i++) {
            int iMin = Math.min((int) this.allEdges.get(i).get(0).x, (int) this.allEdges.get(i).get(2).x);
            int iMin2 = Math.min((int) this.allEdges.get(i).get(0).y, (int) this.allEdges.get(i).get(1).y);
            int iMax = Math.max((int) this.allEdges.get(i).get(1).x, (int) this.allEdges.get(i).get(3).x);
            int iMax2 = Math.max((int) this.allEdges.get(i).get(2).y, (int) this.allEdges.get(i).get(3).y);
            RectF rectF = new RectF();
            rectF.set(iMin, iMin2, iMax, iMax2);
            this.allRects.add(rectF);
        }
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
