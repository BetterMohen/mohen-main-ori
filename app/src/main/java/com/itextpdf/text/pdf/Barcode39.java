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
public class Barcode39 extends Barcode {
    private static final byte[][] BARS = {new byte[]{0, 0, 0, 1, 1, 0, 1, 0, 0}, new byte[]{1, 0, 0, 1, 0, 0, 0, 0, 1}, new byte[]{0, 0, 1, 1, 0, 0, 0, 0, 1}, new byte[]{1, 0, 1, 1, 0, 0, 0, 0, 0}, new byte[]{0, 0, 0, 1, 1, 0, 0, 0, 1}, new byte[]{1, 0, 0, 1, 1, 0, 0, 0, 0}, new byte[]{0, 0, 1, 1, 1, 0, 0, 0, 0}, new byte[]{0, 0, 0, 1, 0, 0, 1, 0, 1}, new byte[]{1, 0, 0, 1, 0, 0, 1, 0, 0}, new byte[]{0, 0, 1, 1, 0, 0, 1, 0, 0}, new byte[]{1, 0, 0, 0, 0, 1, 0, 0, 1}, new byte[]{0, 0, 1, 0, 0, 1, 0, 0, 1}, new byte[]{1, 0, 1, 0, 0, 1, 0, 0, 0}, new byte[]{0, 0, 0, 0, 1, 1, 0, 0, 1}, new byte[]{1, 0, 0, 0, 1, 1, 0, 0, 0}, new byte[]{0, 0, 1, 0, 1, 1, 0, 0, 0}, new byte[]{0, 0, 0, 0, 0, 1, 1, 0, 1}, new byte[]{1, 0, 0, 0, 0, 1, 1, 0, 0}, new byte[]{0, 0, 1, 0, 0, 1, 1, 0, 0}, new byte[]{0, 0, 0, 0, 1, 1, 1, 0, 0}, new byte[]{1, 0, 0, 0, 0, 0, 0, 1, 1}, new byte[]{0, 0, 1, 0, 0, 0, 0, 1, 1}, new byte[]{1, 0, 1, 0, 0, 0, 0, 1, 0}, new byte[]{0, 0, 0, 0, 1, 0, 0, 1, 1}, new byte[]{1, 0, 0, 0, 1, 0, 0, 1, 0}, new byte[]{0, 0, 1, 0, 1, 0, 0, 1, 0}, new byte[]{0, 0, 0, 0, 0, 0, 1, 1, 1}, new byte[]{1, 0, 0, 0, 0, 0, 1, 1, 0}, new byte[]{0, 0, 1, 0, 0, 0, 1, 1, 0}, new byte[]{0, 0, 0, 0, 1, 0, 1, 1, 0}, new byte[]{1, 1, 0, 0, 0, 0, 0, 0, 1}, new byte[]{0, 1, 1, 0, 0, 0, 0, 0, 1}, new byte[]{1, 1, 1, 0, 0, 0, 0, 0, 0}, new byte[]{0, 1, 0, 0, 1, 0, 0, 0, 1}, new byte[]{1, 1, 0, 0, 1, 0, 0, 0, 0}, new byte[]{0, 1, 1, 0, 1, 0, 0, 0, 0}, new byte[]{0, 1, 0, 0, 0, 0, 1, 0, 1}, new byte[]{1, 1, 0, 0, 0, 0, 1, 0, 0}, new byte[]{0, 1, 1, 0, 0, 0, 1, 0, 0}, new byte[]{0, 1, 0, 1, 0, 1, 0, 0, 0}, new byte[]{0, 1, 0, 1, 0, 0, 0, 1, 0}, new byte[]{0, 1, 0, 0, 0, 1, 0, 1, 0}, new byte[]{0, 0, 0, 1, 0, 1, 0, 1, 0}, new byte[]{0, 1, 0, 0, 1, 0, 1, 0, 0}};
    private static final String CHARS = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%*";
    private static final String EXTENDED = "%U$A$B$C$D$E$F$G$H$I$J$K$L$M$N$O$P$Q$R$S$T$U$V$W$X$Y$Z%A%B%C%D%E  /A/B/C/D/E/F/G/H/I/J/K/L - ./O 0 1 2 3 4 5 6 7 8 9/Z%F%G%H%I%J%V A B C D E F G H I J K L M N O P Q R S T U V W X Y Z%K%L%M%N%O%W+A+B+C+D+E+F+G+H+I+J+K+L+M+N+O+P+Q+R+S+T+U+V+W+X+Y+Z%P%Q%R%S%T";

    public Barcode39() {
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
            this.startStopText = true;
            this.extended = false;
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }

    public static byte[] getBarsCode39(String str) {
        String str2 = "*" + str + "*";
        byte[] bArr = new byte[(str2.length() * 10) - 1];
        for (int i = 0; i < str2.length(); i++) {
            int iIndexOf = CHARS.indexOf(str2.charAt(i));
            if (iIndexOf < 0) {
                throw new IllegalArgumentException(MessageLocalization.getComposedMessage("the.character.1.is.illegal.in.code.39", str2.charAt(i)));
            }
            System.arraycopy(BARS[iIndexOf], 0, bArr, i * 10, 9);
        }
        return bArr;
    }

