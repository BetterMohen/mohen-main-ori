package org.bouncycastle.crypto.digests;

import kotlin.UByte;
import org.bouncycastle.util.Memoable;

/* JADX INFO: loaded from: classes2.dex */
public class RIPEMD320Digest extends GeneralDigest {
    private static final int DIGEST_LENGTH = 40;

    /* JADX INFO: renamed from: H0 */
    private int f1031H0;

    /* JADX INFO: renamed from: H1 */
    private int f1032H1;

    /* JADX INFO: renamed from: H2 */
    private int f1033H2;

    /* JADX INFO: renamed from: H3 */
    private int f1034H3;

    /* JADX INFO: renamed from: H4 */
    private int f1035H4;

    /* JADX INFO: renamed from: H5 */
    private int f1036H5;

    /* JADX INFO: renamed from: H6 */
    private int f1037H6;

    /* JADX INFO: renamed from: H7 */
    private int f1038H7;

    /* JADX INFO: renamed from: H8 */
    private int f1039H8;

    /* JADX INFO: renamed from: H9 */
    private int f1040H9;

    /* JADX INFO: renamed from: X */
    private int[] f1041X;
    private int xOff;

    public RIPEMD320Digest() {
        this.f1041X = new int[16];
        reset();
    }

    public RIPEMD320Digest(RIPEMD320Digest rIPEMD320Digest) {
        super(rIPEMD320Digest);
        this.f1041X = new int[16];
        doCopy(rIPEMD320Digest);
    }

    /* JADX INFO: renamed from: RL */
    private int m226RL(int i, int i2) {
        return (i >>> (32 - i2)) | (i << i2);
    }

    private void doCopy(RIPEMD320Digest rIPEMD320Digest) {
        super.copyIn(rIPEMD320Digest);
        this.f1031H0 = rIPEMD320Digest.f1031H0;
        this.f1032H1 = rIPEMD320Digest.f1032H1;
        this.f1033H2 = rIPEMD320Digest.f1033H2;
        this.f1034H3 = rIPEMD320Digest.f1034H3;
        this.f1035H4 = rIPEMD320Digest.f1035H4;
        this.f1036H5 = rIPEMD320Digest.f1036H5;
        this.f1037H6 = rIPEMD320Digest.f1037H6;
        this.f1038H7 = rIPEMD320Digest.f1038H7;
        this.f1039H8 = rIPEMD320Digest.f1039H8;
        this.f1040H9 = rIPEMD320Digest.f1040H9;
        int[] iArr = rIPEMD320Digest.f1041X;
        System.arraycopy(iArr, 0, this.f1041X, 0, iArr.length);
        this.xOff = rIPEMD320Digest.xOff;
    }

    /* JADX INFO: renamed from: f1 */
    private int m227f1(int i, int i2, int i3) {
        return (i ^ i2) ^ i3;
    }

    /* JADX INFO: renamed from: f2 */
    private int m228f2(int i, int i2, int i3) {
        return ((~i) & i3) | (i2 & i);
    }

    /* JADX INFO: renamed from: f3 */
    private int m229f3(int i, int i2, int i3) {
        return (i | (~i2)) ^ i3;
    }

    /* JADX INFO: renamed from: f4 */
    private int m230f4(int i, int i2, int i3) {
        return (i & i3) | (i2 & (~i3));
    }

    /* JADX INFO: renamed from: f5 */
    private int m231f5(int i, int i2, int i3) {
        return i ^ (i2 | (~i3));
    }

