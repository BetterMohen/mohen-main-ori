package com.ebensz.widget.inkBrowser.domImpl;

import com.ebensz.widget.inkBrowser.dom.Document;
import com.ebensz.widget.inkBrowser.dom.Element;
import com.ebensz.widget.inkBrowser.dom.Node;
import org.w3c.dom.DOMException;

/* JADX INFO: loaded from: classes.dex */
public class DocumentImpl extends InnerNodeImpl implements Document {
    private int mDocumentType;

    @Override // com.ebensz.widget.inkBrowser.dom.Node
    public int getLocalName() {
        return 32768;
    }

    @Override // com.ebensz.widget.inkBrowser.dom.Node
    public short getNodeType() {
        return (short) 9;
    }

    public DocumentImpl(int i) {
        super(null);
        this.mDocumentType = i;
    }

    @Override // com.ebensz.widget.inkBrowser.dom.Document
    public Element createElement(int i) throws DOMException {
        return new ElementImpl(this, i);
    }

    @Override // com.ebensz.widget.inkBrowser.dom.Document
    public int getDoctype() {
        return this.mDocumentType;
    }

    @Override // com.ebensz.widget.inkBrowser.dom.Document
    public Element getDocumentElement() {
        for (int i = 0; i < this.children.size(); i++) {
            if (this.children.get(i) instanceof Element) {
                return (Element) this.children.get(i);
            }
        }
        return null;
    }

    @Override // com.ebensz.widget.inkBrowser.domImpl.InnerNodeImpl
    public Node insertChildAt(Node node, int i) throws DOMException {
        if ((node instanceof Element) && getDocumentElement() != null) {
            throw new DOMException((short) 3, "Only one root element allowed");
        }
        return super.insertChildAt(node, i);
    }
}
