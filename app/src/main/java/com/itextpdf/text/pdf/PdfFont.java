package com.itextpdf.text.pdf;

import com.itextpdf.text.ExceptionConverter;

/* JADX INFO: loaded from: classes.dex */
class PdfFont implements Comparable<PdfFont> {
    private BaseFont font;
    protected float hScale = 1.0f;
    private float size;

    PdfFont(BaseFont baseFont, float f) {
        this.size = f;
        this.font = baseFont;
    }

    @Override // java.lang.Comparable
    public int compareTo(PdfFont pdfFont) {
        if (pdfFont == null) {
            return -1;
        }
        try {
            if (this.font != pdfFont.font) {
                return 1;
            }
            return size() != pdfFont.size() ? 2 : 0;
        } catch (ClassCastException unused) {
            return -2;
        }
    }

    float size() {
        return this.size;
    }

    float width() {
        return width(32);
    }

    float width(int i) {
        return this.font.getWidthPoint(i, this.size) * this.hScale;
    }

    float width(String str) {
        return this.font.getWidthPoint(str, this.size) * this.hScale;
    }

    BaseFont getFont() {
        return this.font;
    }

    static PdfFont getDefaultFont() {
        try {
            return new PdfFont(BaseFont.createFont("Helvetica", "Cp1252", false), 12.0f);
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }

    void setHorizontalScaling(float f) {
        this.hScale = f;
    }

    float getHorizontalScaling() {
        return this.hScale;
    }
}
