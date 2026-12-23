package com.tianshaokai.jlatexmath.core;

import android.graphics.Canvas;

/* JADX INFO: loaded from: classes2.dex */
public class ScaleBox extends Box {
    private Box box;
    private float factor;
    private double xscl;
    private double yscl;

    public ScaleBox(Box b, double xscl, double yscl) {
        float f;
        double d;
        float f2;
        double d2;
        this.factor = 1.0f;
        this.box = b;
        this.xscl = (Double.isNaN(xscl) || Double.isInfinite(xscl)) ? 0.0d : xscl;
        this.yscl = (Double.isNaN(yscl) || Double.isInfinite(yscl)) ? 0.0d : yscl;
        this.width = b.width * ((float) Math.abs(this.xscl));
        if (this.yscl > 0.0d) {
            f = b.height;
            d = this.yscl;
        } else {
            f = -b.depth;
            d = this.yscl;
        }
        this.height = f * ((float) d);
        if (this.yscl > 0.0d) {
            f2 = b.depth;
            d2 = this.yscl;
        } else {
            f2 = -b.height;
            d2 = this.yscl;
        }
        this.depth = f2 * ((float) d2);
        this.shift = b.shift * ((float) this.yscl);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ScaleBox(Box b, float factor) {
        double d = factor;
        this(b, d, d);
        this.factor = factor;
    }

    @Override // com.tianshaokai.jlatexmath.core.Box
    public void draw(Canvas g2, float x, float y) {
        drawDebug(g2, x, y);
        double d = this.xscl;
        if (d == 0.0d || this.yscl == 0.0d) {
            return;
        }
        float f = d < 0.0d ? this.width : 0.0f;
        g2.translate(x + f, y);
        g2.scale((float) this.xscl, (float) this.yscl);
        this.box.draw(g2, 0.0f, 0.0f);
        g2.scale((float) (1.0d / this.xscl), (float) (1.0d / this.yscl));
        g2.translate((-x) - f, -y);
    }

    @Override // com.tianshaokai.jlatexmath.core.Box
    public int getLastFontId() {
        return this.box.getLastFontId();
    }
}
