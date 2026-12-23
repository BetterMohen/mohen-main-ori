package com.tianshaokai.jlatexmath.core;

import android.graphics.Canvas;

/* JADX INFO: loaded from: classes2.dex */
public class GlueBox extends Box {
    protected float shrink;
    protected float stretch;

    @Override // com.tianshaokai.jlatexmath.core.Box
    public void draw(Canvas g2, float x, float y) {
    }

    @Override // com.tianshaokai.jlatexmath.core.Box
    public int getLastFontId() {
        return -1;
    }

    public GlueBox(float space, float stretch, float shrink) {
        this.stretch = 0.0f;
        this.shrink = 0.0f;
        this.width = space;
        this.stretch = stretch;
        this.shrink = shrink;
    }
}
