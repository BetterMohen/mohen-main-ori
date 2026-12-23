package com.itextpdf.awt.geom;

import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class Point extends Point2D implements Serializable {
    private static final long serialVersionUID = -5276940640259749850L;

    /* JADX INFO: renamed from: x */
    public double f127x;

    /* JADX INFO: renamed from: y */
    public double f128y;

    public Point() {
        setLocation(0, 0);
    }

    public Point(int i, int i2) {
        setLocation(i, i2);
    }

    public Point(double d, double d2) {
        setLocation(d, d2);
    }

    public Point(Point point) {
        setLocation(point.f127x, point.f128y);
    }

    @Override // com.itextpdf.awt.geom.Point2D
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Point)) {
            return false;
        }
        Point point = (Point) obj;
        return this.f127x == point.f127x && this.f128y == point.f128y;
    }

    public String toString() {
        return getClass().getName() + "[x=" + this.f127x + ",y=" + this.f128y + LatexConstant.Bracket_Right;
    }

    @Override // com.itextpdf.awt.geom.Point2D
    public double getX() {
        return this.f127x;
    }

    @Override // com.itextpdf.awt.geom.Point2D
    public double getY() {
        return this.f128y;
    }

    public Point getLocation() {
        return new Point(this.f127x, this.f128y);
    }

    public void setLocation(Point point) {
        setLocation(point.f127x, point.f128y);
    }

    public void setLocation(int i, int i2) {
        setLocation(i, i2);
    }

    @Override // com.itextpdf.awt.geom.Point2D
    public void setLocation(double d, double d2) {
        this.f127x = d;
        this.f128y = d2;
    }

    public void move(int i, int i2) {
        move(i, i2);
    }

    public void move(double d, double d2) {
        setLocation(d, d2);
    }

    public void translate(int i, int i2) {
        translate(i, i2);
    }

    public void translate(double d, double d2) {
        this.f127x += d;
        this.f128y += d2;
    }
}
