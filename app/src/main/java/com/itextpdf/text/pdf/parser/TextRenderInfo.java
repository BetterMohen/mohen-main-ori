package com.itextpdf.text.pdf.parser;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.pdf.CMapAwareDocumentFont;
import com.itextpdf.text.pdf.DocumentFont;
import com.itextpdf.text.pdf.PdfString;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.UByte;
import kotlin.text.Typography;
import org.apache.http.message.TokenParser;

/* JADX INFO: loaded from: classes.dex */
public class TextRenderInfo {
    private double[] fontMatrix;

    /* JADX INFO: renamed from: gs */
    private final GraphicsState f487gs;
    private final Collection<MarkedContentInfo> markedContentInfos;
    private final PdfString string;
    private final Matrix textToUserSpaceTransformMatrix;
    private String text = null;
    private Float unscaledWidth = null;

    TextRenderInfo(PdfString pdfString, GraphicsState graphicsState, Matrix matrix, Collection<MarkedContentInfo> collection) {
        this.fontMatrix = null;
        this.string = pdfString;
        this.textToUserSpaceTransformMatrix = matrix.multiply(graphicsState.ctm);
        this.f487gs = graphicsState;
        this.markedContentInfos = new ArrayList(collection);
        this.fontMatrix = graphicsState.font.getFontMatrix();
    }

    private TextRenderInfo(TextRenderInfo textRenderInfo, PdfString pdfString, float f) {
        this.fontMatrix = null;
        this.string = pdfString;
        this.textToUserSpaceTransformMatrix = new Matrix(f, 0.0f).multiply(textRenderInfo.textToUserSpaceTransformMatrix);
        GraphicsState graphicsState = textRenderInfo.f487gs;
        this.f487gs = graphicsState;
        this.markedContentInfos = textRenderInfo.markedContentInfos;
        this.fontMatrix = graphicsState.font.getFontMatrix();
    }

    public String getText() {
        if (this.text == null) {
            this.text = decode(this.string);
        }
        return this.text;
    }

    public PdfString getPdfString() {
        return this.string;
    }

    public boolean hasMcid(int i) {
        return hasMcid(i, false);
    }

