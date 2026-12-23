package com.mohen.edu.main.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.mohen.edu.main.R;

/* JADX INFO: loaded from: classes2.dex */
public class Win8Layout extends ViewGroup {
    private int cellHeight;
    private int cellWidth;
    private int colum;
    private int row;
    private int spaceHeight;
    private int spaceWidth;

    public Win8Layout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public Win8Layout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.Win8Layout);
        this.row = typedArrayObtainStyledAttributes.getInt(1, 1);
        this.colum = typedArrayObtainStyledAttributes.getInt(0, 1);
        this.spaceWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 1);
        this.spaceHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 1);
    }

    public Win8Layout(Context context) {
        super(context);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int i3 = this.row;
        this.cellHeight = (size2 - (this.spaceWidth * i3)) / i3;
        int i4 = this.colum;
        this.cellWidth = (size - (this.spaceHeight * i4)) / i4;
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            Win8ChildView win8ChildView = (Win8ChildView) getChildAt(i5);
            win8ChildView.measure((this.cellWidth * win8ChildView.getCellXCount()) + (this.spaceWidth * (win8ChildView.getCellXCount() - 1)), (this.cellHeight * win8ChildView.getCellYCount()) + (this.spaceHeight * (win8ChildView.getCellYCount() - 1)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            Win8ChildView win8ChildView = (Win8ChildView) getChildAt(i5);
            int posX = win8ChildView.getPosX() * (this.cellWidth + this.spaceWidth);
            int posY = win8ChildView.getPosY() * (this.cellHeight + this.spaceHeight);
            win8ChildView.layout(posX, posY, (this.cellWidth * win8ChildView.getCellXCount()) + posX + (this.spaceWidth * (win8ChildView.getCellXCount() - 1)), (this.cellHeight * win8ChildView.getCellYCount()) + posY + (this.spaceHeight * (win8ChildView.getCellYCount() - 1)));
        }
    }
}
