package com.itextpdf.text.pdf;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class PdfRendition extends PdfDictionary {
    PdfRendition(String str, PdfFileSpecification pdfFileSpecification, String str2) throws IOException {
        put(PdfName.f382S, new PdfName("MR"));
        put(PdfName.f350N, new PdfString("Rendition for " + str));
        put(PdfName.f297C, new PdfMediaClipData(str, pdfFileSpecification, str2));
    }
}
