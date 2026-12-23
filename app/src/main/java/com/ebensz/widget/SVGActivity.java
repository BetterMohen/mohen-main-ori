package com.ebensz.widget;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class SVGActivity extends Activity {
    protected View mListenView;
    protected View.OnTouchListener mOnTouchListener;
    private int[] mPosition = new int[2];

    public void setOnTouchListener(View view, View.OnTouchListener onTouchListener) {
        this.mListenView = view;
        this.mOnTouchListener = onTouchListener;
        if (view != null) {
            view.getLocationInWindow(this.mPosition);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View.OnTouchListener onTouchListener = this.mOnTouchListener;
        if (onTouchListener != null) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            View view = this.mListenView;
            int[] iArr = this.mPosition;
            motionEvent.setLocation(x - iArr[0], y - iArr[1]);
            if (onTouchListener.onTouch(view, motionEvent)) {
                return true;
            }
            motionEvent.setLocation(x, y);
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
