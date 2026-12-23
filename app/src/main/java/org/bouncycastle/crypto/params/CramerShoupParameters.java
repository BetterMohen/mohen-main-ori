package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.util.Memoable;

/* JADX INFO: loaded from: classes2.dex */
public class CramerShoupParameters implements CipherParameters {

    /* JADX INFO: renamed from: H */
    private Digest f1332H;

    /* JADX INFO: renamed from: g1 */
    private BigInteger f1333g1;

    /* JADX INFO: renamed from: g2 */
    private BigInteger f1334g2;

    /* JADX INFO: renamed from: p */
    private BigInteger f1335p;

    public CramerShoupParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, Digest digest) {
        this.f1335p = bigInteger;
        this.f1333g1 = bigInteger2;
        this.f1334g2 = bigInteger3;
        Digest digest2 = (Digest) ((Memoable) digest).copy();
        this.f1332H = digest2;
        digest2.reset();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CramerShoupParameters)) {
            return false;
        }
        CramerShoupParameters cramerShoupParameters = (CramerShoupParameters) obj;
        return cramerShoupParameters.getP().equals(this.f1335p) && cramerShoupParameters.getG1().equals(this.f1333g1) && cramerShoupParameters.getG2().equals(this.f1334g2);
    }

    public BigInteger getG1() {
        return this.f1333g1;
    }

    public BigInteger getG2() {
        return this.f1334g2;
    }

    public Digest getH() {
        return (Digest) ((Memoable) this.f1332H).copy();
    }

    public BigInteger getP() {
        return this.f1335p;
    }

    public int hashCode() {
        return (getP().hashCode() ^ getG1().hashCode()) ^ getG2().hashCode();
    }
}
