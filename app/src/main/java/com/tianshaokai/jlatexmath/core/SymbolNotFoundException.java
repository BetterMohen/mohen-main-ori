package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class SymbolNotFoundException extends JMathTeXException {
    protected SymbolNotFoundException(String name) {
        super("There's no symbol with the name '" + name + "' defined in '" + TeXSymbolParser.RESOURCE_NAME + "'!");
    }
}
