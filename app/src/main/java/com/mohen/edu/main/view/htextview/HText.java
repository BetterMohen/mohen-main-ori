package com.mohen.edu.main.view.htextview;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class HText implements IHText {
    protected HTextView mHTextView;
    protected Paint mOldPaint;
    protected CharSequence mOldText;
    protected Paint mPaint;
    protected CharSequence mText;
    protected float mTextSize;
    protected float[] gaps = new float[100];
    protected float[] oldGaps = new float[100];
    protected List<CharacterDiffResult> differentList = new ArrayList();
    protected float oldStartX = 0.0f;
    protected float startX = 0.0f;
    protected float startY = 0.0f;

    protected abstract void animatePrepare(CharSequence charSequence);

    protected abstract void animateStart(CharSequence charSequence);

    protected abstract void drawFrame(Canvas canvas);

    protected abstract void initVariables();

    @Override // com.mohen.edu.main.view.htextview.IHText
    public void init(HTextView hTextView, AttributeSet attributeSet, int i) {
        this.mHTextView = hTextView;
        Paint paint = new Paint(1);
        this.mPaint = paint;
        paint.setColor(this.mHTextView.getCurrentTextColor());
        this.mPaint.setStyle(Paint.Style.FILL);
        this.mPaint.setTypeface(this.mHTextView.getTypeface());
        Paint paint2 = new Paint(1);
        this.mOldPaint = paint2;
        paint2.setColor(this.mHTextView.getCurrentTextColor());
        this.mOldPaint.setStyle(Paint.Style.FILL);
        this.mOldPaint.setTypeface(this.mHTextView.getTypeface());
        this.mText = this.mHTextView.getText();
        this.mOldText = this.mHTextView.getText();
        this.mTextSize = this.mHTextView.getTextSize();
        initVariables();
        this.mHTextView.postDelayed(new Runnable() { // from class: com.mohen.edu.main.view.htextview.HText.1
            @Override // java.lang.Runnable
            public void run() {
                HText.this.prepareAnimate();
            }
        }, 50L);
    }

    @Override // com.mohen.edu.main.view.htextview.IHText
    public void animateText(CharSequence charSequence) {
        this.mHTextView.setText(charSequence);
        this.mOldText = this.mText;
        this.mText = charSequence;
        prepareAnimate();
        animatePrepare(charSequence);
        animateStart(charSequence);
    }

    @Override // com.mohen.edu.main.view.htextview.IHText
    public void onDraw(Canvas canvas) {
        this.mPaint.setColor(this.mHTextView.getCurrentTextColor());
        this.mOldPaint.setColor(this.mHTextView.getCurrentTextColor());
        drawFrame(canvas);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void prepareAnimate() {
        float textSize = this.mHTextView.getTextSize();
        this.mTextSize = textSize;
        this.mPaint.setTextSize(textSize);
        for (int i = 0; i < this.mText.length(); i++) {
            this.gaps[i] = this.mPaint.measureText(this.mText.charAt(i) + "");
        }
        this.mOldPaint.setTextSize(this.mTextSize);
        for (int i2 = 0; i2 < this.mOldText.length(); i2++) {
            this.oldGaps[i2] = this.mOldPaint.measureText(this.mOldText.charAt(i2) + "");
        }
        this.oldStartX = (((this.mHTextView.getMeasuredWidth() - this.mHTextView.getCompoundPaddingLeft()) - this.mHTextView.getPaddingLeft()) - this.mOldPaint.measureText(this.mOldText.toString())) / 2.0f;
        this.startX = (((this.mHTextView.getMeasuredWidth() - this.mHTextView.getCompoundPaddingLeft()) - this.mHTextView.getPaddingLeft()) - this.mPaint.measureText(this.mText.toString())) / 2.0f;
        this.startY = this.mHTextView.getBaseline();
        this.differentList.clear();
        this.differentList.addAll(CharacterUtils.diff(this.mOldText, this.mText));
    }

    @Override // com.mohen.edu.main.view.htextview.IHText
    public void reset(CharSequence charSequence) {
        animatePrepare(charSequence);
        this.mHTextView.invalidate();
    }
}
