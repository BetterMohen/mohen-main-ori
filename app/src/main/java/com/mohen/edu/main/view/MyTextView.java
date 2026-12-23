package com.mohen.edu.main.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class MyTextView extends TextView {
    private int duration;
    private boolean isTextReset;
    private boolean isVisible;
    private double[] mAlphaArray;
    ValueAnimator.AnimatorUpdateListener mListener;
    private SpannableString mSpannable;
    private String mText;
    private TextViewCallback mTextViewCallback;
    ValueAnimator mValueAnimator;

    public MyTextView(Context context) {
        super(context);
        this.isTextReset = false;
        this.duration = 2500;
        this.mListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.mohen.edu.main.view.MyTextView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Float f = (Float) valueAnimator.getAnimatedValue();
                MyTextView myTextView = MyTextView.this;
                myTextView.resetSpannableText(myTextView.isVisible ? f.floatValue() : 2.0f - f.floatValue());
                if (f.floatValue() != 2.0f || MyTextView.this.mTextViewCallback == null) {
                    return;
                }
                MyTextView.this.mTextViewCallback.onFinish();
            }
        };
        init();
    }

    public MyTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isTextReset = false;
        this.duration = 2500;
        this.mListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.mohen.edu.main.view.MyTextView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Float f = (Float) valueAnimator.getAnimatedValue();
                MyTextView myTextView = MyTextView.this;
                myTextView.resetSpannableText(myTextView.isVisible ? f.floatValue() : 2.0f - f.floatValue());
                if (f.floatValue() != 2.0f || MyTextView.this.mTextViewCallback == null) {
                    return;
                }
                MyTextView.this.mTextViewCallback.onFinish();
            }
        };
        init();
    }

    private void init() {
        this.isVisible = false;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 2.0f);
        this.mValueAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(this.mListener);
        this.mValueAnimator.setDuration(this.duration);
    }

    public void setCallback(TextViewCallback textViewCallback) {
        this.mTextViewCallback = textViewCallback;
    }

    public void toggle() {
        if (this.isVisible) {
            textViewHide();
        } else {
            textViewShow();
        }
    }

    public void textViewShow() {
        this.isVisible = true;
        this.mValueAnimator.start();
    }

    public void textViewHide() {
        this.isVisible = false;
        this.mValueAnimator.start();
    }

    public void setIsVisible(boolean z) {
        this.isVisible = z;
        resetSpannableText(z ? 2.0d : 0.0d);
    }

    public boolean getVisibleState() {
        return this.isVisible;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetSpannableText(double d) {
        this.isTextReset = true;
        this.mSpannable = new SpannableString(this.mText);
        int currentTextColor = getCurrentTextColor();
        int i = 0;
        while (i < this.mSpannable.length()) {
            int i2 = i + 1;
            this.mSpannable.setSpan(new ForegroundColorSpan(Color.argb(clamp(this.mAlphaArray[i] + d), Color.red(currentTextColor), Color.green(currentTextColor), Color.blue(currentTextColor))), i, i2, 33);
            i = i2;
        }
        setText(this.mSpannable);
        invalidate();
        this.isTextReset = false;
    }

    private void resetAlphasArray(int i) {
        this.mAlphaArray = new double[i];
        int i2 = 0;
        while (true) {
            double[] dArr = this.mAlphaArray;
            if (i2 >= dArr.length) {
                return;
            }
            dArr[i2] = Math.random() - 1.0d;
            i2++;
        }
    }

    private void resetIfShould() {
        if (this.isTextReset) {
            return;
        }
        String string = getText().toString();
        this.mText = string;
        resetAlphasArray(string.length());
        resetSpannableText(this.isVisible ? 2.0d : 0.0d);
    }

    public void setText(String str) {
        super.setText((CharSequence) str);
        resetIfShould();
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        resetIfShould();
    }

    private int clamp(double d) {
        return (int) (Math.min(Math.max(d, 0.0d), 1.0d) * 255.0d);
    }

    public void setmDuration(int i) {
        this.duration = i;
        this.mValueAnimator.setDuration(i);
    }
}
