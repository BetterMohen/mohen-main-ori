package com.itextpdf.text.pdf;

import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.error_messages.MessageLocalization;
import com.itextpdf.text.factories.RomanAlphabetFactory;
import com.itextpdf.text.factories.RomanNumberFactory;
import com.itextpdf.text.html.HtmlTags;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class PdfPageLabels {
    public static final int DECIMAL_ARABIC_NUMERALS = 0;
    public static final int EMPTY = 5;
    public static final int LOWERCASE_LETTERS = 4;
    public static final int LOWERCASE_ROMAN_NUMERALS = 2;
    public static final int UPPERCASE_LETTERS = 3;
    public static final int UPPERCASE_ROMAN_NUMERALS = 1;
    static PdfName[] numberingStyle = {PdfName.f307D, PdfName.f372R, new PdfName("r"), PdfName.f285A, new PdfName(HtmlTags.f215A)};
    private HashMap<Integer, PdfDictionary> map = new HashMap<>();

    public PdfPageLabels() {
        addPageLabel(1, 0, null, 1);
    }

    public void addPageLabel(int i, int i2, String str, int i3) {
        if (i < 1 || i3 < 1) {
            throw new IllegalArgumentException(MessageLocalization.getComposedMessage("in.a.page.label.the.page.numbers.must.be.greater.or.equal.to.1", new Object[0]));
        }
        PdfDictionary pdfDictionary = new PdfDictionary();
        if (i2 >= 0 && i2 < numberingStyle.length) {
            pdfDictionary.put(PdfName.f382S, numberingStyle[i2]);
        }
        if (str != null) {
            pdfDictionary.put(PdfName.f363P, new PdfString(str, PdfObject.TEXT_UNICODE));
        }
        if (i3 != 1) {
            pdfDictionary.put(PdfName.f384ST, new PdfNumber(i3));
        }
        this.map.put(Integer.valueOf(i - 1), pdfDictionary);
    }

    public void addPageLabel(int i, int i2, String str) {
        addPageLabel(i, i2, str, 1);
    }

    public void addPageLabel(int i, int i2) {
        addPageLabel(i, i2, null, 1);
    }

    public void addPageLabel(PdfPageLabelFormat pdfPageLabelFormat) {
        addPageLabel(pdfPageLabelFormat.physicalPage, pdfPageLabelFormat.numberStyle, pdfPageLabelFormat.prefix, pdfPageLabelFormat.logicalPage);
    }

    public void removePageLabel(int i) {
        if (i <= 1) {
            return;
        }
        this.map.remove(Integer.valueOf(i - 1));
    }

    public PdfDictionary getDictionary(PdfWriter pdfWriter) {
        try {
            return PdfNumberTree.writeTree(this.map, pdfWriter);
        } catch (IOException e) {
            throw new ExceptionConverter(e);
        }
    }

    public static String[] getPageLabels(PdfReader pdfReader) {
        int numberOfPages = pdfReader.getNumberOfPages();
        PdfDictionary pdfDictionary = (PdfDictionary) PdfReader.getPdfObjectRelease(pdfReader.getCatalog().get(PdfName.PAGELABELS));
        if (pdfDictionary == null) {
            return null;
        }
        String[] strArr = new String[numberOfPages];
        HashMap<Integer, PdfObject> tree = PdfNumberTree.readTree(pdfDictionary);
        char cCharAt = 'D';
        String unicodeString = "";
        int iIntValue = 1;
        for (int i = 0; i < numberOfPages; i++) {
            Integer numValueOf = Integer.valueOf(i);
            if (tree.containsKey(numValueOf)) {
                PdfDictionary pdfDictionary2 = (PdfDictionary) PdfReader.getPdfObjectRelease(tree.get(numValueOf));
                iIntValue = pdfDictionary2.contains(PdfName.f384ST) ? ((PdfNumber) pdfDictionary2.get(PdfName.f384ST)).intValue() : 1;
                unicodeString = pdfDictionary2.contains(PdfName.f363P) ? ((PdfString) pdfDictionary2.get(PdfName.f363P)).toUnicodeString() : "";
                cCharAt = pdfDictionary2.contains(PdfName.f382S) ? ((PdfName) pdfDictionary2.get(PdfName.f382S)).toString().charAt(1) : 'e';
            }
            if (cCharAt == 'A') {
                strArr[i] = unicodeString + RomanAlphabetFactory.getUpperCaseString(iIntValue);
            } else if (cCharAt == 'R') {
                strArr[i] = unicodeString + RomanNumberFactory.getUpperCaseString(iIntValue);
            } else if (cCharAt == 'a') {
                strArr[i] = unicodeString + RomanAlphabetFactory.getLowerCaseString(iIntValue);
            } else if (cCharAt == 'e') {
                strArr[i] = unicodeString;
            } else if (cCharAt != 'r') {
                strArr[i] = unicodeString + iIntValue;
            } else {
                strArr[i] = unicodeString + RomanNumberFactory.getLowerCaseString(iIntValue);
            }
            iIntValue++;
        }
        return strArr;
    }

    public static PdfPageLabelFormat[] getPageLabelFormats(PdfReader pdfReader) {
        int i;
        PdfDictionary pdfDictionary = (PdfDictionary) PdfReader.getPdfObjectRelease(pdfReader.getCatalog().get(PdfName.PAGELABELS));
        if (pdfDictionary == null) {
            return null;
        }
        HashMap<Integer, PdfObject> tree = PdfNumberTree.readTree(pdfDictionary);
        Integer[] numArr = (Integer[]) tree.keySet().toArray(new Integer[tree.size()]);
        Arrays.sort(numArr);
        PdfPageLabelFormat[] pdfPageLabelFormatArr = new PdfPageLabelFormat[tree.size()];
        for (int i2 = 0; i2 < numArr.length; i2++) {
            Integer num = numArr[i2];
            PdfDictionary pdfDictionary2 = (PdfDictionary) PdfReader.getPdfObjectRelease(tree.get(num));
            int iIntValue = pdfDictionary2.contains(PdfName.f384ST) ? ((PdfNumber) pdfDictionary2.get(PdfName.f384ST)).intValue() : 1;
            String unicodeString = pdfDictionary2.contains(PdfName.f363P) ? ((PdfString) pdfDictionary2.get(PdfName.f363P)).toUnicodeString() : "";
            if (pdfDictionary2.contains(PdfName.f382S)) {
                char cCharAt = ((PdfName) pdfDictionary2.get(PdfName.f382S)).toString().charAt(1);
                if (cCharAt == 'A') {
                    i = 3;
                } else if (cCharAt == 'R') {
                    i = 1;
                } else if (cCharAt != 'a') {
                    i = cCharAt != 'r' ? 0 : 2;
                } else {
                    i = 4;
                }
            } else {
                i = 5;
            }
            pdfPageLabelFormatArr[i2] = new PdfPageLabelFormat(num.intValue() + 1, i, unicodeString, iIntValue);
        }
        return pdfPageLabelFormatArr;
    }

    public static class PdfPageLabelFormat {
        public int logicalPage;
        public int numberStyle;
        public int physicalPage;
        public String prefix;

        public PdfPageLabelFormat(int i, int i2, String str, int i3) {
            this.physicalPage = i;
            this.numberStyle = i2;
            this.prefix = str;
            this.logicalPage = i3;
        }
    }
}
