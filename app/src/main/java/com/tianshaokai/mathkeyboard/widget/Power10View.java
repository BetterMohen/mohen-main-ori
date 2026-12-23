package com.tianshaokai.mathkeyboard.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.mohen.practice.R;
import com.tianshaokai.mathkeyboard.manager.ConvertResult;

/* JADX INFO: loaded from: classes2.dex */
public class Power10View extends FormulaView {
    private static final String TAG = "Power10View";
    private LinearLayout llyPower;
    private LinearLayout llyPowerRoot;

    public Power10View(Context context, int level) {
        super(context, level);
        initView();
    }

    public Power10View(Context context, AttributeSet attrs) {
        super(context, attrs);
        initView();
    }

    public Power10View(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initView();
    }

    private void initView() {
        Log.d(TAG, "--->添加10的幂次方公式, 级别：" + this.level);
        if (this.level == 1) {
            LayoutInflater.from(getContext()).inflate(R.layout.layout_latex_power10_1, this);
        } else if (this.level == 2) {
            LayoutInflater.from(getContext()).inflate(R.layout.layout_latex_power10_2, this);
        } else {
            LayoutInflater.from(getContext()).inflate(R.layout.layout_latex_power10_3, this);
        }
        this.llyPowerRoot = (LinearLayout) findViewById(R.id.llyPowerRoot);
        this.llyPower = (LinearLayout) findViewById(R.id.llyPower);
        setCanClickView(this.llyPowerRoot, false, true);
        setCanClickView(this.llyPower, true, false);
    }

    @Override // com.tianshaokai.mathkeyboard.widget.FormulaView
    public void toLatexString(ConvertResult convertResult) {
        convertResult.message += "\\times10^";
        toLatexString(this.llyPower, convertResult);
    }
}
