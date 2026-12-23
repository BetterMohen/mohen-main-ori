package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class FormulaNotFoundException extends JMathTeXException {
    protected FormulaNotFoundException(String name) {
        super("There's no predefined TeXFormula with the name '" + name + "' defined in '" + PredefinedTeXFormulaParser.RESOURCE_NAME + "'!");
    }
}
