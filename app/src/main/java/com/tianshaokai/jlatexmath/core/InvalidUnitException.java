package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class InvalidUnitException extends JMathTeXException {
    protected InvalidUnitException() {
        super("The delimiter type was not valid! Use one of the unit constants from the class 'TeXConstants'.");
    }
}
