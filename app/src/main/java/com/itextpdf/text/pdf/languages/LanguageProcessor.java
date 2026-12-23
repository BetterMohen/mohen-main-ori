package com.itextpdf.text.pdf.languages;

/* JADX INFO: loaded from: classes.dex */
public interface LanguageProcessor {
    boolean isRTL();

    String process(String str);
}
