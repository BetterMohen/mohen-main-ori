package com.itextpdf.text.pdf.collection;

import com.itextpdf.text.pdf.PdfDictionary;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfString;

/* JADX INFO: loaded from: classes.dex */
public class PdfCollection extends PdfDictionary {
    public static final int CUSTOM = 3;
    public static final int DETAILS = 0;
    public static final int HIDDEN = 2;
    public static final int TILE = 1;

    public PdfCollection(int i) {
        super(PdfName.COLLECTION);
        if (i == 1) {
            put(PdfName.VIEW, PdfName.f387T);
            return;
        }
        if (i == 2) {
            put(PdfName.VIEW, PdfName.f329H);
        } else if (i == 3) {
            put(PdfName.VIEW, PdfName.f297C);
        } else {
            put(PdfName.VIEW, PdfName.f307D);
        }
    }

    public void setInitialDocument(String str) {
        put(PdfName.f307D, new PdfString(str, null));
    }

    public void setSchema(PdfCollectionSchema pdfCollectionSchema) {
        put(PdfName.SCHEMA, pdfCollectionSchema);
    }

    public PdfCollectionSchema getSchema() {
        return (PdfCollectionSchema) get(PdfName.SCHEMA);
    }

    public void setSort(PdfCollectionSort pdfCollectionSort) {
        put(PdfName.SORT, pdfCollectionSort);
    }
}
