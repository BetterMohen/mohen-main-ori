package com.ebensz.widget.inkBrowser.hand;

import com.ebensz.widget.inkBrowser.dom.Element;
import com.ebensz.widget.inkBrowser.dom.Node;
import com.ebensz.widget.inkBrowser.dom.Value;
import com.ebensz.widget.inkBrowser.domImpl.ElementImpl;
import org.w3c.dom.DOMException;

/* JADX INFO: loaded from: classes.dex */
public class HandElementImpl extends ElementImpl implements Element {
    public static final int INVALID_INDEX = -1;
    private int mStorageIndex;

    public HandElementImpl(HandDocumentImpl handDocumentImpl, int i) {
        super(handDocumentImpl, i);
        this.mStorageIndex = -1;
    }

    public void setStorageIndex(int i) {
        this.mStorageIndex = i;
    }

    public int getStorageIndex() {
        return this.mStorageIndex;
    }

    @Override // com.ebensz.widget.inkBrowser.domImpl.ElementImpl, com.ebensz.widget.inkBrowser.dom.Element
    public void setAttribute(int i, Value value) throws DOMException {
        super.setAttribute(i, value);
        refreshStorageIndices();
    }

    @Override // com.ebensz.widget.inkBrowser.domImpl.InnerNodeImpl, com.ebensz.widget.inkBrowser.domImpl.LeafNodeImpl, com.ebensz.widget.inkBrowser.dom.Node
    public Node removeChild(Node node) throws DOMException {
        return super.removeChild(node);
    }

    @Override // com.ebensz.widget.inkBrowser.domImpl.InnerNodeImpl
    protected void refreshIndices(int i) {
        super.refreshIndices(i);
        refreshStorageIndices();
    }

    private void refreshStorageIndices() {
        if (this.mStorageIndex != -1) {
            Node parentNode = getParentNode();
            if (parentNode instanceof HandElementImpl) {
                ((HandElementImpl) parentNode).refreshStorageIndices();
            }
            this.mStorageIndex = -1;
        }
    }
}
