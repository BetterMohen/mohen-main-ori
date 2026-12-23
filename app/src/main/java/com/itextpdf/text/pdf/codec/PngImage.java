package com.itextpdf.text.pdf.codec;

import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.Image;
import com.itextpdf.text.ImgRaw;
import com.itextpdf.text.Utilities;
import com.itextpdf.text.error_messages.MessageLocalization;
import com.itextpdf.text.pdf.ByteBuffer;
import com.itextpdf.text.pdf.ICC_Profile;
import com.itextpdf.text.pdf.PdfArray;
import com.itextpdf.text.pdf.PdfDictionary;
import com.itextpdf.text.pdf.PdfLiteral;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfNumber;
import com.itextpdf.text.pdf.PdfObject;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.PdfString;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import kotlin.UByte;

/* JADX INFO: loaded from: classes.dex */
public class PngImage {
    public static final String IDAT = "IDAT";
    public static final String IEND = "IEND";
    public static final String IHDR = "IHDR";
    public static final String PLTE = "PLTE";
    private static final int PNG_FILTER_AVERAGE = 3;
    private static final int PNG_FILTER_NONE = 0;
    private static final int PNG_FILTER_PAETH = 4;
    private static final int PNG_FILTER_SUB = 1;
    private static final int PNG_FILTER_UP = 2;
    private static final int TRANSFERSIZE = 4096;
    public static final String cHRM = "cHRM";
    public static final String gAMA = "gAMA";
    public static final String iCCP = "iCCP";
    public static final String pHYs = "pHYs";
    public static final String sRGB = "sRGB";
    public static final String tRNS = "tRNS";
    float XYRatio;
    int bitDepth;
    int bytesPerPixel;
    byte[] colorTable;
    int colorType;
    int compressionMethod;
    DataInputStream dataStream;
    int dpiX;
    int dpiY;
    int filterMethod;
    boolean genBWMask;
    int height;
    ICC_Profile icc_profile;
    byte[] image;
    int inputBands;
    PdfName intent;
    int interlaceMethod;

    /* JADX INFO: renamed from: is */
    InputStream f450is;
    boolean palShades;
    byte[] smask;
    byte[] trans;
    int width;

    /* JADX INFO: renamed from: xB */
    float f451xB;

    /* JADX INFO: renamed from: xG */
    float f452xG;

    /* JADX INFO: renamed from: xR */
    float f453xR;

    /* JADX INFO: renamed from: xW */
    float f454xW;

    /* JADX INFO: renamed from: yB */
    float f455yB;

    /* JADX INFO: renamed from: yG */
    float f456yG;

    /* JADX INFO: renamed from: yR */
    float f457yR;

    /* JADX INFO: renamed from: yW */
    float f458yW;
    public static final int[] PNGID = {137, 80, 78, 71, 13, 10, 26, 10};
    private static final PdfName[] intents = {PdfName.PERCEPTUAL, PdfName.RELATIVECOLORIMETRIC, PdfName.SATURATION, PdfName.ABSOLUTECOLORIMETRIC};
    PdfDictionary additional = new PdfDictionary();
    NewByteArrayOutputStream idat = new NewByteArrayOutputStream();
    int transRedGray = -1;
    int transGreen = -1;
    int transBlue = -1;
    float gamma = 1.0f;
    boolean hasCHRM = false;

    PngImage(InputStream inputStream) {
        this.f450is = inputStream;
    }

