package com.itextpdf.awt.geom;

import com.itextpdf.awt.geom.misc.HashCode;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;

/* JADX INFO: loaded from: classes.dex */
public abstract class Point2D implements Cloneable {
    public static double distanceSq(double d, double d2, double d3, double d4) {
        double d5 = d3 - d;
        double d6 = d4 - d2;
        return (d5 * d5) + (d6 * d6);
    }

    public abstract double getX();

    public abstract double getY();

    public abstract void setLocation(double d, double d2);

    public static class Float extends Point2D {

        /* JADX INFO: renamed from: x */
        public float f131x;

        /* JADX INFO: renamed from: y */
        public float f132y;

        public Float() {
        }

        public Float(float f, float f2) {
            this.f131x = f;
            this.f132y = f2;
        }

        @Override // com.itextpdf.awt.geom.Point2D
        public double getX() {
            return this.f131x;
        }

        @Override // com.itextpdf.awt.geom.Point2D
        public double getY() {
            return this.f132y;
        }

        public void setLocation(float f, float f2) {
            this.f131x = f;
            this.f132y = f2;
        }

        @Override // com.itextpdf.awt.geom.Point2D
        public void setLocation(double d, double d2) {
            this.f131x = (float) d;
            this.f132y = (float) d2;
        }

        public String toString() {
            return getClass().getName() + "[x=" + this.f131x + ",y=" + this.f132y + LatexConstant.Bracket_Right;
        }
    }

    public static class Double extends Point2D {

        /* JADX INFO: renamed from: x */
        public double f129x;

        /* JADX INFO: renamed from: y */
        public double f130y;

        public Double() {
        }

        public Double(double d, double d2) {
            this.f129x = d;
            this.f130y = d2;
        }

        @Override // com.itextpdf.awt.geom.Point2D
        public double getX() {
            return this.f129x;
        }

        @Override // com.itextpdf.awt.geom.Point2D
        public double getY() {
            return this.f130y;
        }

        @Override // com.itextpdf.awt.geom.Point2D
        public void setLocation(double d, double d2) {
            this.f129x = d;
            this.f130y = d2;
        }

        public String toString() {
            return getClass().getName() + "[x=" + this.f129x + ",y=" + this.f130y + LatexConstant.Bracket_Right;
        }
    }

    protected Point2D() {
    }

    public void setLocation(Point2D point2D) {
        setLocation(point2D.getX(), point2D.getY());
    }

    public double distanceSq(double d, double d2) {
        return distanceSq(getX(), getY(), d, d2);
    }

    public double distanceSq(Point2D point2D) {
        return distanceSq(getX(), getY(), point2D.getX(), point2D.getY());
    }

    public static double distance(double d, double d2, double d3, double d4) {
        return Math.sqrt(distanceSq(d, d2, d3, d4));
    }

    public double distance(double d, double d2) {
        return Math.sqrt(distanceSq(d, d2));
    }

    public double distance(Point2D point2D) {
        return Math.sqrt(distanceSq(point2D));
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    public int hashCode() {
        HashCode hashCode = new HashCode();
        hashCode.append(getX());
        hashCode.append(getY());
        return hashCode.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Point2D)) {
            return false;
        }
        Point2D point2D = (Point2D) obj;
        return getX() == point2D.getX() && getY() == point2D.getY();
    }
}
