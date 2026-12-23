package com.mohen.edu.main.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.AbsoluteLayout;
import com.mohen.edu.main.util.ToastUtils;

/* JADX INFO: loaded from: classes2.dex */
public class QiangdaView extends AbsoluteLayout {
    private Context mContext;

    public QiangdaView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mContext = context;
    }

    public QiangdaView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mContext = context;
    }

    public QiangdaView(Context context) {
        super(context);
        this.mContext = context;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        String name = motionEvent.getDevice().getName();
        if (name.equals("waltopPen") || name.equals("wacom_w8001") || name.endsWith("Hanvon electromagnetic pen")) {
            ToastUtils.showToast(this.mContext, "请用手抢答!");
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
