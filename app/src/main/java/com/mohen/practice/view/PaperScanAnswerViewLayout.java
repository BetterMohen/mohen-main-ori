package com.mohen.practice.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.mohen.practice.entity.PaperAnswerEntity;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PaperScanAnswerViewLayout extends ViewGroup {
    private List<PaperAnswerEntity> areas;
    private int height;
    private float scale;

    public PaperScanAnswerViewLayout(Context context) {
        super(context);
    }

    public PaperScanAnswerViewLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public PaperScanAnswerViewLayout(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    public void init(List<PaperAnswerEntity> areas, float scale) {
        this.areas = areas;
        this.scale = scale;
        this.height = 0;
        for (int i = 0; i < areas.size(); i++) {
            int height = (int) ((areas.get(i).getHeight() + areas.get(i).getY()) * scale);
            if (height > this.height) {
                this.height = height;
            }
        }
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
        marginLayoutParams.height = this.height;
        setLayoutParams(marginLayoutParams);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).layout((int) (this.areas.get(i).getX() * this.scale), (int) (this.areas.get(i).getY() * this.scale), (int) ((this.areas.get(i).getX() + this.areas.get(i).getWidth()) * this.scale), (int) ((this.areas.get(i).getY() + this.areas.get(i).getHeight()) * this.scale));
        }
    }
}
