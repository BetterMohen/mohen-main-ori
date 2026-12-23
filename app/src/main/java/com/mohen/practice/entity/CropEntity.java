package com.mohen.practice.entity;

import android.graphics.RectF;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class CropEntity {
    private List<RectF> allRects;
    private int height;
    private int offsetX;
    private int offsetY;
    private int width;

    public CropEntity(List<RectF> rects, int width, int height, int offsetX, int offsetY) {
        this.allRects = rects;
        this.width = width;
        this.height = height;
        this.offsetX = offsetX;
        this.offsetY = offsetY;
    }

    public List<RectF> getAllRects() {
        return this.allRects;
    }

    public void setAllRects(List<RectF> allRects) {
        this.allRects = allRects;
    }

    public int getWidth() {
        return this.width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return this.height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getOffsetX() {
        return this.offsetX;
    }

    public void setOffsetX(int offsetX) {
        this.offsetX = offsetX;
    }

    public int getOffsetY() {
        return this.offsetY;
    }

    public void setOffsetY(int offsetY) {
        this.offsetY = offsetY;
    }
}
