package com.mohen.practice.utils;

import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.RadioButton;

/* JADX INFO: loaded from: classes2.dex */
public class ViewUtil {
    public static void setRadioButtonCompoundDrawable(RadioButton view, Drawable drawable, int width, int height, int marginTop) {
        drawable.setBounds(0, marginTop, width, height + marginTop);
        view.setCompoundDrawables(null, drawable, null, null);
    }

    public static void setViewVisible(View... views) {
        for (View view : views) {
            view.setVisibility(0);
        }
    }

    public static void setViewInvisible(View... views) {
        for (View view : views) {
            view.setVisibility(4);
        }
    }

    public static void setViewGone(View... views) {
        for (View view : views) {
            view.setVisibility(8);
        }
    }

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

    public static int dip2px(Context context, float dpValue) {
        return (int) ((dpValue * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int px2dip(Context context, float pxValue) {
        return (int) ((pxValue / context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
