package com.itextpdf.text.pdf.crypto;

import org.bouncycastle.crypto.engines.AESFastEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

/* JADX INFO: loaded from: classes.dex */
public class AESCipher {

    /* JADX INFO: renamed from: bp */
    private PaddedBufferedBlockCipher f470bp = new PaddedBufferedBlockCipher(new CBCBlockCipher(new AESFastEngine()));

    public AESCipher(boolean z, byte[] bArr, byte[] bArr2) {
        this.f470bp.init(z, new ParametersWithIV(new KeyParameter(bArr), bArr2));
    }

    public byte[] update(byte[] bArr, int i, int i2) {
        int updateOutputSize = this.f470bp.getUpdateOutputSize(i2);
        byte[] bArr2 = updateOutputSize > 0 ? new byte[updateOutputSize] : null;
        this.f470bp.processBytes(bArr, i, i2, bArr2, 0);
        return bArr2;
    }

    public byte[] doFinal() {
        int outputSize = this.f470bp.getOutputSize(0);
        byte[] bArr = new byte[outputSize];
        try {
            int iDoFinal = this.f470bp.doFinal(bArr, 0);
            if (iDoFinal != outputSize) {
                byte[] bArr2 = new byte[iDoFinal];
                System.arraycopy(bArr, 0, bArr2, 0, iDoFinal);
                return bArr2;
            }
        } catch (Exception unused) {
        }
        return bArr;
    }
}
