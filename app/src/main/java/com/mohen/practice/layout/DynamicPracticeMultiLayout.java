package com.mohen.practice.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.mohen.practice.entity.PracticeUnit;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DynamicPracticeMultiLayout extends ViewGroup {
    private List<PracticeUnit> childs;

    private void init(Context context) {
    }

    public DynamicPracticeMultiLayout(Context context) {
        super(context);
        init(context);
    }

    public DynamicPracticeMultiLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public DynamicPracticeMultiLayout(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        init(context);
    }

    public void updateData(List<PracticeUnit> childs) {
        this.childs = childs;
    }

    public int getTotalHeight() {
        if (this.childs == null) {
            return 0;
        }
        int surfaceHeight = 0;
        for (int i = 0; i < this.childs.size(); i++) {
            surfaceHeight += this.childs.get(i).getSurfaceHeight();
        }
        return surfaceHeight;
    }

    private int getChildStartHeight(int child) {
        if (this.childs == null) {
            return 0;
        }
        int surfaceHeight = 0;
        for (int i = 0; i < child; i++) {
            surfaceHeight += this.childs.get(i).getSurfaceHeight();
        }
        return surfaceHeight;
    }

    private int getChildEndHeight(int child) {
        if (this.childs == null) {
            return 0;
        }
        int surfaceHeight = 0;
        for (int i = 0; i <= child; i++) {
            surfaceHeight += this.childs.get(i).getSurfaceHeight();
        }
        return surfaceHeight;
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
        if (mode != Integer.MIN_VALUE && mode != 1073741824) {
            size = 0;
        }
        Log.d("johnson", "multi measure width is " + size);
        return size;
    }

    private int measureHeight(int pHeightMeasureSpec) {
        int mode = View.MeasureSpec.getMode(pHeightMeasureSpec);
        int size = View.MeasureSpec.getSize(pHeightMeasureSpec);
        if (mode != Integer.MIN_VALUE && mode != 1073741824) {
            size = 0;
        }
        Log.d("johnson", "multi measure height is " + size);
        return size;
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
            Log.d("johnson", "DynamicPracticeMultiLayout " + getChildStartHeight(i) + LatexConstant.COMMA + getChildEndHeight(i) + ", height is " + getTotalHeight());
            childAt.layout(l, getChildStartHeight(i), r, getChildEndHeight(i));
        }
    }
}
