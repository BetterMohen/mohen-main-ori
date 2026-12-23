package org.bouncycastle.crypto.params;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public class CramerShoupPrivateKeyParameters extends CramerShoupKeyParameters {

    /* JADX INFO: renamed from: pk */
    private CramerShoupPublicKeyParameters f1336pk;

    /* JADX INFO: renamed from: x1 */
    private BigInteger f1337x1;

    /* JADX INFO: renamed from: x2 */
    private BigInteger f1338x2;

    /* JADX INFO: renamed from: y1 */
    private BigInteger f1339y1;

    /* JADX INFO: renamed from: y2 */
    private BigInteger f1340y2;

    /* JADX INFO: renamed from: z */
    private BigInteger f1341z;

    public CramerShoupPrivateKeyParameters(CramerShoupParameters cramerShoupParameters, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5) {
        super(true, cramerShoupParameters);
        this.f1337x1 = bigInteger;
        this.f1338x2 = bigInteger2;
        this.f1339y1 = bigInteger3;
        this.f1340y2 = bigInteger4;
        this.f1341z = bigInteger5;
    }

    @Override // org.bouncycastle.crypto.params.CramerShoupKeyParameters
    public boolean equals(Object obj) {
        if (!(obj instanceof CramerShoupPrivateKeyParameters)) {
            return false;
        }
        CramerShoupPrivateKeyParameters cramerShoupPrivateKeyParameters = (CramerShoupPrivateKeyParameters) obj;
        return cramerShoupPrivateKeyParameters.getX1().equals(this.f1337x1) && cramerShoupPrivateKeyParameters.getX2().equals(this.f1338x2) && cramerShoupPrivateKeyParameters.getY1().equals(this.f1339y1) && cramerShoupPrivateKeyParameters.getY2().equals(this.f1340y2) && cramerShoupPrivateKeyParameters.getZ().equals(this.f1341z) && super.equals(obj);
    }

    public CramerShoupPublicKeyParameters getPk() {
        return this.f1336pk;
    }

    public BigInteger getX1() {
        return this.f1337x1;
    }

    public BigInteger getX2() {
        return this.f1338x2;
    }

    public BigInteger getY1() {
        return this.f1339y1;
    }

    public BigInteger getY2() {
        return this.f1340y2;
    }

    public BigInteger getZ() {
        return this.f1341z;
    }

    @Override // org.bouncycastle.crypto.params.CramerShoupKeyParameters
    public int hashCode() {
        return ((((this.f1337x1.hashCode() ^ this.f1338x2.hashCode()) ^ this.f1339y1.hashCode()) ^ this.f1340y2.hashCode()) ^ this.f1341z.hashCode()) ^ super.hashCode();
    }

    public void setPk(CramerShoupPublicKeyParameters cramerShoupPublicKeyParameters) {
        this.f1336pk = cramerShoupPublicKeyParameters;
    }
}
