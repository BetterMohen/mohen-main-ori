package com.ebensz.widget.inkBrowser.dom;

import org.w3c.dom.DOMException;

/* JADX INFO: loaded from: classes.dex */
public interface Node {
    public static final short ATTRIBUTE_NODE = 2;
    public static final short DOCUMENT_NODE = 9;
    public static final short ELEMENT_NODE = 1;

    Node appendChild(Node node) throws DOMException;

    Node[] getChildNodes();

    Node getFirstChild();

    Node getLastChild();

    int getLocalName();

    Node getNextSibling();

    short getNodeType();

    Document getOwnerDocument();

    Node getParentNode();

    Node getPreviousSibling();

    Node insertBefore(Node node, Node node2) throws DOMException;

    Node removeChild(Node node) throws DOMException;

    Node replaceChild(Node node, Node node2) throws DOMException;
}
