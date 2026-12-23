package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.CipherParameters;

/* JADX INFO: loaded from: classes2.dex */
public class ParametersWithID implements CipherParameters {

    /* JADX INFO: renamed from: id */
    private byte[] f1388id;
    private CipherParameters parameters;

    public ParametersWithID(CipherParameters cipherParameters, byte[] bArr) {
        this.parameters = cipherParameters;
        this.f1388id = bArr;
    }

    public byte[] getID() {
        return this.f1388id;
    }

    public CipherParameters getParameters() {
        return this.parameters;
    }
}
