package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class TextStyleMappingNotFoundException extends JMathTeXException {
    protected TextStyleMappingNotFoundException(String styleName) {
        super("No mapping found for the text style '" + styleName + "'! Insert a <" + DefaultTeXFontParser.STYLE_MAPPING_EL + ">-element in '" + DefaultTeXFontParser.RESOURCE_NAME + "'.");
    }
}
