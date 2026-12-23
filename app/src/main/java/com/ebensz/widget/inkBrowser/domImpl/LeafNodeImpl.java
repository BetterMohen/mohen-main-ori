package com.ebensz.widget.inkBrowser.domImpl;

import com.ebensz.widget.inkBrowser.dom.Document;
import com.ebensz.widget.inkBrowser.dom.Node;
import org.w3c.dom.DOMException;

/* JADX INFO: loaded from: classes.dex */
public abstract class LeafNodeImpl implements Node {
    DocumentImpl document;
    int index;
    InnerNodeImpl parent;

    @Override // com.ebensz.widget.inkBrowser.dom.Node
    public Node[] getChildNodes() {
        return null;
    }

    @Override // com.ebensz.widget.inkBrowser.dom.Node
    public Node getFirstChild() {
        return null;
    }

    @Override // com.ebensz.widget.inkBrowser.dom.Node
    public Node getLastChild() {
        return null;
    }

    boolean isParentOf(Node node) {
        return false;
    }

    LeafNodeImpl(DocumentImpl documentImpl) {
        this.document = documentImpl;
    }

    @Override // com.ebensz.widget.inkBrowser.dom.Node
    public Node appendChild(Node node) throws DOMException {
        throw new DOMException((short) 3, null);
    }

    @Override // com.ebensz.widget.inkBrowser.dom.Node
    public Node getNextSibling() {
        InnerNodeImpl innerNodeImpl = this.parent;
        if (innerNodeImpl == null || this.index + 1 >= innerNodeImpl.children.size()) {
            return null;
        }
        return this.parent.children.get(this.index + 1);
    }

    @Override // com.ebensz.widget.inkBrowser.dom.Node
    public Document getOwnerDocument() {
        return this.document;
    }

    @Override // com.ebensz.widget.inkBrowser.dom.Node
    public Node getParentNode() {
        return this.parent;
    }

    @Override // com.ebensz.widget.inkBrowser.dom.Node
    public Node getPreviousSibling() {
        InnerNodeImpl innerNodeImpl = this.parent;
        if (innerNodeImpl == null || this.index == 0) {
            return null;
        }
        return innerNodeImpl.children.get(this.index - 1);
    }

    @Override // com.ebensz.widget.inkBrowser.dom.Node
    public Node insertBefore(Node node, Node node2) throws DOMException {
        throw new DOMException((short) 3, null);
    }

    @Override // com.ebensz.widget.inkBrowser.dom.Node
    public Node removeChild(Node node) throws DOMException {
        throw new DOMException((short) 3, null);
    }

    @Override // com.ebensz.widget.inkBrowser.dom.Node
    public Node replaceChild(Node node, Node node2) throws DOMException {
        throw new DOMException((short) 3, null);
    }
}
