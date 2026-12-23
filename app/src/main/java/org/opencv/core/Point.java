package org.opencv.core;

import com.tianshaokai.mathkeyboard.manager.LatexConstant;

/* JADX INFO: loaded from: classes3.dex */
public class Point {

    /* JADX INFO: renamed from: x */
    public double f1825x;

    /* JADX INFO: renamed from: y */
    public double f1826y;

    public Point(double d, double d2) {
        this.f1825x = d;
        this.f1826y = d2;
    }

    public Point() {
        this(0.0d, 0.0d);
    }

    public Point(double[] dArr) {
        this();
        set(dArr);
    }

    public void set(double[] dArr) {
        if (dArr != null) {
            this.f1825x = dArr.length > 0 ? dArr[0] : 0.0d;
            this.f1826y = dArr.length > 1 ? dArr[1] : 0.0d;
        } else {
            this.f1825x = 0.0d;
            this.f1826y = 0.0d;
        }
    }

    public Point clone() {
        return new Point(this.f1825x, this.f1826y);
    }

    public double dot(Point point) {
        return (this.f1825x * point.f1825x) + (this.f1826y * point.f1826y);
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f1825x);
        int i = ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) + 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.f1826y);
        return (i * 31) + ((int) ((jDoubleToLongBits2 >>> 32) ^ jDoubleToLongBits2));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Point)) {
            return false;
        }
        Point point = (Point) obj;
        return this.f1825x == point.f1825x && this.f1826y == point.f1826y;
    }

    public boolean inside(Rect rect) {
        return rect.contains(this);
    }

    public String toString() {
        return LatexConstant.Brace_Left + this.f1825x + ", " + this.f1826y + "}";
    }
}
