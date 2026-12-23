package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;

/* JADX INFO: loaded from: classes2.dex */
public class GOST3410Parameters implements CipherParameters {

    /* JADX INFO: renamed from: a */
    private BigInteger f1370a;

    /* JADX INFO: renamed from: p */
    private BigInteger f1371p;

    /* JADX INFO: renamed from: q */
    private BigInteger f1372q;
    private GOST3410ValidationParameters validation;

    public GOST3410Parameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f1371p = bigInteger;
        this.f1372q = bigInteger2;
        this.f1370a = bigInteger3;
    }

    public GOST3410Parameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, GOST3410ValidationParameters gOST3410ValidationParameters) {
        this.f1370a = bigInteger3;
        this.f1371p = bigInteger;
        this.f1372q = bigInteger2;
        this.validation = gOST3410ValidationParameters;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GOST3410Parameters)) {
            return false;
        }
        GOST3410Parameters gOST3410Parameters = (GOST3410Parameters) obj;
        return gOST3410Parameters.getP().equals(this.f1371p) && gOST3410Parameters.getQ().equals(this.f1372q) && gOST3410Parameters.getA().equals(this.f1370a);
    }

    public BigInteger getA() {
        return this.f1370a;
    }

    public BigInteger getP() {
        return this.f1371p;
    }

    public BigInteger getQ() {
        return this.f1372q;
    }

    public GOST3410ValidationParameters getValidationParameters() {
        return this.validation;
    }

    public int hashCode() {
        return (this.f1371p.hashCode() ^ this.f1372q.hashCode()) ^ this.f1370a.hashCode();
    }
}
