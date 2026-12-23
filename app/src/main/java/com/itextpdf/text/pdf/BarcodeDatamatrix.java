package com.itextpdf.text.pdf;

import androidx.core.view.InputDeviceCompat;
import com.alibaba.fastjson.asm.Opcodes;
import com.itextpdf.text.BadElementException;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.DocWriter;
import com.itextpdf.text.Image;
import com.itextpdf.text.Jpeg;
import com.itextpdf.text.pdf.codec.CCITTG4Encoder;
import com.itextpdf.text.pdf.codec.TIFFConstants;
import com.itextpdf.text.pdf.codec.wmf.MetaDo;
import com.mohen.edu.main.board.AdaptiveScaleView;
import com.mohen.practice.view.AnswerRectInputView;
import com.mohen.practice.view.MyCorrectView;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.image.MemoryImageSource;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Hashtable;
import kotlin.UByte;
import org.apache.http.HttpStatus;
import org.bouncycastle.math.Primes;
import org.mozilla.geckoview.WebRequestError;
import org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.p028ts.PsExtractor;
import org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.p028ts.TsExtractor;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: loaded from: classes.dex */
public class BarcodeDatamatrix {
    public static final int DM_ASCII = 1;
    public static final int DM_AUTO = 0;
    public static final int DM_B256 = 4;
    public static final int DM_C40 = 2;
    public static final int DM_EDIFACT = 6;
    public static final int DM_ERROR_EXTENSION = 5;
    public static final int DM_ERROR_INVALID_SQUARE = 3;
    public static final int DM_ERROR_TEXT_TOO_BIG = 1;
    public static final int DM_EXTENSION = 32;
    public static final int DM_NO_ERROR = 0;
    public static final int DM_RAW = 7;
    public static final int DM_TEST = 64;
    public static final int DM_TEXT = 3;
    public static final int DM_X21 = 5;
    private static final DmParams[] dmSizes = {new DmParams(10, 10, 10, 10, 3, 3, 5), new DmParams(12, 12, 12, 12, 5, 5, 7), new DmParams(8, 18, 8, 18, 5, 5, 7), new DmParams(14, 14, 14, 14, 8, 8, 10), new DmParams(8, 32, 8, 16, 10, 10, 11), new DmParams(16, 16, 16, 16, 12, 12, 12), new DmParams(12, 26, 12, 26, 16, 16, 14), new DmParams(18, 18, 18, 18, 18, 18, 14), new DmParams(20, 20, 20, 20, 22, 22, 18), new DmParams(12, 36, 12, 18, 22, 22, 18), new DmParams(22, 22, 22, 22, 30, 30, 20), new DmParams(16, 36, 16, 18, 32, 32, 24), new DmParams(24, 24, 24, 24, 36, 36, 24), new DmParams(26, 26, 26, 26, 44, 44, 28), new DmParams(16, 48, 16, 24, 49, 49, 28), new DmParams(32, 32, 16, 16, 62, 62, 36), new DmParams(36, 36, 18, 18, 86, 86, 42), new DmParams(40, 40, 20, 20, 114, 114, 48), new DmParams(44, 44, 22, 22, 144, 144, 56), new DmParams(48, 48, 24, 24, 174, 174, 68), new DmParams(52, 52, 26, 26, 204, 102, 42), new DmParams(64, 64, 16, 16, TIFFConstants.TIFFTAG_MINSAMPLEVALUE, 140, 56), new DmParams(72, 72, 18, 18, 368, 92, 36), new DmParams(80, 80, 20, 20, 456, 114, 48), new DmParams(88, 88, 22, 22, 576, 144, 56), new DmParams(96, 96, 24, 24, 696, 174, 68), new DmParams(104, 104, 26, 26, 816, 136, 56), new DmParams(120, 120, 20, 20, 1050, 175, 68), new DmParams(Imgproc.COLOR_BGR2YUV_YV12, Imgproc.COLOR_BGR2YUV_YV12, 22, 22, 1304, Opcodes.IF_ICMPGT, 62), new DmParams(144, 144, 24, 24, 1558, 156, 62)};
    private static final String x12 = "\r*> 0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private int extOut;
    private int height;
    private byte[] image;
    private int options;
    private short[] place;
    private int width;

    /* JADX INFO: renamed from: ws */
    private int f248ws;

    private static boolean isDigit(int i) {
        return i >= 48 && i <= 57;
    }

