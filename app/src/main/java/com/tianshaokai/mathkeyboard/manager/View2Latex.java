package com.tianshaokai.mathkeyboard.manager;

import com.tianshaokai.mathkeyboard.widget.FormulaView;

/* JADX INFO: loaded from: classes2.dex */
public class View2Latex {
    public static String getLatexName(FormulaView formulaView) {
        String simpleName = formulaView.getClass().getSimpleName();
        if (simpleName.equals("FractionView")) {
            return LatexConstant.Fraction;
        }
        if (simpleName.equals("SqrtView") || simpleName.equals("Sqrt2View")) {
            return LatexConstant.Sqrt;
        }
        return null;
    }
}
