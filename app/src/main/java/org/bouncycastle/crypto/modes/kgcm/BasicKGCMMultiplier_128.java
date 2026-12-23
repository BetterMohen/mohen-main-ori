package org.bouncycastle.crypto.modes.kgcm;

/* JADX INFO: loaded from: classes2.dex */
public class BasicKGCMMultiplier_128 implements KGCMMultiplier {

    /* JADX INFO: renamed from: H */
    private final long[] f1326H = new long[2];

    @Override // org.bouncycastle.crypto.modes.kgcm.KGCMMultiplier
    public void init(long[] jArr) {
        KGCMUtil_128.copy(jArr, this.f1326H);
    }

    @Override // org.bouncycastle.crypto.modes.kgcm.KGCMMultiplier
    public void multiplyH(long[] jArr) {
        KGCMUtil_128.multiply(jArr, this.f1326H, jArr);
    }
}
