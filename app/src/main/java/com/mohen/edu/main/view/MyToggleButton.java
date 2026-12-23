package com.mohen.edu.main.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.mohen.edu.main.R;

/* JADX INFO: loaded from: classes2.dex */
public class MyToggleButton extends View {
    private static final int STATE_DOWN = 0;
    private static final int STATE_MOVE = 1;
    private static final int STATE_UP = 2;
    private boolean isOpened;
    private Bitmap mBackground;
    private float mCurrentX;
    private OnToggleListener mListener;
    private Bitmap mSlideImage;
    private int mState;
    private Paint paint;

    public interface OnToggleListener {
        void onToggleChanged(MyToggleButton myToggleButton, boolean z);
    }

    public MyToggleButton(Context context) {
        this(context, null);
    }

    public MyToggleButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.paint = new Paint();
        this.isOpened = false;
        this.mState = 2;
    }

    public void setSlideBackground(int i) {
        this.mBackground = BitmapFactory.decodeResource(getResources(), i);
    }

    public void setSlideImage(int i) {
        this.mSlideImage = BitmapFactory.decodeResource(getResources(), i);
    }

    public boolean isOpened() {
        return this.isOpened;
    }

    public void setOpened(boolean z) {
        this.isOpened = z;
        if (z) {
            setSlideBackground(R.drawable.toggle_background_eyes);
            setSlideImage(R.drawable.toggle_image_right_eyes);
        } else {
            setSlideBackground(R.drawable.toggle_background);
            setSlideImage(R.drawable.toggle_image_left);
        }
        invalidate();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        Bitmap bitmap = this.mBackground;
        if (bitmap != null) {
            setMeasuredDimension(bitmap.getWidth(), this.mBackground.getHeight());
        } else {
            super.onMeasure(i, i2);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Bitmap bitmap = this.mBackground;
        if (bitmap != null) {
            float f = 0;
            canvas.drawBitmap(bitmap, f, f, this.paint);
        }
        Bitmap bitmap2 = this.mSlideImage;
        if (bitmap2 == null) {
            return;
        }
        int width = bitmap2.getWidth();
        int width2 = this.mBackground.getWidth();
        int i = this.mState;
        if (i != 0 && i != 1) {
            if (i != 2) {
                return;
            }
            if (this.isOpened) {
                canvas.drawBitmap(this.mSlideImage, width2 - width, 0.0f, this.paint);
                return;
            } else {
                canvas.drawBitmap(this.mSlideImage, 0.0f, 0.0f, this.paint);
                return;
            }
        }
        if (!this.isOpened) {
            float f2 = this.mCurrentX;
            float f3 = width / 2.0f;
            if (f2 < f3) {
                canvas.drawBitmap(this.mSlideImage, 0.0f, 0.0f, this.paint);
                return;
            }
            float f4 = f2 - f3;
            float f5 = width2 - width;
            if (f4 > f5) {
                f4 = f5;
            }
            canvas.drawBitmap(this.mSlideImage, f4, 0.0f, this.paint);
            return;
        }
        float f6 = this.mCurrentX;
        float f7 = width / 2.0f;
        if (f6 > width2 - f7) {
            canvas.drawBitmap(this.mSlideImage, width2 - width, 0.0f, this.paint);
        } else {
            float f8 = f6 - f7;
            if (f8 < 0.0f) {
                f8 = 0.0f;
            }
            canvas.drawBitmap(this.mSlideImage, f8, 0.0f, this.paint);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.mState = 0;
            this.mCurrentX = motionEvent.getX();
        } else if (action == 1) {
            this.mState = 2;
            this.mCurrentX = motionEvent.getX();
            boolean z = this.isOpened;
            if (!z) {
                this.isOpened = true;
                OnToggleListener onToggleListener = this.mListener;
                if (onToggleListener != null) {
                    onToggleListener.onToggleChanged(this, true);
                }
            } else if (z) {
                this.isOpened = false;
                OnToggleListener onToggleListener2 = this.mListener;
                if (onToggleListener2 != null) {
                    onToggleListener2.onToggleChanged(this, false);
                }
            }
        } else if (action == 2) {
            this.mState = 1;
            this.mCurrentX = motionEvent.getX();
        }
        invalidate();
        return true;
    }

    public void setOnToggleListener(OnToggleListener onToggleListener) {
        this.mListener = onToggleListener;
    }
}
