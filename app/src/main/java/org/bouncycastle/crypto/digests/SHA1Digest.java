package org.bouncycastle.crypto.digests;

import kotlin.UByte;
import org.bouncycastle.util.Memoable;
import org.bouncycastle.util.Pack;

/* JADX INFO: loaded from: classes2.dex */
public class SHA1Digest extends GeneralDigest implements EncodableDigest {
    private static final int DIGEST_LENGTH = 20;

    /* JADX INFO: renamed from: Y1 */
    private static final int f1042Y1 = 1518500249;

    /* JADX INFO: renamed from: Y2 */
    private static final int f1043Y2 = 1859775393;

    /* JADX INFO: renamed from: Y3 */
    private static final int f1044Y3 = -1894007588;

    /* JADX INFO: renamed from: Y4 */
    private static final int f1045Y4 = -899497514;

    /* JADX INFO: renamed from: H1 */
    private int f1046H1;

    /* JADX INFO: renamed from: H2 */
    private int f1047H2;

    /* JADX INFO: renamed from: H3 */
    private int f1048H3;

    /* JADX INFO: renamed from: H4 */
    private int f1049H4;

    /* JADX INFO: renamed from: H5 */
    private int f1050H5;

    /* JADX INFO: renamed from: X */
    private int[] f1051X;
    private int xOff;

    public SHA1Digest() {
        this.f1051X = new int[80];
        reset();
    }

    public SHA1Digest(SHA1Digest sHA1Digest) {
        super(sHA1Digest);
        this.f1051X = new int[80];
        copyIn(sHA1Digest);
    }

    public SHA1Digest(byte[] bArr) {
        super(bArr);
        this.f1051X = new int[80];
        this.f1046H1 = Pack.bigEndianToInt(bArr, 16);
        this.f1047H2 = Pack.bigEndianToInt(bArr, 20);
        this.f1048H3 = Pack.bigEndianToInt(bArr, 24);
        this.f1049H4 = Pack.bigEndianToInt(bArr, 28);
        this.f1050H5 = Pack.bigEndianToInt(bArr, 32);
        this.xOff = Pack.bigEndianToInt(bArr, 36);
        for (int i = 0; i != this.xOff; i++) {
            this.f1051X[i] = Pack.bigEndianToInt(bArr, (i * 4) + 40);
        }
    }

    private void copyIn(SHA1Digest sHA1Digest) {
        this.f1046H1 = sHA1Digest.f1046H1;
        this.f1047H2 = sHA1Digest.f1047H2;
        this.f1048H3 = sHA1Digest.f1048H3;
        this.f1049H4 = sHA1Digest.f1049H4;
        this.f1050H5 = sHA1Digest.f1050H5;
        int[] iArr = sHA1Digest.f1051X;
        System.arraycopy(iArr, 0, this.f1051X, 0, iArr.length);
        this.xOff = sHA1Digest.xOff;
    }

    /* JADX INFO: renamed from: f */
    private int m232f(int i, int i2, int i3) {
        return ((~i) & i3) | (i2 & i);
    }

    /* JADX INFO: renamed from: g */
    private int m233g(int i, int i2, int i3) {
        return (i & i3) | (i & i2) | (i2 & i3);
    }

    /* JADX INFO: renamed from: h */
    private int m234h(int i, int i2, int i3) {
        return (i ^ i2) ^ i3;
    }

