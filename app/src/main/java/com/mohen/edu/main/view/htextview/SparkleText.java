package com.mohen.edu.main.view.htextview;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import com.mohen.edu.main.R;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public class SparkleText extends HText {
    private Paint backPaint;
    private Bitmap sparkBitmap;
    float progress = 0.0f;
    float charTime = 400.0f;
    int mostCount = 20;
    float upDistance = 0.0f;

    @Override // com.mohen.edu.main.view.htextview.HText
    protected void initVariables() {
        Paint paint = new Paint(1);
        this.backPaint = paint;
        paint.setColor(((ColorDrawable) this.mHTextView.getBackground()).getColor());
        this.backPaint.setStyle(Paint.Style.FILL);
        this.sparkBitmap = BitmapFactory.decodeResource(this.mHTextView.getResources(), R.drawable.sparkle);
    }

    @Override // com.mohen.edu.main.view.htextview.HText
    protected void animateStart(CharSequence charSequence) {
        int length = this.mText.length();
        if (length <= 0) {
            length = 1;
        }
        float f = this.charTime;
        long j = (long) (f + ((f / this.mostCount) * (length - 1)));
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, j).setDuration(j);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.mohen.edu.main.view.htextview.SparkleText.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue instanceof Float) {
                    SparkleText.this.progress = ((Float) animatedValue).floatValue();
                    SparkleText.this.mHTextView.invalidate();
                }
            }
        });
        duration.start();
    }

    @Override // com.mohen.edu.main.view.htextview.HText
    protected void animatePrepare(CharSequence charSequence) {
        Rect rect = new Rect();
        this.mPaint.getTextBounds(this.mText.toString(), 0, this.mText.length(), rect);
        this.upDistance = rect.height();
    }

    @Override // com.mohen.edu.main.view.htextview.HText
    protected void drawFrame(Canvas canvas) {
        char c;
        float f = this.startX;
        float f2 = this.oldStartX;
        int iMax = Math.max(this.mText.length(), this.mOldText.length());
        float f3 = this.progress;
        float f4 = this.charTime;
        float length = f3 / (f4 + ((f4 / this.mostCount) * (this.mText.length() - 1)));
        this.mPaint.setAlpha(255);
        this.mPaint.setTextSize(this.mTextSize);
        for (int i = 0; i < iMax; i++) {
            if (i < this.mText.length()) {
                if (!CharacterUtils.stayHere(i, this.differentList)) {
                    float fMeasureText = this.mPaint.measureText(this.mText.charAt(i) + "");
                    canvas.drawText(this.mText.charAt(i) + "", 0, 1, f, this.startY, this.mPaint);
                    if (length < 1.0f) {
                        drawSparkle(canvas, f, this.startY - ((1.0f - length) * this.upDistance), fMeasureText);
                    }
                    canvas.drawRect(f, (this.startY * 1.2f) - ((1.0f - length) * (this.upDistance + (this.startY * 0.2f))), f + this.gaps[i], this.startY * 1.2f, this.backPaint);
                }
                f += this.gaps[i];
            }
            if (i < this.mOldText.length()) {
                float f5 = this.progress;
                float f6 = this.charTime;
                float length2 = f5 / (f6 + ((f6 / this.mostCount) * (this.mText.length() - 1)));
                this.mOldPaint.setTextSize(this.mTextSize);
                int iNeedMove = CharacterUtils.needMove(i, this.differentList);
                if (iNeedMove != -1) {
                    this.mOldPaint.setAlpha(255);
                    float f7 = length2 * 2.0f;
                    c = 255;
                    canvas.drawText(this.mOldText.charAt(i) + "", 0, 1, CharacterUtils.getOffset(i, iNeedMove, f7 > 1.0f ? 1.0f : f7, this.startX, this.oldStartX, this.gaps, this.oldGaps), this.startY, this.mOldPaint);
                } else {
                    c = 255;
                    float f8 = length2 * 3.5f;
                    if (f8 > 1.0f) {
                        f8 = 1.0f;
                    }
                    this.mOldPaint.setAlpha((int) ((1.0f - f8) * 255.0f));
                    canvas.drawText(this.mOldText.charAt(i) + "", 0, 1, f2, this.startY, this.mOldPaint);
                }
                f2 += this.oldGaps[i];
            } else {
                c = 255;
            }
        }
    }

    private void drawSparkle(Canvas canvas, float f, float f2, float f3) {
        Random random = new Random();
        for (int i = 0; i < 8; i++) {
            canvas.drawBitmap(getRandomSpark(random), (float) (((double) f) + (random.nextDouble() * ((double) f3))), (float) (((double) f2) - (random.nextGaussian() * Math.sqrt(this.upDistance))), this.mPaint);
        }
    }

    private Bitmap getRandomSpark(Random random) {
        int iNextInt = random.nextInt(12) + 1;
        return Bitmap.createScaledBitmap(this.sparkBitmap, iNextInt, iNextInt, false);
    }
}
