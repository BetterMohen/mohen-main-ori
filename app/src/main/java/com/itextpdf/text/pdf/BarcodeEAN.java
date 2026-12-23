package com.itextpdf.text.pdf;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.error_messages.MessageLocalization;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Image;
import java.awt.image.MemoryImageSource;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class BarcodeEAN extends Barcode {
    private static final int EVEN = 1;
    private static final int ODD = 0;
    private static final int TOTALBARS_EAN13 = 59;
    private static final int TOTALBARS_EAN8 = 43;
    private static final int TOTALBARS_SUPP2 = 13;
    private static final int TOTALBARS_SUPP5 = 31;
    private static final int TOTALBARS_UPCE = 33;
    private static final int[] GUARD_EMPTY = new int[0];
    private static final int[] GUARD_UPCA = {0, 2, 4, 6, 28, 30, 52, 54, 56, 58};
    private static final int[] GUARD_EAN13 = {0, 2, 28, 30, 56, 58};
    private static final int[] GUARD_EAN8 = {0, 2, 20, 22, 40, 42};
    private static final int[] GUARD_UPCE = {0, 2, 28, 30, 32};
    private static final float[] TEXTPOS_EAN13 = {6.5f, 13.5f, 20.5f, 27.5f, 34.5f, 41.5f, 53.5f, 60.5f, 67.5f, 74.5f, 81.5f, 88.5f};
    private static final float[] TEXTPOS_EAN8 = {6.5f, 13.5f, 20.5f, 27.5f, 39.5f, 46.5f, 53.5f, 60.5f};
    private static final byte[][] BARS = {new byte[]{3, 2, 1, 1}, new byte[]{2, 2, 2, 1}, new byte[]{2, 1, 2, 2}, new byte[]{1, 4, 1, 1}, new byte[]{1, 1, 3, 2}, new byte[]{1, 2, 3, 1}, new byte[]{1, 1, 1, 4}, new byte[]{1, 3, 1, 2}, new byte[]{1, 2, 1, 3}, new byte[]{3, 1, 1, 2}};
    private static final byte[][] PARITY13 = {new byte[]{0, 0, 0, 0, 0, 0}, new byte[]{0, 0, 1, 0, 1, 1}, new byte[]{0, 0, 1, 1, 0, 1}, new byte[]{0, 0, 1, 1, 1, 0}, new byte[]{0, 1, 0, 0, 1, 1}, new byte[]{0, 1, 1, 0, 0, 1}, new byte[]{0, 1, 1, 1, 0, 0}, new byte[]{0, 1, 0, 1, 0, 1}, new byte[]{0, 1, 0, 1, 1, 0}, new byte[]{0, 1, 1, 0, 1, 0}};
    private static final byte[][] PARITY2 = {new byte[]{0, 0}, new byte[]{0, 1}, new byte[]{1, 0}, new byte[]{1, 1}};
    private static final byte[][] PARITY5 = {new byte[]{1, 1, 0, 0, 0}, new byte[]{1, 0, 1, 0, 0}, new byte[]{1, 0, 0, 1, 0}, new byte[]{1, 0, 0, 0, 1}, new byte[]{0, 1, 1, 0, 0}, new byte[]{0, 0, 1, 1, 0}, new byte[]{0, 0, 0, 1, 1}, new byte[]{0, 1, 0, 1, 0}, new byte[]{0, 1, 0, 0, 1}, new byte[]{0, 0, 1, 0, 1}};
    private static final byte[][] PARITYE = {new byte[]{1, 1, 1, 0, 0, 0}, new byte[]{1, 1, 0, 1, 0, 0}, new byte[]{1, 1, 0, 0, 1, 0}, new byte[]{1, 1, 0, 0, 0, 1}, new byte[]{1, 0, 1, 1, 0, 0}, new byte[]{1, 0, 0, 1, 1, 0}, new byte[]{1, 0, 0, 0, 1, 1}, new byte[]{1, 0, 1, 0, 1, 0}, new byte[]{1, 0, 1, 0, 0, 1}, new byte[]{1, 0, 0, 1, 0, 1}};

    public BarcodeEAN() {
        try {
            this.f244x = 0.8f;
            this.font = BaseFont.createFont("Helvetica", "winansi", false);
            this.size = 8.0f;
            this.baseline = this.size;
            this.barHeight = this.size * 3.0f;
            this.guardBars = true;
            this.codeType = 1;
            this.code = "";
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }

    public static int calculateEANParity(String str) {
        int i = 3;
        int iCharAt = 0;
        for (int length = str.length() - 1; length >= 0; length--) {
            iCharAt += (str.charAt(length) - '0') * i;
            i ^= 2;
        }
        return (10 - (iCharAt % 10)) % 10;
    }

    public static String convertUPCAtoUPCE(String str) {
        if (str.length() == 12 && (str.startsWith(LatexConstant.Num_0) || str.startsWith("1"))) {
            if (str.substring(3, 6).equals("000") || str.substring(3, 6).equals("100") || str.substring(3, 6).equals("200")) {
                if (str.substring(6, 8).equals("00")) {
                    return str.substring(0, 1) + str.substring(1, 3) + str.substring(8, 11) + str.substring(3, 4) + str.substring(11);
                }
            } else if (str.substring(4, 6).equals("00")) {
                if (str.substring(6, 9).equals("000")) {
                    return str.substring(0, 1) + str.substring(1, 4) + str.substring(9, 11) + LatexConstant.Num_3 + str.substring(11);
                }
            } else if (str.substring(5, 6).equals(LatexConstant.Num_0)) {
                if (str.substring(6, 10).equals("0000")) {
                    return str.substring(0, 1) + str.substring(1, 5) + str.substring(10, 11) + LatexConstant.Num_4 + str.substring(11);
                }
            } else if (str.charAt(10) >= '5' && str.substring(6, 10).equals("0000")) {
                return str.substring(0, 1) + str.substring(1, 6) + str.substring(10, 11) + str.substring(11);
            }
        }
        return null;
    }

    public static byte[] getBarsEAN13(String str) {
        int length = str.length();
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = str.charAt(i) - '0';
        }
        byte[] bArr = new byte[59];
        bArr[0] = 1;
        bArr[1] = 1;
        bArr[2] = 1;
        byte[] bArr2 = PARITY13[iArr[0]];
        int i2 = 0;
        int i3 = 3;
        while (i2 < bArr2.length) {
            int i4 = i2 + 1;
            byte[] bArr3 = BARS[iArr[i4]];
            if (bArr2[i2] == 0) {
                int i5 = i3 + 1;
                bArr[i3] = bArr3[0];
                int i6 = i5 + 1;
                bArr[i5] = bArr3[1];
                int i7 = i6 + 1;
                bArr[i6] = bArr3[2];
                i3 = i7 + 1;
                bArr[i7] = bArr3[3];
            } else {
                int i8 = i3 + 1;
                bArr[i3] = bArr3[3];
                int i9 = i8 + 1;
                bArr[i8] = bArr3[2];
                int i10 = i9 + 1;
                bArr[i9] = bArr3[1];
                i3 = i10 + 1;
                bArr[i10] = bArr3[0];
            }
            i2 = i4;
        }
        int i11 = i3 + 1;
        bArr[i3] = 1;
        int i12 = i11 + 1;
        bArr[i11] = 1;
        int i13 = i12 + 1;
        bArr[i12] = 1;
        int i14 = i13 + 1;
        bArr[i13] = 1;
        int i15 = i14 + 1;
        bArr[i14] = 1;
        for (int i16 = 7; i16 < 13; i16++) {
            byte[] bArr4 = BARS[iArr[i16]];
            int i17 = i15 + 1;
            bArr[i15] = bArr4[0];
            int i18 = i17 + 1;
            bArr[i17] = bArr4[1];
            int i19 = i18 + 1;
            bArr[i18] = bArr4[2];
            i15 = i19 + 1;
            bArr[i19] = bArr4[3];
        }
        int i20 = i15 + 1;
        bArr[i15] = 1;
        bArr[i20] = 1;
        bArr[i20 + 1] = 1;
        return bArr;
    }

    public static byte[] getBarsEAN8(String str) {
        int i;
        int length = str.length();
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = str.charAt(i2) - '0';
        }
        byte[] bArr = new byte[43];
        bArr[0] = 1;
        bArr[1] = 1;
        bArr[2] = 1;
        int i3 = 0;
        int i4 = 3;
        while (true) {
            if (i3 >= 4) {
                break;
            }
            byte[] bArr2 = BARS[iArr[i3]];
            int i5 = i4 + 1;
            bArr[i4] = bArr2[0];
            int i6 = i5 + 1;
            bArr[i5] = bArr2[1];
            int i7 = i6 + 1;
            bArr[i6] = bArr2[2];
            i4 = i7 + 1;
            bArr[i7] = bArr2[3];
            i3++;
        }
        int i8 = i4 + 1;
        bArr[i4] = 1;
        int i9 = i8 + 1;
        bArr[i8] = 1;
        int i10 = i9 + 1;
        bArr[i9] = 1;
        int i11 = i10 + 1;
        bArr[i10] = 1;
        int i12 = i11 + 1;
        bArr[i11] = 1;
        for (i = 4; i < 8; i++) {
            byte[] bArr3 = BARS[iArr[i]];
            int i13 = i12 + 1;
            bArr[i12] = bArr3[0];
            int i14 = i13 + 1;
            bArr[i13] = bArr3[1];
            int i15 = i14 + 1;
            bArr[i14] = bArr3[2];
            i12 = i15 + 1;
            bArr[i15] = bArr3[3];
        }
        int i16 = i12 + 1;
        bArr[i12] = 1;
        bArr[i16] = 1;
        bArr[i16 + 1] = 1;
        return bArr;
    }

    public static byte[] getBarsUPCE(String str) {
        int length = str.length();
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = str.charAt(i) - '0';
        }
        byte[] bArr = new byte[33];
        byte b = iArr[0] != 0 ? (byte) 1 : (byte) 0;
        bArr[0] = 1;
        bArr[1] = 1;
        bArr[2] = 1;
        int i2 = length - 1;
        byte[] bArr2 = PARITYE[iArr[i2]];
        int i3 = 3;
        for (int i4 = 1; i4 < i2; i4++) {
            byte[] bArr3 = BARS[iArr[i4]];
            if (bArr2[i4 - 1] == b) {
                int i5 = i3 + 1;
                bArr[i3] = bArr3[0];
                int i6 = i5 + 1;
                bArr[i5] = bArr3[1];
                int i7 = i6 + 1;
                bArr[i6] = bArr3[2];
                i3 = i7 + 1;
                bArr[i7] = bArr3[3];
            } else {
                int i8 = i3 + 1;
                bArr[i3] = bArr3[3];
                int i9 = i8 + 1;
                bArr[i8] = bArr3[2];
                int i10 = i9 + 1;
                bArr[i9] = bArr3[1];
                i3 = i10 + 1;
                bArr[i10] = bArr3[0];
            }
        }
        int i11 = i3 + 1;
        bArr[i3] = 1;
        int i12 = i11 + 1;
        bArr[i11] = 1;
        int i13 = i12 + 1;
        bArr[i12] = 1;
        int i14 = i13 + 1;
        bArr[i13] = 1;
        bArr[i14] = 1;
        bArr[i14 + 1] = 1;
        return bArr;
    }

    public static byte[] getBarsSupplemental2(String str) {
        int[] iArr = new int[2];
        for (int i = 0; i < 2; i++) {
            iArr[i] = str.charAt(i) - '0';
        }
        byte[] bArr = new byte[13];
        int i2 = ((iArr[0] * 10) + iArr[1]) % 4;
        bArr[0] = 1;
        bArr[1] = 1;
        bArr[2] = 2;
        byte[] bArr2 = PARITY2[i2];
        int i3 = 3;
        for (int i4 = 0; i4 < bArr2.length; i4++) {
            if (i4 == 1) {
                int i5 = i3 + 1;
                bArr[i3] = 1;
                i3 = i5 + 1;
                bArr[i5] = 1;
            }
            byte[] bArr3 = BARS[iArr[i4]];
            if (bArr2[i4] == 0) {
                int i6 = i3 + 1;
                bArr[i3] = bArr3[0];
                int i7 = i6 + 1;
                bArr[i6] = bArr3[1];
                int i8 = i7 + 1;
                bArr[i7] = bArr3[2];
                i3 = i8 + 1;
                bArr[i8] = bArr3[3];
            } else {
                int i9 = i3 + 1;
                bArr[i3] = bArr3[3];
                int i10 = i9 + 1;
                bArr[i9] = bArr3[2];
                int i11 = i10 + 1;
                bArr[i10] = bArr3[1];
                i3 = i11 + 1;
                bArr[i11] = bArr3[0];
            }
        }
        return bArr;
    }

    public static byte[] getBarsSupplemental5(String str) {
        int[] iArr = new int[5];
        for (int i = 0; i < 5; i++) {
            iArr[i] = str.charAt(i) - '0';
        }
        byte[] bArr = new byte[31];
        int i2 = ((((iArr[0] + iArr[2]) + iArr[4]) * 3) + ((iArr[1] + iArr[3]) * 9)) % 10;
        bArr[0] = 1;
        bArr[1] = 1;
        bArr[2] = 2;
        byte[] bArr2 = PARITY5[i2];
        int i3 = 3;
        for (int i4 = 0; i4 < bArr2.length; i4++) {
            if (i4 != 0) {
                int i5 = i3 + 1;
                bArr[i3] = 1;
                i3 = i5 + 1;
                bArr[i5] = 1;
            }
            byte[] bArr3 = BARS[iArr[i4]];
            if (bArr2[i4] == 0) {
                int i6 = i3 + 1;
                bArr[i3] = bArr3[0];
                int i7 = i6 + 1;
                bArr[i6] = bArr3[1];
                int i8 = i7 + 1;
                bArr[i7] = bArr3[2];
                i3 = i8 + 1;
                bArr[i8] = bArr3[3];
            } else {
                int i9 = i3 + 1;
                bArr[i3] = bArr3[3];
                int i10 = i9 + 1;
                bArr[i9] = bArr3[2];
                int i11 = i10 + 1;
                bArr[i10] = bArr3[1];
                i3 = i11 + 1;
                bArr[i11] = bArr3[0];
            }
        }
        return bArr;
    }

    @Override // com.itextpdf.text.pdf.Barcode
    public Rectangle getBarcodeSize() {
        float f;
        float widthPoint;
        float f2;
        float f3;
        float widthPoint2;
        float widthPoint3;
        float fontDescriptor;
        float f4 = this.barHeight;
        if (this.font != null) {
            if (this.baseline <= 0.0f) {
                fontDescriptor = (-this.baseline) + this.size;
            } else {
                fontDescriptor = this.baseline - this.font.getFontDescriptor(3, this.size);
            }
            f4 += fontDescriptor;
        }
        switch (this.codeType) {
            case 1:
                f = this.f244x * 95.0f;
                if (this.font != null) {
                    widthPoint = this.font.getWidthPoint(this.code.charAt(0), this.size);
                    f += widthPoint;
                }
                return new Rectangle(f, f4);
            case 2:
                f2 = this.f244x;
                f3 = 67.0f;
                f = f2 * f3;
                return new Rectangle(f, f4);
            case 3:
                f = this.f244x * 95.0f;
                if (this.font != null) {
                    widthPoint2 = this.font.getWidthPoint(this.code.charAt(0), this.size);
                    widthPoint3 = this.font.getWidthPoint(this.code.charAt(11), this.size);
                    widthPoint = widthPoint2 + widthPoint3;
                    f += widthPoint;
                }
                return new Rectangle(f, f4);
            case 4:
                f = this.f244x * 51.0f;
                if (this.font != null) {
                    widthPoint2 = this.font.getWidthPoint(this.code.charAt(0), this.size);
                    widthPoint3 = this.font.getWidthPoint(this.code.charAt(7), this.size);
                    widthPoint = widthPoint2 + widthPoint3;
                    f += widthPoint;
                }
                return new Rectangle(f, f4);
            case 5:
                f2 = this.f244x;
                f3 = 20.0f;
                f = f2 * f3;
                return new Rectangle(f, f4);
            case 6:
                f2 = this.f244x;
                f3 = 47.0f;
                f = f2 * f3;
                return new Rectangle(f, f4);
            default:
                throw new RuntimeException(MessageLocalization.getComposedMessage("invalid.code.type", new Object[0]));
        }
    }

    @Override // com.itextpdf.text.pdf.Barcode
    public Rectangle placeBarcode(PdfContentByte pdfContentByte, BaseColor baseColor, BaseColor baseColor2) {
        float f;
        float f2;
        Rectangle barcodeSize = getBarcodeSize();
        if (this.font == null) {
            f = 0.0f;
            f2 = 0.0f;
        } else if (this.baseline <= 0.0f) {
            f = this.barHeight - this.baseline;
            f2 = 0.0f;
        } else {
            f = -this.font.getFontDescriptor(3, this.size);
            f2 = this.baseline + f;
        }
        int i = this.codeType;
        float widthPoint = ((i == 1 || i == 3 || i == 4) && this.font != null) ? this.font.getWidthPoint(this.code.charAt(0), this.size) + 0.0f : 0.0f;
        byte[] barsEAN13 = null;
        int[] iArr = GUARD_EMPTY;
        switch (this.codeType) {
            case 1:
                barsEAN13 = getBarsEAN13(this.code);
                iArr = GUARD_EAN13;
                break;
            case 2:
                barsEAN13 = getBarsEAN8(this.code);
                iArr = GUARD_EAN8;
                break;
            case 3:
                barsEAN13 = getBarsEAN13(LatexConstant.Num_0 + this.code);
                iArr = GUARD_UPCA;
                break;
            case 4:
                barsEAN13 = getBarsUPCE(this.code);
                iArr = GUARD_UPCE;
                break;
            case 5:
                barsEAN13 = getBarsSupplemental2(this.code);
                break;
            case 6:
                barsEAN13 = getBarsSupplemental5(this.code);
                break;
        }
        float f3 = (this.font == null || this.baseline <= 0.0f || !this.guardBars) ? 0.0f : this.baseline / 2.0f;
        if (baseColor != null) {
            pdfContentByte.setColorFill(baseColor);
        }
        int i2 = 0;
        boolean z = true;
        float f4 = widthPoint;
        while (i2 < barsEAN13.length) {
            float f5 = barsEAN13[i2] * this.f244x;
            if (z) {
                if (Arrays.binarySearch(iArr, i2) >= 0) {
                    pdfContentByte.rectangle(f4, f2 - f3, f5 - this.inkSpreading, this.barHeight + f3);
                } else {
                    pdfContentByte.rectangle(f4, f2, f5 - this.inkSpreading, this.barHeight);
                }
            }
            z = !z;
            f4 += f5;
            i2++;
            barsEAN13 = barsEAN13;
        }
        pdfContentByte.fill();
        if (this.font != null) {
            if (baseColor2 != null) {
                pdfContentByte.setColorFill(baseColor2);
            }
            pdfContentByte.beginText();
            pdfContentByte.setFontAndSize(this.font, this.size);
            switch (this.codeType) {
                case 1:
                    pdfContentByte.setTextMatrix(0.0f, f);
                    pdfContentByte.showText(this.code.substring(0, 1));
                    int i3 = 1;
                    while (i3 < 13) {
                        int i4 = i3 + 1;
                        String strSubstring = this.code.substring(i3, i4);
                        pdfContentByte.setTextMatrix(((TEXTPOS_EAN13[i3 - 1] * this.f244x) + widthPoint) - (this.font.getWidthPoint(strSubstring, this.size) / 2.0f), f);
                        pdfContentByte.showText(strSubstring);
                        i3 = i4;
                    }
                    break;
                case 2:
                    int i5 = 0;
                    while (i5 < 8) {
                        int i6 = i5 + 1;
                        String strSubstring2 = this.code.substring(i5, i6);
                        pdfContentByte.setTextMatrix((TEXTPOS_EAN8[i5] * this.f244x) - (this.font.getWidthPoint(strSubstring2, this.size) / 2.0f), f);
                        pdfContentByte.showText(strSubstring2);
                        i5 = i6;
                    }
                    break;
                case 3:
                    pdfContentByte.setTextMatrix(0.0f, f);
                    pdfContentByte.showText(this.code.substring(0, 1));
                    int i7 = 1;
                    while (i7 < 11) {
                        int i8 = i7 + 1;
                        String strSubstring3 = this.code.substring(i7, i8);
                        pdfContentByte.setTextMatrix(((TEXTPOS_EAN13[i7] * this.f244x) + widthPoint) - (this.font.getWidthPoint(strSubstring3, this.size) / 2.0f), f);
                        pdfContentByte.showText(strSubstring3);
                        i7 = i8;
                    }
                    pdfContentByte.setTextMatrix(widthPoint + (this.f244x * 95.0f), f);
                    pdfContentByte.showText(this.code.substring(11, 12));
                    break;
                case 4:
                    pdfContentByte.setTextMatrix(0.0f, f);
                    pdfContentByte.showText(this.code.substring(0, 1));
                    int i9 = 1;
                    while (i9 < 7) {
                        int i10 = i9 + 1;
                        String strSubstring4 = this.code.substring(i9, i10);
                        pdfContentByte.setTextMatrix(((TEXTPOS_EAN13[i9 - 1] * this.f244x) + widthPoint) - (this.font.getWidthPoint(strSubstring4, this.size) / 2.0f), f);
                        pdfContentByte.showText(strSubstring4);
                        i9 = i10;
                    }
                    pdfContentByte.setTextMatrix(widthPoint + (this.f244x * 51.0f), f);
                    pdfContentByte.showText(this.code.substring(7, 8));
                    break;
                case 5:
                case 6:
                    int i11 = 0;
                    while (i11 < this.code.length()) {
                        int i12 = i11 + 1;
                        String strSubstring5 = this.code.substring(i11, i12);
                        pdfContentByte.setTextMatrix((((i11 * 9) + 7.5f) * this.f244x) - (this.font.getWidthPoint(strSubstring5, this.size) / 2.0f), f);
                        pdfContentByte.showText(strSubstring5);
                        i11 = i12;
                    }
                    break;
            }
            pdfContentByte.endText();
        }
        return barcodeSize;
    }

    @Override // com.itextpdf.text.pdf.Barcode
    public Image createAwtImage(Color color, Color color2) {
        byte[] barsEAN13;
        int rgb = color.getRGB();
        int rgb2 = color2.getRGB();
        Canvas canvas = new Canvas();
        int i = 95;
        switch (this.codeType) {
            case 1:
                barsEAN13 = getBarsEAN13(this.code);
                break;
            case 2:
                barsEAN13 = getBarsEAN8(this.code);
                i = 67;
                break;
            case 3:
                barsEAN13 = getBarsEAN13(LatexConstant.Num_0 + this.code);
                break;
            case 4:
                barsEAN13 = getBarsUPCE(this.code);
                i = 51;
                break;
            case 5:
                barsEAN13 = getBarsSupplemental2(this.code);
                i = 20;
                break;
            case 6:
                barsEAN13 = getBarsSupplemental5(this.code);
                i = 47;
                break;
            default:
                throw new RuntimeException(MessageLocalization.getComposedMessage("invalid.code.type", new Object[0]));
        }
        int i2 = i;
        int i3 = (int) this.barHeight;
        int i4 = i2 * i3;
        int[] iArr = new int[i4];
        boolean z = true;
        int i5 = 0;
        for (byte b : barsEAN13) {
            int i6 = z ? rgb : rgb2;
            z = !z;
            int i7 = 0;
            while (i7 < b) {
                iArr[i5] = i6;
                i7++;
                i5++;
            }
        }
        for (int i8 = i2; i8 < i4; i8 += i2) {
            System.arraycopy(iArr, 0, iArr, i8, i2);
        }
        return canvas.createImage(new MemoryImageSource(i2, i3, iArr, 0, i2));
    }
}
