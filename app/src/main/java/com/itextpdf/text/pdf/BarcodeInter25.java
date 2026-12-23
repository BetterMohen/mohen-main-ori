package com.itextpdf.text.pdf;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.error_messages.MessageLocalization;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Image;
import java.awt.image.MemoryImageSource;

/* JADX INFO: loaded from: classes.dex */
public class BarcodeInter25 extends Barcode {
    private static final byte[][] BARS = {new byte[]{0, 0, 1, 1, 0}, new byte[]{1, 0, 0, 0, 1}, new byte[]{0, 1, 0, 0, 1}, new byte[]{1, 1, 0, 0, 0}, new byte[]{0, 0, 1, 0, 1}, new byte[]{1, 0, 1, 0, 0}, new byte[]{0, 1, 1, 0, 0}, new byte[]{0, 0, 0, 1, 1}, new byte[]{1, 0, 0, 1, 0}, new byte[]{0, 1, 0, 1, 0}};

    public BarcodeInter25() {
        try {
            this.f244x = 0.8f;
            this.f243n = 2.0f;
            this.font = BaseFont.createFont("Helvetica", "winansi", false);
            this.size = 8.0f;
            this.baseline = this.size;
            this.barHeight = this.size * 3.0f;
            this.textAlignment = 1;
            this.generateChecksum = false;
            this.checksumText = false;
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }

    public static String keepNumbers(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= '0' && cCharAt <= '9') {
                stringBuffer.append(cCharAt);
            }
        }
        return stringBuffer.toString();
    }

    public static char getChecksum(String str) {
        int i = 3;
        int iCharAt = 0;
        for (int length = str.length() - 1; length >= 0; length--) {
            iCharAt += (str.charAt(length) - '0') * i;
            i ^= 2;
        }
        return (char) (((10 - (iCharAt % 10)) % 10) + 48);
    }

    public static byte[] getBarsInter25(String str) {
        String strKeepNumbers = keepNumbers(str);
        if ((strKeepNumbers.length() & 1) != 0) {
            throw new IllegalArgumentException(MessageLocalization.getComposedMessage("the.text.length.must.be.even", new Object[0]));
        }
        byte[] bArr = new byte[(strKeepNumbers.length() * 5) + 7];
        bArr[0] = 0;
        bArr[1] = 0;
        bArr[2] = 0;
        int i = 4;
        bArr[3] = 0;
        int length = strKeepNumbers.length() / 2;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            int iCharAt = strKeepNumbers.charAt(i3) - '0';
            int iCharAt2 = strKeepNumbers.charAt(i3 + 1) - '0';
            byte[][] bArr2 = BARS;
            byte[] bArr3 = bArr2[iCharAt];
            byte[] bArr4 = bArr2[iCharAt2];
            for (int i4 = 0; i4 < 5; i4++) {
                int i5 = i + 1;
                bArr[i] = bArr3[i4];
                i = i5 + 1;
                bArr[i5] = bArr4[i4];
            }
        }
        int i6 = i + 1;
        bArr[i] = 1;
        bArr[i6] = 0;
        bArr[i6 + 1] = 0;
        return bArr;
    }

    @Override // com.itextpdf.text.pdf.Barcode
    public Rectangle getBarcodeSize() {
        float f;
        float fontDescriptor;
        float widthPoint = 0.0f;
        if (this.font != null) {
            if (this.baseline > 0.0f) {
                fontDescriptor = this.baseline - this.font.getFontDescriptor(3, this.size);
            } else {
                fontDescriptor = (-this.baseline) + this.size;
            }
            float f2 = fontDescriptor;
            String str = this.code;
            if (this.generateChecksum && this.checksumText) {
                str = str + getChecksum(str);
            }
            BaseFont baseFont = this.font;
            if (this.altText != null) {
                str = this.altText;
            }
            widthPoint = baseFont.getWidthPoint(str, this.size);
            f = f2;
        } else {
            f = 0.0f;
        }
        int length = keepNumbers(this.code).length();
        if (this.generateChecksum) {
            length++;
        }
        return new Rectangle(Math.max((length * ((this.f244x * 3.0f) + (this.f244x * 2.0f * this.f243n))) + ((this.f243n + 6.0f) * this.f244x), widthPoint), this.barHeight + f);
    }

    @Override // com.itextpdf.text.pdf.Barcode
    public Rectangle placeBarcode(PdfContentByte pdfContentByte, BaseColor baseColor, BaseColor baseColor2) {
        float widthPoint;
        float f;
        float f2;
        float f3;
        String str = this.code;
        float f4 = 0.0f;
        if (this.font != null) {
            if (this.generateChecksum && this.checksumText) {
                str = str + getChecksum(str);
            }
            BaseFont baseFont = this.font;
            if (this.altText != null) {
                str = this.altText;
            }
            widthPoint = baseFont.getWidthPoint(str, this.size);
        } else {
            widthPoint = 0.0f;
        }
        String strKeepNumbers = keepNumbers(this.code);
        if (this.generateChecksum) {
            strKeepNumbers = strKeepNumbers + getChecksum(strKeepNumbers);
        }
        float length = (strKeepNumbers.length() * ((this.f244x * 3.0f) + (this.f244x * 2.0f * this.f243n))) + ((this.f243n + 6.0f) * this.f244x);
        int i = this.textAlignment;
        if (i == 0) {
            f = 0.0f;
            f2 = 0.0f;
        } else if (i != 2) {
            if (widthPoint > length) {
                f = (widthPoint - length) / 2.0f;
                f2 = 0.0f;
            } else {
                f2 = (length - widthPoint) / 2.0f;
                f = 0.0f;
            }
        } else if (widthPoint > length) {
            f = widthPoint - length;
            f2 = 0.0f;
        } else {
            f2 = length - widthPoint;
            f = 0.0f;
        }
        if (this.font == null) {
            f3 = 0.0f;
        } else if (this.baseline <= 0.0f) {
            f3 = this.barHeight - this.baseline;
        } else {
            float f5 = -this.font.getFontDescriptor(3, this.size);
            f3 = f5;
            f4 = this.baseline + f5;
        }
        byte[] barsInter25 = getBarsInter25(strKeepNumbers);
        if (baseColor != null) {
            pdfContentByte.setColorFill(baseColor);
        }
        boolean z = true;
        for (byte b : barsInter25) {
            float f6 = b == 0 ? this.f244x : this.f244x * this.f243n;
            if (z) {
                pdfContentByte.rectangle(f, f4, f6 - this.inkSpreading, this.barHeight);
            }
            z = !z;
            f += f6;
        }
        pdfContentByte.fill();
        if (this.font != null) {
            if (baseColor2 != null) {
                pdfContentByte.setColorFill(baseColor2);
            }
            pdfContentByte.beginText();
            pdfContentByte.setFontAndSize(this.font, this.size);
            pdfContentByte.setTextMatrix(f2, f3);
            pdfContentByte.showText(str);
            pdfContentByte.endText();
        }
        return getBarcodeSize();
    }

    @Override // com.itextpdf.text.pdf.Barcode
    public Image createAwtImage(Color color, Color color2) {
        int rgb = color.getRGB();
        int rgb2 = color2.getRGB();
        Canvas canvas = new Canvas();
        String strKeepNumbers = keepNumbers(this.code);
        if (this.generateChecksum) {
            strKeepNumbers = strKeepNumbers + getChecksum(strKeepNumbers);
        }
        int length = strKeepNumbers.length();
        int i = (int) this.f243n;
        int i2 = (length * ((i * 2) + 3)) + i + 6;
        byte[] barsInter25 = getBarsInter25(strKeepNumbers);
        int i3 = (int) this.barHeight;
        int i4 = i2 * i3;
        int[] iArr = new int[i4];
        int i5 = 0;
        boolean z = true;
        for (byte b : barsInter25) {
            int i6 = b == 0 ? 1 : i;
            int i7 = z ? rgb : rgb2;
            z = !z;
            int i8 = 0;
            while (i8 < i6) {
                iArr[i5] = i7;
                i8++;
                i5++;
            }
        }
        for (int i9 = i2; i9 < i4; i9 += i2) {
            System.arraycopy(iArr, 0, iArr, i9, i2);
        }
        return canvas.createImage(new MemoryImageSource(i2, i3, iArr, 0, i2));
    }
}
