package com.itextpdf.text;

import com.itextpdf.text.error_messages.MessageLocalization;
import com.itextpdf.text.pdf.PdfTemplate;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public class ImgTemplate extends Image {
    ImgTemplate(Image image) {
        super(image);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImgTemplate(PdfTemplate pdfTemplate) throws BadElementException {
        super((URL) null);
        if (pdfTemplate == null) {
            throw new BadElementException(MessageLocalization.getComposedMessage("the.template.can.not.be.null", new Object[0]));
        }
        if (pdfTemplate.getType() == 3) {
            throw new BadElementException(MessageLocalization.getComposedMessage("a.pattern.can.not.be.used.as.a.template.to.create.an.image", new Object[0]));
        }
        this.type = 35;
        this.scaledHeight = pdfTemplate.getHeight();
        setTop(this.scaledHeight);
        this.scaledWidth = pdfTemplate.getWidth();
        setRight(this.scaledWidth);
        setTemplateData(pdfTemplate);
        this.plainWidth = getWidth();
        this.plainHeight = getHeight();
    }
}
