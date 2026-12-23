package com.mohen.edu.main.util;

import java.util.List;
import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.core.Point;
import org.opencv.core.Rect;
import org.opencv.core.Size;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: loaded from: classes2.dex */
public class MatUtils {
    public static Mat deleteShadow(Mat mat) {
        Mat mat2 = new Mat();
        Imgproc.cvtColor(mat, mat2, 6);
        Mat structuringElement = Imgproc.getStructuringElement(0, new Size(3.0d, 3.0d));
        Mat mat3 = new Mat();
        Imgproc.morphologyEx(mat2, mat3, 3, structuringElement, new Point(-1.0d, -1.0d), 9);
        Mat mat4 = new Mat();
        Core.subtract(mat3, mat2, mat4);
        Mat mat5 = new Mat();
        Core.bitwise_not(mat4, mat5);
        Mat mat6 = new Mat();
        Core.normalize(mat5, mat6, 0.0d, 200.0d, 32);
        return mat6;
    }

    public static Point findLeftTopEdge(Point[] pointArr, int i, int i2) {
        int i3 = Integer.MAX_VALUE;
        int i4 = -1;
        for (int i5 = 0; i5 < pointArr.length; i5++) {
            int pointDis = getPointDis(pointArr[i5], new Point(0.0d, 0.0d));
            if (pointDis < i3) {
                i4 = i5;
                i3 = pointDis;
            }
        }
        return pointArr[i4];
    }

    public static Rect findLeftTopRect(List<Rect> list, int i, int i2) {
        int i3 = Integer.MAX_VALUE;
        int i4 = -1;
        for (int i5 = 0; i5 < list.size(); i5++) {
            int rectDis = getRectDis(list.get(i5), new Point(0.0d, 0.0d));
            if (rectDis < i3) {
                i4 = i5;
                i3 = rectDis;
            }
        }
        return list.get(i4);
    }

    public static Point findRightTopEdge(Point[] pointArr, int i, int i2) {
        int i3 = Integer.MAX_VALUE;
        int i4 = -1;
        for (int i5 = 0; i5 < pointArr.length; i5++) {
            int pointDis = getPointDis(pointArr[i5], new Point(i, 0.0d));
            if (pointDis < i3) {
                i4 = i5;
                i3 = pointDis;
            }
        }
        return pointArr[i4];
    }

    public static Rect findRightTopRect(List<Rect> list, int i, int i2) {
        int i3 = Integer.MAX_VALUE;
        int i4 = -1;
        for (int i5 = 0; i5 < list.size(); i5++) {
            int rectDis = getRectDis(list.get(i5), new Point(i, 0.0d));
            if (rectDis < i3) {
                i4 = i5;
                i3 = rectDis;
            }
        }
        return list.get(i4);
    }

    public static Point findLeftBottomEdge(Point[] pointArr, int i, int i2) {
        int i3 = Integer.MAX_VALUE;
        int i4 = -1;
        for (int i5 = 0; i5 < pointArr.length; i5++) {
            int pointDis = getPointDis(pointArr[i5], new Point(0.0d, i2));
            if (pointDis < i3) {
                i4 = i5;
                i3 = pointDis;
            }
        }
        return pointArr[i4];
    }

    public static Rect findLeftBottomRect(List<Rect> list, int i, int i2) {
        int i3 = Integer.MAX_VALUE;
        int i4 = -1;
        for (int i5 = 0; i5 < list.size(); i5++) {
            int rectDis = getRectDis(list.get(i5), new Point(0.0d, i2));
            if (rectDis < i3) {
                i4 = i5;
                i3 = rectDis;
            }
        }
        return list.get(i4);
    }

    public static Point findRightBottomEdge(Point[] pointArr, int i, int i2) {
        int i3 = Integer.MAX_VALUE;
        int i4 = -1;
        for (int i5 = 0; i5 < pointArr.length; i5++) {
            int pointDis = getPointDis(pointArr[i5], new Point(i, i2));
            if (pointDis < i3) {
                i4 = i5;
                i3 = pointDis;
            }
        }
        return pointArr[i4];
    }

    public static Rect findRightBottomRect(List<Rect> list, int i, int i2) {
        int i3 = Integer.MAX_VALUE;
        int i4 = -1;
        for (int i5 = 0; i5 < list.size(); i5++) {
            int rectDis = getRectDis(list.get(i5), new Point(i, i2));
            if (rectDis < i3) {
                i4 = i5;
                i3 = rectDis;
            }
        }
        return list.get(i4);
    }

    private static int getPointDis(Point point, Point point2) {
        return (int) Math.sqrt(Math.pow(((int) point.x) - ((int) point2.x), 2.0d) + Math.pow(((int) point.y) - ((int) point2.y), 2.0d));
    }

    private static int getRectDis(Rect rect, Point point) {
        return (int) Math.sqrt(Math.pow(((int) point.x) - rect.x, 2.0d) + Math.pow(((int) point.y) - rect.y, 2.0d));
    }

    public static Mat rotate180ByX(Mat mat) {
        Mat mat2 = new Mat(mat.rows(), mat.cols(), mat.type());
        for (int i = 0; i < mat.rows(); i++) {
            for (int i2 = 0; i2 < mat.cols(); i2++) {
                mat2.put(i, (mat.cols() - 1) - i2, mat.get(i, i2));
            }
        }
        return mat2;
    }

    public static Mat rotate180ByY(Mat mat) {
        Mat mat2 = new Mat(mat.rows(), mat.cols(), mat.type());
        for (int i = 0; i < mat.rows(); i++) {
            for (int i2 = 0; i2 < mat.cols(); i2++) {
                mat2.put((mat.rows() - 1) - i, i2, mat.get(i, i2));
            }
        }
        return mat2;
    }
}
