package com.mohen.ink;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes2.dex */
public class InkBackgroundBitmap {
    private static final int DEFAULT_COLOR = Color.parseColor("#a3ca8a");
    private static final float DEFAULT_STROKE_WIDTH = 2.0f;

    public static Bitmap line(int i, int i2, int i3, float f) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setPathEffect(null);
        paint.setColor(i3);
        paint.setStrokeWidth(f);
        int i4 = (i2 - 10) / 40;
        for (int i5 = 0; i5 <= i4; i5++) {
            float f2 = (i5 * 40) + 10;
            canvas.drawLine(0.0f, f2, i, f2, paint);
        }
        return bitmapCreateBitmap;
    }

    public static Bitmap line(int i, int i2) {
        return line(i, i2, DEFAULT_COLOR, 2.0f);
    }

    public static Bitmap english(int i, int i2, int i3, float f) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setPathEffect(null);
        paint.setColor(i3);
        paint.setStrokeWidth(f);
        int i4 = (i2 - 10) / 90;
        for (int i5 = 0; i5 <= i4; i5++) {
            int i6 = i5 * 90;
            float f2 = 10 + i6;
            float f3 = i;
            canvas.drawLine(0.0f, f2, f3, f2, paint);
            float f4 = 30 + i6;
            canvas.drawLine(0.0f, f4, f3, f4, paint);
            float f5 = 50 + i6;
            canvas.drawLine(0.0f, f5, f3, f5, paint);
            float f6 = 70 + i6;
            canvas.drawLine(0.0f, f6, f3, f6, paint);
        }
        return bitmapCreateBitmap;
    }

    public static Bitmap english(int i, int i2) {
        return english(i, i2, DEFAULT_COLOR, 2.0f);
    }

    public static Bitmap rectangle(int i, int i2, int i3, float f) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setPathEffect(null);
        paint.setColor(i3);
        paint.setStrokeWidth(f);
        int i4 = (i - 20) / 60;
        int i5 = (i2 - 20) / 60;
        for (int i6 = 0; i6 <= i5; i6++) {
            float f2 = (i6 * 60) + 10;
            canvas.drawLine(10, f2, (i4 * 60) + 10, f2, paint);
        }
        for (int i7 = 0; i7 <= i4; i7++) {
            float f3 = (i7 * 60) + 10;
            canvas.drawLine(f3, 10, f3, (i5 * 60) + 10, paint);
        }
        return bitmapCreateBitmap;
    }

    public static Bitmap rectangle(int i, int i2) {
        return rectangle(i, i2, DEFAULT_COLOR, 2.0f);
    }

    public static Bitmap matts(int i, int i2, int i3, float f) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setPathEffect(null);
        paint.setColor(i3);
        paint.setStrokeWidth(f);
        int i4 = (i - 20) / 56;
        int i5 = (i2 - 20) / 56;
        for (int i6 = 0; i6 <= i5; i6++) {
            float f2 = (i6 * 56) + 10;
            canvas.drawLine(10, f2, (i4 * 56) + 10, f2, paint);
        }
        for (int i7 = 0; i7 <= i4; i7++) {
            float f3 = (i7 * 56) + 10;
            canvas.drawLine(f3, 10, f3, (i5 * 56) + 10, paint);
        }
        paint.setPathEffect(new DashPathEffect(new float[]{5.0f, 5.0f, 5.0f, 5.0f}, 1.0f));
        for (int i8 = 0; i8 < i5; i8++) {
            float f4 = (i8 * 56) + 10 + 28;
            canvas.drawLine(10, f4, (i4 * 56) + 10, f4, paint);
        }
        for (int i9 = 0; i9 < i4; i9++) {
            float f5 = (i9 * 56) + 10 + 28;
            canvas.drawLine(f5, 10, f5, (i5 * 56) + 10, paint);
        }
        return bitmapCreateBitmap;
    }

    public static Bitmap matts(int i, int i2) {
        return matts(i, i2, DEFAULT_COLOR, 2.0f);
    }
}
