package com.tianshaokai.jlatexmath.core;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes2.dex */
public class OvalBox extends FramedBox {
    private float shadowRule;

    public OvalBox(FramedBox fbox) {
        super(fbox.box, fbox.thickness, fbox.space);
    }

    @Override // com.tianshaokai.jlatexmath.core.FramedBox, com.tianshaokai.jlatexmath.core.Box
    public void draw(Canvas g2, float x, float y) {
        this.box.draw(g2, this.space + x + this.thickness, y);
        Paint paint = AjLatexMath.getPaint();
        float strokeWidth = paint.getStrokeWidth();
        paint.setStrokeWidth(this.thickness);
        Paint.Style style = paint.getStyle();
        paint.setStyle(Paint.Style.STROKE);
        float f = this.thickness / 2.0f;
        float fMin = Math.min(this.width - this.thickness, (this.height + this.depth) - this.thickness) * 0.5f;
        float f2 = x + f;
        g2.drawRoundRect(new RectF(f2, (y - this.height) + f, (this.width + f2) - this.thickness, ((((y - this.height) + f) + this.height) + this.depth) - this.thickness), fMin, fMin, paint);
        paint.setStrokeWidth(strokeWidth);
        paint.setStyle(style);
    }

    @Override // com.tianshaokai.jlatexmath.core.FramedBox, com.tianshaokai.jlatexmath.core.Box
    public int getLastFontId() {
        return this.box.getLastFontId();
    }
}
