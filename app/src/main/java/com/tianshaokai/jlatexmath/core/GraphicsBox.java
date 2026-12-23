package com.tianshaokai.jlatexmath.core;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes2.dex */
public class GraphicsBox extends Box {
    public static final int BICUBIC = 2;
    public static final int BILINEAR = 0;
    public static final int NEAREST_NEIGHBOR = 1;
    private Bitmap image;
    private Object interp;
    private float scl;

    @Override // com.tianshaokai.jlatexmath.core.Box
    public int getLastFontId() {
        return 0;
    }

    public GraphicsBox(Bitmap image, float width, float height, float size, int interpolation) {
        this.image = image;
        this.width = width;
        this.height = height;
        this.scl = 1.0f / size;
        this.depth = 0.0f;
        this.shift = 0.0f;
    }

    @Override // com.tianshaokai.jlatexmath.core.Box
    public void draw(Canvas g2, float x, float y) {
        g2.save();
        g2.translate(x, y - this.height);
        float f = this.scl;
        g2.scale(f, f);
        g2.drawBitmap(this.image, 0.0f, 0.0f, (Paint) null);
        this.image.recycle();
        g2.restore();
    }
}
