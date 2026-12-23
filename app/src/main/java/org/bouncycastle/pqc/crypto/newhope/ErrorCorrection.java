package org.bouncycastle.pqc.crypto.newhope;

import org.bouncycastle.util.Arrays;
import org.opencv.p029ml.DTrees;

/* JADX INFO: loaded from: classes3.dex */
class ErrorCorrection {
    ErrorCorrection() {
    }

    static short LDDecode(int i, int i2, int i3, int i4) {
        return (short) (((((m293g(i) + m293g(i2)) + m293g(i3)) + m293g(i4)) - 98312) >>> 31);
    }

    static int abs(int i) {
        int i2 = i >> 31;
        return (i ^ i2) - i2;
    }

    /* JADX INFO: renamed from: f */
    static int m292f(int[] iArr, int i, int i2, int i3) {
        int i4 = (i3 * 2730) >> 25;
        int i5 = i4 - ((12288 - (i3 - (i4 * 12289))) >> 31);
        iArr[i] = (i5 >> 1) + (i5 & 1);
        int i6 = i5 - 1;
        iArr[i2] = (i6 >> 1) + (i6 & 1);
        return abs(i3 - ((iArr[i] * 2) * 12289));
    }

    /* JADX INFO: renamed from: g */
    static int m293g(int i) {
        int i2 = (i * 2730) >> 27;
        int i3 = i2 - ((49155 - (i - (49156 * i2))) >> 31);
        return abs((((i3 >> 1) + (i3 & 1)) * 98312) - i);
    }

    static void helpRec(short[] sArr, short[] sArr2, byte[] bArr, byte b) {
        short s = 8;
        byte[] bArr2 = new byte[8];
        bArr2[0] = b;
        byte[] bArr3 = new byte[32];
        ChaCha20.process(bArr, bArr2, bArr3, 0, 32);
        int[] iArr = new int[8];
        int[] iArr2 = new int[4];
        int i = 0;
        while (i < 256) {
            int i2 = i + 0;
            int i3 = ((bArr3[i >>> 3] >>> (i & 7)) & 1) * 4;
            int i4 = i + 256;
            int i5 = i + 512;
            int iM292f = m292f(iArr, 0, 4, (sArr2[i2] * s) + i3) + m292f(iArr, 1, 5, (sArr2[i4] * s) + i3) + m292f(iArr, 2, 6, (sArr2[i5] * s) + i3);
            int i6 = i + DTrees.PREDICT_MASK;
            int iM292f2 = (24577 - (iM292f + m292f(iArr, 3, 7, (sArr2[i6] * 8) + i3))) >> 31;
            int i7 = ~iM292f2;
            iArr2[0] = (i7 & iArr[0]) ^ (iM292f2 & iArr[4]);
            iArr2[1] = (i7 & iArr[1]) ^ (iM292f2 & iArr[5]);
            iArr2[2] = (i7 & iArr[2]) ^ (iM292f2 & iArr[6]);
            iArr2[3] = (i7 & iArr[3]) ^ (iArr[7] & iM292f2);
            sArr[i2] = (short) ((iArr2[0] - iArr2[3]) & 3);
            sArr[i4] = (short) ((iArr2[1] - iArr2[3]) & 3);
            sArr[i5] = (short) ((iArr2[2] - iArr2[3]) & 3);
            sArr[i6] = (short) (3 & ((-iM292f2) + (iArr2[3] * 2)));
            i++;
            s = 8;
        }
    }

    static void rec(byte[] bArr, short[] sArr, short[] sArr2) {
        Arrays.fill(bArr, (byte) 0);
        int[] iArr = new int[4];
        for (int i = 0; i < 256; i++) {
            int i2 = i + 0;
            int i3 = (sArr[i2] * 8) + 196624;
            int i4 = sArr2[i2] * 2;
            int i5 = i + DTrees.PREDICT_MASK;
            iArr[0] = i3 - ((i4 + sArr2[i5]) * 12289);
            int i6 = i + 256;
            iArr[1] = ((sArr[i6] * 8) + 196624) - (((sArr2[i6] * 2) + sArr2[i5]) * 12289);
            int i7 = i + 512;
            iArr[2] = ((sArr[i7] * 8) + 196624) - (((sArr2[i7] * 2) + sArr2[i5]) * 12289);
            iArr[3] = ((sArr[i5] * 8) + 196624) - (sArr2[i5] * 12289);
            int i8 = i >>> 3;
            bArr[i8] = (byte) ((LDDecode(iArr[0], iArr[1], iArr[2], iArr[3]) << (i & 7)) | bArr[i8]);
        }
    }
}
