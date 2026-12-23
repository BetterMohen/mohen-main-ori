package com.tianshaokai.mathkeyboard.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.mohen.practice.R;
import com.tianshaokai.mathkeyboard.manager.ConvertResult;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import com.tianshaokai.mathkeyboard.manager.MathFormulaFactory;

/* JADX INFO: loaded from: classes2.dex */
public class SubScriptView extends FormulaView {
    private static final String TAG = "SubScriptView";
    private LinearLayout llyBase;
    private LinearLayout llySub;
    private LinearLayout llySubScriptRoot;

    @Override // com.tianshaokai.mathkeyboard.widget.FormulaView
    public void parseLatexString(String string) {
    }

    public SubScriptView(Context context, int level, String base, String sub) {
        super(context, level);
        initView(base, sub);
    }

    public SubScriptView(Context context, AttributeSet attrs) {
        super(context, attrs);
        initView(null, null);
    }

    public SubScriptView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView(null, null);
    }

    private void initView(String base, String sub) {
        Log.d(TAG, "--->添加下标公式, 级别：" + this.level);
        if (this.level == 1) {
            LayoutInflater.from(getContext()).inflate(R.layout.layout_latex_subscript_1, this);
        } else if (this.level == 2) {
            LayoutInflater.from(getContext()).inflate(R.layout.layout_latex_subscript_2, this);
        } else {
            LayoutInflater.from(getContext()).inflate(R.layout.layout_latex_subscript_3, this);
        }
        this.llySubScriptRoot = (LinearLayout) findViewById(R.id.llySubScriptRoot);
        this.llyBase = (LinearLayout) findViewById(R.id.llyBase);
        this.llySub = (LinearLayout) findViewById(R.id.llySub);
        setCanClickView(this.llySubScriptRoot, false, true);
        setCanClickView(this.llyBase, true, false);
        setCanClickView(this.llySub, false, false);
        if (base != null && !base.isEmpty()) {
            addChildView(getResources().getResourceEntryName(R.id.llyBase), -1, new MathFormulaFactory().newInstance(getContext(), String.valueOf(base), this.level));
        }
        if (sub == null || sub.isEmpty()) {
            return;
        }
        addChildView(getResources().getResourceEntryName(R.id.llySub), -1, new MathFormulaFactory().newInstance(getContext(), String.valueOf(sub), this.level + 1));
    }

    @Override // com.tianshaokai.mathkeyboard.widget.FormulaView
    public boolean isSpecial(String clickName) {
        return clickName.equals(getResources().getResourceEntryName(this.llyBase.getId()));
    }

    @Override // com.tianshaokai.mathkeyboard.widget.FormulaView
    public void toLatexString(ConvertResult convertResult) {
        toLatexString(this.llyBase, convertResult);
        convertResult.message += "_";
        convertResult.message += LatexConstant.Brace_Left;
        toLatexString(this.llySub, convertResult);
        if (convertResult.isSuccess) {
            convertResult.message += "}";
        }
    }
}
