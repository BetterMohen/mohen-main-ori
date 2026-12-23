package com.ebensz.widget.inkBrowser.hand;

import com.ebensz.widget.inkBrowser.domImpl.Serializer;

/* JADX INFO: loaded from: classes.dex */
public class HandSerializer extends Serializer {
    private static native int ctor(int i);

    private static native void native_copyNode(int i, int i2);

    private static native byte[] native_getImageBuffer(int i);

    private static native int native_getStorageIndex(int i);

    private static native char[] native_getText(int i);

    public HandSerializer(HandParser handParser) {
        if (handParser == null) {
            this.mNativeSerializer = ctor(0);
        } else {
            this.mNativeSerializer = ctor(handParser.getNativeHandle());
        }
    }

    public byte[] getImageBuffer() {
        return native_getImageBuffer(this.mNativeSerializer);
    }

    public String getText() {
        char[] cArrNative_getText = native_getText(this.mNativeSerializer);
        if (cArrNative_getText != null) {
            return new String(cArrNative_getText);
        }
        return null;
    }

    public int getStorageIndex() {
        return native_getStorageIndex(this.mNativeSerializer);
    }

    public void copyNode(int i) {
        native_copyNode(this.mNativeSerializer, i);
    }
}
