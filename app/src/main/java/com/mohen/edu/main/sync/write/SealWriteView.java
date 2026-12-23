package com.mohen.edu.main.sync.write;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.mohen.edu.main.R;

/* JADX INFO: loaded from: classes2.dex */
public class SealWriteView extends LinearLayout {
    private String[] deviceNames;
    private boolean isWriteable;
    private OnDrawListener onDrawListener;

    public interface OnDrawListener {
        void end();

        void move();
    }

    public SealWriteView(Context context) {
        super(context);
        this.isWriteable = true;
        init(null, 0);
    }

    public SealWriteView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isWriteable = true;
        init(attributeSet, 0);
    }

    public SealWriteView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isWriteable = true;
        init(attributeSet, i);
    }

    private void init(AttributeSet attributeSet, int i) {
        this.deviceNames = getResources().getStringArray(R.array.support_devices);
    }

    public void setOnDrawListener(OnDrawListener onDrawListener) {
        this.onDrawListener = onDrawListener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        OnDrawListener onDrawListener;
        if (!this.isWriteable) {
            return false;
        }
        String name = motionEvent.getDevice().getName();
        boolean z = false;
        for (String str : this.deviceNames) {
            if (str.equals(name)) {
                z = true;
            }
        }
        if (!z) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 1) {
            OnDrawListener onDrawListener2 = this.onDrawListener;
            if (onDrawListener2 != null) {
                onDrawListener2.end();
            }
        } else if (action == 2 && (onDrawListener = this.onDrawListener) != null) {
            onDrawListener.move();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setWriteable(boolean z) {
        this.isWriteable = z;
    }
}
