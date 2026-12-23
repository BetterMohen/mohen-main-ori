package com.ebensz.widget.inkBrowser.hand;

import com.ebensz.widget.inkBrowser.domImpl.Parser;

/* JADX INFO: loaded from: classes.dex */
public class HandParser extends Parser {
    private static native int ctor();

    private static native int native_getStorageIndex(int i);

    private static native void native_setImageBuffer(int i, byte[] bArr);

    private static native void native_setText(int i, char[] cArr);

    public HandParser() {
        this.mNativeParser = ctor();
    }

    public int getStorageIndex() {
        return native_getStorageIndex(this.mNativeParser);
    }

    public void setImageBuffer(byte[] bArr) {
        native_setImageBuffer(this.mNativeParser, bArr);
    }

    public void setText(String str) {
        native_setText(this.mNativeParser, str.toCharArray());
    }

    int getNativeHandle() {
        return this.mNativeParser;
    }
}
