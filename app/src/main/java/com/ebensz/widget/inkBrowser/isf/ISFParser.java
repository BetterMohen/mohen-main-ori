package com.ebensz.widget.inkBrowser.isf;

import com.ebensz.widget.inkBrowser.domImpl.Parser;

/* JADX INFO: loaded from: classes.dex */
public class ISFParser extends Parser {
    private static native int ctor();

    public ISFParser() {
        this.mNativeParser = ctor();
    }
}
