package com.ebensz.util;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public class Helper {
    private static float[] tempPoints = new float[2];

    public static boolean equals(float f, float f2, float f3) {
        return Math.abs(f - f2) < f3;
    }

    public static boolean equals(RectF rectF, RectF rectF2, float f) {
        return Math.abs(rectF.left - rectF2.left) < f && Math.abs(rectF.top - rectF2.top) < f && Math.abs(rectF.right - rectF2.right) < f && Math.abs(rectF.bottom - rectF2.bottom) < f;
    }

    public static void transform(Matrix matrix, PointF pointF, PointF pointF2) {
        tempPoints[0] = pointF.x;
        tempPoints[1] = pointF.y;
        matrix.mapPoints(tempPoints);
        pointF2.x = tempPoints[0];
        pointF2.y = tempPoints[1];
    }
}
