package org.bouncycastle.crypto.p019ec;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.math.p025ec.ECPoint;

/* JADX INFO: loaded from: classes2.dex */
public interface ECDecryptor {
    ECPoint decrypt(ECPair eCPair);

    void init(CipherParameters cipherParameters);
}
