package com.mohen.edu.main.nine;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.util.AttributeSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import com.mohen.edu.main.R;

/* JADX INFO: loaded from: classes.dex */
public class OutlineContainer extends FrameLayout implements Animatable {
    private static final long ANIMATION_DURATION = 500;
    private static final long FRAME_DURATION = 16;
    private float mAlpha;
    private final Interpolator mInterpolator;
    private boolean mIsRunning;
    private Paint mOutlinePaint;
    private long mStartTime;
    private final Runnable mUpdater;

    public OutlineContainer(Context context) {
        super(context);
        this.mIsRunning = false;
        this.mAlpha = 1.0f;
        this.mInterpolator = new Interpolator() { // from class: com.mohen.edu.main.nine.OutlineContainer.1
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2) + 1.0f;
            }
        };
        this.mUpdater = new Runnable() { // from class: com.mohen.edu.main.nine.OutlineContainer.2
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() - OutlineContainer.this.mStartTime;
                if (jCurrentAnimationTimeMillis >= OutlineContainer.ANIMATION_DURATION) {
                    OutlineContainer.this.mAlpha = 0.0f;
                    OutlineContainer.this.invalidate();
                    OutlineContainer.this.stop();
                } else {
                    OutlineContainer outlineContainer = OutlineContainer.this;
                    outlineContainer.mAlpha = outlineContainer.mInterpolator.getInterpolation(1.0f - (jCurrentAnimationTimeMillis / 500.0f));
                    OutlineContainer.this.invalidate();
                    OutlineContainer outlineContainer2 = OutlineContainer.this;
                    outlineContainer2.postDelayed(outlineContainer2.mUpdater, 16L);
                }
            }
        };
        init();
    }

    public OutlineContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mIsRunning = false;
        this.mAlpha = 1.0f;
        this.mInterpolator = new Interpolator() { // from class: com.mohen.edu.main.nine.OutlineContainer.1
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2) + 1.0f;
            }
        };
        this.mUpdater = new Runnable() { // from class: com.mohen.edu.main.nine.OutlineContainer.2
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() - OutlineContainer.this.mStartTime;
                if (jCurrentAnimationTimeMillis >= OutlineContainer.ANIMATION_DURATION) {
                    OutlineContainer.this.mAlpha = 0.0f;
                    OutlineContainer.this.invalidate();
                    OutlineContainer.this.stop();
                } else {
                    OutlineContainer outlineContainer = OutlineContainer.this;
                    outlineContainer.mAlpha = outlineContainer.mInterpolator.getInterpolation(1.0f - (jCurrentAnimationTimeMillis / 500.0f));
                    OutlineContainer.this.invalidate();
                    OutlineContainer outlineContainer2 = OutlineContainer.this;
                    outlineContainer2.postDelayed(outlineContainer2.mUpdater, 16L);
                }
            }
        };
        init();
    }

    public OutlineContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mIsRunning = false;
        this.mAlpha = 1.0f;
        this.mInterpolator = new Interpolator() { // from class: com.mohen.edu.main.nine.OutlineContainer.1
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2) + 1.0f;
            }
        };
        this.mUpdater = new Runnable() { // from class: com.mohen.edu.main.nine.OutlineContainer.2
            @Override // java.lang.Runnable
            public void run() {
                long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() - OutlineContainer.this.mStartTime;
                if (jCurrentAnimationTimeMillis >= OutlineContainer.ANIMATION_DURATION) {
                    OutlineContainer.this.mAlpha = 0.0f;
                    OutlineContainer.this.invalidate();
                    OutlineContainer.this.stop();
                } else {
                    OutlineContainer outlineContainer = OutlineContainer.this;
                    outlineContainer.mAlpha = outlineContainer.mInterpolator.getInterpolation(1.0f - (jCurrentAnimationTimeMillis / 500.0f));
                    OutlineContainer.this.invalidate();
                    OutlineContainer outlineContainer2 = OutlineContainer.this;
                    outlineContainer2.postDelayed(outlineContainer2.mUpdater, 16L);
                }
            }
        };
        init();
    }

    private void init() {
        Paint paint = new Paint();
        this.mOutlinePaint = paint;
        paint.setAntiAlias(true);
        this.mOutlinePaint.setStrokeWidth(Util.dpToPx(getResources(), 2));
        this.mOutlinePaint.setColor(getResources().getColor(R.color.holo_blue));
        this.mOutlinePaint.setStyle(Paint.Style.STROKE);
        int iDpToPx = Util.dpToPx(getResources(), 10);
        setPadding(iDpToPx, iDpToPx, iDpToPx, iDpToPx);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int iDpToPx = Util.dpToPx(getResources(), 5);
        if (this.mOutlinePaint.getColor() != JazzyViewPager.sOutlineColor) {
            this.mOutlinePaint.setColor(JazzyViewPager.sOutlineColor);
        }
        this.mOutlinePaint.setAlpha((int) (this.mAlpha * 255.0f));
        canvas.drawRect(new Rect(iDpToPx, iDpToPx, getMeasuredWidth() - iDpToPx, getMeasuredHeight() - iDpToPx), this.mOutlinePaint);
    }

    public void setOutlineAlpha(float f) {
        this.mAlpha = f;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.mIsRunning;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.mIsRunning) {
            return;
        }
        this.mIsRunning = true;
        this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
        post(this.mUpdater);
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.mIsRunning) {
            this.mIsRunning = false;
        }
    }
}
