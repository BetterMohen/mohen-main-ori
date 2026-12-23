package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;

/* JADX INFO: loaded from: classes2.dex */
public class DSAParameters implements CipherParameters {

    /* JADX INFO: renamed from: g */
    private BigInteger f1355g;

    /* JADX INFO: renamed from: p */
    private BigInteger f1356p;

    /* JADX INFO: renamed from: q */
    private BigInteger f1357q;
    private DSAValidationParameters validation;

    public DSAParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f1355g = bigInteger3;
        this.f1356p = bigInteger;
        this.f1357q = bigInteger2;
    }

    public DSAParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, DSAValidationParameters dSAValidationParameters) {
        this.f1355g = bigInteger3;
        this.f1356p = bigInteger;
        this.f1357q = bigInteger2;
        this.validation = dSAValidationParameters;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DSAParameters)) {
            return false;
        }
        DSAParameters dSAParameters = (DSAParameters) obj;
        return dSAParameters.getP().equals(this.f1356p) && dSAParameters.getQ().equals(this.f1357q) && dSAParameters.getG().equals(this.f1355g);
    }

    public BigInteger getG() {
        return this.f1355g;
    }

    public BigInteger getP() {
        return this.f1356p;
    }

    public BigInteger getQ() {
        return this.f1357q;
    }

    public DSAValidationParameters getValidationParameters() {
        return this.validation;
    }

    public int hashCode() {
        return (getP().hashCode() ^ getQ().hashCode()) ^ getG().hashCode();
    }
}
