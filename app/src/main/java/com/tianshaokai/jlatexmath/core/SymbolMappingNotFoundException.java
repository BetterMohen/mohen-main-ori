package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class SymbolMappingNotFoundException extends JMathTeXException {
    protected SymbolMappingNotFoundException(String symbolName) {
        super("No mapping found for the symbol '" + symbolName + "'! Insert a <" + DefaultTeXFontParser.SYMBOL_MAPPING_EL + ">-element in '" + DefaultTeXFontParser.RESOURCE_NAME + "'.");
    }
}
