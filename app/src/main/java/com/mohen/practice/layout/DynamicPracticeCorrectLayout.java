package com.mohen.practice.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.mohen.practice.MyApplication;
import com.mohen.practice.entity.PrintTiRectUnit;
import com.mohen.practice.entity.PrintTiUnit;
import com.mohen.practice.view.AnswerRectObjectiveView;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DynamicPracticeCorrectLayout extends ViewGroup {
    private List<PrintTiUnit> printUnits;
    private int totalHeight;

    public DynamicPracticeCorrectLayout(Context context) {
        super(context);
    }

    public DynamicPracticeCorrectLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public DynamicPracticeCorrectLayout(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    public void updateData(List<PrintTiUnit> printUnits, int totalHeight) {
        this.printUnits = printUnits;
        this.totalHeight = totalHeight;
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
        if (this.printUnits == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.height = this.totalHeight;
        setLayoutParams(marginLayoutParams);
        int childCount = getChildCount();
        int i = 0;
        int height = 0;
        for (int i2 = 0; i2 < this.printUnits.size(); i2++) {
            List<PrintTiRectUnit> rectUnits = this.printUnits.get(i2).getRectUnits();
            for (int i3 = 0; i3 < rectUnits.size(); i3++) {
                if (i <= childCount) {
                    View childAt = getChildAt(i);
                    childAt.getMeasuredHeight();
                    childAt.getMeasuredWidth();
                    if (rectUnits.get(i3).getType() == 1) {
                        float f = height;
                        childAt.layout((int) (((rectUnits.get(i3).getOffsetX() + AnswerRectObjectiveView.getObjectiveWidth()) - MyApplication.getCorrectSize()) * MyApplication.getPracticeScale()), (int) ((((rectUnits.get(i3).getOffsetY() + AnswerRectObjectiveView.getObjectiveHeight()) - MyApplication.getCorrectSize()) * MyApplication.getPracticeScale()) + f), (int) ((rectUnits.get(i3).getOffsetX() + AnswerRectObjectiveView.getObjectiveWidth()) * MyApplication.getPracticeScale()), (int) (((rectUnits.get(i3).getOffsetY() + AnswerRectObjectiveView.getObjectiveHeight()) * MyApplication.getPracticeScale()) + f));
                    } else if (rectUnits.get(i3).getType() == 2) {
                        float f2 = height;
                        childAt.layout((int) (((rectUnits.get(i3).getOffsetX() + rectUnits.get(i3).getWidth()) - MyApplication.getCorrectSize()) * MyApplication.getPracticeScale()), (int) ((((rectUnits.get(i3).getOffsetY() + rectUnits.get(i3).getHeight()) - MyApplication.getCorrectSize()) * MyApplication.getPracticeScale()) + f2), (int) ((rectUnits.get(i3).getOffsetX() + rectUnits.get(i3).getWidth()) * MyApplication.getPracticeScale()), (int) (((rectUnits.get(i3).getOffsetY() + rectUnits.get(i3).getHeight()) * MyApplication.getPracticeScale()) + f2));
                    }
                    i++;
                }
            }
            height = (int) (height + (this.printUnits.get(i2).getHeight() * MyApplication.getPracticeScale()));
        }
    }
}
