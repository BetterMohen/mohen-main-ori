package com.mohen.ink;

/* JADX INFO: loaded from: classes2.dex */
public class InkDrawAttributes {
    private int color;
    private float smoothingRatio;
    private float strokeWidth;

    public int getColor() {
        return this.color;
    }

    public void setColor(int i) {
        this.color = i;
    }

    public float getStrokeWidth() {
        return this.strokeWidth;
    }

    public void setStrokeWidth(float f) {
        this.strokeWidth = f;
    }

    public float getSmoothingRatio() {
        return this.smoothingRatio;
    }

    public void setSmoothingRatio(float f) {
        this.smoothingRatio = f;
    }

    public InkDrawAttributes() {
        this(-16777216, 4.0f, 0.9f);
    }

    public InkDrawAttributes(int i, float f, float f2) {
        this.color = i;
        this.strokeWidth = f;
        this.smoothingRatio = f2;
    }

    public InkDrawAttributes(int i, float f) {
        this(i, f, 0.9f);
    }
}
