package com.mohen.edu.main.practice;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class SelfBackgroundLayout extends ViewGroup {
    private int bitmapHeight;
    private int curMinHeight;
    private int curMinWidth;

    public SelfBackgroundLayout(Context context) {
        super(context);
        this.curMinWidth = 0;
        this.curMinHeight = 0;
    }

    public SelfBackgroundLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.curMinWidth = 0;
        this.curMinHeight = 0;
    }

    public SelfBackgroundLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.curMinWidth = 0;
        this.curMinHeight = 0;
    }

    public void updateSize(int i, int i2, int i3) {
        this.bitmapHeight = i;
        this.curMinWidth = i2;
        this.curMinHeight = i3;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int iMeasureWidth = measureWidth(i);
        int iMeasureHeight = measureHeight(i2);
        measureChildren(i, i2);
        setMeasuredDimension(iMeasureWidth, iMeasureHeight);
    }

    private int measureWidth(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            return size;
        }
        return 0;
    }

    private int measureHeight(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            return size;
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.height = this.bitmapHeight;
        setLayoutParams(marginLayoutParams);
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            childAt.getMeasuredHeight();
            childAt.getMeasuredWidth();
            childAt.layout(0, 0, this.curMinWidth, this.bitmapHeight);
        }
    }
}
