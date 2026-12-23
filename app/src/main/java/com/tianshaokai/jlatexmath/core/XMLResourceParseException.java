package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class XMLResourceParseException extends ResourceParseException {
    public XMLResourceParseException(String resourceName, String elementName, String attributeName, String msg) {
        super(resourceName + ": invalid <" + elementName + ">-element found: attribute '" + attributeName + "' " + (msg == null ? "is required!" : msg));
    }

    public XMLResourceParseException(String resourceName, String elementName, String attributeName, String msg, Throwable e) {
        super(resourceName + ": invalid <" + elementName + ">-element found: attribute '" + attributeName + "' " + (msg == null ? "is required!" : msg), e);
    }

    public XMLResourceParseException(String resourceName, String elementName) {
        super(resourceName + ": the required <" + elementName + ">-element is not found!");
    }

    public XMLResourceParseException(String resourceName, Throwable e) {
        super(resourceName, e);
    }

    public XMLResourceParseException(String msg) {
        super(msg);
    }
}
