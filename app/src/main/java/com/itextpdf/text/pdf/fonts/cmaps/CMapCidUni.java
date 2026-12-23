package com.itextpdf.text.pdf.fonts.cmaps;

import com.itextpdf.text.Utilities;
import com.itextpdf.text.pdf.IntHashtable;
import com.itextpdf.text.pdf.PdfNumber;
import com.itextpdf.text.pdf.PdfObject;
import com.itextpdf.text.pdf.PdfString;

/* JADX INFO: loaded from: classes.dex */
public class CMapCidUni extends AbstractCMap {
    private IntHashtable map = new IntHashtable(65537);

    @Override // com.itextpdf.text.pdf.fonts.cmaps.AbstractCMap
    void addChar(PdfString pdfString, PdfObject pdfObject) {
        int iCharAt;
        if (pdfObject instanceof PdfNumber) {
            String strDecodeStringToUnicode = decodeStringToUnicode(pdfString);
            if (Utilities.isSurrogatePair(strDecodeStringToUnicode, 0)) {
                iCharAt = Utilities.convertToUtf32(strDecodeStringToUnicode, 0);
            } else {
                iCharAt = strDecodeStringToUnicode.charAt(0);
            }
            this.map.put(((PdfNumber) pdfObject).intValue(), iCharAt);
        }
    }

    public int lookup(int i) {
        return this.map.get(i);
    }
}
