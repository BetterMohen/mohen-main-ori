package com.mohen.practice.entity;

import android.graphics.Rect;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class ORect implements Serializable {
    private static final long serialVersionUID = 10005;
    public int Height;
    public int Width;
    public int X;
    public int Y;

    public ORect() {
    }

    public ORect(int x, int y, int w, int h) {
        this.X = x;
        this.Y = y;
        this.Width = w;
        this.Height = h;
    }

    public int getRight() {
        return this.X + this.Width;
    }

    public int getX() {
        return this.X;
    }

    public void setX(int x) {
        this.X = x;
    }

    public int getY() {
        return this.Y;
    }

    public void setY(int y) {
        this.Y = y;
    }

    public int getWidth() {
        return this.Width;
    }

    public void setWidth(int width) {
        this.Width = width;
    }

    public int getHeight() {
        return this.Height;
    }

    public void setHeight(int height) {
        this.Height = height;
    }

    public int getBottom() {
        return this.Y + this.Height;
    }

    public Rect toRect() {
        return new Rect(this.X, this.Y, getRight(), getBottom());
    }
}
