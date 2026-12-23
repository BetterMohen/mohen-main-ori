package com.ebensz.widget.inkBrowser.domImpl;

import com.ebensz.widget.inkBrowser.dom.Node;
import java.util.ArrayList;
import org.w3c.dom.DOMException;

/* JADX INFO: loaded from: classes.dex */
public abstract class InnerNodeImpl extends LeafNodeImpl {
    ArrayList<LeafNodeImpl> children;

    public InnerNodeImpl(DocumentImpl documentImpl) {
        super(documentImpl);
        this.children = new ArrayList<>();
    }

    @Override // com.ebensz.widget.inkBrowser.domImpl.LeafNodeImpl, com.ebensz.widget.inkBrowser.dom.Node
    public Node[] getChildNodes() {
        return (Node[]) this.children.toArray(new Node[0]);
    }

    @Override // com.ebensz.widget.inkBrowser.domImpl.LeafNodeImpl, com.ebensz.widget.inkBrowser.dom.Node
    public Node appendChild(Node node) throws DOMException {
        return insertChildAt(node, this.children.size());
    }

    @Override // com.ebensz.widget.inkBrowser.domImpl.LeafNodeImpl, com.ebensz.widget.inkBrowser.dom.Node
    public Node getFirstChild() {
        if (this.children.isEmpty()) {
            return null;
        }
        return this.children.get(0);
    }

    @Override // com.ebensz.widget.inkBrowser.domImpl.LeafNodeImpl, com.ebensz.widget.inkBrowser.dom.Node
    public Node getLastChild() {
        if (this.children.isEmpty()) {
            return null;
        }
        ArrayList<LeafNodeImpl> arrayList = this.children;
        return arrayList.get(arrayList.size() - 1);
    }

    @Override // com.ebensz.widget.inkBrowser.domImpl.LeafNodeImpl, com.ebensz.widget.inkBrowser.dom.Node
    public Node getNextSibling() {
        if (this.parent == null || this.index >= this.parent.children.size() - 1) {
            return null;
        }
        return this.parent.children.get(this.index + 1);
    }

    @Override // com.ebensz.widget.inkBrowser.domImpl.LeafNodeImpl, com.ebensz.widget.inkBrowser.dom.Node
    public Node insertBefore(Node node, Node node2) throws DOMException {
        LeafNodeImpl leafNodeImpl = (LeafNodeImpl) node2;
        if (leafNodeImpl.document != this.document) {
            throw new DOMException((short) 4, null);
        }
        if (leafNodeImpl.parent != this) {
            throw new DOMException((short) 3, null);
        }
        return insertChildAt(node, leafNodeImpl.index);
    }

    public Node insertChildAt(Node node, int i) throws DOMException {
        LeafNodeImpl leafNodeImpl = (LeafNodeImpl) node;
        if (this.document != null && leafNodeImpl.document != null && leafNodeImpl.document != this.document) {
            throw new DOMException((short) 4, null);
        }
        if (leafNodeImpl.isParentOf(this)) {
            throw new DOMException((short) 3, null);
        }
        if (leafNodeImpl.parent != null) {
            int i2 = leafNodeImpl.index;
            leafNodeImpl.parent.children.remove(i2);
            leafNodeImpl.parent.refreshIndices(i2);
        }
        this.children.add(i, leafNodeImpl);
        leafNodeImpl.parent = this;
        refreshIndices(i);
        return node;
    }

    @Override // com.ebensz.widget.inkBrowser.domImpl.LeafNodeImpl
    public boolean isParentOf(Node node) {
        for (LeafNodeImpl leafNodeImpl = (LeafNodeImpl) node; leafNodeImpl != null; leafNodeImpl = leafNodeImpl.parent) {
            if (leafNodeImpl == this) {
                return true;
            }
        }
        return false;
    }

    protected void refreshIndices(int i) {
        while (i < this.children.size()) {
            this.children.get(i).index = i;
            i++;
        }
    }

    @Override // com.ebensz.widget.inkBrowser.domImpl.LeafNodeImpl, com.ebensz.widget.inkBrowser.dom.Node
    public Node removeChild(Node node) throws DOMException {
        LeafNodeImpl leafNodeImpl = (LeafNodeImpl) node;
        if (leafNodeImpl.document != this.document) {
            throw new DOMException((short) 4, null);
        }
        if (leafNodeImpl.parent != this) {
            throw new DOMException((short) 3, null);
        }
        int i = leafNodeImpl.index;
        this.children.remove(i);
        leafNodeImpl.parent = null;
        refreshIndices(i);
        return node;
    }

    @Override // com.ebensz.widget.inkBrowser.domImpl.LeafNodeImpl, com.ebensz.widget.inkBrowser.dom.Node
    public Node replaceChild(Node node, Node node2) throws DOMException {
        LeafNodeImpl leafNodeImpl = (LeafNodeImpl) node2;
        LeafNodeImpl leafNodeImpl2 = (LeafNodeImpl) node;
        if (leafNodeImpl.document != this.document || leafNodeImpl2.document != this.document) {
            throw new DOMException((short) 4, null);
        }
        if (leafNodeImpl.parent != this || leafNodeImpl2.isParentOf(this)) {
            throw new DOMException((short) 3, null);
        }
        int i = leafNodeImpl.index;
        this.children.set(i, leafNodeImpl2);
        leafNodeImpl.parent = null;
        leafNodeImpl2.parent = this;
        refreshIndices(i);
        return leafNodeImpl;
    }

    public void setLastChild(Node node) {
        int iIndexOf;
        if (!(node instanceof LeafNodeImpl) || (iIndexOf = this.children.indexOf(node)) <= -1) {
            return;
        }
        this.children.remove(node);
        this.children.add((LeafNodeImpl) node);
        refreshIndices(iIndexOf);
    }
}
