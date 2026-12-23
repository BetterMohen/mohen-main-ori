package com.ebensz.widget.inkBrowser.dom;

import org.w3c.dom.DOMException;

/* JADX INFO: loaded from: classes.dex */
public interface Document extends Node {
    public static final int TYPE_HAND = 1;
    public static final int TYPE_ISF = 3;
    public static final int TYPE_SVG = 2;

    Element createElement(int i) throws DOMException;

    int getDoctype();

    Element getDocumentElement();
}
