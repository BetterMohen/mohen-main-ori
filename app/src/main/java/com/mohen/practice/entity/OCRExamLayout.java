package com.mohen.practice.entity;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class OCRExamLayout extends ViewGroup {
    private List<Bitmap> bitmaps;

    private void init(Context context) {
    }

    public OCRExamLayout(Context context) {
        super(context);
        init(context);
    }

    public OCRExamLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public OCRExamLayout(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        init(context);
    }

    public void updateData(List<Bitmap> bitmaps) {
        this.bitmaps = bitmaps;
    }

    public int getTotalHeight() {
        if (this.bitmaps == null) {
            return 0;
        }
        int height = 0;
        for (int i = 0; i < this.bitmaps.size(); i++) {
            height += this.bitmaps.get(i).getHeight();
        }
        return height;
    }

    private int getChildStartHeight(int child) {
        if (this.bitmaps == null) {
            return 0;
        }
        int height = 0;
        for (int i = 0; i < child; i++) {
            height += this.bitmaps.get(i).getHeight();
        }
        return height;
    }

    private int getChildEndHeight(int child) {
        if (this.bitmaps == null) {
            return 0;
        }
        int height = 0;
        for (int i = 0; i <= child; i++) {
            height += this.bitmaps.get(i).getHeight();
        }
        return height;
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
        marginLayoutParams.height = getTotalHeight();
        setLayoutParams(marginLayoutParams);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            childAt.getMeasuredHeight();
            childAt.getMeasuredWidth();
            childAt.layout(l, getChildStartHeight(i), r, getChildEndHeight(i));
        }
    }
}
