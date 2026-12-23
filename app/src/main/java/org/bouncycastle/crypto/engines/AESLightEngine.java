package org.bouncycastle.crypto.engines;

import com.alibaba.fastjson.asm.Opcodes;
import com.itextpdf.text.DocWriter;
import com.itextpdf.text.pdf.BidiOrder;
import com.itextpdf.text.pdf.ByteBuffer;
import com.mohen.edu.main.board.AdaptiveScaleView;
import java.lang.reflect.Array;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import okio.Utf8;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.util.Pack;

/* JADX INFO: loaded from: classes2.dex */
public class AESLightEngine implements BlockCipher {
    private static final int BLOCK_SIZE = 16;

    /* JADX INFO: renamed from: m1 */
    private static final int f1123m1 = -2139062144;

    /* JADX INFO: renamed from: m2 */
    private static final int f1124m2 = 2139062143;

    /* JADX INFO: renamed from: m3 */
    private static final int f1125m3 = 27;

    /* JADX INFO: renamed from: m4 */
    private static final int f1126m4 = -1061109568;

    /* JADX INFO: renamed from: m5 */
    private static final int f1127m5 = 1061109567;

    /* JADX INFO: renamed from: C0 */
    private int f1128C0;

    /* JADX INFO: renamed from: C1 */
    private int f1129C1;

    /* JADX INFO: renamed from: C2 */
    private int f1130C2;

    /* JADX INFO: renamed from: C3 */
    private int f1131C3;
    private int ROUNDS;
    private int[][] WorkingKey = null;
    private boolean forEncryption;

    /* JADX INFO: renamed from: S */
    private static final byte[] f1121S = {99, 124, 119, 123, -14, 107, 111, -59, ByteBuffer.ZERO, 1, 103, 43, -2, -41, -85, 118, -54, -126, -55, 125, -6, 89, 71, -16, -83, -44, -94, -81, -100, -92, 114, -64, -73, -3, -109, 38, 54, Utf8.REPLACEMENT_BYTE, -9, -52, 52, -91, -27, -15, 113, -40, 49, 21, 4, -57, 35, -61, 24, -106, 5, -102, 7, 18, ByteCompanionObject.MIN_VALUE, -30, -21, 39, -78, 117, 9, -125, 44, 26, 27, 110, 90, -96, 82, 59, -42, -77, 41, -29, DocWriter.FORWARD, -124, 83, -47, 0, -19, DocWriter.SPACE, -4, -79, 91, 106, -53, -66, 57, 74, 76, 88, -49, -48, -17, -86, -5, 67, 77, 51, -123, 69, -7, 2, ByteCompanionObject.MAX_VALUE, 80, DocWriter.f178LT, -97, -88, 81, -93, 64, -113, -110, -99, 56, -11, PSSSigner.TRAILER_IMPLICIT, -74, -38, 33, 16, -1, -13, -46, -51, BidiOrder.f260CS, 19, -20, 95, -105, 68, 23, -60, -89, 126, 61, 100, 93, 25, 115, 96, -127, 79, -36, DocWriter.QUOTE, 42, -112, -120, 70, -18, -72, 20, -34, 94, BidiOrder.f257AN, -37, -32, 50, 58, 10, 73, 6, 36, 92, -62, -45, -84, 98, -111, -107, -28, 121, -25, -56, 55, 109, -115, -43, 78, -87, 108, 86, -12, -22, 101, 122, -82, 8, -70, 120, 37, 46, 28, -90, -76, -58, -24, -35, 116, 31, 75, -67, -117, -118, 112, DocWriter.f177GT, -75, 102, 72, 3, -10, BidiOrder.f259BN, 97, 53, 87, -71, -122, -63, 29, -98, -31, -8, -104, BidiOrder.f268WS, 105, -39, -114, -108, -101, 30, -121, -23, -50, 85, 40, -33, -116, -95, -119, BidiOrder.NSM, -65, -26, 66, 104, 65, -103, 45, BidiOrder.f258B, -80, 84, -69, 22};

