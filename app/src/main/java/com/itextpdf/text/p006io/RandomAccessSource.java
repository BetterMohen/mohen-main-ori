package com.itextpdf.text.p006io;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface RandomAccessSource {
    void close() throws IOException;

    int get(long j) throws IOException;

    int get(long j, byte[] bArr, int i, int i2) throws IOException;

    long length();
}
