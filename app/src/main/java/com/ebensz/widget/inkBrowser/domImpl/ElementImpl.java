package com.ebensz.widget.inkBrowser.domImpl;

import com.ebensz.widget.inkBrowser.dom.Element;
import com.ebensz.widget.inkBrowser.dom.Value;
import java.util.HashMap;
import org.w3c.dom.DOMException;

/* JADX INFO: loaded from: classes.dex */
public class ElementImpl extends InnerNodeImpl implements Element {
    private int mLocalName;
    private HashMap<Integer, Value> mNameValues;

    @Override // com.ebensz.widget.inkBrowser.dom.Node
    public short getNodeType() {
        return (short) 1;
    }

    public ElementImpl(DocumentImpl documentImpl, int i) {
        super(documentImpl);
        this.mNameValues = new HashMap<>();
        this.mLocalName = i;
    }

    @Override // com.ebensz.widget.inkBrowser.dom.Element
    public Value getAttribute(int i) {
        return this.mNameValues.get(Integer.valueOf(i));
    }

    @Override // com.ebensz.widget.inkBrowser.dom.Element
    public void setAttribute(int i, Value value) throws DOMException {
        this.mNameValues.put(Integer.valueOf(i), value);
    }

    @Override // com.ebensz.widget.inkBrowser.dom.Element
    public HashMap<Integer, Value> getAttributes() {
        return this.mNameValues;
    }

    @Override // com.ebensz.widget.inkBrowser.dom.Node
    public int getLocalName() {
        return this.mLocalName;
    }
}
