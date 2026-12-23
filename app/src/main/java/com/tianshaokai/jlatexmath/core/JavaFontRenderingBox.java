package com.tianshaokai.jlatexmath.core;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import java.awt.font.TextAttribute;

/* JADX INFO: loaded from: classes2.dex */
public class JavaFontRenderingBox extends Box {
    private static TextAttribute KERNING;
    private static Integer KERNING_ON;
    private static TextAttribute LIGATURES;
    private static Integer LIGATURES_ON;
    private static Typeface font = Typeface.DEFAULT;
    private float size;
    private String str;

    @Override // com.tianshaokai.jlatexmath.core.Box
    public int getLastFontId() {
        return 0;
    }

    static {
        try {
            KERNING = (TextAttribute) TextAttribute.class.getField("KERNING").get(TextAttribute.class);
            KERNING_ON = (Integer) TextAttribute.class.getField("KERNING_ON").get(TextAttribute.class);
            LIGATURES = (TextAttribute) TextAttribute.class.getField("LIGATURES").get(TextAttribute.class);
            LIGATURES_ON = (Integer) TextAttribute.class.getField("LIGATURES_ON").get(TextAttribute.class);
        } catch (Exception unused) {
        }
    }

    public JavaFontRenderingBox(String str, int type, float size, Typeface f, boolean kerning) {
        this.str = str;
        this.size = size;
        Paint paint = new Paint();
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        this.height = ((-rect.top) * size) / 2.0f;
        this.depth = ((rect.height() * size) / 2.0f) - this.height;
        this.width = (((rect.width() + rect.right) + 0.4f) * size) / 4.0f;
        System.out.println(" width=" + this.width + " height=" + this.height + " text=" + str);
    }

    public JavaFontRenderingBox(String str, int type, float size) {
        this(str, type, size, font, true);
    }

    public static void setFont(String name) {
        font = Typeface.createFromAsset(AjLatexMath.getAssetManager(), name);
    }

    @Override // com.tianshaokai.jlatexmath.core.Box
    public void draw(Canvas g2, float x, float y) {
        drawDebug(g2, x, y);
        Paint paint = new Paint();
        float strokeWidth = paint.getStrokeWidth();
        Paint.Style style = paint.getStyle();
        Typeface typeface = paint.getTypeface();
        paint.setStrokeWidth(0.0f);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setTypeface(font);
        g2.save();
        g2.translate(x, y);
        float f = this.size;
        g2.scale(f * 0.5f, f * 0.5f);
        g2.drawText(this.str, 0.0f, 0.0f, paint);
        g2.restore();
        paint.setStyle(style);
        paint.setStrokeWidth(strokeWidth);
        paint.setTypeface(typeface);
    }
}
