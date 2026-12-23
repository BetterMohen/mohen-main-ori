package com.itextpdf.text.pdf.security;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public interface ExternalSignature {
    String getEncryptionAlgorithm();

    String getHashAlgorithm();

    byte[] sign(byte[] bArr) throws GeneralSecurityException;
}
