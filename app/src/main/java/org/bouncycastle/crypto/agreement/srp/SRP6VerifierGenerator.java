package org.bouncycastle.crypto.agreement.srp;

import java.math.BigInteger;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.params.SRP6GroupParameters;

/* JADX INFO: loaded from: classes2.dex */
public class SRP6VerifierGenerator {

    /* JADX INFO: renamed from: N */
    protected BigInteger f950N;
    protected Digest digest;

    /* JADX INFO: renamed from: g */
    protected BigInteger f951g;

    public BigInteger generateVerifier(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return this.f951g.modPow(SRP6Util.calculateX(this.digest, this.f950N, bArr, bArr2, bArr3), this.f950N);
    }

    public void init(BigInteger bigInteger, BigInteger bigInteger2, Digest digest) {
        this.f950N = bigInteger;
        this.f951g = bigInteger2;
        this.digest = digest;
    }

    public void init(SRP6GroupParameters sRP6GroupParameters, Digest digest) {
        this.f950N = sRP6GroupParameters.getN();
        this.f951g = sRP6GroupParameters.getG();
        this.digest = digest;
    }
}
