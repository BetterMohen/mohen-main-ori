package com.itextpdf.text.pdf.codec;

import com.itextpdf.text.DocWriter;
import com.itextpdf.text.error_messages.MessageLocalization;
import com.itextpdf.text.exceptions.InvalidImageException;
import com.itextpdf.text.pdf.BidiOrder;
import com.itextpdf.text.pdf.ByteBuffer;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import okio.Utf8;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.mozilla.thirdparty.com.google.android.exoplayer2.extractor.p028ts.PsExtractor;

/* JADX INFO: loaded from: classes.dex */
public class TIFFFaxDecoder {
    private int[] currChangingElems;
    private byte[] data;
    private long fillOrder;

    /* JADX INFO: renamed from: h */
    private int f459h;
    private int oneD;
    private int[] prevChangingElems;
    private boolean recoverFromImageError;

    /* JADX INFO: renamed from: w */
    private int f460w;
    static int[] table1 = {0, 1, 3, 7, 15, 31, 63, 127, 255};
    static int[] table2 = {0, 128, 192, 224, PsExtractor.VIDEO_STREAM_MASK, 248, 252, 254, 255};
    static byte[] flipTable = {0, ByteCompanionObject.MIN_VALUE, 64, -64, DocWriter.SPACE, -96, 96, -32, 16, -112, 80, -48, ByteBuffer.ZERO, -80, 112, -16, 8, -120, 72, -56, 40, -88, 104, -24, 24, -104, 88, -40, 56, -72, 120, -8, 4, -124, 68, -60, 36, -92, 100, -28, 20, -108, 84, -44, 52, -76, 116, -12, BidiOrder.f260CS, -116, 76, -52, 44, -84, 108, -20, 28, -100, 92, -36, DocWriter.f178LT, PSSSigner.TRAILER_IMPLICIT, 124, -4, 2, -126, 66, -62, DocWriter.QUOTE, -94, 98, -30, 18, -110, 82, -46, 50, -78, 114, -14, 10, -118, 74, -54, 42, -86, 106, -22, 26, -102, 90, -38, 58, -70, 122, -6, 6, -122, 70, -58, 38, -90, 102, -26, 22, -106, 86, -42, 54, -74, 118, -10, BidiOrder.f259BN, -114, 78, -50, 46, -82, 110, -18, 30, -98, 94, -34, DocWriter.f177GT, -66, 126, -2, 1, -127, 65, -63, 33, -95, 97, -31, BidiOrder.f268WS, -111, 81, -47, 49, -79, 113, -15, 9, -119, 73, -55, 41, -87, 105, -23, 25, -103, 89, -39, 57, -71, 121, -7, 5, -123, 69, -59, 37, -91, 101, -27, 21, -107, 85, -43, 53, -75, 117, -11, BidiOrder.NSM, -115, 77, -51, 45, -83, 109, -19, 29, -99, 93, -35, 61, -67, 125, -3, 3, -125, 67, -61, 35, -93, 99, -29, 19, -109, 83, -45, 51, -77, 115, -13, BidiOrder.f257AN, -117, 75, -53, 43, -85, 107, -21, 27, -101, 91, -37, 59, -69, 123, -5, 7, -121, 71, -57, 39, -89, 103, -25, 23, -105, 87, -41, 55, -73, 119, -9, BidiOrder.f258B, -113, 79, -49, DocWriter.FORWARD, -81, 111, -17, 31, -97, 95, -33, Utf8.REPLACEMENT_BYTE, -65, ByteCompanionObject.MAX_VALUE, -1};
    static short[] white = {6430, 6400, 6400, 6400, 3225, 3225, 3225, 3225, 944, 944, 944, 944, 976, 976, 976, 976, 1456, 1456, 1456, 1456, 1488, 1488, 1488, 1488, 718, 718, 718, 718, 718, 718, 718, 718, 750, 750, 750, 750, 750, 750, 750, 750, 1520, 1520, 1520, 1520, 1552, 1552, 1552, 1552, 428, 428, 428, 428, 428, 428, 428, 428, 428, 428, 428, 428, 428, 428, 428, 428, 654, 654, 654, 654, 654, 654, 654, 654, 1072, 1072, 1072, 1072, 1104, 1104, 1104, 1104, 1136, 1136, 1136, 1136, 1168, 1168, 1168, 1168, 1200, 1200, 1200, 1200, 1232, 1232, 1232, 1232, 622, 622, 622, 622, 622, 622, 622, 622, 1008, 1008, 1008, 1008, 1040, 1040, 1040, 1040, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44, 44, 396, 396, 396, 396, 396, 396, 396, 396, 396, 396, 396, 396, 396, 396, 396, 396, 1712, 1712, 1712, 1712, 1744, 1744, 1744, 1744, 846, 846, 846, 846, 846, 846, 846, 846, 1264, 1264, 1264, 1264, 1296, 1296, 1296, 1296, 1328, 1328, 1328, 1328, 1360, 1360, 1360, 1360, 1392, 1392, 1392, 1392, 1424, 1424, 1424, 1424, 686, 686, 686, 686, 686, 686, 686, 686, 910, 910, 910, 910, 910, 910, 910, 910, 1968, 1968, 1968, 1968, 2000, 2000, 2000, 2000, 2032, 2032, 2032, 2032, 16, 16, 16, 16, 10257, 10257, 10257, 10257, 12305, 12305, 12305, 12305, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 878, 878, 878, 878, 878, 878, 878, 878, 1904, 1904, 1904, 1904, 1936, 1936, 1936, 1936, -18413, -18413, -16365, -16365, -14317, -14317, -10221, -10221, 590, 590, 590, 590, 590, 590, 590, 590, 782, 782, 782, 782, 782, 782, 782, 782, 1584, 1584, 1584, 1584, 1616, 1616, 1616, 1616, 1648, 1648, 1648, 1648, 1680, 1680, 1680, 1680, 814, 814, 814, 814, 814, 814, 814, 814, 1776, 1776, 1776, 1776, 1808, 1808, 1808, 1808, 1840, 1840, 1840, 1840, 1872, 1872, 1872, 1872, 6157, 6157, 6157, 6157, 6157, 6157, 6157, 6157, 6157, 6157, 6157, 6157, 6157, 6157, 6157, 6157, -12275, -12275, -12275, -12275, -12275, -12275, -12275, -12275, -12275, -12275, -12275, -12275, -12275, -12275, -12275, -12275, 14353, 14353, 14353, 14353, 16401, 16401, 16401, 16401, 22547, 22547, 24595, 24595, 20497, 20497, 20497, 20497, 18449, 18449, 18449, 18449, 26643, 26643, 28691, 28691, 30739, 30739, -32749, -32749, -30701, -30701, -28653, -28653, -26605, -26605, -24557, -24557, -22509, -22509, -20461, -20461, 8207, 8207, 8207, 8207, 8207, 8207, 8207, 8207, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 524, 524, 524, 524, 524, 524, 524, 524, 524, 524, 524, 524, 524, 524, 524, 524, 556, 556, 556, 556, 556, 556, 556, 556, 556, 556, 556, 556, 556, 556, 556, 556, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 460, 460, 460, 460, 460, 460, 460, 460, 460, 460, 460, 460, 460, 460, 460, 460, 492, 492, 492, 492, 492, 492, 492, 492, 492, 492, 492, 492, 492, 492, 492, 492, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 
    232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 232};
    static short[] additionalMakeup = {28679, 28679, 31752, -32759, -31735, -30711, -29687, -28663, 29703, 29703, 30727, 30727, -27639, -26615, -25591, -24567};
    static short[] initBlack = {3226, 6412, 200, 168, 38, 38, 134, 134, 100, 100, 100, 100, 68, 68, 68, 68};
    static short[] twoBitBlack = {292, 260, 226, 226};
    static short[] black = {62, 62, 30, 30, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 588, 588, 588, 588, 588, 588, 588, 588, 1680, 1680, 20499, 22547, 24595, 26643, 1776, 1776, 1808, 1808, -24557, -22509, -20461, -18413, 1904, 1904, 1936, 1936, -16365, -14317, 782, 782, 782, 782, 814, 814, 814, 814, -12269, -10221, 10257, 10257, 12305, 12305, 14353, 14353, 16403, 18451, 1712, 1712, 1744, 1744, 28691, 30739, -32749, -30701, -28653, -26605, 2061, 2061, 2061, 2061, 2061, 2061, 2061, 2061, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 750, 750, 750, 750, 1616, 1616, 1648, 1648, 1424, 1424, 1456, 1456, 1488, 1488, 1520, 1520, 1840, 1840, 1872, 1872, 1968, 1968, 8209, 8209, 524, 524, 524, 524, 524, 524, 524, 524, 556, 556, 556, 556, 556, 556, 556, 556, 1552, 1552, 1584, 1584, 2000, 2000, 2032, 2032, 976, 976, 1008, 1008, 1040, 1040, 1072, 1072, 1296, 1296, 1328, 1328, 718, 718, 718, 718, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 490, 490, 490, 490, 490, 490, 490, 490, 490, 490, 490, 490, 490, 490, 490, 490, 4113, 4113, 6161, 6161, 848, 848, 880, 880, 912, 912, 944, 944, 622, 622, 622, 622, 654, 654, 654, 654, 1104, 1104, 1136, 1136, 1168, 1168, 1200, 1200, 1232, 1232, 1264, 1264, 686, 686, 686, 686, 1360, 1360, 1392, 1392, 12, 12, 12, 12, 12, 12, 12, 12, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 390};
    static byte[] twoDCodes = {80, 88, 23, 71, 30, 30, DocWriter.f177GT, DocWriter.f177GT, 4, 4, 4, 4, 4, 4, 4, 4, BidiOrder.f257AN, BidiOrder.f257AN, BidiOrder.f257AN, BidiOrder.f257AN, BidiOrder.f257AN, BidiOrder.f257AN, BidiOrder.f257AN, BidiOrder.f257AN, BidiOrder.f257AN, BidiOrder.f257AN, BidiOrder.f257AN, BidiOrder.f257AN, BidiOrder.f257AN, BidiOrder.f257AN, BidiOrder.f257AN, BidiOrder.f257AN, 35, 35, 35, 35, 35, 35, 35, 35, 35, 35, 35, 35, 35, 35, 35, 35, 51, 51, 51, 51, 51, 51, 51, 51, 51, 51, 51, 51, 51, 51, 51, 51, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 41};
    private int changingElemSize = 0;
    private int lastChangingElement = 0;
    private int compression = 2;
    private int uncompressedMode = 0;
    private int fillBits = 0;
    private int bitPointer = 0;
    private int bytePointer = 0;

