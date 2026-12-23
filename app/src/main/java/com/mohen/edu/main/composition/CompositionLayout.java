package com.mohen.edu.main.composition;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class CompositionLayout extends ViewGroup {
    private int pageHeight;
    private int totalHeight;

    public CompositionLayout(Context context) {
        super(context);
    }

    public CompositionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CompositionLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void setTotalHeight(int i) {
        this.totalHeight = i;
    }

    public void setOnePageHeight(int i) {
        this.pageHeight = i;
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
        marginLayoutParams.height = this.totalHeight;
        setLayoutParams(marginLayoutParams);
        int childCount = getChildCount();
        int i5 = 0;
        while (i5 < childCount) {
            View childAt = getChildAt(i5);
            childAt.getMeasuredHeight();
            childAt.getMeasuredWidth();
            int i6 = this.pageHeight;
            int i7 = i5 * i6;
            i5++;
            childAt.layout(0, i7, i3, i6 * i5);
        }
    }

    public void updateLayout(int i) {
        Log.d("johnson", "updateLayout");
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        Log.d("johnson", "page " + i + " location x = " + iArr[0] + ",y = " + iArr[1]);
        int width = getWidth();
        int height = getHeight();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(width, height, 51);
        layoutParams.leftMargin = iArr[0];
        layoutParams.topMargin = iArr[1];
        Log.d("johnson", "page " + i + " CompositionLayout updateLayout left = " + layoutParams.leftMargin + ",top = " + layoutParams.topMargin);
        if (getParent() == null) {
            ((FrameLayout) getRootView()).addView(this, layoutParams);
        } else {
            setLayoutParams(layoutParams);
        }
        measure(View.MeasureSpec.makeMeasureSpec(width, 1073741824), View.MeasureSpec.makeMeasureSpec(height, 1073741824));
        layout(iArr[0], iArr[1], iArr[0] + width, iArr[1] + height);
        Log.d("johnson", "page " + i + " layout l=0,t=" + iArr[1] + ",r=" + (width + 0) + ",b=" + (iArr[1] + height));
    }

    public void updateReviseLayout() {
        Log.d("johnson", "updateReviseLayout");
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        int width = getWidth();
        int height = getHeight();
        Log.d("johnson", "w = " + width + ",h = " + height);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(width, height, 51);
        layoutParams.leftMargin = iArr[0];
        layoutParams.topMargin = iArr[1];
        if (getParent() == null) {
            ((FrameLayout) getRootView()).addView(this, layoutParams);
        } else {
            setLayoutParams(layoutParams);
        }
        measure(View.MeasureSpec.makeMeasureSpec(width, 1073741824), View.MeasureSpec.makeMeasureSpec(height, 1073741824));
        layout(-45, iArr[1], width - 45, iArr[1] + height);
    }
}
