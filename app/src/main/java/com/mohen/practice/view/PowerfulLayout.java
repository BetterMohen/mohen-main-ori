package com.mohen.practice.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.widget.FrameLayout;
import androidx.customview.widget.ViewDragHelper;
import com.nineoldandroids.view.ViewHelper;

/* JADX INFO: loaded from: classes2.dex */
public class PowerfulLayout extends FrameLayout {
    private int bottom;
    private ViewDragHelper.Callback callback;
    private int downX;
    private int downY;
    private long lastMultiTouchTime;
    private int left;
    private ViewDragHelper mDragHelper;
    private ScaleGestureDetector mScaleGestureDetector;
    private boolean needToHandle;
    private int newHeight;
    private int newWidth;
    private int originalHeight;
    private int originalWidth;
    private float preScale;
    private int right;
    private float scale;
    private int screenHeight;
    private int screenWidth;
    private int top;

    public PowerfulLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mScaleGestureDetector = null;
        this.preScale = 1.0f;
        this.needToHandle = true;
        this.callback = new ViewDragHelper.Callback() { // from class: com.mohen.practice.view.PowerfulLayout.1
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public boolean tryCaptureView(View child, int pointerId) {
                return PowerfulLayout.this.preScale > 1.0f;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public int clampViewPositionHorizontal(View child, int left, int dx) {
                if (left < (PowerfulLayout.this.screenWidth - (PowerfulLayout.this.screenWidth * PowerfulLayout.this.preScale)) / 2.0f) {
                    left = ((int) (PowerfulLayout.this.screenWidth - (PowerfulLayout.this.screenWidth * PowerfulLayout.this.preScale))) / 2;
                }
                return ((float) left) > ((((float) PowerfulLayout.this.screenWidth) * PowerfulLayout.this.preScale) - ((float) PowerfulLayout.this.screenWidth)) / 2.0f ? ((int) ((PowerfulLayout.this.screenWidth * PowerfulLayout.this.preScale) - PowerfulLayout.this.screenWidth)) / 2 : left;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public int clampViewPositionVertical(View child, int top, int dy) {
                if (top < (PowerfulLayout.this.screenHeight - (PowerfulLayout.this.screenHeight * PowerfulLayout.this.preScale)) / 2.0f) {
                    top = ((int) (PowerfulLayout.this.screenHeight - (PowerfulLayout.this.screenHeight * PowerfulLayout.this.preScale))) / 2;
                }
                return ((float) top) > ((((float) PowerfulLayout.this.screenHeight) * PowerfulLayout.this.preScale) - ((float) PowerfulLayout.this.screenHeight)) / 2.0f ? ((int) ((PowerfulLayout.this.screenHeight * PowerfulLayout.this.preScale) - PowerfulLayout.this.screenHeight)) / 2 : top;
            }
        };
        init(context);
    }

    public PowerfulLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mScaleGestureDetector = null;
        this.preScale = 1.0f;
        this.needToHandle = true;
        this.callback = new ViewDragHelper.Callback() { // from class: com.mohen.practice.view.PowerfulLayout.1
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public boolean tryCaptureView(View child, int pointerId) {
                return PowerfulLayout.this.preScale > 1.0f;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public int clampViewPositionHorizontal(View child, int left, int dx) {
                if (left < (PowerfulLayout.this.screenWidth - (PowerfulLayout.this.screenWidth * PowerfulLayout.this.preScale)) / 2.0f) {
                    left = ((int) (PowerfulLayout.this.screenWidth - (PowerfulLayout.this.screenWidth * PowerfulLayout.this.preScale))) / 2;
                }
                return ((float) left) > ((((float) PowerfulLayout.this.screenWidth) * PowerfulLayout.this.preScale) - ((float) PowerfulLayout.this.screenWidth)) / 2.0f ? ((int) ((PowerfulLayout.this.screenWidth * PowerfulLayout.this.preScale) - PowerfulLayout.this.screenWidth)) / 2 : left;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public int clampViewPositionVertical(View child, int top, int dy) {
                if (top < (PowerfulLayout.this.screenHeight - (PowerfulLayout.this.screenHeight * PowerfulLayout.this.preScale)) / 2.0f) {
                    top = ((int) (PowerfulLayout.this.screenHeight - (PowerfulLayout.this.screenHeight * PowerfulLayout.this.preScale))) / 2;
                }
                return ((float) top) > ((((float) PowerfulLayout.this.screenHeight) * PowerfulLayout.this.preScale) - ((float) PowerfulLayout.this.screenHeight)) / 2.0f ? ((int) ((PowerfulLayout.this.screenHeight * PowerfulLayout.this.preScale) - PowerfulLayout.this.screenHeight)) / 2 : top;
            }
        };
        init(context);
    }

    public PowerfulLayout(Context context) {
        super(context);
        this.mScaleGestureDetector = null;
        this.preScale = 1.0f;
        this.needToHandle = true;
        this.callback = new ViewDragHelper.Callback() { // from class: com.mohen.practice.view.PowerfulLayout.1
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public boolean tryCaptureView(View child, int pointerId) {
                return PowerfulLayout.this.preScale > 1.0f;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public int clampViewPositionHorizontal(View child, int left, int dx) {
                if (left < (PowerfulLayout.this.screenWidth - (PowerfulLayout.this.screenWidth * PowerfulLayout.this.preScale)) / 2.0f) {
                    left = ((int) (PowerfulLayout.this.screenWidth - (PowerfulLayout.this.screenWidth * PowerfulLayout.this.preScale))) / 2;
                }
                return ((float) left) > ((((float) PowerfulLayout.this.screenWidth) * PowerfulLayout.this.preScale) - ((float) PowerfulLayout.this.screenWidth)) / 2.0f ? ((int) ((PowerfulLayout.this.screenWidth * PowerfulLayout.this.preScale) - PowerfulLayout.this.screenWidth)) / 2 : left;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public int clampViewPositionVertical(View child, int top, int dy) {
                if (top < (PowerfulLayout.this.screenHeight - (PowerfulLayout.this.screenHeight * PowerfulLayout.this.preScale)) / 2.0f) {
                    top = ((int) (PowerfulLayout.this.screenHeight - (PowerfulLayout.this.screenHeight * PowerfulLayout.this.preScale))) / 2;
                }
                return ((float) top) > ((((float) PowerfulLayout.this.screenHeight) * PowerfulLayout.this.preScale) - ((float) PowerfulLayout.this.screenHeight)) / 2.0f ? ((int) ((PowerfulLayout.this.screenHeight * PowerfulLayout.this.preScale) - PowerfulLayout.this.screenHeight)) / 2 : top;
            }
        };
        init(context);
    }

    private void init(Context context) {
        this.mDragHelper = ViewDragHelper.create(this, this.callback);
        this.mScaleGestureDetector = new ScaleGestureDetector(context, new ScaleGestureListener());
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        this.screenWidth = getMeasuredWidth();
        this.screenHeight = getMeasuredHeight();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        super.onInterceptTouchEvent(ev);
        return this.mDragHelper.shouldInterceptTouchEvent(ev);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (event.getPointerCount() > 1) {
            int action = event.getAction();
            if (action == 0) {
                this.needToHandle = false;
            } else if (action == 262) {
                this.needToHandle = true;
            }
            return this.mScaleGestureDetector.onTouchEvent(event);
        }
        if (System.currentTimeMillis() - this.lastMultiTouchTime <= 200 || !this.needToHandle) {
            return false;
        }
        try {
            this.mDragHelper.processTouchEvent(event);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return true;
    }

    public class ScaleGestureListener implements ScaleGestureDetector.OnScaleGestureListener {
        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector detector) {
            return true;
        }

        public ScaleGestureListener() {
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector detector) {
            float previousSpan = detector.getPreviousSpan();
            float currentSpan = detector.getCurrentSpan();
            if (currentSpan < previousSpan) {
                PowerfulLayout powerfulLayout = PowerfulLayout.this;
                powerfulLayout.scale = powerfulLayout.preScale - ((previousSpan - currentSpan) / 1000.0f);
            } else {
                PowerfulLayout powerfulLayout2 = PowerfulLayout.this;
                powerfulLayout2.scale = powerfulLayout2.preScale + ((currentSpan - previousSpan) / 1000.0f);
            }
            if (PowerfulLayout.this.scale <= 0.5d) {
                return false;
            }
            PowerfulLayout powerfulLayout3 = PowerfulLayout.this;
            ViewHelper.setScaleX(powerfulLayout3, powerfulLayout3.scale);
            PowerfulLayout powerfulLayout4 = PowerfulLayout.this;
            ViewHelper.setScaleY(powerfulLayout4, powerfulLayout4.scale);
            return false;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector detector) {
            PowerfulLayout powerfulLayout = PowerfulLayout.this;
            powerfulLayout.preScale = powerfulLayout.scale;
            PowerfulLayout.this.lastMultiTouchTime = System.currentTimeMillis();
        }
    }
}
