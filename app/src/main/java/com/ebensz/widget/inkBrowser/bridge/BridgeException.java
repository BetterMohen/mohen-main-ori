package com.ebensz.widget.inkBrowser.bridge;

import com.ebensz.widget.inkBrowser.dom.Element;
import com.ebensz.widget.inkBrowser.gvt.GraphicsNode;

/* JADX INFO: loaded from: classes.dex */
public class BridgeException extends RuntimeException {
    protected String code;

    /* JADX INFO: renamed from: e */
    protected Element f61e;
    protected int line;
    protected GraphicsNode node;
    protected Object[] params;

    public BridgeException(Element element, String str, Object[] objArr) {
        this.f61e = element;
        this.code = str;
        this.params = objArr;
    }

    public Element getElement() {
        return this.f61e;
    }

    public void setLineNumber(int i) {
        this.line = i;
    }

    public void setGraphicsNode(GraphicsNode graphicsNode) {
        this.node = graphicsNode;
    }

    public GraphicsNode getGraphicsNode() {
        return this.node;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        Element element = this.f61e;
        return "Exception: " + this.code + "\nline " + this.line + "element " + (element != null ? Integer.toString(element.getLocalName()) : "<Unknown Element>");
    }

    public String getCode() {
        return this.code;
    }
}
