package org.bouncycastle.jce.spec;

import org.bouncycastle.math.p025ec.ECPoint;

/* JADX INFO: loaded from: classes2.dex */
public class ECPublicKeySpec extends ECKeySpec {

    /* JADX INFO: renamed from: q */
    private ECPoint f1476q;

    public ECPublicKeySpec(ECPoint eCPoint, ECParameterSpec eCParameterSpec) {
        super(eCParameterSpec);
        this.f1476q = eCPoint.getCurve() != null ? eCPoint.normalize() : eCPoint;
    }

    public ECPoint getQ() {
        return this.f1476q;
    }
}
