package com.itextpdf.text;

import com.itextpdf.text.error_messages.MessageLocalization;
import com.itextpdf.text.pdf.PdfTemplate;
import com.itextpdf.text.pdf.codec.wmf.InputMeta;
import com.itextpdf.text.pdf.codec.wmf.MetaDo;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public class ImgWMF extends Image {
    ImgWMF(Image image) {
        super(image);
    }

    public ImgWMF(URL url) throws BadElementException, IOException {
        super(url);
        processParameters();
    }

    public ImgWMF(String str) throws BadElementException, IOException {
        this(Utilities.toURL(str));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImgWMF(byte[] bArr) throws BadElementException, IOException {
        super((URL) null);
        this.rawData = bArr;
        this.originalData = bArr;
        processParameters();
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    private void processParameters() throws BadElementException, IOException {
        String string;
        InputStream byteArrayInputStream;
        this.type = 35;
        this.originalType = 6;
        InputStream inputStream = null;
        try {
            if (this.rawData == null) {
                byteArrayInputStream = this.url.openStream();
                string = this.url.toString();
            } else {
                string = "Byte array";
                byteArrayInputStream = new ByteArrayInputStream(this.rawData);
            }
            InputMeta inputMeta = new InputMeta(byteArrayInputStream);
            if (inputMeta.readInt() != -1698247209) {
                throw new BadElementException(MessageLocalization.getComposedMessage("1.is.not.a.valid.placeable.windows.metafile", string));
            }
            inputMeta.readWord();
            int i = inputMeta.readShort();
            int i2 = inputMeta.readShort();
            int i3 = inputMeta.readShort();
            int i4 = inputMeta.readShort();
            int word = inputMeta.readWord();
            this.dpiX = 72;
            this.dpiY = 72;
            float f = word;
            this.scaledHeight = ((i4 - i2) / f) * 72.0f;
            setTop(this.scaledHeight);
            this.scaledWidth = ((i3 - i) / f) * 72.0f;
            setRight(this.scaledWidth);
            if (byteArrayInputStream != null) {
                byteArrayInputStream.close();
            }
            this.plainWidth = getWidth();
            this.plainHeight = getHeight();
        } catch (Throwable th) {
            if (0 != 0) {
                inputStream.close();
            }
            this.plainWidth = getWidth();
            this.plainHeight = getHeight();
            throw th;
        }
    }

    public void readWMF(PdfTemplate pdfTemplate) throws DocumentException, IOException {
        setTemplateData(pdfTemplate);
        pdfTemplate.setWidth(getWidth());
        pdfTemplate.setHeight(getHeight());
        InputStream byteArrayInputStream = null;
        try {
            if (this.rawData == null) {
                byteArrayInputStream = this.url.openStream();
            } else {
                byteArrayInputStream = new ByteArrayInputStream(this.rawData);
            }
            new MetaDo(byteArrayInputStream, pdfTemplate).readAll();
        } finally {
            if (byteArrayInputStream != null) {
                byteArrayInputStream.close();
            }
        }
    }
}