    public boolean hasMcid(int i, boolean z) {
        if (z) {
            if (this.markedContentInfos instanceof ArrayList) {
                Integer mcid = getMcid();
                return mcid != null && mcid.intValue() == i;
            }
        } else {
            for (MarkedContentInfo markedContentInfo : this.markedContentInfos) {
                if (markedContentInfo.hasMcid() && markedContentInfo.getMcid() == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public Integer getMcid() {
        Collection<MarkedContentInfo> collection = this.markedContentInfos;
        if (!(collection instanceof ArrayList)) {
            return null;
        }
        ArrayList arrayList = (ArrayList) collection;
        MarkedContentInfo markedContentInfo = arrayList.size() > 0 ? (MarkedContentInfo) arrayList.get(arrayList.size() - 1) : null;
        if (markedContentInfo == null || !markedContentInfo.hasMcid()) {
            return null;
        }
        return Integer.valueOf(markedContentInfo.getMcid());
    }

    float getUnscaledWidth() {
        if (this.unscaledWidth == null) {
            this.unscaledWidth = Float.valueOf(getPdfStringWidth(this.string, false));
        }
        return this.unscaledWidth.floatValue();
    }

    public LineSegment getBaseline() {
        return getUnscaledBaselineWithOffset(this.f487gs.rise + 0.0f).transformBy(this.textToUserSpaceTransformMatrix);
    }

    public LineSegment getUnscaledBaseline() {
        return getUnscaledBaselineWithOffset(this.f487gs.rise + 0.0f);
    }

    public LineSegment getAscentLine() {
        return getUnscaledBaselineWithOffset(this.f487gs.getFont().getFontDescriptor(1, this.f487gs.getFontSize()) + this.f487gs.rise).transformBy(this.textToUserSpaceTransformMatrix);
    }

    public LineSegment getDescentLine() {
        return getUnscaledBaselineWithOffset(this.f487gs.getFont().getFontDescriptor(3, this.f487gs.getFontSize()) + this.f487gs.rise).transformBy(this.textToUserSpaceTransformMatrix);
    }

    private LineSegment getUnscaledBaselineWithOffset(float f) {
        String unicodeString = this.string.toUnicodeString();
        return new LineSegment(new Vector(0.0f, f, 1.0f), new Vector(getUnscaledWidth() - ((this.f487gs.characterSpacing + ((unicodeString.length() <= 0 || unicodeString.charAt(unicodeString.length() + (-1)) != ' ') ? 0.0f : this.f487gs.wordSpacing)) * this.f487gs.horizontalScaling), f, 1.0f));
    }

    public DocumentFont getFont() {
        return this.f487gs.getFont();
    }

    public float getRise() {
        if (this.f487gs.rise == 0.0f) {
            return 0.0f;
        }
        return convertHeightFromTextSpaceToUserSpace(this.f487gs.rise);
    }

    private float convertWidthFromTextSpaceToUserSpace(float f) {
        return new LineSegment(new Vector(0.0f, 0.0f, 1.0f), new Vector(f, 0.0f, 1.0f)).transformBy(this.textToUserSpaceTransformMatrix).getLength();
    }

    private float convertHeightFromTextSpaceToUserSpace(float f) {
        return new LineSegment(new Vector(0.0f, 0.0f, 1.0f), new Vector(0.0f, f, 1.0f)).transformBy(this.textToUserSpaceTransformMatrix).getLength();
    }

    public float getSingleSpaceWidth() {
        return convertWidthFromTextSpaceToUserSpace(getUnscaledFontSpaceWidth());
    }

    public int getTextRenderMode() {
        return this.f487gs.renderMode;
    }

    public BaseColor getFillColor() {
        return this.f487gs.fillColor;
    }

    public BaseColor getStrokeColor() {
        return this.f487gs.strokeColor;
    }

    private float getUnscaledFontSpaceWidth() {
        CMapAwareDocumentFont cMapAwareDocumentFont = this.f487gs.font;
        char c = TokenParser.f809SP;
        if (cMapAwareDocumentFont.getWidth(32) == 0) {
            c = Typography.nbsp;
        }
        return getStringWidth(String.valueOf(c));
    }

    private float getStringWidth(String str) {
        float width = 0.0f;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            width += (((this.f487gs.font.getWidth(cCharAt) / 1000.0f) * this.f487gs.fontSize) + this.f487gs.characterSpacing + (cCharAt == ' ' ? this.f487gs.wordSpacing : 0.0f)) * this.f487gs.horizontalScaling;
        }
        return width;
    }

    private float getPdfStringWidth(PdfString pdfString, boolean z) {
        if (z) {
            float[] widthAndWordSpacing = getWidthAndWordSpacing(pdfString, z);
            return ((widthAndWordSpacing[0] * this.f487gs.fontSize) + this.f487gs.characterSpacing + widthAndWordSpacing[1]) * this.f487gs.horizontalScaling;
        }
        float pdfStringWidth = 0.0f;
        for (PdfString pdfString2 : splitString(pdfString)) {
            pdfStringWidth += getPdfStringWidth(pdfString2, true);
        }
        return pdfStringWidth;
    }

    public List<TextRenderInfo> getCharacterRenderInfos() {
        ArrayList arrayList = new ArrayList(this.string.length());
        PdfString[] pdfStringArrSplitString = splitString(this.string);
        float f = 0.0f;
        for (int i = 0; i < pdfStringArrSplitString.length; i++) {
            float[] widthAndWordSpacing = getWidthAndWordSpacing(pdfStringArrSplitString[i], true);
            arrayList.add(new TextRenderInfo(this, pdfStringArrSplitString[i], f));
            f += ((widthAndWordSpacing[0] * this.f487gs.fontSize) + this.f487gs.characterSpacing + widthAndWordSpacing[1]) * this.f487gs.horizontalScaling;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((TextRenderInfo) it.next()).getUnscaledWidth();
        }
        return arrayList;
    }

    private float[] getWidthAndWordSpacing(PdfString pdfString, boolean z) {
        if (!z) {
            throw new UnsupportedOperationException();
        }
        float[] fArr = new float[2];
        String strDecode = decode(pdfString);
        fArr[0] = (float) (((double) this.f487gs.font.getWidth(getCharCode(strDecode))) * this.fontMatrix[0]);
        fArr[1] = strDecode.equals(" ") ? this.f487gs.wordSpacing : 0.0f;
        return fArr;
    }

    private String decode(PdfString pdfString) {
        byte[] bytes = pdfString.getBytes();
        return this.f487gs.font.decode(bytes, 0, bytes.length);
    }

    private int getCharCode(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-16BE");
            int i = 0;
            for (int i2 = 0; i2 < bytes.length - 1; i2++) {
                i = (i + (bytes[i2] & UByte.MAX_VALUE)) << 8;
            }
            return bytes.length > 0 ? i + (bytes[bytes.length - 1] & UByte.MAX_VALUE) : i;
        } catch (UnsupportedEncodingException unused) {
            return 0;
        }
    }

    private PdfString[] splitString(PdfString pdfString) {
        ArrayList arrayList = new ArrayList();
        String string = pdfString.toString();
        int i = 0;
        while (i < string.length()) {
            int i2 = i + 1;
            PdfString pdfString2 = new PdfString(string.substring(i, i2), pdfString.getEncoding());
            if (decode(pdfString2).length() == 0 && i < string.length() - 1) {
                pdfString2 = new PdfString(string.substring(i, i + 2), pdfString.getEncoding());
                i = i2;
            }
            arrayList.add(pdfString2);
            i++;
        }
        return (PdfString[]) arrayList.toArray(new PdfString[arrayList.size()]);
    }
}
