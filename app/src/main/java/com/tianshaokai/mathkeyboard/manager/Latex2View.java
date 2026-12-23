package com.tianshaokai.mathkeyboard.manager;

/* JADX INFO: loaded from: classes2.dex */
public class Latex2View {
    public static MathFormula getFormulaType(String latex) {
        if (latex.equals(LatexConstant.Fraction)) {
            return MathFormula.Fraction;
        }
        if (latex.equals(LatexConstant.Sqrt)) {
            return MathFormula.Sqrt;
        }
        return null;
    }
}
