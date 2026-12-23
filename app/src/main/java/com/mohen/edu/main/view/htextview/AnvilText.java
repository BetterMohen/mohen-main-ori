package com.mohen.edu.main.view.htextview;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.animation.BounceInterpolator;

/* JADX INFO: loaded from: classes2.dex */
public class AnvilText extends HText {
    private Paint bitmapPaint;
    private float dstWidth;
    private Matrix mMatrix;
    private int mTextWidth;
    private float progress;
    private Bitmap[] smokes = new Bitmap[50];
    private float ANIMA_DURATION = 800.0f;
    private int mTextHeight = 0;

    @Override // com.mohen.edu.main.view.htextview.HText
    protected void initVariables() {
    }

    @Override // com.mohen.edu.main.view.htextview.HText
    protected void animateStart(CharSequence charSequence) {
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration((long) this.ANIMA_DURATION);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.mohen.edu.main.view.htextview.AnvilText.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                AnvilText.this.progress = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                AnvilText.this.mHTextView.invalidate();
            }
        });
        duration.start();
        if (this.smokes.length > 0) {
            this.mMatrix.reset();
            float f = this.mTextWidth * 1.2f;
            this.dstWidth = f;
            if (f < 404.0f) {
                this.dstWidth = 404.0f;
            }
            this.mMatrix.postScale(this.dstWidth / this.smokes[0].getWidth(), 1.0f);
        }
    }

    @Override // com.mohen.edu.main.view.htextview.HText
    protected void animatePrepare(CharSequence charSequence) {
        Rect rect = new Rect();
        this.mPaint.getTextBounds(this.mText.toString(), 0, this.mText.length(), rect);
        this.mTextHeight = rect.height();
        this.mTextWidth = rect.width();
    }

    @Override // com.mohen.edu.main.view.htextview.HText
    protected void drawFrame(Canvas canvas) {
        String str;
        float f = this.startX;
        float f2 = this.oldStartX;
        int iMax = Math.max(this.mText.length(), this.mOldText.length());
        float f3 = this.progress;
        boolean z = false;
        for (int i = 0; i < iMax; i++) {
            if (i < this.mOldText.length()) {
                this.mOldPaint.setTextSize(this.mTextSize);
                int iNeedMove = CharacterUtils.needMove(i, this.differentList);
                if (iNeedMove != -1) {
                    this.mOldPaint.setAlpha(255);
                    float f4 = f3 * 2.0f;
                    str = "";
                    canvas.drawText(this.mOldText.charAt(i) + str, 0, 1, CharacterUtils.getOffset(i, iNeedMove, f4 > 1.0f ? 1.0f : f4, this.startX, this.oldStartX, this.gaps, this.oldGaps), this.startY, this.mOldPaint);
                } else {
                    str = "";
                    float f5 = f3 * 2.0f;
                    if (f5 > 1.0f) {
                        f5 = 1.0f;
                    }
                    this.mOldPaint.setAlpha((int) ((1.0f - f5) * 255.0f));
                    canvas.drawText(this.mOldText.charAt(i) + str, 0, 1, f2, this.startY, this.mOldPaint);
                }
                f2 += this.oldGaps[i];
            } else {
                str = "";
            }
            if (i < this.mText.length()) {
                if (!CharacterUtils.stayHere(i, this.differentList)) {
                    float interpolation = new BounceInterpolator().getInterpolation(f3);
                    this.mPaint.setAlpha(255);
                    this.mPaint.setTextSize(this.mTextSize);
                    canvas.drawText(this.mText.charAt(i) + str, 0, 1, f + ((this.gaps[i] - this.mPaint.measureText(this.mText.charAt(i) + str)) / 2.0f), this.startY - (((1.0f - interpolation) * this.mTextHeight) * 2.0f), this.mPaint);
                    z = true;
                }
                f += this.gaps[i];
            }
        }
        if (f3 <= 0.3d || f3 >= 1.0f || !z) {
            return;
        }
        drawSmokes(canvas, this.startX + ((f - this.startX) / 2.0f), this.startY - 50.0f, f3);
    }

    private void drawSmokes(Canvas canvas, float f, float f2, float f3) {
        Bitmap[] bitmapArr = this.smokes;
        Bitmap bitmap = bitmapArr[0];
        int i = (int) (f3 * 50.0f);
        int i2 = i >= 0 ? i : 0;
        if (i2 >= 50) {
            i2 = 49;
        }
        try {
            bitmap = bitmapArr[i2];
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (bitmap != null) {
            canvas.translate((((float) this.mHTextView.getWidth()) - this.dstWidth) / 2.0f > 0.0f ? (this.mHTextView.getWidth() - this.dstWidth) / 2.0f : 0.0f, (this.mHTextView.getHeight() - bitmap.getHeight()) / 2);
            canvas.drawBitmap(bitmap, this.mMatrix, this.bitmapPaint);
        }
    }
}
