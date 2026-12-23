package com.mohen.edu.main.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes2.dex */
public class MyRelativeLayout extends RelativeLayout {
    private MeasureCallback mCallback;

    public interface MeasureCallback {
        void onMeasure();
    }

    public MyRelativeLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    public MyRelativeLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public MyRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MyRelativeLayout(Context context) {
        super(context);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        Log.d("johnson", "MyFrameLayout onMeasure");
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