    private void unpackWord(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >>> 8);
        bArr[i2 + 2] = (byte) (i >>> 16);
        bArr[i2 + 3] = (byte) (i >>> 24);
    }

    @Override // org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new RIPEMD320Digest(this);
    }

    @Override // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i) {
        finish();
        unpackWord(this.f1031H0, bArr, i);
        unpackWord(this.f1032H1, bArr, i + 4);
        unpackWord(this.f1033H2, bArr, i + 8);
        unpackWord(this.f1034H3, bArr, i + 12);
        unpackWord(this.f1035H4, bArr, i + 16);
        unpackWord(this.f1036H5, bArr, i + 20);
        unpackWord(this.f1037H6, bArr, i + 24);
        unpackWord(this.f1038H7, bArr, i + 28);
        unpackWord(this.f1039H8, bArr, i + 32);
        unpackWord(this.f1040H9, bArr, i + 36);
        reset();
        return 40;
    }

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "RIPEMD320";
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 40;
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processBlock() {
        int i = this.f1031H0;
        int i2 = this.f1032H1;
        int i3 = this.f1033H2;
        int i4 = this.f1034H3;
        int i5 = this.f1035H4;
        int i6 = this.f1036H5;
        int i7 = this.f1037H6;
        int i8 = this.f1038H7;
        int i9 = this.f1039H8;
        int i10 = this.f1040H9;
        int iM226RL = m226RL(i + m227f1(i2, i3, i4) + this.f1041X[0], 11) + i5;
        int iM226RL2 = m226RL(i3, 10);
        int iM226RL3 = m226RL(i5 + m227f1(iM226RL, i2, iM226RL2) + this.f1041X[1], 14) + i4;
        int iM226RL4 = m226RL(i2, 10);
        int iM226RL5 = m226RL(i4 + m227f1(iM226RL3, iM226RL, iM226RL4) + this.f1041X[2], 15) + iM226RL2;
        int iM226RL6 = m226RL(iM226RL, 10);
        int iM226RL7 = m226RL(iM226RL2 + m227f1(iM226RL5, iM226RL3, iM226RL6) + this.f1041X[3], 12) + iM226RL4;
        int iM226RL8 = m226RL(iM226RL3, 10);
        int iM226RL9 = m226RL(iM226RL4 + m227f1(iM226RL7, iM226RL5, iM226RL8) + this.f1041X[4], 5) + iM226RL6;
        int iM226RL10 = m226RL(iM226RL5, 10);
        int iM226RL11 = m226RL(iM226RL6 + m227f1(iM226RL9, iM226RL7, iM226RL10) + this.f1041X[5], 8) + iM226RL8;
        int iM226RL12 = m226RL(iM226RL7, 10);
        int iM226RL13 = m226RL(iM226RL8 + m227f1(iM226RL11, iM226RL9, iM226RL12) + this.f1041X[6], 7) + iM226RL10;
        int iM226RL14 = m226RL(iM226RL9, 10);
        int iM226RL15 = m226RL(iM226RL10 + m227f1(iM226RL13, iM226RL11, iM226RL14) + this.f1041X[7], 9) + iM226RL12;
        int iM226RL16 = m226RL(iM226RL11, 10);
        int iM226RL17 = m226RL(iM226RL12 + m227f1(iM226RL15, iM226RL13, iM226RL16) + this.f1041X[8], 11) + iM226RL14;
        int iM226RL18 = m226RL(iM226RL13, 10);
        int iM226RL19 = m226RL(iM226RL14 + m227f1(iM226RL17, iM226RL15, iM226RL18) + this.f1041X[9], 13) + iM226RL16;
        int iM226RL20 = m226RL(iM226RL15, 10);
        int iM226RL21 = m226RL(iM226RL16 + m227f1(iM226RL19, iM226RL17, iM226RL20) + this.f1041X[10], 14) + iM226RL18;
        int iM226RL22 = m226RL(iM226RL17, 10);
        int iM226RL23 = m226RL(iM226RL18 + m227f1(iM226RL21, iM226RL19, iM226RL22) + this.f1041X[11], 15) + iM226RL20;
        int iM226RL24 = m226RL(iM226RL19, 10);
        int iM226RL25 = m226RL(iM226RL20 + m227f1(iM226RL23, iM226RL21, iM226RL24) + this.f1041X[12], 6) + iM226RL22;
        int iM226RL26 = m226RL(iM226RL21, 10);
        int iM226RL27 = m226RL(iM226RL22 + m227f1(iM226RL25, iM226RL23, iM226RL26) + this.f1041X[13], 7) + iM226RL24;
        int iM226RL28 = m226RL(iM226RL23, 10);
        int iM226RL29 = m226RL(iM226RL24 + m227f1(iM226RL27, iM226RL25, iM226RL28) + this.f1041X[14], 9) + iM226RL26;
        int iM226RL30 = m226RL(iM226RL25, 10);
        int iM226RL31 = m226RL(iM226RL26 + m227f1(iM226RL29, iM226RL27, iM226RL30) + this.f1041X[15], 8) + iM226RL28;
        int iM226RL32 = m226RL(iM226RL27, 10);
        int iM226RL33 = m226RL(i6 + m231f5(i7, i8, i9) + this.f1041X[5] + 1352829926, 8) + i10;
        int iM226RL34 = m226RL(i8, 10);
        int iM226RL35 = m226RL(i10 + m231f5(iM226RL33, i7, iM226RL34) + this.f1041X[14] + 1352829926, 9) + i9;
        int iM226RL36 = m226RL(i7, 10);
        int iM226RL37 = m226RL(i9 + m231f5(iM226RL35, iM226RL33, iM226RL36) + this.f1041X[7] + 1352829926, 9) + iM226RL34;
        int iM226RL38 = m226RL(iM226RL33, 10);
        int iM226RL39 = m226RL(iM226RL34 + m231f5(iM226RL37, iM226RL35, iM226RL38) + this.f1041X[0] + 1352829926, 11) + iM226RL36;
        int iM226RL40 = m226RL(iM226RL35, 10);
        int iM226RL41 = m226RL(iM226RL36 + m231f5(iM226RL39, iM226RL37, iM226RL40) + this.f1041X[9] + 1352829926, 13) + iM226RL38;
        int iM226RL42 = m226RL(iM226RL37, 10);
        int iM226RL43 = m226RL(iM226RL38 + m231f5(iM226RL41, iM226RL39, iM226RL42) + this.f1041X[2] + 1352829926, 15) + iM226RL40;
        int iM226RL44 = m226RL(iM226RL39, 10);
        int iM226RL45 = m226RL(iM226RL40 + m231f5(iM226RL43, iM226RL41, iM226RL44) + this.f1041X[11] + 1352829926, 15) + iM226RL42;
        int iM226RL46 = m226RL(iM226RL41, 10);
        int iM226RL47 = m226RL(iM226RL42 + m231f5(iM226RL45, iM226RL43, iM226RL46) + this.f1041X[4] + 1352829926, 5) + iM226RL44;
        int iM226RL48 = m226RL(iM226RL43, 10);
        int iM226RL49 = m226RL(iM226RL44 + m231f5(iM226RL47, iM226RL45, iM226RL48) + this.f1041X[13] + 1352829926, 7) + iM226RL46;
        int iM226RL50 = m226RL(iM226RL45, 10);
        int iM226RL51 = m226RL(iM226RL46 + m231f5(iM226RL49, iM226RL47, iM226RL50) + this.f1041X[6] + 1352829926, 7) + iM226RL48;
        int iM226RL52 = m226RL(iM226RL47, 10);
        int iM226RL53 = m226RL(iM226RL48 + m231f5(iM226RL51, iM226RL49, iM226RL52) + this.f1041X[15] + 1352829926, 8) + iM226RL50;
        int iM226RL54 = m226RL(iM226RL49, 10);
        int iM226RL55 = m226RL(iM226RL50 + m231f5(iM226RL53, iM226RL51, iM226RL54) + this.f1041X[8] + 1352829926, 11) + iM226RL52;
        int iM226RL56 = m226RL(iM226RL51, 10);
        int iM226RL57 = m226RL(iM226RL52 + m231f5(iM226RL55, iM226RL53, iM226RL56) + this.f1041X[1] + 1352829926, 14) + iM226RL54;
        int iM226RL58 = m226RL(iM226RL53, 10);
        int iM226RL59 = m226RL(iM226RL54 + m231f5(iM226RL57, iM226RL55, iM226RL58) + this.f1041X[10] + 1352829926, 14) + iM226RL56;
        int iM226RL60 = m226RL(iM226RL55, 10);
        int iM226RL61 = m226RL(iM226RL56 + m231f5(iM226RL59, iM226RL57, iM226RL60) + this.f1041X[3] + 1352829926, 12) + iM226RL58;
        int iM226RL62 = m226RL(iM226RL57, 10);
        int iM226RL63 = m226RL(iM226RL58 + m231f5(iM226RL61, iM226RL59, iM226RL62) + this.f1041X[12] + 1352829926, 6) + iM226RL60;
        int iM226RL64 = m226RL(iM226RL59, 10);
        int iM226RL65 = m226RL(iM226RL28 + m228f2(iM226RL63, iM226RL29, iM226RL32) + this.f1041X[7] + 1518500249, 7) + iM226RL30;
        int iM226RL66 = m226RL(iM226RL29, 10);
        int iM226RL67 = m226RL(iM226RL30 + m228f2(iM226RL65, iM226RL63, iM226RL66) + this.f1041X[4] + 1518500249, 6) + iM226RL32;
        int iM226RL68 = m226RL(iM226RL63, 10);
        int iM226RL69 = m226RL(iM226RL32 + m228f2(iM226RL67, iM226RL65, iM226RL68) + this.f1041X[13] + 1518500249, 8) + iM226RL66;
        int iM226RL70 = m226RL(iM226RL65, 10);
        int iM226RL71 = m226RL(iM226RL66 + m228f2(iM226RL69, iM226RL67, iM226RL70) + this.f1041X[1] + 1518500249, 13) + iM226RL68;
        int iM226RL72 = m226RL(iM226RL67, 10);
        int iM226RL73 = m226RL(iM226RL68 + m228f2(iM226RL71, iM226RL69, iM226RL72) + this.f1041X[10] + 1518500249, 11) + iM226RL70;
        int iM226RL74 = m226RL(iM226RL69, 10);
        int iM226RL75 = m226RL(iM226RL70 + m228f2(iM226RL73, iM226RL71, iM226RL74) + this.f1041X[6] + 1518500249, 9) + iM226RL72;
        int iM226RL76 = m226RL(iM226RL71, 10);
        int iM226RL77 = m226RL(iM226RL72 + m228f2(iM226RL75, iM226RL73, iM226RL76) + this.f1041X[15] + 1518500249, 7) + iM226RL74;
        int iM226RL78 = m226RL(iM226RL73, 10);
        int iM226RL79 = m226RL(iM226RL74 + m228f2(iM226RL77, iM226RL75, iM226RL78) + this.f1041X[3] + 1518500249, 15) + iM226RL76;
        int iM226RL80 = m226RL(iM226RL75, 10);
        int iM226RL81 = m226RL(iM226RL76 + m228f2(iM226RL79, iM226RL77, iM226RL80) + this.f1041X[12] + 1518500249, 7) + iM226RL78;
        int iM226RL82 = m226RL(iM226RL77, 10);
        int iM226RL83 = m226RL(iM226RL78 + m228f2(iM226RL81, iM226RL79, iM226RL82) + this.f1041X[0] + 1518500249, 12) + iM226RL80;
        int iM226RL84 = m226RL(iM226RL79, 10);
        int iM226RL85 = m226RL(iM226RL80 + m228f2(iM226RL83, iM226RL81, iM226RL84) + this.f1041X[9] + 1518500249, 15) + iM226RL82;
        int iM226RL86 = m226RL(iM226RL81, 10);
        int iM226RL87 = m226RL(iM226RL82 + m228f2(iM226RL85, iM226RL83, iM226RL86) + this.f1041X[5] + 1518500249, 9) + iM226RL84;
        int iM226RL88 = m226RL(iM226RL83, 10);
        int iM226RL89 = m226RL(iM226RL84 + m228f2(iM226RL87, iM226RL85, iM226RL88) + this.f1041X[2] + 1518500249, 11) + iM226RL86;
        int iM226RL90 = m226RL(iM226RL85, 10);
        int iM226RL91 = m226RL(iM226RL86 + m228f2(iM226RL89, iM226RL87, iM226RL90) + this.f1041X[14] + 1518500249, 7) + iM226RL88;
        int iM226RL92 = m226RL(iM226RL87, 10);
        int iM226RL93 = m226RL(iM226RL88 + m228f2(iM226RL91, iM226RL89, iM226RL92) + this.f1041X[11] + 1518500249, 13) + iM226RL90;
        int iM226RL94 = m226RL(iM226RL89, 10);
        int iM226RL95 = m226RL(iM226RL90 + m228f2(iM226RL93, iM226RL91, iM226RL94) + this.f1041X[8] + 1518500249, 12) + iM226RL92;
        int iM226RL96 = m226RL(iM226RL91, 10);
        int iM226RL97 = m226RL(iM226RL60 + m230f4(iM226RL31, iM226RL61, iM226RL64) + this.f1041X[6] + 1548603684, 9) + iM226RL62;
        int iM226RL98 = m226RL(iM226RL61, 10);
        int iM226RL99 = m226RL(iM226RL62 + m230f4(iM226RL97, iM226RL31, iM226RL98) + this.f1041X[11] + 1548603684, 13) + iM226RL64;
        int iM226RL100 = m226RL(iM226RL31, 10);
        int iM226RL101 = m226RL(iM226RL64 + m230f4(iM226RL99, iM226RL97, iM226RL100) + this.f1041X[3] + 1548603684, 15) + iM226RL98;
        int iM226RL102 = m226RL(iM226RL97, 10);
        int iM226RL103 = m226RL(iM226RL98 + m230f4(iM226RL101, iM226RL99, iM226RL102) + this.f1041X[7] + 1548603684, 7) + iM226RL100;
        int iM226RL104 = m226RL(iM226RL99, 10);
        int iM226RL105 = m226RL(iM226RL100 + m230f4(iM226RL103, iM226RL101, iM226RL104) + this.f1041X[0] + 1548603684, 12) + iM226RL102;
        int iM226RL106 = m226RL(iM226RL101, 10);
        int iM226RL107 = m226RL(iM226RL102 + m230f4(iM226RL105, iM226RL103, iM226RL106) + this.f1041X[13] + 1548603684, 8) + iM226RL104;
        int iM226RL108 = m226RL(iM226RL103, 10);
        int iM226RL109 = m226RL(iM226RL104 + m230f4(iM226RL107, iM226RL105, iM226RL108) + this.f1041X[5] + 1548603684, 9) + iM226RL106;
        int iM226RL110 = m226RL(iM226RL105, 10);
        int iM226RL111 = m226RL(iM226RL106 + m230f4(iM226RL109, iM226RL107, iM226RL110) + this.f1041X[10] + 1548603684, 11) + iM226RL108;
        int iM226RL112 = m226RL(iM226RL107, 10);
        int iM226RL113 = m226RL(iM226RL108 + m230f4(iM226RL111, iM226RL109, iM226RL112) + this.f1041X[14] + 1548603684, 7) + iM226RL110;
        int iM226RL114 = m226RL(iM226RL109, 10);
        int iM226RL115 = m226RL(iM226RL110 + m230f4(iM226RL113, iM226RL111, iM226RL114) + this.f1041X[15] + 1548603684, 7) + iM226RL112;
        int iM226RL116 = m226RL(iM226RL111, 10);
        int iM226RL117 = m226RL(iM226RL112 + m230f4(iM226RL115, iM226RL113, iM226RL116) + this.f1041X[8] + 1548603684, 12) + iM226RL114;
        int iM226RL118 = m226RL(iM226RL113, 10);
        int iM226RL119 = m226RL(iM226RL114 + m230f4(iM226RL117, iM226RL115, iM226RL118) + this.f1041X[12] + 1548603684, 7) + iM226RL116;
        int iM226RL120 = m226RL(iM226RL115, 10);
        int iM226RL121 = m226RL(iM226RL116 + m230f4(iM226RL119, iM226RL117, iM226RL120) + this.f1041X[4] + 1548603684, 6) + iM226RL118;
        int iM226RL122 = m226RL(iM226RL117, 10);
        int iM226RL123 = m226RL(iM226RL118 + m230f4(iM226RL121, iM226RL119, iM226RL122) + this.f1041X[9] + 1548603684, 15) + iM226RL120;
        int iM226RL124 = m226RL(iM226RL119, 10);
        int iM226RL125 = m226RL(iM226RL120 + m230f4(iM226RL123, iM226RL121, iM226RL124) + this.f1041X[1] + 1548603684, 13) + iM226RL122;
        int iM226RL126 = m226RL(iM226RL121, 10);
        int iM226RL127 = m226RL(iM226RL122 + m230f4(iM226RL125, iM226RL123, iM226RL126) + this.f1041X[2] + 1548603684, 11) + iM226RL124;
        int iM226RL128 = m226RL(iM226RL123, 10);
        int iM226RL129 = m226RL(iM226RL92 + m229f3(iM226RL95, iM226RL93, iM226RL128) + this.f1041X[3] + 1859775393, 11) + iM226RL94;
        int iM226RL130 = m226RL(iM226RL93, 10);
        int iM226RL131 = m226RL(iM226RL94 + m229f3(iM226RL129, iM226RL95, iM226RL130) + this.f1041X[10] + 1859775393, 13) + iM226RL128;
        int iM226RL132 = m226RL(iM226RL95, 10);
        int iM226RL133 = m226RL(iM226RL128 + m229f3(iM226RL131, iM226RL129, iM226RL132) + this.f1041X[14] + 1859775393, 6) + iM226RL130;
        int iM226RL134 = m226RL(iM226RL129, 10);
        int iM226RL135 = m226RL(iM226RL130 + m229f3(iM226RL133, iM226RL131, iM226RL134) + this.f1041X[4] + 1859775393, 7) + iM226RL132;
        int iM226RL136 = m226RL(iM226RL131, 10);
        int iM226RL137 = m226RL(iM226RL132 + m229f3(iM226RL135, iM226RL133, iM226RL136) + this.f1041X[9] + 1859775393, 14) + iM226RL134;
        int iM226RL138 = m226RL(iM226RL133, 10);
        int iM226RL139 = m226RL(iM226RL134 + m229f3(iM226RL137, iM226RL135, iM226RL138) + this.f1041X[15] + 1859775393, 9) + iM226RL136;
        int iM226RL140 = m226RL(iM226RL135, 10);
        int iM226RL141 = m226RL(iM226RL136 + m229f3(iM226RL139, iM226RL137, iM226RL140) + this.f1041X[8] + 1859775393, 13) + iM226RL138;
        int iM226RL142 = m226RL(iM226RL137, 10);
        int iM226RL143 = m226RL(iM226RL138 + m229f3(iM226RL141, iM226RL139, iM226RL142) + this.f1041X[1] + 1859775393, 15) + iM226RL140;
        int iM226RL144 = m226RL(iM226RL139, 10);
        int iM226RL145 = m226RL(iM226RL140 + m229f3(iM226RL143, iM226RL141, iM226RL144) + this.f1041X[2] + 1859775393, 14) + iM226RL142;
        int iM226RL146 = m226RL(iM226RL141, 10);
        int iM226RL147 = m226RL(iM226RL142 + m229f3(iM226RL145, iM226RL143, iM226RL146) + this.f1041X[7] + 1859775393, 8) + iM226RL144;
        int iM226RL148 = m226RL(iM226RL143, 10);
        int iM226RL149 = m226RL(iM226RL144 + m229f3(iM226RL147, iM226RL145, iM226RL148) + this.f1041X[0] + 1859775393, 13) + iM226RL146;
        int iM226RL150 = m226RL(iM226RL145, 10);
        int iM226RL151 = m226RL(iM226RL146 + m229f3(iM226RL149, iM226RL147, iM226RL150) + this.f1041X[6] + 1859775393, 6) + iM226RL148;
        int iM226RL152 = m226RL(iM226RL147, 10);
        int iM226RL153 = m226RL(iM226RL148 + m229f3(iM226RL151, iM226RL149, iM226RL152) + this.f1041X[13] + 1859775393, 5) + iM226RL150;
        int iM226RL154 = m226RL(iM226RL149, 10);
        int iM226RL155 = m226RL(iM226RL150 + m229f3(iM226RL153, iM226RL151, iM226RL154) + this.f1041X[11] + 1859775393, 12) + iM226RL152;
        int iM226RL156 = m226RL(iM226RL151, 10);
        int iM226RL157 = m226RL(iM226RL152 + m229f3(iM226RL155, iM226RL153, iM226RL156) + this.f1041X[5] + 1859775393, 7) + iM226RL154;
        int iM226RL158 = m226RL(iM226RL153, 10);
        int iM226RL159 = m226RL(iM226RL154 + m229f3(iM226RL157, iM226RL155, iM226RL158) + this.f1041X[12] + 1859775393, 5) + iM226RL156;
        int iM226RL160 = m226RL(iM226RL155, 10);
        int iM226RL161 = m226RL(iM226RL124 + m229f3(iM226RL127, iM226RL125, iM226RL96) + this.f1041X[15] + 1836072691, 9) + iM226RL126;
        int iM226RL162 = m226RL(iM226RL125, 10);
        int iM226RL163 = m226RL(iM226RL126 + m229f3(iM226RL161, iM226RL127, iM226RL162) + this.f1041X[5] + 1836072691, 7) + iM226RL96;
        int iM226RL164 = m226RL(iM226RL127, 10);
        int iM226RL165 = m226RL(iM226RL96 + m229f3(iM226RL163, iM226RL161, iM226RL164) + this.f1041X[1] + 1836072691, 15) + iM226RL162;
        int iM226RL166 = m226RL(iM226RL161, 10);
        int iM226RL167 = m226RL(iM226RL162 + m229f3(iM226RL165, iM226RL163, iM226RL166) + this.f1041X[3] + 1836072691, 11) + iM226RL164;
        int iM226RL168 = m226RL(iM226RL163, 10);
        int iM226RL169 = m226RL(iM226RL164 + m229f3(iM226RL167, iM226RL165, iM226RL168) + this.f1041X[7] + 1836072691, 8) + iM226RL166;
        int iM226RL170 = m226RL(iM226RL165, 10);
        int iM226RL171 = m226RL(iM226RL166 + m229f3(iM226RL169, iM226RL167, iM226RL170) + this.f1041X[14] + 1836072691, 6) + iM226RL168;
        int iM226RL172 = m226RL(iM226RL167, 10);
        int iM226RL173 = m226RL(iM226RL168 + m229f3(iM226RL171, iM226RL169, iM226RL172) + this.f1041X[6] + 1836072691, 6) + iM226RL170;
        int iM226RL174 = m226RL(iM226RL169, 10);
        int iM226RL175 = m226RL(iM226RL170 + m229f3(iM226RL173, iM226RL171, iM226RL174) + this.f1041X[9] + 1836072691, 14) + iM226RL172;
        int iM226RL176 = m226RL(iM226RL171, 10);
        int iM226RL177 = m226RL(iM226RL172 + m229f3(iM226RL175, iM226RL173, iM226RL176) + this.f1041X[11] + 1836072691, 12) + iM226RL174;
        int iM226RL178 = m226RL(iM226RL173, 10);
        int iM226RL179 = m226RL(iM226RL174 + m229f3(iM226RL177, iM226RL175, iM226RL178) + this.f1041X[8] + 1836072691, 13) + iM226RL176;
        int iM226RL180 = m226RL(iM226RL175, 10);
        int iM226RL181 = m226RL(iM226RL176 + m229f3(iM226RL179, iM226RL177, iM226RL180) + this.f1041X[12] + 1836072691, 5) + iM226RL178;
        int iM226RL182 = m226RL(iM226RL177, 10);
        int iM226RL183 = m226RL(iM226RL178 + m229f3(iM226RL181, iM226RL179, iM226RL182) + this.f1041X[2] + 1836072691, 14) + iM226RL180;
        int iM226RL184 = m226RL(iM226RL179, 10);
        int iM226RL185 = m226RL(iM226RL180 + m229f3(iM226RL183, iM226RL181, iM226RL184) + this.f1041X[10] + 1836072691, 13) + iM226RL182;
        int iM226RL186 = m226RL(iM226RL181, 10);
        int iM226RL187 = m226RL(iM226RL182 + m229f3(iM226RL185, iM226RL183, iM226RL186) + this.f1041X[0] + 1836072691, 13) + iM226RL184;
        int iM226RL188 = m226RL(iM226RL183, 10);
        int iM226RL189 = m226RL(iM226RL184 + m229f3(iM226RL187, iM226RL185, iM226RL188) + this.f1041X[4] + 1836072691, 7) + iM226RL186;
        int iM226RL190 = m226RL(iM226RL185, 10);
        int iM226RL191 = m226RL(iM226RL186 + m229f3(iM226RL189, iM226RL187, iM226RL190) + this.f1041X[13] + 1836072691, 5) + iM226RL188;
        int iM226RL192 = m226RL(iM226RL187, 10);
        int iM226RL193 = m226RL(((iM226RL188 + m230f4(iM226RL159, iM226RL157, iM226RL160)) + this.f1041X[1]) - 1894007588, 11) + iM226RL158;
        int iM226RL194 = m226RL(iM226RL157, 10);
        int iM226RL195 = m226RL(((iM226RL158 + m230f4(iM226RL193, iM226RL159, iM226RL194)) + this.f1041X[9]) - 1894007588, 12) + iM226RL160;
        int iM226RL196 = m226RL(iM226RL159, 10);
        int iM226RL197 = m226RL(((iM226RL160 + m230f4(iM226RL195, iM226RL193, iM226RL196)) + this.f1041X[11]) - 1894007588, 14) + iM226RL194;
        int iM226RL198 = m226RL(iM226RL193, 10);
        int iM226RL199 = m226RL(((iM226RL194 + m230f4(iM226RL197, iM226RL195, iM226RL198)) + this.f1041X[10]) - 1894007588, 15) + iM226RL196;
        int iM226RL200 = m226RL(iM226RL195, 10);
        int iM226RL201 = m226RL(((iM226RL196 + m230f4(iM226RL199, iM226RL197, iM226RL200)) + this.f1041X[0]) - 1894007588, 14) + iM226RL198;
        int iM226RL202 = m226RL(iM226RL197, 10);
        int iM226RL203 = m226RL(((iM226RL198 + m230f4(iM226RL201, iM226RL199, iM226RL202)) + this.f1041X[8]) - 1894007588, 15) + iM226RL200;
        int iM226RL204 = m226RL(iM226RL199, 10);
        int iM226RL205 = m226RL(((iM226RL200 + m230f4(iM226RL203, iM226RL201, iM226RL204)) + this.f1041X[12]) - 1894007588, 9) + iM226RL202;
        int iM226RL206 = m226RL(iM226RL201, 10);
        int iM226RL207 = m226RL(((iM226RL202 + m230f4(iM226RL205, iM226RL203, iM226RL206)) + this.f1041X[4]) - 1894007588, 8) + iM226RL204;
        int iM226RL208 = m226RL(iM226RL203, 10);
        int iM226RL209 = m226RL(((iM226RL204 + m230f4(iM226RL207, iM226RL205, iM226RL208)) + this.f1041X[13]) - 1894007588, 9) + iM226RL206;
        int iM226RL210 = m226RL(iM226RL205, 10);
        int iM226RL211 = m226RL(((iM226RL206 + m230f4(iM226RL209, iM226RL207, iM226RL210)) + this.f1041X[3]) - 1894007588, 14) + iM226RL208;
        int iM226RL212 = m226RL(iM226RL207, 10);
        int iM226RL213 = m226RL(((iM226RL208 + m230f4(iM226RL211, iM226RL209, iM226RL212)) + this.f1041X[7]) - 1894007588, 5) + iM226RL210;
        int iM226RL214 = m226RL(iM226RL209, 10);
        int iM226RL215 = m226RL(((iM226RL210 + m230f4(iM226RL213, iM226RL211, iM226RL214)) + this.f1041X[15]) - 1894007588, 6) + iM226RL212;
        int iM226RL216 = m226RL(iM226RL211, 10);
        int iM226RL217 = m226RL(((iM226RL212 + m230f4(iM226RL215, iM226RL213, iM226RL216)) + this.f1041X[14]) - 1894007588, 8) + iM226RL214;
        int iM226RL218 = m226RL(iM226RL213, 10);
        int iM226RL219 = m226RL(((iM226RL214 + m230f4(iM226RL217, iM226RL215, iM226RL218)) + this.f1041X[5]) - 1894007588, 6) + iM226RL216;
        int iM226RL220 = m226RL(iM226RL215, 10);
        int iM226RL221 = m226RL(((iM226RL216 + m230f4(iM226RL219, iM226RL217, iM226RL220)) + this.f1041X[6]) - 1894007588, 5) + iM226RL218;
        int iM226RL222 = m226RL(iM226RL217, 10);
        int iM226RL223 = m226RL(((iM226RL218 + m230f4(iM226RL221, iM226RL219, iM226RL222)) + this.f1041X[2]) - 1894007588, 12) + iM226RL220;
        int iM226RL224 = m226RL(iM226RL219, 10);
        int iM226RL225 = m226RL(iM226RL156 + m228f2(iM226RL191, iM226RL189, iM226RL192) + this.f1041X[8] + 2053994217, 15) + iM226RL190;
        int iM226RL226 = m226RL(iM226RL189, 10);
        int iM226RL227 = m226RL(iM226RL190 + m228f2(iM226RL225, iM226RL191, iM226RL226) + this.f1041X[6] + 2053994217, 5) + iM226RL192;
        int iM226RL228 = m226RL(iM226RL191, 10);
        int iM226RL229 = m226RL(iM226RL192 + m228f2(iM226RL227, iM226RL225, iM226RL228) + this.f1041X[4] + 2053994217, 8) + iM226RL226;
        int iM226RL230 = m226RL(iM226RL225, 10);
        int iM226RL231 = m226RL(iM226RL226 + m228f2(iM226RL229, iM226RL227, iM226RL230) + this.f1041X[1] + 2053994217, 11) + iM226RL228;
        int iM226RL232 = m226RL(iM226RL227, 10);
        int iM226RL233 = m226RL(iM226RL228 + m228f2(iM226RL231, iM226RL229, iM226RL232) + this.f1041X[3] + 2053994217, 14) + iM226RL230;
        int iM226RL234 = m226RL(iM226RL229, 10);
        int iM226RL235 = m226RL(iM226RL230 + m228f2(iM226RL233, iM226RL231, iM226RL234) + this.f1041X[11] + 2053994217, 14) + iM226RL232;
        int iM226RL236 = m226RL(iM226RL231, 10);
        int iM226RL237 = m226RL(iM226RL232 + m228f2(iM226RL235, iM226RL233, iM226RL236) + this.f1041X[15] + 2053994217, 6) + iM226RL234;
        int iM226RL238 = m226RL(iM226RL233, 10);
        int iM226RL239 = m226RL(iM226RL234 + m228f2(iM226RL237, iM226RL235, iM226RL238) + this.f1041X[0] + 2053994217, 14) + iM226RL236;
        int iM226RL240 = m226RL(iM226RL235, 10);
        int iM226RL241 = m226RL(iM226RL236 + m228f2(iM226RL239, iM226RL237, iM226RL240) + this.f1041X[5] + 2053994217, 6) + iM226RL238;
        int iM226RL242 = m226RL(iM226RL237, 10);
        int iM226RL243 = m226RL(iM226RL238 + m228f2(iM226RL241, iM226RL239, iM226RL242) + this.f1041X[12] + 2053994217, 9) + iM226RL240;
        int iM226RL244 = m226RL(iM226RL239, 10);
        int iM226RL245 = m226RL(iM226RL240 + m228f2(iM226RL243, iM226RL241, iM226RL244) + this.f1041X[2] + 2053994217, 12) + iM226RL242;
        int iM226RL246 = m226RL(iM226RL241, 10);
        int iM226RL247 = m226RL(iM226RL242 + m228f2(iM226RL245, iM226RL243, iM226RL246) + this.f1041X[13] + 2053994217, 9) + iM226RL244;
        int iM226RL248 = m226RL(iM226RL243, 10);
        int iM226RL249 = m226RL(iM226RL244 + m228f2(iM226RL247, iM226RL245, iM226RL248) + this.f1041X[9] + 2053994217, 12) + iM226RL246;
        int iM226RL250 = m226RL(iM226RL245, 10);
        int iM226RL251 = m226RL(iM226RL246 + m228f2(iM226RL249, iM226RL247, iM226RL250) + this.f1041X[7] + 2053994217, 5) + iM226RL248;
        int iM226RL252 = m226RL(iM226RL247, 10);
        int iM226RL253 = m226RL(iM226RL248 + m228f2(iM226RL251, iM226RL249, iM226RL252) + this.f1041X[10] + 2053994217, 15) + iM226RL250;
        int iM226RL254 = m226RL(iM226RL249, 10);
        int iM226RL255 = m226RL(iM226RL250 + m228f2(iM226RL253, iM226RL251, iM226RL254) + this.f1041X[14] + 2053994217, 8) + iM226RL252;
        int iM226RL256 = m226RL(iM226RL251, 10);
        int iM226RL257 = m226RL(((iM226RL220 + m231f5(iM226RL223, iM226RL253, iM226RL224)) + this.f1041X[4]) - 1454113458, 9) + iM226RL222;
        int iM226RL258 = m226RL(iM226RL253, 10);
        int iM226RL259 = m226RL(((iM226RL222 + m231f5(iM226RL257, iM226RL223, iM226RL258)) + this.f1041X[0]) - 1454113458, 15) + iM226RL224;
        int iM226RL260 = m226RL(iM226RL223, 10);
        int iM226RL261 = m226RL(((iM226RL224 + m231f5(iM226RL259, iM226RL257, iM226RL260)) + this.f1041X[5]) - 1454113458, 5) + iM226RL258;
        int iM226RL262 = m226RL(iM226RL257, 10);
        int iM226RL263 = m226RL(((iM226RL258 + m231f5(iM226RL261, iM226RL259, iM226RL262)) + this.f1041X[9]) - 1454113458, 11) + iM226RL260;
        int iM226RL264 = m226RL(iM226RL259, 10);
        int iM226RL265 = m226RL(((iM226RL260 + m231f5(iM226RL263, iM226RL261, iM226RL264)) + this.f1041X[7]) - 1454113458, 6) + iM226RL262;
        int iM226RL266 = m226RL(iM226RL261, 10);
        int iM226RL267 = m226RL(((iM226RL262 + m231f5(iM226RL265, iM226RL263, iM226RL266)) + this.f1041X[12]) - 1454113458, 8) + iM226RL264;
        int iM226RL268 = m226RL(iM226RL263, 10);
        int iM226RL269 = m226RL(((iM226RL264 + m231f5(iM226RL267, iM226RL265, iM226RL268)) + this.f1041X[2]) - 1454113458, 13) + iM226RL266;
        int iM226RL270 = m226RL(iM226RL265, 10);
        int iM226RL271 = m226RL(((iM226RL266 + m231f5(iM226RL269, iM226RL267, iM226RL270)) + this.f1041X[10]) - 1454113458, 12) + iM226RL268;
        int iM226RL272 = m226RL(iM226RL267, 10);
        int iM226RL273 = m226RL(((iM226RL268 + m231f5(iM226RL271, iM226RL269, iM226RL272)) + this.f1041X[14]) - 1454113458, 5) + iM226RL270;
        int iM226RL274 = m226RL(iM226RL269, 10);
        int iM226RL275 = m226RL(((iM226RL270 + m231f5(iM226RL273, iM226RL271, iM226RL274)) + this.f1041X[1]) - 1454113458, 12) + iM226RL272;
        int iM226RL276 = m226RL(iM226RL271, 10);
        int iM226RL277 = m226RL(((iM226RL272 + m231f5(iM226RL275, iM226RL273, iM226RL276)) + this.f1041X[3]) - 1454113458, 13) + iM226RL274;
        int iM226RL278 = m226RL(iM226RL273, 10);
        int iM226RL279 = m226RL(((iM226RL274 + m231f5(iM226RL277, iM226RL275, iM226RL278)) + this.f1041X[8]) - 1454113458, 14) + iM226RL276;
        int iM226RL280 = m226RL(iM226RL275, 10);
        int iM226RL281 = m226RL(((iM226RL276 + m231f5(iM226RL279, iM226RL277, iM226RL280)) + this.f1041X[11]) - 1454113458, 11) + iM226RL278;
        int iM226RL282 = m226RL(iM226RL277, 10);
        int iM226RL283 = m226RL(((iM226RL278 + m231f5(iM226RL281, iM226RL279, iM226RL282)) + this.f1041X[6]) - 1454113458, 8) + iM226RL280;
        int iM226RL284 = m226RL(iM226RL279, 10);
        int iM226RL285 = m226RL(((iM226RL280 + m231f5(iM226RL283, iM226RL281, iM226RL284)) + this.f1041X[15]) - 1454113458, 5) + iM226RL282;
        int iM226RL286 = m226RL(iM226RL281, 10);
        int iM226RL287 = m226RL(((iM226RL282 + m231f5(iM226RL285, iM226RL283, iM226RL286)) + this.f1041X[13]) - 1454113458, 6) + iM226RL284;
        int iM226RL288 = m226RL(iM226RL283, 10);
        int iM226RL289 = m226RL(iM226RL252 + m227f1(iM226RL255, iM226RL221, iM226RL256) + this.f1041X[12], 8) + iM226RL254;
        int iM226RL290 = m226RL(iM226RL221, 10);
        int iM226RL291 = m226RL(iM226RL254 + m227f1(iM226RL289, iM226RL255, iM226RL290) + this.f1041X[15], 5) + iM226RL256;
        int iM226RL292 = m226RL(iM226RL255, 10);
        int iM226RL293 = m226RL(iM226RL256 + m227f1(iM226RL291, iM226RL289, iM226RL292) + this.f1041X[10], 12) + iM226RL290;
        int iM226RL294 = m226RL(iM226RL289, 10);
        int iM226RL295 = m226RL(iM226RL290 + m227f1(iM226RL293, iM226RL291, iM226RL294) + this.f1041X[4], 9) + iM226RL292;
        int iM226RL296 = m226RL(iM226RL291, 10);
        int iM226RL297 = m226RL(iM226RL292 + m227f1(iM226RL295, iM226RL293, iM226RL296) + this.f1041X[1], 12) + iM226RL294;
        int iM226RL298 = m226RL(iM226RL293, 10);
        int iM226RL299 = m226RL(iM226RL294 + m227f1(iM226RL297, iM226RL295, iM226RL298) + this.f1041X[5], 5) + iM226RL296;
        int iM226RL300 = m226RL(iM226RL295, 10);
        int iM226RL301 = m226RL(iM226RL296 + m227f1(iM226RL299, iM226RL297, iM226RL300) + this.f1041X[8], 14) + iM226RL298;
        int iM226RL302 = m226RL(iM226RL297, 10);
        int iM226RL303 = m226RL(iM226RL298 + m227f1(iM226RL301, iM226RL299, iM226RL302) + this.f1041X[7], 6) + iM226RL300;
        int iM226RL304 = m226RL(iM226RL299, 10);
        int iM226RL305 = m226RL(iM226RL300 + m227f1(iM226RL303, iM226RL301, iM226RL304) + this.f1041X[6], 8) + iM226RL302;
        int iM226RL306 = m226RL(iM226RL301, 10);
        int iM226RL307 = m226RL(iM226RL302 + m227f1(iM226RL305, iM226RL303, iM226RL306) + this.f1041X[2], 13) + iM226RL304;
        int iM226RL308 = m226RL(iM226RL303, 10);
        int iM226RL309 = m226RL(iM226RL304 + m227f1(iM226RL307, iM226RL305, iM226RL308) + this.f1041X[13], 6) + iM226RL306;
        int iM226RL310 = m226RL(iM226RL305, 10);
        int iM226RL311 = m226RL(iM226RL306 + m227f1(iM226RL309, iM226RL307, iM226RL310) + this.f1041X[14], 5) + iM226RL308;
        int iM226RL312 = m226RL(iM226RL307, 10);
        int iM226RL313 = m226RL(iM226RL308 + m227f1(iM226RL311, iM226RL309, iM226RL312) + this.f1041X[0], 15) + iM226RL310;
        int iM226RL314 = m226RL(iM226RL309, 10);
        int iM226RL315 = m226RL(iM226RL310 + m227f1(iM226RL313, iM226RL311, iM226RL314) + this.f1041X[3], 13) + iM226RL312;
        int iM226RL316 = m226RL(iM226RL311, 10);
        int iM226RL317 = m226RL(iM226RL312 + m227f1(iM226RL315, iM226RL313, iM226RL316) + this.f1041X[9], 11) + iM226RL314;
        int iM226RL318 = m226RL(iM226RL313, 10);
        int iM226RL319 = m226RL(iM226RL314 + m227f1(iM226RL317, iM226RL315, iM226RL318) + this.f1041X[11], 11) + iM226RL316;
        int iM226RL320 = m226RL(iM226RL315, 10);
        this.f1031H0 += iM226RL284;
        this.f1032H1 += iM226RL287;
        this.f1033H2 += iM226RL285;
        this.f1034H3 += iM226RL288;
        this.f1035H4 += iM226RL318;
        this.f1036H5 += iM226RL316;
        this.f1037H6 += iM226RL319;
        this.f1038H7 += iM226RL317;
        this.f1039H8 += iM226RL320;
        this.f1040H9 += iM226RL286;
        this.xOff = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f1041X;
            if (i11 == iArr.length) {
                return;
            }
            iArr[i11] = 0;
            i11++;
        }
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processLength(long j) {
        if (this.xOff > 14) {
            processBlock();
        }
        int[] iArr = this.f1041X;
        iArr[14] = (int) ((-1) & j);
        iArr[15] = (int) (j >>> 32);
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processWord(byte[] bArr, int i) {
        int[] iArr = this.f1041X;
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
        this.f1031H0 = 1732584193;
        this.f1032H1 = -271733879;
        this.f1033H2 = -1732584194;
        this.f1034H3 = 271733878;
        this.f1035H4 = -1009589776;
        this.f1036H5 = 1985229328;
        this.f1037H6 = -19088744;
        this.f1038H7 = -1985229329;
        this.f1039H8 = 19088743;
        this.f1040H9 = 1009589775;
        this.xOff = 0;
        int i = 0;
        while (true) {
            int[] iArr = this.f1041X;
            if (i == iArr.length) {
                return;
            }
            iArr[i] = 0;
            i++;
        }
    }

    @Override // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable) {
        doCopy((RIPEMD320Digest) memoable);
    }
}
