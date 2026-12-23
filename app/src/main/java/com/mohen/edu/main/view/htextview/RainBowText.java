package com.mohen.edu.main.view.htextview;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes2.dex */
public class RainBowText extends HText {
    private int dx;
    private LinearGradient mLinearGradient;
    private Matrix mMatrix;
    private int mTextWidth;
    private float mTranslate;

    @Override // com.mohen.edu.main.view.htextview.HText
    protected void initVariables() {
        this.mMatrix = new Matrix();
        this.dx = DisplayUtils.dp2Px(7);
    }

    @Override // com.mohen.edu.main.view.htextview.HText
    protected void animateStart(CharSequence charSequence) {
        this.mHTextView.invalidate();
    }

    @Override // com.mohen.edu.main.view.htextview.HText
    protected void animatePrepare(CharSequence charSequence) {
        this.mTextWidth = (int) this.mPaint.measureText(this.mText, 0, this.mText.length());
        int iMax = Math.max(DisplayUtils.dp2Px(100), this.mTextWidth);
        this.mTextWidth = iMax;
        if (iMax > 0) {
            this.mLinearGradient = new LinearGradient(0.0f, 0.0f, this.mTextWidth, 0.0f, new int[]{-54494, -32990, -1179870, -14483678, -14486273, -14534145, -11271945}, (float[]) null, Shader.TileMode.MIRROR);
            this.mPaint.setShader(this.mLinearGradient);
        }
    }

    @Override // com.mohen.edu.main.view.htextview.HText
    protected void drawFrame(Canvas canvas) {
        Matrix matrix = this.mMatrix;
        if (matrix == null || this.mLinearGradient == null) {
            return;
        }
        float f = this.mTranslate + this.dx;
        this.mTranslate = f;
        matrix.setTranslate(f, 0.0f);
        this.mLinearGradient.setLocalMatrix(this.mMatrix);
        canvas.drawText(this.mText, 0, this.mText.length(), this.startX, this.startY, this.mPaint);
        this.mHTextView.postInvalidateDelayed(100L);
    }
}
