package com.itextpdf.text.pdf;

/* JADX INFO: loaded from: classes.dex */
public interface ICachedColorSpace {
    boolean equals(Object obj);

    PdfObject getPdfObject(PdfWriter pdfWriter);

    int hashCode();
}
