package com.mohen.edu.main.locus.transfer;

import android.graphics.Color;

/* JADX INFO: loaded from: classes.dex */
public class MyColor {
    private int alpha;
    private int b;
    private int g;
    private int r;

    public int getAlpha() {
        return this.alpha;
    }

    public void setAlpha(int i) {
        this.alpha = i;
    }

    public int getR() {
        return this.r;
    }

    public void setR(int i) {
        this.r = i;
    }

    public int getG() {
        return this.g;
    }

    public void setG(int i) {
        this.g = i;
    }

    public int getB() {
        return this.b;
    }

    public void setB(int i) {
        this.b = i;
    }

    public int getIntColor() {
        return Color.argb(this.alpha, this.r, this.g, this.b);
    }
}
