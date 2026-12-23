package com.mohen.edu.main.util;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ByteArrayUtil {
    private boolean control;
    private List<byte[]> data = new ArrayList();

    public void startPut() {
        this.control = true;
        this.data.clear();
    }

    public void endPut() {
        this.control = false;
    }

    public void putData(byte[] bArr) {
        if (this.control) {
            this.data.add(bArr);
        }
    }

    public byte[] connectArray() {
        int length = 0;
        for (int i = 0; i < this.data.size(); i++) {
            length += this.data.get(i).length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i2 = 0; i2 < this.data.size(); i2++) {
            System.arraycopy(this.data.get(i2), 0, bArr, length2, this.data.get(i2).length);
            length2 += this.data.get(i2).length;
        }
        return bArr;
    }
}
