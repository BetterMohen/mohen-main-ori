package com.ebensz.widget.inkBrowser.dom;

import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes.dex */
public abstract class DocumentBuilder {
    public abstract Document newDocument();

    public abstract Document parse(byte[] bArr) throws SAXException;

    public abstract byte[] write(Document document);
}
