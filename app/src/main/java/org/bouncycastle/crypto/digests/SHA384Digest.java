package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.Memoable;
import org.bouncycastle.util.Pack;

/* JADX INFO: loaded from: classes2.dex */
public class SHA384Digest extends LongDigest {
    private static final int DIGEST_LENGTH = 48;

    public SHA384Digest() {
    }

    public SHA384Digest(SHA384Digest sHA384Digest) {
        super(sHA384Digest);
    }

    public SHA384Digest(byte[] bArr) {
        restoreState(bArr);
    }

    @Override // org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new SHA384Digest(this);
    }

    @Override // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i) {
        finish();
        Pack.longToBigEndian(this.f988H1, bArr, i);
        Pack.longToBigEndian(this.f989H2, bArr, i + 8);
        Pack.longToBigEndian(this.f990H3, bArr, i + 16);
        Pack.longToBigEndian(this.f991H4, bArr, i + 24);
        Pack.longToBigEndian(this.f992H5, bArr, i + 32);
        Pack.longToBigEndian(this.f993H6, bArr, i + 40);
        reset();
        return 48;
    }

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "SHA-384";
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 48;
    }

    @Override // org.bouncycastle.crypto.digests.EncodableDigest
    public byte[] getEncodedState() {
        byte[] bArr = new byte[getEncodedStateSize()];
        super.populateState(bArr);
        return bArr;
    }

    @Override // org.bouncycastle.crypto.digests.LongDigest, org.bouncycastle.crypto.Digest
    public void reset() {
        super.reset();
        this.f988H1 = -3766243637369397544L;
        this.f989H2 = 7105036623409894663L;
        this.f990H3 = -7973340178411365097L;
        this.f991H4 = 1526699215303891257L;
        this.f992H5 = 7436329637833083697L;
        this.f993H6 = -8163818279084223215L;
        this.f994H7 = -2662702644619276377L;
        this.f995H8 = 5167115440072839076L;
    }

    @Override // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable) {
        super.copyIn((SHA384Digest) memoable);
    }
}
