package com.tianshaokai.jlatexmath.core;

import android.graphics.Canvas;

/* JADX INFO: loaded from: classes2.dex */
public class StrutBox extends Box {
    @Override // com.tianshaokai.jlatexmath.core.Box
    public void draw(Canvas g2, float x, float y) {
    }

    @Override // com.tianshaokai.jlatexmath.core.Box
    public int getLastFontId() {
        return -1;
    }

    public StrutBox(float w, float h, float d, float s) {
        this.width = w;
        this.height = h;
        this.depth = d;
        this.shift = s;
    }
}
