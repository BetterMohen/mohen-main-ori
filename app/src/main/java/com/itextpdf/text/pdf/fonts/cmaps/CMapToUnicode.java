package com.itextpdf.text.pdf.fonts.cmaps;

import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.Utilities;
import com.itextpdf.text.error_messages.MessageLocalization;
import com.itextpdf.text.pdf.PdfObject;
import com.itextpdf.text.pdf.PdfString;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import kotlin.UByte;

/* JADX INFO: loaded from: classes.dex */
public class CMapToUnicode extends AbstractCMap {
    private Map<Integer, String> singleByteMappings = new HashMap();
    private Map<Integer, String> doubleByteMappings = new HashMap();

    public boolean hasOneByteMappings() {
        return !this.singleByteMappings.isEmpty();
    }

    public boolean hasTwoByteMappings() {
        return !this.doubleByteMappings.isEmpty();
    }

    public String lookup(byte[] bArr, int i, int i2) {
        if (i2 == 1) {
            return this.singleByteMappings.get(Integer.valueOf(bArr[i] & UByte.MAX_VALUE));
        }
        if (i2 != 2) {
            return null;
        }
        return this.doubleByteMappings.get(Integer.valueOf(((bArr[i] & UByte.MAX_VALUE) << 8) + (bArr[i + 1] & UByte.MAX_VALUE)));
    }

    public Map<Integer, Integer> createReverseMapping() throws IOException {
        HashMap map = new HashMap();
        for (Map.Entry<Integer, String> entry : this.singleByteMappings.entrySet()) {
            map.put(Integer.valueOf(convertToInt(entry.getValue())), entry.getKey());
        }
        for (Map.Entry<Integer, String> entry2 : this.doubleByteMappings.entrySet()) {
            map.put(Integer.valueOf(convertToInt(entry2.getValue())), entry2.getKey());
        }
        return map;
    }

    public Map<Integer, Integer> createDirectMapping() throws IOException {
        HashMap map = new HashMap();
        for (Map.Entry<Integer, String> entry : this.singleByteMappings.entrySet()) {
            map.put(entry.getKey(), Integer.valueOf(convertToInt(entry.getValue())));
        }
        for (Map.Entry<Integer, String> entry2 : this.doubleByteMappings.entrySet()) {
            map.put(entry2.getKey(), Integer.valueOf(convertToInt(entry2.getValue())));
        }
        return map;
    }

    private int convertToInt(String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-16BE");
        int i = 0;
        for (int i2 = 0; i2 < bytes.length - 1; i2++) {
            i = (i + (bytes[i2] & UByte.MAX_VALUE)) << 8;
        }
        return i + (bytes[bytes.length - 1] & UByte.MAX_VALUE);
    }

    void addChar(int i, String str) {
        this.doubleByteMappings.put(Integer.valueOf(i), str);
    }

    @Override // com.itextpdf.text.pdf.fonts.cmaps.AbstractCMap
    void addChar(PdfString pdfString, PdfObject pdfObject) {
        try {
            byte[] bytes = pdfString.getBytes();
            String strCreateStringFromBytes = createStringFromBytes(pdfObject.getBytes());
            if (bytes.length == 1) {
                this.singleByteMappings.put(Integer.valueOf(bytes[0] & UByte.MAX_VALUE), strCreateStringFromBytes);
            } else {
                if (bytes.length == 2) {
                    this.doubleByteMappings.put(Integer.valueOf((bytes[1] & UByte.MAX_VALUE) | ((bytes[0] & UByte.MAX_VALUE) << 8)), strCreateStringFromBytes);
                    return;
                }
                throw new IOException(MessageLocalization.getComposedMessage("mapping.code.should.be.1.or.two.bytes.and.not.1", bytes.length));
            }
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }

    private String createStringFromBytes(byte[] bArr) throws IOException {
        if (bArr.length == 1) {
            return new String(bArr);
        }
        return new String(bArr, "UTF-16BE");
    }

    public static CMapToUnicode getIdentity() {
        CMapToUnicode cMapToUnicode = new CMapToUnicode();
        for (int i = 0; i < 65537; i++) {
            cMapToUnicode.addChar(i, Utilities.convertFromUtf32(i));
        }
        return cMapToUnicode;
    }
}
