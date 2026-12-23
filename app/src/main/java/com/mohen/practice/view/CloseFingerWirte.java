package com.mohen.practice.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.mohen.practice.MyApplication;

/* JADX INFO: loaded from: classes2.dex */
public class CloseFingerWirte extends FrameLayout {
    private boolean isSolidWiser;

    public CloseFingerWirte(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.isSolidWiser = false;
    }

    public CloseFingerWirte(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.isSolidWiser = false;
    }

    public CloseFingerWirte(Context context) {
        super(context);
        this.isSolidWiser = false;
    }

    public void setWiserSolid(boolean isSolidWiser) {
        this.isSolidWiser = isSolidWiser;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent event) {
        if (event == null || event.getDevice() == null) {
            return false;
        }
        event.getDevice().getName();
        Log.d("johnson", "use finger write is " + MyApplication.isUseFingerWrite());
        if (MyApplication.isUseFingerWrite() || event.getToolType(0) != 1) {
            return super.dispatchTouchEvent(event);
        }
        return false;
    }
}
