package org.bouncycastle.jce.spec;

import java.math.BigInteger;
import java.security.spec.KeySpec;

/* JADX INFO: loaded from: classes2.dex */
public class GOST3410PublicKeySpec implements KeySpec {

    /* JADX INFO: renamed from: a */
    private BigInteger f1488a;

    /* JADX INFO: renamed from: p */
    private BigInteger f1489p;

    /* JADX INFO: renamed from: q */
    private BigInteger f1490q;

    /* JADX INFO: renamed from: y */
    private BigInteger f1491y;

    public GOST3410PublicKeySpec(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this.f1491y = bigInteger;
        this.f1489p = bigInteger2;
        this.f1490q = bigInteger3;
        this.f1488a = bigInteger4;
    }

    public BigInteger getA() {
        return this.f1488a;
    }

    public BigInteger getP() {
        return this.f1489p;
    }

    public BigInteger getQ() {
        return this.f1490q;
    }

    public BigInteger getY() {
        return this.f1491y;
    }
}
