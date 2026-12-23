package com.ebensz.widget.inkBrowser.isf;

import com.ebensz.widget.inkBrowser.domImpl.Serializer;

/* JADX INFO: loaded from: classes.dex */
public class ISFSerializer extends Serializer {
    private static native int ctor();

    public ISFSerializer() {
        this.mNativeSerializer = ctor();
    }
}
