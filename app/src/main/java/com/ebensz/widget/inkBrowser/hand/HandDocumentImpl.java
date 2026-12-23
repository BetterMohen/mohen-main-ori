package com.ebensz.widget.inkBrowser.hand;

import com.ebensz.widget.inkBrowser.dom.Element;
import com.ebensz.widget.inkBrowser.domImpl.DocumentImpl;
import org.w3c.dom.DOMException;

/* JADX INFO: loaded from: classes.dex */
public class HandDocumentImpl extends DocumentImpl {
    public HandDocumentImpl() {
        super(1);
    }

    @Override // com.ebensz.widget.inkBrowser.domImpl.DocumentImpl, com.ebensz.widget.inkBrowser.dom.Document
    public Element createElement(int i) throws DOMException {
        return new HandElementImpl(this, i);
    }
}
