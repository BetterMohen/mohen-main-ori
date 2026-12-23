package org.bouncycastle.crypto.agreement.srp;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.params.SRP6GroupParameters;

/* JADX INFO: loaded from: classes2.dex */
public class SRP6Client {

    /* JADX INFO: renamed from: A */
    protected BigInteger f930A;

    /* JADX INFO: renamed from: B */
    protected BigInteger f931B;
    protected BigInteger Key;

    /* JADX INFO: renamed from: M1 */
    protected BigInteger f932M1;

    /* JADX INFO: renamed from: M2 */
    protected BigInteger f933M2;

    /* JADX INFO: renamed from: N */
    protected BigInteger f934N;

    /* JADX INFO: renamed from: S */
    protected BigInteger f935S;

    /* JADX INFO: renamed from: a */
    protected BigInteger f936a;
    protected Digest digest;

    /* JADX INFO: renamed from: g */
    protected BigInteger f937g;
    protected SecureRandom random;

    /* JADX INFO: renamed from: u */
    protected BigInteger f938u;

    /* JADX INFO: renamed from: x */
    protected BigInteger f939x;

    private BigInteger calculateS() {
        BigInteger bigIntegerCalculateK = SRP6Util.calculateK(this.digest, this.f934N, this.f937g);
        return this.f931B.subtract(this.f937g.modPow(this.f939x, this.f934N).multiply(bigIntegerCalculateK).mod(this.f934N)).mod(this.f934N).modPow(this.f938u.multiply(this.f939x).add(this.f936a), this.f934N);
    }

    public BigInteger calculateClientEvidenceMessage() throws CryptoException {
        BigInteger bigInteger;
        BigInteger bigInteger2;
        BigInteger bigInteger3 = this.f930A;
        if (bigInteger3 == null || (bigInteger = this.f931B) == null || (bigInteger2 = this.f935S) == null) {
            throw new CryptoException("Impossible to compute M1: some data are missing from the previous operations (A,B,S)");
        }
        BigInteger bigIntegerCalculateM1 = SRP6Util.calculateM1(this.digest, this.f934N, bigInteger3, bigInteger, bigInteger2);
        this.f932M1 = bigIntegerCalculateM1;
        return bigIntegerCalculateM1;
    }

    public BigInteger calculateSecret(BigInteger bigInteger) throws CryptoException {
        BigInteger bigIntegerValidatePublicValue = SRP6Util.validatePublicValue(this.f934N, bigInteger);
        this.f931B = bigIntegerValidatePublicValue;
        this.f938u = SRP6Util.calculateU(this.digest, this.f934N, this.f930A, bigIntegerValidatePublicValue);
        BigInteger bigIntegerCalculateS = calculateS();
        this.f935S = bigIntegerCalculateS;
        return bigIntegerCalculateS;
    }

    public BigInteger calculateSessionKey() throws CryptoException {
        BigInteger bigInteger = this.f935S;
        if (bigInteger == null || this.f932M1 == null || this.f933M2 == null) {
            throw new CryptoException("Impossible to compute Key: some data are missing from the previous operations (S,M1,M2)");
        }
        BigInteger bigIntegerCalculateKey = SRP6Util.calculateKey(this.digest, this.f934N, bigInteger);
        this.Key = bigIntegerCalculateKey;
        return bigIntegerCalculateKey;
    }

    public BigInteger generateClientCredentials(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.f939x = SRP6Util.calculateX(this.digest, this.f934N, bArr, bArr2, bArr3);
        BigInteger bigIntegerSelectPrivateValue = selectPrivateValue();
        this.f936a = bigIntegerSelectPrivateValue;
        BigInteger bigIntegerModPow = this.f937g.modPow(bigIntegerSelectPrivateValue, this.f934N);
        this.f930A = bigIntegerModPow;
        return bigIntegerModPow;
    }

    public void init(BigInteger bigInteger, BigInteger bigInteger2, Digest digest, SecureRandom secureRandom) {
        this.f934N = bigInteger;
        this.f937g = bigInteger2;
        this.digest = digest;
        this.random = secureRandom;
    }

    public void init(SRP6GroupParameters sRP6GroupParameters, Digest digest, SecureRandom secureRandom) {
        init(sRP6GroupParameters.getN(), sRP6GroupParameters.getG(), digest, secureRandom);
    }

    protected BigInteger selectPrivateValue() {
        return SRP6Util.generatePrivateValue(this.digest, this.f934N, this.f937g, this.random);
    }

    public boolean verifyServerEvidenceMessage(BigInteger bigInteger) throws CryptoException {
        BigInteger bigInteger2;
        BigInteger bigInteger3;
        BigInteger bigInteger4 = this.f930A;
        if (bigInteger4 == null || (bigInteger2 = this.f932M1) == null || (bigInteger3 = this.f935S) == null) {
            throw new CryptoException("Impossible to compute and verify M2: some data are missing from the previous operations (A,M1,S)");
        }
        if (!SRP6Util.calculateM2(this.digest, this.f934N, bigInteger4, bigInteger2, bigInteger3).equals(bigInteger)) {
            return false;
        }
        this.f933M2 = bigInteger;
        return true;
    }
}
