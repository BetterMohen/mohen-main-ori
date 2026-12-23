package com.itextpdf.text.pdf.languages;

import com.itextpdf.text.pdf.BidiLine;

/* JADX INFO: loaded from: classes.dex */
public class HebrewProcessor implements LanguageProcessor {
    protected int runDirection;

    @Override // com.itextpdf.text.pdf.languages.LanguageProcessor
    public boolean isRTL() {
        return true;
    }

    public HebrewProcessor() {
        this.runDirection = 3;
    }

    public HebrewProcessor(int i) {
        this.runDirection = i;
    }

    @Override // com.itextpdf.text.pdf.languages.LanguageProcessor
    public String process(String str) {
        return BidiLine.processLTR(str, this.runDirection, 0);
    }
}
