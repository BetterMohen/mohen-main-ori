package org.opencv.core;

/* JADX INFO: loaded from: classes3.dex */
public class RotatedRect {
    public double angle;
    public Point center;
    public Size size;

    public RotatedRect() {
        this.center = new Point();
        this.size = new Size();
        this.angle = 0.0d;
    }

    public RotatedRect(Point point, Size size, double d) {
        this.center = point.clone();
        this.size = size.clone();
        this.angle = d;
    }

    public RotatedRect(double[] dArr) {
        this();
        set(dArr);
    }

    public void set(double[] dArr) {
        if (dArr != null) {
            this.center.f1825x = dArr.length > 0 ? dArr[0] : 0.0d;
            this.center.f1826y = dArr.length > 1 ? dArr[1] : 0.0d;
            this.size.width = dArr.length > 2 ? dArr[2] : 0.0d;
            this.size.height = dArr.length > 3 ? dArr[3] : 0.0d;
            this.angle = dArr.length > 4 ? dArr[4] : 0.0d;
            return;
        }
        this.center.f1825x = 0.0d;
        this.center.f1825x = 0.0d;
        this.size.width = 0.0d;
        this.size.height = 0.0d;
        this.angle = 0.0d;
    }

    public void points(Point[] pointArr) {
        double d = (this.angle * 3.141592653589793d) / 180.0d;
        double dCos = Math.cos(d) * 0.5d;
        double dSin = Math.sin(d) * 0.5d;
        pointArr[0] = new Point((this.center.f1825x - (this.size.height * dSin)) - (this.size.width * dCos), (this.center.f1826y + (this.size.height * dCos)) - (this.size.width * dSin));
        pointArr[1] = new Point((this.center.f1825x + (this.size.height * dSin)) - (this.size.width * dCos), (this.center.f1826y - (dCos * this.size.height)) - (dSin * this.size.width));
        pointArr[2] = new Point((this.center.f1825x * 2.0d) - pointArr[0].f1825x, (this.center.f1826y * 2.0d) - pointArr[0].f1826y);
        pointArr[3] = new Point((this.center.f1825x * 2.0d) - pointArr[1].f1825x, (this.center.f1826y * 2.0d) - pointArr[1].f1826y);
    }

    public Rect boundingRect() {
        Point[] pointArr = new Point[4];
        points(pointArr);
        Rect rect = new Rect((int) Math.floor(Math.min(Math.min(Math.min(pointArr[0].f1825x, pointArr[1].f1825x), pointArr[2].f1825x), pointArr[3].f1825x)), (int) Math.floor(Math.min(Math.min(Math.min(pointArr[0].f1826y, pointArr[1].f1826y), pointArr[2].f1826y), pointArr[3].f1826y)), (int) Math.ceil(Math.max(Math.max(Math.max(pointArr[0].f1825x, pointArr[1].f1825x), pointArr[2].f1825x), pointArr[3].f1825x)), (int) Math.ceil(Math.max(Math.max(Math.max(pointArr[0].f1826y, pointArr[1].f1826y), pointArr[2].f1826y), pointArr[3].f1826y)));
        rect.width -= rect.f1830x - 1;
        rect.height -= rect.f1831y - 1;
        return rect;
    }

    public RotatedRect clone() {
        return new RotatedRect(this.center, this.size, this.angle);
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.center.f1825x);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.center.f1826y);
        int i = ((((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) + 31) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.size.width);
        int i2 = (i * 31) + ((int) (jDoubleToLongBits3 ^ (jDoubleToLongBits3 >>> 32)));
        long jDoubleToLongBits4 = Double.doubleToLongBits(this.size.height);
        int i3 = (i2 * 31) + ((int) (jDoubleToLongBits4 ^ (jDoubleToLongBits4 >>> 32)));
        long jDoubleToLongBits5 = Double.doubleToLongBits(this.angle);
        return (i3 * 31) + ((int) ((jDoubleToLongBits5 >>> 32) ^ jDoubleToLongBits5));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RotatedRect)) {
            return false;
        }
        RotatedRect rotatedRect = (RotatedRect) obj;
        return this.center.equals(rotatedRect.center) && this.size.equals(rotatedRect.size) && this.angle == rotatedRect.angle;
    }

    public String toString() {
        return "{ " + this.center + " " + this.size + " * " + this.angle + " }";
    }
}