    /* JADX INFO: renamed from: Si */
    private static final byte[] f1122Si = {82, 9, 106, -43, ByteBuffer.ZERO, 54, -91, 56, -65, 64, -93, -98, -127, -13, -41, -5, 124, -29, 57, -126, -101, DocWriter.FORWARD, -1, -121, 52, -114, 67, 68, -60, -34, -23, -53, 84, 123, -108, 50, -90, -62, 35, 61, -18, 76, -107, BidiOrder.f257AN, 66, -6, -61, 78, 8, 46, -95, 102, 40, -39, 36, -78, 118, 91, -94, 73, 109, -117, -47, 37, 114, -8, -10, 100, -122, 104, -104, 22, -44, -92, 92, -52, 93, 101, -74, -110, 108, 112, 72, 80, -3, -19, -71, -38, 94, 21, 70, 87, -89, -115, -99, -124, -112, -40, -85, 0, -116, PSSSigner.TRAILER_IMPLICIT, -45, 10, -9, -28, 88, 5, -72, -77, 69, 6, -48, 44, 30, -113, -54, Utf8.REPLACEMENT_BYTE, BidiOrder.f258B, 2, -63, -81, -67, 3, 1, 19, -118, 107, 58, -111, BidiOrder.f268WS, 65, 79, 103, -36, -22, -105, -14, -49, -50, -16, -76, -26, 115, -106, -84, 116, DocWriter.QUOTE, -25, -83, 53, -123, -30, -7, 55, -24, 28, 117, -33, 110, 71, -15, 26, 113, 29, 41, -59, -119, 111, -73, 98, BidiOrder.f259BN, -86, 24, -66, 27, -4, 86, DocWriter.f177GT, 75, -58, -46, 121, DocWriter.SPACE, -102, -37, -64, -2, 120, -51, 90, -12, 31, -35, -88, 51, -120, 7, -57, 49, -79, 18, 16, 89, 39, ByteCompanionObject.MIN_VALUE, -20, 95, 96, 81, ByteCompanionObject.MAX_VALUE, -87, 25, -75, 74, BidiOrder.NSM, 45, -27, 122, -97, -109, -55, -100, -17, -96, -32, 59, 77, -82, 42, -11, -80, -56, -21, -69, DocWriter.f178LT, -125, 83, -103, 97, 23, 43, 4, 126, -70, 119, -42, 38, -31, 105, 20, 99, 85, 33, BidiOrder.f260CS, 125};
    private static final int[] rcon = {1, 2, 4, 8, 16, 32, 64, 128, 27, 54, 108, 216, 171, 77, Opcodes.IFNE, 47, 94, 188, 99, Opcodes.IFNULL, Opcodes.DCMPL, 53, 106, 212, 179, 125, AdaptiveScaleView._MIN_WIDTH, 239, 197, 145};

    public AESLightEngine() {
    }

    private static int FFmulX(int i) {
        return (((i & f1123m1) >>> 7) * 27) ^ ((f1124m2 & i) << 1);
    }

    private static int FFmulX2(int i) {
        int i2 = (f1127m5 & i) << 2;
        int i3 = i & f1126m4;
        int i4 = i3 ^ (i3 >>> 1);
        return (i4 >>> 5) ^ (i2 ^ (i4 >>> 2));
    }

