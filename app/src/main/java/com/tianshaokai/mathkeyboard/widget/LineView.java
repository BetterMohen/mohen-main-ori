package com.tianshaokai.mathkeyboard.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import com.mohen.practice.R;

/* JADX INFO: loaded from: classes2.dex */
public class LineView extends FormulaView {
    private static final String TAG = "LineView";

    @Override // com.tianshaokai.mathkeyboard.widget.FormulaView
    public boolean isRootSelected() {
        return true;
    }

    public LineView(Context context, int level) {
        super(context, 1);
        initView(level);
    }

    public LineView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public LineView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    private void initView(int level) {
        Log.d(TAG, "添加编辑竖线");
        this.latexView = getClass().getSimpleName();
        if (level == 1) {
            LayoutInflater.from(getContext()).inflate(R.layout.layout_latex_line_1, this);
        } else if (level == 2) {
            LayoutInflater.from(getContext()).inflate(R.layout.layout_latex_line_2, this);
        } else {
            LayoutInflater.from(getContext()).inflate(R.layout.layout_latex_line_3, this);
        }
    }
}
