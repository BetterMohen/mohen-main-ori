package com.itextpdf.text.pdf.collection;

import com.itextpdf.text.pdf.PdfDictionary;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfNumber;
import com.itextpdf.text.pdf.PdfObject;
import com.itextpdf.text.pdf.PdfString;

/* JADX INFO: loaded from: classes.dex */
public class PdfTargetDictionary extends PdfDictionary {
    public PdfTargetDictionary(PdfTargetDictionary pdfTargetDictionary) {
        put(PdfName.f372R, PdfName.f363P);
        if (pdfTargetDictionary != null) {
            setAdditionalPath(pdfTargetDictionary);
        }
    }

    public PdfTargetDictionary(boolean z) {
        if (z) {
            put(PdfName.f372R, PdfName.f297C);
        } else {
            put(PdfName.f372R, PdfName.f363P);
        }
    }

    public void setEmbeddedFileName(String str) {
        put(PdfName.f350N, new PdfString(str, null));
    }

    public void setFileAttachmentPagename(String str) {
        put(PdfName.f363P, new PdfString(str, null));
    }

    public void setFileAttachmentPage(int i) {
        put(PdfName.f363P, new PdfNumber(i));
    }

    public void setFileAttachmentName(String str) {
        put(PdfName.f285A, new PdfString(str, PdfObject.TEXT_UNICODE));
    }

    public void setFileAttachmentIndex(int i) {
        put(PdfName.f285A, new PdfNumber(i));
    }

    public void setAdditionalPath(PdfTargetDictionary pdfTargetDictionary) {
        put(PdfName.f387T, pdfTargetDictionary);
    }
}
