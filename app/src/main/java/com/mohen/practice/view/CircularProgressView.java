package com.mohen.practice.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import androidx.core.content.ContextCompat;
import com.mohen.practice.R;

/* JADX INFO: loaded from: classes2.dex */
public class CircularProgressView extends View {
    private Paint mBackPaint;
    private int[] mColorArray;
    private Paint mProgPaint;
    private int mProgress;
    private RectF mRectF;

    public CircularProgressView(Context context) {
        this(context, null);
    }

    public CircularProgressView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public CircularProgressView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.CircularProgressView);
        Paint paint = new Paint();
        this.mBackPaint = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.mBackPaint.setStrokeCap(Paint.Cap.ROUND);
        this.mBackPaint.setAntiAlias(true);
        this.mBackPaint.setDither(true);
        this.mBackPaint.setStrokeWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.CircularProgressView_backWidth, 5.0f));
        this.mBackPaint.setColor(typedArrayObtainStyledAttributes.getColor(R.styleable.CircularProgressView_backColor, -3355444));
        Paint paint2 = new Paint();
        this.mProgPaint = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.mProgPaint.setStrokeCap(Paint.Cap.ROUND);
        this.mProgPaint.setAntiAlias(true);
        this.mProgPaint.setDither(true);
        this.mProgPaint.setStrokeWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.CircularProgressView_progWidth, 10.0f));
        this.mProgPaint.setColor(typedArrayObtainStyledAttributes.getColor(R.styleable.CircularProgressView_progColor, -16776961));
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.CircularProgressView_progStartColor, -1);
        int color2 = typedArrayObtainStyledAttributes.getColor(R.styleable.CircularProgressView_progFirstColor, -1);
        if (color != -1 && color2 != -1) {
            this.mColorArray = new int[]{color, color2};
        } else {
            this.mColorArray = null;
        }
        this.mProgress = typedArrayObtainStyledAttributes.getInteger(R.styleable.CircularProgressView_progress, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int strokeWidth = (int) ((measuredWidth > measuredHeight ? measuredHeight : measuredWidth) - (this.mBackPaint.getStrokeWidth() > this.mProgPaint.getStrokeWidth() ? this.mBackPaint : this.mProgPaint).getStrokeWidth());
        int paddingLeft = getPaddingLeft() + ((measuredWidth - strokeWidth) / 2);
        int paddingTop = getPaddingTop() + ((measuredHeight - strokeWidth) / 2);
        this.mRectF = new RectF(paddingLeft, paddingTop, paddingLeft + strokeWidth, paddingTop + strokeWidth);
        int[] iArr = this.mColorArray;
        if (iArr == null || iArr.length <= 1) {
            return;
        }
        this.mProgPaint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, getMeasuredWidth(), this.mColorArray, (float[]) null, Shader.TileMode.MIRROR));
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawArc(this.mRectF, 0.0f, 360.0f, false, this.mBackPaint);
        canvas.drawArc(this.mRectF, 275.0f, (this.mProgress * 360) / 100, false, this.mProgPaint);
    }

    public int getProgress() {
        return this.mProgress;
    }

    public void setProgress(int progress) {
        this.mProgress = progress;
        invalidate();
    }

    public void setProgress(int progress, long animTime) {
        if (animTime <= 0) {
            setProgress(progress);
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.mProgress, progress);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.mohen.practice.view.CircularProgressView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator animation) {
                CircularProgressView.this.mProgress = ((Integer) animation.getAnimatedValue()).intValue();
                CircularProgressView.this.invalidate();
            }
        });
        valueAnimatorOfInt.setInterpolator(new OvershootInterpolator());
        valueAnimatorOfInt.setDuration(animTime);
        valueAnimatorOfInt.start();
    }

    public void setBackWidth(int width) {
        this.mBackPaint.setStrokeWidth(width);
        invalidate();
    }

    public void setBackColor(int color) {
        this.mBackPaint.setColor(ContextCompat.getColor(getContext(), color));
        invalidate();
    }

    public void setProgWidth(int width) {
        this.mProgPaint.setStrokeWidth(width);
        invalidate();
    }

    public void setProgColor(int color) {
        this.mProgPaint.setColor(ContextCompat.getColor(getContext(), color));
        this.mProgPaint.setShader(null);
        invalidate();
    }

    public void setProgColor(int startColor, int firstColor) {
        this.mColorArray = new int[]{ContextCompat.getColor(getContext(), startColor), ContextCompat.getColor(getContext(), firstColor)};
        this.mProgPaint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, getMeasuredWidth(), this.mColorArray, (float[]) null, Shader.TileMode.MIRROR));
        invalidate();
    }

    public void setProgColor(int[] colorArray) {
        if (colorArray == null || colorArray.length < 2) {
            return;
        }
        this.mColorArray = new int[colorArray.length];
        for (int i = 0; i < colorArray.length; i++) {
            this.mColorArray[i] = ContextCompat.getColor(getContext(), colorArray[i]);
        }
        this.mProgPaint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, getMeasuredWidth(), this.mColorArray, (float[]) null, Shader.TileMode.MIRROR));
        invalidate();
    }
}
