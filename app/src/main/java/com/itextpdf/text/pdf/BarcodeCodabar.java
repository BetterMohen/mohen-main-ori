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
public class BarcodeCodabar extends Barcode {
    private static final byte[][] BARS = {new byte[]{0, 0, 0, 0, 0, 1, 1}, new byte[]{0, 0, 0, 0, 1, 1, 0}, new byte[]{0, 0, 0, 1, 0, 0, 1}, new byte[]{1, 1, 0, 0, 0, 0, 0}, new byte[]{0, 0, 1, 0, 0, 1, 0}, new byte[]{1, 0, 0, 0, 0, 1, 0}, new byte[]{0, 1, 0, 0, 0, 0, 1}, new byte[]{0, 1, 0, 0, 1, 0, 0}, new byte[]{0, 1, 1, 0, 0, 0, 0}, new byte[]{1, 0, 0, 1, 0, 0, 0}, new byte[]{0, 0, 0, 1, 1, 0, 0}, new byte[]{0, 0, 1, 1, 0, 0, 0}, new byte[]{1, 0, 0, 0, 1, 0, 1}, new byte[]{1, 0, 1, 0, 0, 0, 1}, new byte[]{1, 0, 1, 0, 1, 0, 0}, new byte[]{0, 0, 1, 0, 1, 0, 1}, new byte[]{0, 0, 1, 1, 0, 1, 0}, new byte[]{0, 1, 0, 1, 0, 0, 1}, new byte[]{0, 0, 0, 1, 0, 1, 1}, new byte[]{0, 0, 0, 1, 1, 1, 0}};
    private static final String CHARS = "0123456789-$:/.+ABCD";
    private static final int START_STOP_IDX = 16;

    public BarcodeCodabar() {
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
            this.startStopText = false;
            this.codeType = 12;
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }

    public static byte[] getBarsCodabar(String str) {
        String upperCase = str.toUpperCase();
        int length = upperCase.length();
        if (length < 2) {
            throw new IllegalArgumentException(MessageLocalization.getComposedMessage("codabar.must.have.at.least.a.start.and.stop.character", new Object[0]));
        }
        if (CHARS.indexOf(upperCase.charAt(0)) >= 16) {
            int i = length - 1;
            if (CHARS.indexOf(upperCase.charAt(i)) >= 16) {
                byte[] bArr = new byte[(upperCase.length() * 8) - 1];
                for (int i2 = 0; i2 < length; i2++) {
                    int iIndexOf = CHARS.indexOf(upperCase.charAt(i2));
                    if (iIndexOf >= 16 && i2 > 0 && i2 < i) {
                        throw new IllegalArgumentException(MessageLocalization.getComposedMessage("in.codabar.start.stop.characters.are.only.allowed.at.the.extremes", new Object[0]));
                    }
                    if (iIndexOf < 0) {
                        throw new IllegalArgumentException(MessageLocalization.getComposedMessage("the.character.1.is.illegal.in.codabar", upperCase.charAt(i2)));
                    }
                    System.arraycopy(BARS[iIndexOf], 0, bArr, i2 * 8, 7);
                }
                return bArr;
            }
        }
        throw new IllegalArgumentException(MessageLocalization.getComposedMessage("codabar.must.have.one.of.abcd.as.start.stop.character", new Object[0]));
    }

    public static String calculateChecksum(String str) {
        if (str.length() < 2) {
            return str;
        }
        String upperCase = str.toUpperCase();
        int length = upperCase.length();
        int iIndexOf = 0;
        for (int i = 0; i < length; i++) {
            iIndexOf += CHARS.indexOf(upperCase.charAt(i));
        }
        int i2 = length - 1;
        return str.substring(0, i2) + CHARS.charAt((((iIndexOf + 15) / 16) * 16) - iIndexOf) + str.substring(i2);
    }

