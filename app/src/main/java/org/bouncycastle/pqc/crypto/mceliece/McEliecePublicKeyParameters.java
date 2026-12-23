package org.bouncycastle.pqc.crypto.mceliece;

import org.bouncycastle.pqc.math.linearalgebra.GF2Matrix;

/* JADX INFO: loaded from: classes3.dex */
public class McEliecePublicKeyParameters extends McElieceKeyParameters {

    /* JADX INFO: renamed from: g */
    private GF2Matrix f1719g;

    /* JADX INFO: renamed from: n */
    private int f1720n;

    /* JADX INFO: renamed from: t */
    private int f1721t;

    public McEliecePublicKeyParameters(int i, int i2, GF2Matrix gF2Matrix) {
        super(false, null);
        this.f1720n = i;
        this.f1721t = i2;
        this.f1719g = new GF2Matrix(gF2Matrix);
    }

    public GF2Matrix getG() {
        return this.f1719g;
    }

    public int getK() {
        return this.f1719g.getNumRows();
    }

    public int getN() {
        return this.f1720n;
    }

    public int getT() {
        return this.f1721t;
    }
}
