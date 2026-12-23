package org.bouncycastle.crypto.prng;

import org.bouncycastle.crypto.BlockCipher;

/* JADX INFO: loaded from: classes2.dex */
public class X931RNG {
    private static final int BLOCK128_MAX_BITS_REQUEST = 262144;
    private static final long BLOCK128_RESEED_MAX = 8388608;
    private static final int BLOCK64_MAX_BITS_REQUEST = 4096;
    private static final long BLOCK64_RESEED_MAX = 32768;

    /* JADX INFO: renamed from: DT */
    private final byte[] f1400DT;

    /* JADX INFO: renamed from: I */
    private final byte[] f1401I;

    /* JADX INFO: renamed from: R */
    private final byte[] f1402R;

    /* JADX INFO: renamed from: V */
    private byte[] f1403V;
    private final BlockCipher engine;
    private final EntropySource entropySource;
    private long reseedCounter = 1;

    public X931RNG(BlockCipher blockCipher, byte[] bArr, EntropySource entropySource) {
        this.engine = blockCipher;
        this.entropySource = entropySource;
        byte[] bArr2 = new byte[blockCipher.getBlockSize()];
        this.f1400DT = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        this.f1401I = new byte[blockCipher.getBlockSize()];
        this.f1402R = new byte[blockCipher.getBlockSize()];
    }

    private void increment(byte[] bArr) {
        for (int length = bArr.length - 1; length >= 0; length--) {
            byte b = (byte) (bArr[length] + 1);
            bArr[length] = b;
            if (b != 0) {
                return;
            }
        }
    }

    private static boolean isTooLarge(byte[] bArr, int i) {
        return bArr != null && bArr.length > i;
    }

    private void process(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        for (int i = 0; i != bArr.length; i++) {
            bArr[i] = (byte) (bArr2[i] ^ bArr3[i]);
        }
        this.engine.processBlock(bArr, 0, bArr, 0);
    }

    int generate(byte[] bArr, boolean z) {
        if (this.f1402R.length == 8) {
            if (this.reseedCounter > 32768) {
                return -1;
            }
            if (isTooLarge(bArr, 512)) {
                throw new IllegalArgumentException("Number of bits per request limited to 4096");
            }
        } else {
            if (this.reseedCounter > BLOCK128_RESEED_MAX) {
                return -1;
            }
            if (isTooLarge(bArr, 32768)) {
                throw new IllegalArgumentException("Number of bits per request limited to 262144");
            }
        }
        if (z || this.f1403V == null) {
            byte[] entropy = this.entropySource.getEntropy();
            this.f1403V = entropy;
            if (entropy.length != this.engine.getBlockSize()) {
                throw new IllegalStateException("Insufficient entropy returned");
            }
        }
        int length = bArr.length / this.f1402R.length;
        for (int i = 0; i < length; i++) {
            this.engine.processBlock(this.f1400DT, 0, this.f1401I, 0);
            process(this.f1402R, this.f1401I, this.f1403V);
            process(this.f1403V, this.f1402R, this.f1401I);
            byte[] bArr2 = this.f1402R;
            System.arraycopy(bArr2, 0, bArr, bArr2.length * i, bArr2.length);
            increment(this.f1400DT);
        }
        int length2 = bArr.length - (this.f1402R.length * length);
        if (length2 > 0) {
            this.engine.processBlock(this.f1400DT, 0, this.f1401I, 0);
            process(this.f1402R, this.f1401I, this.f1403V);
            process(this.f1403V, this.f1402R, this.f1401I);
            byte[] bArr3 = this.f1402R;
            System.arraycopy(bArr3, 0, bArr, length * bArr3.length, length2);
            increment(this.f1400DT);
        }
        this.reseedCounter++;
        return bArr.length;
    }

    EntropySource getEntropySource() {
        return this.entropySource;
    }

    void reseed() {
        byte[] entropy = this.entropySource.getEntropy();
        this.f1403V = entropy;
        if (entropy.length != this.engine.getBlockSize()) {
            throw new IllegalStateException("Insufficient entropy returned");
        }
        this.reseedCounter = 1L;
    }
}
