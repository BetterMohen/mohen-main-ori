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
public class PowerView extends FormulaView {
    private static final String TAG = "PowerView";
    private LinearLayout llyMultiplier;
    private LinearLayout llyPower;
    private LinearLayout llyPowerRoot;

    public PowerView(Context context, int level, String nultiplier, int power) {
        super(context, level);
        initView(nultiplier, power);
    }

    public PowerView(Context context, AttributeSet attrs) {
        super(context, attrs);
        initView(null, 0);
    }

    public PowerView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView(null, 0);
    }

    private void initView(String multiplier, int power) {
        Log.d(TAG, "--->添加幂次方公式, 级别：" + this.level);
        if (this.level == 1) {
            LayoutInflater.from(getContext()).inflate(R.layout.layout_latex_power_1, this);
        } else if (this.level == 2) {
            LayoutInflater.from(getContext()).inflate(R.layout.layout_latex_power_2, this);
        } else {
            LayoutInflater.from(getContext()).inflate(R.layout.layout_latex_power_3, this);
        }
        this.llyPowerRoot = (LinearLayout) findViewById(R.id.llyPowerRoot);
        this.llyMultiplier = (LinearLayout) findViewById(R.id.llyMultiplier);
        this.llyPower = (LinearLayout) findViewById(R.id.llyPower);
        setCanClickView(this.llyPowerRoot, false, true);
        setCanClickView(this.llyMultiplier, true, false);
        setCanClickView(this.llyPower, false, false);
        if (multiplier != null && !multiplier.isEmpty()) {
            for (int i = 0; i < multiplier.length(); i++) {
                addChildView(getResources().getResourceEntryName(R.id.llyMultiplier), -1, new MathFormulaFactory().newInstance(getContext(), String.valueOf(multiplier.charAt(i)), this.level));
            }
        }
        if (power != 0) {
            addChildView(getResources().getResourceEntryName(R.id.llyPower), -1, new MathFormulaFactory().newInstance(getContext(), String.valueOf(power), this.level + 1));
        }
    }

    @Override // com.tianshaokai.mathkeyboard.widget.FormulaView
    public boolean isSpecial(String clickName) {
        return clickName.equals(getResources().getResourceEntryName(this.llyMultiplier.getId()));
    }

    @Override // com.tianshaokai.mathkeyboard.widget.FormulaView
    public void toLatexString(ConvertResult convertResult) {
        toLatexString(this.llyMultiplier, convertResult);
        if (convertResult.isSuccess) {
            convertResult.message += "^";
            convertResult.message += LatexConstant.Brace_Left;
            toLatexString(this.llyPower, convertResult);
            if (convertResult.isSuccess) {
                convertResult.message += "}";
            }
        }
    }

    @Override // com.tianshaokai.mathkeyboard.widget.FormulaView
    public void parseLatexString(String string) {
        Log.d(TAG, "power latex：" + string);
        String[] strArrSplit = string.split("^");
        if (strArrSplit.length == 2) {
            parseLatexString(this.llyMultiplier, strArrSplit[0]);
            parseLatexString(this.llyMultiplier, strArrSplit[1].substring(1, strArrSplit[1].length() - 1));
        } else {
            Log.e(TAG, "计算出错：" + string);
        }
    }
}
