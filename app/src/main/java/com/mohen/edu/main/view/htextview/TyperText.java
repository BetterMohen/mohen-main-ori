package com.mohen.edu.main.view.htextview;

import android.graphics.Canvas;

/* JADX INFO: loaded from: classes2.dex */
public class TyperText extends HText {
    private int currentLength;

    @Override // com.mohen.edu.main.view.htextview.HText
    protected void animatePrepare(CharSequence charSequence) {
    }

    @Override // com.mohen.edu.main.view.htextview.HText
    protected void initVariables() {
    }

    @Override // com.mohen.edu.main.view.htextview.HText
    protected void animateStart(CharSequence charSequence) {
        this.currentLength = 0;
        this.mHTextView.invalidate();
    }

    @Override // com.mohen.edu.main.view.htextview.HText
    protected void drawFrame(Canvas canvas) {
        canvas.drawText(this.mText, 0, this.currentLength, this.startX, this.startY, this.mPaint);
        if (this.currentLength < this.mText.length()) {
            this.currentLength++;
            this.mHTextView.postInvalidateDelayed(100L);
        }
    }
}