    private void decryptBlock(int[][] iArr) {
        int i = this.f1128C0;
        int i2 = this.ROUNDS;
        int i3 = i ^ iArr[i2][0];
        int i4 = this.f1129C1 ^ iArr[i2][1];
        int i5 = this.f1130C2 ^ iArr[i2][2];
        int i6 = i2 - 1;
        int i7 = iArr[i2][3] ^ this.f1131C3;
        while (true) {
            byte[] bArr = f1122Si;
            int i8 = i3 & 255;
            if (i6 <= 1) {
                int iInv_mcol = inv_mcol((((bArr[i8] & UByte.MAX_VALUE) ^ ((bArr[(i7 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr[(i5 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr[(i4 >> 24) & 255] << 24)) ^ iArr[i6][0];
                int iInv_mcol2 = inv_mcol((((bArr[i4 & 255] & UByte.MAX_VALUE) ^ ((bArr[(i3 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr[(i7 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr[(i5 >> 24) & 255] << 24)) ^ iArr[i6][1];
                int iInv_mcol3 = inv_mcol((((bArr[i5 & 255] & UByte.MAX_VALUE) ^ ((bArr[(i4 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr[(i3 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr[(i7 >> 24) & 255] << 24)) ^ iArr[i6][2];
                int iInv_mcol4 = inv_mcol((bArr[(i3 >> 24) & 255] << 24) ^ (((bArr[i7 & 255] & UByte.MAX_VALUE) ^ ((bArr[(i5 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr[(i4 >> 16) & 255] & UByte.MAX_VALUE) << 16))) ^ iArr[i6][3];
                this.f1128C0 = ((((bArr[iInv_mcol & 255] & UByte.MAX_VALUE) ^ ((bArr[(iInv_mcol4 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr[(iInv_mcol3 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr[(iInv_mcol2 >> 24) & 255] << 24)) ^ iArr[0][0];
                this.f1129C1 = ((((bArr[iInv_mcol2 & 255] & UByte.MAX_VALUE) ^ ((bArr[(iInv_mcol >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr[(iInv_mcol4 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr[(iInv_mcol3 >> 24) & 255] << 24)) ^ iArr[0][1];
                this.f1130C2 = ((((bArr[iInv_mcol3 & 255] & UByte.MAX_VALUE) ^ ((bArr[(iInv_mcol2 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr[(iInv_mcol >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr[(iInv_mcol4 >> 24) & 255] << 24)) ^ iArr[0][2];
                this.f1131C3 = iArr[0][3] ^ ((((bArr[iInv_mcol4 & 255] & UByte.MAX_VALUE) ^ ((bArr[(iInv_mcol3 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr[(iInv_mcol2 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr[(iInv_mcol >> 24) & 255] << 24));
                return;
            }
            int iInv_mcol5 = inv_mcol((((bArr[i8] & UByte.MAX_VALUE) ^ ((bArr[(i7 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr[(i5 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr[(i4 >> 24) & 255] << 24)) ^ iArr[i6][0];
            int iInv_mcol6 = inv_mcol((((bArr[i4 & 255] & UByte.MAX_VALUE) ^ ((bArr[(i3 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr[(i7 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr[(i5 >> 24) & 255] << 24)) ^ iArr[i6][1];
            int iInv_mcol7 = inv_mcol((((bArr[i5 & 255] & UByte.MAX_VALUE) ^ ((bArr[(i4 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr[(i3 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr[(i7 >> 24) & 255] << 24)) ^ iArr[i6][2];
            int iInv_mcol8 = inv_mcol((bArr[(i3 >> 24) & 255] << 24) ^ (((bArr[i7 & 255] & UByte.MAX_VALUE) ^ ((bArr[(i5 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr[(i4 >> 16) & 255] & UByte.MAX_VALUE) << 16)));
            int i9 = i6 - 1;
            int i10 = iInv_mcol8 ^ iArr[i6][3];
            int iInv_mcol9 = inv_mcol((((bArr[iInv_mcol5 & 255] & UByte.MAX_VALUE) ^ ((bArr[(i10 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr[(iInv_mcol7 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr[(iInv_mcol6 >> 24) & 255] << 24)) ^ iArr[i9][0];
            int iInv_mcol10 = inv_mcol((((bArr[iInv_mcol6 & 255] & UByte.MAX_VALUE) ^ ((bArr[(iInv_mcol5 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr[(i10 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr[(iInv_mcol7 >> 24) & 255] << 24)) ^ iArr[i9][1];
            int iInv_mcol11 = inv_mcol((((bArr[iInv_mcol7 & 255] & UByte.MAX_VALUE) ^ ((bArr[(iInv_mcol6 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr[(iInv_mcol5 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr[(i10 >> 24) & 255] << 24)) ^ iArr[i9][2];
            int iInv_mcol12 = inv_mcol((((bArr[i10 & 255] & UByte.MAX_VALUE) ^ ((bArr[(iInv_mcol7 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr[(iInv_mcol6 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr[(iInv_mcol5 >> 24) & 255] << 24));
            int i11 = i9 - 1;
            i7 = iArr[i9][3] ^ iInv_mcol12;
            i3 = iInv_mcol9;
            i4 = iInv_mcol10;
            i5 = iInv_mcol11;
            i6 = i11;
        }
    }

    private void encryptBlock(int[][] iArr) {
        int i = this.f1128C0 ^ iArr[0][0];
        int i2 = this.f1129C1 ^ iArr[0][1];
        int i3 = this.f1130C2 ^ iArr[0][2];
        int i4 = this.f1131C3 ^ iArr[0][3];
        int i5 = 1;
        while (i5 < this.ROUNDS - 1) {
            byte[] bArr = f1121S;
            int iMcol = mcol((((bArr[i & 255] & UByte.MAX_VALUE) ^ ((bArr[(i2 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr[(i3 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr[(i4 >> 24) & 255] << 24)) ^ iArr[i5][0];
            int iMcol2 = mcol((((bArr[i2 & 255] & UByte.MAX_VALUE) ^ ((bArr[(i3 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr[(i4 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr[(i >> 24) & 255] << 24)) ^ iArr[i5][1];
            int iMcol3 = mcol((((bArr[i3 & 255] & UByte.MAX_VALUE) ^ ((bArr[(i4 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr[(i >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr[(i2 >> 24) & 255] << 24)) ^ iArr[i5][2];
            int iMcol4 = mcol(((((bArr[(i >> 8) & 255] & UByte.MAX_VALUE) << 8) ^ (bArr[i4 & 255] & UByte.MAX_VALUE)) ^ ((bArr[(i2 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr[(i3 >> 24) & 255] << 24));
            int i6 = i5 + 1;
            int i7 = iMcol4 ^ iArr[i5][3];
            int iMcol5 = mcol((((bArr[iMcol & 255] & UByte.MAX_VALUE) ^ ((bArr[(iMcol2 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr[(iMcol3 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr[(i7 >> 24) & 255] << 24)) ^ iArr[i6][0];
            int iMcol6 = mcol((((bArr[iMcol2 & 255] & UByte.MAX_VALUE) ^ ((bArr[(iMcol3 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr[(i7 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr[(iMcol >> 24) & 255] << 24)) ^ iArr[i6][1];
            int iMcol7 = mcol((((bArr[iMcol3 & 255] & UByte.MAX_VALUE) ^ ((bArr[(i7 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr[(iMcol >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr[(iMcol2 >> 24) & 255] << 24)) ^ iArr[i6][2];
            int iMcol8 = mcol((((bArr[i7 & 255] & UByte.MAX_VALUE) ^ ((bArr[(iMcol >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr[(iMcol2 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr[(iMcol3 >> 24) & 255] << 24));
            int i8 = i6 + 1;
            int i9 = iMcol8 ^ iArr[i6][3];
            i2 = iMcol6;
            i4 = i9;
            i = iMcol5;
            i3 = iMcol7;
            i5 = i8;
        }
        byte[] bArr2 = f1121S;
        int iMcol9 = mcol((((bArr2[i & 255] & UByte.MAX_VALUE) ^ ((bArr2[(i2 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr2[(i3 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr2[(i4 >> 24) & 255] << 24)) ^ iArr[i5][0];
        int iMcol10 = mcol((((bArr2[i2 & 255] & UByte.MAX_VALUE) ^ ((bArr2[(i3 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr2[(i4 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr2[(i >> 24) & 255] << 24)) ^ iArr[i5][1];
        int iMcol11 = mcol((((bArr2[i3 & 255] & UByte.MAX_VALUE) ^ ((bArr2[(i4 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr2[(i >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr2[(i2 >> 24) & 255] << 24)) ^ iArr[i5][2];
        int iMcol12 = mcol(((((bArr2[(i >> 8) & 255] & UByte.MAX_VALUE) << 8) ^ (bArr2[i4 & 255] & UByte.MAX_VALUE)) ^ ((bArr2[(i2 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr2[(i3 >> 24) & 255] << 24));
        int i10 = i5 + 1;
        int i11 = iMcol12 ^ iArr[i5][3];
        this.f1128C0 = iArr[i10][0] ^ ((((bArr2[iMcol9 & 255] & UByte.MAX_VALUE) ^ ((bArr2[(iMcol10 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr2[(iMcol11 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr2[(i11 >> 24) & 255] << 24));
        this.f1129C1 = ((((bArr2[iMcol10 & 255] & UByte.MAX_VALUE) ^ ((bArr2[(iMcol11 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr2[(i11 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr2[(iMcol9 >> 24) & 255] << 24)) ^ iArr[i10][1];
        this.f1130C2 = ((((bArr2[iMcol11 & 255] & UByte.MAX_VALUE) ^ ((bArr2[(i11 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr2[(iMcol9 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr2[(iMcol10 >> 24) & 255] << 24)) ^ iArr[i10][2];
        this.f1131C3 = iArr[i10][3] ^ ((((bArr2[i11 & 255] & UByte.MAX_VALUE) ^ ((bArr2[(iMcol9 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr2[(iMcol10 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr2[(iMcol11 >> 24) & 255] << 24));
    }

    private int[][] generateWorkingKey(byte[] bArr, boolean z) {
        int length = bArr.length;
        if (length < 16 || length > 32 || (length & 7) != 0) {
            throw new IllegalArgumentException("Key length not 128/192/256 bits.");
        }
        int i = length >>> 2;
        int i2 = i + 6;
        this.ROUNDS = i2;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, i2 + 1, 4);
        int i3 = 8;
        char c = 3;
        if (i == 4) {
            int iLittleEndianToInt = Pack.littleEndianToInt(bArr, 0);
            iArr[0][0] = iLittleEndianToInt;
            int iLittleEndianToInt2 = Pack.littleEndianToInt(bArr, 4);
            iArr[0][1] = iLittleEndianToInt2;
            int iLittleEndianToInt3 = Pack.littleEndianToInt(bArr, 8);
            iArr[0][2] = iLittleEndianToInt3;
            int iLittleEndianToInt4 = Pack.littleEndianToInt(bArr, 12);
            iArr[0][3] = iLittleEndianToInt4;
            for (int i4 = 1; i4 <= 10; i4++) {
                iLittleEndianToInt ^= subWord(shift(iLittleEndianToInt4, 8)) ^ rcon[i4 - 1];
                iArr[i4][0] = iLittleEndianToInt;
                iLittleEndianToInt2 ^= iLittleEndianToInt;
                iArr[i4][1] = iLittleEndianToInt2;
                iLittleEndianToInt3 ^= iLittleEndianToInt2;
                iArr[i4][2] = iLittleEndianToInt3;
                iLittleEndianToInt4 ^= iLittleEndianToInt3;
                iArr[i4][3] = iLittleEndianToInt4;
            }
        } else if (i == 6) {
            int iLittleEndianToInt5 = Pack.littleEndianToInt(bArr, 0);
            iArr[0][0] = iLittleEndianToInt5;
            int iLittleEndianToInt6 = Pack.littleEndianToInt(bArr, 4);
            iArr[0][1] = iLittleEndianToInt6;
            int iLittleEndianToInt7 = Pack.littleEndianToInt(bArr, 8);
            iArr[0][2] = iLittleEndianToInt7;
            int iLittleEndianToInt8 = Pack.littleEndianToInt(bArr, 12);
            iArr[0][3] = iLittleEndianToInt8;
            int iLittleEndianToInt9 = Pack.littleEndianToInt(bArr, 16);
            int iLittleEndianToInt10 = Pack.littleEndianToInt(bArr, 20);
            int i5 = 1;
            int i6 = 1;
            while (true) {
                iArr[i5][0] = iLittleEndianToInt9;
                iArr[i5][1] = iLittleEndianToInt10;
                int iSubWord = subWord(shift(iLittleEndianToInt10, 8)) ^ i6;
                int i7 = i6 << 1;
                int i8 = iLittleEndianToInt5 ^ iSubWord;
                iArr[i5][2] = i8;
                int i9 = iLittleEndianToInt6 ^ i8;
                iArr[i5][3] = i9;
                int i10 = iLittleEndianToInt7 ^ i9;
                int i11 = i5 + 1;
                iArr[i11][0] = i10;
                int i12 = iLittleEndianToInt8 ^ i10;
                iArr[i11][1] = i12;
                int i13 = iLittleEndianToInt9 ^ i12;
                iArr[i11][2] = i13;
                int i14 = iLittleEndianToInt10 ^ i13;
                iArr[i11][3] = i14;
                int iSubWord2 = subWord(shift(i14, 8)) ^ i7;
                i6 = i7 << 1;
                iLittleEndianToInt5 = i8 ^ iSubWord2;
                int i15 = i5 + 2;
                iArr[i15][0] = iLittleEndianToInt5;
                iLittleEndianToInt6 = i9 ^ iLittleEndianToInt5;
                iArr[i15][1] = iLittleEndianToInt6;
                iLittleEndianToInt7 = i10 ^ iLittleEndianToInt6;
                iArr[i15][2] = iLittleEndianToInt7;
                iLittleEndianToInt8 = i12 ^ iLittleEndianToInt7;
                iArr[i15][3] = iLittleEndianToInt8;
                i5 += 3;
                if (i5 >= 13) {
                    break;
                }
                iLittleEndianToInt9 = i13 ^ iLittleEndianToInt8;
                iLittleEndianToInt10 = i14 ^ iLittleEndianToInt9;
            }
        } else {
            if (i != 8) {
                throw new IllegalStateException("Should never get here");
            }
            int iLittleEndianToInt11 = Pack.littleEndianToInt(bArr, 0);
            iArr[0][0] = iLittleEndianToInt11;
            int iLittleEndianToInt12 = Pack.littleEndianToInt(bArr, 4);
            iArr[0][1] = iLittleEndianToInt12;
            int iLittleEndianToInt13 = Pack.littleEndianToInt(bArr, 8);
            iArr[0][2] = iLittleEndianToInt13;
            int iLittleEndianToInt14 = Pack.littleEndianToInt(bArr, 12);
            iArr[0][3] = iLittleEndianToInt14;
            int iLittleEndianToInt15 = Pack.littleEndianToInt(bArr, 16);
            iArr[1][0] = iLittleEndianToInt15;
            int iLittleEndianToInt16 = Pack.littleEndianToInt(bArr, 20);
            iArr[1][1] = iLittleEndianToInt16;
            int iLittleEndianToInt17 = Pack.littleEndianToInt(bArr, 24);
            iArr[1][2] = iLittleEndianToInt17;
            int iLittleEndianToInt18 = Pack.littleEndianToInt(bArr, 28);
            iArr[1][3] = iLittleEndianToInt18;
            int i16 = 2;
            int i17 = 1;
            while (true) {
                int iSubWord3 = subWord(shift(iLittleEndianToInt18, i3)) ^ i17;
                i17 <<= 1;
                iLittleEndianToInt11 ^= iSubWord3;
                iArr[i16][0] = iLittleEndianToInt11;
                iLittleEndianToInt12 ^= iLittleEndianToInt11;
                iArr[i16][1] = iLittleEndianToInt12;
                iLittleEndianToInt13 ^= iLittleEndianToInt12;
                iArr[i16][2] = iLittleEndianToInt13;
                iLittleEndianToInt14 ^= iLittleEndianToInt13;
                iArr[i16][c] = iLittleEndianToInt14;
                int i18 = i16 + 1;
                if (i18 >= 15) {
                    break;
                }
                iLittleEndianToInt15 ^= subWord(iLittleEndianToInt14);
                iArr[i18][0] = iLittleEndianToInt15;
                iLittleEndianToInt16 ^= iLittleEndianToInt15;
                iArr[i18][1] = iLittleEndianToInt16;
                iLittleEndianToInt17 ^= iLittleEndianToInt16;
                iArr[i18][2] = iLittleEndianToInt17;
                iLittleEndianToInt18 ^= iLittleEndianToInt17;
                iArr[i18][3] = iLittleEndianToInt18;
                i16 = i18 + 1;
                i3 = 8;
                c = 3;
            }
        }
        if (!z) {
            for (int i19 = 1; i19 < this.ROUNDS; i19++) {
                for (int i20 = 0; i20 < 4; i20++) {
                    iArr[i19][i20] = inv_mcol(iArr[i19][i20]);
                }
            }
        }
        return iArr;
    }

    private static int inv_mcol(int i) {
        int iShift = shift(i, 8) ^ i;
        int iFFmulX = i ^ FFmulX(iShift);
        int iFFmulX2 = iShift ^ FFmulX2(iFFmulX);
        return iFFmulX ^ (iFFmulX2 ^ shift(iFFmulX2, 16));
    }

    private static int mcol(int i) {
        int iShift = shift(i, 8);
        int i2 = i ^ iShift;
        return FFmulX(i2) ^ (iShift ^ shift(i2, 16));
    }

    private void packBlock(byte[] bArr, int i) {
        int i2 = i + 1;
        int i3 = this.f1128C0;
        bArr[i] = (byte) i3;
        int i4 = i2 + 1;
        bArr[i2] = (byte) (i3 >> 8);
        int i5 = i4 + 1;
        bArr[i4] = (byte) (i3 >> 16);
        int i6 = i5 + 1;
        bArr[i5] = (byte) (i3 >> 24);
        int i7 = i6 + 1;
        int i8 = this.f1129C1;
        bArr[i6] = (byte) i8;
        int i9 = i7 + 1;
        bArr[i7] = (byte) (i8 >> 8);
        int i10 = i9 + 1;
        bArr[i9] = (byte) (i8 >> 16);
        int i11 = i10 + 1;
        bArr[i10] = (byte) (i8 >> 24);
        int i12 = i11 + 1;
        int i13 = this.f1130C2;
        bArr[i11] = (byte) i13;
        int i14 = i12 + 1;
        bArr[i12] = (byte) (i13 >> 8);
        int i15 = i14 + 1;
        bArr[i14] = (byte) (i13 >> 16);
        int i16 = i15 + 1;
        bArr[i15] = (byte) (i13 >> 24);
        int i17 = i16 + 1;
        int i18 = this.f1131C3;
        bArr[i16] = (byte) i18;
        int i19 = i17 + 1;
        bArr[i17] = (byte) (i18 >> 8);
        bArr[i19] = (byte) (i18 >> 16);
        bArr[i19 + 1] = (byte) (i18 >> 24);
    }

    private static int shift(int i, int i2) {
        return (i << (-i2)) | (i >>> i2);
    }

    private static int subWord(int i) {
        byte[] bArr = f1121S;
        return (bArr[(i >> 24) & 255] << 24) | (bArr[i & 255] & UByte.MAX_VALUE) | ((bArr[(i >> 8) & 255] & UByte.MAX_VALUE) << 8) | ((bArr[(i >> 16) & 255] & UByte.MAX_VALUE) << 16);
    }

    private void unpackBlock(byte[] bArr, int i) {
        int i2 = i + 1;
        int i3 = bArr[i] & UByte.MAX_VALUE;
        this.f1128C0 = i3;
        int i4 = i2 + 1;
        int i5 = i3 | ((bArr[i2] & UByte.MAX_VALUE) << 8);
        this.f1128C0 = i5;
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & UByte.MAX_VALUE) << 16);
        this.f1128C0 = i7;
        int i8 = i6 + 1;
        this.f1128C0 = i7 | (bArr[i6] << 24);
        int i9 = i8 + 1;
        int i10 = bArr[i8] & UByte.MAX_VALUE;
        this.f1129C1 = i10;
        int i11 = i9 + 1;
        int i12 = ((bArr[i9] & UByte.MAX_VALUE) << 8) | i10;
        this.f1129C1 = i12;
        int i13 = i11 + 1;
        int i14 = i12 | ((bArr[i11] & UByte.MAX_VALUE) << 16);
        this.f1129C1 = i14;
        int i15 = i13 + 1;
        this.f1129C1 = i14 | (bArr[i13] << 24);
        int i16 = i15 + 1;
        int i17 = bArr[i15] & UByte.MAX_VALUE;
        this.f1130C2 = i17;
        int i18 = i16 + 1;
        int i19 = ((bArr[i16] & UByte.MAX_VALUE) << 8) | i17;
        this.f1130C2 = i19;
        int i20 = i18 + 1;
        int i21 = i19 | ((bArr[i18] & UByte.MAX_VALUE) << 16);
        this.f1130C2 = i21;
        int i22 = i20 + 1;
        this.f1130C2 = i21 | (bArr[i20] << 24);
        int i23 = i22 + 1;
        int i24 = bArr[i22] & UByte.MAX_VALUE;
        this.f1131C3 = i24;
        int i25 = i23 + 1;
        int i26 = ((bArr[i23] & UByte.MAX_VALUE) << 8) | i24;
        this.f1131C3 = i26;
        int i27 = i26 | ((bArr[i25] & UByte.MAX_VALUE) << 16);
        this.f1131C3 = i27;
        this.f1131C3 = (bArr[i25 + 1] << 24) | i27;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "AES";
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z, CipherParameters cipherParameters) {
        if (!(cipherParameters instanceof KeyParameter)) {
            throw new IllegalArgumentException("invalid parameter passed to AES init - " + cipherParameters.getClass().getName());
        }
        this.WorkingKey = generateWorkingKey(((KeyParameter) cipherParameters).getKey(), z);
        this.forEncryption = z;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
        if (this.WorkingKey == null) {
            throw new IllegalStateException("AES engine not initialised");
        }
        if (i + 16 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        if (i2 + 16 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        }
        boolean z = this.forEncryption;
        unpackBlock(bArr, i);
        int[][] iArr = this.WorkingKey;
        if (z) {
            encryptBlock(iArr);
        } else {
            decryptBlock(iArr);
        }
        packBlock(bArr2, i2);
        return 16;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }
}
