package com.tianshaokai.jlatexmath.core;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import com.alibaba.fastjson.asm.Opcodes;

/* JADX INFO: loaded from: classes2.dex */
public class GeoGebraLogoBox extends Box {
    private static final Integer gray = Integer.valueOf(Color.rgb(102, 102, 102));
    private static final Integer blue = Integer.valueOf(Color.rgb(Opcodes.IFEQ, Opcodes.IFEQ, 255));

    @Override // com.tianshaokai.jlatexmath.core.Box
    public int getLastFontId() {
        return 0;
    }

    public GeoGebraLogoBox(float w, float h) {
        this.depth = 0.0f;
        this.height = h;
        this.width = w;
        this.shift = 0.0f;
    }

    @Override // com.tianshaokai.jlatexmath.core.Box
    public void draw(Canvas g2, float x, float y) {
        g2.save();
        Paint paint = AjLatexMath.getPaint();
        int color = paint.getColor();
        Paint.Style style = paint.getStyle();
        float strokeWidth = paint.getStrokeWidth();
        g2.translate(x + ((this.height * 0.25f) / 2.15f), y - (this.height * 0.81395346f));
        paint.setColor(gray.intValue());
        paint.setStrokeWidth(3.8f);
        g2.scale((this.height * 0.05f) / 2.15f, (this.height * 0.05f) / 2.15f);
        g2.rotate((float) Math.toDegrees(-0.4537856055185257d), 20.5f, 17.5f);
        g2.drawArc(new RectF(0.0f, 0.0f, 43.0f, 32.0f), 0.0f, 360.0f, false, paint);
        g2.rotate((float) Math.toDegrees(0.4537856055185257d), 20.5f, 17.5f);
        paint.setStyle(Paint.Style.STROKE);
        drawCircle(paint, g2, 16.0f, -5.0f);
        drawCircle(paint, g2, -1.0f, 7.0f);
        drawCircle(paint, g2, 5.0f, 28.0f);
        drawCircle(paint, g2, 27.0f, 24.0f);
        drawCircle(paint, g2, 36.0f, 3.0f);
        paint.setColor(color);
        paint.setStyle(style);
        paint.setStrokeWidth(strokeWidth);
        g2.restore();
    }

    private static void drawCircle(Paint st, Canvas g2, float x, float y) {
        st.setColor(blue.intValue());
        g2.translate(x, y);
        g2.drawCircle(0.0f, 0.0f, 8.0f, st);
        st.setColor(-16777216);
        st.setStyle(Paint.Style.STROKE);
        g2.drawCircle(0.0f, 0.0f, 8.0f, st);
        g2.translate(-x, -y);
    }
}
