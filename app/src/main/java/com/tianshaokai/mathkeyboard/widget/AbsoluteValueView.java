package com.tianshaokai.mathkeyboard.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.mohen.practice.R;
import com.tianshaokai.mathkeyboard.manager.ConvertResult;

/* JADX INFO: loaded from: classes2.dex */
public class AbsoluteValueView extends FormulaView {
    private static final String TAG = "AbsoluteValueView";
    private LinearLayout llyVmatrix;
    private LinearLayout llyVmatrixRoot;

    @Override // com.tianshaokai.mathkeyboard.widget.FormulaView
    public boolean isSpecial(String clickName) {
        return true;
    }

    @Override // com.tianshaokai.mathkeyboard.widget.FormulaView
    public void parseLatexString(String string) {
    }

    public AbsoluteValueView(Context context, int level) {
        super(context, level);
        initView();
    }

    public AbsoluteValueView(Context context, AttributeSet attrs) {
        super(context, attrs);
        initView();
    }

    public AbsoluteValueView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView();
    }

    private void initView() {
        Log.d(TAG, "--->添加矩阵组公式, 级别：" + this.level);
        if (this.level == 1) {
            LayoutInflater.from(getContext()).inflate(R.layout.layout_latex_absolute_value_1, this);
        } else if (this.level == 2) {
            LayoutInflater.from(getContext()).inflate(R.layout.layout_latex_absolute_value_2, this);
        } else {
            LayoutInflater.from(getContext()).inflate(R.layout.layout_latex_absolute_value_3, this);
        }
        this.llyVmatrixRoot = (LinearLayout) findViewById(R.id.llyVmatrixRoot);
        this.llyVmatrix = (LinearLayout) findViewById(R.id.llyVmatrix);
        setCanClickView(this.llyVmatrixRoot, false, true);
        setCanClickView(this.llyVmatrix, true, false);
    }

    @Override // com.tianshaokai.mathkeyboard.widget.FormulaView
    public void toLatexString(ConvertResult convertResult) {
        convertResult.message += "\\left|";
        toLatexString(this.llyVmatrix, convertResult);
        if (convertResult.isSuccess) {
            convertResult.message += "\\right|";
        }
    }
}
