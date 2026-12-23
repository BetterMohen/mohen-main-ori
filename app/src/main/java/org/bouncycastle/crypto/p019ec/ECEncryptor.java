package org.bouncycastle.crypto.p019ec;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.math.p025ec.ECPoint;

/* JADX INFO: loaded from: classes2.dex */
public interface ECEncryptor {
    ECPair encrypt(ECPoint eCPoint);

    void init(CipherParameters cipherParameters);
}
