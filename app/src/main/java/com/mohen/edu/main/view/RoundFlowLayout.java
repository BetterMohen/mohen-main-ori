package com.mohen.edu.main.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.AsyncTask;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.mohen.edu.main.R;

/* JADX INFO: loaded from: classes2.dex */
public class RoundFlowLayout extends View implements FlowIndicator, Animation.AnimationListener {
    private static final int STYLE_FILL = 1;
    private static final int STYLE_STROKE = 0;
    private Animation animation;
    public Animation.AnimationListener animationListener;
    private int currentPosition;
    private int currentScroll;
    private int fadeOutTime;
    private int flowWidth;
    private boolean mCentered;
    private final Paint mPaintActive;
    private final Paint mPaintInactive;
    private float mRadius;
    private float mRadiusActive;
    private float mRadiusInactive;
    private boolean mSnap;
    private float spacing;
    private FadeTimer timer;
    private MyViewFlow viewFlow;

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }

    public RoundFlowLayout(Context context) {
        super(context);
        this.mRadius = 4.0f;
        this.mRadiusInactive = 4.0f;
        this.mRadiusActive = 4.0f;
        this.spacing = 4.0f;
        this.fadeOutTime = 0;
        this.mPaintInactive = new Paint(1);
        this.mPaintActive = new Paint(1);
        this.currentScroll = 0;
        this.currentPosition = 0;
        this.flowWidth = 0;
        this.animationListener = this;
        this.mCentered = false;
        this.mSnap = false;
        initColors(-1, -1, 1, 0);
    }

    public RoundFlowLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mRadius = 4.0f;
        this.mRadiusInactive = 4.0f;
        this.mRadiusActive = 4.0f;
        this.spacing = 4.0f;
        this.fadeOutTime = 0;
        this.mPaintInactive = new Paint(1);
        this.mPaintActive = new Paint(1);
        this.currentScroll = 0;
        this.currentPosition = 0;
        this.flowWidth = 0;
        this.animationListener = this;
        this.mCentered = false;
        this.mSnap = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RoundFlowLayout);
        int i = typedArrayObtainStyledAttributes.getInt(1, 1);
        int color = typedArrayObtainStyledAttributes.getColor(0, -1);
        int i2 = typedArrayObtainStyledAttributes.getInt(5, 0);
        int color2 = typedArrayObtainStyledAttributes.getColor(4, 1157627903);
        float dimension = typedArrayObtainStyledAttributes.getDimension(6, 4.0f);
        this.mRadius = dimension;
        this.mRadiusActive = dimension;
        this.mRadiusInactive = dimension;
        this.spacing = typedArrayObtainStyledAttributes.getDimension(8, 4.0f) + (this.mRadiusActive * 2.0f);
        this.fadeOutTime = typedArrayObtainStyledAttributes.getInt(3, 0);
        this.mCentered = typedArrayObtainStyledAttributes.getBoolean(2, false);
        this.mSnap = typedArrayObtainStyledAttributes.getBoolean(7, false);
        initColors(color, color2, i, i2);
    }

    private void initColors(int i, int i2, int i3, int i4) {
        if (i4 == 1) {
            this.mPaintInactive.setStyle(Paint.Style.FILL);
        } else {
            this.mPaintInactive.setStyle(Paint.Style.STROKE);
            float strokeWidth = this.mPaintInactive.getStrokeWidth();
            if (strokeWidth == 0.0f) {
                strokeWidth = 1.0f / getResources().getDisplayMetrics().density;
            }
            this.mRadiusInactive -= strokeWidth / 2.0f;
        }
        this.mPaintInactive.setColor(i2);
        if (i3 == 0) {
            this.mPaintActive.setStyle(Paint.Style.STROKE);
            float strokeWidth2 = this.mPaintInactive.getStrokeWidth();
            if (strokeWidth2 == 0.0f) {
                strokeWidth2 = 1.0f / getResources().getDisplayMetrics().density;
            }
            this.mRadiusActive -= strokeWidth2 / 2.0f;
        } else {
            this.mPaintActive.setStyle(Paint.Style.FILL);
        }
        this.mPaintActive.setColor(i);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        MyViewFlow myViewFlow = this.viewFlow;
        int viewsCount = myViewFlow != null ? myViewFlow.getViewsCount() : 3;
        int paddingLeft = getPaddingLeft();
        for (int i = 0; i < viewsCount; i++) {
            canvas.drawCircle(paddingLeft + this.mRadius + (i * this.spacing) + 0.0f, getPaddingTop() + this.mRadius, this.mRadiusInactive, this.mPaintInactive);
        }
        if (this.mSnap) {
            f = this.currentPosition * this.spacing;
        } else {
            int i2 = this.flowWidth;
            f = i2 != 0 ? (this.currentScroll * this.spacing) / i2 : 0.0f;
        }
        canvas.drawCircle(paddingLeft + this.mRadius + f + 0.0f, getPaddingTop() + this.mRadius, this.mRadiusActive, this.mPaintActive);
    }

    @Override // com.mohen.edu.main.view.MyViewFlow.ViewSwitchListener
    public void onSwitched(View view, int i) {
        this.currentPosition = i;
        if (this.mSnap) {
            setVisibility(0);
            resetTimer();
            invalidate();
        }
    }

    @Override // com.mohen.edu.main.view.FlowIndicator
    public void setViewFlow(MyViewFlow myViewFlow) {
        resetTimer();
        this.viewFlow = myViewFlow;
        this.flowWidth = myViewFlow.getChildWidth();
        invalidate();
    }

    @Override // com.mohen.edu.main.view.FlowIndicator
    public void onScrolled(int i, int i2, int i3, int i4) {
        this.currentScroll = i;
        this.flowWidth = this.viewFlow.getChildWidth();
        if (this.mSnap) {
            return;
        }
        setVisibility(0);
        resetTimer();
        invalidate();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(measureWidth(i), measureHeight(i2));
    }

    private int measureWidth(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            return size;
        }
        MyViewFlow myViewFlow = this.viewFlow;
        int paddingLeft = (int) (getPaddingLeft() + getPaddingRight() + (this.mRadius * 2.0f) + (((myViewFlow != null ? myViewFlow.getViewsCount() : 3) - 1) * this.spacing));
        return mode == Integer.MIN_VALUE ? Math.min(paddingLeft, size) : paddingLeft;
    }

    private int measureHeight(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            return size;
        }
        int paddingTop = (int) ((this.mRadius * 2.0f) + getPaddingTop() + getPaddingBottom() + 1.0f);
        return mode == Integer.MIN_VALUE ? Math.min(paddingTop, size) : paddingTop;
    }

    public void setFillColor(int i) {
        this.mPaintActive.setColor(i);
        invalidate();
    }

    public void setStrokeColor(int i) {
        this.mPaintInactive.setColor(i);
        invalidate();
    }

    private void resetTimer() {
        if (this.fadeOutTime > 0) {
            FadeTimer fadeTimer = this.timer;
            if (fadeTimer == null || !fadeTimer._run) {
                FadeTimer fadeTimer2 = new FadeTimer();
                this.timer = fadeTimer2;
                fadeTimer2.execute(new Void[0]);
                return;
            }
            this.timer.resetTimer();
        }
    }

    private class FadeTimer extends AsyncTask<Void, Void, Void> {
        private boolean _run;
        private int timer;

        private FadeTimer() {
            this.timer = 0;
            this._run = true;
        }

        public void resetTimer() {
            this.timer = 0;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Void doInBackground(Void... voidArr) {
            while (this._run) {
                try {
                    Thread.sleep(1L);
                    int i = this.timer + 1;
                    this.timer = i;
                    if (i == RoundFlowLayout.this.fadeOutTime) {
                        this._run = false;
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Void r3) {
            RoundFlowLayout roundFlowLayout = RoundFlowLayout.this;
            roundFlowLayout.animation = AnimationUtils.loadAnimation(roundFlowLayout.getContext(), android.R.anim.fade_out);
            RoundFlowLayout.this.animation.setAnimationListener(RoundFlowLayout.this.animationListener);
            RoundFlowLayout roundFlowLayout2 = RoundFlowLayout.this;
            roundFlowLayout2.startAnimation(roundFlowLayout2.animation);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        setVisibility(8);
    }
}
