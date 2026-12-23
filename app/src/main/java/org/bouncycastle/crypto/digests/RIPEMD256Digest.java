package org.bouncycastle.crypto.digests;

import kotlin.UByte;
import org.bouncycastle.util.Memoable;

/* JADX INFO: loaded from: classes2.dex */
public class RIPEMD256Digest extends GeneralDigest {
    private static final int DIGEST_LENGTH = 32;

    /* JADX INFO: renamed from: H0 */
    private int f1022H0;

    /* JADX INFO: renamed from: H1 */
    private int f1023H1;

    /* JADX INFO: renamed from: H2 */
    private int f1024H2;

    /* JADX INFO: renamed from: H3 */
    private int f1025H3;

    /* JADX INFO: renamed from: H4 */
    private int f1026H4;

    /* JADX INFO: renamed from: H5 */
    private int f1027H5;

    /* JADX INFO: renamed from: H6 */
    private int f1028H6;

    /* JADX INFO: renamed from: H7 */
    private int f1029H7;

    /* JADX INFO: renamed from: X */
    private int[] f1030X;
    private int xOff;

    public RIPEMD256Digest() {
        this.f1030X = new int[16];
        reset();
    }

    public RIPEMD256Digest(RIPEMD256Digest rIPEMD256Digest) {
        super(rIPEMD256Digest);
        this.f1030X = new int[16];
        copyIn(rIPEMD256Digest);
    }

    /* JADX INFO: renamed from: F1 */
    private int m217F1(int i, int i2, int i3, int i4, int i5, int i6) {
        return m221RL(i + m222f1(i2, i3, i4) + i5, i6);
    }

    /* JADX INFO: renamed from: F2 */
    private int m218F2(int i, int i2, int i3, int i4, int i5, int i6) {
        return m221RL(i + m223f2(i2, i3, i4) + i5 + 1518500249, i6);
    }

    /* JADX INFO: renamed from: F3 */
    private int m219F3(int i, int i2, int i3, int i4, int i5, int i6) {
        return m221RL(i + m224f3(i2, i3, i4) + i5 + 1859775393, i6);
    }

    /* JADX INFO: renamed from: F4 */
    private int m220F4(int i, int i2, int i3, int i4, int i5, int i6) {
        return m221RL(((i + m225f4(i2, i3, i4)) + i5) - 1894007588, i6);
    }

    private int FF1(int i, int i2, int i3, int i4, int i5, int i6) {
        return m221RL(i + m222f1(i2, i3, i4) + i5, i6);
    }

    private int FF2(int i, int i2, int i3, int i4, int i5, int i6) {
        return m221RL(i + m223f2(i2, i3, i4) + i5 + 1836072691, i6);
    }

    private int FF3(int i, int i2, int i3, int i4, int i5, int i6) {
        return m221RL(i + m224f3(i2, i3, i4) + i5 + 1548603684, i6);
    }

    private int FF4(int i, int i2, int i3, int i4, int i5, int i6) {
        return m221RL(i + m225f4(i2, i3, i4) + i5 + 1352829926, i6);
    }

    /* JADX INFO: renamed from: RL */
    private int m221RL(int i, int i2) {
        return (i >>> (32 - i2)) | (i << i2);
    }

    private void copyIn(RIPEMD256Digest rIPEMD256Digest) {
        super.copyIn((GeneralDigest) rIPEMD256Digest);
        this.f1022H0 = rIPEMD256Digest.f1022H0;
        this.f1023H1 = rIPEMD256Digest.f1023H1;
        this.f1024H2 = rIPEMD256Digest.f1024H2;
        this.f1025H3 = rIPEMD256Digest.f1025H3;
        this.f1026H4 = rIPEMD256Digest.f1026H4;
        this.f1027H5 = rIPEMD256Digest.f1027H5;
        this.f1028H6 = rIPEMD256Digest.f1028H6;
        this.f1029H7 = rIPEMD256Digest.f1029H7;
        int[] iArr = rIPEMD256Digest.f1030X;
        System.arraycopy(iArr, 0, this.f1030X, 0, iArr.length);
        this.xOff = rIPEMD256Digest.xOff;
    }

