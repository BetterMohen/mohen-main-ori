package com.mohen.edu.main.view.htextview;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.mohen.edu.main.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public class BurnText implements IHText {
    Paint backPaint;
    HTextView mHTextView;
    private CharSequence mOldText;
    private CharSequence mText;
    private DisplayMetrics metrics;
    Paint oldPaint;
    Paint paint;
    private Bitmap sparkBitmap;
    private float textSize;
    float progress = 0.0f;
    float charTime = 5000.0f;
    int mostCount = 20;
    float upDistance = 0.0f;
    int textColor = -1;
    private float[] gaps = new float[100];
    private float[] oldGaps = new float[100];
    private List<CharacterDiffResult> differentList = new ArrayList();
    private float oldStartX = 0.0f;
    private float startX = 0.0f;
    private float startY = 0.0f;

    @Override // com.mohen.edu.main.view.htextview.IHText
    public void init(HTextView hTextView, AttributeSet attributeSet, int i) {
        this.mHTextView = hTextView;
        this.mText = "";
        this.mOldText = "";
        Paint paint = new Paint(1);
        this.paint = paint;
        paint.setColor(this.textColor);
        this.paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint(1);
        this.oldPaint = paint2;
        paint2.setColor(this.textColor);
        this.oldPaint.setStyle(Paint.Style.FILL);
        Paint paint3 = new Paint(1);
        this.backPaint = paint3;
        paint3.setColor(((ColorDrawable) this.mHTextView.getBackground()).getColor());
        this.backPaint.setStyle(Paint.Style.FILL);
        this.metrics = new DisplayMetrics();
        ((WindowManager) hTextView.getContext().getSystemService("window")).getDefaultDisplay().getMetrics(this.metrics);
        this.textSize = hTextView.getTextSize();
        this.sparkBitmap = BitmapFactory.decodeResource(hTextView.getResources(), R.drawable.fire);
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
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.mohen.edu.main.view.htextview.BurnText.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BurnText.this.progress = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                BurnText.this.mHTextView.invalidate();
            }
        });
        duration.start();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x00c2  */
    @Override // com.mohen.edu.main.view.htextview.IHText
    public void onDraw(Canvas canvas) {
        float f = this.startX;
        float f2 = this.oldStartX;
        int iMax = Math.max(this.mText.length(), this.mOldText.length());
        float f3 = this.progress;
        float f4 = this.charTime;
        float length = f3 / (f4 + ((f4 / this.mostCount) * (this.mText.length() - 1)));
        for (int i = 0; i < iMax; i++) {
            if (i < this.mText.length()) {
                if (!CharacterUtils.stayHere(i, this.differentList)) {
                    this.paint.setAlpha(255);
                    this.paint.setTextSize(this.textSize);
                    float fMeasureText = this.paint.measureText(this.mText.charAt(i) + "");
                    canvas.drawText(this.mText.charAt(i) + "", 0, 1, f, this.startY, this.paint);
                    float f5 = this.startY;
                    float f6 = 1.0f - length;
                    canvas.drawRect(f, (f5 * 1.2f) - ((this.upDistance + (0.2f * f5)) * f6), this.gaps[i] + f, f5 * 1.2f, this.backPaint);
                    if (length < 1.0f) {
                        drawSparkle(canvas, f, this.startY - (f6 * this.upDistance), fMeasureText);
                    }
                }
                f += this.gaps[i];
            }
            if (i < this.mOldText.length()) {
                canvas.save();
                float f7 = this.progress;
                float f8 = this.charTime;
                float length2 = f7 / (f8 + ((f8 / this.mostCount) * (this.mText.length() - 1)));
                this.oldPaint.setTextSize(this.textSize);
                int iNeedMove = CharacterUtils.needMove(i, this.differentList);
                if (iNeedMove != -1) {
                    this.oldPaint.setAlpha(255);
                    float f9 = length2 * 7.0f;
                    canvas.drawText(this.mOldText.charAt(i) + "", 0, 1, CharacterUtils.getOffset(i, iNeedMove, f9 > 1.0f ? 1.0f : f9, this.startX, this.oldStartX, this.gaps, this.oldGaps), this.startY, this.oldPaint);
                } else {
                    float f10 = length2 * 3.5f;
                    if (f10 > 1.0f) {
                        f10 = 1.0f;
                    }
                    this.oldPaint.setAlpha((int) ((1.0f - f10) * 255.0f));
                    canvas.drawText(this.mOldText.charAt(i) + "", 0, 1, f2, this.startY, this.oldPaint);
                }
                f2 += this.oldGaps[i];
            }
        }
    }

    private void drawSparkle(Canvas canvas, float f, float f2, float f3) {
        Random random = new Random();
        for (int i = 0; i < 3; i++) {
            canvas.drawBitmap(getRandomSpark(random), (float) (((double) f) + (random.nextDouble() * ((double) f3))), (float) (((double) f2) - (random.nextGaussian() * Math.sqrt(this.upDistance))), this.paint);
        }
    }

    private Bitmap getRandomSpark(Random random) {
        int iNextInt = random.nextInt(22) + 20;
        return Bitmap.createScaledBitmap(this.sparkBitmap, iNextInt, iNextInt, false);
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
        Rect rect = new Rect();
        this.paint.getTextBounds(this.mText.toString(), 0, this.mText.length(), rect);
        this.upDistance = rect.height();
    }
}
