package com.itextpdf.text.pdf;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class PdfIndirectReference extends PdfObject {
    protected int generation;
    protected int number;

    protected PdfIndirectReference() {
        super(0);
        this.generation = 0;
    }

    PdfIndirectReference(int i, int i2, int i3) {
        super(0, new StringBuffer().append(i2).append(" ").append(i3).append(" R").toString());
        this.number = i2;
        this.generation = i3;
    }

    protected PdfIndirectReference(int i, int i2) {
        this(i, i2, 0);
    }

    public int getNumber() {
        return this.number;
    }

    public int getGeneration() {
        return this.generation;
    }

    @Override // com.itextpdf.text.pdf.PdfObject
    public String toString() {
        return new StringBuffer().append(this.number).append(" ").append(this.generation).append(" R").toString();
    }

    @Override // com.itextpdf.text.pdf.PdfObject
    public void toPdf(PdfWriter pdfWriter, OutputStream outputStream) throws IOException {
        outputStream.write(PdfEncodings.convertToBytes(toString(), (String) null));
    }
}
