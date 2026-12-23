package com.mohen.edu.main.view.htextview;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.animation.AccelerateDecelerateInterpolator;

/* JADX INFO: loaded from: classes2.dex */
public class EvaporateText extends HText {
    private int mTextHeight;
    private float progress;
    float charTime = 300.0f;
    int mostCount = 20;

    @Override // com.mohen.edu.main.view.htextview.HText
    protected void drawFrame(Canvas canvas) {
    }

    @Override // com.mohen.edu.main.view.htextview.HText
    protected void initVariables() {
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
        duration.setInterpolator(new AccelerateDecelerateInterpolator());
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.mohen.edu.main.view.htextview.EvaporateText.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                EvaporateText.this.progress = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                EvaporateText.this.mHTextView.invalidate();
            }
        });
        duration.start();
    }

    @Override // com.mohen.edu.main.view.htextview.HText
    protected void animatePrepare(CharSequence charSequence) {
        Rect rect = new Rect();
        this.mPaint.getTextBounds(this.mText.toString(), 0, this.mText.length(), rect);
        this.mTextHeight = rect.height();
    }

    @Override // com.mohen.edu.main.view.htextview.HText, com.mohen.edu.main.view.htextview.IHText
    public void onDraw(Canvas canvas) {
        String str;
        float f = this.startX;
        float f2 = this.oldStartX;
        int iMax = Math.max(this.mText.length(), this.mOldText.length());
        for (int i = 0; i < iMax; i++) {
            if (i < this.mOldText.length()) {
                float f3 = this.progress;
                float f4 = this.charTime;
                float length = f3 / (f4 + ((f4 / this.mostCount) * (this.mText.length() - 1)));
                this.mOldPaint.setTextSize(this.mTextSize);
                int iNeedMove = CharacterUtils.needMove(i, this.differentList);
                if (iNeedMove != -1) {
                    this.mOldPaint.setAlpha(255);
                    float f5 = length * 2.0f;
                    str = "";
                    canvas.drawText(this.mOldText.charAt(i) + str, 0, 1, CharacterUtils.getOffset(i, iNeedMove, f5 > 1.0f ? 1.0f : f5, this.startX, this.oldStartX, this.gaps, this.oldGaps), this.startY, this.mOldPaint);
                } else {
                    str = "";
                    this.mOldPaint.setAlpha((int) ((1.0f - length) * 255.0f));
                    canvas.drawText(this.mOldText.charAt(i) + str, 0, 1, f2 + ((this.oldGaps[i] - this.mOldPaint.measureText(this.mOldText.charAt(i) + str)) / 2.0f), this.startY - (length * this.mTextHeight), this.mOldPaint);
                }
                f2 += this.oldGaps[i];
            } else {
                str = "";
            }
            if (i < this.mText.length()) {
                if (!CharacterUtils.stayHere(i, this.differentList)) {
                    float f6 = this.charTime;
                    int i2 = (int) ((255.0f / f6) * (this.progress - ((f6 * i) / this.mostCount)));
                    int i3 = i2 <= 255 ? i2 : 255;
                    if (i3 < 0) {
                        i3 = 0;
                    }
                    this.mPaint.setAlpha(i3);
                    this.mPaint.setTextSize(this.mTextSize);
                    float f7 = this.progress;
                    float f8 = this.charTime;
                    canvas.drawText(this.mText.charAt(i) + str, 0, 1, f + ((this.gaps[i] - this.mPaint.measureText(this.mText.charAt(i) + str)) / 2.0f), (this.mTextHeight + this.startY) - ((f7 / (f8 + ((f8 / this.mostCount) * (this.mText.length() - 1)))) * this.mTextHeight), this.mPaint);
                }
                f += this.gaps[i];
            }
        }
    }
}
