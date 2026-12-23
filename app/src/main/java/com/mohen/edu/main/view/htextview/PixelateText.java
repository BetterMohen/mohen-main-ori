package com.mohen.edu.main.view.htextview;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.core.view.MotionEventCompat;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PixelateText implements IHText {
    public static final int SCALE = 8;
    private Bitmap bitmap;
    HTextView mHTextView;
    private CharSequence mOldText;
    private CharSequence mText;
    private Matrix matrix;
    private DisplayMetrics metrics;
    Paint oldPaint;
    Paint paint;
    private Canvas pixCanvas;
    private Paint pixPaint;
    private float textSize;
    float progress = 0.0f;
    float charTime = 2000.0f;
    int mostCount = 20;
    private float[] gaps = new float[100];
    private float[] oldGaps = new float[100];
    private List<CharacterDiffResult> differentList = new ArrayList();
    private float oldStartX = 0.0f;
    private float startX = 0.0f;
    private float startY = 0.0f;

    public static Bitmap fastBlur(Bitmap bitmap, float f) {
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, bitmap.getWidth() / 8, bitmap.getHeight() / 8, false);
        int i = (int) f;
        if (i < 1) {
            return null;
        }
        int width = bitmapCreateScaledBitmap.getWidth();
        int height = bitmapCreateScaledBitmap.getHeight();
        int i2 = width * height;
        int[] iArr = new int[i2];
        bitmapCreateScaledBitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int i3 = width - 1;
        int i4 = height - 1;
        int i5 = i + i + 1;
        int[] iArr2 = new int[i2];
        int[] iArr3 = new int[i2];
        int[] iArr4 = new int[i2];
        int[] iArr5 = new int[Math.max(width, height)];
        int i6 = (i5 + 1) >> 1;
        int i7 = i6 * i6;
        int i8 = i7 * 256;
        int[] iArr6 = new int[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            iArr6[i9] = i9 / i7;
        }
        int[][] iArr7 = (int[][]) Array.newInstance((Class<?>) int.class, i5, 3);
        int i10 = i + 1;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < height) {
            Bitmap bitmap2 = bitmapCreateScaledBitmap;
            int i14 = -i;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 0;
            while (i14 <= i) {
                int i24 = i4;
                int i25 = height;
                int i26 = iArr[i12 + Math.min(i3, Math.max(i14, 0))];
                int[] iArr8 = iArr7[i14 + i];
                iArr8[0] = (i26 & 16711680) >> 16;
                iArr8[1] = (i26 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                iArr8[2] = i26 & 255;
                int iAbs = i10 - Math.abs(i14);
                i15 += iArr8[0] * iAbs;
                i16 += iArr8[1] * iAbs;
                i17 += iArr8[2] * iAbs;
                if (i14 > 0) {
                    i21 += iArr8[0];
                    i22 += iArr8[1];
                    i23 += iArr8[2];
                } else {
                    i18 += iArr8[0];
                    i19 += iArr8[1];
                    i20 += iArr8[2];
                }
                i14++;
                height = i25;
                i4 = i24;
            }
            int i27 = i4;
            int i28 = height;
            int i29 = i;
            int i30 = 0;
            while (i30 < width) {
                iArr2[i12] = iArr6[i15];
                iArr3[i12] = iArr6[i16];
                iArr4[i12] = iArr6[i17];
                int i31 = i15 - i18;
                int i32 = i16 - i19;
                int i33 = i17 - i20;
                int[] iArr9 = iArr7[((i29 - i) + i5) % i5];
                int i34 = i18 - iArr9[0];
                int i35 = i19 - iArr9[1];
                int i36 = i20 - iArr9[2];
                if (i11 == 0) {
                    iArr5[i30] = Math.min(i30 + i + 1, i3);
                }
                int i37 = iArr[i13 + iArr5[i30]];
                iArr9[0] = (i37 & 16711680) >> 16;
                iArr9[1] = (i37 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                iArr9[2] = i37 & 255;
                int i38 = i21 + iArr9[0];
                int i39 = i22 + iArr9[1];
                int i40 = i23 + iArr9[2];
                i15 = i31 + i38;
                i16 = i32 + i39;
                i17 = i33 + i40;
                i29 = (i29 + 1) % i5;
                int[] iArr10 = iArr7[i29 % i5];
                i18 = i34 + iArr10[0];
                i19 = i35 + iArr10[1];
                i20 = i36 + iArr10[2];
                i21 = i38 - iArr10[0];
                i22 = i39 - iArr10[1];
                i23 = i40 - iArr10[2];
                i12++;
                i30++;
                iArr6 = iArr6;
            }
            i13 += width;
            i11++;
            bitmapCreateScaledBitmap = bitmap2;
            height = i28;
            i4 = i27;
        }
        Bitmap bitmap3 = bitmapCreateScaledBitmap;
        int[] iArr11 = iArr6;
        int i41 = i4;
        int i42 = height;
        int i43 = 0;
        while (i43 < width) {
            int i44 = -i;
            int i45 = i44 * width;
            int i46 = 0;
            int i47 = 0;
            int i48 = 0;
            int i49 = 0;
            int i50 = 0;
            int i51 = 0;
            int i52 = 0;
            int i53 = 0;
            int i54 = 0;
            while (i44 <= i) {
                int[] iArr12 = iArr5;
                int iMax = Math.max(0, i45) + i43;
                int[] iArr13 = iArr7[i44 + i];
                iArr13[0] = iArr2[iMax];
                iArr13[1] = iArr3[iMax];
                iArr13[2] = iArr4[iMax];
                int iAbs2 = i10 - Math.abs(i44);
                i46 += iArr2[iMax] * iAbs2;
                i47 += iArr3[iMax] * iAbs2;
                i48 += iArr4[iMax] * iAbs2;
                if (i44 > 0) {
                    i52 += iArr13[0];
                    i53 += iArr13[1];
                    i54 += iArr13[2];
                } else {
                    i49 += iArr13[0];
                    i50 += iArr13[1];
                    i51 += iArr13[2];
                }
                int i55 = i41;
                if (i44 < i55) {
                    i45 += width;
                }
                i44++;
                i41 = i55;
                iArr5 = iArr12;
            }
            int[] iArr14 = iArr5;
            int i56 = i41;
            int i57 = i43;
            int i58 = i;
            int i59 = i42;
            int i60 = 0;
            while (i60 < i59) {
                iArr[i57] = (iArr[i57] & (-16777216)) | (iArr11[i46] << 16) | (iArr11[i47] << 8) | iArr11[i48];
                int i61 = i46 - i49;
                int i62 = i47 - i50;
                int i63 = i48 - i51;
                int[] iArr15 = iArr7[((i58 - i) + i5) % i5];
                int i64 = i49 - iArr15[0];
                int i65 = i50 - iArr15[1];
                int i66 = i51 - iArr15[2];
                int i67 = i;
                if (i43 == 0) {
                    iArr14[i60] = Math.min(i60 + i10, i56) * width;
                }
                int i68 = iArr14[i60] + i43;
                iArr15[0] = iArr2[i68];
                iArr15[1] = iArr3[i68];
                iArr15[2] = iArr4[i68];
                int i69 = i52 + iArr15[0];
                int i70 = i53 + iArr15[1];
                int i71 = i54 + iArr15[2];
                i46 = i61 + i69;
                i47 = i62 + i70;
                i48 = i63 + i71;
                i58 = (i58 + 1) % i5;
                int[] iArr16 = iArr7[i58];
                i49 = i64 + iArr16[0];
                i50 = i65 + iArr16[1];
                i51 = i66 + iArr16[2];
                i52 = i69 - iArr16[0];
                i53 = i70 - iArr16[1];
                i54 = i71 - iArr16[2];
                i57 += width;
                i60++;
                i = i67;
            }
            i43++;
            i42 = i59;
            i41 = i56;
            iArr5 = iArr14;
        }
        bitmap3.setPixels(iArr, 0, width, 0, 0, width, i42);
        return bitmap3;
    }

    @Override // com.mohen.edu.main.view.htextview.IHText
    public void init(HTextView hTextView, AttributeSet attributeSet, int i) {
        this.mHTextView = hTextView;
        this.mText = "";
        this.mOldText = "";
        Paint paint = new Paint(1);
        this.paint = paint;
        paint.setColor(-16777216);
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setTypeface(hTextView.getTypeface());
        Paint paint2 = new Paint(1);
        this.oldPaint = paint2;
        paint2.setColor(-16777216);
        this.oldPaint.setStyle(Paint.Style.FILL);
        this.oldPaint.setTypeface(hTextView.getTypeface());
        Paint paint3 = new Paint(1);
        this.pixPaint = paint3;
        paint3.setColor(-16777216);
        this.pixPaint.setStyle(Paint.Style.FILL);
        this.metrics = new DisplayMetrics();
        ((WindowManager) hTextView.getContext().getSystemService("window")).getDefaultDisplay().getMetrics(this.metrics);
        this.textSize = hTextView.getTextSize();
        this.bitmap = Bitmap.createBitmap(700, 200, Bitmap.Config.ARGB_4444);
        this.matrix = new Matrix();
        this.pixCanvas = new Canvas(this.bitmap);
    }

    @Override // com.mohen.edu.main.view.htextview.IHText
    public void reset(CharSequence charSequence) {
        this.progress = 1.0f;
        calc();
        this.mHTextView.invalidate();
    }

    @Override // com.mohen.edu.main.view.htextview.IHText
    public void animateText(CharSequence charSequence) {
        this.mOldText = this.mText;
        this.mText = charSequence;
        calc();
        int length = this.mText.length();
        if (length <= 0) {
            length = 1;
        }
        float f = this.charTime;
        long j = (long) (f + ((f / this.mostCount) * (length - 1)));
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, j).setDuration(j);
        duration.setInterpolator(new AccelerateDecelerateInterpolator());
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.mohen.edu.main.view.htextview.PixelateText.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                PixelateText.this.progress = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                PixelateText.this.mHTextView.invalidate();
            }
        });
        duration.start();
    }

    @Override // com.mohen.edu.main.view.htextview.IHText
    public void onDraw(Canvas canvas) {
        float f = this.startX;
        float f2 = this.oldStartX;
        float f3 = this.progress;
        float f4 = this.charTime;
        float length = f3 / (f4 + ((f4 / this.mostCount) * (this.mText.length() - 1)));
        int i = (int) (length * 255.0f);
        int i2 = (int) ((1.0f - length) * 255.0f);
        if (i > 255) {
            i = 255;
        }
        if (i < 0) {
            i = 0;
        }
        if (i2 > 255) {
            i2 = 255;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        this.oldPaint.setAlpha(i2);
        this.paint.setAlpha(i);
        this.pixCanvas.drawColor(-1);
        Canvas canvas2 = this.pixCanvas;
        CharSequence charSequence = this.mOldText;
        canvas2.drawText(charSequence, 0, charSequence.length(), f2, this.startY, this.oldPaint);
        Canvas canvas3 = this.pixCanvas;
        CharSequence charSequence2 = this.mText;
        canvas3.drawText(charSequence2, 0, charSequence2.length(), f, this.startY, this.paint);
        new Rect(0, 0, 700, 200);
        canvas.drawBitmap(this.bitmap, this.matrix, this.pixPaint);
    }

    private void calc() {
        float textSize = this.mHTextView.getTextSize();
        this.textSize = textSize;
        this.paint.setTextSize(textSize);
        for (int i = 0; i < this.mText.length(); i++) {
            this.gaps[i] = this.paint.measureText(this.mText.charAt(i) + "");
        }
        this.oldPaint.setTextSize(this.textSize);
        for (int i2 = 0; i2 < this.mOldText.length(); i2++) {
            this.oldGaps[i2] = this.oldPaint.measureText(this.mOldText.charAt(i2) + "");
        }
        this.oldStartX = (this.mHTextView.getWidth() - this.oldPaint.measureText(this.mOldText.toString())) / 2.0f;
        this.startX = (this.mHTextView.getWidth() - this.paint.measureText(this.mText.toString())) / 2.0f;
        this.startY = (int) ((this.mHTextView.getHeight() / 2) - ((this.paint.descent() + this.paint.ascent()) / 2.0f));
        this.differentList.clear();
        this.differentList.addAll(CharacterUtils.diff(this.mOldText, this.mText));
        this.oldPaint.setTextSize(this.textSize);
    }
}
