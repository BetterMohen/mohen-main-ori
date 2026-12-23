package com.itextpdf.text.pdf.parser;

/* JADX INFO: loaded from: classes.dex */
public class PathPaintingRenderInfo {
    public static final int EVEN_ODD_RULE = 2;
    public static final int FILL = 2;
    public static final int NONZERO_WINDING_RULE = 1;
    public static final int NO_OP = 0;
    public static final int STROKE = 1;

    /* JADX INFO: renamed from: gs */
    private GraphicsState f486gs;
    private int operation;
    private int rule;

    public PathPaintingRenderInfo(int i, int i2, GraphicsState graphicsState) {
        this.operation = i;
        this.rule = i2;
        this.f486gs = graphicsState;
    }

    public PathPaintingRenderInfo(int i, GraphicsState graphicsState) {
        this(i, 1, graphicsState);
    }

    public int getOperation() {
        return this.operation;
    }

    public int getRule() {
        return this.rule;
    }

    public Matrix getCtm() {
        return this.f486gs.ctm;
    }

    public float getLineWidth() {
        return this.f486gs.getLineWidth();
    }

    public int getLineCapStyle() {
        return this.f486gs.getLineCapStyle();
    }

    public int getLineJoinStyle() {
        return this.f486gs.getLineJoinStyle();
    }

    public float getMiterLimit() {
        return this.f486gs.getMiterLimit();
    }

    public LineDashPattern getLineDashPattern() {
        return this.f486gs.getLineDashPattern();
    }
}
