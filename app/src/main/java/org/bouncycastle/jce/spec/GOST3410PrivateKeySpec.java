package org.bouncycastle.jce.spec;

import java.math.BigInteger;
import java.security.spec.KeySpec;

/* JADX INFO: loaded from: classes2.dex */
public class GOST3410PrivateKeySpec implements KeySpec {

    /* JADX INFO: renamed from: a */
    private BigInteger f1481a;

    /* JADX INFO: renamed from: p */
    private BigInteger f1482p;

    /* JADX INFO: renamed from: q */
    private BigInteger f1483q;

    /* JADX INFO: renamed from: x */
    private BigInteger f1484x;

    public GOST3410PrivateKeySpec(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this.f1484x = bigInteger;
        this.f1482p = bigInteger2;
        this.f1483q = bigInteger3;
        this.f1481a = bigInteger4;
    }

    public BigInteger getA() {
        return this.f1481a;
    }

    public BigInteger getP() {
        return this.f1482p;
    }

    public BigInteger getQ() {
        return this.f1483q;
    }

    public BigInteger getX() {
        return this.f1484x;
    }
}
