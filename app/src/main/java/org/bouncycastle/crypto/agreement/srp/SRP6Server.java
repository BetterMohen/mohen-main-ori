package org.bouncycastle.crypto.agreement.srp;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.params.SRP6GroupParameters;

/* JADX INFO: loaded from: classes2.dex */
public class SRP6Server {

    /* JADX INFO: renamed from: A */
    protected BigInteger f940A;

    /* JADX INFO: renamed from: B */
    protected BigInteger f941B;
    protected BigInteger Key;

    /* JADX INFO: renamed from: M1 */
    protected BigInteger f942M1;

    /* JADX INFO: renamed from: M2 */
    protected BigInteger f943M2;

    /* JADX INFO: renamed from: N */
    protected BigInteger f944N;

    /* JADX INFO: renamed from: S */
    protected BigInteger f945S;

    /* JADX INFO: renamed from: b */
    protected BigInteger f946b;
    protected Digest digest;

    /* JADX INFO: renamed from: g */
    protected BigInteger f947g;
    protected SecureRandom random;

    /* JADX INFO: renamed from: u */
    protected BigInteger f948u;

    /* JADX INFO: renamed from: v */
    protected BigInteger f949v;

    private BigInteger calculateS() {
        return this.f949v.modPow(this.f948u, this.f944N).multiply(this.f940A).mod(this.f944N).modPow(this.f946b, this.f944N);
    }

    public BigInteger calculateSecret(BigInteger bigInteger) throws CryptoException {
        BigInteger bigIntegerValidatePublicValue = SRP6Util.validatePublicValue(this.f944N, bigInteger);
        this.f940A = bigIntegerValidatePublicValue;
        this.f948u = SRP6Util.calculateU(this.digest, this.f944N, bigIntegerValidatePublicValue, this.f941B);
        BigInteger bigIntegerCalculateS = calculateS();
        this.f945S = bigIntegerCalculateS;
        return bigIntegerCalculateS;
    }

    public BigInteger calculateServerEvidenceMessage() throws CryptoException {
        BigInteger bigInteger;
        BigInteger bigInteger2;
        BigInteger bigInteger3 = this.f940A;
        if (bigInteger3 == null || (bigInteger = this.f942M1) == null || (bigInteger2 = this.f945S) == null) {
            throw new CryptoException("Impossible to compute M2: some data are missing from the previous operations (A,M1,S)");
        }
        BigInteger bigIntegerCalculateM2 = SRP6Util.calculateM2(this.digest, this.f944N, bigInteger3, bigInteger, bigInteger2);
        this.f943M2 = bigIntegerCalculateM2;
        return bigIntegerCalculateM2;
    }

    public BigInteger calculateSessionKey() throws CryptoException {
        BigInteger bigInteger = this.f945S;
        if (bigInteger == null || this.f942M1 == null || this.f943M2 == null) {
            throw new CryptoException("Impossible to compute Key: some data are missing from the previous operations (S,M1,M2)");
        }
        BigInteger bigIntegerCalculateKey = SRP6Util.calculateKey(this.digest, this.f944N, bigInteger);
        this.Key = bigIntegerCalculateKey;
        return bigIntegerCalculateKey;
    }

    public BigInteger generateServerCredentials() {
        BigInteger bigIntegerCalculateK = SRP6Util.calculateK(this.digest, this.f944N, this.f947g);
        this.f946b = selectPrivateValue();
        BigInteger bigIntegerMod = bigIntegerCalculateK.multiply(this.f949v).mod(this.f944N).add(this.f947g.modPow(this.f946b, this.f944N)).mod(this.f944N);
        this.f941B = bigIntegerMod;
        return bigIntegerMod;
    }

    public void init(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, Digest digest, SecureRandom secureRandom) {
        this.f944N = bigInteger;
        this.f947g = bigInteger2;
        this.f949v = bigInteger3;
        this.random = secureRandom;
        this.digest = digest;
    }

    public void init(SRP6GroupParameters sRP6GroupParameters, BigInteger bigInteger, Digest digest, SecureRandom secureRandom) {
        init(sRP6GroupParameters.getN(), sRP6GroupParameters.getG(), bigInteger, digest, secureRandom);
    }

    protected BigInteger selectPrivateValue() {
        return SRP6Util.generatePrivateValue(this.digest, this.f944N, this.f947g, this.random);
    }

    public boolean verifyClientEvidenceMessage(BigInteger bigInteger) throws CryptoException {
        BigInteger bigInteger2;
        BigInteger bigInteger3;
        BigInteger bigInteger4 = this.f940A;
        if (bigInteger4 == null || (bigInteger2 = this.f941B) == null || (bigInteger3 = this.f945S) == null) {
            throw new CryptoException("Impossible to compute and verify M1: some data are missing from the previous operations (A,B,S)");
        }
        if (!SRP6Util.calculateM1(this.digest, this.f944N, bigInteger4, bigInteger2, bigInteger3).equals(bigInteger)) {
            return false;
        }
        this.f942M1 = bigInteger;
        return true;
    }
}
