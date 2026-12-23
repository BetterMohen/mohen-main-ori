package com.mohen.edu.main.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public class MyLoginFrameLayout extends FrameLayout {
    private MeasureCallback mCallback;

    public interface MeasureCallback {
        void onMeasure();
    }

    public MyLoginFrameLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    public MyLoginFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public MyLoginFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MyLoginFrameLayout(Context context) {
        super(context);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        MeasureCallback measureCallback = this.mCallback;
        if (measureCallback != null) {
            measureCallback.onMeasure();
        }
        super.onMeasure(i, i2);
    }

    public void setOnMeasureCallback(MeasureCallback measureCallback) {
        this.mCallback = measureCallback;
    }
}
