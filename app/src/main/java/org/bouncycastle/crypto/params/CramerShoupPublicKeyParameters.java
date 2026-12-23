package org.bouncycastle.crypto.params;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public class CramerShoupPublicKeyParameters extends CramerShoupKeyParameters {

    /* JADX INFO: renamed from: c */
    private BigInteger f1342c;

    /* JADX INFO: renamed from: d */
    private BigInteger f1343d;

    /* JADX INFO: renamed from: h */
    private BigInteger f1344h;

    public CramerShoupPublicKeyParameters(CramerShoupParameters cramerShoupParameters, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        super(false, cramerShoupParameters);
        this.f1342c = bigInteger;
        this.f1343d = bigInteger2;
        this.f1344h = bigInteger3;
    }

    @Override // org.bouncycastle.crypto.params.CramerShoupKeyParameters
    public boolean equals(Object obj) {
        if (!(obj instanceof CramerShoupPublicKeyParameters)) {
            return false;
        }
        CramerShoupPublicKeyParameters cramerShoupPublicKeyParameters = (CramerShoupPublicKeyParameters) obj;
        return cramerShoupPublicKeyParameters.getC().equals(this.f1342c) && cramerShoupPublicKeyParameters.getD().equals(this.f1343d) && cramerShoupPublicKeyParameters.getH().equals(this.f1344h) && super.equals(obj);
    }

    public BigInteger getC() {
        return this.f1342c;
    }

    public BigInteger getD() {
        return this.f1343d;
    }

    public BigInteger getH() {
        return this.f1344h;
    }

    @Override // org.bouncycastle.crypto.params.CramerShoupKeyParameters
    public int hashCode() {
        return ((this.f1342c.hashCode() ^ this.f1343d.hashCode()) ^ this.f1344h.hashCode()) ^ super.hashCode();
    }
}