    public TIFFFaxDecoder(long j, int i, int i2) {
        this.fillOrder = j;
        this.f460w = i;
        this.f459h = i2;
        int i3 = i * 2;
        this.prevChangingElems = new int[i3];
        this.currChangingElems = new int[i3];
    }

    public static void reverseBits(byte[] bArr) {
        for (int i = 0; i < bArr.length; i++) {
            bArr[i] = flipTable[bArr[i] & UByte.MAX_VALUE];
        }
    }

    public void decode1D(byte[] bArr, byte[] bArr2, int i, int i2) {
        this.data = bArr2;
        int i3 = (this.f460w + 7) / 8;
        this.bitPointer = 0;
        this.bytePointer = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            decodeNextScanline(bArr, i4, i);
            i4 += i3;
        }
    }

    public void decodeNextScanline(byte[] bArr, int i, int i2) {
        this.changingElemSize = 0;
        boolean z = true;
        while (i2 < this.f460w) {
            while (z) {
                int iNextNBits = nextNBits(10);
                short s = white[iNextNBits];
                int i3 = s & 1;
                int i4 = (s >>> 1) & 15;
                if (i4 == 12) {
                    short s2 = additionalMakeup[(12 & (iNextNBits << 2)) | nextLesserThan8Bits(2)];
                    i2 += (s2 >>> 4) & 4095;
                    updatePointer(4 - ((s2 >>> 1) & 7));
                } else {
                    if (i4 == 0) {
                        throw new RuntimeException(MessageLocalization.getComposedMessage("invalid.code.encountered", new Object[0]));
                    }
                    if (i4 == 15) {
                        throw new RuntimeException(MessageLocalization.getComposedMessage("eol.code.word.encountered.in.white.run", new Object[0]));
                    }
                    i2 += (s >>> 5) & 2047;
                    updatePointer(10 - i4);
                    if (i3 == 0) {
                        int[] iArr = this.currChangingElems;
                        int i5 = this.changingElemSize;
                        this.changingElemSize = i5 + 1;
                        iArr[i5] = i2;
                        z = false;
                    }
                }
            }
            if (i2 == this.f460w) {
                if (this.compression != 2) {
                    break;
                }
                advancePointer();
                break;
            }
            while (!z) {
                short s3 = initBlack[nextLesserThan8Bits(4)];
                int i6 = (s3 >>> 1) & 15;
                int i7 = (s3 >>> 5) & 2047;
                if (i7 == 100) {
                    short s4 = black[nextNBits(9)];
                    int i8 = s4 & 1;
                    int i9 = (s4 >>> 1) & 15;
                    int i10 = (s4 >>> 5) & 2047;
                    if (i9 == 12) {
                        updatePointer(5);
                        short s5 = additionalMakeup[nextLesserThan8Bits(4)];
                        int i11 = (s5 >>> 1) & 7;
                        int i12 = (s5 >>> 4) & 4095;
                        setToBlack(bArr, i, i2, i12);
                        i2 += i12;
                        updatePointer(4 - i11);
                    } else {
                        if (i9 == 15) {
                            throw new RuntimeException(MessageLocalization.getComposedMessage("eol.code.word.encountered.in.black.run", new Object[0]));
                        }
                        setToBlack(bArr, i, i2, i10);
                        i2 += i10;
                        updatePointer(9 - i9);
                        if (i8 == 0) {
                            int[] iArr2 = this.currChangingElems;
                            int i13 = this.changingElemSize;
                            this.changingElemSize = i13 + 1;
                            iArr2[i13] = i2;
                        }
                    }
                } else if (i7 == 200) {
                    short s6 = twoBitBlack[nextLesserThan8Bits(2)];
                    int i14 = (s6 >>> 5) & 2047;
                    setToBlack(bArr, i, i2, i14);
                    i2 += i14;
                    updatePointer(2 - ((s6 >>> 1) & 15));
                    int[] iArr3 = this.currChangingElems;
                    int i15 = this.changingElemSize;
                    this.changingElemSize = i15 + 1;
                    iArr3[i15] = i2;
                } else {
                    setToBlack(bArr, i, i2, i7);
                    i2 += i7;
                    updatePointer(4 - i6);
                    int[] iArr4 = this.currChangingElems;
                    int i16 = this.changingElemSize;
                    this.changingElemSize = i16 + 1;
                    iArr4[i16] = i2;
                }
                z = true;
            }
            if (i2 == this.f460w) {
                if (this.compression != 2) {
                    break;
                }
                advancePointer();
                break;
            }
        }
        int[] iArr5 = this.currChangingElems;
        int i17 = this.changingElemSize;
        this.changingElemSize = i17 + 1;
        iArr5[i17] = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r19v0, types: [com.itextpdf.text.pdf.codec.TIFFFaxDecoder] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    public void decode2D(byte[] bArr, byte[] bArr2, int i, int i2, long j) {
        char c;
        char c2;
        char c3;
        int i3;
        this.data = bArr2;
        char c4 = 3;
        this.compression = 3;
        ?? r4 = 0;
        this.bitPointer = 0;
        this.bytePointer = 0;
        int i4 = 7;
        char c5 = '\b';
        int i5 = (this.f460w + 7) / 8;
        int[] iArr = new int[2];
        this.oneD = (int) (j & 1);
        char c6 = 1;
        this.uncompressedMode = (int) ((j & 2) >> 1);
        this.fillBits = (int) ((j & 4) >> 2);
        if (readEOL(true) != 1) {
            throw new RuntimeException(MessageLocalization.getComposedMessage("first.scanline.must.be.1d.encoded", new Object[0]));
        }
        decodeNextScanline(bArr, 0, i);
        int i6 = i5 + 0;
        int i7 = 1;
        while (i7 < i2) {
            if (readEOL(r4) == 0) {
                int[] iArr2 = this.prevChangingElems;
                this.prevChangingElems = this.currChangingElems;
                this.currChangingElems = iArr2;
                int i8 = -1;
                this.lastChangingElement = r4;
                int iDecodeWhiteCodeWord = i;
                ?? r15 = r4;
                ?? r7 = c6;
                while (iDecodeWhiteCodeWord < this.f460w) {
                    getNextChangingElement(i8, r7, iArr);
                    int i9 = iArr[r4];
                    i8 = iArr[c6];
                    int i10 = twoDCodes[nextLesserThan8Bits(i4)] & UByte.MAX_VALUE;
                    int i11 = (i10 & 120) >>> 3;
                    int i12 = i10 & i4;
                    if (i11 == 0) {
                        if (r7 == 0) {
                            setToBlack(bArr, i6, iDecodeWhiteCodeWord, i8 - iDecodeWhiteCodeWord);
                        }
                        updatePointer(7 - i12);
                        iDecodeWhiteCodeWord = i8;
                        r4 = 0;
                        c6 = 1;
                    } else if (i11 == 1) {
                        updatePointer(7 - i12);
                        if (r7 != 0) {
                            int iDecodeWhiteCodeWord2 = iDecodeWhiteCodeWord + decodeWhiteCodeWord();
                            int[] iArr3 = this.currChangingElems;
                            int i13 = (r15 == true ? 1 : 0) + 1;
                            iArr3[r15 == true ? 1 : 0] = iDecodeWhiteCodeWord2;
                            int iDecodeBlackCodeWord = decodeBlackCodeWord();
                            setToBlack(bArr, i6, iDecodeWhiteCodeWord2, iDecodeBlackCodeWord);
                            iDecodeWhiteCodeWord = iDecodeWhiteCodeWord2 + iDecodeBlackCodeWord;
                            i3 = i13 + 1;
                            this.currChangingElems[i13] = iDecodeWhiteCodeWord;
                        } else {
                            int iDecodeBlackCodeWord2 = decodeBlackCodeWord();
                            setToBlack(bArr, i6, iDecodeWhiteCodeWord, iDecodeBlackCodeWord2);
                            int i14 = iDecodeWhiteCodeWord + iDecodeBlackCodeWord2;
                            int[] iArr4 = this.currChangingElems;
                            int i15 = (r15 == true ? 1 : 0) + 1;
                            iArr4[r15 == true ? 1 : 0] = i14;
                            iDecodeWhiteCodeWord = i14 + decodeWhiteCodeWord();
                            i3 = i15 + 1;
                            this.currChangingElems[i15] = iDecodeWhiteCodeWord;
                        }
                        r15 = i3;
                        c6 = 1;
                        i8 = iDecodeWhiteCodeWord;
                        r4 = 0;
                    } else if (i11 <= 8) {
                        int i16 = i9 + (i11 - 5);
                        int[] iArr5 = this.currChangingElems;
                        int i17 = (r15 == true ? 1 : 0) + 1;
                        iArr5[r15 == true ? 1 : 0] = i16;
                        if (r7 == 0) {
                            setToBlack(bArr, i6, iDecodeWhiteCodeWord, i16 - iDecodeWhiteCodeWord);
                        }
                        r7 = ~r7;
                        updatePointer(7 - i12);
                        iDecodeWhiteCodeWord = i16;
                        c6 = 1;
                        r15 = i17;
                        r4 = 0;
                        i4 = 7;
                        i8 = iDecodeWhiteCodeWord;
                    } else {
                        throw new RuntimeException(MessageLocalization.getComposedMessage("invalid.code.encountered.while.decoding.2d.group.3.compressed.data", new Object[0]));
                    }
                }
                c3 = c6;
                c2 = '\b';
                c = 3;
                int[] iArr6 = this.currChangingElems;
                int i18 = (r15 == true ? 1 : 0) + 1;
                iArr6[r15 == true ? 1 : 0] = iDecodeWhiteCodeWord;
                this.changingElemSize = i18;
            } else {
                c = c4;
                c2 = c5;
                c3 = c6;
                decodeNextScanline(bArr, i6, i);
            }
            i6 += i5;
            i7++;
            c5 = c2;
            c6 = c3;
            c4 = c;
            r4 = 0;
            i4 = 7;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v5 */
    public void decodeT6(byte[] bArr, byte[] bArr2, int i, int i2, long j) {
        char c;
        int i3;
        ?? r14;
        boolean z;
        this.data = bArr2;
        this.compression = 4;
        int i4 = 0;
        this.bitPointer = 0;
        this.bytePointer = 0;
        int i5 = this.f460w;
        char c2 = '\b';
        int i6 = (i5 + 7) / 8;
        int[] iArr = new int[2];
        char c3 = 1;
        this.uncompressedMode = (int) ((j & 2) >> 1);
        int[] iArr2 = this.currChangingElems;
        int i7 = 0 + 1;
        this.changingElemSize = i7;
        iArr2[0] = i5;
        this.changingElemSize = i7 + 1;
        iArr2[i7] = i5;
        int i8 = 0;
        int i9 = 0;
        while (i8 < i2) {
            int i10 = -1;
            int[] iArr3 = this.prevChangingElems;
            this.prevChangingElems = this.currChangingElems;
            this.currChangingElems = iArr3;
            this.lastChangingElement = i4;
            int iDecodeWhiteCodeWord = i;
            int i11 = i4;
            boolean z2 = c3;
            while (true) {
                if (iDecodeWhiteCodeWord >= this.f460w) {
                    c = c2;
                    break;
                }
                if (this.bytePointer >= this.data.length) {
                    c = '\b';
                    break;
                }
                getNextChangingElement(i10, z2, iArr);
                int i12 = iArr[i4];
                int i13 = iArr[c3];
                int i14 = twoDCodes[nextLesserThan8Bits(7)] & 255;
                iArr = iArr;
                int i15 = (i14 & 120) >>> 3;
                int i16 = i14 & 7;
                if (i15 == 0) {
                    if (z2 == 0) {
                        setToBlack(bArr, i9, iDecodeWhiteCodeWord, i13 - iDecodeWhiteCodeWord);
                    }
                    updatePointer(7 - i16);
                    i10 = i13;
                    iDecodeWhiteCodeWord = i10;
                } else if (i15 == 1) {
                    updatePointer(7 - i16);
                    if (z2 != 0) {
                        int iDecodeWhiteCodeWord2 = iDecodeWhiteCodeWord + decodeWhiteCodeWord();
                        int i17 = i11 + 1;
                        iArr3[i11] = iDecodeWhiteCodeWord2;
                        int iDecodeBlackCodeWord = decodeBlackCodeWord();
                        setToBlack(bArr, i9, iDecodeWhiteCodeWord2, iDecodeBlackCodeWord);
                        iDecodeWhiteCodeWord = iDecodeWhiteCodeWord2 + iDecodeBlackCodeWord;
                        i3 = i17 + 1;
                        iArr3[i17] = iDecodeWhiteCodeWord;
                    } else {
                        int iDecodeBlackCodeWord2 = decodeBlackCodeWord();
                        setToBlack(bArr, i9, iDecodeWhiteCodeWord, iDecodeBlackCodeWord2);
                        int i18 = iDecodeWhiteCodeWord + iDecodeBlackCodeWord2;
                        int i19 = i11 + 1;
                        iArr3[i11] = i18;
                        iDecodeWhiteCodeWord = i18 + decodeWhiteCodeWord();
                        i3 = i19 + 1;
                        iArr3[i19] = iDecodeWhiteCodeWord;
                    }
                    i11 = i3;
                    i10 = iDecodeWhiteCodeWord;
                } else {
                    if (i15 <= 8) {
                        i10 = i12 + (i15 - 5);
                        int i20 = i11 + 1;
                        iArr3[i11] = i10;
                        if (z2 == 0) {
                            setToBlack(bArr, i9, iDecodeWhiteCodeWord, i10 - iDecodeWhiteCodeWord);
                        }
                        updatePointer(7 - i16);
                        i11 = i20;
                        iDecodeWhiteCodeWord = i10;
                        r14 = !z2;
                    } else if (i15 == 11) {
                        if (nextLesserThan8Bits(3) != 7) {
                            throw new InvalidImageException(MessageLocalization.getComposedMessage("invalid.code.encountered.while.decoding.2d.group.4.compressed.data", new Object[0]));
                        }
                        boolean z3 = false;
                        int i21 = 0;
                        while (!z3) {
                            while (nextLesserThan8Bits(1) != 1) {
                                i21++;
                            }
                            boolean z4 = z2;
                            if (i21 > 5) {
                                i21 -= 6;
                                if (z2 == 0 && i21 > 0) {
                                    iArr3[i11] = iDecodeWhiteCodeWord;
                                    i11++;
                                }
                                iDecodeWhiteCodeWord += i21;
                                boolean z5 = z2;
                                if (i21 > 0) {
                                    z5 = true;
                                }
                                if (nextLesserThan8Bits(1) == 0) {
                                    if (!z5) {
                                        iArr3[i11] = iDecodeWhiteCodeWord;
                                        i11++;
                                    }
                                    z = true;
                                } else {
                                    if (z5) {
                                        iArr3[i11] = iDecodeWhiteCodeWord;
                                        i11++;
                                    }
                                    z = false;
                                }
                                z4 = z;
                                z3 = true;
                            }
                            if (i21 == 5) {
                                if (!z4) {
                                    iArr3[i11] = iDecodeWhiteCodeWord;
                                    i11++;
                                }
                                iDecodeWhiteCodeWord += i21;
                                z2 = 1;
                            } else {
                                int i22 = iDecodeWhiteCodeWord + i21;
                                iArr3[i11] = i22;
                                setToBlack(bArr, i9, i22, 1);
                                iDecodeWhiteCodeWord = i22 + 1;
                                i11++;
                                z2 = 0;
                            }
                        }
                        r14 = z2;
                    } else {
                        i4 = 0;
                        iDecodeWhiteCodeWord = this.f460w;
                        updatePointer(7 - i16);
                        c3 = 1;
                        c2 = '\b';
                        iArr = iArr;
                    }
                    c2 = '\b';
                    i4 = 0;
                    z2 = r14;
                    c3 = 1;
                }
                i4 = 0;
                c2 = '\b';
                z2 = z2;
                c3 = 1;
            }
            if (i11 < iArr3.length) {
                iArr3[i11] = iDecodeWhiteCodeWord;
                i11++;
            }
            this.changingElemSize = i11;
            i9 += i6;
            i8++;
            c3 = c3;
            c2 = c;
            iArr = iArr;
        }
    }

    private void setToBlack(byte[] bArr, int i, int i2, int i3) {
        int i4 = (i * 8) + i2;
        int i5 = i3 + i4;
        int i6 = i4 >> 3;
        int i7 = i4 & 7;
        if (i7 > 0) {
            int i8 = 1 << (7 - i7);
            byte b = bArr[i6];
            while (i8 > 0 && i4 < i5) {
                b = (byte) (b | i8);
                i8 >>= 1;
                i4++;
            }
            bArr[i6] = b;
        }
        int i9 = i4 >> 3;
        while (i4 < i5 - 7) {
            bArr[i9] = -1;
            i4 += 8;
            i9++;
        }
        while (i4 < i5) {
            int i10 = i4 >> 3;
            if (!this.recoverFromImageError || i10 < bArr.length) {
                bArr[i10] = (byte) (bArr[i10] | (1 << (7 - (i4 & 7))));
            }
            i4++;
        }
    }

    private int decodeWhiteCodeWord() {
        boolean z = true;
        int i = 0;
        while (z) {
            int iNextNBits = nextNBits(10);
            short s = white[iNextNBits];
            int i2 = s & 1;
            int i3 = (s >>> 1) & 15;
            if (i3 == 12) {
                short s2 = additionalMakeup[((iNextNBits << 2) & 12) | nextLesserThan8Bits(2)];
                i += (s2 >>> 4) & 4095;
                updatePointer(4 - ((s2 >>> 1) & 7));
            } else {
                if (i3 == 0) {
                    throw new InvalidImageException(MessageLocalization.getComposedMessage("invalid.code.encountered", new Object[0]));
                }
                if (i3 != 15) {
                    i += (s >>> 5) & 2047;
                    updatePointer(10 - i3);
                    if (i2 == 0) {
                    }
                } else if (i != 0) {
                    throw new RuntimeException(MessageLocalization.getComposedMessage("eol.code.word.encountered.in.white.run", new Object[0]));
                }
                z = false;
            }
        }
        return i;
    }

    private int decodeBlackCodeWord() {
        boolean z = false;
        int i = 0;
        while (!z) {
            short s = initBlack[nextLesserThan8Bits(4)];
            int i2 = (s >>> 1) & 15;
            int i3 = (s >>> 5) & 2047;
            if (i3 == 100) {
                short s2 = black[nextNBits(9)];
                int i4 = s2 & 1;
                int i5 = (s2 >>> 1) & 15;
                int i6 = (s2 >>> 5) & 2047;
                if (i5 == 12) {
                    updatePointer(5);
                    short s3 = additionalMakeup[nextLesserThan8Bits(4)];
                    i += (s3 >>> 4) & 4095;
                    updatePointer(4 - ((s3 >>> 1) & 7));
                } else {
                    if (i5 == 15) {
                        throw new RuntimeException(MessageLocalization.getComposedMessage("eol.code.word.encountered.in.black.run", new Object[0]));
                    }
                    i += i6;
                    updatePointer(9 - i5);
                    if (i4 == 0) {
                    }
                }
            } else if (i3 == 200) {
                short s4 = twoBitBlack[nextLesserThan8Bits(2)];
                i += (s4 >>> 5) & 2047;
                updatePointer(2 - ((s4 >>> 1) & 15));
            } else {
                i += i3;
                updatePointer(4 - i2);
            }
            z = true;
        }
        return i;
    }

    private int readEOL(boolean z) {
        int i = this.fillBits;
        if (i == 0) {
            int iNextNBits = nextNBits(12);
            if (z && iNextNBits == 0 && nextNBits(4) == 1) {
                this.fillBits = 1;
                return 1;
            }
            if (iNextNBits != 1) {
                throw new RuntimeException(MessageLocalization.getComposedMessage("scanline.must.begin.with.eol.code.word", new Object[0]));
            }
        } else if (i == 1) {
            int i2 = 8 - this.bitPointer;
            if (nextNBits(i2) != 0) {
                throw new RuntimeException(MessageLocalization.getComposedMessage("all.fill.bits.preceding.eol.code.must.be.0", new Object[0]));
            }
            if (i2 < 4 && nextNBits(8) != 0) {
                throw new RuntimeException(MessageLocalization.getComposedMessage("all.fill.bits.preceding.eol.code.must.be.0", new Object[0]));
            }
            while (true) {
                int iNextNBits2 = nextNBits(8);
                if (iNextNBits2 == 1) {
                    break;
                }
                if (iNextNBits2 != 0) {
                    throw new RuntimeException(MessageLocalization.getComposedMessage("all.fill.bits.preceding.eol.code.must.be.0", new Object[0]));
                }
            }
        }
        if (this.oneD == 0) {
            return 1;
        }
        return nextLesserThan8Bits(1);
    }

    private void getNextChangingElement(int i, boolean z, int[] iArr) {
        int[] iArr2 = this.prevChangingElems;
        int i2 = this.changingElemSize;
        int i3 = this.lastChangingElement;
        int i4 = i3 > 0 ? i3 - 1 : 0;
        int i5 = z ? i4 & (-2) : i4 | 1;
        while (i5 < i2) {
            int i6 = iArr2[i5];
            if (i6 > i) {
                this.lastChangingElement = i5;
                iArr[0] = i6;
                break;
            }
            i5 += 2;
        }
        int i7 = i5 + 1;
        if (i7 < i2) {
            iArr[1] = iArr2[i7];
        }
    }

    private int nextNBits(int i) {
        byte b;
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        int i2;
        int i3;
        byte[] bArr = this.data;
        int length = bArr.length - 1;
        int i4 = this.bytePointer;
        long j = this.fillOrder;
        if (j == 1) {
            b3 = bArr[i4];
            if (i4 == length) {
                b4 = 0;
                b5 = 0;
            } else {
                int i5 = i4 + 1;
                if (i5 == length) {
                    b4 = bArr[i5];
                    b5 = 0;
                } else {
                    b = bArr[i5];
                    b2 = bArr[i4 + 2];
                    byte b6 = b;
                    b5 = b2;
                    b4 = b6;
                }
            }
        } else if (j == 2) {
            byte[] bArr2 = flipTable;
            byte b7 = bArr2[bArr[i4] & UByte.MAX_VALUE];
            if (i4 == length) {
                b3 = b7;
                b4 = 0;
                b5 = 0;
            } else {
                int i6 = i4 + 1;
                if (i6 == length) {
                    b4 = bArr2[bArr[i6] & UByte.MAX_VALUE];
                    b3 = b7;
                    b5 = 0;
                } else {
                    b = bArr2[bArr[i6] & UByte.MAX_VALUE];
                    b2 = bArr2[bArr[i4 + 2] & UByte.MAX_VALUE];
                    b3 = b7;
                    byte b8 = b;
                    b5 = b2;
                    b4 = b8;
                }
            }
        } else {
            throw new RuntimeException(MessageLocalization.getComposedMessage("tiff.fill.order.tag.must.be.either.1.or.2", new Object[0]));
        }
        int i7 = 8 - this.bitPointer;
        int i8 = i - i7;
        if (i8 > 8) {
            i3 = i8 - 8;
            i2 = 8;
        } else {
            i2 = i8;
            i3 = 0;
        }
        int i9 = i4 + 1;
        this.bytePointer = i9;
        int i10 = (b3 & table1[i7]) << i8;
        int[] iArr = table2;
        int i11 = (b4 & iArr[i2]) >>> (8 - i2);
        if (i3 != 0) {
            i11 = (i11 << i3) | ((b5 & iArr[i3]) >>> (8 - i3));
            this.bytePointer = i9 + 1;
            this.bitPointer = i3;
        } else if (i2 == 8) {
            this.bitPointer = 0;
            this.bytePointer = i9 + 1;
        } else {
            this.bitPointer = i2;
        }
        return i10 | i11;
    }

    private int nextLesserThan8Bits(int i) {
        byte b;
        byte b2;
        byte[] bArr = this.data;
        int length = bArr.length - 1;
        int i2 = this.bytePointer;
        long j = this.fillOrder;
        if (j == 1) {
            b2 = bArr[i2];
            b = i2 == length ? (byte) 0 : bArr[i2 + 1];
        } else if (j == 2) {
            if (!this.recoverFromImageError || i2 < bArr.length) {
                byte[] bArr2 = flipTable;
                byte b3 = bArr2[bArr[i2] & UByte.MAX_VALUE];
                if (i2 == length) {
                    b2 = b3;
                } else {
                    b = bArr2[bArr[i2 + 1] & UByte.MAX_VALUE];
                    b2 = b3;
                }
            } else {
                b = 0;
                b2 = 0;
            }
        } else {
            throw new RuntimeException(MessageLocalization.getComposedMessage("tiff.fill.order.tag.must.be.either.1.or.2", new Object[0]));
        }
        int i3 = this.bitPointer;
        int i4 = 8 - i3;
        int i5 = i - i4;
        int i6 = i4 - i;
        if (i6 >= 0) {
            int i7 = (table1[i4] & b2) >>> i6;
            int i8 = i3 + i;
            this.bitPointer = i8;
            if (i8 != 8) {
                return i7;
            }
            this.bitPointer = 0;
            this.bytePointer = i2 + 1;
            return i7;
        }
        int i9 = ((b & table2[i5]) >>> (8 - i5)) | ((table1[i4] & b2) << (-i6));
        this.bytePointer = i2 + 1;
        this.bitPointer = i5;
        return i9;
    }

    private void updatePointer(int i) {
        int i2 = this.bitPointer - i;
        if (i2 < 0) {
            this.bytePointer--;
            this.bitPointer = i2 + 8;
        } else {
            this.bitPointer = i2;
        }
    }

    private boolean advancePointer() {
        if (this.bitPointer != 0) {
            this.bytePointer++;
            this.bitPointer = 0;
        }
        return true;
    }

    public void setRecoverFromImageError(boolean z) {
        this.recoverFromImageError = z;
    }
}
