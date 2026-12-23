package org.bouncycastle.jce.spec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public class GOST3410PublicKeyParameterSetSpec {

    /* JADX INFO: renamed from: a */
    private BigInteger f1485a;

    /* JADX INFO: renamed from: p */
    private BigInteger f1486p;

    /* JADX INFO: renamed from: q */
    private BigInteger f1487q;

    public GOST3410PublicKeyParameterSetSpec(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f1486p = bigInteger;
        this.f1487q = bigInteger2;
        this.f1485a = bigInteger3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GOST3410PublicKeyParameterSetSpec)) {
            return false;
        }
        GOST3410PublicKeyParameterSetSpec gOST3410PublicKeyParameterSetSpec = (GOST3410PublicKeyParameterSetSpec) obj;
        return this.f1485a.equals(gOST3410PublicKeyParameterSetSpec.f1485a) && this.f1486p.equals(gOST3410PublicKeyParameterSetSpec.f1486p) && this.f1487q.equals(gOST3410PublicKeyParameterSetSpec.f1487q);
    }

    public BigInteger getA() {
        return this.f1485a;
    }

    public BigInteger getP() {
        return this.f1486p;
    }

    public BigInteger getQ() {
        return this.f1487q;
    }

    public int hashCode() {
        return (this.f1485a.hashCode() ^ this.f1486p.hashCode()) ^ this.f1487q.hashCode();
    }
}
