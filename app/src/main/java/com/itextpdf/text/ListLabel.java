package com.itextpdf.text;

import com.itextpdf.text.pdf.PdfName;

/* JADX INFO: loaded from: classes.dex */
public class ListLabel extends ListBody {
    protected float indentation;
    protected PdfName role;

    @Deprecated
    public boolean getTagLabelContent() {
        return false;
    }

    @Override // com.itextpdf.text.ListBody, com.itextpdf.text.pdf.interfaces.IAccessibleElement
    public boolean isInline() {
        return true;
    }

    @Deprecated
    public void setTagLabelContent(boolean z) {
    }

    protected ListLabel(ListItem listItem) {
        super(listItem);
        this.role = PdfName.LBL;
        this.indentation = 0.0f;
    }

    @Override // com.itextpdf.text.ListBody, com.itextpdf.text.pdf.interfaces.IAccessibleElement
    public PdfName getRole() {
        return this.role;
    }

    @Override // com.itextpdf.text.ListBody, com.itextpdf.text.pdf.interfaces.IAccessibleElement
    public void setRole(PdfName pdfName) {
        this.role = pdfName;
    }

    public float getIndentation() {
        return this.indentation;
    }

    public void setIndentation(float f) {
        this.indentation = f;
    }
}
