package com.itextpdf.text.pdf.security;

import java.security.GeneralSecurityException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes.dex */
public class VerificationException extends GeneralSecurityException {
    private static final long serialVersionUID = 2978604513926438256L;

    /* JADX WARN: Illegal instructions before constructor call */
    public VerificationException(Certificate certificate, String str) {
        Object[] objArr = new Object[2];
        objArr[0] = certificate == null ? "Unknown" : ((X509Certificate) certificate).getSubjectDN().getName();
        objArr[1] = str;
        super(String.format("Certificate %s failed: %s", objArr));
    }
}
