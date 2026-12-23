package com.mohen.edu.main.locus.transfer;

/* JADX INFO: loaded from: classes.dex */
public class StylusPoint {
    public float PressureFactor = 1.0f;
    private double X;
    private double Y;

    public StylusPoint(double d, double d2) {
        this.X = d;
        this.Y = d2;
    }

    public StylusPoint() {
    }

    public double getY() {
        return this.Y;
    }

    public void setY(double d) {
        this.Y = d;
    }

    public double getX() {
        return this.X;
    }

    public void setX(double d) {
        this.X = d;
    }
}