    public static Image getImage(URL url) throws Throwable {
        InputStream inputStreamOpenStream;
        try {
            inputStreamOpenStream = url.openStream();
            try {
                Image image = getImage(inputStreamOpenStream);
                image.setUrl(url);
                if (inputStreamOpenStream != null) {
                    inputStreamOpenStream.close();
                }
                return image;
            } catch (Throwable th) {
                th = th;
                if (inputStreamOpenStream != null) {
                    inputStreamOpenStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamOpenStream = null;
        }
    }

    public static Image getImage(InputStream inputStream) throws IOException {
        return new PngImage(inputStream).getImage();
    }

    public static Image getImage(String str) throws IOException {
        return getImage(Utilities.toURL(str));
    }

    public static Image getImage(byte[] bArr) throws IOException {
        Image image = getImage(new ByteArrayInputStream(bArr));
        image.setOriginalData(bArr);
        return image;
    }

    boolean checkMarker(String str) {
        if (str.length() != 4) {
            return false;
        }
        for (int i = 0; i < 4; i++) {
            char cCharAt = str.charAt(i);
            if ((cCharAt < 'a' || cCharAt > 'z') && (cCharAt < 'A' || cCharAt > 'Z')) {
                return false;
            }
        }
        return true;
    }

    void readPng() throws IOException {
        int i = 0;
        while (true) {
            int[] iArr = PNGID;
            if (i < iArr.length) {
                if (iArr[i] != this.f450is.read()) {
                    throw new IOException(MessageLocalization.getComposedMessage("file.is.not.a.valid.png", new Object[0]));
                }
                i++;
            } else {
                int i2 = 4096;
                byte[] bArr = new byte[4096];
                while (true) {
                    int i3 = getInt(this.f450is);
                    String string = getString(this.f450is);
                    if (i3 < 0 || !checkMarker(string)) {
                        break;
                    }
                    if (IDAT.equals(string)) {
                        while (i3 != 0) {
                            int i4 = this.f450is.read(bArr, 0, Math.min(i3, i2));
                            if (i4 < 0) {
                                return;
                            }
                            this.idat.write(bArr, 0, i4);
                            i3 -= i4;
                        }
                    } else if (tRNS.equals(string)) {
                        int i5 = this.colorType;
                        if (i5 != 0) {
                            if (i5 != 2) {
                                if (i5 == 3 && i3 > 0) {
                                    this.trans = new byte[i3];
                                    for (int i6 = 0; i6 < i3; i6++) {
                                        this.trans[i6] = (byte) this.f450is.read();
                                    }
                                    i3 = 0;
                                }
                            } else if (i3 >= 6) {
                                i3 -= 6;
                                int word = getWord(this.f450is);
                                int word2 = getWord(this.f450is);
                                int word3 = getWord(this.f450is);
                                if (this.bitDepth == 16) {
                                    this.transRedGray = word;
                                    this.transGreen = word2;
                                    this.transBlue = word3;
                                } else {
                                    this.additional.put(PdfName.MASK, new PdfLiteral(LatexConstant.Bracket_Left + word + " " + word + " " + word2 + " " + word2 + " " + word3 + " " + word3 + LatexConstant.Bracket_Right));
                                }
                            }
                        } else if (i3 >= 2) {
                            i3 -= 2;
                            int word4 = getWord(this.f450is);
                            if (this.bitDepth == 16) {
                                this.transRedGray = word4;
                            } else {
                                this.additional.put(PdfName.MASK, new PdfLiteral(LatexConstant.Bracket_Left + word4 + " " + word4 + LatexConstant.Bracket_Right));
                            }
                        }
                        Utilities.skip(this.f450is, i3);
                    } else if (IHDR.equals(string)) {
                        this.width = getInt(this.f450is);
                        this.height = getInt(this.f450is);
                        this.bitDepth = this.f450is.read();
                        this.colorType = this.f450is.read();
                        this.compressionMethod = this.f450is.read();
                        this.filterMethod = this.f450is.read();
                        this.interlaceMethod = this.f450is.read();
                    } else if (PLTE.equals(string)) {
                        if (this.colorType == 3) {
                            PdfArray pdfArray = new PdfArray();
                            pdfArray.add(PdfName.INDEXED);
                            pdfArray.add(getColorspace());
                            pdfArray.add(new PdfNumber((i3 / 3) - 1));
                            ByteBuffer byteBuffer = new ByteBuffer();
                            while (true) {
                                int i7 = i3 - 1;
                                if (i3 <= 0) {
                                    break;
                                }
                                byteBuffer.append_i(this.f450is.read());
                                i3 = i7;
                            }
                            byte[] byteArray = byteBuffer.toByteArray();
                            this.colorTable = byteArray;
                            pdfArray.add(new PdfString(byteArray));
                            this.additional.put(PdfName.COLORSPACE, pdfArray);
                        } else {
                            Utilities.skip(this.f450is, i3);
                        }
                    } else if (pHYs.equals(string)) {
                        int i8 = getInt(this.f450is);
                        int i9 = getInt(this.f450is);
                        if (this.f450is.read() == 1) {
                            this.dpiX = (int) ((i8 * 0.0254f) + 0.5f);
                            this.dpiY = (int) ((i9 * 0.0254f) + 0.5f);
                        } else if (i9 != 0) {
                            this.XYRatio = i8 / i9;
                        }
                    } else if (cHRM.equals(string)) {
                        this.f454xW = getInt(this.f450is) / 100000.0f;
                        this.f458yW = getInt(this.f450is) / 100000.0f;
                        this.f453xR = getInt(this.f450is) / 100000.0f;
                        this.f457yR = getInt(this.f450is) / 100000.0f;
                        this.f452xG = getInt(this.f450is) / 100000.0f;
                        this.f456yG = getInt(this.f450is) / 100000.0f;
                        this.f451xB = getInt(this.f450is) / 100000.0f;
                        this.f455yB = getInt(this.f450is) / 100000.0f;
                        this.hasCHRM = Math.abs(this.f454xW) >= 1.0E-4f && Math.abs(this.f458yW) >= 1.0E-4f && Math.abs(this.f453xR) >= 1.0E-4f && Math.abs(this.f457yR) >= 1.0E-4f && Math.abs(this.f452xG) >= 1.0E-4f && Math.abs(this.f456yG) >= 1.0E-4f && Math.abs(this.f451xB) >= 1.0E-4f && Math.abs(this.f455yB) >= 1.0E-4f;
                    } else if (sRGB.equals(string)) {
                        this.intent = intents[this.f450is.read()];
                        this.gamma = 2.2f;
                        this.f454xW = 0.3127f;
                        this.f458yW = 0.329f;
                        this.f453xR = 0.64f;
                        this.f457yR = 0.33f;
                        this.f452xG = 0.3f;
                        this.f456yG = 0.6f;
                        this.f451xB = 0.15f;
                        this.f455yB = 0.06f;
                        this.hasCHRM = true;
                    } else if (gAMA.equals(string)) {
                        int i10 = getInt(this.f450is);
                        if (i10 != 0) {
                            this.gamma = 100000.0f / i10;
                            if (!this.hasCHRM) {
                                this.f454xW = 0.3127f;
                                this.f458yW = 0.329f;
                                this.f453xR = 0.64f;
                                this.f457yR = 0.33f;
                                this.f452xG = 0.3f;
                                this.f456yG = 0.6f;
                                this.f451xB = 0.15f;
                                this.f455yB = 0.06f;
                                this.hasCHRM = true;
                            }
                        }
                    } else if (iCCP.equals(string)) {
                        do {
                            i3--;
                        } while (this.f450is.read() != 0);
                        this.f450is.read();
                        int i11 = i3 - 1;
                        byte[] bArr2 = new byte[i11];
                        int i12 = 0;
                        while (i11 > 0) {
                            int i13 = this.f450is.read(bArr2, i12, i11);
                            if (i13 < 0) {
                                throw new IOException(MessageLocalization.getComposedMessage("premature.end.of.file", new Object[0]));
                            }
                            i12 += i13;
                            i11 -= i13;
                        }
                        try {
                            this.icc_profile = ICC_Profile.getInstance(PdfReader.FlateDecode(bArr2, true));
                        } catch (RuntimeException unused) {
                            this.icc_profile = null;
                        }
                    } else if (IEND.equals(string)) {
                        return;
                    } else {
                        Utilities.skip(this.f450is, i3);
                    }
                    Utilities.skip(this.f450is, 4);
                    i2 = 4096;
                }
                throw new IOException(MessageLocalization.getComposedMessage("corrupted.png.file", new Object[0]));
            }
        }
    }

    PdfObject getColorspace() {
        if (this.icc_profile != null) {
            if ((this.colorType & 2) == 0) {
                return PdfName.DEVICEGRAY;
            }
            return PdfName.DEVICERGB;
        }
        if (this.gamma == 1.0f && !this.hasCHRM) {
            if ((this.colorType & 2) == 0) {
                return PdfName.DEVICEGRAY;
            }
            return PdfName.DEVICERGB;
        }
        PdfArray pdfArray = new PdfArray();
        PdfDictionary pdfDictionary = new PdfDictionary();
        if ((this.colorType & 2) != 0) {
            PdfObject pdfLiteral = new PdfLiteral("[1 1 1]");
            pdfArray.add(PdfName.CALRGB);
            if (this.gamma != 1.0f) {
                PdfArray pdfArray2 = new PdfArray();
                PdfNumber pdfNumber = new PdfNumber(this.gamma);
                pdfArray2.add(pdfNumber);
                pdfArray2.add(pdfNumber);
                pdfArray2.add(pdfNumber);
                pdfDictionary.put(PdfName.GAMMA, pdfArray2);
            }
            if (this.hasCHRM) {
                float f = this.f458yW;
                float f2 = this.f452xG;
                float f3 = this.f451xB;
                float f4 = this.f457yR;
                float f5 = this.f453xR;
                float f6 = this.f456yG;
                float f7 = this.f455yB;
                float f8 = ((((f2 - f3) * f4) - ((f5 - f3) * f6)) + ((f5 - f2) * f7)) * f;
                float f9 = this.f454xW;
                float f10 = (((((f2 - f3) * f) - ((f9 - f3) * f6)) + ((f9 - f2) * f7)) * f4) / f8;
                float f11 = (f10 * f5) / f4;
                float f12 = (((1.0f - f5) / f4) - 1.0f) * f10;
                float f13 = ((-f6) * ((((f5 - f3) * f) - ((f9 - f3) * f4)) + ((f9 - f5) * f7))) / f8;
                float f14 = (f13 * f2) / f6;
                float f15 = f13 * (((1.0f - f2) / f6) - 1.0f);
                float f16 = (((((f5 - f2) * f) - ((f9 - f2) * f)) + ((f9 - f5) * f6)) * f7) / f8;
                float f17 = (f16 * f3) / f7;
                float f18 = (((1.0f - f3) / f7) - 1.0f) * f16;
                PdfArray pdfArray3 = new PdfArray();
                pdfArray3.add(new PdfNumber(f11 + f14 + f17));
                pdfArray3.add(new PdfNumber(1.0f));
                pdfArray3.add(new PdfNumber(f12 + f15 + f18));
                PdfArray pdfArray4 = new PdfArray();
                pdfArray4.add(new PdfNumber(f11));
                pdfArray4.add(new PdfNumber(f10));
                pdfArray4.add(new PdfNumber(f12));
                pdfArray4.add(new PdfNumber(f14));
                pdfArray4.add(new PdfNumber(f13));
                pdfArray4.add(new PdfNumber(f15));
                pdfArray4.add(new PdfNumber(f17));
                pdfArray4.add(new PdfNumber(f16));
                pdfArray4.add(new PdfNumber(f18));
                pdfDictionary.put(PdfName.MATRIX, pdfArray4);
                pdfLiteral = pdfArray3;
            }
            pdfDictionary.put(PdfName.WHITEPOINT, pdfLiteral);
            pdfArray.add(pdfDictionary);
        } else {
            if (this.gamma == 1.0f) {
                return PdfName.DEVICEGRAY;
            }
            pdfArray.add(PdfName.CALGRAY);
            pdfDictionary.put(PdfName.GAMMA, new PdfNumber(this.gamma));
            pdfDictionary.put(PdfName.WHITEPOINT, new PdfLiteral("[1 1 1]"));
            pdfArray.add(pdfDictionary);
        }
        return pdfArray;
    }

    Image getImage() throws IOException {
        int i;
        int i2;
        Image imgRaw;
        readPng();
        try {
            this.palShades = false;
            if (this.trans != null) {
                int i3 = 0;
                i = 0;
                i2 = 0;
                while (true) {
                    byte[] bArr = this.trans;
                    if (i3 < bArr.length) {
                        int i4 = bArr[i3] & UByte.MAX_VALUE;
                        if (i4 == 0) {
                            i++;
                            i2 = i3;
                        }
                        if (i4 != 0 && i4 != 255) {
                            this.palShades = true;
                            break;
                        }
                        i3++;
                    } else {
                        break;
                    }
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if ((this.colorType & 4) != 0) {
                this.palShades = true;
            }
            boolean z = this.palShades;
            boolean z2 = !z && (i > 1 || this.transRedGray >= 0);
            this.genBWMask = z2;
            if (!z && !z2 && i == 1) {
                this.additional.put(PdfName.MASK, new PdfLiteral(LatexConstant.Bracket_Left + i2 + " " + i2 + LatexConstant.Bracket_Right));
            }
            boolean z3 = this.interlaceMethod == 1 || this.bitDepth == 16 || (this.colorType & 4) != 0 || this.palShades || this.genBWMask;
            int i5 = this.colorType;
            if (i5 == 0) {
                this.inputBands = 1;
            } else if (i5 == 6) {
                this.inputBands = 4;
            } else if (i5 == 2) {
                this.inputBands = 3;
            } else if (i5 == 3) {
                this.inputBands = 1;
            } else if (i5 == 4) {
                this.inputBands = 2;
            }
            if (z3) {
                decodeIdat();
            }
            int i6 = this.inputBands;
            int i7 = this.colorType;
            if ((i7 & 4) != 0) {
                i6--;
            }
            int i8 = i6;
            int i9 = this.bitDepth;
            int i10 = i9 == 16 ? 8 : i9;
            byte[] bArr2 = this.image;
            if (bArr2 == null) {
                imgRaw = new ImgRaw(this.width, this.height, i8, i10, this.idat.toByteArray());
                imgRaw.setDeflated(true);
                PdfDictionary pdfDictionary = new PdfDictionary();
                pdfDictionary.put(PdfName.BITSPERCOMPONENT, new PdfNumber(this.bitDepth));
                pdfDictionary.put(PdfName.PREDICTOR, new PdfNumber(15));
                pdfDictionary.put(PdfName.COLUMNS, new PdfNumber(this.width));
                PdfName pdfName = PdfName.COLORS;
                int i11 = this.colorType;
                pdfDictionary.put(pdfName, new PdfNumber((i11 == 3 || (i11 & 2) == 0) ? 1 : 3));
                this.additional.put(PdfName.DECODEPARMS, pdfDictionary);
            } else if (i7 == 3) {
                imgRaw = new ImgRaw(this.width, this.height, i8, i10, this.image);
            } else {
                imgRaw = Image.getInstance(this.width, this.height, i8, i10, bArr2);
            }
            if (this.additional.get(PdfName.COLORSPACE) == null) {
                this.additional.put(PdfName.COLORSPACE, getColorspace());
            }
            if (this.intent != null) {
                this.additional.put(PdfName.INTENT, this.intent);
            }
            if (this.additional.size() > 0) {
                imgRaw.setAdditional(this.additional);
            }
            ICC_Profile iCC_Profile = this.icc_profile;
            if (iCC_Profile != null) {
                imgRaw.tagICC(iCC_Profile);
            }
            if (this.palShades) {
                Image image = Image.getInstance(this.width, this.height, 1, 8, this.smask);
                image.makeMask();
                imgRaw.setImageMask(image);
            }
            if (this.genBWMask) {
                Image image2 = Image.getInstance(this.width, this.height, 1, 1, this.smask);
                image2.makeMask();
                imgRaw.setImageMask(image2);
            }
            imgRaw.setDpi(this.dpiX, this.dpiY);
            imgRaw.setXYRatio(this.XYRatio);
            imgRaw.setOriginalType(2);
            return imgRaw;
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }

    void decodeIdat() {
        int i = this.bitDepth;
        int i2 = i == 16 ? 8 : i;
        int i3 = -1;
        int i4 = i == 16 ? 2 : 1;
        this.bytesPerPixel = i4;
        int i5 = this.colorType;
        if (i5 == 0) {
            i3 = (((i2 * this.width) + 7) / 8) * this.height;
        } else if (i5 == 6) {
            i3 = this.width * 3 * this.height;
            this.bytesPerPixel = i4 * 4;
        } else if (i5 == 2) {
            i3 = this.width * 3 * this.height;
            this.bytesPerPixel = i4 * 3;
        } else if (i5 == 3) {
            i3 = this.interlaceMethod == 1 ? (((i2 * this.width) + 7) / 8) * this.height : -1;
            this.bytesPerPixel = 1;
        } else if (i5 == 4) {
            i3 = this.width * this.height;
            this.bytesPerPixel = i4 * 2;
        }
        if (i3 >= 0) {
            this.image = new byte[i3];
        }
        if (this.palShades) {
            this.smask = new byte[this.width * this.height];
        } else if (this.genBWMask) {
            this.smask = new byte[((this.width + 7) / 8) * this.height];
        }
        this.dataStream = new DataInputStream(new InflaterInputStream(new ByteArrayInputStream(this.idat.getBuf(), 0, this.idat.size()), new Inflater()));
        if (this.interlaceMethod != 1) {
            decodePass(0, 0, 1, 1, this.width, this.height);
            return;
        }
        decodePass(0, 0, 8, 8, (this.width + 7) / 8, (this.height + 7) / 8);
        decodePass(4, 0, 8, 8, (this.width + 3) / 8, (this.height + 7) / 8);
        decodePass(0, 4, 4, 8, (this.width + 3) / 4, (this.height + 3) / 8);
        decodePass(2, 0, 4, 4, (this.width + 1) / 4, (this.height + 3) / 4);
        decodePass(0, 2, 2, 4, (this.width + 1) / 2, (this.height + 1) / 4);
        decodePass(1, 0, 2, 2, this.width / 2, (this.height + 1) / 2);
        decodePass(0, 1, 1, 2, this.width, this.height / 2);
    }

    void decodePass(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        if (i5 == 0 || i6 == 0) {
            return;
        }
        int i8 = (((this.inputBands * i5) * this.bitDepth) + 7) / 8;
        int i9 = i2;
        byte[] bArr = new byte[i8];
        byte[] bArr2 = new byte[i8];
        int i10 = 0;
        while (i10 < i6) {
            try {
                i7 = this.dataStream.read();
                try {
                    this.dataStream.readFully(bArr, 0, i8);
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                i7 = 0;
            }
            if (i7 != 0) {
                if (i7 == 1) {
                    decodeSubFilter(bArr, i8, this.bytesPerPixel);
                } else if (i7 == 2) {
                    decodeUpFilter(bArr, bArr2, i8);
                } else if (i7 == 3) {
                    decodeAverageFilter(bArr, bArr2, i8, this.bytesPerPixel);
                } else if (i7 == 4) {
                    decodePaethFilter(bArr, bArr2, i8, this.bytesPerPixel);
                } else {
                    throw new RuntimeException(MessageLocalization.getComposedMessage("png.filter.unknown", new Object[0]));
                }
            }
            processPixels(bArr, i, i3, i9, i5);
            i10++;
            i9 += i4;
            byte[] bArr3 = bArr2;
            bArr2 = bArr;
            bArr = bArr3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0020  */
    void processPixels(byte[] bArr, int i, int i2, int i3, int i4) {
        int i5;
        int[] pixel = getPixel(bArr);
        int i6 = this.colorType;
        if (i6 == 0) {
            i5 = 1;
        } else if (i6 == 6 || i6 == 2) {
            i5 = 3;
        } else if (i6 == 3 || i6 == 4) {
            i5 = 1;
        } else {
            i5 = 0;
        }
        int i7 = 16;
        if (this.image != null) {
            int i8 = this.width * i5;
            int i9 = this.bitDepth;
            if (i9 == 16) {
                i9 = 8;
            }
            int i10 = ((i8 * i9) + 7) / 8;
            int i11 = i;
            int i12 = 0;
            while (i12 < i4) {
                setPixel(this.image, pixel, this.inputBands * i12, i5, i11, i3, this.bitDepth, i10);
                i11 += i2;
                i12++;
                i7 = i7;
            }
        }
        int i13 = i7;
        if (this.palShades) {
            if ((this.colorType & 4) != 0) {
                if (this.bitDepth == i13) {
                    for (int i14 = 0; i14 < i4; i14++) {
                        int i15 = (this.inputBands * i14) + i5;
                        pixel[i15] = pixel[i15] >>> 8;
                    }
                }
                int i16 = this.width;
                int i17 = i;
                for (int i18 = 0; i18 < i4; i18++) {
                    setPixel(this.smask, pixel, (this.inputBands * i18) + i5, 1, i17, i3, 8, i16);
                    i17 += i2;
                }
                return;
            }
            int i19 = this.width;
            int[] iArr = new int[1];
            int i20 = i;
            for (int i21 = 0; i21 < i4; i21++) {
                int i22 = pixel[i21];
                byte[] bArr2 = this.trans;
                if (i22 < bArr2.length) {
                    iArr[0] = bArr2[i22];
                } else {
                    iArr[0] = 255;
                }
                setPixel(this.smask, iArr, 0, 1, i20, i3, 8, i19);
                i20 += i2;
            }
            return;
        }
        if (this.genBWMask) {
            int i23 = this.colorType;
            if (i23 == 0) {
                int i24 = (this.width + 7) / 8;
                int[] iArr2 = new int[1];
                int i25 = i;
                for (int i26 = 0; i26 < i4; i26++) {
                    iArr2[0] = pixel[i26] == this.transRedGray ? 1 : 0;
                    setPixel(this.smask, iArr2, 0, 1, i25, i3, 1, i24);
                    i25 += i2;
                }
                return;
            }
            if (i23 == 2) {
                int i27 = (this.width + 7) / 8;
                int[] iArr3 = new int[1];
                int i28 = i;
                for (int i29 = 0; i29 < i4; i29++) {
                    int i30 = this.inputBands * i29;
                    iArr3[0] = (pixel[i30] == this.transRedGray && pixel[i30 + 1] == this.transGreen && pixel[i30 + 2] == this.transBlue) ? 1 : 0;
                    setPixel(this.smask, iArr3, 0, 1, i28, i3, 1, i27);
                    i28 += i2;
                }
                return;
            }
            if (i23 != 3) {
                return;
            }
            int i31 = (this.width + 7) / 8;
            int[] iArr4 = new int[1];
            int i32 = i;
            for (int i33 = 0; i33 < i4; i33++) {
                int i34 = pixel[i33];
                byte[] bArr3 = this.trans;
                iArr4[0] = (i34 >= bArr3.length || bArr3[i34] != 0) ? 0 : 1;
                setPixel(this.smask, iArr4, 0, 1, i32, i3, 1, i31);
                i32 += i2;
            }
        }
    }

    static int getPixel(byte[] bArr, int i, int i2, int i3, int i4) {
        if (i3 == 8) {
            return bArr[(i4 * i2) + i] & UByte.MAX_VALUE;
        }
        int i5 = i4 * i2;
        int i6 = 8 / i3;
        return (bArr[i5 + (i / i6)] >> ((8 - ((i % i6) * i3)) - i3)) & ((1 << i3) - 1);
    }

    static void setPixel(byte[] bArr, int[] iArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = 0;
        if (i5 == 8) {
            int i8 = (i6 * i4) + (i3 * i2);
            while (i7 < i2) {
                bArr[i8 + i7] = (byte) iArr[i7 + i];
                i7++;
            }
            return;
        }
        if (i5 != 16) {
            int i9 = 8 / i5;
            int i10 = (i6 * i4) + (i3 / i9);
            bArr[i10] = (byte) ((iArr[i] << ((8 - ((i3 % i9) * i5)) - i5)) | bArr[i10]);
        } else {
            int i11 = (i6 * i4) + (i3 * i2);
            while (i7 < i2) {
                bArr[i11 + i7] = (byte) (iArr[i7 + i] >>> 8);
                i7++;
            }
        }
    }

    int[] getPixel(byte[] bArr) {
        int i = this.bitDepth;
        int i2 = 0;
        if (i == 8) {
            int length = bArr.length;
            int[] iArr = new int[length];
            while (i2 < length) {
                iArr[i2] = bArr[i2] & UByte.MAX_VALUE;
                i2++;
            }
            return iArr;
        }
        if (i == 16) {
            int length2 = bArr.length / 2;
            int[] iArr2 = new int[length2];
            while (i2 < length2) {
                int i3 = i2 * 2;
                iArr2[i2] = ((bArr[i3] & UByte.MAX_VALUE) << 8) + (bArr[i3 + 1] & UByte.MAX_VALUE);
                i2++;
            }
            return iArr2;
        }
        int[] iArr3 = new int[(bArr.length * 8) / i];
        int i4 = 8 / i;
        int i5 = (1 << i) - 1;
        int i6 = 0;
        while (i2 < bArr.length) {
            int i7 = i4 - 1;
            while (i7 >= 0) {
                iArr3[i6] = (bArr[i2] >>> (this.bitDepth * i7)) & i5;
                i7--;
                i6++;
            }
            i2++;
        }
        return iArr3;
    }

    private static void decodeSubFilter(byte[] bArr, int i, int i2) {
        for (int i3 = i2; i3 < i; i3++) {
            bArr[i3] = (byte) ((bArr[i3] & UByte.MAX_VALUE) + (bArr[i3 - i2] & UByte.MAX_VALUE));
        }
    }

    private static void decodeUpFilter(byte[] bArr, byte[] bArr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((bArr[i2] & UByte.MAX_VALUE) + (bArr2[i2] & UByte.MAX_VALUE));
        }
    }

    private static void decodeAverageFilter(byte[] bArr, byte[] bArr2, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[i3] = (byte) ((bArr[i3] & UByte.MAX_VALUE) + ((bArr2[i3] & UByte.MAX_VALUE) / 2));
        }
        for (int i4 = i2; i4 < i; i4++) {
            bArr[i4] = (byte) ((bArr[i4] & UByte.MAX_VALUE) + (((bArr[i4 - i2] & UByte.MAX_VALUE) + (bArr2[i4] & UByte.MAX_VALUE)) / 2));
        }
    }

    private static int paethPredictor(int i, int i2, int i3) {
        int i4 = (i + i2) - i3;
        int iAbs = Math.abs(i4 - i);
        int iAbs2 = Math.abs(i4 - i2);
        int iAbs3 = Math.abs(i4 - i3);
        if (iAbs > iAbs2 || iAbs > iAbs3) {
            return iAbs2 <= iAbs3 ? i2 : i3;
        }
        return i;
    }

    private static void decodePaethFilter(byte[] bArr, byte[] bArr2, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[i3] = (byte) ((bArr[i3] & UByte.MAX_VALUE) + (bArr2[i3] & UByte.MAX_VALUE));
        }
        for (int i4 = i2; i4 < i; i4++) {
            int i5 = i4 - i2;
            bArr[i4] = (byte) ((bArr[i4] & UByte.MAX_VALUE) + paethPredictor(bArr[i5] & UByte.MAX_VALUE, bArr2[i4] & UByte.MAX_VALUE, bArr2[i5] & UByte.MAX_VALUE));
        }
    }

    static class NewByteArrayOutputStream extends ByteArrayOutputStream {
        NewByteArrayOutputStream() {
        }

        public byte[] getBuf() {
            return this.buf;
        }
    }

    public static final int getInt(InputStream inputStream) throws IOException {
        return (inputStream.read() << 24) + (inputStream.read() << 16) + (inputStream.read() << 8) + inputStream.read();
    }

    public static final int getWord(InputStream inputStream) throws IOException {
        return (inputStream.read() << 8) + inputStream.read();
    }

    public static final String getString(InputStream inputStream) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < 4; i++) {
            stringBuffer.append((char) inputStream.read());
        }
        return stringBuffer.toString();
    }
}