    private void setBit(int i, int i2, int i3) {
        byte[] bArr = this.image;
        int i4 = (i2 * i3) + (i / 8);
        bArr[i4] = (byte) (((byte) (128 >> (i & 7))) | bArr[i4]);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00b1  */
    private void draw(byte[] bArr, int i, DmParams dmParams) {
        int i2;
        int i3 = ((dmParams.width + (this.f248ws * 2)) + 7) / 8;
        Arrays.fill(this.image, (byte) 0);
        int i4 = this.f248ws;
        while (true) {
            int i5 = dmParams.height;
            int i6 = this.f248ws;
            if (i4 >= i5 + i6) {
                break;
            }
            while (i6 < dmParams.width + this.f248ws) {
                setBit(i6, i4, i3);
                i6 += 2;
            }
            i4 += dmParams.heightSection;
        }
        int i7 = dmParams.heightSection - 1;
        int i8 = this.f248ws;
        while (true) {
            i7 += i8;
            int i9 = dmParams.height;
            i2 = this.f248ws;
            if (i7 >= i9 + i2) {
                break;
            }
            while (i2 < dmParams.width + this.f248ws) {
                setBit(i2, i7, i3);
                i2++;
            }
            i8 = dmParams.heightSection;
        }
        while (true) {
            int i10 = dmParams.width;
            int i11 = this.f248ws;
            if (i2 >= i10 + i11) {
                break;
            }
            while (i11 < dmParams.height + this.f248ws) {
                setBit(i2, i11, i3);
                i11++;
            }
            i2 += dmParams.widthSection;
        }
        int i12 = dmParams.widthSection - 1;
        int i13 = this.f248ws;
        while (true) {
            i12 += i13;
            int i14 = dmParams.width;
            int i15 = this.f248ws;
            if (i12 >= i14 + i15) {
                break;
            }
            for (int i16 = i15 + 1; i16 < dmParams.height + this.f248ws; i16 += 2) {
                setBit(i12, i16, i3);
            }
            i13 = dmParams.widthSection;
        }
        int i17 = 0;
        int i18 = 0;
        while (i17 < dmParams.height) {
            for (int i19 = 1; i19 < dmParams.heightSection - 1; i19++) {
                int i20 = 0;
                while (i20 < dmParams.width) {
                    int i21 = 1;
                    while (i21 < dmParams.widthSection - 1) {
                        int i22 = i18 + 1;
                        short s = this.place[i18];
                        if (s == 1) {
                            int i23 = this.f248ws;
                            setBit(i21 + i20 + i23, i19 + i17 + i23, i3);
                        } else if (s > 1) {
                            if (((128 >> (s % 8)) & bArr[(s / 8) - 1] & UByte.MAX_VALUE) != 0) {
                                int i24 = this.f248ws;
                                setBit(i21 + i20 + i24, i19 + i17 + i24, i3);
                            }
                        }
                        i21++;
                        i18 = i22;
                    }
                    i20 += dmParams.widthSection;
                }
            }
            i17 += dmParams.heightSection;
        }
    }

    private static void makePadding(byte[] bArr, int i, int i2) {
        if (i2 <= 0) {
            return;
        }
        int i3 = i + 1;
        bArr[i] = -127;
        while (true) {
            i2--;
            if (i2 <= 0) {
                return;
            }
            int i4 = i3 + 1;
            int i5 = ((i4 * Opcodes.FCMPL) % 253) + 129 + 1;
            if (i5 > 254) {
                i5 -= 254;
            }
            bArr[i3] = (byte) i5;
            i3 = i4;
        }
    }

    private static int asciiEncodation(byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4) {
        int i5 = i2 + i;
        int i6 = i4 + i3;
        int i7 = i3;
        while (i < i5) {
            if (i7 >= i6) {
                return -1;
            }
            int i8 = i + 1;
            int i9 = bArr[i] & UByte.MAX_VALUE;
            if (isDigit(i9) && i8 < i5 && isDigit(bArr[i8] & UByte.MAX_VALUE)) {
                bArr2[i7] = (byte) (((((i9 - 48) * 10) + (bArr[i8] & UByte.MAX_VALUE)) - 48) + 130);
                i7++;
                i = i8 + 1;
            } else {
                if (i9 > 127) {
                    int i10 = i7 + 1;
                    if (i10 >= i6) {
                        return -1;
                    }
                    bArr2[i7] = -21;
                    i7 = i10 + 1;
                    bArr2[i10] = (byte) ((i9 - 128) + 1);
                } else {
                    bArr2[i7] = (byte) (i9 + 1);
                    i7++;
                }
                i = i8;
            }
        }
        return i7 - i3;
    }

    private static int b256Encodation(byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4) {
        int i5;
        if (i2 == 0) {
            return 0;
        }
        if (i2 < 250 && i2 + 2 > i4) {
            return -1;
        }
        if (i2 >= 250 && i2 + 3 > i4) {
            return -1;
        }
        bArr2[i3] = -25;
        if (i2 < 250) {
            bArr2[i3 + 1] = (byte) i2;
            i5 = 2;
        } else {
            bArr2[i3 + 1] = (byte) ((i2 / AdaptiveScaleView._MIN_WIDTH) + 249);
            bArr2[i3 + 2] = (byte) (i2 % AdaptiveScaleView._MIN_WIDTH);
            i5 = 3;
        }
        System.arraycopy(bArr, i, bArr2, i5 + i3, i2);
        int i6 = i5 + i2 + i3;
        int i7 = i3 + 1;
        while (i7 < i6) {
            int i8 = i7 + 1;
            int i9 = (bArr2[i7] & 255) + ((i8 * Opcodes.FCMPL) % 255) + 1;
            if (i9 > 255) {
                i9 += InputDeviceCompat.SOURCE_ANY;
            }
            bArr2[i7] = (byte) i9;
            i7 = i8;
        }
        return i6 - i3;
    }

    private static int X12Encodation(byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4) {
        int i5 = 0;
        if (i2 == 0) {
            return 0;
        }
        byte[] bArr3 = new byte[i2];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i6 >= i2) {
                break;
            }
            int iIndexOf = x12.indexOf((char) bArr[i6 + i]);
            if (iIndexOf >= 0) {
                bArr3[i6] = (byte) iIndexOf;
                i7++;
            } else {
                bArr3[i6] = 100;
                if (i7 >= 6) {
                    i7 -= (i7 / 3) * 3;
                }
                for (int i8 = 0; i8 < i7; i8++) {
                    bArr3[(i6 - i8) - 1] = 100;
                }
                i7 = 0;
            }
            i6++;
        }
        if (i7 >= 6) {
            i7 -= (i7 / 3) * 3;
        }
        for (int i9 = 0; i9 < i7; i9++) {
            bArr3[(i6 - i9) - 1] = 100;
        }
        int i10 = 0;
        while (i5 < i2) {
            byte b = bArr3[i5];
            if (i10 >= i4) {
                break;
            }
            if (b < 40) {
                if (i5 == 0 || (i5 > 0 && bArr3[i5 - 1] > 40)) {
                    bArr2[i10 + i3] = -18;
                    i10++;
                }
                if (i10 + 2 > i4) {
                    break;
                }
                int i11 = (bArr3[i5] * 1600) + (bArr3[i5 + 1] * 40);
                i5 += 2;
                int i12 = i11 + bArr3[i5] + 1;
                int i13 = i10 + 1;
                bArr2[i10 + i3] = (byte) (i12 / 256);
                i10 = i13 + 1;
                bArr2[i13 + i3] = (byte) i12;
                i5++;
            } else {
                if (i5 > 0 && bArr3[i5 - 1] < 40) {
                    bArr2[i10 + i3] = -2;
                    i10++;
                }
                int i14 = bArr[i5 + i] & UByte.MAX_VALUE;
                if (i14 > 127) {
                    bArr2[i10 + i3] = -21;
                    i14 -= 128;
                    i10++;
                }
                if (i10 >= i4) {
                    break;
                }
                bArr2[i10 + i3] = (byte) (i14 + 1);
                i10++;
                i5++;
            }
        }
        byte b2 = i2 > 0 ? bArr3[i2 - 1] : (byte) 100;
        if (i5 != i2) {
            return -1;
        }
        if (b2 < 40 && i10 >= i4) {
            return -1;
        }
        if (b2 >= 40) {
            return i10;
        }
        int i15 = i10 + 1;
        bArr2[i3 + i10] = -2;
        return i15;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x009e  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a9 A[DONT_INVERT, PHI: r9 r13
      0x00a9: PHI (r9v18 int) = (r9v17 int), (r9v22 int) binds: [B:37:0x0099, B:40:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x00a9: PHI (r13v9 int) = (r13v5 int), (r13v11 int) binds: [B:37:0x0099, B:40:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:84:0x00b9 A[EDGE_INSN: B:84:0x00b9->B:45:0x00b9 BREAK  A[LOOP:0: B:6:0x0010->B:44:0x00b5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x00b9 A[EDGE_INSN: B:85:0x00b9->B:45:0x00b9 BREAK  A[LOOP:0: B:6:0x0010->B:44:0x00b5], SYNTHETIC] */
    private static int EdifactEncodation(byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4) {
        int i5;
        int i6;
        int i7 = 0;
        if (i2 == 0) {
            return 0;
        }
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 18;
        boolean z = true;
        while (i8 < i2) {
            int i12 = bArr[i8 + i] & 255;
            int i13 = i12 & 224;
            if ((i13 == 64 || i13 == 32) && i12 != 95) {
                if (z) {
                    int i14 = i10 + 1;
                    if (i14 > i4) {
                        break;
                    }
                    bArr2[i3 + i10] = -16;
                    z = false;
                    i10 = i14;
                }
                i9 |= (i12 & 63) << i11;
                if (i11 != 0) {
                    i11 -= 6;
                } else {
                    if (i10 + 3 > i4) {
                        break;
                    }
                    int i15 = i10 + 1;
                    bArr2[i3 + i10] = (byte) (i9 >> 16);
                    int i16 = i15 + 1;
                    bArr2[i3 + i15] = (byte) (i9 >> 8);
                    bArr2[i3 + i16] = (byte) i9;
                    i9 = 0;
                    i10 = i16 + 1;
                    i11 = 18;
                }
                i8++;
            } else if (!z) {
                i9 |= 31 << i11;
                if ((i10 + 3) - (i11 / 8) > i4) {
                    break;
                }
                int i17 = i10 + 1;
                bArr2[i3 + i10] = (byte) (i9 >> 16);
                if (i11 <= 12) {
                    bArr2[i3 + i17] = (byte) (i9 >> 8);
                    i17++;
                }
                if (i11 <= 6) {
                    bArr2[i3 + i17] = (byte) i9;
                    i17++;
                }
                i9 = 0;
                i11 = 18;
                i10 = i17;
                z = true;
                if (i12 <= 127) {
                    if (i10 >= i4) {
                        break;
                    }
                    bArr2[i3 + i10] = (byte) (i12 + 1);
                    i10++;
                    i8++;
                } else {
                    if (i10 >= i4) {
                        break;
                    }
                    bArr2[i3 + i10] = -21;
                    i12 -= 128;
                    i10++;
                    if (i10 >= i4) {
                        break;
                        break;
                    }
                    bArr2[i3 + i10] = (byte) (i12 + 1);
                    i10++;
                    i8++;
                }
            } else if (i12 <= 127) {
                if (i10 >= i4) {
                    break;
                    break;
                }
                bArr2[i3 + i10] = (byte) (i12 + 1);
                i10++;
                i8++;
            } else {
                if (i10 >= i4) {
                    break;
                    break;
                }
                bArr2[i3 + i10] = -21;
                i12 -= 128;
                i10++;
                if (i10 >= i4) {
                    break;
                    break;
                }
                bArr2[i3 + i10] = (byte) (i12 + 1);
                i10++;
                i8++;
            }
        }
        if (i8 != i2) {
            return -1;
        }
        int i18 = Integer.MAX_VALUE;
        while (true) {
            DmParams[] dmParamsArr = dmSizes;
            if (i7 >= dmParamsArr.length) {
                break;
            }
            if (dmParamsArr[i7].dataSize >= i3 + i10 + (3 - (i11 / 6))) {
                i18 = dmParamsArr[i7].dataSize;
                break;
            }
            i7++;
        }
        if ((i18 - i3) - i10 <= 2 && i11 >= 6) {
            if (i11 <= 12) {
                byte b = (byte) ((i9 >> 18) & 63);
                if ((b & DocWriter.SPACE) == 0) {
                    b = (byte) (b | 64);
                }
                bArr2[i3 + i10] = (byte) (b + 1);
                i10++;
            }
            if (i11 > 6) {
                return i10;
            }
            byte b2 = (byte) ((i9 >> 12) & 63);
            if ((b2 & DocWriter.SPACE) == 0) {
                b2 = (byte) (b2 | 64);
            }
            i6 = i10 + 1;
            bArr2[i3 + i10] = (byte) (b2 + 1);
        } else {
            if (z) {
                return i10;
            }
            int i19 = (31 << i11) | i9;
            if ((i10 + 3) - (i11 / 8) > i4) {
                return -1;
            }
            int i20 = i10 + 1;
            bArr2[i3 + i10] = (byte) (i19 >> 16);
            if (i11 <= 12) {
                bArr2[i3 + i20] = (byte) (i19 >> 8);
                i5 = i20 + 1;
            } else {
                i5 = i20;
            }
            if (i11 > 6) {
                return i5;
            }
            i6 = i5 + 1;
            bArr2[i3 + i5] = (byte) i19;
        }
        return i6;
    }

    private static int C40OrTextEncodation(byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4, boolean z) {
        String str;
        String str2;
        if (i2 == 0) {
            return 0;
        }
        if (z) {
            bArr2[i3 + 0] = -26;
        } else {
            bArr2[i3 + 0] = -17;
        }
        if (z) {
            str = " 0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";
            str2 = "`abcdefghijklmnopqrstuvwxyz{|}~\u007f";
        } else {
            str = " 0123456789abcdefghijklmnopqrstuvwxyz";
            str2 = "`ABCDEFGHIJKLMNOPQRSTUVWXYZ{|}~\u007f";
        }
        int[] iArr = new int[(i2 * 4) + 10];
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i5 < i2) {
            if (i6 % 3 == 0) {
                i7 = i5;
                i8 = i6;
            }
            int i9 = i5 + 1;
            int i10 = bArr[i5 + i] & UByte.MAX_VALUE;
            if (i10 > 127) {
                i10 -= 128;
                int i11 = i6 + 1;
                iArr[i6] = 1;
                i6 = i11 + 1;
                iArr[i11] = 30;
            }
            char c = (char) i10;
            int iIndexOf = str.indexOf(c);
            if (iIndexOf >= 0) {
                iArr[i6] = iIndexOf + 3;
                i6++;
            } else if (i10 < 32) {
                int i12 = i6 + 1;
                iArr[i6] = 0;
                i6 = i12 + 1;
                iArr[i12] = i10;
            } else {
                int iIndexOf2 = "!\"#$%&'()*+,-./:;<=>?@[\\]^_".indexOf(c);
                if (iIndexOf2 >= 0) {
                    int i13 = i6 + 1;
                    iArr[i6] = 1;
                    i6 = i13 + 1;
                    iArr[i13] = iIndexOf2;
                } else {
                    int iIndexOf3 = str2.indexOf(c);
                    if (iIndexOf3 >= 0) {
                        int i14 = i6 + 1;
                        iArr[i6] = 2;
                        i6 = i14 + 1;
                        iArr[i14] = iIndexOf3;
                    }
                }
            }
            i5 = i9;
        }
        if (i6 % 3 != 0) {
            i5 = i7;
            i6 = i8;
        }
        if ((i6 / 3) * 2 > i4 - 2) {
            return -1;
        }
        int i15 = 1;
        for (int i16 = 0; i16 < i6; i16 += 3) {
            int i17 = (iArr[i16] * 1600) + (iArr[i16 + 1] * 40) + iArr[i16 + 2] + 1;
            int i18 = i15 + 1;
            bArr2[i3 + i15] = (byte) (i17 / 256);
            i15 = i18 + 1;
            bArr2[i3 + i18] = (byte) i17;
        }
        int i19 = i15 + 1;
        bArr2[i15] = -2;
        int iAsciiEncodation = asciiEncodation(bArr, i5, i2 - i5, bArr2, i19, i4 - i19);
        return iAsciiEncodation < 0 ? iAsciiEncodation : i19 + iAsciiEncodation;
    }

    private static int getEncodation(byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4, int i5, boolean z) {
        int[] iArr = new int[6];
        if (i4 < 0) {
            return -1;
        }
        int i6 = i5 & 7;
        if (i6 == 0) {
            iArr[0] = asciiEncodation(bArr, i, i2, bArr2, i3, i4);
            if (z && iArr[0] >= 0) {
                return iArr[0];
            }
            iArr[1] = C40OrTextEncodation(bArr, i, i2, bArr2, i3, i4, false);
            if (z && iArr[1] >= 0) {
                return iArr[1];
            }
            iArr[2] = C40OrTextEncodation(bArr, i, i2, bArr2, i3, i4, true);
            if (z && iArr[2] >= 0) {
                return iArr[2];
            }
            iArr[3] = b256Encodation(bArr, i, i2, bArr2, i3, i4);
            if (z && iArr[3] >= 0) {
                return iArr[3];
            }
            iArr[4] = X12Encodation(bArr, i, i2, bArr2, i3, i4);
            if (z && iArr[4] >= 0) {
                return iArr[4];
            }
            iArr[5] = EdifactEncodation(bArr, i, i2, bArr2, i3, i4);
            if (z && iArr[5] >= 0) {
                return iArr[5];
            }
            if (iArr[0] < 0 && iArr[1] < 0 && iArr[2] < 0 && iArr[3] < 0 && iArr[4] < 0 && iArr[5] < 0) {
                return -1;
            }
            int i7 = 99999;
            int i8 = 0;
            for (int i9 = 0; i9 < 6; i9++) {
                if (iArr[i9] >= 0 && iArr[i9] < i7) {
                    i7 = iArr[i9];
                    i8 = i9;
                }
            }
            if (i8 == 0) {
                return asciiEncodation(bArr, i, i2, bArr2, i3, i4);
            }
            if (i8 == 1) {
                return C40OrTextEncodation(bArr, i, i2, bArr2, i3, i4, false);
            }
            if (i8 == 2) {
                return C40OrTextEncodation(bArr, i, i2, bArr2, i3, i4, true);
            }
            if (i8 == 3) {
                return b256Encodation(bArr, i, i2, bArr2, i3, i4);
            }
            return i8 == 4 ? X12Encodation(bArr, i, i2, bArr2, i3, i4) : i7;
        }
        switch (i6) {
            case 1:
                return asciiEncodation(bArr, i, i2, bArr2, i3, i4);
            case 2:
                return C40OrTextEncodation(bArr, i, i2, bArr2, i3, i4, true);
            case 3:
                return C40OrTextEncodation(bArr, i, i2, bArr2, i3, i4, false);
            case 4:
                return b256Encodation(bArr, i, i2, bArr2, i3, i4);
            case 5:
                return X12Encodation(bArr, i, i2, bArr2, i3, i4);
            case 6:
                return EdifactEncodation(bArr, i, i2, bArr2, i3, i4);
            case 7:
                if (i2 > i4) {
                    return -1;
                }
                System.arraycopy(bArr, i, bArr2, i3, i2);
                return i2;
            default:
                return -1;
        }
    }

    private static int getNumber(byte[] bArr, int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            int i5 = i + 1;
            int i6 = bArr[i] & UByte.MAX_VALUE;
            if (i6 < 48 || i6 > 57) {
                return -1;
            }
            i4 = ((i4 * 10) + i6) - 48;
            i3++;
            i = i5;
        }
        return i4;
    }

    private int processExtensions(byte[] bArr, int i, int i2, byte[] bArr2) {
        int i3;
        int number;
        int number2;
        int i4 = 0;
        if ((this.options & 32) == 0) {
            return 0;
        }
        int i5 = 0;
        int i6 = 0;
        while (i4 < i2 && i5 <= 20) {
            int i7 = i4 + 1;
            int i8 = bArr[i4 + i] & UByte.MAX_VALUE;
            i5++;
            if (i8 == 46) {
                this.extOut = i7;
                return i6;
            }
            if (i8 != 109) {
                if (i8 != 112) {
                    if (i8 == 115) {
                        if (i5 == 1 && i7 + 9 <= i2 && (number = getNumber(bArr, i + i7, 2)) > 0 && number <= 16) {
                            int i9 = i7 + 2;
                            int number3 = getNumber(bArr, i + i9, 2);
                            if (number3 > 1 && number3 <= 16) {
                                int i10 = i9 + 2;
                                int number4 = getNumber(bArr, i + i10, 5);
                                if (number4 >= 0 && number < 64516) {
                                    i7 = i10 + 5;
                                    int i11 = i6 + 1;
                                    bArr2[i6] = -23;
                                    int i12 = i11 + 1;
                                    bArr2[i11] = (byte) (((number - 1) << 4) | (17 - number3));
                                    int i13 = i12 + 1;
                                    bArr2[i12] = (byte) ((number4 / 254) + 1);
                                    i6 = i13 + 1;
                                    bArr2[i13] = (byte) ((number4 % 254) + 1);
                                }
                            }
                        }
                        return -1;
                    }
                    if (i8 == 101) {
                        i4 = i7 + 6;
                        if (i4 > i2 || (number2 = getNumber(bArr, i7 + i, 6)) < 0) {
                            return -1;
                        }
                        int i14 = i6 + 1;
                        bArr2[i6] = -15;
                        if (number2 < 127) {
                            i6 = i14 + 1;
                            bArr2[i14] = (byte) (number2 + 1);
                        } else if (number2 < 16383) {
                            int i15 = i14 + 1;
                            int i16 = number2 - 127;
                            bArr2[i14] = (byte) ((i16 / 254) + 128);
                            bArr2[i15] = (byte) ((i16 % 254) + 1);
                            i6 = i15 + 1;
                        } else {
                            int i17 = i14 + 1;
                            int i18 = number2 - 16383;
                            bArr2[i14] = (byte) ((i18 / 64516) + 192);
                            int i19 = i17 + 1;
                            bArr2[i17] = (byte) (((i18 / 254) % 254) + 1);
                            i6 = i19 + 1;
                            bArr2[i19] = (byte) ((i18 % 254) + 1);
                        }
                    } else if (i8 == 102) {
                        if (i5 != 1 && (i5 != 2 || (bArr[i] != 115 && bArr[i] != 109))) {
                            return -1;
                        }
                        i3 = i6 + 1;
                        bArr2[i6] = -24;
                    }
                    i4 = i7;
                } else {
                    if (i5 != 1) {
                        return -1;
                    }
                    i3 = i6 + 1;
                    bArr2[i6] = -22;
                }
                i6 = i3;
                i4 = i7;
            } else {
                if (i5 != 1 || (i4 = i7 + 1) > i2) {
                    return -1;
                }
                int i20 = bArr[i7 + i] & UByte.MAX_VALUE;
                if (i20 != 53 && i20 != 53) {
                    return -1;
                }
                int i21 = i6 + 1;
                bArr2[i6] = -22;
                i6 = i21 + 1;
                bArr2[i21] = (byte) (i20 == 53 ? 236 : Jpeg.M_APPD);
            }
        }
        return -1;
    }

    public int generate(String str) throws UnsupportedEncodingException {
        byte[] bytes = str.getBytes("iso-8859-1");
        return generate(bytes, 0, bytes.length);
    }

    public int generate(byte[] bArr, int i, int i2) {
        int i3;
        DmParams[] dmParamsArr;
        DmParams dmParams;
        DmParams[] dmParamsArr2;
        byte[] bArr2 = new byte[2500];
        this.extOut = 0;
        int iProcessExtensions = processExtensions(bArr, i, i2, bArr2);
        if (iProcessExtensions < 0) {
            return 5;
        }
        if (this.height == 0 || this.width == 0) {
            DmParams[] dmParamsArr3 = dmSizes;
            DmParams dmParams2 = dmParamsArr3[dmParamsArr3.length - 1];
            int i4 = this.extOut;
            int encodation = getEncodation(bArr, i + i4, i2 - i4, bArr2, iProcessExtensions, dmParams2.dataSize - iProcessExtensions, this.options, false);
            if (encodation < 0) {
                return 1;
            }
            i3 = encodation + iProcessExtensions;
            int i5 = 0;
            while (true) {
                dmParamsArr = dmSizes;
                if (i5 >= dmParamsArr.length || dmParamsArr[i5].dataSize >= i3) {
                    break;
                }
                i5++;
            }
            dmParams = dmParamsArr[i5];
            this.height = dmParams.height;
            this.width = dmParams.width;
        } else {
            int i6 = 0;
            while (true) {
                dmParamsArr2 = dmSizes;
                if (i6 >= dmParamsArr2.length || (this.height == dmParamsArr2[i6].height && this.width == dmParamsArr2[i6].width)) {
                    break;
                }
                i6++;
            }
            if (i6 == dmParamsArr2.length) {
                return 3;
            }
            dmParams = dmParamsArr2[i6];
            int i7 = this.extOut;
            int encodation2 = getEncodation(bArr, i + i7, i2 - i7, bArr2, iProcessExtensions, dmParams.dataSize - iProcessExtensions, this.options, true);
            if (encodation2 < 0) {
                return 1;
            }
            i3 = encodation2 + iProcessExtensions;
        }
        if ((this.options & 64) != 0) {
            return 0;
        }
        this.image = new byte[(((dmParams.width + (this.f248ws * 2)) + 7) / 8) * (dmParams.height + (this.f248ws * 2))];
        makePadding(bArr2, i3, dmParams.dataSize - i3);
        this.place = Placement.doPlacement(dmParams.height - ((dmParams.height / dmParams.heightSection) * 2), dmParams.width - ((dmParams.width / dmParams.widthSection) * 2));
        int i8 = dmParams.dataSize + (((dmParams.dataSize + 2) / dmParams.dataBlock) * dmParams.errorBlock);
        ReedSolomon.generateECC(bArr2, dmParams.dataSize, dmParams.dataBlock, dmParams.errorBlock);
        draw(bArr2, i8, dmParams);
        return 0;
    }

    public Image createImage() throws BadElementException {
        byte[] bArr = this.image;
        if (bArr == null) {
            return null;
        }
        int i = this.width;
        int i2 = this.f248ws;
        byte[] bArrCompress = CCITTG4Encoder.compress(bArr, i + (i2 * 2), this.height + (i2 * 2));
        int i3 = this.width;
        int i4 = this.f248ws;
        return Image.getInstance(i3 + (i4 * 2), this.height + (i4 * 2), false, 256, 0, bArrCompress, null);
    }

    private static class DmParams {
        int dataBlock;
        int dataSize;
        int errorBlock;
        int height;
        int heightSection;
        int width;
        int widthSection;

        DmParams(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
            this.height = i;
            this.width = i2;
            this.heightSection = i3;
            this.widthSection = i4;
            this.dataSize = i5;
            this.dataBlock = i6;
            this.errorBlock = i7;
        }
    }

    public byte[] getImage() {
        return this.image;
    }

    public int getHeight() {
        return this.height;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public int getWidth() {
        return this.width;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public int getWs() {
        return this.f248ws;
    }

    public void setWs(int i) {
        this.f248ws = i;
    }

    public int getOptions() {
        return this.options;
    }

    public void setOptions(int i) {
        this.options = i;
    }

    static class Placement {
        private static final Hashtable<Integer, short[]> cache = new Hashtable<>();
        private short[] array;
        private int ncol;
        private int nrow;

        private Placement() {
        }

        static short[] doPlacement(int i, int i2) {
            Integer numValueOf = Integer.valueOf((i * 1000) + i2);
            Hashtable<Integer, short[]> hashtable = cache;
            short[] sArr = hashtable.get(numValueOf);
            if (sArr != null) {
                return sArr;
            }
            Placement placement = new Placement();
            placement.nrow = i;
            placement.ncol = i2;
            placement.array = new short[i * i2];
            placement.ecc200();
            hashtable.put(numValueOf, placement.array);
            return placement.array;
        }

        private void module(int i, int i2, int i3, int i4) {
            if (i < 0) {
                int i5 = this.nrow;
                i += i5;
                i2 += 4 - ((i5 + 4) % 8);
            }
            if (i2 < 0) {
                int i6 = this.ncol;
                i2 += i6;
                i += 4 - ((i6 + 4) % 8);
            }
            this.array[(i * this.ncol) + i2] = (short) ((i3 * 8) + i4);
        }

        private void utah(int i, int i2, int i3) {
            int i4 = i - 2;
            int i5 = i2 - 2;
            module(i4, i5, i3, 0);
            int i6 = i2 - 1;
            module(i4, i6, i3, 1);
            int i7 = i - 1;
            module(i7, i5, i3, 2);
            module(i7, i6, i3, 3);
            module(i7, i2, i3, 4);
            module(i, i5, i3, 5);
            module(i, i6, i3, 6);
            module(i, i2, i3, 7);
        }

        private void corner1(int i) {
            module(this.nrow - 1, 0, i, 0);
            module(this.nrow - 1, 1, i, 1);
            module(this.nrow - 1, 2, i, 2);
            module(0, this.ncol - 2, i, 3);
            module(0, this.ncol - 1, i, 4);
            module(1, this.ncol - 1, i, 5);
            module(2, this.ncol - 1, i, 6);
            module(3, this.ncol - 1, i, 7);
        }

        private void corner2(int i) {
            module(this.nrow - 3, 0, i, 0);
            module(this.nrow - 2, 0, i, 1);
            module(this.nrow - 1, 0, i, 2);
            module(0, this.ncol - 4, i, 3);
            module(0, this.ncol - 3, i, 4);
            module(0, this.ncol - 2, i, 5);
            module(0, this.ncol - 1, i, 6);
            module(1, this.ncol - 1, i, 7);
        }

        private void corner3(int i) {
            module(this.nrow - 3, 0, i, 0);
            module(this.nrow - 2, 0, i, 1);
            module(this.nrow - 1, 0, i, 2);
            module(0, this.ncol - 2, i, 3);
            module(0, this.ncol - 1, i, 4);
            module(1, this.ncol - 1, i, 5);
            module(2, this.ncol - 1, i, 6);
            module(3, this.ncol - 1, i, 7);
        }

        private void corner4(int i) {
            module(this.nrow - 1, 0, i, 0);
            module(this.nrow - 1, this.ncol - 1, i, 1);
            module(0, this.ncol - 3, i, 2);
            module(0, this.ncol - 2, i, 3);
            module(0, this.ncol - 1, i, 4);
            module(1, this.ncol - 3, i, 5);
            module(1, this.ncol - 2, i, 6);
            module(1, this.ncol - 1, i, 7);
        }

        private void ecc200() {
            int i;
            int i2;
            int i3 = 0;
            Arrays.fill(this.array, (short) 0);
            int i4 = 4;
            int i5 = 1;
            while (true) {
                if (i4 == this.nrow && i3 == 0) {
                    corner1(i5);
                    i5++;
                }
                if (i4 == this.nrow - 2 && i3 == 0 && this.ncol % 4 != 0) {
                    corner2(i5);
                    i5++;
                }
                if (i4 == this.nrow - 2 && i3 == 0 && this.ncol % 8 == 4) {
                    corner3(i5);
                    i5++;
                }
                if (i4 == this.nrow + 4 && i3 == 2 && this.ncol % 8 == 0) {
                    corner4(i5);
                    i5++;
                }
                do {
                    if (i4 < this.nrow && i3 >= 0 && this.array[(this.ncol * i4) + i3] == 0) {
                        utah(i4, i3, i5);
                        i5++;
                    }
                    i4 -= 2;
                    i3 += 2;
                    if (i4 < 0) {
                        break;
                    }
                } while (i3 < this.ncol);
                int i6 = i4 + 1;
                int i7 = i3 + 3;
                do {
                    if (i6 >= 0) {
                        int i8 = this.ncol;
                        if (i7 < i8 && this.array[(i8 * i6) + i7] == 0) {
                            utah(i6, i7, i5);
                            i5++;
                        }
                    }
                    i6 += 2;
                    i7 -= 2;
                    i = this.nrow;
                    if (i6 >= i) {
                        break;
                    }
                } while (i7 >= 0);
                i4 = i6 + 3;
                i3 = i7 + 1;
                if (i4 >= i && i3 >= (i2 = this.ncol)) {
                    break;
                }
            }
            short[] sArr = this.array;
            if (sArr[(i * i2) - 1] == 0) {
                sArr[((i * i2) - i2) - 2] = 1;
                sArr[(i * i2) - 1] = 1;
            }
        }
    }

    static class ReedSolomon {
        private static final int[] log = {0, 255, 1, PsExtractor.VIDEO_STREAM_MASK, 2, 225, 241, 53, 3, 38, Jpeg.M_APP2, Imgproc.COLOR_RGBA2YUV_YV12, 242, 43, 54, MyCorrectView.PAPER_WIDTH, 4, 195, 39, 114, 227, 106, 134, 28, 243, 140, 44, 23, 55, 118, Primes.SMALL_FACTOR_LIMIT, 234, 5, 219, 196, 96, 40, 222, 115, 103, 228, 78, 107, 125, 135, 8, 29, Opcodes.IF_ICMPGE, 244, 186, 141, 180, 45, 99, 24, 49, 56, 13, 119, Opcodes.IFEQ, 212, Opcodes.IFNONNULL, 235, 91, 6, 76, 220, 217, 197, 11, 97, Opcodes.INVOKESTATIC, 41, 36, 223, 253, 116, 138, 104, Opcodes.INSTANCEOF, 229, 86, 79, 171, 108, Opcodes.IF_ACMPEQ, 126, 145, 136, 34, 9, 74, 30, 32, Opcodes.IF_ICMPGT, 84, 245, 173, Opcodes.NEW, 204, 142, 81, Opcodes.PUTFIELD, 190, 46, 88, 100, Opcodes.IF_ICMPEQ, 25, 231, 50, HttpStatus.SC_MULTI_STATUS, 57, WebRequestError.ERROR_NET_RESET, 14, 67, 120, 128, Opcodes.IFNE, 248, 213, Opcodes.GOTO, 200, 63, 236, 110, 92, Opcodes.ARETURN, 7, Opcodes.IF_ICMPLT, 77, 124, 221, 102, 218, 95, Opcodes.IFNULL, 90, 12, 152, 98, 48, Opcodes.INVOKEINTERFACE, 179, 42, 209, 37, Imgproc.COLOR_BGR2YUV_YV12, 224, 52, 254, 239, 117, 233, Imgproc.COLOR_COLORCVT_MAX, 22, 105, 27, 194, 113, 230, HttpStatus.SC_PARTIAL_CONTENT, 87, Opcodes.IFLE, 80, 189, TsExtractor.TS_STREAM_TYPE_AC4, 203, 109, 175, Opcodes.IF_ACMPNE, 62, 127, MetaDo.META_CREATEPALETTE, 146, 66, 137, 192, 35, 252, 10, Opcodes.INVOKESPECIAL, 75, 216, 31, 83, 33, 73, 164, 144, 85, 170, 246, 65, 174, 61, 188, 202, HttpStatus.SC_RESET_CONTENT, AnswerRectInputView._TITLE_HEIGHT_M5, 143, Opcodes.RET, 82, 72, Opcodes.INVOKEVIRTUAL, 215, 191, 251, 47, Opcodes.GETSTATIC, 89, Opcodes.DCMPL, 101, 94, Opcodes.IF_ICMPNE, 123, 26, 112, 232, 21, 51, Jpeg.M_APPE, 208, 131, 58, 69, Opcodes.LCMP, 18, 15, 16, 68, 17, Imgproc.COLOR_YUV2RGBA_YVYU, Opcodes.FCMPL, 129, 19, 155, 59, 249, 70, 214, AdaptiveScaleView._MIN_WIDTH, 168, 71, 201, 156, 64, 60, Jpeg.M_APPD, 130, 111, 20, 93, Imgproc.COLOR_YUV2BGRA_YVYU, Opcodes.RETURN, 150};
        private static final int[] alog = {1, 2, 4, 8, 16, 32, 64, 128, 45, 90, 180, 69, 138, 57, 114, 228, 229, 231, 227, 235, 251, 219, 155, 27, 54, 108, 216, AnswerRectInputView._TITLE_HEIGHT_M5, 23, 46, 92, Opcodes.INVOKESTATIC, 93, 186, 89, Opcodes.GETSTATIC, 73, 146, 9, 18, 36, 72, 144, 13, 26, 52, 104, 208, 141, 55, 110, 220, Opcodes.FCMPL, 7, 14, 28, 56, 112, 224, Jpeg.M_APPD, MetaDo.META_CREATEPALETTE, 195, 171, 123, 246, Opcodes.INSTANCEOF, 175, 115, 230, 225, 239, 243, 203, Opcodes.NEW, 91, Opcodes.INVOKEVIRTUAL, 65, 130, 41, 82, 164, 101, 202, Opcodes.INVOKEINTERFACE, 95, 190, 81, Opcodes.IF_ICMPGE, 105, MyCorrectView.PAPER_WIDTH, 137, 63, 126, 252, 213, 135, 35, 70, 140, 53, 106, 212, Imgproc.COLOR_RGBA2YUV_YV12, 39, 78, 156, 21, 42, 84, 168, 125, AdaptiveScaleView._MIN_WIDTH, 217, Opcodes.IF_ICMPEQ, 19, 38, 76, 152, 29, 58, 116, 232, 253, 215, 131, 43, 86, TsExtractor.TS_STREAM_TYPE_AC4, 117, 234, 249, 223, WebRequestError.ERROR_NET_RESET, 11, 22, 44, 88, Opcodes.ARETURN, 77, Opcodes.IFNE, 25, 50, 100, 200, 189, 87, 174, 113, Jpeg.M_APP2, 233, 255, Primes.SMALL_FACTOR_LIMIT, Imgproc.COLOR_COLORCVT_MAX, 59, 118, 236, 245, Opcodes.IFNONNULL, Opcodes.IF_ICMPGT, 107, 214, 129, 47, 94, 188, 85, 170, Imgproc.COLOR_YUV2RGBA_YVYU, 242, 201, 191, 83, Opcodes.IF_ACMPNE, 97, 194, Opcodes.RET, 127, 254, 209, 143, 51, 102, 204, Opcodes.PUTFIELD, 71, 142, 49, 98, 196, Opcodes.IF_ACMPEQ, 103, HttpStatus.SC_PARTIAL_CONTENT, Opcodes.RETURN, 79, Opcodes.IFLE, 17, 34, 68, 136, 61, Imgproc.COLOR_YUV2BGRA_YVYU, 244, 197, Opcodes.GOTO, 99, Opcodes.IFNULL, Opcodes.IF_ICMPLT, 111, 222, 145, 15, 30, 60, 120, PsExtractor.VIDEO_STREAM_MASK, HttpStatus.SC_RESET_CONTENT, Opcodes.INVOKESPECIAL, 67, 134, 33, 66, Imgproc.COLOR_BGR2YUV_YV12, 37, 74, Opcodes.LCMP, 5, 10, 20, 40, 80, Opcodes.IF_ICMPNE, 109, 218, Opcodes.IFEQ, 31, 62, 124, 248, 221, Opcodes.DCMPL, 3, 6, 12, 24, 48, 96, 192, 173, 119, Jpeg.M_APPE, 241, HttpStatus.SC_MULTI_STATUS, 179, 75, 150, 1};
        private static final int[] poly5 = {228, 48, 15, 111, 62};
        private static final int[] poly7 = {23, 68, 144, 134, PsExtractor.VIDEO_STREAM_MASK, 92, 254};
        private static final int[] poly10 = {28, 24, Opcodes.INVOKEINTERFACE, Opcodes.IF_ACMPNE, 223, 248, 116, 255, 110, 61};
        private static final int[] poly11 = {175, 138, HttpStatus.SC_RESET_CONTENT, 12, 194, 168, 39, 245, 60, 97, 120};
        private static final int[] poly12 = {41, Opcodes.IFEQ, Opcodes.IFLE, 91, 61, 42, 142, 213, 97, Opcodes.GETSTATIC, 100, 242};
        private static final int[] poly14 = {156, 97, 192, 252, 95, 9, AnswerRectInputView._TITLE_HEIGHT_M5, 119, 138, 45, 18, 186, 83, Opcodes.INVOKEINTERFACE};
        private static final int[] poly18 = {83, 195, 100, 39, 188, 75, 66, 61, 241, 213, 109, 129, 94, 254, 225, 48, 90, 188};
        private static final int[] poly20 = {15, 195, 244, 9, 233, 71, 168, 2, 188, Opcodes.IF_ICMPNE, Opcodes.IFEQ, 145, 253, 79, 108, 82, 27, 174, 186, TsExtractor.TS_STREAM_TYPE_AC4};
        private static final int[] poly24 = {52, 190, 88, HttpStatus.SC_RESET_CONTENT, 109, 39, Opcodes.ARETURN, 21, 155, 197, 251, 223, 155, 21, 5, TsExtractor.TS_STREAM_TYPE_AC4, 254, 124, 12, Opcodes.PUTFIELD, Opcodes.INVOKESTATIC, 96, 50, Opcodes.INSTANCEOF};
        private static final int[] poly28 = {Primes.SMALL_FACTOR_LIMIT, 231, 43, 97, 71, 96, 103, 174, 37, Opcodes.DCMPL, 170, 53, 75, 34, 249, Imgproc.COLOR_YUV2RGBA_YVYU, 17, 138, 110, 213, 141, 136, 120, Opcodes.DCMPL, 233, 168, 93, 255};
        private static final int[] poly36 = {245, 127, 242, 218, 130, AdaptiveScaleView._MIN_WIDTH, Opcodes.IF_ICMPGE, Opcodes.PUTFIELD, 102, 120, 84, 179, 220, 251, 80, Opcodes.INVOKEVIRTUAL, 229, 18, 2, 4, 68, 33, 101, 137, 95, 119, 115, 44, 175, Opcodes.INVOKESTATIC, 59, 25, 225, 98, 81, 112};
        private static final int[] poly42 = {77, Opcodes.INSTANCEOF, 137, 31, 19, 38, 22, Opcodes.IFEQ, MetaDo.META_CREATEPALETTE, 105, Imgproc.COLOR_YUV2BGRA_YVYU, 2, 245, Imgproc.COLOR_RGBA2YUV_YV12, 242, 8, 175, 95, 100, 9, Opcodes.GOTO, 105, 214, 111, 57, Imgproc.COLOR_YUV2RGBA_YVYU, 21, 1, 253, 57, 54, 101, 248, 202, 69, 50, 150, Opcodes.RETURN, Jpeg.M_APP2, 5, 9, 5};
        private static final int[] poly48 = {245, Imgproc.COLOR_BGR2YUV_YV12, TsExtractor.TS_STREAM_TYPE_AC4, 223, 96, 32, 117, 22, Jpeg.M_APPE, Imgproc.COLOR_RGBA2YUV_YV12, Jpeg.M_APPE, 231, HttpStatus.SC_RESET_CONTENT, 188, Jpeg.M_APPD, 87, 191, 106, 16, WebRequestError.ERROR_NET_RESET, 118, 23, 37, 90, 170, HttpStatus.SC_RESET_CONTENT, 131, 88, 120, 100, 66, 138, 186, PsExtractor.VIDEO_STREAM_MASK, 82, 44, Opcodes.ARETURN, 87, Opcodes.NEW, WebRequestError.ERROR_NET_RESET, Opcodes.IF_ICMPNE, 175, 69, 213, 92, 253, 225, 19};
        private static final int[] poly56 = {175, 9, 223, Jpeg.M_APPE, 12, 17, 220, 208, 100, 29, 175, 170, 230, 192, 215, 235, 150, Opcodes.IF_ICMPEQ, 36, 223, 38, 200, Imgproc.COLOR_BGR2YUV_YV12, 54, 228, 146, 218, 234, 117, 203, 29, 232, 144, Jpeg.M_APPE, 22, 150, 201, 117, 62, HttpStatus.SC_MULTI_STATUS, 164, 13, 137, 245, 127, 67, MetaDo.META_CREATEPALETTE, 28, 155, 43, 203, 107, 233, 53, 143, 46};
        private static final int[] poly62 = {242, 93, Opcodes.RET, 50, 144, MyCorrectView.PAPER_WIDTH, 39, 118, 202, 188, 201, 189, 143, 108, 196, 37, Opcodes.INVOKEINTERFACE, 112, 134, 230, 245, 63, 197, 190, AdaptiveScaleView._MIN_WIDTH, 106, Opcodes.INVOKEINTERFACE, 221, 175, 64, 114, 71, Opcodes.IF_ICMPLT, 44, WebRequestError.ERROR_NET_RESET, 6, 27, 218, 51, 63, 87, 10, 40, 130, 188, 17, Opcodes.IF_ICMPGT, 31, Opcodes.ARETURN, 170, 4, 107, 232, 7, 94, Opcodes.IF_ACMPNE, 224, 124, 86, 47, 11, 204};
        private static final int[] poly68 = {220, 228, 173, 89, 251, Opcodes.FCMPL, Opcodes.IF_ICMPEQ, 56, 89, 33, WebRequestError.ERROR_NET_RESET, 244, Opcodes.IFNE, 36, 73, 127, 213, 136, 248, 180, 234, 197, Opcodes.IFLE, Opcodes.RETURN, 68, Imgproc.COLOR_YUV2BGRA_YVYU, 93, 213, 15, Opcodes.IF_ICMPNE, 227, 236, 66, Imgproc.COLOR_COLORCVT_MAX, Opcodes.IFEQ, Opcodes.INVOKEINTERFACE, 202, Opcodes.GOTO, 179, 25, 220, 232, 96, MyCorrectView.PAPER_WIDTH, 231, 136, 223, 239, Opcodes.PUTFIELD, 241, 59, 52, TsExtractor.TS_STREAM_TYPE_AC4, 25, 49, 232, Primes.SMALL_FACTOR_LIMIT, 189, 64, 54, 108, Opcodes.IFEQ, Imgproc.COLOR_BGR2YUV_YV12, 63, 96, 103, 82, 186};

        ReedSolomon() {
        }

        private static int[] getPoly(int i) {
            switch (i) {
                case 5:
                    return poly5;
                case 7:
                    return poly7;
                case 10:
                    return poly10;
                case 11:
                    return poly11;
                case 12:
                    return poly12;
                case 14:
                    return poly14;
                case 18:
                    return poly18;
                case 20:
                    return poly20;
                case 24:
                    return poly24;
                case 28:
                    return poly28;
                case 36:
                    return poly36;
                case 42:
                    return poly42;
                case 48:
                    return poly48;
                case 56:
                    return poly56;
                case 62:
                    return poly62;
                case 68:
                    return poly68;
                default:
                    return null;
            }
        }

        private static void reedSolomonBlock(byte[] bArr, int i, byte[] bArr2, int i2, int[] iArr) {
            byte b;
            for (int i3 = 0; i3 <= i2; i3++) {
                bArr2[i3] = 0;
            }
            for (int i4 = 0; i4 < i; i4++) {
                int i5 = (bArr2[0] ^ bArr[i4]) & 255;
                int i6 = 0;
                while (i6 < i2) {
                    int i7 = i6 + 1;
                    byte b2 = bArr2[i7];
                    if (i5 == 0) {
                        b = 0;
                    } else {
                        int[] iArr2 = alog;
                        int[] iArr3 = log;
                        b = (byte) iArr2[(iArr3[i5] + iArr3[iArr[(i2 - i6) - 1]]) % 255];
                    }
                    bArr2[i6] = (byte) (b2 ^ b);
                    i6 = i7;
                }
            }
        }

        static void generateECC(byte[] bArr, int i, int i2, int i3) {
            int i4 = (i + 2) / i2;
            byte[] bArr2 = new byte[256];
            byte[] bArr3 = new byte[256];
            int[] poly = getPoly(i3);
            for (int i5 = 0; i5 < i4; i5++) {
                int i6 = 0;
                int i7 = i5;
                while (i7 < i) {
                    bArr2[i6] = bArr[i7];
                    i7 += i4;
                    i6++;
                }
                reedSolomonBlock(bArr2, i6, bArr3, i3, poly);
                int i8 = 0;
                int i9 = i5;
                while (i9 < i3 * i4) {
                    bArr[i + i9] = bArr3[i8];
                    i9 += i4;
                    i8++;
                }
            }
        }
    }

    public void placeBarcode(PdfContentByte pdfContentByte, BaseColor baseColor, float f, float f2) {
        int i = this.width;
        int i2 = this.f248ws;
        int i3 = i + (i2 * 2);
        int i4 = this.height + (i2 * 2);
        int i5 = (i3 + 7) / 8;
        pdfContentByte.setColorFill(baseColor);
        for (int i6 = 0; i6 < i4; i6++) {
            int i7 = i6 * i5;
            for (int i8 = 0; i8 < i3; i8++) {
                if ((((this.image[(i8 / 8) + i7] & UByte.MAX_VALUE) << (i8 % 8)) & 128) != 0) {
                    pdfContentByte.rectangle(i8 * f2, ((i4 - i6) - 1) * f, f2, f);
                }
            }
        }
        pdfContentByte.fill();
    }

    public java.awt.Image createAwtImage(Color color, Color color2) {
        if (this.image == null) {
            return null;
        }
        int rgb = color.getRGB();
        int rgb2 = color2.getRGB();
        Canvas canvas = new Canvas();
        int i = this.width;
        int i2 = this.f248ws;
        int i3 = i + (i2 * 2);
        int i4 = this.height + (i2 * 2);
        int[] iArr = new int[i3 * i4];
        int i5 = (i3 + 7) / 8;
        int i6 = 0;
        for (int i7 = 0; i7 < i4; i7++) {
            int i8 = i7 * i5;
            int i9 = 0;
            while (i9 < i3) {
                int i10 = i6 + 1;
                iArr[i6] = (((this.image[(i9 / 8) + i8] & UByte.MAX_VALUE) << (i9 % 8)) & 128) == 0 ? rgb2 : rgb;
                i9++;
                i6 = i10;
            }
        }
        return canvas.createImage(new MemoryImageSource(i3, i4, iArr, 0, i3));
    }
}
