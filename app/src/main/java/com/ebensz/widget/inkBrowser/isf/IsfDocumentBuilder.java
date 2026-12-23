package com.ebensz.widget.inkBrowser.isf;

import com.ebensz.widget.inkBrowser.dom.Document;
import com.ebensz.widget.inkBrowser.dom.Element;
import com.ebensz.widget.inkBrowser.dom.Node;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes.dex */
public class IsfDocumentBuilder {
    static {
        System.loadLibrary("isfparser");
    }

    public Document newDocument() {
        return new IsfDocumentImpl();
    }

    public Document parse(Strokes[] strokesArr) throws SAXException {
        Document documentNewDocument = newDocument();
        Element elementCreateElement = documentNewDocument.createElement(30);
        documentNewDocument.appendChild(elementCreateElement);
        for (Strokes strokes : strokesArr) {
            IsfElementImpl isfElementImpl = (IsfElementImpl) documentNewDocument.createElement(33);
            elementCreateElement.appendChild(isfElementImpl);
            isfElementImpl.setStrokes(strokes);
        }
        return documentNewDocument;
    }

    public Element parse(Strokes strokes) throws SAXException {
        IsfElementImpl isfElementImpl = new IsfElementImpl(null, 33);
        isfElementImpl.setStrokes(strokes);
        return isfElementImpl;
    }

    public Strokes[] write(Document document) {
        Node[] childNodes = document.getDocumentElement().getChildNodes();
        Strokes[] strokesArr = new Strokes[childNodes.length];
        for (int i = 0; i < childNodes.length; i++) {
            strokesArr[i] = ((IsfElementImpl) childNodes[i]).getStrokes();
        }
        return strokesArr;
    }
}
