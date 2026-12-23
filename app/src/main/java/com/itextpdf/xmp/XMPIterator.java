package com.itextpdf.xmp;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public interface XMPIterator extends Iterator {
    void skipSiblings();

    void skipSubtree();
}
