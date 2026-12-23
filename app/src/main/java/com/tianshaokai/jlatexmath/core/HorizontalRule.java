package com.tianshaokai.jlatexmath.core;

import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes2.dex */
public class HorizontalRule extends Box {
    private Integer color;
    private float speShift;

    @Override // com.tianshaokai.jlatexmath.core.Box
    public int getLastFontId() {
        return -1;
    }

    public HorizontalRule(float thickness, float width, float s) {
        this.color = null;
        this.speShift = 0.0f;
        this.height = thickness;
        this.width = width;
        this.shift = s;
    }

    public HorizontalRule(float thickness, float width, float s, boolean trueShift) {
        this.color = null;
        this.speShift = 0.0f;
        this.height = thickness;
        this.width = width;
        if (trueShift) {
            this.shift = s;
        } else {
            this.shift = 0.0f;
            this.speShift = s;
        }
    }

    public HorizontalRule(float thickness, float width, float s, Integer c) {
        this.color = null;
        this.speShift = 0.0f;
        this.height = thickness;
        this.width = width;
        this.color = c;
        this.shift = s;
    }

    @Override // com.tianshaokai.jlatexmath.core.Box
    public void draw(Canvas g2, float x, float y) {
        Paint paint = AjLatexMath.getPaint();
        Paint.Style style = paint.getStyle();
        float strokeWidth = paint.getStrokeWidth();
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeWidth(0.0f);
        int color = paint.getColor();
        Integer num = this.color;
        if (num != null) {
            paint.setColor(num.intValue());
        }
        if (this.speShift == 0.0f) {
            g2.drawRect(x, y - this.height, x + this.width, y, paint);
        } else {
            g2.drawRect(x, (y - this.height) + this.speShift, x + this.width, y + this.speShift, paint);
        }
        paint.setColor(color);
        paint.setStyle(style);
        paint.setStrokeWidth(strokeWidth);
    }
}
