package com.mohen.edu.main.util;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.RadioButton;

/* JADX INFO: loaded from: classes2.dex */
public class ViewUtil {
    public static void setRadioButtonCompoundDrawable(RadioButton radioButton, Drawable drawable, int i, int i2, int i3) {
        drawable.setBounds(0, i3, i, i2 + i3);
        radioButton.setCompoundDrawables(null, drawable, null, null);
    }

    public static void setViewVisible(View... viewArr) {
        for (View view : viewArr) {
            view.setVisibility(0);
        }
    }

    public static void setViewInvisible(View... viewArr) {
        for (View view : viewArr) {
            view.setVisibility(4);
        }
    }

    public static void setViewGone(View... viewArr) {
        for (View view : viewArr) {
            view.setVisibility(8);
        }
    }
}
