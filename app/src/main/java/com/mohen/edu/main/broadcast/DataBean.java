package com.mohen.edu.main.broadcast;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public class DataBean {
    private Bitmap b;
    private int frame;
    private int type;
    private int x;
    private int y;

    public DataBean(int i, int i2, int i3, Bitmap bitmap, int i4) {
        this.type = i;
        this.x = i2;
        this.y = i3;
        this.b = bitmap;
        this.frame = i4;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public int getX() {
        return this.x;
    }

    public void setX(int i) {
        this.x = i;
    }

    public int getY() {
        return this.y;
    }

    public void setY(int i) {
        this.y = i;
    }

    public Bitmap getB() {
        return this.b;
    }

    public void setB(Bitmap bitmap) {
        this.b = bitmap;
    }

    public int getFrame() {
        return this.frame;
    }

    public void setFrame(int i) {
        this.frame = i;
    }
}
