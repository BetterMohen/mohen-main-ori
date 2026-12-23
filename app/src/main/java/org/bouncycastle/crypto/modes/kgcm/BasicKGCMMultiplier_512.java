package org.bouncycastle.crypto.modes.kgcm;

/* JADX INFO: loaded from: classes2.dex */
public class BasicKGCMMultiplier_512 implements KGCMMultiplier {

    /* JADX INFO: renamed from: H */
    private final long[] f1328H = new long[8];

    @Override // org.bouncycastle.crypto.modes.kgcm.KGCMMultiplier
    public void init(long[] jArr) {
        KGCMUtil_512.copy(jArr, this.f1328H);
    }

    @Override // org.bouncycastle.crypto.modes.kgcm.KGCMMultiplier
    public void multiplyH(long[] jArr) {
        KGCMUtil_512.multiply(jArr, this.f1328H, jArr);
    }
}
