package com.tianshaokai.mathkeyboard.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.mohen.practice.R;
import com.tianshaokai.mathkeyboard.manager.ConvertResult;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;

/* JADX INFO: loaded from: classes2.dex */
public class SumView extends FormulaView {
    private static final String TAG = "SumView";
    private LinearLayout ll_DownRoot;
    private LinearLayout ll_Root;
    private LinearLayout ll_UpRoot;

    @Override // com.tianshaokai.mathkeyboard.widget.FormulaView
    public void parseLatexString(String string) {
    }

    public SumView(Context context, int level) {
        super(context, level);
        initView();
    }

    protected SumView(Context context, AttributeSet attrs) {
        super(context, attrs);
        initView();
    }

    protected SumView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView();
    }

    private void initView() {
        Log.d(TAG, "--->添加分数公式, 级别：" + this.level);
        if (this.level == 1) {
            LayoutInflater.from(getContext()).inflate(R.layout.layout_latex_sum_1, this);
        } else if (this.level == 2) {
            LayoutInflater.from(getContext()).inflate(R.layout.layout_latex_sum_2, this);
        } else {
            LayoutInflater.from(getContext()).inflate(R.layout.layout_latex_sum_3, this);
        }
        this.ll_Root = (LinearLayout) findViewById(R.id.sum_root);
        this.ll_UpRoot = (LinearLayout) findViewById(R.id.sum_up_root);
        this.ll_DownRoot = (LinearLayout) findViewById(R.id.sum_down_root);
        setCanClickView(this.ll_Root, false, true);
        setCanClickView(this.ll_UpRoot, true, false);
        setCanClickView(this.ll_DownRoot, false, false);
    }

    @Override // com.tianshaokai.mathkeyboard.widget.FormulaView
    public void toLatexString(ConvertResult convertResult) {
        convertResult.message += "\\sum_";
        convertResult.message += LatexConstant.Brace_Left;
        toLatexString(this.ll_DownRoot, convertResult);
        if (convertResult.isSuccess) {
            convertResult.message += "}";
            convertResult.message += "^";
            convertResult.message += LatexConstant.Brace_Left;
            toLatexString(this.ll_UpRoot, convertResult);
            if (convertResult.isSuccess) {
                convertResult.message += "}";
            }
        }
    }
}
