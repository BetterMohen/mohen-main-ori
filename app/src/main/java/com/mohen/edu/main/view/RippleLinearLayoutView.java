package com.mohen.edu.main.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import com.mohen.edu.main.R;
import com.nineoldandroids.animation.Animator;
import com.nineoldandroids.animation.ObjectAnimator;
import com.nineoldandroids.view.ViewHelper;

/* JADX INFO: loaded from: classes2.dex */
public class RippleLinearLayoutView extends LinearLayout {
    private float mAlphaFactor;
    private boolean mAnimationIsCancel;
    private float mDensity;
    private boolean mHover;
    private boolean mIsAnimating;
    private float mMaxRadius;
    private Paint mPaint;
    private Path mPath;
    private float mPositionX;
    private float mPositionY;
    private RadialGradient mRadialGradient;
    private float mRadius;
    private ObjectAnimator mRadiusAnimator;
    private Rect mRect;
    private int mRippleColor;

    private int dp(int i) {
        return (int) ((i * this.mDensity) + 0.5f);
    }

    public RippleLinearLayoutView(Context context) {
        this(context, null);
    }

    public RippleLinearLayoutView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RippleLinearLayoutView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mIsAnimating = false;
        this.mHover = true;
        this.mPath = new Path();
        init();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RippleLinearLayoutView);
        this.mRippleColor = typedArrayObtainStyledAttributes.getColor(2, this.mRippleColor);
        this.mAlphaFactor = typedArrayObtainStyledAttributes.getFloat(0, this.mAlphaFactor);
        this.mHover = typedArrayObtainStyledAttributes.getBoolean(1, this.mHover);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void init() {
        this.mDensity = getContext().getResources().getDisplayMetrics().density;
        Paint paint = new Paint(1);
        this.mPaint = paint;
        paint.setAlpha(100);
        setRippleColor(-16777216, 0.2f);
    }

    public void setRippleColor(int i, float f) {
        this.mRippleColor = i;
        this.mAlphaFactor = f;
    }

    public void setHover(boolean z) {
        this.mHover = z;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mMaxRadius = (float) Math.sqrt((i * i) + (i2 * i2));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Log.d("TouchEvent", String.valueOf(motionEvent.getActionMasked()));
        Log.d("mIsAnimating", String.valueOf(this.mIsAnimating));
        Log.d("mAnimationIsCancel", String.valueOf(this.mAnimationIsCancel));
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() == 0 && isEnabled() && this.mHover) {
            this.mRect = new Rect(getLeft(), getTop(), getRight(), getBottom());
            this.mAnimationIsCancel = false;
            this.mPositionX = motionEvent.getX();
            this.mPositionY = motionEvent.getY();
            ObjectAnimator duration = ObjectAnimator.ofFloat(this, "radius", 0.0f, dp(50)).setDuration(400L);
            this.mRadiusAnimator = duration;
            duration.setInterpolator(new AccelerateDecelerateInterpolator());
            this.mRadiusAnimator.start();
            if (!zOnTouchEvent) {
                return true;
            }
        } else if (motionEvent.getActionMasked() == 2 && isEnabled() && this.mHover) {
            this.mPositionX = motionEvent.getX();
            this.mPositionY = motionEvent.getY();
            boolean z = !this.mRect.contains(getLeft() + ((int) motionEvent.getX()), getTop() + ((int) motionEvent.getY()));
            this.mAnimationIsCancel = z;
            if (z) {
                setRadius(0.0f);
            } else {
                setRadius(dp(50));
            }
            if (!zOnTouchEvent) {
                return true;
            }
        } else if (motionEvent.getActionMasked() == 1 && !this.mAnimationIsCancel && isEnabled()) {
            this.mPositionX = motionEvent.getX();
            float y = motionEvent.getY();
            this.mPositionY = y;
            float f = this.mPositionX;
            float fMax = Math.max((float) Math.sqrt((f * f) + (y * y)), this.mMaxRadius);
            if (this.mIsAnimating) {
                this.mRadiusAnimator.cancel();
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "radius", dp(50), fMax);
            this.mRadiusAnimator = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.mRadiusAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
            this.mRadiusAnimator.addListener(new Animator.AnimatorListener() { // from class: com.mohen.edu.main.view.RippleLinearLayoutView.1
                @Override // com.nineoldandroids.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // com.nineoldandroids.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // com.nineoldandroids.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    RippleLinearLayoutView.this.mIsAnimating = true;
                }

                @Override // com.nineoldandroids.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    RippleLinearLayoutView.this.setRadius(0.0f);
                    ViewHelper.setAlpha(RippleLinearLayoutView.this, 1.0f);
                    RippleLinearLayoutView.this.mIsAnimating = false;
                }
            });
            this.mRadiusAnimator.start();
            if (!zOnTouchEvent) {
                return true;
            }
        }
        return zOnTouchEvent;
    }

    public int adjustAlpha(int i, float f) {
        return Color.argb(Math.round(Color.alpha(i) * f), Color.red(i), Color.green(i), Color.blue(i));
    }

    public void setRadius(float f) {
        this.mRadius = f;
        if (f > 0.0f) {
            RadialGradient radialGradient = new RadialGradient(this.mPositionX, this.mPositionY, this.mRadius, adjustAlpha(this.mRippleColor, this.mAlphaFactor), this.mRippleColor, Shader.TileMode.MIRROR);
            this.mRadialGradient = radialGradient;
            this.mPaint.setShader(radialGradient);
        }
        invalidate();
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isInEditMode()) {
            return;
        }
        canvas.save();
        this.mPath.reset();
        this.mPath.addCircle(this.mPositionX, this.mPositionY, this.mRadius, Path.Direction.CW);
        canvas.clipPath(this.mPath);
        canvas.restore();
        canvas.drawCircle(this.mPositionX, this.mPositionY, this.mRadius, this.mPaint);
    }
}
