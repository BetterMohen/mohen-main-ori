package com.mohen.practice.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.mohen.practice.MyApplication;
import com.mohen.practice.entity.AttachEntity;
import com.mohen.practice.entity.PrintTiUnit;
import com.mohen.practice.utils.FileType;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DynamicPracticeAttachFileLayout extends ViewGroup {
    private List<PrintTiUnit> printUnits;
    private int totalHeight;

    public DynamicPracticeAttachFileLayout(Context context) {
        super(context);
    }

    public DynamicPracticeAttachFileLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public DynamicPracticeAttachFileLayout(Context context, AttributeSet attrs, int defStyle) {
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
        View childAt;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.height = this.totalHeight;
        setLayoutParams(marginLayoutParams);
        if (this.printUnits == null) {
            return;
        }
        int childCount = getChildCount();
        int i = 0;
        int height = 0;
        for (int i2 = 0; i2 < this.printUnits.size(); i2++) {
            List<AttachEntity> attachList = this.printUnits.get(i2).getAttachList();
            for (int i3 = 0; i3 < attachList.size(); i3++) {
                if (i <= childCount && (childAt = getChildAt(i)) != null) {
                    childAt.getMeasuredHeight();
                    childAt.getMeasuredWidth();
                    if (FileType.isAudioFileType(attachList.get(i3).getName())) {
                        float f = height;
                        childAt.layout(((int) (attachList.get(i3).getX() * MyApplication.getPracticeScale())) - 20, (int) ((((attachList.get(i3).getY() - MyApplication.getSubjctiveSize()) * MyApplication.getPracticeScale()) - 20.0f) + f), (int) (((attachList.get(i3).getX() + attachList.get(i3).getWidth()) * MyApplication.getPracticeScale()) + 20.0f), (int) (((attachList.get(i3).getY() + attachList.get(i3).getHeight()) * MyApplication.getPracticeScale()) + 20.0f + f));
                    } else {
                        float f2 = height;
                        childAt.layout((int) (attachList.get(i3).getX() * MyApplication.getPracticeScale()), (int) (((attachList.get(i3).getY() - MyApplication.getSubjctiveSize()) * MyApplication.getPracticeScale()) + f2), (int) ((attachList.get(i3).getX() + attachList.get(i3).getWidth()) * MyApplication.getPracticeScale()), (int) (((attachList.get(i3).getY() + attachList.get(i3).getHeight()) * MyApplication.getPracticeScale()) + f2));
                    }
                    i++;
                }
            }
            height = (int) (height + (this.printUnits.get(i2).getHeight() * MyApplication.getPracticeScale()));
        }
    }
}
