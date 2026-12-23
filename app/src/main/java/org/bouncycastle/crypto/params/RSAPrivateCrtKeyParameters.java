package org.bouncycastle.crypto.params;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public class RSAPrivateCrtKeyParameters extends RSAKeyParameters {

    /* JADX INFO: renamed from: dP */
    private BigInteger f1390dP;

    /* JADX INFO: renamed from: dQ */
    private BigInteger f1391dQ;

    /* JADX INFO: renamed from: e */
    private BigInteger f1392e;

    /* JADX INFO: renamed from: p */
    private BigInteger f1393p;

    /* JADX INFO: renamed from: q */
    private BigInteger f1394q;
    private BigInteger qInv;

    public RSAPrivateCrtKeyParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, BigInteger bigInteger6, BigInteger bigInteger7, BigInteger bigInteger8) {
        super(true, bigInteger, bigInteger3);
        this.f1392e = bigInteger2;
        this.f1393p = bigInteger4;
        this.f1394q = bigInteger5;
        this.f1390dP = bigInteger6;
        this.f1391dQ = bigInteger7;
        this.qInv = bigInteger8;
    }

    public BigInteger getDP() {
        return this.f1390dP;
    }

    public BigInteger getDQ() {
        return this.f1391dQ;
    }

    public BigInteger getP() {
        return this.f1393p;
    }

    public BigInteger getPublicExponent() {
        return this.f1392e;
    }

    public BigInteger getQ() {
        return this.f1394q;
    }

    public BigInteger getQInv() {
        return this.qInv;
    }
}
