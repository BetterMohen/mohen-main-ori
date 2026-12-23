package com.mohen.practice.layout;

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

    public ViewGroupLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public ViewGroupLayout(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    public void updateData(int picWidth, int picHeight, int layoutWidth, int layoutHeight) {
        this.picWidth = picWidth;
        this.picHeight = picHeight;
        this.layoutWidth = layoutWidth;
        this.layoutHeight = layoutHeight;
        Log.d("johnson", "picWidth = " + picWidth + ", picHeight = " + picHeight + ", layoutWidth = " + layoutWidth + ", layoutHeight = " + layoutHeight);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int iMeasureWidth = measureWidth(widthMeasureSpec);
        int iMeasureHeight = measureHeight(heightMeasureSpec);
        measureChildren(widthMeasureSpec, heightMeasureSpec);
        setMeasuredDimension(iMeasureWidth, iMeasureHeight);
    }

    private int measureWidth(int pWidthMeasureSpec) {
        int mode = View.MeasureSpec.getMode(pWidthMeasureSpec);
        int size = View.MeasureSpec.getSize(pWidthMeasureSpec);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            return size;
        }
        return 0;
    }

    private int measureHeight(int pHeightMeasureSpec) {
        int mode = View.MeasureSpec.getMode(pHeightMeasureSpec);
        int size = View.MeasureSpec.getSize(pHeightMeasureSpec);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            return size;
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.width = this.layoutWidth;
        marginLayoutParams.height = this.layoutHeight;
        setLayoutParams(marginLayoutParams);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (i == 0) {
                View childAt = getChildAt(i);
                if (childAt != null) {
                    childAt.getMeasuredHeight();
                    childAt.getMeasuredWidth();
                    childAt.layout(0, 0, this.picWidth, this.picHeight);
                }
            } else {
                View childAt2 = getChildAt(i);
                if (childAt2 != null) {
                    childAt2.getMeasuredHeight();
                    childAt2.getMeasuredWidth();
                    childAt2.layout(0, 0, this.layoutWidth, this.layoutHeight);
                }
            }
        }
    }
}
