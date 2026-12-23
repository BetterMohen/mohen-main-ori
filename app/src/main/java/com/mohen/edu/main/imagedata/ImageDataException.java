package com.mohen.edu.main.imagedata;

/* JADX INFO: loaded from: classes.dex */
public class ImageDataException extends Exception {
    public static final int IMAGEDATA_DATA_INCOMPLETE = 500;
    private static final long serialVersionUID = 1;
    private byte[] message;
    private int status;

    public ImageDataException() {
    }

    public ImageDataException(int i) {
        this.status = i;
    }

    public ImageDataException(byte[] bArr) {
        this.message = bArr;
    }

    public ImageDataException(int i, byte[] bArr) {
        this.status = i;
        this.message = bArr;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public byte[] getMesg() {
        return this.message;
    }

    public void setMessage(byte[] bArr) {
        this.message = bArr;
    }
}
