package com.mohen.practice.utils;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes2.dex */
public class TouchListener implements View.OnTouchListener {
    private static final int DRAG = 1;
    private static final int ZOOM = 2;
    private ImageView imageView;
    private PointF midPoint;
    private float startDis;
    private PointF startPoint = new PointF();
    private Matrix matrix = new Matrix();
    private Matrix currentMatrix = new Matrix();
    private int mode = 0;

    public TouchListener(ImageView imageView) {
        this.imageView = imageView;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007b  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        int action = event.getAction() & 255;
        if (action == 0) {
            this.mode = 1;
            this.currentMatrix.set(this.imageView.getImageMatrix());
            this.startPoint.set(event.getX(), event.getY());
        } else if (action == 1) {
            this.mode = 0;
        } else if (action == 2) {
            int i = this.mode;
            if (i == 1) {
                float x = event.getX() - this.startPoint.x;
                float y = event.getY() - this.startPoint.y;
                this.matrix.set(this.currentMatrix);
                this.matrix.postTranslate(x, y);
            } else if (i == 2) {
                float fDistance = distance(event);
                if (fDistance > 10.0f) {
                    float f = fDistance / this.startDis;
                    this.matrix.set(this.currentMatrix);
                    this.matrix.postScale(f, f, this.midPoint.x, this.midPoint.y);
                }
            }
        } else if (action == 5) {
            this.mode = 2;
            float fDistance2 = distance(event);
            this.startDis = fDistance2;
            if (fDistance2 > 10.0f) {
                this.midPoint = mid(event);
                this.currentMatrix.set(this.imageView.getImageMatrix());
            }
        } else if (action == 6) {
            this.mode = 0;
        }
        this.imageView.setImageMatrix(this.matrix);
        return true;
    }

    public float distance(MotionEvent event) {
        float x = event.getX(1) - event.getX(0);
        float y = event.getY(1) - event.getY(0);
        return (float) Math.sqrt((x * x) + (y * y));
    }

    public static PointF mid(MotionEvent event) {
        return new PointF((event.getX(1) + event.getX(0)) / 2.0f, (event.getY(1) + event.getY(0)) / 2.0f);
    }
}
