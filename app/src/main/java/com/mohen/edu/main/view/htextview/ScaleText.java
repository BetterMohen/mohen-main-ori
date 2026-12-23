package com.mohen.edu.main.view.htextview;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.view.animation.AccelerateDecelerateInterpolator;

/* JADX INFO: loaded from: classes2.dex */
public class ScaleText extends HText {
    private long duration;
    private float progress;
    float mostCount = 20.0f;
    float charTime = 400.0f;

    @Override // com.mohen.edu.main.view.htextview.HText
    protected void animatePrepare(CharSequence charSequence) {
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
        this.duration = j;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, j).setDuration(this.duration);
        duration.setInterpolator(new AccelerateDecelerateInterpolator());
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.mohen.edu.main.view.htextview.ScaleText.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                ScaleText.this.progress = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ScaleText.this.mHTextView.invalidate();
            }
        });
        duration.start();
    }

    @Override // com.mohen.edu.main.view.htextview.HText
    public void drawFrame(Canvas canvas) {
        String str;
        float f = this.startX;
        float f2 = this.oldStartX;
        int iMax = Math.max(this.mText.length(), this.mOldText.length());
        for (int i = 0; i < iMax; i++) {
            if (i < this.mOldText.length()) {
                float f3 = this.progress / this.duration;
                int iNeedMove = CharacterUtils.needMove(i, this.differentList);
                if (iNeedMove != -1) {
                    this.mOldPaint.setTextSize(this.mTextSize);
                    this.mOldPaint.setAlpha(255);
                    float f4 = f3 * 2.0f;
                    str = "";
                    canvas.drawText(this.mOldText.charAt(i) + str, 0, 1, CharacterUtils.getOffset(i, iNeedMove, f4 > 1.0f ? 1.0f : f4, this.startX, this.oldStartX, this.gaps, this.oldGaps), this.startY, this.mOldPaint);
                } else {
                    str = "";
                    float f5 = 1.0f - f3;
                    this.mOldPaint.setAlpha((int) (f5 * 255.0f));
                    this.mOldPaint.setTextSize(this.mTextSize * f5);
                    canvas.drawText(this.mOldText.charAt(i) + str, 0, 1, f2 + ((this.oldGaps[i] - this.mOldPaint.measureText(this.mOldText.charAt(i) + str)) / 2.0f), this.startY, this.mOldPaint);
                }
                f2 += this.oldGaps[i];
            } else {
                str = "";
            }
            if (i < this.mText.length()) {
                if (!CharacterUtils.stayHere(i, this.differentList)) {
                    float f6 = this.charTime;
                    float f7 = i;
                    int i2 = (int) ((255.0f / f6) * (this.progress - ((f6 * f7) / this.mostCount)));
                    int i3 = i2 <= 255 ? i2 : 255;
                    if (i3 < 0) {
                        i3 = 0;
                    }
                    float f8 = this.mTextSize * 1.0f;
                    float f9 = this.charTime;
                    float f10 = (f8 / f9) * (this.progress - ((f9 * f7) / this.mostCount));
                    if (f10 > this.mTextSize) {
                        f10 = this.mTextSize;
                    }
                    if (f10 < 0.0f) {
                        f10 = 0.0f;
                    }
                    this.mPaint.setAlpha(i3);
                    this.mPaint.setTextSize(f10);
                    canvas.drawText(this.mText.charAt(i) + str, 0, 1, f + ((this.gaps[i] - this.mPaint.measureText(this.mText.charAt(i) + str)) / 2.0f), this.startY, this.mPaint);
                }
                f += this.gaps[i];
            }
        }
    }
}
