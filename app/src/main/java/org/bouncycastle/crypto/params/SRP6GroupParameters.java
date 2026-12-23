package org.bouncycastle.crypto.params;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public class SRP6GroupParameters {

    /* JADX INFO: renamed from: N */
    private BigInteger f1395N;

    /* JADX INFO: renamed from: g */
    private BigInteger f1396g;

    public SRP6GroupParameters(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f1395N = bigInteger;
        this.f1396g = bigInteger2;
    }

    public BigInteger getG() {
        return this.f1396g;
    }

    public BigInteger getN() {
        return this.f1395N;
    }
}
