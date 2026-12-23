package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class InvalidDelimiterException extends JMathTeXException {
    protected InvalidDelimiterException(String symbolName) {
        super("The symbol with the name '" + symbolName + "' is not defined as a delimiter (" + TeXSymbolParser.DELIMITER_ATTR + "='true') in '" + TeXSymbolParser.RESOURCE_NAME + "'!");
    }

    protected InvalidDelimiterException(char ch, String symbolName) {
        super("The character '" + ch + "' is mapped to a symbol with the name '" + symbolName + "', but that symbol is not defined as a delimiter (" + TeXSymbolParser.DELIMITER_ATTR + "='true') in '" + TeXSymbolParser.RESOURCE_NAME + "'!");
    }
}
