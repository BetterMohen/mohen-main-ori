package com.mohen.edu.main.note;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes.dex */
public class LinearlayouSVG extends LinearLayout {
    public LinearlayouSVG(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public LinearlayouSVG(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public LinearlayouSVG(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent == null || motionEvent.getDevice() == null) {
            return false;
        }
        String name = motionEvent.getDevice().getName();
        if (name.equals("waltopPen") || name.equals("wacom_w8001") || name.endsWith("Hanvon electromagnetic pen")) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }
}
