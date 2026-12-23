package org.opencv.core;

import com.tianshaokai.mathkeyboard.manager.LatexConstant;

/* JADX INFO: loaded from: classes3.dex */
public class Rect {
    public int height;
    public int width;

    /* JADX INFO: renamed from: x */
    public int f1830x;

    /* JADX INFO: renamed from: y */
    public int f1831y;

    public Rect(int i, int i2, int i3, int i4) {
        this.f1830x = i;
        this.f1831y = i2;
        this.width = i3;
        this.height = i4;
    }

    public Rect() {
        this(0, 0, 0, 0);
    }

    public Rect(Point point, Point point2) {
        this.f1830x = (int) (point.f1825x < point2.f1825x ? point.f1825x : point2.f1825x);
        this.f1831y = (int) (point.f1826y < point2.f1826y ? point.f1826y : point2.f1826y);
        this.width = ((int) (point.f1825x > point2.f1825x ? point.f1825x : point2.f1825x)) - this.f1830x;
        this.height = ((int) (point.f1826y > point2.f1826y ? point.f1826y : point2.f1826y)) - this.f1831y;
    }

    public Rect(Point point, Size size) {
        this((int) point.f1825x, (int) point.f1826y, (int) size.width, (int) size.height);
    }

    public Rect(double[] dArr) {
        set(dArr);
    }

    public void set(double[] dArr) {
        if (dArr != null) {
            this.f1830x = dArr.length > 0 ? (int) dArr[0] : 0;
            this.f1831y = dArr.length > 1 ? (int) dArr[1] : 0;
            this.width = dArr.length > 2 ? (int) dArr[2] : 0;
            this.height = dArr.length > 3 ? (int) dArr[3] : 0;
            return;
        }
        this.f1830x = 0;
        this.f1831y = 0;
        this.width = 0;
        this.height = 0;
    }

    public Rect clone() {
        return new Rect(this.f1830x, this.f1831y, this.width, this.height);
    }

    /* JADX INFO: renamed from: tl */
    public Point m384tl() {
        return new Point(this.f1830x, this.f1831y);
    }

    /* JADX INFO: renamed from: br */
    public Point m383br() {
        return new Point(this.f1830x + this.width, this.f1831y + this.height);
    }

    public Size size() {
        return new Size(this.width, this.height);
    }

    public double area() {
        return this.width * this.height;
    }

    public boolean contains(Point point) {
        return ((double) this.f1830x) <= point.f1825x && point.f1825x < ((double) (this.f1830x + this.width)) && ((double) this.f1831y) <= point.f1826y && point.f1826y < ((double) (this.f1831y + this.height));
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.height);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.width);
        int i = ((((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) + 31) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.f1830x);
        int i2 = (i * 31) + ((int) (jDoubleToLongBits3 ^ (jDoubleToLongBits3 >>> 32)));
        long jDoubleToLongBits4 = Double.doubleToLongBits(this.f1831y);
        return (i2 * 31) + ((int) ((jDoubleToLongBits4 >>> 32) ^ jDoubleToLongBits4));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Rect)) {
            return false;
        }
        Rect rect = (Rect) obj;
        return this.f1830x == rect.f1830x && this.f1831y == rect.f1831y && this.width == rect.width && this.height == rect.height;
    }

    public String toString() {
        return LatexConstant.Brace_Left + this.f1830x + ", " + this.f1831y + ", " + this.width + "x" + this.height + "}";
    }
}
