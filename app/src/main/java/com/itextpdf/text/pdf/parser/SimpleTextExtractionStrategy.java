package com.itextpdf.text.pdf.parser;

import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public class SimpleTextExtractionStrategy implements TextExtractionStrategy {
    private Vector lastEnd;
    private Vector lastStart;
    private final StringBuffer result = new StringBuffer();

    @Override // com.itextpdf.text.pdf.parser.RenderListener
    public void beginTextBlock() {
    }

    @Override // com.itextpdf.text.pdf.parser.RenderListener
    public void endTextBlock() {
    }

    @Override // com.itextpdf.text.pdf.parser.RenderListener
    public void renderImage(ImageRenderInfo imageRenderInfo) {
    }

    @Override // com.itextpdf.text.pdf.parser.TextExtractionStrategy
    public String getResultantText() {
        return this.result.toString();
    }

    protected final void appendTextChunk(CharSequence charSequence) {
        this.result.append(charSequence);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0040  */
    @Override // com.itextpdf.text.pdf.parser.RenderListener
    public void renderText(TextRenderInfo textRenderInfo) {
        boolean z;
        boolean z2 = this.result.length() == 0;
        LineSegment baseline = textRenderInfo.getBaseline();
        Vector startPoint = baseline.getStartPoint();
        Vector endPoint = baseline.getEndPoint();
        if (z2) {
            z = false;
        } else {
            Vector vector = this.lastStart;
            Vector vector2 = this.lastEnd;
            if (vector2.subtract(vector).cross(vector.subtract(startPoint)).lengthSquared() / vector2.subtract(vector).lengthSquared() > 1.0f) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            appendTextChunk(StringUtils.f779LF);
        } else if (!z2) {
            StringBuffer stringBuffer = this.result;
            if (stringBuffer.charAt(stringBuffer.length() - 1) != ' ' && textRenderInfo.getText().length() > 0 && textRenderInfo.getText().charAt(0) != ' ' && this.lastEnd.subtract(startPoint).length() > textRenderInfo.getSingleSpaceWidth() / 2.0f) {
                appendTextChunk(" ");
            }
        }
        appendTextChunk(textRenderInfo.getText());
        this.lastStart = startPoint;
        this.lastEnd = endPoint;
    }
}
