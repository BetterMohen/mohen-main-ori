package com.mohen.edu.main.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public class ViewGroupLayout extends ViewGroup {
    private int layoutHeight;
    private int layoutWidth;
    private int picHeight;
    private int picWidth;

    public ViewGroupLayout(Context context) {
        super(context);
    }

    public ViewGroupLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ViewGroupLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void updateData(int i, int i2, int i3, int i4) {
        this.picWidth = i;
        this.picHeight = i2;
        this.layoutWidth = i3;
        this.layoutHeight = i4;
        Log.d("johnson", "picWidth = " + i + ", picHeight = " + i2 + ", layoutWidth = " + i3 + ", layoutHeight = " + i4);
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
        marginLayoutParams.width = this.layoutWidth;
        marginLayoutParams.height = this.layoutHeight;
        setLayoutParams(marginLayoutParams);
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            if (i5 == 0) {
                View childAt = getChildAt(i5);
                if (childAt != null) {
                    childAt.getMeasuredHeight();
                    childAt.getMeasuredWidth();
                    childAt.layout(0, 0, this.picWidth, this.picHeight);
                }
            } else {
                View childAt2 = getChildAt(i5);
                if (childAt2 != null) {
                    childAt2.getMeasuredHeight();
                    childAt2.getMeasuredWidth();
                    childAt2.layout(0, 0, this.layoutWidth, this.layoutHeight);
                }
            }
        }
    }
}
