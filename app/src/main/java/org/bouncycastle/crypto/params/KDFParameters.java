package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.DerivationParameters;

/* JADX INFO: loaded from: classes2.dex */
public class KDFParameters implements DerivationParameters {

    /* JADX INFO: renamed from: iv */
    byte[] f1385iv;
    byte[] shared;

    public KDFParameters(byte[] bArr, byte[] bArr2) {
        this.shared = bArr;
        this.f1385iv = bArr2;
    }

    public byte[] getIV() {
        return this.f1385iv;
    }

    public byte[] getSharedSecret() {
        return this.shared;
    }
}
