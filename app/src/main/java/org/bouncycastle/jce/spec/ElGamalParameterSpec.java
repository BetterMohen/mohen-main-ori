package org.bouncycastle.jce.spec;

import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: classes2.dex */
public class ElGamalParameterSpec implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: g */
    private BigInteger f1477g;

    /* JADX INFO: renamed from: p */
    private BigInteger f1478p;

    public ElGamalParameterSpec(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f1478p = bigInteger;
        this.f1477g = bigInteger2;
    }

    public BigInteger getG() {
        return this.f1477g;
    }

    public BigInteger getP() {
        return this.f1478p;
    }
}
