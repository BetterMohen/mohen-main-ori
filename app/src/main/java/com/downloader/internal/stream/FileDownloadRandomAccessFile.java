package com.downloader.internal.stream;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes.dex */
public class FileDownloadRandomAccessFile implements FileDownloadOutputStream {

    /* JADX INFO: renamed from: fd */
    private final FileDescriptor f59fd;
    private final BufferedOutputStream out;
    private final RandomAccessFile randomAccess;

    private FileDownloadRandomAccessFile(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        this.randomAccess = randomAccessFile;
        this.f59fd = randomAccessFile.getFD();
        this.out = new BufferedOutputStream(new FileOutputStream(randomAccessFile.getFD()));
    }

    @Override // com.downloader.internal.stream.FileDownloadOutputStream
    public void write(byte[] b, int off, int len) throws IOException {
        this.out.write(b, off, len);
    }

    @Override // com.downloader.internal.stream.FileDownloadOutputStream
    public void flushAndSync() throws IOException {
        this.out.flush();
        this.f59fd.sync();
    }

    @Override // com.downloader.internal.stream.FileDownloadOutputStream
    public void close() throws IOException {
        this.out.close();
        this.randomAccess.close();
    }

    @Override // com.downloader.internal.stream.FileDownloadOutputStream
    public void seek(long offset) throws IOException {
        this.randomAccess.seek(offset);
    }

    @Override // com.downloader.internal.stream.FileDownloadOutputStream
    public void setLength(long totalBytes) throws IOException {
        this.randomAccess.setLength(totalBytes);
    }

    public static FileDownloadOutputStream create(File file) throws IOException {
        return new FileDownloadRandomAccessFile(file);
    }
}