    @Override // com.itextpdf.text.pdf.Barcode
    public Rectangle getBarcodeSize() {
        float f;
        float fontDescriptor;
        String strSubstring = this.code;
        if (this.generateChecksum && this.checksumText) {
            strSubstring = calculateChecksum(this.code);
        }
        if (!this.startStopText) {
            strSubstring = strSubstring.substring(1, strSubstring.length() - 1);
        }
        float widthPoint = 0.0f;
        if (this.font != null) {
            if (this.baseline > 0.0f) {
                fontDescriptor = this.baseline - this.font.getFontDescriptor(3, this.size);
            } else {
                fontDescriptor = (-this.baseline) + this.size;
            }
            float f2 = fontDescriptor;
            BaseFont baseFont = this.font;
            if (this.altText != null) {
                strSubstring = this.altText;
            }
            widthPoint = baseFont.getWidthPoint(strSubstring, this.size);
            f = f2;
        } else {
            f = 0.0f;
        }
        String strCalculateChecksum = this.code;
        if (this.generateChecksum) {
            strCalculateChecksum = calculateChecksum(this.code);
        }
        byte[] barsCodabar = getBarsCodabar(strCalculateChecksum);
        int i = 0;
        for (byte b : barsCodabar) {
            i += b;
        }
        return new Rectangle(Math.max(this.f244x * ((barsCodabar.length - i) + (i * this.f243n)), widthPoint), this.barHeight + f);
    }

    @Override // com.itextpdf.text.pdf.Barcode
    public Rectangle placeBarcode(PdfContentByte pdfContentByte, BaseColor baseColor, BaseColor baseColor2) {
        float widthPoint;
        float f;
        float f2;
        float f3;
        String strSubstring = this.code;
        if (this.generateChecksum && this.checksumText) {
            strSubstring = calculateChecksum(this.code);
        }
        boolean z = true;
        if (!this.startStopText) {
            strSubstring = strSubstring.substring(1, strSubstring.length() - 1);
        }
        float f4 = 0.0f;
        if (this.font != null) {
            BaseFont baseFont = this.font;
            if (this.altText != null) {
                strSubstring = this.altText;
            }
            widthPoint = baseFont.getWidthPoint(strSubstring, this.size);
        } else {
            widthPoint = 0.0f;
        }
        byte[] barsCodabar = getBarsCodabar(this.generateChecksum ? calculateChecksum(this.code) : this.code);
        int i = 0;
        for (byte b : barsCodabar) {
            i += b;
        }
        float length = this.f244x * ((barsCodabar.length - i) + (i * this.f243n));
        int i2 = this.textAlignment;
        if (i2 == 0) {
            f = 0.0f;
            f2 = 0.0f;
        } else if (i2 != 2) {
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
        if (baseColor != null) {
            pdfContentByte.setColorFill(baseColor);
        }
        for (byte b2 : barsCodabar) {
            float f6 = b2 == 0 ? this.f244x : this.f244x * this.f243n;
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
            pdfContentByte.showText(strSubstring);
            pdfContentByte.endText();
        }
        return getBarcodeSize();
    }

    @Override // com.itextpdf.text.pdf.Barcode
    public Image createAwtImage(Color color, Color color2) {
        int rgb = color.getRGB();
        int rgb2 = color2.getRGB();
        Canvas canvas = new Canvas();
        String strCalculateChecksum = this.code;
        if (this.generateChecksum && this.checksumText) {
            strCalculateChecksum = calculateChecksum(this.code);
        }
        int i = 1;
        if (!this.startStopText) {
            strCalculateChecksum.substring(1, strCalculateChecksum.length() - 1);
        }
        byte[] barsCodabar = getBarsCodabar(this.generateChecksum ? calculateChecksum(this.code) : this.code);
        int i2 = 0;
        for (int i3 : barsCodabar) {
            i2 += i3;
        }
        int length = (barsCodabar.length - i2) + (i2 * ((int) this.f243n));
        int i4 = (int) this.barHeight;
        int i5 = length * i4;
        int[] iArr = new int[i5];
        int i6 = 0;
        int i7 = 0;
        boolean z = true;
        while (i6 < barsCodabar.length) {
            int i8 = barsCodabar[i6] == 0 ? i : (int) this.f243n;
            int i9 = z ? rgb : rgb2;
            z = !z;
            int i10 = 0;
            while (i10 < i8) {
                iArr[i7] = i9;
                i10++;
                i7++;
            }
            i6++;
            i = 1;
        }
        for (int i11 = length; i11 < i5; i11 += length) {
            System.arraycopy(iArr, 0, iArr, i11, length);
        }
        return canvas.createImage(new MemoryImageSource(length, i4, iArr, 0, length));
    }
}
