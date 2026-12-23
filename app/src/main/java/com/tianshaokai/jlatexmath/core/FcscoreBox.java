package com.tianshaokai.jlatexmath.core;

import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes2.dex */
public class FcscoreBox extends Box {

    /* JADX INFO: renamed from: N */
    private int f687N;
    private float space;
    private boolean strike;
    private float thickness;

    @Override // com.tianshaokai.jlatexmath.core.Box
    public int getLastFontId() {
        return -1;
    }

    public FcscoreBox(int N, float h, float thickness, float space, boolean strike) {
        this.f687N = N;
        this.width = (N * (thickness + space)) + (2.0f * space);
        this.height = h;
        this.depth = 0.0f;
        this.strike = strike;
        this.space = space;
        this.thickness = thickness;
    }

    @Override // com.tianshaokai.jlatexmath.core.Box
    public void draw(Canvas g2, float x, float y) {
        Paint paint = AjLatexMath.getPaint();
        float strokeWidth = paint.getStrokeWidth();
        Paint.Style style = paint.getStyle();
        paint.setStrokeWidth(this.thickness * 1.0f);
        paint.setStyle(Paint.Style.STROKE);
        float f = this.thickness;
        float f2 = f / 2.0f;
        float f3 = this.space;
        int iRound = Math.round((f3 + f) * 1.0f);
        float f4 = ((x + f3) * 1.0f) + ((f3 / 2.0f) * 1.0f);
        for (int i = 0; i < this.f687N; i++) {
            float f5 = f4 + (f2 * 1.0f);
            g2.drawLine(f5, (y - this.height) * 1.0f, f5, y * 1.0f, paint);
            f4 += iRound;
        }
        if (this.strike) {
            g2.drawLine((x + this.space) * 1.0f, (y - (this.height / 2.0f)) * 1.0f, f4 - ((this.space * 1.0f) / 2.0f), (y - (this.height / 2.0f)) * 1.0f, paint);
        }
        paint.setStrokeWidth(strokeWidth);
        paint.setStyle(style);
    }
}
