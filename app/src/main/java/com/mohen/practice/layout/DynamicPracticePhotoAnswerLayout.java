package com.mohen.practice.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.mohen.practice.entity.PrintTiUnit;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DynamicPracticePhotoAnswerLayout extends ViewGroup {
    private List<PrintTiUnit> mPrintTiUnits;

    private void init(Context context) {
    }

    public DynamicPracticePhotoAnswerLayout(Context context) {
        super(context);
        init(context);
    }

    public DynamicPracticePhotoAnswerLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public DynamicPracticePhotoAnswerLayout(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        init(context);
    }

    public void updateData(List<PrintTiUnit> mPrintTiUnits) {
        this.mPrintTiUnits = mPrintTiUnits;
    }

    public int getTotalHeight() {
        if (this.mPrintTiUnits == null) {
            return 0;
        }
        int height = 0;
        for (int i = 0; i < this.mPrintTiUnits.size(); i++) {
            height += this.mPrintTiUnits.get(i).getHeight();
        }
        return height;
    }

    private int getChildStartHeight(int child) {
        if (this.mPrintTiUnits == null) {
            return 0;
        }
        int height = 0;
        for (int i = 0; i < child; i++) {
            height += this.mPrintTiUnits.get(i).getHeight();
        }
        return height;
    }

    private int getChildEndHeight(int child) {
        if (this.mPrintTiUnits == null) {
            return 0;
        }
        int height = 0;
        for (int i = 0; i <= child; i++) {
            height += this.mPrintTiUnits.get(i).getHeight();
        }
        return height;
    }

    private int getChildRight(int child) {
        List<PrintTiUnit> list = this.mPrintTiUnits;
        if (list != null) {
            return list.get(child).getWidth();
        }
        return 0;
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
            childAt.layout(0, getChildStartHeight(i), getChildRight(i), getChildEndHeight(i));
        }
    }
}
