package org.bouncycastle.crypto.p019ec;

import org.bouncycastle.math.p025ec.ECPoint;

/* JADX INFO: loaded from: classes2.dex */
public class ECPair {

    /* JADX INFO: renamed from: x */
    private final ECPoint f1094x;

    /* JADX INFO: renamed from: y */
    private final ECPoint f1095y;

    public ECPair(ECPoint eCPoint, ECPoint eCPoint2) {
        this.f1094x = eCPoint;
        this.f1095y = eCPoint2;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ECPair) {
            return equals((ECPair) obj);
        }
        return false;
    }

    public boolean equals(ECPair eCPair) {
        return eCPair.getX().equals(getX()) && eCPair.getY().equals(getY());
    }

    public ECPoint getX() {
        return this.f1094x;
    }

    public ECPoint getY() {
        return this.f1095y;
    }

    public int hashCode() {
        return this.f1094x.hashCode() + (this.f1095y.hashCode() * 37);
    }
}
