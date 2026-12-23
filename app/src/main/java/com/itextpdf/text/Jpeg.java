package com.itextpdf.text;

import com.alibaba.fastjson.asm.Opcodes;
import com.itextpdf.text.error_messages.MessageLocalization;
import com.itextpdf.text.pdf.ICC_Profile;
import com.mohen.practice.view.MyCorrectView;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import kotlin.UByte;
import org.apache.http.HttpStatus;
import org.bouncycastle.math.Primes;

/* JADX INFO: loaded from: classes.dex */
public class Jpeg extends Image {
    public static final int M_APP0 = 224;
    public static final int M_APP2 = 226;
    public static final int M_APPD = 237;
    public static final int M_APPE = 238;
    public static final int NOPARAM_MARKER = 2;
    public static final int NOT_A_MARKER = -1;
    public static final int UNSUPPORTED_MARKER = 1;
    public static final int VALID_MARKER = 0;
    private byte[][] icc;
    public static final int[] VALID_MARKERS = {192, Opcodes.INSTANCEOF, 194};
    public static final int[] UNSUPPORTED_MARKERS = {195, 197, Opcodes.IFNULL, Opcodes.IFNONNULL, 200, 201, 202, 203, HttpStatus.SC_RESET_CONTENT, HttpStatus.SC_PARTIAL_CONTENT, HttpStatus.SC_MULTI_STATUS};
    public static final int[] NOPARAM_MARKERS = {208, 209, MyCorrectView.PAPER_WIDTH, Primes.SMALL_FACTOR_LIMIT, 212, 213, 214, 215, 216, 1};
    public static final byte[] JFIF_ID = {74, 70, 73, 70, 0};
    public static final byte[] PS_8BIM_RESO = {56, 66, 73, 77, 3, -19};

    Jpeg(Image image) {
        super(image);
    }

