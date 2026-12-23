package org.bouncycastle.crypto.digests;

import com.itextpdf.text.pdf.security.DigestAlgorithms;
import kotlin.UByte;
import org.bouncycastle.util.Memoable;

/* JADX INFO: loaded from: classes2.dex */
public class RIPEMD160Digest extends GeneralDigest {
    private static final int DIGEST_LENGTH = 20;

    /* JADX INFO: renamed from: H0 */
    private int f1016H0;

    /* JADX INFO: renamed from: H1 */
    private int f1017H1;

    /* JADX INFO: renamed from: H2 */
    private int f1018H2;

    /* JADX INFO: renamed from: H3 */
    private int f1019H3;

    /* JADX INFO: renamed from: H4 */
    private int f1020H4;

    /* JADX INFO: renamed from: X */
    private int[] f1021X;
    private int xOff;

    public RIPEMD160Digest() {
        this.f1021X = new int[16];
        reset();
    }

    public RIPEMD160Digest(RIPEMD160Digest rIPEMD160Digest) {
        super(rIPEMD160Digest);
        this.f1021X = new int[16];
        copyIn(rIPEMD160Digest);
    }

    /* JADX INFO: renamed from: RL */
    private int m211RL(int i, int i2) {
        return (i >>> (32 - i2)) | (i << i2);
    }

    private void copyIn(RIPEMD160Digest rIPEMD160Digest) {
        super.copyIn((GeneralDigest) rIPEMD160Digest);
        this.f1016H0 = rIPEMD160Digest.f1016H0;
        this.f1017H1 = rIPEMD160Digest.f1017H1;
        this.f1018H2 = rIPEMD160Digest.f1018H2;
        this.f1019H3 = rIPEMD160Digest.f1019H3;
        this.f1020H4 = rIPEMD160Digest.f1020H4;
        int[] iArr = rIPEMD160Digest.f1021X;
        System.arraycopy(iArr, 0, this.f1021X, 0, iArr.length);
        this.xOff = rIPEMD160Digest.xOff;
    }

    /* JADX INFO: renamed from: f1 */
    private int m212f1(int i, int i2, int i3) {
        return (i ^ i2) ^ i3;
    }

    /* JADX INFO: renamed from: f2 */
    private int m213f2(int i, int i2, int i3) {
        return ((~i) & i3) | (i2 & i);
    }

    /* JADX INFO: renamed from: f3 */
    private int m214f3(int i, int i2, int i3) {
        return (i | (~i2)) ^ i3;
    }

    /* JADX INFO: renamed from: f4 */
    private int m215f4(int i, int i2, int i3) {
        return (i & i3) | (i2 & (~i3));
    }

    /* JADX INFO: renamed from: f5 */
    private int m216f5(int i, int i2, int i3) {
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
        return new RIPEMD160Digest(this);
    }

