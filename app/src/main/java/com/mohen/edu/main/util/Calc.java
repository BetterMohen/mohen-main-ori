package com.mohen.edu.main.util;

import android.graphics.Point;

/* JADX INFO: loaded from: classes2.dex */
public class Calc {
    public static int getPointDis(Point point, Point point2) {
        return (int) Math.sqrt(Math.pow(point.x - point2.x, 2.0d) + Math.pow(point.y - point2.y, 2.0d));
    }
}