    /* JADX INFO: renamed from: f1 */
    private int m222f1(int i, int i2, int i3) {
        return (i ^ i2) ^ i3;
    }

    /* JADX INFO: renamed from: f2 */
    private int m223f2(int i, int i2, int i3) {
        return ((~i) & i3) | (i2 & i);
    }

    /* JADX INFO: renamed from: f3 */
    private int m224f3(int i, int i2, int i3) {
        return (i | (~i2)) ^ i3;
    }

    /* JADX INFO: renamed from: f4 */
    private int m225f4(int i, int i2, int i3) {
        return (i & i3) | (i2 & (~i3));
    }

    private void unpackWord(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >>> 8);
        bArr[i2 + 2] = (byte) (i >>> 16);
        bArr[i2 + 3] = (byte) (i >>> 24);
    }

    @Override // org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new RIPEMD256Digest(this);
    }

    @Override // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i) {
        finish();
        unpackWord(this.f1022H0, bArr, i);
        unpackWord(this.f1023H1, bArr, i + 4);
        unpackWord(this.f1024H2, bArr, i + 8);
        unpackWord(this.f1025H3, bArr, i + 12);
        unpackWord(this.f1026H4, bArr, i + 16);
        unpackWord(this.f1027H5, bArr, i + 20);
        unpackWord(this.f1028H6, bArr, i + 24);
        unpackWord(this.f1029H7, bArr, i + 28);
        reset();
        return 32;
    }

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "RIPEMD256";
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 32;
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processBlock() {
        int i = this.f1022H0;
        int i2 = this.f1023H1;
        int i3 = this.f1024H2;
        int i4 = this.f1025H3;
        int i5 = this.f1026H4;
        int i6 = this.f1027H5;
        int i7 = this.f1028H6;
        int i8 = this.f1029H7;
        int iM217F1 = m217F1(i, i2, i3, i4, this.f1030X[0], 11);
        int iM217F2 = m217F1(i4, iM217F1, i2, i3, this.f1030X[1], 14);
        int iM217F3 = m217F1(i3, iM217F2, iM217F1, i2, this.f1030X[2], 15);
        int iM217F4 = m217F1(i2, iM217F3, iM217F2, iM217F1, this.f1030X[3], 12);
        int iM217F5 = m217F1(iM217F1, iM217F4, iM217F3, iM217F2, this.f1030X[4], 5);
        int iM217F6 = m217F1(iM217F2, iM217F5, iM217F4, iM217F3, this.f1030X[5], 8);
        int iM217F7 = m217F1(iM217F3, iM217F6, iM217F5, iM217F4, this.f1030X[6], 7);
        int iM217F8 = m217F1(iM217F4, iM217F7, iM217F6, iM217F5, this.f1030X[7], 9);
        int iM217F9 = m217F1(iM217F5, iM217F8, iM217F7, iM217F6, this.f1030X[8], 11);
        int iM217F10 = m217F1(iM217F6, iM217F9, iM217F8, iM217F7, this.f1030X[9], 13);
        int iM217F11 = m217F1(iM217F7, iM217F10, iM217F9, iM217F8, this.f1030X[10], 14);
        int iM217F12 = m217F1(iM217F8, iM217F11, iM217F10, iM217F9, this.f1030X[11], 15);
        int iM217F13 = m217F1(iM217F9, iM217F12, iM217F11, iM217F10, this.f1030X[12], 6);
        int iM217F14 = m217F1(iM217F10, iM217F13, iM217F12, iM217F11, this.f1030X[13], 7);
        int iM217F15 = m217F1(iM217F11, iM217F14, iM217F13, iM217F12, this.f1030X[14], 9);
        int iM217F16 = m217F1(iM217F12, iM217F15, iM217F14, iM217F13, this.f1030X[15], 8);
        int iFF4 = FF4(i5, i6, i7, i8, this.f1030X[5], 8);
        int iFF5 = FF4(i8, iFF4, i6, i7, this.f1030X[14], 9);
        int iFF6 = FF4(i7, iFF5, iFF4, i6, this.f1030X[7], 9);
        int iFF7 = FF4(i6, iFF6, iFF5, iFF4, this.f1030X[0], 11);
        int iFF8 = FF4(iFF4, iFF7, iFF6, iFF5, this.f1030X[9], 13);
        int iFF9 = FF4(iFF5, iFF8, iFF7, iFF6, this.f1030X[2], 15);
        int iFF10 = FF4(iFF6, iFF9, iFF8, iFF7, this.f1030X[11], 15);
        int iFF11 = FF4(iFF7, iFF10, iFF9, iFF8, this.f1030X[4], 5);
        int iFF12 = FF4(iFF8, iFF11, iFF10, iFF9, this.f1030X[13], 7);
        int iFF13 = FF4(iFF9, iFF12, iFF11, iFF10, this.f1030X[6], 7);
        int iFF14 = FF4(iFF10, iFF13, iFF12, iFF11, this.f1030X[15], 8);
        int iFF15 = FF4(iFF11, iFF14, iFF13, iFF12, this.f1030X[8], 11);
        int iFF16 = FF4(iFF12, iFF15, iFF14, iFF13, this.f1030X[1], 14);
        int iFF17 = FF4(iFF13, iFF16, iFF15, iFF14, this.f1030X[10], 14);
        int iFF18 = FF4(iFF14, iFF17, iFF16, iFF15, this.f1030X[3], 12);
        int iFF19 = FF4(iFF15, iFF18, iFF17, iFF16, this.f1030X[12], 6);
        int iM218F2 = m218F2(iFF16, iM217F16, iM217F15, iM217F14, this.f1030X[7], 7);
        int iM218F3 = m218F2(iM217F14, iM218F2, iM217F16, iM217F15, this.f1030X[4], 6);
        int iM218F4 = m218F2(iM217F15, iM218F3, iM218F2, iM217F16, this.f1030X[13], 8);
        int iM218F5 = m218F2(iM217F16, iM218F4, iM218F3, iM218F2, this.f1030X[1], 13);
        int iM218F6 = m218F2(iM218F2, iM218F5, iM218F4, iM218F3, this.f1030X[10], 11);
        int iM218F7 = m218F2(iM218F3, iM218F6, iM218F5, iM218F4, this.f1030X[6], 9);
        int iM218F8 = m218F2(iM218F4, iM218F7, iM218F6, iM218F5, this.f1030X[15], 7);
        int iM218F9 = m218F2(iM218F5, iM218F8, iM218F7, iM218F6, this.f1030X[3], 15);
        int iM218F10 = m218F2(iM218F6, iM218F9, iM218F8, iM218F7, this.f1030X[12], 7);
        int iM218F11 = m218F2(iM218F7, iM218F10, iM218F9, iM218F8, this.f1030X[0], 12);
        int iM218F12 = m218F2(iM218F8, iM218F11, iM218F10, iM218F9, this.f1030X[9], 15);
        int iM218F13 = m218F2(iM218F9, iM218F12, iM218F11, iM218F10, this.f1030X[5], 9);
        int iM218F14 = m218F2(iM218F10, iM218F13, iM218F12, iM218F11, this.f1030X[2], 11);
        int iM218F15 = m218F2(iM218F11, iM218F14, iM218F13, iM218F12, this.f1030X[14], 7);
        int iM218F16 = m218F2(iM218F12, iM218F15, iM218F14, iM218F13, this.f1030X[11], 13);
        int iM218F17 = m218F2(iM218F13, iM218F16, iM218F15, iM218F14, this.f1030X[8], 12);
        int iFF3 = FF3(iM217F13, iFF19, iFF18, iFF17, this.f1030X[6], 9);
        int iFF20 = FF3(iFF17, iFF3, iFF19, iFF18, this.f1030X[11], 13);
        int iFF21 = FF3(iFF18, iFF20, iFF3, iFF19, this.f1030X[3], 15);
        int iFF22 = FF3(iFF19, iFF21, iFF20, iFF3, this.f1030X[7], 7);
        int iFF23 = FF3(iFF3, iFF22, iFF21, iFF20, this.f1030X[0], 12);
        int iFF24 = FF3(iFF20, iFF23, iFF22, iFF21, this.f1030X[13], 8);
        int iFF25 = FF3(iFF21, iFF24, iFF23, iFF22, this.f1030X[5], 9);
        int iFF26 = FF3(iFF22, iFF25, iFF24, iFF23, this.f1030X[10], 11);
        int iFF27 = FF3(iFF23, iFF26, iFF25, iFF24, this.f1030X[14], 7);
        int iFF28 = FF3(iFF24, iFF27, iFF26, iFF25, this.f1030X[15], 7);
        int iFF29 = FF3(iFF25, iFF28, iFF27, iFF26, this.f1030X[8], 12);
        int iFF30 = FF3(iFF26, iFF29, iFF28, iFF27, this.f1030X[12], 7);
        int iFF31 = FF3(iFF27, iFF30, iFF29, iFF28, this.f1030X[4], 6);
        int iFF32 = FF3(iFF28, iFF31, iFF30, iFF29, this.f1030X[9], 15);
        int iFF33 = FF3(iFF29, iFF32, iFF31, iFF30, this.f1030X[1], 13);
        int iFF34 = FF3(iFF30, iFF33, iFF32, iFF31, this.f1030X[2], 11);
        int iM219F3 = m219F3(iM218F14, iFF34, iM218F16, iM218F15, this.f1030X[3], 11);
        int iM219F4 = m219F3(iM218F15, iM219F3, iFF34, iM218F16, this.f1030X[10], 13);
        int iM219F5 = m219F3(iM218F16, iM219F4, iM219F3, iFF34, this.f1030X[14], 6);
        int iM219F6 = m219F3(iFF34, iM219F5, iM219F4, iM219F3, this.f1030X[4], 7);
        int iM219F7 = m219F3(iM219F3, iM219F6, iM219F5, iM219F4, this.f1030X[9], 14);
        int iM219F8 = m219F3(iM219F4, iM219F7, iM219F6, iM219F5, this.f1030X[15], 9);
        int iM219F9 = m219F3(iM219F5, iM219F8, iM219F7, iM219F6, this.f1030X[8], 13);
        int iM219F10 = m219F3(iM219F6, iM219F9, iM219F8, iM219F7, this.f1030X[1], 15);
        int iM219F11 = m219F3(iM219F7, iM219F10, iM219F9, iM219F8, this.f1030X[2], 14);
        int iM219F12 = m219F3(iM219F8, iM219F11, iM219F10, iM219F9, this.f1030X[7], 8);
        int iM219F13 = m219F3(iM219F9, iM219F12, iM219F11, iM219F10, this.f1030X[0], 13);
        int iM219F14 = m219F3(iM219F10, iM219F13, iM219F12, iM219F11, this.f1030X[6], 6);
        int iM219F15 = m219F3(iM219F11, iM219F14, iM219F13, iM219F12, this.f1030X[13], 5);
        int iM219F16 = m219F3(iM219F12, iM219F15, iM219F14, iM219F13, this.f1030X[11], 12);
        int iM219F17 = m219F3(iM219F13, iM219F16, iM219F15, iM219F14, this.f1030X[5], 7);
        int iM219F18 = m219F3(iM219F14, iM219F17, iM219F16, iM219F15, this.f1030X[12], 5);
        int iFF2 = FF2(iFF31, iM218F17, iFF33, iFF32, this.f1030X[15], 9);
        int iFF35 = FF2(iFF32, iFF2, iM218F17, iFF33, this.f1030X[5], 7);
        int iFF36 = FF2(iFF33, iFF35, iFF2, iM218F17, this.f1030X[1], 15);
        int iFF37 = FF2(iM218F17, iFF36, iFF35, iFF2, this.f1030X[3], 11);
        int iFF38 = FF2(iFF2, iFF37, iFF36, iFF35, this.f1030X[7], 8);
        int iFF39 = FF2(iFF35, iFF38, iFF37, iFF36, this.f1030X[14], 6);
        int iFF40 = FF2(iFF36, iFF39, iFF38, iFF37, this.f1030X[6], 6);
        int iFF41 = FF2(iFF37, iFF40, iFF39, iFF38, this.f1030X[9], 14);
        int iFF42 = FF2(iFF38, iFF41, iFF40, iFF39, this.f1030X[11], 12);
        int iFF43 = FF2(iFF39, iFF42, iFF41, iFF40, this.f1030X[8], 13);
        int iFF44 = FF2(iFF40, iFF43, iFF42, iFF41, this.f1030X[12], 5);
        int iFF45 = FF2(iFF41, iFF44, iFF43, iFF42, this.f1030X[2], 14);
        int iFF46 = FF2(iFF42, iFF45, iFF44, iFF43, this.f1030X[10], 13);
        int iFF47 = FF2(iFF43, iFF46, iFF45, iFF44, this.f1030X[0], 13);
        int iFF48 = FF2(iFF44, iFF47, iFF46, iFF45, this.f1030X[4], 7);
        int iFF49 = FF2(iFF45, iFF48, iFF47, iFF46, this.f1030X[13], 5);
        int iM220F4 = m220F4(iM219F15, iM219F18, iFF48, iM219F16, this.f1030X[1], 11);
        int iM220F5 = m220F4(iM219F16, iM220F4, iM219F18, iFF48, this.f1030X[9], 12);
        int iM220F6 = m220F4(iFF48, iM220F5, iM220F4, iM219F18, this.f1030X[11], 14);
        int iM220F7 = m220F4(iM219F18, iM220F6, iM220F5, iM220F4, this.f1030X[10], 15);
        int iM220F8 = m220F4(iM220F4, iM220F7, iM220F6, iM220F5, this.f1030X[0], 14);
        int iM220F9 = m220F4(iM220F5, iM220F8, iM220F7, iM220F6, this.f1030X[8], 15);
        int iM220F10 = m220F4(iM220F6, iM220F9, iM220F8, iM220F7, this.f1030X[12], 9);
        int iM220F11 = m220F4(iM220F7, iM220F10, iM220F9, iM220F8, this.f1030X[4], 8);
        int iM220F12 = m220F4(iM220F8, iM220F11, iM220F10, iM220F9, this.f1030X[13], 9);
        int iM220F13 = m220F4(iM220F9, iM220F12, iM220F11, iM220F10, this.f1030X[3], 14);
        int iM220F14 = m220F4(iM220F10, iM220F13, iM220F12, iM220F11, this.f1030X[7], 5);
        int iM220F15 = m220F4(iM220F11, iM220F14, iM220F13, iM220F12, this.f1030X[15], 6);
        int iM220F16 = m220F4(iM220F12, iM220F15, iM220F14, iM220F13, this.f1030X[14], 8);
        int iM220F17 = m220F4(iM220F13, iM220F16, iM220F15, iM220F14, this.f1030X[5], 6);
        int iM220F18 = m220F4(iM220F14, iM220F17, iM220F16, iM220F15, this.f1030X[6], 5);
        int iM220F19 = m220F4(iM220F15, iM220F18, iM220F17, iM220F16, this.f1030X[2], 12);
        int iFF1 = FF1(iFF46, iFF49, iM219F17, iFF47, this.f1030X[8], 15);
        int iFF50 = FF1(iFF47, iFF1, iFF49, iM219F17, this.f1030X[6], 5);
        int iFF51 = FF1(iM219F17, iFF50, iFF1, iFF49, this.f1030X[4], 8);
        int iFF52 = FF1(iFF49, iFF51, iFF50, iFF1, this.f1030X[1], 11);
        int iFF53 = FF1(iFF1, iFF52, iFF51, iFF50, this.f1030X[3], 14);
        int iFF54 = FF1(iFF50, iFF53, iFF52, iFF51, this.f1030X[11], 14);
        int iFF55 = FF1(iFF51, iFF54, iFF53, iFF52, this.f1030X[15], 6);
        int iFF56 = FF1(iFF52, iFF55, iFF54, iFF53, this.f1030X[0], 14);
        int iFF57 = FF1(iFF53, iFF56, iFF55, iFF54, this.f1030X[5], 6);
        int iFF58 = FF1(iFF54, iFF57, iFF56, iFF55, this.f1030X[12], 9);
        int iFF59 = FF1(iFF55, iFF58, iFF57, iFF56, this.f1030X[2], 12);
        int iFF60 = FF1(iFF56, iFF59, iFF58, iFF57, this.f1030X[13], 9);
        int iFF61 = FF1(iFF57, iFF60, iFF59, iFF58, this.f1030X[9], 12);
        int iFF62 = FF1(iFF58, iFF61, iFF60, iFF59, this.f1030X[7], 5);
        int iFF63 = FF1(iFF59, iFF62, iFF61, iFF60, this.f1030X[10], 15);
        int iFF64 = FF1(iFF60, iFF63, iFF62, iFF61, this.f1030X[14], 8);
        this.f1022H0 += iM220F16;
        this.f1023H1 += iM220F19;
        this.f1024H2 += iM220F18;
        this.f1025H3 += iFF62;
        this.f1026H4 += iFF61;
        this.f1027H5 += iFF64;
        this.f1028H6 += iFF63;
        this.f1029H7 += iM220F17;
        this.xOff = 0;
        int i9 = 0;
        while (true) {
            int[] iArr = this.f1030X;
            if (i9 == iArr.length) {
                return;
            }
            iArr[i9] = 0;
            i9++;
        }
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processLength(long j) {
        if (this.xOff > 14) {
            processBlock();
        }
        int[] iArr = this.f1030X;
        iArr[14] = (int) ((-1) & j);
        iArr[15] = (int) (j >>> 32);
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processWord(byte[] bArr, int i) {
        int[] iArr = this.f1030X;
        int i2 = this.xOff;
        int i3 = i2 + 1;
        this.xOff = i3;
        iArr[i2] = ((bArr[i + 3] & UByte.MAX_VALUE) << 24) | (bArr[i] & UByte.MAX_VALUE) | ((bArr[i + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i + 2] & UByte.MAX_VALUE) << 16);
        if (i3 == 16) {
            processBlock();
        }
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest, org.bouncycastle.crypto.Digest
    public void reset() {
        super.reset();
        this.f1022H0 = 1732584193;
        this.f1023H1 = -271733879;
        this.f1024H2 = -1732584194;
        this.f1025H3 = 271733878;
        this.f1026H4 = 1985229328;
        this.f1027H5 = -19088744;
        this.f1028H6 = -1985229329;
        this.f1029H7 = 19088743;
        this.xOff = 0;
        int i = 0;
        while (true) {
            int[] iArr = this.f1030X;
            if (i == iArr.length) {
                return;
            }
            iArr[i] = 0;
            i++;
        }
    }

    @Override // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable) {
        copyIn((RIPEMD256Digest) memoable);
    }
}
