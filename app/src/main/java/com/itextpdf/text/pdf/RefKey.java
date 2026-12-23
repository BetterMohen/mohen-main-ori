package com.itextpdf.text.pdf;

import org.apache.http.message.TokenParser;

/* JADX INFO: loaded from: classes.dex */
public class RefKey {
    int gen;
    int num;

    RefKey(int i, int i2) {
        this.num = i;
        this.gen = i2;
    }

    public RefKey(PdfIndirectReference pdfIndirectReference) {
        this.num = pdfIndirectReference.getNumber();
        this.gen = pdfIndirectReference.getGeneration();
    }

    RefKey(PRIndirectReference pRIndirectReference) {
        this.num = pRIndirectReference.getNumber();
        this.gen = pRIndirectReference.getGeneration();
    }

    public int hashCode() {
        return (this.gen << 16) + this.num;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RefKey)) {
            return false;
        }
        RefKey refKey = (RefKey) obj;
        return this.gen == refKey.gen && this.num == refKey.num;
    }

    public String toString() {
        return Integer.toString(this.num) + TokenParser.f809SP + this.gen;
    }
}
