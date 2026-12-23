package com.mohen.edu.main.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.PaintDrawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.mohen.edu.main.R;
import com.nineoldandroids.animation.ObjectAnimator;

/* JADX INFO: loaded from: classes2.dex */
public class Win8ChildView extends FrameLayout {
    private long animDur;
    private int cellXCount;
    private int cellYCount;
    private boolean isShaper;
    private float mAlphaFactor;
    private boolean mAnimationIsCancel;
    private float mDensity;
    private float mDownX;
    private float mDownY;
    private boolean mHover;
    private boolean mIsAnimating;
    private float mMaxRadius;
    private Paint mPaint;
    private Path mPath;
    private RadialGradient mRadialGradient;
    private float mRadius;
    private ObjectAnimator mRadiusAnimator;
    private Rect mRect;
    private int mRippleColor;
    private int posX;
    private int posY;

    private int dp(int i) {
        return (int) ((i * this.mDensity) + 0.5f);
    }

    public Win8ChildView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mIsAnimating = false;
        this.mHover = true;
        this.animDur = 250L;
        this.isShaper = false;
        this.mPath = new Path();
    }

    public Win8ChildView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mIsAnimating = false;
        this.mHover = true;
        this.animDur = 250L;
        this.isShaper = false;
        this.mPath = new Path();
        init();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.Win8ChildView);
        this.cellXCount = typedArrayObtainStyledAttributes.getInt(1, 1);
        this.cellYCount = typedArrayObtainStyledAttributes.getInt(2, 1);
        this.posX = typedArrayObtainStyledAttributes.getInt(4, 0);
        this.posY = typedArrayObtainStyledAttributes.getInt(5, 0);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(3, false);
        this.isShaper = z;
        if (z) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{new PaintDrawable(0), typedArrayObtainStyledAttributes.getDrawable(0)});
            layerDrawable.setLayerInset(1, 0, 0, 0, 0);
            setBackgroundDrawable(layerDrawable);
            return;
        }
        setBackgroundColor(typedArrayObtainStyledAttributes.getInt(0, getResources().getColor(R.color.blue)));
    }

    public Win8ChildView(Context context) {
        super(context);
        this.mIsAnimating = false;
        this.mHover = true;
        this.animDur = 250L;
        this.isShaper = false;
        this.mPath = new Path();
    }

    public void init() {
        this.mDensity = getContext().getResources().getDisplayMetrics().density;
        Paint paint = new Paint(1);
        this.mPaint = paint;
        paint.setAlpha(100);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isInEditMode()) {
            return;
        }
        canvas.save();
        this.mPath.reset();
        this.mPath.addCircle(this.mDownX, this.mDownY, this.mRadius, Path.Direction.CW);
        canvas.clipPath(this.mPath);
        canvas.restore();
        canvas.drawCircle(this.mDownX, this.mDownY, this.mRadius, this.mPaint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public int getCellXCount() {
        return this.cellXCount;
    }

    public void setCellXCount(int i) {
        this.cellXCount = i;
    }

    public int getCellYCount() {
        return this.cellYCount;
    }

    public void setCellYCount(int i) {
        this.cellYCount = i;
    }

    public int getPosX() {
        return this.posX;
    }

    public void setPosX(int i) {
        this.posX = i;
    }

    public int getPosY() {
        return this.posY;
    }

    public void setPosY(int i) {
        this.posY = i;
    }
}
