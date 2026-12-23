package com.ebensz.widget.inkBrowser.isf;

import com.ebensz.widget.inkBrowser.dom.Element;
import com.ebensz.widget.inkBrowser.domImpl.DocumentImpl;
import org.w3c.dom.DOMException;

/* JADX INFO: loaded from: classes.dex */
public class IsfDocumentImpl extends DocumentImpl {
    public IsfDocumentImpl() {
        super(3);
    }

    @Override // com.ebensz.widget.inkBrowser.domImpl.DocumentImpl, com.ebensz.widget.inkBrowser.dom.Document
    public Element createElement(int i) throws DOMException {
        return new IsfElementImpl(this, i);
    }
}
