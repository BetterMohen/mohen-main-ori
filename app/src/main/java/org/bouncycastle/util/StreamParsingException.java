package org.bouncycastle.util;

/* JADX INFO: loaded from: classes3.dex */
public class StreamParsingException extends Exception {

    /* JADX INFO: renamed from: _e */
    Throwable f1766_e;

    public StreamParsingException(String str, Throwable th) {
        super(str);
        this.f1766_e = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f1766_e;
    }
}
