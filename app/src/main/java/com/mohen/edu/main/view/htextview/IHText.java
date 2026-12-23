package com.mohen.edu.main.view.htextview;

import android.graphics.Canvas;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes2.dex */
public interface IHText {
    void animateText(CharSequence charSequence);

    void init(HTextView hTextView, AttributeSet attributeSet, int i);

    void onDraw(Canvas canvas);

    void reset(CharSequence charSequence);
}