    @Override // org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new SHA1Digest(this);
    }

    @Override // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i) {
        finish();
        Pack.intToBigEndian(this.f1046H1, bArr, i);
        Pack.intToBigEndian(this.f1047H2, bArr, i + 4);
        Pack.intToBigEndian(this.f1048H3, bArr, i + 8);
        Pack.intToBigEndian(this.f1049H4, bArr, i + 12);
        Pack.intToBigEndian(this.f1050H5, bArr, i + 16);
        reset();
        return 20;
    }

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "SHA-1";
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 20;
    }

    @Override // org.bouncycastle.crypto.digests.EncodableDigest
    public byte[] getEncodedState() {
        byte[] bArr = new byte[(this.xOff * 4) + 40];
        super.populateState(bArr);
        Pack.intToBigEndian(this.f1046H1, bArr, 16);
        Pack.intToBigEndian(this.f1047H2, bArr, 20);
        Pack.intToBigEndian(this.f1048H3, bArr, 24);
        Pack.intToBigEndian(this.f1049H4, bArr, 28);
        Pack.intToBigEndian(this.f1050H5, bArr, 32);
        Pack.intToBigEndian(this.xOff, bArr, 36);
        for (int i = 0; i != this.xOff; i++) {
            Pack.intToBigEndian(this.f1051X[i], bArr, (i * 4) + 40);
        }
        return bArr;
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processBlock() {
        for (int i = 16; i < 80; i++) {
            int[] iArr = this.f1051X;
            int i2 = ((iArr[i - 3] ^ iArr[i - 8]) ^ iArr[i - 14]) ^ iArr[i - 16];
            iArr[i] = (i2 >>> 31) | (i2 << 1);
        }
        int iM234h = this.f1046H1;
        int iM234h2 = this.f1047H2;
        int i3 = this.f1048H3;
        int i4 = this.f1049H4;
        int i5 = this.f1050H5;
        int i6 = 0;
        int i7 = 0;
        while (i6 < 4) {
            int i8 = i7 + 1;
            int iM232f = i5 + ((iM234h << 5) | (iM234h >>> 27)) + m232f(iM234h2, i3, i4) + this.f1051X[i7] + f1042Y1;
            int i9 = (iM234h2 >>> 2) | (iM234h2 << 30);
            int i10 = i8 + 1;
            int iM232f2 = i4 + ((iM232f << 5) | (iM232f >>> 27)) + m232f(iM234h, i9, i3) + this.f1051X[i8] + f1042Y1;
            int i11 = (iM234h >>> 2) | (iM234h << 30);
            int i12 = i10 + 1;
            int iM232f3 = i3 + ((iM232f2 << 5) | (iM232f2 >>> 27)) + m232f(iM232f, i11, i9) + this.f1051X[i10] + f1042Y1;
            i5 = (iM232f >>> 2) | (iM232f << 30);
            int i13 = i12 + 1;
            iM234h2 = i9 + ((iM232f3 << 5) | (iM232f3 >>> 27)) + m232f(iM232f2, i5, i11) + this.f1051X[i12] + f1042Y1;
            i4 = (iM232f2 >>> 2) | (iM232f2 << 30);
            iM234h = i11 + ((iM234h2 << 5) | (iM234h2 >>> 27)) + m232f(iM232f3, i4, i5) + this.f1051X[i13] + f1042Y1;
            i3 = (iM232f3 >>> 2) | (iM232f3 << 30);
            i6++;
            i7 = i13 + 1;
        }
        int i14 = 0;
        while (i14 < 4) {
            int i15 = i7 + 1;
            int iM234h3 = i5 + ((iM234h << 5) | (iM234h >>> 27)) + m234h(iM234h2, i3, i4) + this.f1051X[i7] + f1043Y2;
            int i16 = (iM234h2 >>> 2) | (iM234h2 << 30);
            int i17 = i15 + 1;
            int iM234h4 = i4 + ((iM234h3 << 5) | (iM234h3 >>> 27)) + m234h(iM234h, i16, i3) + this.f1051X[i15] + f1043Y2;
            int i18 = (iM234h >>> 2) | (iM234h << 30);
            int i19 = i17 + 1;
            int iM234h5 = i3 + ((iM234h4 << 5) | (iM234h4 >>> 27)) + m234h(iM234h3, i18, i16) + this.f1051X[i17] + f1043Y2;
            i5 = (iM234h3 >>> 2) | (iM234h3 << 30);
            int i20 = i19 + 1;
            iM234h2 = i16 + ((iM234h5 << 5) | (iM234h5 >>> 27)) + m234h(iM234h4, i5, i18) + this.f1051X[i19] + f1043Y2;
            i4 = (iM234h4 >>> 2) | (iM234h4 << 30);
            iM234h = i18 + ((iM234h2 << 5) | (iM234h2 >>> 27)) + m234h(iM234h5, i4, i5) + this.f1051X[i20] + f1043Y2;
            i3 = (iM234h5 >>> 2) | (iM234h5 << 30);
            i14++;
            i7 = i20 + 1;
        }
        int i21 = 0;
        while (i21 < 4) {
            int i22 = i7 + 1;
            int iM233g = i5 + ((iM234h << 5) | (iM234h >>> 27)) + m233g(iM234h2, i3, i4) + this.f1051X[i7] + f1044Y3;
            int i23 = (iM234h2 >>> 2) | (iM234h2 << 30);
            int i24 = i22 + 1;
            int iM233g2 = i4 + ((iM233g << 5) | (iM233g >>> 27)) + m233g(iM234h, i23, i3) + this.f1051X[i22] + f1044Y3;
            int i25 = (iM234h >>> 2) | (iM234h << 30);
            int i26 = i24 + 1;
            int iM233g3 = i3 + ((iM233g2 << 5) | (iM233g2 >>> 27)) + m233g(iM233g, i25, i23) + this.f1051X[i24] + f1044Y3;
            i5 = (iM233g >>> 2) | (iM233g << 30);
            int i27 = i26 + 1;
            iM234h2 = i23 + ((iM233g3 << 5) | (iM233g3 >>> 27)) + m233g(iM233g2, i5, i25) + this.f1051X[i26] + f1044Y3;
            i4 = (iM233g2 >>> 2) | (iM233g2 << 30);
            iM234h = i25 + ((iM234h2 << 5) | (iM234h2 >>> 27)) + m233g(iM233g3, i4, i5) + this.f1051X[i27] + f1044Y3;
            i3 = (iM233g3 >>> 2) | (iM233g3 << 30);
            i21++;
            i7 = i27 + 1;
        }
        int i28 = 0;
        while (i28 <= 3) {
            int i29 = i7 + 1;
            int iM234h6 = i5 + ((iM234h << 5) | (iM234h >>> 27)) + m234h(iM234h2, i3, i4) + this.f1051X[i7] + f1045Y4;
            int i30 = (iM234h2 >>> 2) | (iM234h2 << 30);
            int i31 = i29 + 1;
            int iM234h7 = i4 + ((iM234h6 << 5) | (iM234h6 >>> 27)) + m234h(iM234h, i30, i3) + this.f1051X[i29] + f1045Y4;
            int i32 = (iM234h >>> 2) | (iM234h << 30);
            int i33 = i31 + 1;
            int iM234h8 = i3 + ((iM234h7 << 5) | (iM234h7 >>> 27)) + m234h(iM234h6, i32, i30) + this.f1051X[i31] + f1045Y4;
            i5 = (iM234h6 >>> 2) | (iM234h6 << 30);
            int i34 = i33 + 1;
            iM234h2 = i30 + ((iM234h8 << 5) | (iM234h8 >>> 27)) + m234h(iM234h7, i5, i32) + this.f1051X[i33] + f1045Y4;
            i4 = (iM234h7 >>> 2) | (iM234h7 << 30);
            iM234h = i32 + ((iM234h2 << 5) | (iM234h2 >>> 27)) + m234h(iM234h8, i4, i5) + this.f1051X[i34] + f1045Y4;
            i3 = (iM234h8 >>> 2) | (iM234h8 << 30);
            i28++;
            i7 = i34 + 1;
        }
        this.f1046H1 += iM234h;
        this.f1047H2 += iM234h2;
        this.f1048H3 += i3;
        this.f1049H4 += i4;
        this.f1050H5 += i5;
        this.xOff = 0;
        for (int i35 = 0; i35 < 16; i35++) {
            this.f1051X[i35] = 0;
        }
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processLength(long j) {
        if (this.xOff > 14) {
            processBlock();
        }
        int[] iArr = this.f1051X;
        iArr[14] = (int) (j >>> 32);
        iArr[15] = (int) j;
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processWord(byte[] bArr, int i) {
        int i2 = bArr[i] << 24;
        int i3 = i + 1;
        int i4 = i2 | ((bArr[i3] & UByte.MAX_VALUE) << 16);
        int i5 = i3 + 1;
        int i6 = (bArr[i5 + 1] & UByte.MAX_VALUE) | i4 | ((bArr[i5] & UByte.MAX_VALUE) << 8);
        int[] iArr = this.f1051X;
        int i7 = this.xOff;
        iArr[i7] = i6;
        int i8 = i7 + 1;
        this.xOff = i8;
        if (i8 == 16) {
            processBlock();
        }
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest, org.bouncycastle.crypto.Digest
    public void reset() {
        super.reset();
        this.f1046H1 = 1732584193;
        this.f1047H2 = -271733879;
        this.f1048H3 = -1732584194;
        this.f1049H4 = 271733878;
        this.f1050H5 = -1009589776;
        this.xOff = 0;
        int i = 0;
        while (true) {
            int[] iArr = this.f1051X;
            if (i == iArr.length) {
                return;
            }
            iArr[i] = 0;
            i++;
        }
    }

    @Override // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable) {
        SHA1Digest sHA1Digest = (SHA1Digest) memoable;
        super.copyIn((GeneralDigest) sHA1Digest);
        copyIn(sHA1Digest);
    }
}
