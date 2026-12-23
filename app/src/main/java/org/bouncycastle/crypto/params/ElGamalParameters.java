package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;

/* JADX INFO: loaded from: classes2.dex */
public class ElGamalParameters implements CipherParameters {

    /* JADX INFO: renamed from: g */
    private BigInteger f1365g;

    /* JADX INFO: renamed from: l */
    private int f1366l;

    /* JADX INFO: renamed from: p */
    private BigInteger f1367p;

    public ElGamalParameters(BigInteger bigInteger, BigInteger bigInteger2) {
        this(bigInteger, bigInteger2, 0);
    }

    public ElGamalParameters(BigInteger bigInteger, BigInteger bigInteger2, int i) {
        this.f1365g = bigInteger2;
        this.f1367p = bigInteger;
        this.f1366l = i;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ElGamalParameters)) {
            return false;
        }
        ElGamalParameters elGamalParameters = (ElGamalParameters) obj;
        return elGamalParameters.getP().equals(this.f1367p) && elGamalParameters.getG().equals(this.f1365g) && elGamalParameters.getL() == this.f1366l;
    }

    public BigInteger getG() {
        return this.f1365g;
    }

    public int getL() {
        return this.f1366l;
    }

    public BigInteger getP() {
        return this.f1367p;
    }

    public int hashCode() {
        return (getP().hashCode() ^ getG().hashCode()) + this.f1366l;
    }
}