    public Jpeg(URL url) throws Throwable {
        super(url);
        processParameters();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Jpeg(byte[] bArr) throws Throwable {
        super((URL) null);
        this.rawData = bArr;
        this.originalData = bArr;
        processParameters();
    }

    public Jpeg(byte[] bArr, float f, float f2) throws BadElementException, IOException {
        this(bArr);
        this.scaledWidth = f;
        this.scaledHeight = f2;
    }

    private static final int getShort(InputStream inputStream) throws IOException {
        return (inputStream.read() << 8) + inputStream.read();
    }

    private static final int marker(int i) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int[] iArr = VALID_MARKERS;
            if (i3 >= iArr.length) {
                int i4 = 0;
                while (true) {
                    int[] iArr2 = NOPARAM_MARKERS;
                    if (i4 >= iArr2.length) {
                        while (true) {
                            int[] iArr3 = UNSUPPORTED_MARKERS;
                            if (i2 >= iArr3.length) {
                                return -1;
                            }
                            if (i == iArr3[i2]) {
                                return 1;
                            }
                            i2++;
                        }
                    } else {
                        if (i == iArr2[i4]) {
                            return 2;
                        }
                        i4++;
                    }
                }
            } else {
                if (i == iArr[i3]) {
                    return 0;
                }
                i3++;
            }
        }
    }

    private void processParameters() throws Throwable {
        InputStream inputStream;
        InputStream byteArrayInputStream;
        String string;
        boolean z;
        int i;
        this.type = 32;
        this.originalType = 1;
        try {
            if (this.rawData == null) {
                byteArrayInputStream = this.url.openStream();
                try {
                    string = this.url.toString();
                } catch (Throwable th) {
                    th = th;
                    inputStream = byteArrayInputStream;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    throw th;
                }
            } else {
                byteArrayInputStream = new ByteArrayInputStream(this.rawData);
                string = "Byte array";
            }
            int i2 = 0;
            if (byteArrayInputStream.read() != 255 || byteArrayInputStream.read() != 216) {
                throw new BadElementException(MessageLocalization.getComposedMessage("1.is.not.a.valid.jpeg.file", string));
            }
            int i3 = 1;
            while (true) {
                int i4 = byteArrayInputStream.read();
                if (i4 < 0) {
                    throw new IOException(MessageLocalization.getComposedMessage("premature.eof.while.reading.jpg", new Object[0]));
                }
                if (i4 == 255) {
                    int i5 = byteArrayInputStream.read();
                    if (i3 != 0 && i5 == 224) {
                        int i6 = getShort(byteArrayInputStream);
                        if (i6 < 16) {
                            Utilities.skip(byteArrayInputStream, i6 - 2);
                        } else {
                            int length = JFIF_ID.length;
                            byte[] bArr = new byte[length];
                            if (byteArrayInputStream.read(bArr) != length) {
                                Object[] objArr = new Object[1];
                                objArr[i2] = string;
                                throw new BadElementException(MessageLocalization.getComposedMessage("1.corrupted.jfif.marker", objArr));
                            }
                            int i7 = i2;
                            while (true) {
                                if (i7 >= length) {
                                    i = 1;
                                    break;
                                } else {
                                    if (bArr[i7] != JFIF_ID[i7]) {
                                        i = i2;
                                        break;
                                    }
                                    i7++;
                                }
                            }
                            if (i == 0) {
                                Utilities.skip(byteArrayInputStream, (i6 - 2) - length);
                            } else {
                                Utilities.skip(byteArrayInputStream, 2);
                                int i8 = byteArrayInputStream.read();
                                int i9 = getShort(byteArrayInputStream);
                                int i10 = getShort(byteArrayInputStream);
                                if (i8 == 1) {
                                    this.dpiX = i9;
                                    this.dpiY = i10;
                                } else if (i8 == 2) {
                                    this.dpiX = (int) ((i9 * 2.54f) + 0.5f);
                                    this.dpiY = (int) ((i10 * 2.54f) + 0.5f);
                                }
                                Utilities.skip(byteArrayInputStream, ((i6 - 2) - length) - 7);
                            }
                        }
                        i3 = i2;
                    } else if (i5 == 238) {
                        int i11 = getShort(byteArrayInputStream) - 2;
                        byte[] bArr2 = new byte[i11];
                        for (int i12 = i2; i12 < i11; i12++) {
                            bArr2[i12] = (byte) byteArrayInputStream.read();
                        }
                        if (i11 >= 12 && new String(bArr2, i2, 5, "ISO-8859-1").equals("Adobe")) {
                            this.invert = true;
                        }
                    } else if (i5 == 226) {
                        int i13 = getShort(byteArrayInputStream) - 2;
                        byte[] bArr3 = new byte[i13];
                        for (int i14 = i2; i14 < i13; i14++) {
                            bArr3[i14] = (byte) byteArrayInputStream.read();
                        }
                        if (i13 >= 14 && new String(bArr3, i2, 11, "ISO-8859-1").equals("ICC_PROFILE")) {
                            int i15 = bArr3[12] & UByte.MAX_VALUE;
                            int i16 = bArr3[13] & 255;
                            if (i15 < 1) {
                                i15 = 1;
                            }
                            if (i16 < 1) {
                                i16 = 1;
                            }
                            if (this.icc == null) {
                                this.icc = new byte[i16][];
                            }
                            this.icc[i15 - 1] = bArr3;
                        }
                    } else if (i5 == 237) {
                        int i17 = getShort(byteArrayInputStream) - 2;
                        byte[] bArr4 = new byte[i17];
                        for (int i18 = i2; i18 < i17; i18++) {
                            bArr4[i18] = (byte) byteArrayInputStream.read();
                        }
                        int i19 = i2;
                        while (i19 < i17 - PS_8BIM_RESO.length) {
                            int i20 = i2;
                            while (true) {
                                byte[] bArr5 = PS_8BIM_RESO;
                                if (i20 >= bArr5.length) {
                                    z = true;
                                    break;
                                } else {
                                    if (bArr4[i19 + i20] != bArr5[i20]) {
                                        z = false;
                                        break;
                                    }
                                    i20++;
                                }
                            }
                            if (z) {
                                break;
                            }
                            i19++;
                            i2 = 0;
                        }
                        byte[] bArr6 = PS_8BIM_RESO;
                        int length2 = i19 + bArr6.length;
                        if (length2 < i17 - bArr6.length) {
                            byte b = (byte) (bArr4[length2] + 1);
                            if (b % 2 == 1) {
                                b = (byte) (b + 1);
                            }
                            int i21 = length2 + b;
                            if ((bArr4[i21] << 24) + (bArr4[i21 + 1] << 16) + (bArr4[i21 + 2] << 8) + bArr4[i21 + 3] == 16) {
                                int i22 = i21 + 4;
                                int i23 = (bArr4[i22] << 8) + (bArr4[i22 + 1] & UByte.MAX_VALUE);
                                int i24 = i22 + 2 + 2;
                                int i25 = (bArr4[i24] << 8) + (bArr4[i24 + 1] & UByte.MAX_VALUE);
                                int i26 = i24 + 2 + 2;
                                int i27 = (bArr4[i26] << 8) + (bArr4[i26 + 1] & UByte.MAX_VALUE);
                                int i28 = i26 + 2 + 2;
                                int i29 = (bArr4[i28] << 8) + (bArr4[i28 + 1] & UByte.MAX_VALUE);
                                if (i25 == 1 || i25 == 2) {
                                    if (i25 == 2) {
                                        i23 = (int) ((i23 * 2.54f) + 0.5f);
                                    }
                                    if (this.dpiX == 0 || this.dpiX == i23) {
                                        this.dpiX = i23;
                                    }
                                }
                                if (i29 == 1 || i29 == 2) {
                                    if (i29 == 2) {
                                        i27 = (int) ((i27 * 2.54f) + 0.5f);
                                    }
                                    if (this.dpiY == 0 || this.dpiY == i27) {
                                        this.dpiY = i27;
                                    }
                                }
                            }
                        }
                    } else {
                        int iMarker = marker(i5);
                        if (iMarker == 0) {
                            Utilities.skip(byteArrayInputStream, 2);
                            if (byteArrayInputStream.read() != 8) {
                                throw new BadElementException(MessageLocalization.getComposedMessage("1.must.have.8.bits.per.component", string));
                            }
                            this.scaledHeight = getShort(byteArrayInputStream);
                            setTop(this.scaledHeight);
                            this.scaledWidth = getShort(byteArrayInputStream);
                            setRight(this.scaledWidth);
                            this.colorspace = byteArrayInputStream.read();
                            this.bpc = 8;
                            if (byteArrayInputStream != null) {
                                byteArrayInputStream.close();
                            }
                            this.plainWidth = getWidth();
                            this.plainHeight = getHeight();
                            if (this.icc == null) {
                                return;
                            }
                            int i30 = 0;
                            int length3 = 0;
                            while (true) {
                                byte[][] bArr7 = this.icc;
                                if (i30 < bArr7.length) {
                                    if (bArr7[i30] == null) {
                                        this.icc = null;
                                        return;
                                    } else {
                                        length3 += bArr7[i30].length - 14;
                                        i30++;
                                    }
                                } else {
                                    byte[] bArr8 = new byte[length3];
                                    int length4 = 0;
                                    int i31 = 0;
                                    while (true) {
                                        byte[][] bArr9 = this.icc;
                                        if (i31 < bArr9.length) {
                                            System.arraycopy(bArr9[i31], 14, bArr8, length4, bArr9[i31].length - 14);
                                            length4 += this.icc[i31].length - 14;
                                            i31++;
                                        } else {
                                            try {
                                                break;
                                            } catch (IllegalArgumentException unused) {
                                            }
                                        }
                                    }
                                    tagICC(ICC_Profile.getInstance(bArr8, this.colorspace));
                                    this.icc = null;
                                    return;
                                }
                            }
                        } else {
                            if (iMarker == 1) {
                                throw new BadElementException(MessageLocalization.getComposedMessage("1.unsupported.jpeg.marker.2", string, String.valueOf(i5)));
                            }
                            if (iMarker != 2) {
                                Utilities.skip(byteArrayInputStream, getShort(byteArrayInputStream) - 2);
                            }
                            i3 = 0;
                        }
                    }
                }
                i2 = 0;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
    }
}
