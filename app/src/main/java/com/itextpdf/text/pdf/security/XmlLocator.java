package com.itextpdf.text.pdf.security;

import com.itextpdf.text.DocumentException;
import java.io.IOException;
import org.w3c.dom.Document;

/* JADX INFO: loaded from: classes.dex */
public interface XmlLocator {
    Document getDocument();

    String getEncoding();

    void setDocument(Document document) throws DocumentException, IOException;
}