    @Override // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i) {
        finish();
        unpackWord(this.f1016H0, bArr, i);
        unpackWord(this.f1017H1, bArr, i + 4);
        unpackWord(this.f1018H2, bArr, i + 8);
        unpackWord(this.f1019H3, bArr, i + 12);
        unpackWord(this.f1020H4, bArr, i + 16);
        reset();
        return 20;
    }

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return DigestAlgorithms.RIPEMD160;
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 20;
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processBlock() {
        int i = this.f1016H0;
        int i2 = this.f1017H1;
        int i3 = this.f1018H2;
        int i4 = this.f1019H3;
        int i5 = this.f1020H4;
        int iM211RL = m211RL(m212f1(i2, i3, i4) + i + this.f1021X[0], 11) + i5;
        int iM211RL2 = m211RL(i3, 10);
        int iM211RL3 = m211RL(m212f1(iM211RL, i2, iM211RL2) + i5 + this.f1021X[1], 14) + i4;
        int iM211RL4 = m211RL(i2, 10);
        int iM211RL5 = m211RL(m212f1(iM211RL3, iM211RL, iM211RL4) + i4 + this.f1021X[2], 15) + iM211RL2;
        int iM211RL6 = m211RL(iM211RL, 10);
        int iM211RL7 = m211RL(iM211RL2 + m212f1(iM211RL5, iM211RL3, iM211RL6) + this.f1021X[3], 12) + iM211RL4;
        int iM211RL8 = m211RL(iM211RL3, 10);
        int iM211RL9 = m211RL(iM211RL4 + m212f1(iM211RL7, iM211RL5, iM211RL8) + this.f1021X[4], 5) + iM211RL6;
        int iM211RL10 = m211RL(iM211RL5, 10);
        int iM211RL11 = m211RL(iM211RL6 + m212f1(iM211RL9, iM211RL7, iM211RL10) + this.f1021X[5], 8) + iM211RL8;
        int iM211RL12 = m211RL(iM211RL7, 10);
        int iM211RL13 = m211RL(iM211RL8 + m212f1(iM211RL11, iM211RL9, iM211RL12) + this.f1021X[6], 7) + iM211RL10;
        int iM211RL14 = m211RL(iM211RL9, 10);
        int iM211RL15 = m211RL(iM211RL10 + m212f1(iM211RL13, iM211RL11, iM211RL14) + this.f1021X[7], 9) + iM211RL12;
        int iM211RL16 = m211RL(iM211RL11, 10);
        int iM211RL17 = m211RL(iM211RL12 + m212f1(iM211RL15, iM211RL13, iM211RL16) + this.f1021X[8], 11) + iM211RL14;
        int iM211RL18 = m211RL(iM211RL13, 10);
        int iM211RL19 = m211RL(iM211RL14 + m212f1(iM211RL17, iM211RL15, iM211RL18) + this.f1021X[9], 13) + iM211RL16;
        int iM211RL20 = m211RL(iM211RL15, 10);
        int iM211RL21 = m211RL(iM211RL16 + m212f1(iM211RL19, iM211RL17, iM211RL20) + this.f1021X[10], 14) + iM211RL18;
        int iM211RL22 = m211RL(iM211RL17, 10);
        int iM211RL23 = m211RL(iM211RL18 + m212f1(iM211RL21, iM211RL19, iM211RL22) + this.f1021X[11], 15) + iM211RL20;
        int iM211RL24 = m211RL(iM211RL19, 10);
        int iM211RL25 = m211RL(iM211RL20 + m212f1(iM211RL23, iM211RL21, iM211RL24) + this.f1021X[12], 6) + iM211RL22;
        int iM211RL26 = m211RL(iM211RL21, 10);
        int iM211RL27 = m211RL(iM211RL22 + m212f1(iM211RL25, iM211RL23, iM211RL26) + this.f1021X[13], 7) + iM211RL24;
        int iM211RL28 = m211RL(iM211RL23, 10);
        int iM211RL29 = m211RL(iM211RL24 + m212f1(iM211RL27, iM211RL25, iM211RL28) + this.f1021X[14], 9) + iM211RL26;
        int iM211RL30 = m211RL(iM211RL25, 10);
        int iM211RL31 = m211RL(iM211RL26 + m212f1(iM211RL29, iM211RL27, iM211RL30) + this.f1021X[15], 8) + iM211RL28;
        int iM211RL32 = m211RL(iM211RL27, 10);
        int iM211RL33 = m211RL(i + m216f5(i2, i3, i4) + this.f1021X[5] + 1352829926, 8) + i5;
        int iM211RL34 = m211RL(i3, 10);
        int iM211RL35 = m211RL(i5 + m216f5(iM211RL33, i2, iM211RL34) + this.f1021X[14] + 1352829926, 9) + i4;
        int iM211RL36 = m211RL(i2, 10);
        int iM211RL37 = m211RL(i4 + m216f5(iM211RL35, iM211RL33, iM211RL36) + this.f1021X[7] + 1352829926, 9) + iM211RL34;
        int iM211RL38 = m211RL(iM211RL33, 10);
        int iM211RL39 = m211RL(iM211RL34 + m216f5(iM211RL37, iM211RL35, iM211RL38) + this.f1021X[0] + 1352829926, 11) + iM211RL36;
        int iM211RL40 = m211RL(iM211RL35, 10);
        int iM211RL41 = m211RL(iM211RL36 + m216f5(iM211RL39, iM211RL37, iM211RL40) + this.f1021X[9] + 1352829926, 13) + iM211RL38;
        int iM211RL42 = m211RL(iM211RL37, 10);
        int iM211RL43 = m211RL(iM211RL38 + m216f5(iM211RL41, iM211RL39, iM211RL42) + this.f1021X[2] + 1352829926, 15) + iM211RL40;
        int iM211RL44 = m211RL(iM211RL39, 10);
        int iM211RL45 = m211RL(iM211RL40 + m216f5(iM211RL43, iM211RL41, iM211RL44) + this.f1021X[11] + 1352829926, 15) + iM211RL42;
        int iM211RL46 = m211RL(iM211RL41, 10);
        int iM211RL47 = m211RL(iM211RL42 + m216f5(iM211RL45, iM211RL43, iM211RL46) + this.f1021X[4] + 1352829926, 5) + iM211RL44;
        int iM211RL48 = m211RL(iM211RL43, 10);
        int iM211RL49 = m211RL(iM211RL44 + m216f5(iM211RL47, iM211RL45, iM211RL48) + this.f1021X[13] + 1352829926, 7) + iM211RL46;
        int iM211RL50 = m211RL(iM211RL45, 10);
        int iM211RL51 = m211RL(iM211RL46 + m216f5(iM211RL49, iM211RL47, iM211RL50) + this.f1021X[6] + 1352829926, 7) + iM211RL48;
        int iM211RL52 = m211RL(iM211RL47, 10);
        int iM211RL53 = m211RL(iM211RL48 + m216f5(iM211RL51, iM211RL49, iM211RL52) + this.f1021X[15] + 1352829926, 8) + iM211RL50;
        int iM211RL54 = m211RL(iM211RL49, 10);
        int iM211RL55 = m211RL(iM211RL50 + m216f5(iM211RL53, iM211RL51, iM211RL54) + this.f1021X[8] + 1352829926, 11) + iM211RL52;
        int iM211RL56 = m211RL(iM211RL51, 10);
        int iM211RL57 = m211RL(iM211RL52 + m216f5(iM211RL55, iM211RL53, iM211RL56) + this.f1021X[1] + 1352829926, 14) + iM211RL54;
        int iM211RL58 = m211RL(iM211RL53, 10);
        int iM211RL59 = m211RL(iM211RL54 + m216f5(iM211RL57, iM211RL55, iM211RL58) + this.f1021X[10] + 1352829926, 14) + iM211RL56;
        int iM211RL60 = m211RL(iM211RL55, 10);
        int iM211RL61 = m211RL(iM211RL56 + m216f5(iM211RL59, iM211RL57, iM211RL60) + this.f1021X[3] + 1352829926, 12) + iM211RL58;
        int iM211RL62 = m211RL(iM211RL57, 10);
        int iM211RL63 = m211RL(iM211RL58 + m216f5(iM211RL61, iM211RL59, iM211RL62) + this.f1021X[12] + 1352829926, 6) + iM211RL60;
        int iM211RL64 = m211RL(iM211RL59, 10);
        int iM211RL65 = m211RL(iM211RL28 + m213f2(iM211RL31, iM211RL29, iM211RL32) + this.f1021X[7] + 1518500249, 7) + iM211RL30;
        int iM211RL66 = m211RL(iM211RL29, 10);
        int iM211RL67 = m211RL(iM211RL30 + m213f2(iM211RL65, iM211RL31, iM211RL66) + this.f1021X[4] + 1518500249, 6) + iM211RL32;
        int iM211RL68 = m211RL(iM211RL31, 10);
        int iM211RL69 = m211RL(iM211RL32 + m213f2(iM211RL67, iM211RL65, iM211RL68) + this.f1021X[13] + 1518500249, 8) + iM211RL66;
        int iM211RL70 = m211RL(iM211RL65, 10);
        int iM211RL71 = m211RL(iM211RL66 + m213f2(iM211RL69, iM211RL67, iM211RL70) + this.f1021X[1] + 1518500249, 13) + iM211RL68;
        int iM211RL72 = m211RL(iM211RL67, 10);
        int iM211RL73 = m211RL(iM211RL68 + m213f2(iM211RL71, iM211RL69, iM211RL72) + this.f1021X[10] + 1518500249, 11) + iM211RL70;
        int iM211RL74 = m211RL(iM211RL69, 10);
        int iM211RL75 = m211RL(iM211RL70 + m213f2(iM211RL73, iM211RL71, iM211RL74) + this.f1021X[6] + 1518500249, 9) + iM211RL72;
        int iM211RL76 = m211RL(iM211RL71, 10);
        int iM211RL77 = m211RL(iM211RL72 + m213f2(iM211RL75, iM211RL73, iM211RL76) + this.f1021X[15] + 1518500249, 7) + iM211RL74;
        int iM211RL78 = m211RL(iM211RL73, 10);
        int iM211RL79 = m211RL(iM211RL74 + m213f2(iM211RL77, iM211RL75, iM211RL78) + this.f1021X[3] + 1518500249, 15) + iM211RL76;
        int iM211RL80 = m211RL(iM211RL75, 10);
        int iM211RL81 = m211RL(iM211RL76 + m213f2(iM211RL79, iM211RL77, iM211RL80) + this.f1021X[12] + 1518500249, 7) + iM211RL78;
        int iM211RL82 = m211RL(iM211RL77, 10);
        int iM211RL83 = m211RL(iM211RL78 + m213f2(iM211RL81, iM211RL79, iM211RL82) + this.f1021X[0] + 1518500249, 12) + iM211RL80;
        int iM211RL84 = m211RL(iM211RL79, 10);
        int iM211RL85 = m211RL(iM211RL80 + m213f2(iM211RL83, iM211RL81, iM211RL84) + this.f1021X[9] + 1518500249, 15) + iM211RL82;
        int iM211RL86 = m211RL(iM211RL81, 10);
        int iM211RL87 = m211RL(iM211RL82 + m213f2(iM211RL85, iM211RL83, iM211RL86) + this.f1021X[5] + 1518500249, 9) + iM211RL84;
        int iM211RL88 = m211RL(iM211RL83, 10);
        int iM211RL89 = m211RL(iM211RL84 + m213f2(iM211RL87, iM211RL85, iM211RL88) + this.f1021X[2] + 1518500249, 11) + iM211RL86;
        int iM211RL90 = m211RL(iM211RL85, 10);
        int iM211RL91 = m211RL(iM211RL86 + m213f2(iM211RL89, iM211RL87, iM211RL90) + this.f1021X[14] + 1518500249, 7) + iM211RL88;
        int iM211RL92 = m211RL(iM211RL87, 10);
        int iM211RL93 = m211RL(iM211RL88 + m213f2(iM211RL91, iM211RL89, iM211RL92) + this.f1021X[11] + 1518500249, 13) + iM211RL90;
        int iM211RL94 = m211RL(iM211RL89, 10);
        int iM211RL95 = m211RL(iM211RL90 + m213f2(iM211RL93, iM211RL91, iM211RL94) + this.f1021X[8] + 1518500249, 12) + iM211RL92;
        int iM211RL96 = m211RL(iM211RL91, 10);
        int iM211RL97 = m211RL(iM211RL60 + m215f4(iM211RL63, iM211RL61, iM211RL64) + this.f1021X[6] + 1548603684, 9) + iM211RL62;
        int iM211RL98 = m211RL(iM211RL61, 10);
        int iM211RL99 = m211RL(iM211RL62 + m215f4(iM211RL97, iM211RL63, iM211RL98) + this.f1021X[11] + 1548603684, 13) + iM211RL64;
        int iM211RL100 = m211RL(iM211RL63, 10);
        int iM211RL101 = m211RL(iM211RL64 + m215f4(iM211RL99, iM211RL97, iM211RL100) + this.f1021X[3] + 1548603684, 15) + iM211RL98;
        int iM211RL102 = m211RL(iM211RL97, 10);
        int iM211RL103 = m211RL(iM211RL98 + m215f4(iM211RL101, iM211RL99, iM211RL102) + this.f1021X[7] + 1548603684, 7) + iM211RL100;
        int iM211RL104 = m211RL(iM211RL99, 10);
        int iM211RL105 = m211RL(iM211RL100 + m215f4(iM211RL103, iM211RL101, iM211RL104) + this.f1021X[0] + 1548603684, 12) + iM211RL102;
        int iM211RL106 = m211RL(iM211RL101, 10);
        int iM211RL107 = m211RL(iM211RL102 + m215f4(iM211RL105, iM211RL103, iM211RL106) + this.f1021X[13] + 1548603684, 8) + iM211RL104;
        int iM211RL108 = m211RL(iM211RL103, 10);
        int iM211RL109 = m211RL(iM211RL104 + m215f4(iM211RL107, iM211RL105, iM211RL108) + this.f1021X[5] + 1548603684, 9) + iM211RL106;
        int iM211RL110 = m211RL(iM211RL105, 10);
        int iM211RL111 = m211RL(iM211RL106 + m215f4(iM211RL109, iM211RL107, iM211RL110) + this.f1021X[10] + 1548603684, 11) + iM211RL108;
        int iM211RL112 = m211RL(iM211RL107, 10);
        int iM211RL113 = m211RL(iM211RL108 + m215f4(iM211RL111, iM211RL109, iM211RL112) + this.f1021X[14] + 1548603684, 7) + iM211RL110;
        int iM211RL114 = m211RL(iM211RL109, 10);
        int iM211RL115 = m211RL(iM211RL110 + m215f4(iM211RL113, iM211RL111, iM211RL114) + this.f1021X[15] + 1548603684, 7) + iM211RL112;
        int iM211RL116 = m211RL(iM211RL111, 10);
        int iM211RL117 = m211RL(iM211RL112 + m215f4(iM211RL115, iM211RL113, iM211RL116) + this.f1021X[8] + 1548603684, 12) + iM211RL114;
        int iM211RL118 = m211RL(iM211RL113, 10);
        int iM211RL119 = m211RL(iM211RL114 + m215f4(iM211RL117, iM211RL115, iM211RL118) + this.f1021X[12] + 1548603684, 7) + iM211RL116;
        int iM211RL120 = m211RL(iM211RL115, 10);
        int iM211RL121 = m211RL(iM211RL116 + m215f4(iM211RL119, iM211RL117, iM211RL120) + this.f1021X[4] + 1548603684, 6) + iM211RL118;
        int iM211RL122 = m211RL(iM211RL117, 10);
        int iM211RL123 = m211RL(iM211RL118 + m215f4(iM211RL121, iM211RL119, iM211RL122) + this.f1021X[9] + 1548603684, 15) + iM211RL120;
        int iM211RL124 = m211RL(iM211RL119, 10);
        int iM211RL125 = m211RL(iM211RL120 + m215f4(iM211RL123, iM211RL121, iM211RL124) + this.f1021X[1] + 1548603684, 13) + iM211RL122;
        int iM211RL126 = m211RL(iM211RL121, 10);
        int iM211RL127 = m211RL(iM211RL122 + m215f4(iM211RL125, iM211RL123, iM211RL126) + this.f1021X[2] + 1548603684, 11) + iM211RL124;
        int iM211RL128 = m211RL(iM211RL123, 10);
        int iM211RL129 = m211RL(iM211RL92 + m214f3(iM211RL95, iM211RL93, iM211RL96) + this.f1021X[3] + 1859775393, 11) + iM211RL94;
        int iM211RL130 = m211RL(iM211RL93, 10);
        int iM211RL131 = m211RL(iM211RL94 + m214f3(iM211RL129, iM211RL95, iM211RL130) + this.f1021X[10] + 1859775393, 13) + iM211RL96;
        int iM211RL132 = m211RL(iM211RL95, 10);
        int iM211RL133 = m211RL(iM211RL96 + m214f3(iM211RL131, iM211RL129, iM211RL132) + this.f1021X[14] + 1859775393, 6) + iM211RL130;
        int iM211RL134 = m211RL(iM211RL129, 10);
        int iM211RL135 = m211RL(iM211RL130 + m214f3(iM211RL133, iM211RL131, iM211RL134) + this.f1021X[4] + 1859775393, 7) + iM211RL132;
        int iM211RL136 = m211RL(iM211RL131, 10);
        int iM211RL137 = m211RL(iM211RL132 + m214f3(iM211RL135, iM211RL133, iM211RL136) + this.f1021X[9] + 1859775393, 14) + iM211RL134;
        int iM211RL138 = m211RL(iM211RL133, 10);
        int iM211RL139 = m211RL(iM211RL134 + m214f3(iM211RL137, iM211RL135, iM211RL138) + this.f1021X[15] + 1859775393, 9) + iM211RL136;
        int iM211RL140 = m211RL(iM211RL135, 10);
        int iM211RL141 = m211RL(iM211RL136 + m214f3(iM211RL139, iM211RL137, iM211RL140) + this.f1021X[8] + 1859775393, 13) + iM211RL138;
        int iM211RL142 = m211RL(iM211RL137, 10);
        int iM211RL143 = m211RL(iM211RL138 + m214f3(iM211RL141, iM211RL139, iM211RL142) + this.f1021X[1] + 1859775393, 15) + iM211RL140;
        int iM211RL144 = m211RL(iM211RL139, 10);
        int iM211RL145 = m211RL(iM211RL140 + m214f3(iM211RL143, iM211RL141, iM211RL144) + this.f1021X[2] + 1859775393, 14) + iM211RL142;
        int iM211RL146 = m211RL(iM211RL141, 10);
        int iM211RL147 = m211RL(iM211RL142 + m214f3(iM211RL145, iM211RL143, iM211RL146) + this.f1021X[7] + 1859775393, 8) + iM211RL144;
        int iM211RL148 = m211RL(iM211RL143, 10);
        int iM211RL149 = m211RL(iM211RL144 + m214f3(iM211RL147, iM211RL145, iM211RL148) + this.f1021X[0] + 1859775393, 13) + iM211RL146;
        int iM211RL150 = m211RL(iM211RL145, 10);
        int iM211RL151 = m211RL(iM211RL146 + m214f3(iM211RL149, iM211RL147, iM211RL150) + this.f1021X[6] + 1859775393, 6) + iM211RL148;
        int iM211RL152 = m211RL(iM211RL147, 10);
        int iM211RL153 = m211RL(iM211RL148 + m214f3(iM211RL151, iM211RL149, iM211RL152) + this.f1021X[13] + 1859775393, 5) + iM211RL150;
        int iM211RL154 = m211RL(iM211RL149, 10);
        int iM211RL155 = m211RL(iM211RL150 + m214f3(iM211RL153, iM211RL151, iM211RL154) + this.f1021X[11] + 1859775393, 12) + iM211RL152;
        int iM211RL156 = m211RL(iM211RL151, 10);
        int iM211RL157 = m211RL(iM211RL152 + m214f3(iM211RL155, iM211RL153, iM211RL156) + this.f1021X[5] + 1859775393, 7) + iM211RL154;
        int iM211RL158 = m211RL(iM211RL153, 10);
        int iM211RL159 = m211RL(iM211RL154 + m214f3(iM211RL157, iM211RL155, iM211RL158) + this.f1021X[12] + 1859775393, 5) + iM211RL156;
        int iM211RL160 = m211RL(iM211RL155, 10);
        int iM211RL161 = m211RL(iM211RL124 + m214f3(iM211RL127, iM211RL125, iM211RL128) + this.f1021X[15] + 1836072691, 9) + iM211RL126;
        int iM211RL162 = m211RL(iM211RL125, 10);
        int iM211RL163 = m211RL(iM211RL126 + m214f3(iM211RL161, iM211RL127, iM211RL162) + this.f1021X[5] + 1836072691, 7) + iM211RL128;
        int iM211RL164 = m211RL(iM211RL127, 10);
        int iM211RL165 = m211RL(iM211RL128 + m214f3(iM211RL163, iM211RL161, iM211RL164) + this.f1021X[1] + 1836072691, 15) + iM211RL162;
        int iM211RL166 = m211RL(iM211RL161, 10);
        int iM211RL167 = m211RL(iM211RL162 + m214f3(iM211RL165, iM211RL163, iM211RL166) + this.f1021X[3] + 1836072691, 11) + iM211RL164;
        int iM211RL168 = m211RL(iM211RL163, 10);
        int iM211RL169 = m211RL(iM211RL164 + m214f3(iM211RL167, iM211RL165, iM211RL168) + this.f1021X[7] + 1836072691, 8) + iM211RL166;
        int iM211RL170 = m211RL(iM211RL165, 10);
        int iM211RL171 = m211RL(iM211RL166 + m214f3(iM211RL169, iM211RL167, iM211RL170) + this.f1021X[14] + 1836072691, 6) + iM211RL168;
        int iM211RL172 = m211RL(iM211RL167, 10);
        int iM211RL173 = m211RL(iM211RL168 + m214f3(iM211RL171, iM211RL169, iM211RL172) + this.f1021X[6] + 1836072691, 6) + iM211RL170;
        int iM211RL174 = m211RL(iM211RL169, 10);
        int iM211RL175 = m211RL(iM211RL170 + m214f3(iM211RL173, iM211RL171, iM211RL174) + this.f1021X[9] + 1836072691, 14) + iM211RL172;
        int iM211RL176 = m211RL(iM211RL171, 10);
        int iM211RL177 = m211RL(iM211RL172 + m214f3(iM211RL175, iM211RL173, iM211RL176) + this.f1021X[11] + 1836072691, 12) + iM211RL174;
        int iM211RL178 = m211RL(iM211RL173, 10);
        int iM211RL179 = m211RL(iM211RL174 + m214f3(iM211RL177, iM211RL175, iM211RL178) + this.f1021X[8] + 1836072691, 13) + iM211RL176;
        int iM211RL180 = m211RL(iM211RL175, 10);
        int iM211RL181 = m211RL(iM211RL176 + m214f3(iM211RL179, iM211RL177, iM211RL180) + this.f1021X[12] + 1836072691, 5) + iM211RL178;
        int iM211RL182 = m211RL(iM211RL177, 10);
        int iM211RL183 = m211RL(iM211RL178 + m214f3(iM211RL181, iM211RL179, iM211RL182) + this.f1021X[2] + 1836072691, 14) + iM211RL180;
        int iM211RL184 = m211RL(iM211RL179, 10);
        int iM211RL185 = m211RL(iM211RL180 + m214f3(iM211RL183, iM211RL181, iM211RL184) + this.f1021X[10] + 1836072691, 13) + iM211RL182;
        int iM211RL186 = m211RL(iM211RL181, 10);
        int iM211RL187 = m211RL(iM211RL182 + m214f3(iM211RL185, iM211RL183, iM211RL186) + this.f1021X[0] + 1836072691, 13) + iM211RL184;
        int iM211RL188 = m211RL(iM211RL183, 10);
        int iM211RL189 = m211RL(iM211RL184 + m214f3(iM211RL187, iM211RL185, iM211RL188) + this.f1021X[4] + 1836072691, 7) + iM211RL186;
        int iM211RL190 = m211RL(iM211RL185, 10);
        int iM211RL191 = m211RL(iM211RL186 + m214f3(iM211RL189, iM211RL187, iM211RL190) + this.f1021X[13] + 1836072691, 5) + iM211RL188;
        int iM211RL192 = m211RL(iM211RL187, 10);
        int iM211RL193 = m211RL(((iM211RL156 + m215f4(iM211RL159, iM211RL157, iM211RL160)) + this.f1021X[1]) - 1894007588, 11) + iM211RL158;
        int iM211RL194 = m211RL(iM211RL157, 10);
        int iM211RL195 = m211RL(((iM211RL158 + m215f4(iM211RL193, iM211RL159, iM211RL194)) + this.f1021X[9]) - 1894007588, 12) + iM211RL160;
        int iM211RL196 = m211RL(iM211RL159, 10);
        int iM211RL197 = m211RL(((iM211RL160 + m215f4(iM211RL195, iM211RL193, iM211RL196)) + this.f1021X[11]) - 1894007588, 14) + iM211RL194;
        int iM211RL198 = m211RL(iM211RL193, 10);
        int iM211RL199 = m211RL(((iM211RL194 + m215f4(iM211RL197, iM211RL195, iM211RL198)) + this.f1021X[10]) - 1894007588, 15) + iM211RL196;
        int iM211RL200 = m211RL(iM211RL195, 10);
        int iM211RL201 = m211RL(((iM211RL196 + m215f4(iM211RL199, iM211RL197, iM211RL200)) + this.f1021X[0]) - 1894007588, 14) + iM211RL198;
        int iM211RL202 = m211RL(iM211RL197, 10);
        int iM211RL203 = m211RL(((iM211RL198 + m215f4(iM211RL201, iM211RL199, iM211RL202)) + this.f1021X[8]) - 1894007588, 15) + iM211RL200;
        int iM211RL204 = m211RL(iM211RL199, 10);
        int iM211RL205 = m211RL(((iM211RL200 + m215f4(iM211RL203, iM211RL201, iM211RL204)) + this.f1021X[12]) - 1894007588, 9) + iM211RL202;
        int iM211RL206 = m211RL(iM211RL201, 10);
        int iM211RL207 = m211RL(((iM211RL202 + m215f4(iM211RL205, iM211RL203, iM211RL206)) + this.f1021X[4]) - 1894007588, 8) + iM211RL204;
        int iM211RL208 = m211RL(iM211RL203, 10);
        int iM211RL209 = m211RL(((iM211RL204 + m215f4(iM211RL207, iM211RL205, iM211RL208)) + this.f1021X[13]) - 1894007588, 9) + iM211RL206;
        int iM211RL210 = m211RL(iM211RL205, 10);
        int iM211RL211 = m211RL(((iM211RL206 + m215f4(iM211RL209, iM211RL207, iM211RL210)) + this.f1021X[3]) - 1894007588, 14) + iM211RL208;
        int iM211RL212 = m211RL(iM211RL207, 10);
        int iM211RL213 = m211RL(((iM211RL208 + m215f4(iM211RL211, iM211RL209, iM211RL212)) + this.f1021X[7]) - 1894007588, 5) + iM211RL210;
        int iM211RL214 = m211RL(iM211RL209, 10);
        int iM211RL215 = m211RL(((iM211RL210 + m215f4(iM211RL213, iM211RL211, iM211RL214)) + this.f1021X[15]) - 1894007588, 6) + iM211RL212;
        int iM211RL216 = m211RL(iM211RL211, 10);
        int iM211RL217 = m211RL(((iM211RL212 + m215f4(iM211RL215, iM211RL213, iM211RL216)) + this.f1021X[14]) - 1894007588, 8) + iM211RL214;
        int iM211RL218 = m211RL(iM211RL213, 10);
        int iM211RL219 = m211RL(((iM211RL214 + m215f4(iM211RL217, iM211RL215, iM211RL218)) + this.f1021X[5]) - 1894007588, 6) + iM211RL216;
        int iM211RL220 = m211RL(iM211RL215, 10);
        int iM211RL221 = m211RL(((iM211RL216 + m215f4(iM211RL219, iM211RL217, iM211RL220)) + this.f1021X[6]) - 1894007588, 5) + iM211RL218;
        int iM211RL222 = m211RL(iM211RL217, 10);
        int iM211RL223 = m211RL(((iM211RL218 + m215f4(iM211RL221, iM211RL219, iM211RL222)) + this.f1021X[2]) - 1894007588, 12) + iM211RL220;
        int iM211RL224 = m211RL(iM211RL219, 10);
        int iM211RL225 = m211RL(iM211RL188 + m213f2(iM211RL191, iM211RL189, iM211RL192) + this.f1021X[8] + 2053994217, 15) + iM211RL190;
        int iM211RL226 = m211RL(iM211RL189, 10);
        int iM211RL227 = m211RL(iM211RL190 + m213f2(iM211RL225, iM211RL191, iM211RL226) + this.f1021X[6] + 2053994217, 5) + iM211RL192;
        int iM211RL228 = m211RL(iM211RL191, 10);
        int iM211RL229 = m211RL(iM211RL192 + m213f2(iM211RL227, iM211RL225, iM211RL228) + this.f1021X[4] + 2053994217, 8) + iM211RL226;
        int iM211RL230 = m211RL(iM211RL225, 10);
        int iM211RL231 = m211RL(iM211RL226 + m213f2(iM211RL229, iM211RL227, iM211RL230) + this.f1021X[1] + 2053994217, 11) + iM211RL228;
        int iM211RL232 = m211RL(iM211RL227, 10);
        int iM211RL233 = m211RL(iM211RL228 + m213f2(iM211RL231, iM211RL229, iM211RL232) + this.f1021X[3] + 2053994217, 14) + iM211RL230;
        int iM211RL234 = m211RL(iM211RL229, 10);
        int iM211RL235 = m211RL(iM211RL230 + m213f2(iM211RL233, iM211RL231, iM211RL234) + this.f1021X[11] + 2053994217, 14) + iM211RL232;
        int iM211RL236 = m211RL(iM211RL231, 10);
        int iM211RL237 = m211RL(iM211RL232 + m213f2(iM211RL235, iM211RL233, iM211RL236) + this.f1021X[15] + 2053994217, 6) + iM211RL234;
        int iM211RL238 = m211RL(iM211RL233, 10);
        int iM211RL239 = m211RL(iM211RL234 + m213f2(iM211RL237, iM211RL235, iM211RL238) + this.f1021X[0] + 2053994217, 14) + iM211RL236;
        int iM211RL240 = m211RL(iM211RL235, 10);
        int iM211RL241 = m211RL(iM211RL236 + m213f2(iM211RL239, iM211RL237, iM211RL240) + this.f1021X[5] + 2053994217, 6) + iM211RL238;
        int iM211RL242 = m211RL(iM211RL237, 10);
        int iM211RL243 = m211RL(iM211RL238 + m213f2(iM211RL241, iM211RL239, iM211RL242) + this.f1021X[12] + 2053994217, 9) + iM211RL240;
        int iM211RL244 = m211RL(iM211RL239, 10);
        int iM211RL245 = m211RL(iM211RL240 + m213f2(iM211RL243, iM211RL241, iM211RL244) + this.f1021X[2] + 2053994217, 12) + iM211RL242;
        int iM211RL246 = m211RL(iM211RL241, 10);
        int iM211RL247 = m211RL(iM211RL242 + m213f2(iM211RL245, iM211RL243, iM211RL246) + this.f1021X[13] + 2053994217, 9) + iM211RL244;
        int iM211RL248 = m211RL(iM211RL243, 10);
        int iM211RL249 = m211RL(iM211RL244 + m213f2(iM211RL247, iM211RL245, iM211RL248) + this.f1021X[9] + 2053994217, 12) + iM211RL246;
        int iM211RL250 = m211RL(iM211RL245, 10);
        int iM211RL251 = m211RL(iM211RL246 + m213f2(iM211RL249, iM211RL247, iM211RL250) + this.f1021X[7] + 2053994217, 5) + iM211RL248;
        int iM211RL252 = m211RL(iM211RL247, 10);
        int iM211RL253 = m211RL(iM211RL248 + m213f2(iM211RL251, iM211RL249, iM211RL252) + this.f1021X[10] + 2053994217, 15) + iM211RL250;
        int iM211RL254 = m211RL(iM211RL249, 10);
        int iM211RL255 = m211RL(iM211RL250 + m213f2(iM211RL253, iM211RL251, iM211RL254) + this.f1021X[14] + 2053994217, 8) + iM211RL252;
        int iM211RL256 = m211RL(iM211RL251, 10);
        int iM211RL257 = m211RL(((iM211RL220 + m216f5(iM211RL223, iM211RL221, iM211RL224)) + this.f1021X[4]) - 1454113458, 9) + iM211RL222;
        int iM211RL258 = m211RL(iM211RL221, 10);
        int iM211RL259 = m211RL(((iM211RL222 + m216f5(iM211RL257, iM211RL223, iM211RL258)) + this.f1021X[0]) - 1454113458, 15) + iM211RL224;
        int iM211RL260 = m211RL(iM211RL223, 10);
        int iM211RL261 = m211RL(((iM211RL224 + m216f5(iM211RL259, iM211RL257, iM211RL260)) + this.f1021X[5]) - 1454113458, 5) + iM211RL258;
        int iM211RL262 = m211RL(iM211RL257, 10);
        int iM211RL263 = m211RL(((iM211RL258 + m216f5(iM211RL261, iM211RL259, iM211RL262)) + this.f1021X[9]) - 1454113458, 11) + iM211RL260;
        int iM211RL264 = m211RL(iM211RL259, 10);
        int iM211RL265 = m211RL(((iM211RL260 + m216f5(iM211RL263, iM211RL261, iM211RL264)) + this.f1021X[7]) - 1454113458, 6) + iM211RL262;
        int iM211RL266 = m211RL(iM211RL261, 10);
        int iM211RL267 = m211RL(((iM211RL262 + m216f5(iM211RL265, iM211RL263, iM211RL266)) + this.f1021X[12]) - 1454113458, 8) + iM211RL264;
        int iM211RL268 = m211RL(iM211RL263, 10);
        int iM211RL269 = m211RL(((iM211RL264 + m216f5(iM211RL267, iM211RL265, iM211RL268)) + this.f1021X[2]) - 1454113458, 13) + iM211RL266;
        int iM211RL270 = m211RL(iM211RL265, 10);
        int iM211RL271 = m211RL(((iM211RL266 + m216f5(iM211RL269, iM211RL267, iM211RL270)) + this.f1021X[10]) - 1454113458, 12) + iM211RL268;
        int iM211RL272 = m211RL(iM211RL267, 10);
        int iM211RL273 = m211RL(((iM211RL268 + m216f5(iM211RL271, iM211RL269, iM211RL272)) + this.f1021X[14]) - 1454113458, 5) + iM211RL270;
        int iM211RL274 = m211RL(iM211RL269, 10);
        int iM211RL275 = m211RL(((iM211RL270 + m216f5(iM211RL273, iM211RL271, iM211RL274)) + this.f1021X[1]) - 1454113458, 12) + iM211RL272;
        int iM211RL276 = m211RL(iM211RL271, 10);
        int iM211RL277 = m211RL(((iM211RL272 + m216f5(iM211RL275, iM211RL273, iM211RL276)) + this.f1021X[3]) - 1454113458, 13) + iM211RL274;
        int iM211RL278 = m211RL(iM211RL273, 10);
        int iM211RL279 = m211RL(((iM211RL274 + m216f5(iM211RL277, iM211RL275, iM211RL278)) + this.f1021X[8]) - 1454113458, 14) + iM211RL276;
        int iM211RL280 = m211RL(iM211RL275, 10);
        int iM211RL281 = m211RL(((iM211RL276 + m216f5(iM211RL279, iM211RL277, iM211RL280)) + this.f1021X[11]) - 1454113458, 11) + iM211RL278;
        int iM211RL282 = m211RL(iM211RL277, 10);
        int iM211RL283 = m211RL(((iM211RL278 + m216f5(iM211RL281, iM211RL279, iM211RL282)) + this.f1021X[6]) - 1454113458, 8) + iM211RL280;
        int iM211RL284 = m211RL(iM211RL279, 10);
        int iM211RL285 = m211RL(((iM211RL280 + m216f5(iM211RL283, iM211RL281, iM211RL284)) + this.f1021X[15]) - 1454113458, 5) + iM211RL282;
        int iM211RL286 = m211RL(iM211RL281, 10);
        int iM211RL287 = m211RL(((iM211RL282 + m216f5(iM211RL285, iM211RL283, iM211RL286)) + this.f1021X[13]) - 1454113458, 6) + iM211RL284;
        int iM211RL288 = m211RL(iM211RL283, 10);
        int iM211RL289 = m211RL(iM211RL252 + m212f1(iM211RL255, iM211RL253, iM211RL256) + this.f1021X[12], 8) + iM211RL254;
        int iM211RL290 = m211RL(iM211RL253, 10);
        int iM211RL291 = m211RL(iM211RL254 + m212f1(iM211RL289, iM211RL255, iM211RL290) + this.f1021X[15], 5) + iM211RL256;
        int iM211RL292 = m211RL(iM211RL255, 10);
        int iM211RL293 = m211RL(iM211RL256 + m212f1(iM211RL291, iM211RL289, iM211RL292) + this.f1021X[10], 12) + iM211RL290;
        int iM211RL294 = m211RL(iM211RL289, 10);
        int iM211RL295 = m211RL(iM211RL290 + m212f1(iM211RL293, iM211RL291, iM211RL294) + this.f1021X[4], 9) + iM211RL292;
        int iM211RL296 = m211RL(iM211RL291, 10);
        int iM211RL297 = m211RL(iM211RL292 + m212f1(iM211RL295, iM211RL293, iM211RL296) + this.f1021X[1], 12) + iM211RL294;
        int iM211RL298 = m211RL(iM211RL293, 10);
        int iM211RL299 = m211RL(iM211RL294 + m212f1(iM211RL297, iM211RL295, iM211RL298) + this.f1021X[5], 5) + iM211RL296;
        int iM211RL300 = m211RL(iM211RL295, 10);
        int iM211RL301 = m211RL(iM211RL296 + m212f1(iM211RL299, iM211RL297, iM211RL300) + this.f1021X[8], 14) + iM211RL298;
        int iM211RL302 = m211RL(iM211RL297, 10);
        int iM211RL303 = m211RL(iM211RL298 + m212f1(iM211RL301, iM211RL299, iM211RL302) + this.f1021X[7], 6) + iM211RL300;
        int iM211RL304 = m211RL(iM211RL299, 10);
        int iM211RL305 = m211RL(iM211RL300 + m212f1(iM211RL303, iM211RL301, iM211RL304) + this.f1021X[6], 8) + iM211RL302;
        int iM211RL306 = m211RL(iM211RL301, 10);
        int iM211RL307 = m211RL(iM211RL302 + m212f1(iM211RL305, iM211RL303, iM211RL306) + this.f1021X[2], 13) + iM211RL304;
        int iM211RL308 = m211RL(iM211RL303, 10);
        int iM211RL309 = m211RL(iM211RL304 + m212f1(iM211RL307, iM211RL305, iM211RL308) + this.f1021X[13], 6) + iM211RL306;
        int iM211RL310 = m211RL(iM211RL305, 10);
        int iM211RL311 = m211RL(iM211RL306 + m212f1(iM211RL309, iM211RL307, iM211RL310) + this.f1021X[14], 5) + iM211RL308;
        int iM211RL312 = m211RL(iM211RL307, 10);
        int iM211RL313 = m211RL(iM211RL308 + m212f1(iM211RL311, iM211RL309, iM211RL312) + this.f1021X[0], 15) + iM211RL310;
        int iM211RL314 = m211RL(iM211RL309, 10);
        int iM211RL315 = m211RL(iM211RL310 + m212f1(iM211RL313, iM211RL311, iM211RL314) + this.f1021X[3], 13) + iM211RL312;
        int iM211RL316 = m211RL(iM211RL311, 10);
        int iM211RL317 = m211RL(iM211RL312 + m212f1(iM211RL315, iM211RL313, iM211RL316) + this.f1021X[9], 11) + iM211RL314;
        int iM211RL318 = m211RL(iM211RL313, 10);
        int iM211RL319 = m211RL(iM211RL314 + m212f1(iM211RL317, iM211RL315, iM211RL318) + this.f1021X[11], 11) + iM211RL316;
        int iM211RL320 = m211RL(iM211RL315, 10) + iM211RL285 + this.f1017H1;
        this.f1017H1 = this.f1018H2 + iM211RL288 + iM211RL318;
        this.f1018H2 = this.f1019H3 + iM211RL286 + iM211RL316;
        this.f1019H3 = this.f1020H4 + iM211RL284 + iM211RL319;
        this.f1020H4 = this.f1016H0 + iM211RL287 + iM211RL317;
        this.f1016H0 = iM211RL320;
        this.xOff = 0;
        int i6 = 0;
        while (true) {
            int[] iArr = this.f1021X;
            if (i6 == iArr.length) {
                return;
            }
            iArr[i6] = 0;
            i6++;
        }
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processLength(long j) {
        if (this.xOff > 14) {
            processBlock();
        }
        int[] iArr = this.f1021X;
        iArr[14] = (int) ((-1) & j);
        iArr[15] = (int) (j >>> 32);
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processWord(byte[] bArr, int i) {
        int[] iArr = this.f1021X;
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
        this.f1016H0 = 1732584193;
        this.f1017H1 = -271733879;
        this.f1018H2 = -1732584194;
        this.f1019H3 = 271733878;
        this.f1020H4 = -1009589776;
        this.xOff = 0;
        int i = 0;
        while (true) {
            int[] iArr = this.f1021X;
            if (i == iArr.length) {
                return;
            }
            iArr[i] = 0;
            i++;
        }
    }

    @Override // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable) {
        copyIn((RIPEMD160Digest) memoable);
    }
}
