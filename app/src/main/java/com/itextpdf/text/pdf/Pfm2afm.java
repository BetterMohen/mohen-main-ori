package com.itextpdf.text.pdf;

import com.alibaba.fastjson.asm.Opcodes;
import com.itextpdf.text.error_messages.MessageLocalization;
import com.itextpdf.text.html.HtmlTags;
import com.mohen.edu.main.board.AdaptiveScaleView;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import org.apache.http.HttpStatus;
import org.apache.http.message.TokenParser;
import org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.p028ts.TsExtractor;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: loaded from: classes.dex */
public final class Pfm2afm {
    private short ascender;
    private short ascent;
    private short avgwidth;
    private int bitoff;
    private int bits;
    private byte brkchar;
    private short capheight;
    private byte charset;
    private int chartab;
    private String copyright;
    private byte defchar;
    private short descender;
    private int device;
    private short extleading;
    private short extlen;
    private int face;
    private int firstchar;
    private int fontname;
    private int h_len;
    private short horres;

    /* JADX INFO: renamed from: in */
    private RandomAccessFileOrArray f429in;
    private short intleading;
    private boolean isMono;
    private byte italic;
    private int kernpairs;
    private byte kind;
    private int lastchar;
    private short maxwidth;
    private PrintWriter out;
    private byte overs;
    private short pixheight;
    private short pixwidth;
    private short points;
    private int psext;
    private int res1;
    private int res2;
    private short type;
    private byte uline;
    private short verres;
    private short vers;
    private short weight;
    private short widthby;
    private short xheight;
    private int[] Win2PSStd = {0, 0, 0, 0, 197, Opcodes.IFNULL, Opcodes.IFNONNULL, 0, 202, 0, HttpStatus.SC_RESET_CONTENT, HttpStatus.SC_PARTIAL_CONTENT, HttpStatus.SC_MULTI_STATUS, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32, 33, 34, 35, 36, 37, 38, Opcodes.RET, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, Opcodes.INSTANCEOF, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, Imgproc.COLOR_YUV2RGBA_YVYU, Imgproc.COLOR_YUV2BGRA_YVYU, 123, 124, 125, 126, 127, 128, 0, Opcodes.INVOKESTATIC, Opcodes.IF_ACMPNE, Opcodes.INVOKEINTERFACE, 188, Opcodes.GETSTATIC, 179, 195, 189, 0, TsExtractor.TS_STREAM_TYPE_AC4, 234, 0, 0, 0, 0, 96, 0, 170, 186, Opcodes.INVOKESPECIAL, Opcodes.RETURN, 208, 196, 0, 0, 173, AdaptiveScaleView._MIN_WIDTH, 0, 0, 0, 0, Opcodes.IF_ICMPLT, Opcodes.IF_ICMPGE, Opcodes.IF_ICMPGT, 168, Opcodes.IF_ACMPEQ, 0, Opcodes.GOTO, 200, 0, 227, 171, 0, 0, 0, 197, 0, 0, 0, 0, 194, 0, Opcodes.INVOKEVIRTUAL, 180, 203, 0, 235, Opcodes.NEW, 0, 0, 0, 191, 0, 0, 0, 0, 0, 0, 225, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 233, 0, 0, 0, 0, 0, 0, 251, 0, 0, 0, 0, 0, 0, 241, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 249, 0, 0, 0, 0, 0, 0, 0};
    private int[] WinClass = {0, 0, 0, 0, 2, 2, 2, 0, 2, 0, 2, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 0, 0, 2, 0, 2, 2, 2, 2, 2, 2, 2, 2, 2, 0, 0, 0, 0, 3, 3, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 0, 0, 2, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};
    private String[] WinChars = {"W00", "W01", "W02", "W03", "macron", "breve", "dotaccent", "W07", "ring", "W09", "W0a", "W0b", "W0c", "W0d", "W0e", "W0f", "hungarumlaut", "ogonek", "caron", "W13", "W14", "W15", "W16", "W17", "W18", "W19", "W1a", "W1b", "W1c", "W1d", "W1e", "W1f", "space", "exclam", "quotedbl", "numbersign", "dollar", "percent", "ampersand", "quotesingle", "parenleft", "parenright", "asterisk", "plus", "comma", "hyphen", "period", "slash", "zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "colon", "semicolon", "less", "equal", "greater", "question", "at", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "bracketleft", "backslash", "bracketright", "asciicircum", "underscore", "grave", HtmlTags.f215A, HtmlTags.f216B, "c", "d", "e", "f", "g", "h", HtmlTags.f226I, "j", "k", "l", "m", "n", "o", "p", "q", "r", HtmlTags.f230S, "t", HtmlTags.f234U, "v", "w", "x", "y", "z", "braceleft", "bar", "braceright", "asciitilde", "W7f", "euro", "W81", "quotesinglbase", "florin", "quotedblbase", "ellipsis", "dagger", "daggerdbl", "circumflex", "perthousand", "Scaron", "guilsinglleft", "OE", "W8d", "Zcaron", "W8f", "W90", "quoteleft", "quoteright", "quotedblleft", "quotedblright", "bullet", "endash", "emdash", "tilde", "trademark", "scaron", "guilsinglright", "oe", "W9d", "zcaron", "Ydieresis", "reqspace", "exclamdown", "cent", "sterling", "currency", "yen", "brokenbar", "section", "dieresis", "copyright", "ordfeminine", "guillemotleft", "logicalnot", "syllable", "registered", "macron", "degree", "plusminus", "twosuperior", "threesuperior", "acute", "mu", "paragraph", "periodcentered", "cedilla", "onesuperior", "ordmasculine", "guillemotright", "onequarter", "onehalf", "threequarters", "questiondown", "Agrave", "Aacute", "Acircumflex", "Atilde", "Adieresis", "Aring", "AE", "Ccedilla", "Egrave", "Eacute", "Ecircumflex", "Edieresis", "Igrave", "Iacute", "Icircumflex", "Idieresis", "Eth", "Ntilde", "Ograve", "Oacute", "Ocircumflex", "Otilde", "Odieresis", "multiply", "Oslash", "Ugrave", "Uacute", "Ucircumflex", "Udieresis", "Yacute", "Thorn", "germandbls", "agrave", "aacute", "acircumflex", "atilde", "adieresis", "aring", "ae", "ccedilla", "egrave", "eacute", "ecircumflex", "edieresis", "igrave", "iacute", "icircumflex", "idieresis", "eth", "ntilde", "ograve", "oacute", "ocircumflex", "otilde", "odieresis", "divide", "oslash", "ugrave", "uacute", "ucircumflex", "udieresis", "yacute", "thorn", "ydieresis"};

    private Pfm2afm(RandomAccessFileOrArray randomAccessFileOrArray, OutputStream outputStream) throws IOException {
        this.f429in = randomAccessFileOrArray;
        this.out = new PrintWriter(new OutputStreamWriter(outputStream, "ISO-8859-1"));
    }

    public static void convert(RandomAccessFileOrArray randomAccessFileOrArray, OutputStream outputStream) throws IOException {
        Pfm2afm pfm2afm = new Pfm2afm(randomAccessFileOrArray, outputStream);
        pfm2afm.openpfm();
        pfm2afm.putheader();
        pfm2afm.putchartab();
        pfm2afm.putkerntab();
        pfm2afm.puttrailer();
        pfm2afm.out.flush();
    }

    private String readString(int i) throws IOException {
        byte[] bArr = new byte[i];
        this.f429in.readFully(bArr);
        int i2 = 0;
        while (i2 < i && bArr[i2] != 0) {
            i2++;
        }
        return new String(bArr, 0, i2, "ISO-8859-1");
    }

    private String readString() throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            int i = this.f429in.read();
            if (i > 0) {
                stringBuffer.append((char) i);
            } else {
                return stringBuffer.toString();
            }
        }
    }

    private void outval(int i) {
        this.out.print(TokenParser.f809SP);
        this.out.print(i);
    }

    private void outchar(int i, int i2, String str) {
        this.out.print("C ");
        outval(i);
        this.out.print(" ; WX ");
        outval(i2);
        if (str != null) {
            this.out.print(" ; N ");
            this.out.print(str);
        }
        this.out.print(" ;\n");
    }

    private void openpfm() throws IOException {
        int i;
        this.f429in.seek(0L);
        this.vers = this.f429in.readShortLE();
        this.h_len = this.f429in.readIntLE();
        this.copyright = readString(60);
        this.type = this.f429in.readShortLE();
        this.points = this.f429in.readShortLE();
        this.verres = this.f429in.readShortLE();
        this.horres = this.f429in.readShortLE();
        this.ascent = this.f429in.readShortLE();
        this.intleading = this.f429in.readShortLE();
        this.extleading = this.f429in.readShortLE();
        this.italic = (byte) this.f429in.read();
        this.uline = (byte) this.f429in.read();
        this.overs = (byte) this.f429in.read();
        this.weight = this.f429in.readShortLE();
        this.charset = (byte) this.f429in.read();
        this.pixwidth = this.f429in.readShortLE();
        this.pixheight = this.f429in.readShortLE();
        this.kind = (byte) this.f429in.read();
        this.avgwidth = this.f429in.readShortLE();
        this.maxwidth = this.f429in.readShortLE();
        this.firstchar = this.f429in.read();
        this.lastchar = this.f429in.read();
        this.defchar = (byte) this.f429in.read();
        this.brkchar = (byte) this.f429in.read();
        this.widthby = this.f429in.readShortLE();
        this.device = this.f429in.readIntLE();
        this.face = this.f429in.readIntLE();
        this.bits = this.f429in.readIntLE();
        this.bitoff = this.f429in.readIntLE();
        this.extlen = this.f429in.readShortLE();
        this.psext = this.f429in.readIntLE();
        this.chartab = this.f429in.readIntLE();
        this.res1 = this.f429in.readIntLE();
        this.kernpairs = this.f429in.readIntLE();
        this.res2 = this.f429in.readIntLE();
        this.fontname = this.f429in.readIntLE();
        if (this.h_len != this.f429in.length() || this.extlen != 30 || (i = this.fontname) < 75 || i > 512) {
            throw new IOException(MessageLocalization.getComposedMessage("not.a.valid.pfm.file", new Object[0]));
        }
        this.f429in.seek(this.psext + 14);
        this.capheight = this.f429in.readShortLE();
        this.xheight = this.f429in.readShortLE();
        this.ascender = this.f429in.readShortLE();
        this.descender = this.f429in.readShortLE();
    }

    private void putheader() throws IOException {
        this.out.print("StartFontMetrics 2.0\n");
        if (this.copyright.length() > 0) {
            this.out.print("Comment " + this.copyright + '\n');
        }
        this.out.print("FontName ");
        this.f429in.seek(this.fontname);
        String string = readString();
        this.out.print(string);
        this.out.print("\nEncodingScheme ");
        if (this.charset != 0) {
            this.out.print("FontSpecific\n");
        } else {
            this.out.print("AdobeStandardEncoding\n");
        }
        this.out.print("FullName " + string.replace('-', TokenParser.f809SP));
        int i = this.face;
        if (i != 0) {
            this.f429in.seek(i);
            this.out.print("\nFamilyName " + readString());
        }
        this.out.print("\nWeight ");
        if (this.weight > 475 || string.toLowerCase().indexOf("bold") >= 0) {
            this.out.print("Bold");
        } else {
            short s = this.weight;
            if ((s < 325 && s != 0) || string.toLowerCase().indexOf("light") >= 0) {
                this.out.print("Light");
            } else if (string.toLowerCase().indexOf("black") >= 0) {
                this.out.print("Black");
            } else {
                this.out.print("Medium");
            }
        }
        this.out.print("\nItalicAngle ");
        if (this.italic != 0 || string.toLowerCase().indexOf("italic") >= 0) {
            this.out.print("-12.00");
        } else {
            this.out.print(LatexConstant.Num_0);
        }
        this.out.print("\nIsFixedPitch ");
        if ((this.kind & 1) == 0 || this.avgwidth == this.maxwidth) {
            this.out.print(PdfBoolean.TRUE);
            this.isMono = true;
        } else {
            this.out.print(PdfBoolean.FALSE);
            this.isMono = false;
        }
        this.out.print("\nFontBBox");
        if (this.isMono) {
            outval(-20);
        } else {
            outval(-100);
        }
        outval(-(this.descender + 5));
        outval(this.maxwidth + 10);
        outval(this.ascent + 5);
        this.out.print("\nCapHeight");
        outval(this.capheight);
        this.out.print("\nXHeight");
        outval(this.xheight);
        this.out.print("\nDescender");
        outval(-this.descender);
        this.out.print("\nAscender");
        outval(this.ascender);
        this.out.print('\n');
    }

    private void putchartab() throws IOException {
        int i = (this.lastchar - this.firstchar) + 1;
        int[] iArr = new int[i];
        this.f429in.seek(this.chartab);
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = this.f429in.readUnsignedShortLE();
        }
        int[] iArr2 = new int[256];
        if (this.charset == 0) {
            for (int i3 = this.firstchar; i3 <= this.lastchar; i3++) {
                int[] iArr3 = this.Win2PSStd;
                if (iArr3[i3] != 0) {
                    iArr2[iArr3[i3]] = i3;
                }
            }
        }
        this.out.print("StartCharMetrics");
        outval(i);
        this.out.print('\n');
        if (this.charset != 0) {
            for (int i4 = this.firstchar; i4 <= this.lastchar; i4++) {
                int i5 = this.firstchar;
                if (iArr[i4 - i5] != 0) {
                    outchar(i4, iArr[i4 - i5], null);
                }
            }
        } else {
            for (int i6 = 0; i6 < 256; i6++) {
                int i7 = iArr2[i6];
                if (i7 != 0) {
                    outchar(i6, iArr[i7 - this.firstchar], this.WinChars[i7]);
                    iArr[i7 - this.firstchar] = 0;
                }
            }
            for (int i8 = this.firstchar; i8 <= this.lastchar; i8++) {
                int i9 = this.firstchar;
                if (iArr[i8 - i9] != 0) {
                    outchar(-1, iArr[i8 - i9], this.WinChars[i8]);
                }
            }
        }
        this.out.print("EndCharMetrics\n");
    }

    private void putkerntab() throws IOException {
        int i = this.kernpairs;
        if (i == 0) {
            return;
        }
        this.f429in.seek(i);
        int unsignedShortLE = this.f429in.readUnsignedShortLE() * 3;
        int[] iArr = new int[unsignedShortLE];
        int i2 = 0;
        int i3 = 0;
        while (i2 < unsignedShortLE) {
            int i4 = i2 + 1;
            iArr[i2] = this.f429in.read();
            int i5 = i4 + 1;
            iArr[i4] = this.f429in.read();
            int i6 = i5 + 1;
            short shortLE = this.f429in.readShortLE();
            iArr[i5] = shortLE;
            if (shortLE != 0) {
                i3++;
            }
            i2 = i6;
        }
        if (i3 == 0) {
            return;
        }
        this.out.print("StartKernData\nStartKernPairs");
        outval(i3);
        this.out.print('\n');
        for (int i7 = 0; i7 < unsignedShortLE; i7 += 3) {
            int i8 = i7 + 2;
            if (iArr[i8] != 0) {
                this.out.print("KPX ");
                this.out.print(this.WinChars[iArr[i7]]);
                this.out.print(TokenParser.f809SP);
                this.out.print(this.WinChars[iArr[i7 + 1]]);
                outval(iArr[i8]);
                this.out.print('\n');
            }
        }
        this.out.print("EndKernPairs\nEndKernData\n");
    }

    private void puttrailer() {
        this.out.print("EndFontMetrics\n");
    }
}
