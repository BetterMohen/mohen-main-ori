package com.mohen.edu.main.svg;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public class ScaleLayout extends ViewGroup {
    private static final Matrix IDENTITY_MATRIX = new Matrix();
    private Matrix mElementMatrix;
    private Matrix mInvertMatrix;
    private Matrix mMatrix;
    private View mMotionTarget;
    private float[] mTempPoint;
    private RectF mTempRectF;
    private Matrix mViewMatrix;

    public ScaleLayout(Context context) {
        super(context);
        this.mViewMatrix = new Matrix();
        this.mElementMatrix = new Matrix();
        this.mMatrix = new Matrix();
        this.mInvertMatrix = new Matrix();
        this.mTempPoint = new float[2];
        this.mTempRectF = new RectF();
    }

    public ScaleLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mViewMatrix = new Matrix();
        this.mElementMatrix = new Matrix();
        this.mMatrix = new Matrix();
        this.mInvertMatrix = new Matrix();
        this.mTempPoint = new float[2];
        this.mTempRectF = new RectF();
    }

    public ScaleLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mViewMatrix = new Matrix();
        this.mElementMatrix = new Matrix();
        this.mMatrix = new Matrix();
        this.mInvertMatrix = new Matrix();
        this.mTempPoint = new float[2];
        this.mTempRectF = new RectF();
    }

    public void setViewTransform(Matrix matrix) {
        if (this.mViewMatrix.equals(matrix)) {
            return;
        }
        this.mViewMatrix.set(matrix);
        this.mMatrix.setConcat(matrix, this.mElementMatrix);
        this.mMatrix.invert(this.mInvertMatrix);
    }

    public void setElementTransform(Matrix matrix) {
        if (matrix == null) {
            matrix = IDENTITY_MATRIX;
        }
        if (this.mElementMatrix.equals(matrix)) {
            return;
        }
        this.mElementMatrix.set(matrix);
        this.mMatrix.setConcat(this.mViewMatrix, matrix);
        this.mMatrix.invert(this.mInvertMatrix);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        RectF rectF = this.mTempRectF;
        rectF.set(rect);
        rectF.offset(iArr[0], iArr[1]);
        this.mMatrix.mapRect(rectF);
        rectF.roundOut(rect);
        iArr[1] = 0;
        iArr[0] = 0;
        return super.invalidateChildInParent(iArr, rect);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        float[] fArr = this.mTempPoint;
        fArr[0] = motionEvent.getX();
        fArr[1] = motionEvent.getY();
        this.mInvertMatrix.mapPoints(fArr);
        float f = fArr[0];
        float f2 = fArr[1];
        if (action == 0) {
            if (this.mMotionTarget != null) {
                this.mMotionTarget = null;
            }
            View childAt = getChildAt(0);
            float left = f - childAt.getLeft();
            float top = f2 - childAt.getTop();
            if (left >= 0.0f && top >= 0.0f && left < childAt.getWidth() && top < childAt.getHeight()) {
                motionEvent.setLocation(left, top);
                if (childAt.dispatchTouchEvent(motionEvent)) {
                    this.mMotionTarget = childAt;
                    return true;
                }
            }
        }
        View view = this.mMotionTarget;
        if (view == null) {
            return false;
        }
        if (action == 1 || action == 3) {
            this.mMotionTarget = null;
        }
        motionEvent.setLocation(f - view.getLeft(), f2 - view.getTop());
        return view.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        int iSave = canvas.save();
        canvas.concat(this.mMatrix);
        boolean zDrawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(iSave);
        return zDrawChild;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        measureChildren(i, i2);
        setMeasuredDimension(resolveSize(Math.max(0, getSuggestedMinimumWidth()), i), resolveSize(Math.max(0, getSuggestedMinimumHeight()), i2));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt.getVisibility() != 8) {
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int i5 = layoutParams.x;
            int i6 = layoutParams.y;
            childAt.layout(i5, i6, childAt.getMeasuredWidth() + i5, childAt.getMeasuredHeight() + i6);
        }
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public static class LayoutParams extends ViewGroup.LayoutParams {
        public int x;
        public int y;

        public LayoutParams(int i, int i2, int i3, int i4) {
            super(i, i2);
            this.x = i3;
            this.y = i4;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }
}
