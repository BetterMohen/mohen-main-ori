package com.mohen.practice.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.mohen.practice.entity.CropEntity;
import java.util.ArrayList;
import java.util.List;
import org.opencv.android.BaseLoaderCallback;
import org.opencv.android.InstallCallbackInterface;
import org.opencv.android.OpenCVLoader;
import org.opencv.android.Utils;
import org.opencv.core.Mat;
import org.opencv.core.MatOfPoint;
import org.opencv.core.MatOfPoint2f;
import org.opencv.core.Point;
import org.opencv.core.Scalar;
import org.opencv.core.Size;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: loaded from: classes2.dex */
public class OpencvAutoUtils {
    public static final int MSG_CROP_RESULT = 0;
    private OpencvAutoCallback mCallback;
    private int offsetX;
    private int offsetY;
    private Handler mHandler = new Handler() { // from class: com.mohen.practice.utils.OpencvAutoUtils.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            if (msg.what != 0 || OpencvAutoUtils.this.mCallback == null) {
                return;
            }
            CropEntity cropEntity = (CropEntity) msg.obj;
            OpencvAutoUtils.this.mCallback.findAllEdges(cropEntity.getAllRects(), cropEntity.getWidth(), cropEntity.getHeight(), cropEntity.getOffsetX(), cropEntity.getOffsetY());
        }
    };
    private List<List<Point>> allEdges = new ArrayList();
    private List<RectF> allRects = new ArrayList();

    public interface OpencvAutoCallback {
        void findAllEdges(List<RectF> rects, int width, int height, int offsetX, int offsetY);
    }

    public void setAutoCallback(OpencvAutoCallback mCallback) {
        this.mCallback = mCallback;
    }

    public void init(Context mContext, final String file) {
        BaseLoaderCallback baseLoaderCallback = new BaseLoaderCallback(mContext) { // from class: com.mohen.practice.utils.OpencvAutoUtils.2
            @Override // org.opencv.android.BaseLoaderCallback, org.opencv.android.LoaderCallbackInterface
            public void onPackageInstall(int operation, InstallCallbackInterface callback) {
            }

            @Override // org.opencv.android.BaseLoaderCallback, org.opencv.android.LoaderCallbackInterface
            public void onManagerConnected(int status) {
                if (status == 0) {
                    Log.e("johnson", "OpenCV loaded successfully");
                    OpencvAutoUtils.this.findMaxArea(file);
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
    public void findMaxArea(String file) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file);
        Mat matImread = Imgcodecs.imread(file);
        Mat mat = new Mat();
        Imgproc.GaussianBlur(matImread, mat, new Size(3.0d, 3.0d), 0.0d);
        Mat mat2 = new Mat();
        Imgproc.Canny(mat, mat2, 40.0d, 200.0d);
        Imgproc.dilate(mat2, new Mat(), new Mat(), new Point(-1.0d, -1.0d), 3, 1, new Scalar(1.0d));
        ArrayList arrayList = new ArrayList();
        Imgproc.findContours(mat2, arrayList, new Mat(), 1, 1, new Point(0.0d, 0.0d));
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
        Log.d("johnson", "src width = " + matImread.rows() + ", height = " + matImread.cols());
        Point[] pointArr = {findLeftTopEdge(array, matImread.cols(), matImread.rows()), findRightTopEdge(array, matImread.cols(), matImread.rows()), findLeftBottomEdge(array, matImread.cols(), matImread.rows()), findRightBottomEdge(array, matImread.cols(), matImread.rows())};
        this.offsetX = (int) (pointArr[0].x + 15.0d);
        this.offsetY = (int) (pointArr[0].y + 15.0d);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, (int) (pointArr[0].x + 15.0d), (int) (pointArr[0].y + 15.0d), (int) (pointArr[1].x - pointArr[0].x), (int) (pointArr[2].y - pointArr[0].y));
        BitmapUtil.saveBitmap("/sdcard/mohen/fit.jpg", bitmapCreateBitmap);
        findLitterRects(bitmapCreateBitmap, matImread.cols(), matImread.rows());
        if (bitmapDecodeFile.isRecycled()) {
            return;
        }
        bitmapDecodeFile.recycle();
    }

    private void findLitterRects(Bitmap bitmap, int width, int height) {
        Mat mat = new Mat();
        Utils.bitmapToMat(bitmap, mat);
        Mat mat2 = new Mat();
        Imgproc.GaussianBlur(mat, mat2, new Size(3.0d, 3.0d), 0.0d);
        Mat mat3 = new Mat();
        Imgproc.Canny(mat2, mat3, 40.0d, 200.0d);
        Mat mat4 = new Mat();
        Imgproc.dilate(mat3, mat4, new Mat(), new Point(-1.0d, -1.0d), 3, 1, new Scalar(1.0d));
        ArrayList arrayList = new ArrayList();
        Imgproc.findContours(mat3, arrayList, new Mat(), 0, 1, new Point(0.0d, 0.0d));
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            MatOfPoint2f matOfPoint2f = new MatOfPoint2f();
            Imgproc.approxPolyDP(new MatOfPoint2f(((MatOfPoint) arrayList.get(i)).toArray()), matOfPoint2f, 0.01d, true);
            Point[] array = matOfPoint2f.toArray();
            for (int i2 = 0; i2 < array.length; i2++) {
                Imgproc.drawMarker(mat4, new Point(array[i2].x, array[i2].y), new Scalar(255.0d, 0.0d, 0.0d));
            }
            CalculateArea(array);
            Point pointFindLeftTopEdge = findLeftTopEdge(array, bitmap.getWidth(), bitmap.getHeight());
            Point pointFindRightTopEdge = findRightTopEdge(array, bitmap.getWidth(), bitmap.getHeight());
            Point pointFindLeftBottomEdge = findLeftBottomEdge(array, bitmap.getWidth(), bitmap.getHeight());
            Point pointFindRightBottomEdge = findRightBottomEdge(array, bitmap.getWidth(), bitmap.getHeight());
            double d = pointFindRightTopEdge.x;
            double d2 = pointFindLeftTopEdge.x;
            double d3 = pointFindLeftBottomEdge.y;
            double d4 = pointFindLeftTopEdge.y;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(pointFindLeftTopEdge);
            arrayList2.add(pointFindRightTopEdge);
            arrayList2.add(pointFindLeftBottomEdge);
            arrayList2.add(pointFindRightBottomEdge);
            if (isValidRects(arrayList2)) {
                this.allEdges.add(arrayList2);
            }
        }
        Utils.matToBitmap(mat4, bitmap);
        BitmapUtil.saveBitmap("/sdcard/mohen/test.jpg", bitmap);
        removeDupliData();
        modifyEdgeToRect();
        Message message = new Message();
        message.what = 0;
        message.obj = new CropEntity(this.allRects, width, height, this.offsetX, this.offsetY);
        this.mHandler.sendMessage(message);
    }

    private double CalculateArea(Point[] points) {
        int length = points.length;
        double d = 0.0d;
        double d2 = 0.0d;
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            d += points[i].x * (i2 < length ? points[i2] : points[0]).y;
            d2 += points[i].y * (i2 < length ? points[i2] : points[0]).x;
            i = i2;
        }
        return Math.round(Math.abs((d - d2) * 0.5d));
    }

    private boolean isValidRects(List<Point> edgePoints) {
        return ((int) (edgePoints.get(1).x - edgePoints.get(0).x)) > 80 && ((int) (edgePoints.get(2).y - edgePoints.get(0).y)) > 25;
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
                if (getPointDis(this.allEdges.get(i).get(0), this.allEdges.get(i3).get(0)) < 20) {
                    this.allEdges.remove(i);
                    return true;
                }
                if (getPointDis(this.allEdges.get(i).get(1), this.allEdges.get(i3).get(1)) < 20) {
                    this.allEdges.remove(i);
                    return true;
                }
                if (getPointDis(this.allEdges.get(i).get(2), this.allEdges.get(i3).get(2)) < 20) {
                    this.allEdges.remove(i);
                    return true;
                }
                if (getPointDis(this.allEdges.get(i).get(3), this.allEdges.get(i3).get(3)) < 20) {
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
