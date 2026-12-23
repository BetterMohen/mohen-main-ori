package com.itextpdf.text.pdf;

/* JADX INFO: loaded from: classes.dex */
public class StampContent extends PdfContentByte {
    PageResources pageResources;

    /* JADX INFO: renamed from: ps */
    PdfStamperImp.PageStamp f431ps;

    StampContent(PdfStamperImp pdfStamperImp, PdfStamperImp.PageStamp pageStamp) {
        super(pdfStamperImp);
        this.f431ps = pageStamp;
        this.pageResources = pageStamp.pageResources;
    }

    @Override // com.itextpdf.text.pdf.PdfContentByte
    public void setAction(PdfAction pdfAction, float f, float f2, float f3, float f4) {
        ((PdfStamperImp) this.writer).addAnnotation(this.writer.createAnnotation(f, f2, f3, f4, pdfAction, null), this.f431ps.pageN);
    }

    @Override // com.itextpdf.text.pdf.PdfContentByte
    public PdfContentByte getDuplicate() {
        return new StampContent((PdfStamperImp) this.writer, this.f431ps);
    }

    @Override // com.itextpdf.text.pdf.PdfContentByte
    PageResources getPageResources() {
        return this.pageResources;
    }

    @Override // com.itextpdf.text.pdf.PdfContentByte
    void addAnnotation(PdfAnnotation pdfAnnotation) {
        ((PdfStamperImp) this.writer).addAnnotation(pdfAnnotation, this.f431ps.pageN);
    }
}
