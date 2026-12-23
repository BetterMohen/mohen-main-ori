package com.tianshaokai.mathkeyboard.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.mohen.practice.R;
import com.tianshaokai.mathkeyboard.manager.ConvertResult;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import com.tianshaokai.mathkeyboard.manager.MathFormulaFactory;

/* JADX INFO: loaded from: classes2.dex */
public class SuperiorView extends FormulaView {
    private static final String TAG = "SuperiorView";
    private LinearLayout llyParamRoot;
    private LinearLayout superior1_root;
    private TextView tvSuperior;

    @Override // com.tianshaokai.mathkeyboard.widget.FormulaView
    public boolean isSpecial(String clickName) {
        return true;
    }

    @Override // com.tianshaokai.mathkeyboard.widget.FormulaView
    public void parseLatexString(String string) {
    }

    public SuperiorView(Context context, int level, String superior) {
        super(context, level);
        initView(superior);
    }

    protected SuperiorView(Context context, AttributeSet attrs) {
        super(context, attrs);
        initView(null);
    }

    protected SuperiorView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView(null);
    }

    private void initView(String superior) {
        Log.d(TAG, "--->添加******公式, 级别：" + this.level);
        if (this.level == 1) {
            LayoutInflater.from(getContext()).inflate(R.layout.layout_latex_superior_1, this);
        } else if (this.level == 2) {
            LayoutInflater.from(getContext()).inflate(R.layout.layout_latex_superior_2, this);
        } else {
            LayoutInflater.from(getContext()).inflate(R.layout.layout_latex_superior_3, this);
        }
        this.superior1_root = (LinearLayout) findViewById(R.id.superior_root);
        TextView textView = (TextView) findViewById(R.id.tvSuperior);
        this.tvSuperior = textView;
        textView.setText(superior);
        this.llyParamRoot = (LinearLayout) findViewById(R.id.llyParamRoot);
        setCanClickView(this.superior1_root, false, true);
        setCanClickView(this.llyParamRoot, true, false);
        if (superior == null || superior.isEmpty()) {
            return;
        }
        addChildView(getResources().getResourceEntryName(R.id.llyPower), -1, new MathFormulaFactory().newInstance(getContext(), String.valueOf(superior), this.level + 1));
    }

    @Override // com.tianshaokai.mathkeyboard.widget.FormulaView
    public void toLatexString(ConvertResult convertResult) {
        toLatexString(this.llyParamRoot, convertResult);
        if (convertResult.isSuccess) {
            String string = this.tvSuperior.getText().toString();
            if (string.equals("°")) {
                convertResult.message += "^";
                convertResult.message += LatexConstant.Brace_Left;
                convertResult.message += "\\circ";
                convertResult.message += "}";
                return;
            }
            convertResult.message += string;
        }
    }
}
