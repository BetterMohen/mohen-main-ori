package com.tianshaokai.mathkeyboard.utils;

import android.view.View;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public abstract class NoDoubleClickListener implements View.OnClickListener {
    public static final int MIN_CLICK_DELAY_TIME = 1000;
    private long lastClickTime = 0;

    protected abstract void onNoDoubleClick(View v);

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        if (timeInMillis - this.lastClickTime > 1000) {
            this.lastClickTime = timeInMillis;
            onNoDoubleClick(v);
        }
    }
}
