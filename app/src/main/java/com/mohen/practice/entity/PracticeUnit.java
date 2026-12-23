package com.mohen.practice.entity;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public class PracticeUnit {
    private int bitmapHeight;
    private int bitmapWidth;
    private Bitmap content;
    private String locusPath;
    private int position;
    private int surfaceHeight;
    private int surfaceWidth;

    public PracticeUnit(int position, Bitmap content, int bitmapWidth, int bitmapHeight, int surfaceWidth, int surfaceHeight, String locusPath) {
        this.position = position;
        this.content = content;
        this.bitmapWidth = bitmapWidth;
        this.bitmapHeight = bitmapHeight;
        this.surfaceWidth = surfaceWidth;
        this.surfaceHeight = surfaceHeight;
        this.locusPath = locusPath;
    }

    public int getPosition() {
        return this.position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public int getBitmapWidth() {
        return this.bitmapWidth;
    }

    public void setBitmapWidth(int bitmapWidth) {
        this.bitmapWidth = bitmapWidth;
    }

    public int getBitmapHeight() {
        return this.bitmapHeight;
    }

    public void setBitmapHeight(int bitmapHeight) {
        this.bitmapHeight = bitmapHeight;
    }

    public int getSurfaceWidth() {
        return this.surfaceWidth;
    }

    public void setSurfaceWidth(int surfaceWidth) {
        this.surfaceWidth = surfaceWidth;
    }

    public int getSurfaceHeight() {
        return this.surfaceHeight;
    }

    public void setSurfaceHeight(int surfaceHeight) {
        this.surfaceHeight = surfaceHeight;
    }

    public Bitmap getContent() {
        return this.content;
    }

    public void setContent(Bitmap content) {
        this.content = content;
    }

    public String getLocusPath() {
        return this.locusPath;
    }

    public void setLocusPath(String locusPath) {
        this.locusPath = locusPath;
    }
}
