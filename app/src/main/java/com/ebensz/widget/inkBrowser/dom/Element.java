package com.ebensz.widget.inkBrowser.dom;

import java.util.HashMap;
import org.w3c.dom.DOMException;

/* JADX INFO: loaded from: classes.dex */
public interface Element extends Node {
    Value getAttribute(int i);

    HashMap<Integer, Value> getAttributes();

    void setAttribute(int i, Value value) throws DOMException;
}
