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
public class ArcView extends FormulaView {
    private static final String TAG = "ArcView";
    private LinearLayout ll_Point_root;
    private LinearLayout ll_Root;

    public ArcView(Context context, int level) {
        super(context, level);
        initView();
    }

    protected ArcView(Context context, AttributeSet attrs) {
        super(context, attrs);
        initView();
    }

    private void initView() {
        Log.d(TAG, "--->添加分数公式, 级别：" + this.level);
        if (this.level == 1) {
            LayoutInflater.from(getContext()).inflate(R.layout.layout_latex_arc_1, this);
        } else {
            LayoutInflater.from(getContext()).inflate(R.layout.layout_latex_arc_2, this);
        }
        this.ll_Root = (LinearLayout) findViewById(R.id.arc_root);
        this.ll_Point_root = (LinearLayout) findViewById(R.id.point_root);
        setCanClickView(this.ll_Root, false, true);
        setCanClickView(this.ll_Point_root, true, false);
    }

    @Override // com.tianshaokai.mathkeyboard.widget.FormulaView
    public void toLatexString(ConvertResult convertResult) {
        convertResult.message += "_";
        convertResult.message += LatexConstant.Brace_Left;
        toLatexString(this.ll_Point_root, convertResult);
        if (convertResult.isSuccess) {
            convertResult.message += "}";
            convertResult.message += "^{\\frown}";
        }
    }
}
