package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class Metrics {

    /* JADX INFO: renamed from: d */
    private final float f693d;

    /* JADX INFO: renamed from: h */
    private final float f694h;

    /* JADX INFO: renamed from: i */
    private final float f695i;

    /* JADX INFO: renamed from: s */
    private final float f696s;

    /* JADX INFO: renamed from: w */
    private final float f697w;

    public Metrics(float w, float h, float d, float i, float factor, float size) {
        this.f697w = w * factor;
        this.f694h = h * factor;
        this.f693d = d * factor;
        this.f695i = i * factor;
        this.f696s = size;
    }

    public float getWidth() {
        return this.f697w;
    }

    public float getHeight() {
        return this.f694h;
    }

    public float getDepth() {
        return this.f693d;
    }

    public float getItalic() {
        return this.f695i;
    }

    public float getSize() {
        return this.f696s;
    }
}
