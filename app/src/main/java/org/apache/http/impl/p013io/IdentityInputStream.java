package org.apache.http.impl.p013io;

import java.io.IOException;
import java.io.InputStream;
import org.apache.http.p014io.BufferInfo;
import org.apache.http.p014io.SessionInputBuffer;
import org.apache.http.util.Args;

/* JADX INFO: loaded from: classes2.dex */
public class IdentityInputStream extends InputStream {
    private boolean closed = false;

    /* JADX INFO: renamed from: in */
    private final SessionInputBuffer f805in;

    public IdentityInputStream(SessionInputBuffer sessionInputBuffer) {
        this.f805in = (SessionInputBuffer) Args.notNull(sessionInputBuffer, "Session input buffer");
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        SessionInputBuffer sessionInputBuffer = this.f805in;
        if (sessionInputBuffer instanceof BufferInfo) {
            return ((BufferInfo) sessionInputBuffer).length();
        }
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.closed = true;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.closed) {
            return -1;
        }
        return this.f805in.read();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.closed) {
            return -1;
        }
        return this.f805in.read(bArr, i, i2);
    }
}
