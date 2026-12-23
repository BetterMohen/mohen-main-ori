package com.tianshaokai.mathkeyboard.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.mohen.practice.R;
import com.tianshaokai.mathkeyboard.manager.ConvertResult;

/* JADX INFO: loaded from: classes2.dex */
public class AngleView extends FormulaView {
    private static final String TAG = "AngleView";
    private LinearLayout angle_root;
    private LinearLayout llyParamRoot;

    @Override // com.tianshaokai.mathkeyboard.widget.FormulaView
    public void parseLatexString(String string) {
    }

    public AngleView(Context context, int level) {
        super(context, level);
        initView();
    }

    protected AngleView(Context context, AttributeSet attrs) {
        super(context, attrs);
        initView();
    }

    protected AngleView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView();
    }

    private void initView() {
        Log.d(TAG, "--->添加三角公式, 级别：" + this.level);
        if (this.level == 1) {
            LayoutInflater.from(getContext()).inflate(R.layout.layout_latex_angle_1, this);
        } else if (this.level == 2) {
            LayoutInflater.from(getContext()).inflate(R.layout.layout_latex_angle_2, this);
        } else {
            LayoutInflater.from(getContext()).inflate(R.layout.layout_latex_angle_3, this);
        }
        this.angle_root = (LinearLayout) findViewById(R.id.angle_root);
        this.llyParamRoot = (LinearLayout) findViewById(R.id.llyParamRoot);
        setCanClickView(this.angle_root, false, true);
        setCanClickView(this.llyParamRoot, true, false);
    }

    @Override // com.tianshaokai.mathkeyboard.widget.FormulaView
    public void toLatexString(ConvertResult convertResult) {
        convertResult.message += "\\angle ";
        toLatexString(this.llyParamRoot, convertResult);
    }
}
