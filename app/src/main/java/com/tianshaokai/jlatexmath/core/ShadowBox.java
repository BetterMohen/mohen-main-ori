package com.tianshaokai.jlatexmath.core;

import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes2.dex */
public class ShadowBox extends FramedBox {
    private float shadowRule;

    public ShadowBox(FramedBox fbox, float shadowRule) {
        super(fbox.box, fbox.thickness, fbox.space);
        this.shadowRule = shadowRule;
        this.depth += shadowRule;
        this.width += shadowRule;
    }

    @Override // com.tianshaokai.jlatexmath.core.FramedBox, com.tianshaokai.jlatexmath.core.Box
    public void draw(Canvas g2, float x, float y) {
        float f = this.thickness / 2.0f;
        this.box.draw(g2, x + this.space + this.thickness, y);
        Paint paint = AjLatexMath.getPaint();
        float strokeWidth = paint.getStrokeWidth();
        int color = paint.getColor();
        Paint.Style style = paint.getStyle();
        paint.setStrokeWidth(this.thickness);
        paint.setStyle(Paint.Style.STROKE);
        float f2 = x + f;
        g2.drawRect(f2, (y - this.height) + f, ((this.width + f2) - this.shadowRule) - this.thickness, (((y + f) + this.depth) - this.shadowRule) - this.thickness, paint);
        paint.setStyle(Paint.Style.FILL);
        g2.drawRect((x + this.shadowRule) - 0.0f, ((this.depth + y) - this.shadowRule) - 0.0f, this.width + (x - 0.0f), (this.depth + y) - 0.0f, paint);
        g2.drawRect(((x + this.width) - this.shadowRule) - 0.0f, (y - this.height) + f + this.shadowRule, (x + this.width) - 0.0f, ((y + this.shadowRule) + this.depth) - (this.shadowRule * 2.0f), paint);
        paint.setColor(color);
        paint.setStrokeWidth(strokeWidth);
        paint.setStyle(style);
        paint.clearShadowLayer();
    }

    @Override // com.tianshaokai.jlatexmath.core.FramedBox, com.tianshaokai.jlatexmath.core.Box
    public int getLastFontId() {
        return this.box.getLastFontId();
    }
}
