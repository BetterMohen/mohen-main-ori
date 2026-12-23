package org.bouncycastle.crypto.macs;

import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.util.Pack;

/* JADX INFO: loaded from: classes2.dex */
public class SipHash128 extends SipHash {
    public SipHash128() {
    }

    public SipHash128(int i, int i2) {
        super(i, i2);
    }

    @Override // org.bouncycastle.crypto.macs.SipHash, org.bouncycastle.crypto.Mac
    public int doFinal(byte[] bArr, int i) throws IllegalStateException, DataLengthException {
        this.f1270m >>>= (7 - this.wordPos) << 3;
        this.f1270m >>>= 8;
        this.f1270m |= (((long) ((this.wordCount << 3) + this.wordPos)) & 255) << 56;
        processMessageWord();
        this.f1273v2 ^= 238;
        applySipRounds(this.f1267d);
        long j = ((this.f1271v0 ^ this.f1272v1) ^ this.f1273v2) ^ this.f1274v3;
        this.f1272v1 ^= 221;
        applySipRounds(this.f1267d);
        long j2 = ((this.f1271v0 ^ this.f1272v1) ^ this.f1273v2) ^ this.f1274v3;
        reset();
        Pack.longToLittleEndian(j, bArr, i);
        Pack.longToLittleEndian(j2, bArr, i + 8);
        return 16;
    }

    @Override // org.bouncycastle.crypto.macs.SipHash
    public long doFinal() throws IllegalStateException, DataLengthException {
        throw new UnsupportedOperationException("doFinal() is not supported");
    }

    @Override // org.bouncycastle.crypto.macs.SipHash, org.bouncycastle.crypto.Mac
    public String getAlgorithmName() {
        return "SipHash128-" + this.f1266c + LatexConstant.MINUS + this.f1267d;
    }

    @Override // org.bouncycastle.crypto.macs.SipHash, org.bouncycastle.crypto.Mac
    public int getMacSize() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.macs.SipHash, org.bouncycastle.crypto.Mac
    public void reset() {
        super.reset();
        this.f1272v1 ^= 238;
    }
}
