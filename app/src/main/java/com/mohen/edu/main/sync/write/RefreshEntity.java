package com.mohen.edu.main.sync.write;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class RefreshEntity implements Serializable {
    private static final long serialVersionUID = 123456;
    private byte[] data;
    private boolean eraser;

    public RefreshEntity(byte[] bArr, boolean z) {
        this.data = bArr;
        this.eraser = z;
    }

    public byte[] getData() {
        return this.data;
    }

    public void setData(byte[] bArr) {
        this.data = bArr;
    }

    public boolean isEraser() {
        return this.eraser;
    }

    public void setEraser(boolean z) {
        this.eraser = z;
    }
}
