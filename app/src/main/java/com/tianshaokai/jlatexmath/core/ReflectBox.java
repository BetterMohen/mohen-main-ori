package com.tianshaokai.jlatexmath.core;

import android.graphics.Canvas;

/* JADX INFO: loaded from: classes2.dex */
public class ReflectBox extends Box {
    private Box box;

    public ReflectBox(Box b) {
        this.box = b;
        this.width = b.width;
        this.height = b.height;
        this.depth = b.depth;
        this.shift = b.shift;
    }

    @Override // com.tianshaokai.jlatexmath.core.Box
    public void draw(Canvas g2, float x, float y) {
        drawDebug(g2, x, y);
        g2.translate(x, y);
        g2.scale(-1.0f, 1.0f);
        this.box.draw(g2, -this.width, 0.0f);
        g2.scale(-1.0f, 1.0f);
        g2.translate(-x, -y);
    }

    @Override // com.tianshaokai.jlatexmath.core.Box
    public int getLastFontId() {
        return this.box.getLastFontId();
    }
}
