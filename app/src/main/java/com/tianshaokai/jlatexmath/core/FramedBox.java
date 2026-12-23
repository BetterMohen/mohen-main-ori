package com.tianshaokai.jlatexmath.core;

import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes2.dex */
public class FramedBox extends Box {

    /* JADX INFO: renamed from: bg */
    private Integer f689bg;
    protected Box box;
    private Integer line;
    protected float space;
    protected float thickness;

    public FramedBox(Box box, float thickness, float space) {
        this.box = box;
        this.width = box.width + (thickness * 2.0f) + (2.0f * space);
        this.height = box.height + thickness + space;
        this.depth = box.depth + thickness + space;
        this.shift = box.shift;
        this.thickness = thickness;
        this.space = space;
    }

    public FramedBox(Box box, float thickness, float space, Integer line, Integer bg) {
        this(box, thickness, space);
        this.line = line;
        this.f689bg = bg;
    }

    @Override // com.tianshaokai.jlatexmath.core.Box
    public void draw(Canvas g2, float x, float y) {
        Paint paint = AjLatexMath.getPaint();
        float strokeWidth = paint.getStrokeWidth();
        Paint.Style style = paint.getStyle();
        int color = paint.getColor();
        paint.setStrokeWidth(this.thickness);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        float f = this.thickness / 2.0f;
        Integer num = this.f689bg;
        if (num != null) {
            paint.setColor(num.intValue());
            float f2 = x + f;
            g2.drawRect(f2, (y - this.height) + f, (this.width + f2) - this.thickness, ((y + f) + this.depth) - this.thickness, paint);
        }
        paint.setStyle(Paint.Style.STROKE);
        Integer num2 = this.line;
        if (num2 != null) {
            paint.setColor(num2.intValue());
            float f3 = x + f;
            g2.drawRect(f3, (y - this.height) + f, (this.width + f3) - this.thickness, ((f + y) + this.depth) - this.thickness, paint);
        } else {
            float f4 = x + f;
            g2.drawRect(f4, (y - this.height) + f, (this.width + f4) - this.thickness, ((f + y) + this.depth) - this.thickness, paint);
        }
        paint.setStrokeWidth(strokeWidth);
        paint.setStyle(style);
        this.box.draw(g2, x + this.space + this.thickness, y);
        paint.setColor(color);
    }

    @Override // com.tianshaokai.jlatexmath.core.Box
    public int getLastFontId() {
        return this.box.getLastFontId();
    }
}
