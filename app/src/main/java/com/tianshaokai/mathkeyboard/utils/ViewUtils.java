package com.tianshaokai.mathkeyboard.utils;

import android.graphics.RectF;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class ViewUtils {
    public static RectF getViewRectOnScreen(View view) {
        if (view == null) {
            return null;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return new RectF(iArr[0], iArr[1], measuredWidth + iArr[0], measuredHeight + iArr[1]);
    }

    public static int getViewHeight(View view) {
        RectF viewRectOnScreen = getViewRectOnScreen(view);
        return (int) (viewRectOnScreen.bottom - viewRectOnScreen.top);
    }
}
