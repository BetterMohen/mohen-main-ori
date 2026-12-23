package com.itextpdf.text.pdf;

/* JADX INFO: loaded from: classes.dex */
public class PdfTransparencyGroup extends PdfDictionary {
    public PdfTransparencyGroup() {
        put(PdfName.f382S, PdfName.TRANSPARENCY);
    }

    public void setIsolated(boolean z) {
        if (z) {
            put(PdfName.f338I, PdfBoolean.PDFTRUE);
        } else {
            remove(PdfName.f338I);
        }
    }

    public void setKnockout(boolean z) {
        if (z) {
            put(PdfName.f345K, PdfBoolean.PDFTRUE);
        } else {
            remove(PdfName.f345K);
        }
    }
}
