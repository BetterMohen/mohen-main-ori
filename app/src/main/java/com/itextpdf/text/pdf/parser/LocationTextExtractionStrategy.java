package com.itextpdf.text.pdf.parser;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.apache.http.message.TokenParser;

/* JADX INFO: loaded from: classes.dex */
public class LocationTextExtractionStrategy implements TextExtractionStrategy {
    static boolean DUMP_STATE = false;
    private final List<TextChunk> locationalResult = new ArrayList();

    public interface TextChunkFilter {
        boolean accept(TextChunk textChunk);
    }

    @Override // com.itextpdf.text.pdf.parser.RenderListener
    public void beginTextBlock() {
    }

    @Override // com.itextpdf.text.pdf.parser.RenderListener
    public void endTextBlock() {
    }

    @Override // com.itextpdf.text.pdf.parser.RenderListener
    public void renderImage(ImageRenderInfo imageRenderInfo) {
    }

    private boolean startsWithSpace(String str) {
        return str.length() != 0 && str.charAt(0) == ' ';
    }

    private boolean endsWithSpace(String str) {
        return str.length() != 0 && str.charAt(str.length() - 1) == ' ';
    }

    private List<TextChunk> filterTextChunks(List<TextChunk> list, TextChunkFilter textChunkFilter) {
        if (textChunkFilter == null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (TextChunk textChunk : list) {
            if (textChunkFilter.accept(textChunk)) {
                arrayList.add(textChunk);
            }
        }
        return arrayList;
    }

    protected boolean isChunkAtWordBoundary(TextChunk textChunk, TextChunk textChunk2) {
        if (textChunk.getCharSpaceWidth() < 0.1f) {
            return false;
        }
        float fDistanceFromEndOf = textChunk.distanceFromEndOf(textChunk2);
        return fDistanceFromEndOf < (-textChunk.getCharSpaceWidth()) || fDistanceFromEndOf > textChunk.getCharSpaceWidth() / 2.0f;
    }

    public String getResultantText(TextChunkFilter textChunkFilter) {
        if (DUMP_STATE) {
            dumpState();
        }
        List<TextChunk> listFilterTextChunks = filterTextChunks(this.locationalResult, textChunkFilter);
        Collections.sort(listFilterTextChunks);
        StringBuffer stringBuffer = new StringBuffer();
        TextChunk textChunk = null;
        for (TextChunk textChunk2 : listFilterTextChunks) {
            if (textChunk != null) {
                if (textChunk2.sameLine(textChunk)) {
                    if (isChunkAtWordBoundary(textChunk2, textChunk) && !startsWithSpace(textChunk2.text) && !endsWithSpace(textChunk.text)) {
                        stringBuffer.append(TokenParser.f809SP);
                    }
                    stringBuffer.append(textChunk2.text);
                } else {
                    stringBuffer.append('\n');
                    stringBuffer.append(textChunk2.text);
                }
            } else {
                stringBuffer.append(textChunk2.text);
            }
            textChunk = textChunk2;
        }
        return stringBuffer.toString();
    }

    @Override // com.itextpdf.text.pdf.parser.TextExtractionStrategy
    public String getResultantText() {
        return getResultantText(null);
    }

    private void dumpState() {
        Iterator<TextChunk> it = this.locationalResult.iterator();
        while (it.hasNext()) {
            it.next().printDiagnostics();
            System.out.println();
        }
    }

    @Override // com.itextpdf.text.pdf.parser.RenderListener
    public void renderText(TextRenderInfo textRenderInfo) {
        LineSegment baseline = textRenderInfo.getBaseline();
        if (textRenderInfo.getRise() != 0.0f) {
            baseline = baseline.transformBy(new Matrix(0.0f, -textRenderInfo.getRise()));
        }
        this.locationalResult.add(new TextChunk(textRenderInfo.getText(), baseline.getStartPoint(), baseline.getEndPoint(), textRenderInfo.getSingleSpaceWidth()));
    }

    public static class TextChunk implements Comparable<TextChunk> {
        private final float charSpaceWidth;
        private final float distParallelEnd;
        private final float distParallelStart;
        private final int distPerpendicular;
        private final Vector endLocation;
        private final int orientationMagnitude;
        private final Vector orientationVector;
        private final Vector startLocation;
        private final String text;

        private static int compareInts(int i, int i2) {
            if (i == i2) {
                return 0;
            }
            return i < i2 ? -1 : 1;
        }

        public TextChunk(String str, Vector vector, Vector vector2, float f) {
            this.text = str;
            this.startLocation = vector;
            this.endLocation = vector2;
            this.charSpaceWidth = f;
            Vector vectorSubtract = vector2.subtract(vector);
            Vector vectorNormalize = (vectorSubtract.length() == 0.0f ? new Vector(1.0f, 0.0f, 0.0f) : vectorSubtract).normalize();
            this.orientationVector = vectorNormalize;
            this.orientationMagnitude = (int) (Math.atan2(vectorNormalize.get(1), vectorNormalize.get(0)) * 1000.0d);
            this.distPerpendicular = (int) vector.subtract(new Vector(0.0f, 0.0f, 1.0f)).cross(vectorNormalize).get(2);
            this.distParallelStart = vectorNormalize.dot(vector);
            this.distParallelEnd = vectorNormalize.dot(vector2);
        }

        public Vector getStartLocation() {
            return this.startLocation;
        }

        public Vector getEndLocation() {
            return this.endLocation;
        }

        public String getText() {
            return this.text;
        }

        public float getCharSpaceWidth() {
            return this.charSpaceWidth;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void printDiagnostics() {
            System.out.println("Text (@" + this.startLocation + " -> " + this.endLocation + "): " + this.text);
            System.out.println("orientationMagnitude: " + this.orientationMagnitude);
            System.out.println("distPerpendicular: " + this.distPerpendicular);
            System.out.println("distParallel: " + this.distParallelStart);
        }

        public boolean sameLine(TextChunk textChunk) {
            return this.orientationMagnitude == textChunk.orientationMagnitude && this.distPerpendicular == textChunk.distPerpendicular;
        }

        public float distanceFromEndOf(TextChunk textChunk) {
            return this.distParallelStart - textChunk.distParallelEnd;
        }

        @Override // java.lang.Comparable
        public int compareTo(TextChunk textChunk) {
            if (this == textChunk) {
                return 0;
            }
            int iCompareInts = compareInts(this.orientationMagnitude, textChunk.orientationMagnitude);
            if (iCompareInts != 0) {
                return iCompareInts;
            }
            int iCompareInts2 = compareInts(this.distPerpendicular, textChunk.distPerpendicular);
            return iCompareInts2 != 0 ? iCompareInts2 : Float.compare(this.distParallelStart, textChunk.distParallelStart);
        }
    }
}
