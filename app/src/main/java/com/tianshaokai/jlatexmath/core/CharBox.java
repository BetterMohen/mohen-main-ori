package com.tianshaokai.jlatexmath.core;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;

/* JADX INFO: loaded from: classes2.dex */
public class CharBox extends Box {
    private final char[] arr = new char[1];

    /* JADX INFO: renamed from: cf */
    private final CharFont f681cf;
    private final float size;

    public CharBox(Char c) {
        this.f681cf = c.getCharFont();
        this.size = c.getMetrics().getSize();
        this.width = c.getWidth();
        this.height = c.getHeight();
        this.depth = c.getDepth();
    }

    @Override // com.tianshaokai.jlatexmath.core.Box
    public void draw(Canvas g2, float x, float y) {
        drawDebug(g2, x, y);
        g2.save();
        g2.translate(x, y);
        Typeface font = FontInfo.getFont(this.f681cf.fontId);
        float f = this.size;
        if (f != 1.0f) {
            g2.scale(f, f);
        }
        Paint paint = AjLatexMath.getPaint();
        paint.setTextSize(TeXFormula.PIXELS_PER_POINT);
        paint.setTypeface(font);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(0.0f);
        this.arr[0] = this.f681cf.f682c;
        g2.drawText(this.arr, 0, 1, 0.0f, 0.0f, paint);
        g2.restore();
    }

    @Override // com.tianshaokai.jlatexmath.core.Box
    public int getLastFontId() {
        return this.f681cf.fontId;
    }

    public String toString() {
        return super.toString() + LatexConstant.EQUAL + this.f681cf.f682c;
    }
}
