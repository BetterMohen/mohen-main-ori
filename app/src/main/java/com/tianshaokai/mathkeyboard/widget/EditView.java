package com.tianshaokai.mathkeyboard.widget;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class EditView extends FormulaView {
    private static final String TAG = "EditView";

    public void setText(String text) {
    }

    public EditView(Context context) {
        super(context, 1);
        initView();
    }

    public EditView(Context context, AttributeSet attrs) {
        super(context, attrs);
        initView();
    }

    public EditView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView();
    }

    private void initView() {
        Log.d(TAG, "添加编辑框");
        this.latexView = getClass().getSimpleName();
        setBackgroundColor(Color.parseColor("#dddddd"));
        setCanClickView(this, false, true);
    }
}