    public static String getCode39Ex(String str) {
        StringBuilder sb = new StringBuilder("");
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt > 127) {
                throw new IllegalArgumentException(MessageLocalization.getComposedMessage("the.character.1.is.illegal.in.code.39.extended", cCharAt));
            }
            int i2 = cCharAt * 2;
            char cCharAt2 = EXTENDED.charAt(i2);
            char cCharAt3 = EXTENDED.charAt(i2 + 1);
            if (cCharAt2 != ' ') {
                sb.append(cCharAt2);
            }
            sb.append(cCharAt3);
        }
        return sb.toString();
    }

    static char getChecksum(String str) {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            int iIndexOf = CHARS.indexOf(str.charAt(i2));
            if (iIndexOf < 0) {
                throw new IllegalArgumentException(MessageLocalization.getComposedMessage("the.character.1.is.illegal.in.code.39", str.charAt(i2)));
            }
            i += iIndexOf;
        }
        return CHARS.charAt(i % 43);
    }

    @Override // com.itextpdf.text.pdf.Barcode
    public Rectangle getBarcodeSize() {
        float f;
        float fontDescriptor;
        String code39Ex = this.code;
        if (this.extended) {
            code39Ex = getCode39Ex(this.code);
        }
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
                str = str + getChecksum(code39Ex);
            }
            if (this.startStopText) {
                str = "*" + str + "*";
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
        int length = code39Ex.length() + 2;
        if (this.generateChecksum) {
            length++;
        }
        return new Rectangle(Math.max((length * ((this.f244x * 6.0f) + (this.f244x * 3.0f * this.f243n))) + ((length - 1) * this.f244x), widthPoint), this.barHeight + f);
    }

    @Override // com.itextpdf.text.pdf.Barcode
    public Rectangle placeBarcode(PdfContentByte pdfContentByte, BaseColor baseColor, BaseColor baseColor2) {
        float widthPoint;
        float f;
        float f2;
        float f3;
        String str = this.code;
        String code39Ex = this.code;
        if (this.extended) {
            code39Ex = getCode39Ex(this.code);
        }
        float f4 = 0.0f;
        if (this.font != null) {
            if (this.generateChecksum && this.checksumText) {
                str = str + getChecksum(code39Ex);
            }
            if (this.startStopText) {
                str = "*" + str + "*";
            }
            BaseFont baseFont = this.font;
            if (this.altText != null) {
                str = this.altText;
            }
            widthPoint = baseFont.getWidthPoint(str, this.size);
        } else {
            widthPoint = 0.0f;
        }
        if (this.generateChecksum) {
            code39Ex = code39Ex + getChecksum(code39Ex);
        }
        int length = code39Ex.length() + 2;
        boolean z = true;
        float f5 = (length * ((this.f244x * 6.0f) + (this.f244x * 3.0f * this.f243n))) + ((length - 1) * this.f244x);
        int i = this.textAlignment;
        if (i == 0) {
            f = 0.0f;
            f2 = 0.0f;
        } else if (i != 2) {
            if (widthPoint > f5) {
                f = (widthPoint - f5) / 2.0f;
                f2 = 0.0f;
            } else {
                f2 = (f5 - widthPoint) / 2.0f;
                f = 0.0f;
            }
        } else if (widthPoint > f5) {
            f = widthPoint - f5;
            f2 = 0.0f;
        } else {
            f2 = f5 - widthPoint;
            f = 0.0f;
        }
        if (this.font == null) {
            f3 = 0.0f;
        } else if (this.baseline <= 0.0f) {
            f3 = this.barHeight - this.baseline;
        } else {
            float f6 = -this.font.getFontDescriptor(3, this.size);
            f3 = f6;
            f4 = this.baseline + f6;
        }
        byte[] barsCode39 = getBarsCode39(code39Ex);
        if (baseColor != null) {
            pdfContentByte.setColorFill(baseColor);
        }
        for (byte b : barsCode39) {
            float f7 = b == 0 ? this.f244x : this.f244x * this.f243n;
            if (z) {
                pdfContentByte.rectangle(f, f4, f7 - this.inkSpreading, this.barHeight);
            }
            z = !z;
            f += f7;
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
        String code39Ex = this.code;
        if (this.extended) {
            code39Ex = getCode39Ex(this.code);
        }
        if (this.generateChecksum) {
            code39Ex = code39Ex + getChecksum(code39Ex);
        }
        int length = code39Ex.length() + 2;
        int i = (int) this.f243n;
        int i2 = 1;
        int i3 = (((i * 3) + 6) * length) + (length - 1);
        byte[] barsCode39 = getBarsCode39(code39Ex);
        int i4 = (int) this.barHeight;
        int i5 = i3 * i4;
        int[] iArr = new int[i5];
        int i6 = 0;
        int i7 = 0;
        boolean z = true;
        while (i6 < barsCode39.length) {
            int i8 = barsCode39[i6] == 0 ? i2 : i;
            int i9 = z ? rgb : rgb2;
            z = !z;
            int i10 = 0;
            while (i10 < i8) {
                iArr[i7] = i9;
                i10++;
                i7++;
            }
            i6++;
            i2 = 1;
        }
        for (int i11 = i3; i11 < i5; i11 += i3) {
            System.arraycopy(iArr, 0, iArr, i11, i3);
        }
        return canvas.createImage(new MemoryImageSource(i3, i4, iArr, 0, i3));
    }
}
