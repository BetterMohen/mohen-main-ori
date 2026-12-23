package org.opencv.core;

import com.tianshaokai.mathkeyboard.manager.LatexConstant;

/* JADX INFO: loaded from: classes3.dex */
public class Point3 {

    /* JADX INFO: renamed from: x */
    public double f1827x;

    /* JADX INFO: renamed from: y */
    public double f1828y;

    /* JADX INFO: renamed from: z */
    public double f1829z;

    public Point3(double d, double d2, double d3) {
        this.f1827x = d;
        this.f1828y = d2;
        this.f1829z = d3;
    }

    public Point3() {
        this(0.0d, 0.0d, 0.0d);
    }

    public Point3(Point point) {
        this.f1827x = point.f1825x;
        this.f1828y = point.f1826y;
        this.f1829z = 0.0d;
    }

    public Point3(double[] dArr) {
        this();
        set(dArr);
    }

    public void set(double[] dArr) {
        if (dArr != null) {
            this.f1827x = dArr.length > 0 ? dArr[0] : 0.0d;
            this.f1828y = dArr.length > 1 ? dArr[1] : 0.0d;
            this.f1829z = dArr.length > 2 ? dArr[2] : 0.0d;
        } else {
            this.f1827x = 0.0d;
            this.f1828y = 0.0d;
            this.f1829z = 0.0d;
        }
    }

    public Point3 clone() {
        return new Point3(this.f1827x, this.f1828y, this.f1829z);
    }

    public double dot(Point3 point3) {
        return (this.f1827x * point3.f1827x) + (this.f1828y * point3.f1828y) + (this.f1829z * point3.f1829z);
    }

    public Point3 cross(Point3 point3) {
        double d = this.f1828y;
        double d2 = point3.f1829z;
        double d3 = this.f1829z;
        double d4 = point3.f1828y;
        double d5 = (d * d2) - (d3 * d4);
        double d6 = point3.f1827x;
        double d7 = this.f1827x;
        return new Point3(d5, (d3 * d6) - (d2 * d7), (d7 * d4) - (d * d6));
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f1827x);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.f1828y);
        int i = ((((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) + 31) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.f1829z);
        return (i * 31) + ((int) ((jDoubleToLongBits3 >>> 32) ^ jDoubleToLongBits3));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Point3)) {
            return false;
        }
        Point3 point3 = (Point3) obj;
        return this.f1827x == point3.f1827x && this.f1828y == point3.f1828y && this.f1829z == point3.f1829z;
    }

    public String toString() {
        return LatexConstant.Brace_Left + this.f1827x + ", " + this.f1828y + ", " + this.f1829z + "}";
    }
}
