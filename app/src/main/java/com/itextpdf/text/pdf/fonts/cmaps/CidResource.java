package com.itextpdf.text.pdf.fonts.cmaps;

import com.itextpdf.text.error_messages.MessageLocalization;
import com.itextpdf.text.p006io.RandomAccessSourceFactory;
import com.itextpdf.text.p006io.StreamUtil;
import com.itextpdf.text.pdf.CJKFont;
import com.itextpdf.text.pdf.PRTokeniser;
import com.itextpdf.text.pdf.RandomAccessFileOrArray;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class CidResource implements CidLocation {
    @Override // com.itextpdf.text.pdf.fonts.cmaps.CidLocation
    public PRTokeniser getLocation(String str) throws IOException {
        String str2 = CJKFont.RESOURCE_PATH_CMAP + str;
        InputStream resourceStream = StreamUtil.getResourceStream(str2);
        if (resourceStream == null) {
            throw new IOException(MessageLocalization.getComposedMessage("the.cmap.1.was.not.found", str2));
        }
        return new PRTokeniser(new RandomAccessFileOrArray(new RandomAccessSourceFactory().createSource(resourceStream)));
    }
}
