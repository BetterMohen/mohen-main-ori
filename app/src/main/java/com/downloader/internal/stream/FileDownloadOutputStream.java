package com.downloader.internal.stream;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface FileDownloadOutputStream {
    void close() throws IOException;

    void flushAndSync() throws IOException;

    void seek(long offset) throws IllegalAccessException, IOException;

    void setLength(final long newLength) throws IllegalAccessException, IOException;

    void write(byte[] b, int off, int len) throws IOException;
}
