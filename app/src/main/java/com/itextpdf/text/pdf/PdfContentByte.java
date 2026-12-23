package com.itextpdf.text.pdf;

import com.alibaba.fastjson.asm.Opcodes;
import com.itextpdf.awt.FontMapper;
import com.itextpdf.awt.PdfGraphics2D;
import com.itextpdf.awt.PdfPrinterGraphics2D;
import com.itextpdf.awt.geom.AffineTransform;
import com.itextpdf.awt.geom.Point2D;
import com.itextpdf.text.Annotation;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.Image;
import com.itextpdf.text.ImgJBIG2;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.error_messages.MessageLocalization;
import com.itextpdf.text.exceptions.IllegalPdfSyntaxException;
import com.itextpdf.text.html.HtmlTags;
import com.itextpdf.text.pdf.interfaces.IAccessibleElement;
import com.itextpdf.text.pdf.internal.PdfAnnotationsImp;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.awt.Graphics2D;
import java.awt.print.PrinterJob;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.apache.http.message.TokenParser;

/* JADX INFO: loaded from: classes.dex */
public class PdfContentByte {
    public static final int ALIGN_CENTER = 1;
    public static final int ALIGN_LEFT = 0;
    public static final int ALIGN_RIGHT = 2;
    public static final int LINE_CAP_BUTT = 0;
    public static final int LINE_CAP_PROJECTING_SQUARE = 2;
    public static final int LINE_CAP_ROUND = 1;
    public static final int LINE_JOIN_BEVEL = 2;
    public static final int LINE_JOIN_MITER = 0;
    public static final int LINE_JOIN_ROUND = 1;
    public static final int TEXT_RENDER_MODE_CLIP = 7;
    public static final int TEXT_RENDER_MODE_FILL = 0;
    public static final int TEXT_RENDER_MODE_FILL_CLIP = 4;
    public static final int TEXT_RENDER_MODE_FILL_STROKE = 2;
    public static final int TEXT_RENDER_MODE_FILL_STROKE_CLIP = 6;
    public static final int TEXT_RENDER_MODE_INVISIBLE = 3;
    public static final int TEXT_RENDER_MODE_STROKE = 1;
    public static final int TEXT_RENDER_MODE_STROKE_CLIP = 5;
    private static HashMap<PdfName, String> abrev;
    private static final float[] unitRect = {0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
    protected ArrayList<Integer> layerDepth;
    protected PdfDocument pdf;
    protected PdfWriter writer;
    protected ByteBuffer content = new ByteBuffer();
    protected int markedContentSize = 0;
    protected GraphicState state = new GraphicState();
    protected ArrayList<GraphicState> stateList = new ArrayList<>();
    protected int separator = 10;
    private int mcDepth = 0;
    private boolean inText = false;
    private ArrayList<IAccessibleElement> mcElements = new ArrayList<>();
    protected PdfContentByte duplicatedFrom = null;

    public static class GraphicState {
        ColorDetails colorDetails;
        FontDetails fontDetails;
        float size;
        protected float xTLM = 0.0f;
        protected float yTLM = 0.0f;
        protected float aTLM = 1.0f;
        protected float bTLM = 0.0f;
        protected float cTLM = 0.0f;
        protected float dTLM = 1.0f;

        /* JADX INFO: renamed from: tx */
        protected float f277tx = 0.0f;
        protected float leading = 0.0f;
        protected float scale = 100.0f;
        protected float charSpace = 0.0f;
        protected float wordSpace = 0.0f;
        protected BaseColor colorFill = new GrayColor(0);
        protected BaseColor colorStroke = new GrayColor(0);
        protected int textRenderMode = 0;
        protected AffineTransform CTM = new AffineTransform();
        protected PdfObject extGState = null;

        GraphicState() {
        }

        GraphicState(GraphicState graphicState) {
            copyParameters(graphicState);
        }

        void copyParameters(GraphicState graphicState) {
            this.fontDetails = graphicState.fontDetails;
            this.colorDetails = graphicState.colorDetails;
            this.size = graphicState.size;
            this.xTLM = graphicState.xTLM;
            this.yTLM = graphicState.yTLM;
            this.aTLM = graphicState.aTLM;
            this.bTLM = graphicState.bTLM;
            this.cTLM = graphicState.cTLM;
            this.dTLM = graphicState.dTLM;
            this.f277tx = graphicState.f277tx;
            this.leading = graphicState.leading;
            this.scale = graphicState.scale;
            this.charSpace = graphicState.charSpace;
            this.wordSpace = graphicState.wordSpace;
            this.colorFill = graphicState.colorFill;
            this.colorStroke = graphicState.colorStroke;
            this.CTM = new AffineTransform(graphicState.CTM);
            this.textRenderMode = graphicState.textRenderMode;
            this.extGState = graphicState.extGState;
        }

        void restore(GraphicState graphicState) {
            copyParameters(graphicState);
        }
    }

    static {
        HashMap<PdfName, String> map = new HashMap<>();
        abrev = map;
        map.put(PdfName.BITSPERCOMPONENT, "/BPC ");
        abrev.put(PdfName.COLORSPACE, "/CS ");
        abrev.put(PdfName.DECODE, "/D ");
        abrev.put(PdfName.DECODEPARMS, "/DP ");
        abrev.put(PdfName.FILTER, "/F ");
        abrev.put(PdfName.HEIGHT, "/H ");
        abrev.put(PdfName.IMAGEMASK, "/IM ");
        abrev.put(PdfName.INTENT, "/Intent ");
        abrev.put(PdfName.INTERPOLATE, "/I ");
        abrev.put(PdfName.WIDTH, "/W ");
    }

    public PdfContentByte(PdfWriter pdfWriter) {
        if (pdfWriter != null) {
            this.writer = pdfWriter;
            this.pdf = pdfWriter.getPdfDocument();
        }
    }

    public String toString() {
        return this.content.toString();
    }

    public boolean isTagged() {
        PdfWriter pdfWriter = this.writer;
        return pdfWriter != null && pdfWriter.isTagged();
    }

    public ByteBuffer getInternalBuffer() {
        return this.content;
    }

    public byte[] toPdf(PdfWriter pdfWriter) {
        sanityCheck();
        return this.content.toByteArray();
    }

    public void add(PdfContentByte pdfContentByte) {
        PdfWriter pdfWriter = pdfContentByte.writer;
        if (pdfWriter != null && this.writer != pdfWriter) {
            throw new RuntimeException(MessageLocalization.getComposedMessage("inconsistent.writers.are.you.mixing.two.documents", new Object[0]));
        }
        this.content.append(pdfContentByte.content);
        this.markedContentSize += pdfContentByte.markedContentSize;
    }

    public float getXTLM() {
        return this.state.xTLM;
    }

    public float getYTLM() {
        return this.state.yTLM;
    }

    public float getLeading() {
        return this.state.leading;
    }

    public float getCharacterSpacing() {
        return this.state.charSpace;
    }

    public float getWordSpacing() {
        return this.state.wordSpace;
    }

    public float getHorizontalScaling() {
        return this.state.scale;
    }

    public void setFlatness(float f) {
        setFlatness(f);
    }

    public void setFlatness(double d) {
        if (d < 0.0d || d > 100.0d) {
            return;
        }
        this.content.append(d).append(" i").append_i(this.separator);
    }

    public void setLineCap(int i) {
        if (i < 0 || i > 2) {
            return;
        }
        this.content.append(i).append(" J").append_i(this.separator);
    }

    public void setRenderingIntent(PdfName pdfName) {
        this.content.append(pdfName.getBytes()).append(" ri").append_i(this.separator);
    }

    public void setLineDash(float f) {
        setLineDash(f);
    }

    public void setLineDash(double d) {
        this.content.append("[] ").append(d).append(" d").append_i(this.separator);
    }

    public void setLineDash(float f, float f2) {
        setLineDash(f, f2);
    }

    public void setLineDash(double d, double d2) {
        this.content.append(LatexConstant.Bracket_Left).append(d).append("] ").append(d2).append(" d").append_i(this.separator);
    }

    public void setLineDash(float f, float f2, float f3) {
        setLineDash(f, f2, f3);
    }

    public void setLineDash(double d, double d2, double d3) {
        this.content.append(LatexConstant.Bracket_Left).append(d).append(TokenParser.f809SP).append(d2).append("] ").append(d3).append(" d").append_i(this.separator);
    }

    public final void setLineDash(float[] fArr, float f) {
        this.content.append(LatexConstant.Bracket_Left);
        for (int i = 0; i < fArr.length; i++) {
            this.content.append(fArr[i]);
            if (i < fArr.length - 1) {
                this.content.append(TokenParser.f809SP);
            }
        }
        this.content.append("] ").append(f).append(" d").append_i(this.separator);
    }

    public final void setLineDash(double[] dArr, double d) {
        this.content.append(LatexConstant.Bracket_Left);
        for (int i = 0; i < dArr.length; i++) {
            this.content.append(dArr[i]);
            if (i < dArr.length - 1) {
                this.content.append(TokenParser.f809SP);
            }
        }
        this.content.append("] ").append(d).append(" d").append_i(this.separator);
    }

    public void setLineJoin(int i) {
        if (i < 0 || i > 2) {
            return;
        }
        this.content.append(i).append(" j").append_i(this.separator);
    }

    public void setLineWidth(float f) {
        setLineWidth(f);
    }

    public void setLineWidth(double d) {
        this.content.append(d).append(" w").append_i(this.separator);
    }

    public void setMiterLimit(float f) {
        setMiterLimit(f);
    }

    public void setMiterLimit(double d) {
        if (d > 1.0d) {
            this.content.append(d).append(" M").append_i(this.separator);
        }
    }

    public void clip() {
        if (this.inText && isTagged()) {
            endText();
        }
        this.content.append("W").append_i(this.separator);
    }

    public void eoClip() {
        if (this.inText && isTagged()) {
            endText();
        }
        this.content.append("W*").append_i(this.separator);
    }

    public void setGrayFill(float f) {
        saveColor(new GrayColor(f), true);
        this.content.append(f).append(" g").append_i(this.separator);
    }

    public void resetGrayFill() {
        saveColor(new GrayColor(0), true);
        this.content.append("0 g").append_i(this.separator);
    }

    public void setGrayStroke(float f) {
        saveColor(new GrayColor(f), false);
        this.content.append(f).append(" G").append_i(this.separator);
    }

    public void resetGrayStroke() {
        saveColor(new GrayColor(0), false);
        this.content.append("0 G").append_i(this.separator);
    }

    private void HelperRGB(float f, float f2, float f3) {
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        if (f2 < 0.0f) {
            f2 = 0.0f;
        } else if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        if (f3 < 0.0f) {
            f3 = 0.0f;
        } else if (f3 > 1.0f) {
            f3 = 1.0f;
        }
        this.content.append(f).append(TokenParser.f809SP).append(f2).append(TokenParser.f809SP).append(f3);
    }

    public void setRGBColorFillF(float f, float f2, float f3) {
        saveColor(new BaseColor(f, f2, f3), true);
        HelperRGB(f, f2, f3);
        this.content.append(" rg").append_i(this.separator);
    }

    public void resetRGBColorFill() {
        resetGrayFill();
    }

    public void setRGBColorStrokeF(float f, float f2, float f3) {
        saveColor(new BaseColor(f, f2, f3), false);
        HelperRGB(f, f2, f3);
        this.content.append(" RG").append_i(this.separator);
    }

    public void resetRGBColorStroke() {
        resetGrayStroke();
    }

    private void HelperCMYK(float f, float f2, float f3, float f4) {
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        if (f2 < 0.0f) {
            f2 = 0.0f;
        } else if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        if (f3 < 0.0f) {
            f3 = 0.0f;
        } else if (f3 > 1.0f) {
            f3 = 1.0f;
        }
        if (f4 < 0.0f) {
            f4 = 0.0f;
        } else if (f4 > 1.0f) {
            f4 = 1.0f;
        }
        this.content.append(f).append(TokenParser.f809SP).append(f2).append(TokenParser.f809SP).append(f3).append(TokenParser.f809SP).append(f4);
    }

    public void setCMYKColorFillF(float f, float f2, float f3, float f4) {
        saveColor(new CMYKColor(f, f2, f3, f4), true);
        HelperCMYK(f, f2, f3, f4);
        this.content.append(" k").append_i(this.separator);
    }

    public void resetCMYKColorFill() {
        saveColor(new CMYKColor(0, 0, 0, 1), true);
        this.content.append("0 0 0 1 k").append_i(this.separator);
    }

    public void setCMYKColorStrokeF(float f, float f2, float f3, float f4) {
        saveColor(new CMYKColor(f, f2, f3, f4), false);
        HelperCMYK(f, f2, f3, f4);
        this.content.append(" K").append_i(this.separator);
    }

    public void resetCMYKColorStroke() {
        saveColor(new CMYKColor(0, 0, 0, 1), false);
        this.content.append("0 0 0 1 K").append_i(this.separator);
    }

    public void moveTo(float f, float f2) {
        moveTo(f, f2);
    }

    public void moveTo(double d, double d2) {
        if (this.inText) {
            if (isTagged()) {
                endText();
            } else {
                throw new IllegalPdfSyntaxException(MessageLocalization.getComposedMessage("path.construction.operator.inside.text.object", new Object[0]));
            }
        }
        this.content.append(d).append(TokenParser.f809SP).append(d2).append(" m").append_i(this.separator);
    }

    public void lineTo(float f, float f2) {
        lineTo(f, f2);
    }

    public void lineTo(double d, double d2) {
        if (this.inText) {
            if (isTagged()) {
                endText();
            } else {
                throw new IllegalPdfSyntaxException(MessageLocalization.getComposedMessage("path.construction.operator.inside.text.object", new Object[0]));
            }
        }
        this.content.append(d).append(TokenParser.f809SP).append(d2).append(" l").append_i(this.separator);
    }

    public void curveTo(float f, float f2, float f3, float f4, float f5, float f6) {
        curveTo(f, f2, f3, f4, f5, f6);
    }

    public void curveTo(double d, double d2, double d3, double d4, double d5, double d6) {
        if (this.inText) {
            if (isTagged()) {
                endText();
            } else {
                throw new IllegalPdfSyntaxException(MessageLocalization.getComposedMessage("path.construction.operator.inside.text.object", new Object[0]));
            }
        }
        this.content.append(d).append(TokenParser.f809SP).append(d2).append(TokenParser.f809SP).append(d3).append(TokenParser.f809SP).append(d4).append(TokenParser.f809SP).append(d5).append(TokenParser.f809SP).append(d6).append(" c").append_i(this.separator);
    }

    public void curveTo(float f, float f2, float f3, float f4) {
        curveTo(f, f2, f3, f4);
    }

    public void curveTo(double d, double d2, double d3, double d4) {
        if (this.inText) {
            if (isTagged()) {
                endText();
            } else {
                throw new IllegalPdfSyntaxException(MessageLocalization.getComposedMessage("path.construction.operator.inside.text.object", new Object[0]));
            }
        }
        this.content.append(d).append(TokenParser.f809SP).append(d2).append(TokenParser.f809SP).append(d3).append(TokenParser.f809SP).append(d4).append(" v").append_i(this.separator);
    }

    public void curveFromTo(float f, float f2, float f3, float f4) {
        curveFromTo(f, f2, f3, f4);
    }

    public void curveFromTo(double d, double d2, double d3, double d4) {
        if (this.inText) {
            if (isTagged()) {
                endText();
            } else {
                throw new IllegalPdfSyntaxException(MessageLocalization.getComposedMessage("path.construction.operator.inside.text.object", new Object[0]));
            }
        }
        this.content.append(d).append(TokenParser.f809SP).append(d2).append(TokenParser.f809SP).append(d3).append(TokenParser.f809SP).append(d4).append(" y").append_i(this.separator);
    }

    public void circle(float f, float f2, float f3) {
        circle(f, f2, f3);
    }

    public void circle(double d, double d2, double d3) {
        double d4 = d + d3;
        moveTo(d4, d2);
        double d5 = d3 * ((double) 0.5523f);
        double d6 = d2 + d5;
        double d7 = d + d5;
        double d8 = d2 + d3;
        curveTo(d4, d6, d7, d8, d, d8);
        double d9 = d - d5;
        double d10 = d - d3;
        curveTo(d9, d8, d10, d6, d10, d2);
        double d11 = d2 - d5;
        double d12 = d2 - d3;
        curveTo(d10, d11, d9, d12, d, d12);
        curveTo(d7, d12, d4, d11, d4, d2);
    }

    public void rectangle(float f, float f2, float f3, float f4) {
        rectangle(f, f2, f3, f4);
    }

    public void rectangle(double d, double d2, double d3, double d4) {
        if (this.inText) {
            if (isTagged()) {
                endText();
            } else {
                throw new IllegalPdfSyntaxException(MessageLocalization.getComposedMessage("path.construction.operator.inside.text.object", new Object[0]));
            }
        }
        this.content.append(d).append(TokenParser.f809SP).append(d2).append(TokenParser.f809SP).append(d3).append(TokenParser.f809SP).append(d4).append(" re").append_i(this.separator);
    }

    private boolean compareColors(BaseColor baseColor, BaseColor baseColor2) {
        if (baseColor == null && baseColor2 == null) {
            return true;
        }
        if (baseColor == null || baseColor2 == null) {
            return false;
        }
        if (baseColor instanceof ExtendedColor) {
            return baseColor.equals(baseColor2);
        }
        return baseColor2.equals(baseColor);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0128  */
    /* JADX WARN: Code duplicated, block: B:62:0x012c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0137 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x0139  */
    /* JADX WARN: Code duplicated, block: B:68:0x013d  */
    /* JADX WARN: Code duplicated, block: B:71:0x014d  */
    /* JADX WARN: Code duplicated, block: B:72:0x014f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0156  */
    /* JADX WARN: Code duplicated, block: B:76:0x0158  */
    /* JADX WARN: Code duplicated, block: B:80:0x0164 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0166  */
    /* JADX WARN: Code duplicated, block: B:83:0x016c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x016e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0172  */
    /* JADX WARN: Code duplicated, block: B:87:0x0177  */
    /* JADX WARN: Code duplicated, block: B:89:0x0188  */
    public void variableRectangle(Rectangle rectangle) {
        boolean z;
        float f;
        BaseColor baseColor;
        float f2;
        boolean zCompareColors;
        boolean zCompareColors2;
        float f3;
        float f4;
        float top = rectangle.getTop();
        float bottom = rectangle.getBottom();
        float right = rectangle.getRight();
        float left = rectangle.getLeft();
        float borderWidthTop = rectangle.getBorderWidthTop();
        float borderWidthBottom = rectangle.getBorderWidthBottom();
        float borderWidthRight = rectangle.getBorderWidthRight();
        float borderWidthLeft = rectangle.getBorderWidthLeft();
        BaseColor borderColorTop = rectangle.getBorderColorTop();
        BaseColor borderColorBottom = rectangle.getBorderColorBottom();
        BaseColor borderColorRight = rectangle.getBorderColorRight();
        BaseColor borderColorLeft = rectangle.getBorderColorLeft();
        saveState();
        setLineCap(0);
        setLineJoin(0);
        float f5 = 0.0f;
        borderColorRight = null;
        boolean z2 = true;
        if (borderWidthTop > 0.0f) {
            setLineWidth(borderWidthTop);
            if (borderColorTop == null) {
                resetRGBColorStroke();
            } else {
                setColorStroke(borderColorTop);
            }
            float f6 = top - (borderWidthTop / 2.0f);
            moveTo(left, f6);
            lineTo(right, f6);
            stroke();
            f = borderWidthTop;
            baseColor = borderColorTop;
            z = true;
        } else {
            z = false;
            f = 0.0f;
            baseColor = null;
        }
        if (borderWidthBottom > 0.0f) {
            if (borderWidthBottom != f) {
                setLineWidth(borderWidthBottom);
                f = borderWidthBottom;
            }
            if (!z || !compareColors(baseColor, borderColorBottom)) {
                if (borderColorBottom == null) {
                    resetRGBColorStroke();
                } else {
                    setColorStroke(borderColorBottom);
                }
                baseColor = borderColorBottom;
                z = true;
            }
            float f7 = bottom + (borderWidthBottom / 2.0f);
            moveTo(right, f7);
            lineTo(left, f7);
            stroke();
            f5 = 0.0f;
        }
        if (borderWidthRight > f5) {
            if (borderWidthRight != f) {
                setLineWidth(borderWidthRight);
                f = borderWidthRight;
            }
            if (!z || !compareColors(baseColor, borderColorRight)) {
                if (borderColorRight == null) {
                    resetRGBColorStroke();
                } else {
                    setColorStroke(borderColorRight);
                }
                baseColor = borderColorRight;
                z = true;
            }
            boolean zCompareColors3 = compareColors(borderColorTop, borderColorRight);
            boolean zCompareColors4 = compareColors(borderColorBottom, borderColorRight);
            BaseColor baseColor2 = baseColor;
            float f8 = right - (borderWidthRight / 2.0f);
            moveTo(f8, zCompareColors3 ? top : top - borderWidthTop);
            lineTo(f8, zCompareColors4 ? bottom : bottom + borderWidthBottom);
            stroke();
            if (zCompareColors3 && zCompareColors4) {
                baseColor = baseColor2;
                f = f;
            } else {
                if (borderColorRight == null) {
                    resetRGBColorFill();
                } else {
                    setColorFill(borderColorRight);
                }
                if (!zCompareColors3) {
                    moveTo(right, top);
                    float f9 = top - borderWidthTop;
                    lineTo(right, f9);
                    lineTo(right - borderWidthRight, f9);
                    fill();
                }
                if (!zCompareColors4) {
                    moveTo(right, bottom);
                    float f10 = bottom + borderWidthBottom;
                    lineTo(right, f10);
                    lineTo(right - borderWidthRight, f10);
                    fill();
                }
                baseColor = baseColor2;
                f = f;
                f2 = 0.0f;
            }
            if (borderWidthLeft > f2) {
                if (borderWidthLeft != f) {
                    setLineWidth(borderWidthLeft);
                }
                if (z || !compareColors(baseColor, borderColorLeft)) {
                    if (borderColorLeft == null) {
                        resetRGBColorStroke();
                    } else {
                        setColorStroke(borderColorLeft);
                    }
                }
                zCompareColors = compareColors(borderColorTop, borderColorLeft);
                zCompareColors2 = compareColors(borderColorBottom, borderColorLeft);
                float f11 = (borderWidthLeft / 2.0f) + left;
                if (zCompareColors) {
                    f3 = top;
                } else {
                    f3 = top - borderWidthTop;
                }
                moveTo(f11, f3);
                if (zCompareColors2) {
                    f4 = bottom;
                } else {
                    f4 = bottom + borderWidthBottom;
                }
                lineTo(f11, f4);
                stroke();
                if (zCompareColors || !zCompareColors2) {
                    if (z2 || !compareColors(borderColorRight, borderColorLeft)) {
                        if (borderColorLeft == null) {
                            resetRGBColorFill();
                        } else {
                            setColorFill(borderColorLeft);
                        }
                    }
                    if (!zCompareColors) {
                        moveTo(left, top);
                        float f12 = top - borderWidthTop;
                        lineTo(left, f12);
                        lineTo(left + borderWidthLeft, f12);
                        fill();
                    }
                    if (!zCompareColors2) {
                        moveTo(left, bottom);
                        float f13 = bottom + borderWidthBottom;
                        lineTo(left, f13);
                        lineTo(left + borderWidthLeft, f13);
                        fill();
                    }
                }
            }
            restoreState();
        }
        f2 = 0.0f;
        z2 = false;
        if (borderWidthLeft > f2) {
            if (borderWidthLeft != f) {
                setLineWidth(borderWidthLeft);
            }
            if (z) {
                if (borderColorLeft == null) {
                    resetRGBColorStroke();
                } else {
                    setColorStroke(borderColorLeft);
                }
            } else if (borderColorLeft == null) {
                resetRGBColorStroke();
            } else {
                setColorStroke(borderColorLeft);
            }
            zCompareColors = compareColors(borderColorTop, borderColorLeft);
            zCompareColors2 = compareColors(borderColorBottom, borderColorLeft);
            float f14 = (borderWidthLeft / 2.0f) + left;
            if (zCompareColors) {
                f3 = top;
            } else {
                f3 = top - borderWidthTop;
            }
            moveTo(f14, f3);
            if (zCompareColors2) {
                f4 = bottom;
            } else {
                f4 = bottom + borderWidthBottom;
            }
            lineTo(f14, f4);
            stroke();
            if (zCompareColors) {
                if (z2) {
                    if (borderColorLeft == null) {
                        resetRGBColorFill();
                    } else {
                        setColorFill(borderColorLeft);
                    }
                } else if (borderColorLeft == null) {
                    resetRGBColorFill();
                } else {
                    setColorFill(borderColorLeft);
                }
                if (!zCompareColors) {
                    moveTo(left, top);
                    float f15 = top - borderWidthTop;
                    lineTo(left, f15);
                    lineTo(left + borderWidthLeft, f15);
                    fill();
                }
                if (!zCompareColors2) {
                    moveTo(left, bottom);
                    float f16 = bottom + borderWidthBottom;
                    lineTo(left, f16);
                    lineTo(left + borderWidthLeft, f16);
                    fill();
                }
            } else {
                if (z2) {
                    if (borderColorLeft == null) {
                        resetRGBColorFill();
                    } else {
                        setColorFill(borderColorLeft);
                    }
                } else if (borderColorLeft == null) {
                    resetRGBColorFill();
                } else {
                    setColorFill(borderColorLeft);
                }
                if (!zCompareColors) {
                    moveTo(left, top);
                    float f17 = top - borderWidthTop;
                    lineTo(left, f17);
                    lineTo(left + borderWidthLeft, f17);
                    fill();
                }
                if (!zCompareColors2) {
                    moveTo(left, bottom);
                    float f18 = bottom + borderWidthBottom;
                    lineTo(left, f18);
                    lineTo(left + borderWidthLeft, f18);
                    fill();
                }
            }
        }
        restoreState();
    }

    public void rectangle(Rectangle rectangle) {
        float left = rectangle.getLeft();
        float bottom = rectangle.getBottom();
        float right = rectangle.getRight();
        float top = rectangle.getTop();
        BaseColor backgroundColor = rectangle.getBackgroundColor();
        if (backgroundColor != null) {
            saveState();
            setColorFill(backgroundColor);
            rectangle(left, bottom, right - left, top - bottom);
            fill();
            restoreState();
        }
        if (rectangle.hasBorders()) {
            if (rectangle.isUseVariableBorders()) {
                variableRectangle(rectangle);
                return;
            }
            if (rectangle.getBorderWidth() != -1.0f) {
                setLineWidth(rectangle.getBorderWidth());
            }
            BaseColor borderColor = rectangle.getBorderColor();
            if (borderColor != null) {
                setColorStroke(borderColor);
            }
            if (rectangle.hasBorder(15)) {
                rectangle(left, bottom, right - left, top - bottom);
            } else {
                if (rectangle.hasBorder(8)) {
                    moveTo(right, bottom);
                    lineTo(right, top);
                }
                if (rectangle.hasBorder(4)) {
                    moveTo(left, bottom);
                    lineTo(left, top);
                }
                if (rectangle.hasBorder(2)) {
                    moveTo(left, bottom);
                    lineTo(right, bottom);
                }
                if (rectangle.hasBorder(1)) {
                    moveTo(left, top);
                    lineTo(right, top);
                }
            }
            stroke();
            if (borderColor != null) {
                resetRGBColorStroke();
            }
        }
    }

    public void closePath() {
        if (this.inText) {
            if (isTagged()) {
                endText();
            } else {
                throw new IllegalPdfSyntaxException(MessageLocalization.getComposedMessage("path.construction.operator.inside.text.object", new Object[0]));
            }
        }
        this.content.append("h").append_i(this.separator);
    }

    public void newPath() {
        if (this.inText) {
            if (isTagged()) {
                endText();
            } else {
                throw new IllegalPdfSyntaxException(MessageLocalization.getComposedMessage("path.construction.operator.inside.text.object", new Object[0]));
            }
        }
        this.content.append("n").append_i(this.separator);
    }

    public void stroke() {
        if (this.inText) {
            if (isTagged()) {
                endText();
            } else {
                throw new IllegalPdfSyntaxException(MessageLocalization.getComposedMessage("path.construction.operator.inside.text.object", new Object[0]));
            }
        }
        PdfWriter.checkPdfIsoConformance(this.writer, 1, this.state.colorStroke);
        PdfWriter.checkPdfIsoConformance(this.writer, 6, this.state.extGState);
        this.content.append("S").append_i(this.separator);
    }

    public void closePathStroke() {
        if (this.inText) {
            if (isTagged()) {
                endText();
            } else {
                throw new IllegalPdfSyntaxException(MessageLocalization.getComposedMessage("path.construction.operator.inside.text.object", new Object[0]));
            }
        }
        PdfWriter.checkPdfIsoConformance(this.writer, 1, this.state.colorStroke);
        PdfWriter.checkPdfIsoConformance(this.writer, 6, this.state.extGState);
        this.content.append(HtmlTags.f230S).append_i(this.separator);
    }

    public void fill() {
        if (this.inText) {
            if (isTagged()) {
                endText();
            } else {
                throw new IllegalPdfSyntaxException(MessageLocalization.getComposedMessage("path.construction.operator.inside.text.object", new Object[0]));
            }
        }
        PdfWriter.checkPdfIsoConformance(this.writer, 1, this.state.colorFill);
        PdfWriter.checkPdfIsoConformance(this.writer, 6, this.state.extGState);
        this.content.append("f").append_i(this.separator);
    }

    public void eoFill() {
        if (this.inText) {
            if (isTagged()) {
                endText();
            } else {
                throw new IllegalPdfSyntaxException(MessageLocalization.getComposedMessage("path.construction.operator.inside.text.object", new Object[0]));
            }
        }
        PdfWriter.checkPdfIsoConformance(this.writer, 1, this.state.colorFill);
        PdfWriter.checkPdfIsoConformance(this.writer, 6, this.state.extGState);
        this.content.append("f*").append_i(this.separator);
    }

    public void fillStroke() {
        if (this.inText) {
            if (isTagged()) {
                endText();
            } else {
                throw new IllegalPdfSyntaxException(MessageLocalization.getComposedMessage("path.construction.operator.inside.text.object", new Object[0]));
            }
        }
        PdfWriter.checkPdfIsoConformance(this.writer, 1, this.state.colorFill);
        PdfWriter.checkPdfIsoConformance(this.writer, 1, this.state.colorStroke);
        PdfWriter.checkPdfIsoConformance(this.writer, 6, this.state.extGState);
        this.content.append("B").append_i(this.separator);
    }

    public void closePathFillStroke() {
        if (this.inText) {
            if (isTagged()) {
                endText();
            } else {
                throw new IllegalPdfSyntaxException(MessageLocalization.getComposedMessage("path.construction.operator.inside.text.object", new Object[0]));
            }
        }
        PdfWriter.checkPdfIsoConformance(this.writer, 1, this.state.colorFill);
        PdfWriter.checkPdfIsoConformance(this.writer, 1, this.state.colorStroke);
        PdfWriter.checkPdfIsoConformance(this.writer, 6, this.state.extGState);
        this.content.append(HtmlTags.f216B).append_i(this.separator);
    }

    public void eoFillStroke() {
        if (this.inText) {
            if (isTagged()) {
                endText();
            } else {
                throw new IllegalPdfSyntaxException(MessageLocalization.getComposedMessage("path.construction.operator.inside.text.object", new Object[0]));
            }
        }
        PdfWriter.checkPdfIsoConformance(this.writer, 1, this.state.colorFill);
        PdfWriter.checkPdfIsoConformance(this.writer, 1, this.state.colorStroke);
        PdfWriter.checkPdfIsoConformance(this.writer, 6, this.state.extGState);
        this.content.append("B*").append_i(this.separator);
    }

    public void closePathEoFillStroke() {
        if (this.inText) {
            if (isTagged()) {
                endText();
            } else {
                throw new IllegalPdfSyntaxException(MessageLocalization.getComposedMessage("path.construction.operator.inside.text.object", new Object[0]));
            }
        }
        PdfWriter.checkPdfIsoConformance(this.writer, 1, this.state.colorFill);
        PdfWriter.checkPdfIsoConformance(this.writer, 1, this.state.colorStroke);
        PdfWriter.checkPdfIsoConformance(this.writer, 6, this.state.extGState);
        this.content.append("b*").append_i(this.separator);
    }

    public void addImage(Image image) throws DocumentException {
        addImage(image, false);
    }

    public void addImage(Image image, boolean z) throws DocumentException {
        if (!image.hasAbsoluteY()) {
            throw new DocumentException(MessageLocalization.getComposedMessage("the.image.must.have.absolute.positioning", new Object[0]));
        }
        float[] fArrMatrix = image.matrix();
        fArrMatrix[4] = image.getAbsoluteX() - fArrMatrix[4];
        fArrMatrix[5] = image.getAbsoluteY() - fArrMatrix[5];
        addImage(image, fArrMatrix[0], fArrMatrix[1], fArrMatrix[2], fArrMatrix[3], fArrMatrix[4], fArrMatrix[5], z);
    }

    public void addImage(Image image, float f, float f2, float f3, float f4, float f5, float f6) throws DocumentException {
        addImage(image, f, f2, f3, f4, f5, f6, false);
    }

    public void addImage(Image image, double d, double d2, double d3, double d4, double d5, double d6) throws DocumentException {
        addImage(image, d, d2, d3, d4, d5, d6, false);
    }

    public void addImage(Image image, AffineTransform affineTransform) throws DocumentException {
        double[] dArr = new double[6];
        affineTransform.getMatrix(dArr);
        addImage(image, dArr[0], dArr[1], dArr[2], dArr[3], dArr[4], dArr[5], false);
    }

    public void addImage(Image image, float f, float f2, float f3, float f4, float f5, float f6, boolean z) throws DocumentException {
        addImage(image, f, f2, f3, f4, f5, f6, z);
    }

    public void addImage(Image image, double d, double d2, double d3, double d4, double d5, double d6, boolean z) throws DocumentException {
        addImage(image, d, d2, d3, d4, d5, d6, z, false);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x030e A[Catch: IOException -> 0x0417, TryCatch #3 {IOException -> 0x0417, blocks: (B:112:0x0357, B:114:0x035d, B:82:0x0256, B:84:0x0260, B:86:0x026b, B:88:0x0276, B:99:0x0293, B:101:0x029b, B:103:0x02a1, B:104:0x02b9, B:105:0x02cc, B:108:0x030e, B:110:0x031d, B:111:0x032c), top: B:161:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x031d A[Catch: IOException -> 0x0417, TryCatch #3 {IOException -> 0x0417, blocks: (B:112:0x0357, B:114:0x035d, B:82:0x0256, B:84:0x0260, B:86:0x026b, B:88:0x0276, B:99:0x0293, B:101:0x029b, B:103:0x02a1, B:104:0x02b9, B:105:0x02cc, B:108:0x030e, B:110:0x031d, B:111:0x032c), top: B:161:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x035d A[Catch: IOException -> 0x0417, TRY_LEAVE, TryCatch #3 {IOException -> 0x0417, blocks: (B:112:0x0357, B:114:0x035d, B:82:0x0256, B:84:0x0260, B:86:0x026b, B:88:0x0276, B:99:0x0293, B:101:0x029b, B:103:0x02a1, B:104:0x02b9, B:105:0x02cc, B:108:0x030e, B:110:0x031d, B:111:0x032c), top: B:161:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x038c  */
    /* JADX WARN: Code duplicated, block: B:120:0x0394 A[Catch: IOException -> 0x0415, TryCatch #4 {IOException -> 0x0415, blocks: (B:116:0x0382, B:118:0x038e, B:120:0x0394, B:121:0x0397, B:124:0x039e, B:125:0x03a4, B:127:0x03a9, B:128:0x03cc, B:130:0x03d6, B:131:0x03f7, B:134:0x0411), top: B:163:0x0382 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x039d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:124:0x039e A[Catch: IOException -> 0x0415, TryCatch #4 {IOException -> 0x0415, blocks: (B:116:0x0382, B:118:0x038e, B:120:0x0394, B:121:0x0397, B:124:0x039e, B:125:0x03a4, B:127:0x03a9, B:128:0x03cc, B:130:0x03d6, B:131:0x03f7, B:134:0x0411), top: B:163:0x0382 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x03a9 A[Catch: IOException -> 0x0415, LOOP:1: B:125:0x03a4->B:127:0x03a9, LOOP_END, TryCatch #4 {IOException -> 0x0415, blocks: (B:116:0x0382, B:118:0x038e, B:120:0x0394, B:121:0x0397, B:124:0x039e, B:125:0x03a4, B:127:0x03a9, B:128:0x03cc, B:130:0x03d6, B:131:0x03f7, B:134:0x0411), top: B:163:0x0382 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x03d6 A[Catch: IOException -> 0x0415, LOOP:2: B:129:0x03d4->B:130:0x03d6, LOOP_END, TryCatch #4 {IOException -> 0x0415, blocks: (B:116:0x0382, B:118:0x038e, B:120:0x0394, B:121:0x0397, B:124:0x039e, B:125:0x03a4, B:127:0x03a9, B:128:0x03cc, B:130:0x03d6, B:131:0x03f7, B:134:0x0411), top: B:163:0x0382 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0410 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:134:0x0411 A[Catch: IOException -> 0x0415, TRY_LEAVE, TryCatch #4 {IOException -> 0x0415, blocks: (B:116:0x0382, B:118:0x038e, B:120:0x0394, B:121:0x0397, B:124:0x039e, B:125:0x03a4, B:127:0x03a9, B:128:0x03cc, B:130:0x03d6, B:131:0x03f7, B:134:0x0411), top: B:163:0x0382 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0433  */
    /* JADX WARN: Code duplicated, block: B:155:0x01d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x03cc A[EDGE_INSN: B:176:0x03cc->B:128:0x03cc BREAK  A[LOOP:1: B:125:0x03a4->B:127:0x03a9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x0234 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x0233 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x016f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0181 A[Catch: IOException -> 0x0419, TRY_LEAVE, TryCatch #1 {IOException -> 0x0419, blocks: (B:55:0x0172, B:57:0x0181, B:63:0x01e2, B:65:0x01e9, B:67:0x01f2, B:68:0x0207, B:69:0x0216, B:71:0x021c, B:74:0x0234, B:76:0x0241, B:78:0x0247, B:80:0x0253), top: B:157:0x0172 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:71:0x021c A[Catch: IOException -> 0x0419, TryCatch #1 {IOException -> 0x0419, blocks: (B:55:0x0172, B:57:0x0181, B:63:0x01e2, B:65:0x01e9, B:67:0x01f2, B:68:0x0207, B:69:0x0216, B:71:0x021c, B:74:0x0234, B:76:0x0241, B:78:0x0247, B:80:0x0253), top: B:157:0x0172 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x028a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0293 A[Catch: IOException -> 0x0417, TryCatch #3 {IOException -> 0x0417, blocks: (B:112:0x0357, B:114:0x035d, B:82:0x0256, B:84:0x0260, B:86:0x026b, B:88:0x0276, B:99:0x0293, B:101:0x029b, B:103:0x02a1, B:104:0x02b9, B:105:0x02cc, B:108:0x030e, B:110:0x031d, B:111:0x032c), top: B:161:0x00f6 }] */
    protected void addImage(Image image, double d, double d2, double d3, double d4, double d5, double d6, boolean z, boolean z2) throws DocumentException {
        int i;
        String composedMessage;
        int i2;
        int i3;
        PdfContentByte pdfContentByte;
        double d7;
        double d8;
        double d9;
        int i4;
        Annotation annotation;
        int length;
        double[] dArr;
        int i5;
        float[] fArr;
        double d10;
        double dMax;
        double dMax2;
        double dMin;
        PdfAnnotation pdfAnnotationConvertAnnotation;
        int i6;
        PdfImage pdfImage;
        Iterator<PdfName> it;
        PdfName next;
        PdfObject pdfObject;
        String str;
        Iterator<PdfName> it2;
        boolean z3;
        boolean z4;
        byte[] globalBytes;
        PageResources pageResources;
        Image imageMask;
        try {
            AffineTransform affineTransform = new AffineTransform(d, d2, d3, d4, d5, d6);
            if (image.getLayer() != null) {
                beginLayer(image.getLayer());
            }
            if (isTagged()) {
                if (this.inText) {
                    endText();
                }
                Point2D.Float[] floatArr = new Point2D.Float[4];
                try {
                    floatArr[0] = new Point2D.Float(0.0f, 0.0f);
                    floatArr[1] = new Point2D.Float(1.0f, 0.0f);
                    floatArr[2] = new Point2D.Float(1.0f, 1.0f);
                    floatArr[3] = new Point2D.Float(0.0f, 1.0f);
                    Point2D.Float[] floatArr2 = new Point2D.Float[4];
                    affineTransform.transform(floatArr, 0, floatArr2, 0, 4);
                    float x = -3.4028235E38f;
                    float x2 = Float.MAX_VALUE;
                    float y = Float.MAX_VALUE;
                    int i7 = 0;
                    float y2 = -3.4028235E38f;
                    for (int i8 = 4; i7 < i8; i8 = 4) {
                        if (floatArr2[i7].getX() < x2) {
                            x2 = (float) floatArr2[i7].getX();
                        }
                        if (floatArr2[i7].getX() > x) {
                            x = (float) floatArr2[i7].getX();
                        }
                        if (floatArr2[i7].getY() < y) {
                            y = (float) floatArr2[i7].getY();
                        }
                        if (floatArr2[i7].getY() > y2) {
                            y2 = (float) floatArr2[i7].getY();
                        }
                        i7++;
                    }
                    PdfName pdfName = PdfName.BBOX;
                    float[] fArr2 = new float[4];
                    i3 = 0;
                    try {
                        fArr2[0] = x2;
                        fArr2[1] = y;
                        i2 = 2;
                        fArr2[2] = x;
                        fArr2[3] = y2;
                        image.setAccessibleAttribute(pdfName, new PdfArray(fArr2));
                    } catch (IOException e) {
                        e = e;
                        i = i3;
                        if (image != null) {
                            composedMessage = MessageLocalization.getComposedMessage("unknown", new Object[i]);
                        } else {
                            composedMessage = MessageLocalization.getComposedMessage("unknown", new Object[i]);
                        }
                        Object[] objArr = new Object[1];
                        objArr[i] = composedMessage;
                        throw new DocumentException(MessageLocalization.getComposedMessage("add.image.exception", objArr), e);
                    }
                } catch (IOException e2) {
                    e = e2;
                    i = 0;
                }
            } else {
                i2 = 2;
                i3 = 0;
            }
            try {
                if (this.writer == null) {
                    i6 = i2;
                    pdfContentByte = this;
                    pdfContentByte.content.append("q ");
                    if (affineTransform.isIdentity()) {
                        d7 = d;
                        d8 = d2;
                        d9 = d3;
                    } else {
                        d7 = d;
                        pdfContentByte.content.append(d7).append(TokenParser.f809SP);
                        d8 = d2;
                        pdfContentByte.content.append(d8).append(TokenParser.f809SP);
                        d9 = d3;
                        pdfContentByte.content.append(d9).append(TokenParser.f809SP);
                        pdfContentByte.content.append(d4).append(TokenParser.f809SP);
                        pdfContentByte.content.append(d5).append(TokenParser.f809SP);
                        pdfContentByte.content.append(d6).append(" cm");
                    }
                    if (z) {
                        pdfContentByte.content.append("\nBI\n");
                        pdfImage = new PdfImage(image, "", null);
                        if (image instanceof ImgJBIG2) {
                            PdfDictionary pdfDictionary = new PdfDictionary();
                            pdfDictionary.put(PdfName.JBIG2GLOBALS, pdfContentByte.writer.getReferenceJBIG2Globals(globalBytes));
                            pdfImage.put(PdfName.DECODEPARMS, pdfDictionary);
                        }
                        PdfWriter.checkPdfIsoConformance(pdfContentByte.writer, 17, pdfImage);
                        it = pdfImage.getKeys().iterator();
                        while (it.hasNext()) {
                            next = it.next();
                            PdfName pdfName2 = next;
                            pdfObject = pdfImage.get(next);
                            str = abrev.get(next);
                            if (str == null) {
                                pdfContentByte.content.append(str);
                                if (next.equals(PdfName.COLORSPACE)) {
                                    it2 = it;
                                    z3 = true;
                                } else {
                                    it2 = it;
                                    z3 = true;
                                }
                                if (z4) {
                                    PdfName colorspaceName = pdfContentByte.writer.getColorspaceName();
                                    getPageResources().addColor(colorspaceName, pdfContentByte.writer.addToBody(pdfObject).getIndirectReference());
                                    pdfObject = colorspaceName;
                                }
                                pdfObject.toPdf(null, pdfContentByte.content);
                                pdfContentByte.content.append('\n');
                                it = it2;
                            }
                        }
                        i3 = 0;
                        i4 = 2;
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        pdfImage.writeContent(byteArrayOutputStream);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        pdfContentByte.content.append(String.format("/L %s\n", Integer.valueOf(byteArray.length)));
                        pdfContentByte.content.append("ID\n");
                        pdfContentByte.content.append(byteArray);
                        pdfContentByte.content.append("\nEI\nQ").append_i(pdfContentByte.separator);
                    } else {
                        i4 = i6;
                        i3 = 0;
                        pageResources = getPageResources();
                        imageMask = image.getImageMask();
                        if (imageMask != null) {
                            PdfName pdfNameAddDirectImageSimple = pdfContentByte.writer.addDirectImageSimple(imageMask);
                            pageResources.addXObject(pdfNameAddDirectImageSimple, pdfContentByte.writer.getImageReference(pdfNameAddDirectImageSimple));
                        }
                        PdfName pdfNameAddDirectImageSimple2 = pdfContentByte.writer.addDirectImageSimple(image);
                        pdfContentByte.content.append(TokenParser.f809SP).append(pageResources.addXObject(pdfNameAddDirectImageSimple2, pdfContentByte.writer.getImageReference(pdfNameAddDirectImageSimple2)).getBytes()).append(" Do Q").append_i(pdfContentByte.separator);
                    }
                    if (image.hasBorders()) {
                        saveState();
                        double width = image.getWidth();
                        double d11 = d7 / width;
                        double d12 = d8 / width;
                        double height = image.getHeight();
                        i = i3;
                        concatCTM(d11, d12, d9 / height, d4 / height, d5, d6);
                        rectangle(image);
                        restoreState();
                    } else {
                        i = i3;
                    }
                    if (image.getLayer() != null) {
                        endLayer();
                    }
                    annotation = image.getAnnotation();
                    if (annotation == null) {
                        return;
                    }
                    length = unitRect.length;
                    dArr = new double[length];
                    i5 = i;
                    while (true) {
                        fArr = unitRect;
                        if (i5 >= fArr.length) {
                            break;
                            break;
                        }
                        int i9 = i5 + 1;
                        dArr[i5] = (((double) fArr[i5]) * d) + (((double) fArr[i9]) * d3) + d5;
                        dArr[i9] = (((double) fArr[i5]) * d2) + (((double) fArr[i9]) * d4) + d6;
                        i5 += 2;
                    }
                    d10 = dArr[i];
                    dMax = dArr[1];
                    dMax2 = d10;
                    dMin = dMax;
                    while (i4 < length) {
                        double dMin2 = Math.min(d10, dArr[i4]);
                        int i10 = i4 + 1;
                        dMin = Math.min(dMin, dArr[i10]);
                        dMax2 = Math.max(dMax2, dArr[i4]);
                        dMax = Math.max(dMax, dArr[i10]);
                        i4 += 2;
                        d10 = dMin2;
                    }
                    Annotation annotation2 = new Annotation(annotation);
                    float f = (float) d10;
                    float f2 = (float) dMin;
                    float f3 = (float) dMax2;
                    float f4 = (float) dMax;
                    annotation2.setDimensions(f, f2, f3, f4);
                    pdfAnnotationConvertAnnotation = PdfAnnotationsImp.convertAnnotation(pdfContentByte.writer, annotation2, new Rectangle(f, f2, f3, f4));
                    if (pdfAnnotationConvertAnnotation == null) {
                        return;
                    }
                    pdfContentByte.addAnnotation(pdfAnnotationConvertAnnotation);
                    return;
                }
                try {
                    if (image.isImgTemplate()) {
                        this.writer.addDirectImageSimple(image);
                        PdfTemplate templateData = image.getTemplateData();
                        if (image.getAccessibleAttributes() != null) {
                            for (PdfName pdfName3 : image.getAccessibleAttributes().keySet()) {
                                templateData.setAccessibleAttribute(pdfName3, image.getAccessibleAttribute(pdfName3));
                            }
                        }
                        double width2 = templateData.getWidth();
                        double d13 = d / width2;
                        double d14 = d2 / width2;
                        double height2 = templateData.getHeight();
                        double d15 = d3 / height2;
                        double d16 = d4 / height2;
                        int i11 = i2;
                        try {
                            addTemplate(templateData, d13, d14, d15, d16, d5, d6, z2);
                            pdfContentByte = this;
                            d7 = d;
                            d8 = d2;
                            d9 = d3;
                            i4 = i11;
                            i3 = 0;
                            if (image.hasBorders()) {
                                saveState();
                                double width3 = image.getWidth();
                                double d17 = d7 / width3;
                                double d18 = d8 / width3;
                                double height3 = image.getHeight();
                                i = i3;
                                try {
                                    concatCTM(d17, d18, d9 / height3, d4 / height3, d5, d6);
                                    rectangle(image);
                                    restoreState();
                                } catch (IOException e3) {
                                    e = e3;
                                }
                            } else {
                                i = i3;
                            }
                            if (image.getLayer() != null) {
                                endLayer();
                            }
                            annotation = image.getAnnotation();
                            if (annotation == null) {
                                return;
                            }
                            length = unitRect.length;
                            dArr = new double[length];
                            i5 = i;
                            while (true) {
                                fArr = unitRect;
                                if (i5 >= fArr.length) {
                                    break;
                                }
                                int i12 = i5 + 1;
                                dArr[i5] = (((double) fArr[i5]) * d) + (((double) fArr[i12]) * d3) + d5;
                                dArr[i12] = (((double) fArr[i5]) * d2) + (((double) fArr[i12]) * d4) + d6;
                                i5 += 2;
                            }
                            d10 = dArr[i];
                            dMax = dArr[1];
                            dMax2 = d10;
                            dMin = dMax;
                            while (i4 < length) {
                                double dMin3 = Math.min(d10, dArr[i4]);
                                int i13 = i4 + 1;
                                dMin = Math.min(dMin, dArr[i13]);
                                dMax2 = Math.max(dMax2, dArr[i4]);
                                dMax = Math.max(dMax, dArr[i13]);
                                i4 += 2;
                                d10 = dMin3;
                            }
                            Annotation annotation3 = new Annotation(annotation);
                            float f5 = (float) d10;
                            float f6 = (float) dMin;
                            float f7 = (float) dMax2;
                            float f8 = (float) dMax;
                            annotation3.setDimensions(f5, f6, f7, f8);
                            pdfAnnotationConvertAnnotation = PdfAnnotationsImp.convertAnnotation(pdfContentByte.writer, annotation3, new Rectangle(f5, f6, f7, f8));
                            if (pdfAnnotationConvertAnnotation == null) {
                                return;
                            }
                            pdfContentByte.addAnnotation(pdfAnnotationConvertAnnotation);
                            return;
                        } catch (IOException e4) {
                            e = e4;
                            i = 0;
                        }
                    } else {
                        i6 = i2;
                        pdfContentByte = this;
                        try {
                            pdfContentByte.content.append("q ");
                            if (affineTransform.isIdentity()) {
                                d7 = d;
                                pdfContentByte.content.append(d7).append(TokenParser.f809SP);
                                d8 = d2;
                                pdfContentByte.content.append(d8).append(TokenParser.f809SP);
                                d9 = d3;
                                pdfContentByte.content.append(d9).append(TokenParser.f809SP);
                                pdfContentByte.content.append(d4).append(TokenParser.f809SP);
                                pdfContentByte.content.append(d5).append(TokenParser.f809SP);
                                pdfContentByte.content.append(d6).append(" cm");
                            } else {
                                d7 = d;
                                d8 = d2;
                                d9 = d3;
                            }
                            if (z) {
                                try {
                                    pdfContentByte.content.append("\nBI\n");
                                    pdfImage = new PdfImage(image, "", null);
                                    if ((image instanceof ImgJBIG2) && (globalBytes = ((ImgJBIG2) image).getGlobalBytes()) != null) {
                                        PdfDictionary pdfDictionary2 = new PdfDictionary();
                                        pdfDictionary2.put(PdfName.JBIG2GLOBALS, pdfContentByte.writer.getReferenceJBIG2Globals(globalBytes));
                                        pdfImage.put(PdfName.DECODEPARMS, pdfDictionary2);
                                    }
                                    PdfWriter.checkPdfIsoConformance(pdfContentByte.writer, 17, pdfImage);
                                    it = pdfImage.getKeys().iterator();
                                    while (it.hasNext()) {
                                        next = it.next();
                                        PdfName pdfName4 = next;
                                        pdfObject = pdfImage.get(next);
                                        str = abrev.get(next);
                                        if (str == null) {
                                            pdfContentByte.content.append(str);
                                            if (next.equals(PdfName.COLORSPACE) || !pdfObject.isArray()) {
                                                it2 = it;
                                            } else {
                                                PdfArray pdfArray = (PdfArray) pdfObject;
                                                it2 = it;
                                                if (pdfArray.size() == 4 && PdfName.INDEXED.equals(pdfArray.getAsName(0))) {
                                                    z3 = true;
                                                    z4 = (pdfArray.getPdfObject(1).isName() && pdfArray.getPdfObject(2).isNumber() && pdfArray.getPdfObject(3).isString()) ? false : z3;
                                                } else {
                                                    z3 = true;
                                                }
                                                if (z4 && next.equals(PdfName.COLORSPACE) && !pdfObject.isName()) {
                                                    PdfName colorspaceName2 = pdfContentByte.writer.getColorspaceName();
                                                    getPageResources().addColor(colorspaceName2, pdfContentByte.writer.addToBody(pdfObject).getIndirectReference());
                                                    pdfObject = colorspaceName2;
                                                }
                                                pdfObject.toPdf(null, pdfContentByte.content);
                                                pdfContentByte.content.append('\n');
                                                it = it2;
                                            }
                                            z3 = true;
                                            if (z4) {
                                                PdfName colorspaceName3 = pdfContentByte.writer.getColorspaceName();
                                                getPageResources().addColor(colorspaceName3, pdfContentByte.writer.addToBody(pdfObject).getIndirectReference());
                                                pdfObject = colorspaceName3;
                                            }
                                            pdfObject.toPdf(null, pdfContentByte.content);
                                            pdfContentByte.content.append('\n');
                                            it = it2;
                                        }
                                    }
                                    i3 = 0;
                                    i4 = 2;
                                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                    pdfImage.writeContent(byteArrayOutputStream2);
                                    byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                                    pdfContentByte.content.append(String.format("/L %s\n", Integer.valueOf(byteArray2.length)));
                                    pdfContentByte.content.append("ID\n");
                                    pdfContentByte.content.append(byteArray2);
                                    pdfContentByte.content.append("\nEI\nQ").append_i(pdfContentByte.separator);
                                } catch (IOException e5) {
                                    e = e5;
                                    i = 0;
                                }
                            } else {
                                i4 = i6;
                                i3 = 0;
                                pageResources = getPageResources();
                                imageMask = image.getImageMask();
                                if (imageMask != null) {
                                    PdfName pdfNameAddDirectImageSimple3 = pdfContentByte.writer.addDirectImageSimple(imageMask);
                                    pageResources.addXObject(pdfNameAddDirectImageSimple3, pdfContentByte.writer.getImageReference(pdfNameAddDirectImageSimple3));
                                }
                                PdfName pdfNameAddDirectImageSimple4 = pdfContentByte.writer.addDirectImageSimple(image);
                                pdfContentByte.content.append(TokenParser.f809SP).append(pageResources.addXObject(pdfNameAddDirectImageSimple4, pdfContentByte.writer.getImageReference(pdfNameAddDirectImageSimple4)).getBytes()).append(" Do Q").append_i(pdfContentByte.separator);
                            }
                            if (image.hasBorders()) {
                                saveState();
                                double width4 = image.getWidth();
                                double d19 = d7 / width4;
                                double d110 = d8 / width4;
                                double height4 = image.getHeight();
                                i = i3;
                                concatCTM(d19, d110, d9 / height4, d4 / height4, d5, d6);
                                rectangle(image);
                                restoreState();
                            } else {
                                i = i3;
                            }
                            if (image.getLayer() != null) {
                                endLayer();
                            }
                            annotation = image.getAnnotation();
                            if (annotation == null) {
                                return;
                            }
                            length = unitRect.length;
                            dArr = new double[length];
                            i5 = i;
                            while (true) {
                                fArr = unitRect;
                                if (i5 >= fArr.length) {
                                    break;
                                    break;
                                }
                                int i14 = i5 + 1;
                                dArr[i5] = (((double) fArr[i5]) * d) + (((double) fArr[i14]) * d3) + d5;
                                dArr[i14] = (((double) fArr[i5]) * d2) + (((double) fArr[i14]) * d4) + d6;
                                i5 += 2;
                            }
                            d10 = dArr[i];
                            dMax = dArr[1];
                            dMax2 = d10;
                            dMin = dMax;
                            while (i4 < length) {
                                double dMin4 = Math.min(d10, dArr[i4]);
                                int i15 = i4 + 1;
                                dMin = Math.min(dMin, dArr[i15]);
                                dMax2 = Math.max(dMax2, dArr[i4]);
                                dMax = Math.max(dMax, dArr[i15]);
                                i4 += 2;
                                d10 = dMin4;
                            }
                            Annotation annotation4 = new Annotation(annotation);
                            float f9 = (float) d10;
                            float f10 = (float) dMin;
                            float f11 = (float) dMax2;
                            float f12 = (float) dMax;
                            annotation4.setDimensions(f9, f10, f11, f12);
                            pdfAnnotationConvertAnnotation = PdfAnnotationsImp.convertAnnotation(pdfContentByte.writer, annotation4, new Rectangle(f9, f10, f11, f12));
                            if (pdfAnnotationConvertAnnotation == null) {
                                return;
                            }
                            pdfContentByte.addAnnotation(pdfAnnotationConvertAnnotation);
                            return;
                        } catch (IOException e6) {
                            e = e6;
                        }
                    }
                } catch (IOException e7) {
                    e = e7;
                    i = i3;
                }
            } catch (IOException e8) {
                e = e8;
            }
        } catch (IOException e9) {
            e = e9;
        }
        if (image != null || image.getUrl() == null) {
            composedMessage = MessageLocalization.getComposedMessage("unknown", new Object[i]);
        } else {
            composedMessage = image.getUrl().getPath();
        }
        Object[] objArr2 = new Object[1];
        objArr2[i] = composedMessage;
        throw new DocumentException(MessageLocalization.getComposedMessage("add.image.exception", objArr2), e);
    }

    public void reset() {
        reset(true);
    }

    public void reset(boolean z) {
        this.content.reset();
        this.markedContentSize = 0;
        if (z) {
            sanityCheck();
        }
        this.state = new GraphicState();
        this.stateList = new ArrayList<>();
    }

    protected void beginText(boolean z) {
        if (this.inText) {
            if (!isTagged()) {
                throw new IllegalPdfSyntaxException(MessageLocalization.getComposedMessage("unbalanced.begin.end.text.operators", new Object[0]));
            }
            return;
        }
        this.inText = true;
        this.content.append("BT").append_i(this.separator);
        if (z) {
            float f = this.state.xTLM;
            float f2 = this.state.f277tx;
            setTextMatrix(this.state.aTLM, this.state.bTLM, this.state.cTLM, this.state.dTLM, this.state.f277tx, this.state.yTLM);
            this.state.xTLM = f;
            this.state.f277tx = f2;
            return;
        }
        this.state.xTLM = 0.0f;
        this.state.yTLM = 0.0f;
        this.state.f277tx = 0.0f;
    }

    public void beginText() {
        beginText(false);
    }

    public void endText() {
        if (!this.inText) {
            if (!isTagged()) {
                throw new IllegalPdfSyntaxException(MessageLocalization.getComposedMessage("unbalanced.begin.end.text.operators", new Object[0]));
            }
        } else {
            this.inText = false;
            this.content.append("ET").append_i(this.separator);
        }
    }

    public void saveState() {
        PdfWriter.checkPdfIsoConformance(this.writer, 12, "q");
        if (this.inText && isTagged()) {
            endText();
        }
        this.content.append("q").append_i(this.separator);
        this.stateList.add(new GraphicState(this.state));
    }

    public void restoreState() {
        PdfWriter.checkPdfIsoConformance(this.writer, 12, "Q");
        if (this.inText && isTagged()) {
            endText();
        }
        this.content.append("Q").append_i(this.separator);
        int size = this.stateList.size() - 1;
        if (size < 0) {
            throw new IllegalPdfSyntaxException(MessageLocalization.getComposedMessage("unbalanced.save.restore.state.operators", new Object[0]));
        }
        this.state.restore(this.stateList.get(size));
        this.stateList.remove(size);
    }

    public void setCharacterSpacing(float f) {
        if (!this.inText && isTagged()) {
            beginText(true);
        }
        this.state.charSpace = f;
        this.content.append(f).append(" Tc").append_i(this.separator);
    }

    public void setWordSpacing(float f) {
        if (!this.inText && isTagged()) {
            beginText(true);
        }
        this.state.wordSpace = f;
        this.content.append(f).append(" Tw").append_i(this.separator);
    }

    public void setHorizontalScaling(float f) {
        if (!this.inText && isTagged()) {
            beginText(true);
        }
        this.state.scale = f;
        this.content.append(f).append(" Tz").append_i(this.separator);
    }

    public void setLeading(float f) {
        if (!this.inText && isTagged()) {
            beginText(true);
        }
        this.state.leading = f;
        this.content.append(f).append(" TL").append_i(this.separator);
    }

    public void setFontAndSize(BaseFont baseFont, float f) {
        if (!this.inText && isTagged()) {
            beginText(true);
        }
        checkWriter();
        if (f < 1.0E-4f && f > -1.0E-4f) {
            throw new IllegalArgumentException(MessageLocalization.getComposedMessage("font.size.too.small.1", String.valueOf(f)));
        }
        this.state.size = f;
        this.state.fontDetails = this.writer.addSimple(baseFont);
        this.content.append(getPageResources().addFont(this.state.fontDetails.getFontName(), this.state.fontDetails.getIndirectReference()).getBytes()).append(TokenParser.f809SP).append(f).append(" Tf").append_i(this.separator);
    }

    public void setTextRenderingMode(int i) {
        if (!this.inText && isTagged()) {
            beginText(true);
        }
        this.state.textRenderMode = i;
        this.content.append(i).append(" Tr").append_i(this.separator);
    }

    public void setTextRise(float f) {
        setTextRise(f);
    }

    public void setTextRise(double d) {
        if (!this.inText && isTagged()) {
            beginText(true);
        }
        this.content.append(d).append(" Ts").append_i(this.separator);
    }

    private void showText2(String str) {
        if (this.state.fontDetails == null) {
            throw new NullPointerException(MessageLocalization.getComposedMessage("font.and.size.must.be.set.before.writing.any.text", new Object[0]));
        }
        StringUtils.escapeString(this.state.fontDetails.convertToBytes(str), this.content);
    }

    public void showText(String str) {
        checkState();
        if (!this.inText && isTagged()) {
            beginText(true);
        }
        showText2(str);
        updateTx(str, 0.0f);
        this.content.append("Tj").append_i(this.separator);
    }

    public void showTextGid(String str) {
        checkState();
        if (!this.inText && isTagged()) {
            beginText(true);
        }
        if (this.state.fontDetails == null) {
            throw new NullPointerException(MessageLocalization.getComposedMessage("font.and.size.must.be.set.before.writing.any.text", new Object[0]));
        }
        Object[] objArrConvertToBytesGid = this.state.fontDetails.convertToBytesGid(str);
        StringUtils.escapeString((byte[]) objArrConvertToBytesGid[0], this.content);
        this.state.f277tx += ((Integer) objArrConvertToBytesGid[2]).intValue() * 0.001f * this.state.size;
        this.content.append("Tj").append_i(this.separator);
    }

    public static PdfTextArray getKernArray(String str, BaseFont baseFont) {
        PdfTextArray pdfTextArray = new PdfTextArray();
        StringBuffer stringBuffer = new StringBuffer();
        int length = str.length() - 1;
        char[] charArray = str.toCharArray();
        if (length >= 0) {
            stringBuffer.append(charArray, 0, 1);
        }
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            char c = charArray[i2];
            int kerning = baseFont.getKerning(charArray[i], c);
            if (kerning == 0) {
                stringBuffer.append(c);
            } else {
                pdfTextArray.add(stringBuffer.toString());
                stringBuffer.setLength(0);
                stringBuffer.append(charArray, i2, 1);
                pdfTextArray.add(-kerning);
            }
            i = i2;
        }
        pdfTextArray.add(stringBuffer.toString());
        return pdfTextArray;
    }

    public void showTextKerned(String str) {
        if (this.state.fontDetails == null) {
            throw new NullPointerException(MessageLocalization.getComposedMessage("font.and.size.must.be.set.before.writing.any.text", new Object[0]));
        }
        BaseFont baseFont = this.state.fontDetails.getBaseFont();
        if (baseFont.hasKernPairs()) {
            showText(getKernArray(str, baseFont));
        } else {
            showText(str);
        }
    }

    public void newlineShowText(String str) {
        checkState();
        if (!this.inText && isTagged()) {
            beginText(true);
        }
        this.state.yTLM -= this.state.leading;
        showText2(str);
        this.content.append("'").append_i(this.separator);
        GraphicState graphicState = this.state;
        graphicState.f277tx = graphicState.xTLM;
        updateTx(str, 0.0f);
    }

    public void newlineShowText(float f, float f2, String str) {
        checkState();
        if (!this.inText && isTagged()) {
            beginText(true);
        }
        this.state.yTLM -= this.state.leading;
        this.content.append(f).append(TokenParser.f809SP).append(f2);
        showText2(str);
        this.content.append("\"").append_i(this.separator);
        this.state.charSpace = f2;
        this.state.wordSpace = f;
        GraphicState graphicState = this.state;
        graphicState.f277tx = graphicState.xTLM;
        updateTx(str, 0.0f);
    }

    public void setTextMatrix(float f, float f2, float f3, float f4, float f5, float f6) {
        if (!this.inText && isTagged()) {
            beginText(true);
        }
        this.state.xTLM = f5;
        this.state.yTLM = f6;
        this.state.aTLM = f;
        this.state.bTLM = f2;
        this.state.cTLM = f3;
        this.state.dTLM = f4;
        GraphicState graphicState = this.state;
        graphicState.f277tx = graphicState.xTLM;
        this.content.append(f).append(TokenParser.f809SP).append(f2).append_i(32).append(f3).append_i(32).append(f4).append_i(32).append(f5).append_i(32).append(f6).append(" Tm").append_i(this.separator);
    }

    public void setTextMatrix(AffineTransform affineTransform) {
        double[] dArr = new double[6];
        affineTransform.getMatrix(dArr);
        setTextMatrix((float) dArr[0], (float) dArr[1], (float) dArr[2], (float) dArr[3], (float) dArr[4], (float) dArr[5]);
    }

    public void setTextMatrix(float f, float f2) {
        setTextMatrix(1.0f, 0.0f, 0.0f, 1.0f, f, f2);
    }

    public void moveText(float f, float f2) {
        if (!this.inText && isTagged()) {
            beginText(true);
        }
        this.state.xTLM += f;
        this.state.yTLM += f2;
        if (isTagged() && this.state.xTLM != this.state.f277tx) {
            setTextMatrix(this.state.aTLM, this.state.bTLM, this.state.cTLM, this.state.dTLM, this.state.xTLM, this.state.yTLM);
        } else {
            this.content.append(f).append(TokenParser.f809SP).append(f2).append(" Td").append_i(this.separator);
        }
    }

    public void moveTextWithLeading(float f, float f2) {
        if (!this.inText && isTagged()) {
            beginText(true);
        }
        this.state.xTLM += f;
        this.state.yTLM += f2;
        this.state.leading = -f2;
        if (isTagged() && this.state.xTLM != this.state.f277tx) {
            setTextMatrix(this.state.aTLM, this.state.bTLM, this.state.cTLM, this.state.dTLM, this.state.xTLM, this.state.yTLM);
        } else {
            this.content.append(f).append(TokenParser.f809SP).append(f2).append(" TD").append_i(this.separator);
        }
    }

    public void newlineText() {
        if (!this.inText && isTagged()) {
            beginText(true);
        }
        if (isTagged() && this.state.xTLM != this.state.f277tx) {
            setTextMatrix(this.state.aTLM, this.state.bTLM, this.state.cTLM, this.state.dTLM, this.state.xTLM, this.state.yTLM);
        }
        this.state.yTLM -= this.state.leading;
        this.content.append("T*").append_i(this.separator);
    }

    int size() {
        return size(true);
    }

    int size(boolean z) {
        if (z) {
            return this.content.size();
        }
        return this.content.size() - this.markedContentSize;
    }

    public void addOutline(PdfOutline pdfOutline, String str) {
        checkWriter();
        this.pdf.addOutline(pdfOutline, str);
    }

    public PdfOutline getRootOutline() {
        checkWriter();
        return this.pdf.getRootOutline();
    }

    public float getEffectiveStringWidth(String str, boolean z) {
        float widthPoint;
        BaseFont baseFont = this.state.fontDetails.getBaseFont();
        if (z) {
            widthPoint = baseFont.getWidthPointKerned(str, this.state.size);
        } else {
            widthPoint = baseFont.getWidthPoint(str, this.state.size);
        }
        if (this.state.charSpace != 0.0f && str.length() > 1) {
            widthPoint += this.state.charSpace * (str.length() - 1);
        }
        if (this.state.wordSpace != 0.0f && !baseFont.isVertical()) {
            for (int i = 0; i < str.length() - 1; i++) {
                if (str.charAt(i) == ' ') {
                    widthPoint += this.state.wordSpace;
                }
            }
        }
        return ((double) this.state.scale) != 100.0d ? (widthPoint * this.state.scale) / 100.0f : widthPoint;
    }

    private float getEffectiveStringWidth(String str, boolean z, float f) {
        float widthPoint;
        BaseFont baseFont = this.state.fontDetails.getBaseFont();
        if (z) {
            widthPoint = baseFont.getWidthPointKerned(str, this.state.size);
        } else {
            widthPoint = baseFont.getWidthPoint(str, this.state.size);
        }
        if (this.state.charSpace != 0.0f && str.length() > 0) {
            widthPoint += this.state.charSpace * str.length();
        }
        if (this.state.wordSpace != 0.0f && !baseFont.isVertical()) {
            for (int i = 0; i < str.length(); i++) {
                if (str.charAt(i) == ' ') {
                    widthPoint += this.state.wordSpace;
                }
            }
        }
        float f2 = widthPoint - ((f / 1000.0f) * this.state.size);
        return ((double) this.state.scale) != 100.0d ? (f2 * this.state.scale) / 100.0f : f2;
    }

    public void showTextAligned(int i, String str, float f, float f2, float f3) {
        showTextAligned(i, str, f, f2, f3, false);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    /* JADX WARN: Code duplicated, block: B:15:0x0034  */
    /* JADX WARN: Code duplicated, block: B:25:0x0073  */
    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    private void showTextAligned(int i, String str, float f, float f2, float f3, boolean z) {
        float effectiveStringWidth;
        float f4;
        float f5;
        float effectiveStringWidth2;
        float f6;
        if (this.state.fontDetails == null) {
            throw new NullPointerException(MessageLocalization.getComposedMessage("font.and.size.must.be.set.before.writing.any.text", new Object[0]));
        }
        if (f3 == 0.0f) {
            if (i == 1) {
                effectiveStringWidth2 = getEffectiveStringWidth(str, z) / 2.0f;
            } else {
                if (i != 2) {
                    f6 = f;
                } else {
                    effectiveStringWidth2 = getEffectiveStringWidth(str, z);
                }
                setTextMatrix(f6, f2);
                if (z) {
                    showTextKerned(str);
                    return;
                } else {
                    showText(str);
                    return;
                }
            }
            f6 = f - effectiveStringWidth2;
            setTextMatrix(f6, f2);
            if (z) {
                showTextKerned(str);
                return;
            } else {
                showText(str);
                return;
            }
        }
        double d = (((double) f3) * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(d);
        float fSin = (float) Math.sin(d);
        if (i == 1) {
            effectiveStringWidth = getEffectiveStringWidth(str, z) / 2.0f;
        } else {
            if (i != 2) {
                f5 = f;
                f4 = f2;
            } else {
                effectiveStringWidth = getEffectiveStringWidth(str, z);
            }
            setTextMatrix(fCos, fSin, -fSin, fCos, f5, f4);
            if (z) {
                showTextKerned(str);
            } else {
                showText(str);
            }
            setTextMatrix(0.0f, 0.0f);
        }
        f4 = f2 - (effectiveStringWidth * fSin);
        f5 = f - (effectiveStringWidth * fCos);
        setTextMatrix(fCos, fSin, -fSin, fCos, f5, f4);
        if (z) {
            showTextKerned(str);
        } else {
            showText(str);
        }
        setTextMatrix(0.0f, 0.0f);
    }

    public void showTextAlignedKerned(int i, String str, float f, float f2, float f3) {
        showTextAligned(i, str, f, f2, f3, true);
    }

    public void concatCTM(float f, float f2, float f3, float f4, float f5, float f6) {
        concatCTM(f, f2, f3, f4, f5, f6);
    }

    public void concatCTM(double d, double d2, double d3, double d4, double d5, double d6) {
        if (this.inText && isTagged()) {
            endText();
        }
        this.state.CTM.concatenate(new AffineTransform(d, d2, d3, d4, d5, d6));
        this.content.append(d).append(TokenParser.f809SP).append(d2).append(TokenParser.f809SP).append(d3).append(TokenParser.f809SP);
        this.content.append(d4).append(TokenParser.f809SP).append(d5).append(TokenParser.f809SP).append(d6).append(" cm").append_i(this.separator);
    }

    public void concatCTM(AffineTransform affineTransform) {
        double[] dArr = new double[6];
        affineTransform.getMatrix(dArr);
        concatCTM(dArr[0], dArr[1], dArr[2], dArr[3], dArr[4], dArr[5]);
    }

    public static ArrayList<double[]> bezierArc(float f, float f2, float f3, float f4, float f5, float f6) {
        return bezierArc(f, f2, f3, f4, f5, f6);
    }

    public static ArrayList<double[]> bezierArc(double d, double d2, double d3, double d4, double d5, double d6) {
        double d7;
        double d8;
        double d9;
        double d10;
        int iCeil;
        double d11;
        double d12;
        if (d > d3) {
            d8 = d;
            d7 = d3;
        } else {
            d7 = d;
            d8 = d3;
        }
        if (d4 > d2) {
            d10 = d2;
            d9 = d4;
        } else {
            d9 = d2;
            d10 = d4;
        }
        if (Math.abs(d6) <= 90.0d) {
            d11 = d6;
            iCeil = 1;
        } else {
            iCeil = (int) Math.ceil(Math.abs(d6) / 90.0d);
            d11 = d6 / ((double) iCeil);
        }
        double d13 = (d7 + d8) / 2.0d;
        double d14 = (d9 + d10) / 2.0d;
        double d15 = (d8 - d7) / 2.0d;
        double d16 = (d10 - d9) / 2.0d;
        double d17 = (d11 * 3.141592653589793d) / 360.0d;
        double dAbs = Math.abs(((1.0d - Math.cos(d17)) * 1.3333333333333333d) / Math.sin(d17));
        ArrayList<double[]> arrayList = new ArrayList<>();
        int i = 0;
        while (i < iCeil) {
            double d18 = ((d5 + (((double) i) * d11)) * 3.141592653589793d) / 180.0d;
            i++;
            double d19 = dAbs;
            double d20 = ((d5 + (((double) i) * d11)) * 3.141592653589793d) / 180.0d;
            double dCos = Math.cos(d18);
            double dCos2 = Math.cos(d20);
            double dSin = Math.sin(d18);
            double dSin2 = Math.sin(d20);
            if (d11 > 0.0d) {
                d12 = d19;
                arrayList.add(new double[]{d13 + (d15 * dCos), d14 - (d16 * dSin), d13 + ((dCos - (d12 * dSin)) * d15), d14 - ((dSin + (dCos * d12)) * d16), ((dCos2 + (d12 * dSin2)) * d15) + d13, d14 - ((dSin2 - (d12 * dCos2)) * d16), d13 + (dCos2 * d15), d14 - (dSin2 * d16)});
            } else {
                d12 = d19;
                arrayList.add(new double[]{d13 + (d15 * dCos), d14 - (d16 * dSin), d13 + ((dCos + (d12 * dSin)) * d15), d14 - ((dSin - (dCos * d12)) * d16), ((dCos2 - (d12 * dSin2)) * d15) + d13, d14 - (((d12 * dCos2) + dSin2) * d16), d13 + (dCos2 * d15), d14 - (dSin2 * d16)});
            }
            dAbs = d12;
        }
        return arrayList;
    }

    public void arc(float f, float f2, float f3, float f4, float f5, float f6) {
        arc(f, f2, f3, f4, f5, f6);
    }

    public void arc(double d, double d2, double d3, double d4, double d5, double d6) {
        ArrayList<double[]> arrayListBezierArc = bezierArc(d, d2, d3, d4, d5, d6);
        if (arrayListBezierArc.isEmpty()) {
            return;
        }
        double[] dArr = arrayListBezierArc.get(0);
        moveTo(dArr[0], dArr[1]);
        for (int i = 0; i < arrayListBezierArc.size(); i++) {
            double[] dArr2 = arrayListBezierArc.get(i);
            curveTo(dArr2[2], dArr2[3], dArr2[4], dArr2[5], dArr2[6], dArr2[7]);
        }
    }

    public void ellipse(float f, float f2, float f3, float f4) {
        ellipse(f, f2, f3, f4);
    }

    public void ellipse(double d, double d2, double d3, double d4) {
        arc(d, d2, d3, d4, 0.0d, 360.0d);
    }

    public PdfPatternPainter createPattern(float f, float f2, float f3, float f4) {
        checkWriter();
        if (f3 == 0.0f || f4 == 0.0f) {
            throw new RuntimeException(MessageLocalization.getComposedMessage("xstep.or.ystep.can.not.be.zero", new Object[0]));
        }
        PdfPatternPainter pdfPatternPainter = new PdfPatternPainter(this.writer);
        pdfPatternPainter.setWidth(f);
        pdfPatternPainter.setHeight(f2);
        pdfPatternPainter.setXStep(f3);
        pdfPatternPainter.setYStep(f4);
        this.writer.addSimplePattern(pdfPatternPainter);
        return pdfPatternPainter;
    }

    public PdfPatternPainter createPattern(float f, float f2) {
        return createPattern(f, f2, f, f2);
    }

    public PdfPatternPainter createPattern(float f, float f2, float f3, float f4, BaseColor baseColor) {
        checkWriter();
        if (f3 == 0.0f || f4 == 0.0f) {
            throw new RuntimeException(MessageLocalization.getComposedMessage("xstep.or.ystep.can.not.be.zero", new Object[0]));
        }
        PdfPatternPainter pdfPatternPainter = new PdfPatternPainter(this.writer, baseColor);
        pdfPatternPainter.setWidth(f);
        pdfPatternPainter.setHeight(f2);
        pdfPatternPainter.setXStep(f3);
        pdfPatternPainter.setYStep(f4);
        this.writer.addSimplePattern(pdfPatternPainter);
        return pdfPatternPainter;
    }

    public PdfPatternPainter createPattern(float f, float f2, BaseColor baseColor) {
        return createPattern(f, f2, f, f2, baseColor);
    }

    public PdfTemplate createTemplate(float f, float f2) {
        return createTemplate(f, f2, null);
    }

    PdfTemplate createTemplate(float f, float f2, PdfName pdfName) {
        checkWriter();
        PdfTemplate pdfTemplate = new PdfTemplate(this.writer);
        pdfTemplate.setWidth(f);
        pdfTemplate.setHeight(f2);
        this.writer.addDirectTemplateSimple(pdfTemplate, pdfName);
        return pdfTemplate;
    }

    public PdfAppearance createAppearance(float f, float f2) {
        return createAppearance(f, f2, null);
    }

    PdfAppearance createAppearance(float f, float f2, PdfName pdfName) {
        checkWriter();
        PdfAppearance pdfAppearance = new PdfAppearance(this.writer);
        pdfAppearance.setWidth(f);
        pdfAppearance.setHeight(f2);
        this.writer.addDirectTemplateSimple(pdfAppearance, pdfName);
        return pdfAppearance;
    }

    public void addPSXObject(PdfPSXObject pdfPSXObject) {
        if (this.inText && isTagged()) {
            endText();
        }
        checkWriter();
        this.content.append(getPageResources().addXObject(this.writer.addDirectTemplateSimple(pdfPSXObject, null), pdfPSXObject.getIndirectReference()).getBytes()).append(" Do").append_i(this.separator);
    }

    public void addTemplate(PdfTemplate pdfTemplate, float f, float f2, float f3, float f4, float f5, float f6) {
        addTemplate(pdfTemplate, f, f2, f3, f4, f5, f6, false);
    }

    public void addTemplate(PdfTemplate pdfTemplate, double d, double d2, double d3, double d4, double d5, double d6) {
        addTemplate(pdfTemplate, d, d2, d3, d4, d5, d6, false);
    }

    public void addTemplate(PdfTemplate pdfTemplate, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        addTemplate(pdfTemplate, f, f2, f3, f4, f5, f6, z);
    }

    public void addTemplate(PdfTemplate pdfTemplate, double d, double d2, double d3, double d4, double d5, double d6, boolean z) {
        checkWriter();
        checkNoPattern(pdfTemplate);
        PdfWriter.checkPdfIsoConformance(this.writer, 20, pdfTemplate);
        PdfName pdfNameAddXObject = getPageResources().addXObject(this.writer.addDirectTemplateSimple(pdfTemplate, null), pdfTemplate.getIndirectReference());
        if (isTagged()) {
            if (this.inText) {
                endText();
            }
            if (pdfTemplate.isContentTagged() || (pdfTemplate.getPageReference() != null && z)) {
                throw new RuntimeException(MessageLocalization.getComposedMessage("template.with.tagged.could.not.be.used.more.than.once", new Object[0]));
            }
            pdfTemplate.setPageReference(this.writer.getCurrentPage());
            if (z) {
                pdfTemplate.setContentTagged(true);
                ArrayList<IAccessibleElement> mcElements = getMcElements();
                if (mcElements != null && mcElements.size() > 0) {
                    pdfTemplate.getMcElements().add(mcElements.get(mcElements.size() - 1));
                }
            } else {
                openMCBlock(pdfTemplate);
            }
        }
        this.content.append("q ");
        this.content.append(d).append(TokenParser.f809SP);
        this.content.append(d2).append(TokenParser.f809SP);
        this.content.append(d3).append(TokenParser.f809SP);
        this.content.append(d4).append(TokenParser.f809SP);
        this.content.append(d5).append(TokenParser.f809SP);
        this.content.append(d6).append(" cm ");
        this.content.append(pdfNameAddXObject.getBytes()).append(" Do Q").append_i(this.separator);
        if (!isTagged() || z) {
            return;
        }
        closeMCBlock(pdfTemplate);
        pdfTemplate.setId(null);
    }

    public PdfName addFormXObj(PdfStream pdfStream, PdfName pdfName, float f, float f2, float f3, float f4, float f5, float f6) throws IOException {
        return addFormXObj(pdfStream, pdfName, f, f2, f3, f4, f5, f6);
    }

    public PdfName addFormXObj(PdfStream pdfStream, PdfName pdfName, double d, double d2, double d3, double d4, double d5, double d6) throws IOException {
        PdfArtifact pdfArtifact;
        checkWriter();
        PdfWriter.checkPdfIsoConformance(this.writer, 9, pdfStream);
        PdfName pdfNameAddXObject = getPageResources().addXObject(pdfName, this.writer.addToBody(pdfStream).getIndirectReference());
        if (isTagged()) {
            if (this.inText) {
                endText();
            }
            pdfArtifact = new PdfArtifact();
            openMCBlock(pdfArtifact);
        } else {
            pdfArtifact = null;
        }
        this.content.append("q ");
        this.content.append(d).append(TokenParser.f809SP);
        this.content.append(d2).append(TokenParser.f809SP);
        this.content.append(d3).append(TokenParser.f809SP);
        this.content.append(d4).append(TokenParser.f809SP);
        this.content.append(d5).append(TokenParser.f809SP);
        this.content.append(d6).append(" cm ");
        this.content.append(pdfNameAddXObject.getBytes()).append(" Do Q").append_i(this.separator);
        if (isTagged()) {
            closeMCBlock(pdfArtifact);
        }
        return pdfNameAddXObject;
    }

    public void addTemplate(PdfTemplate pdfTemplate, AffineTransform affineTransform) {
        addTemplate(pdfTemplate, affineTransform, false);
    }

    public void addTemplate(PdfTemplate pdfTemplate, AffineTransform affineTransform, boolean z) {
        double[] dArr = new double[6];
        affineTransform.getMatrix(dArr);
        addTemplate(pdfTemplate, dArr[0], dArr[1], dArr[2], dArr[3], dArr[4], dArr[5], z);
    }

    void addTemplateReference(PdfIndirectReference pdfIndirectReference, PdfName pdfName, float f, float f2, float f3, float f4, float f5, float f6) {
        addTemplateReference(pdfIndirectReference, pdfName, f, f2, f3, f4, f5, f6);
    }

    void addTemplateReference(PdfIndirectReference pdfIndirectReference, PdfName pdfName, double d, double d2, double d3, double d4, double d5, double d6) {
        if (this.inText && isTagged()) {
            endText();
        }
        checkWriter();
        PdfName pdfNameAddXObject = getPageResources().addXObject(pdfName, pdfIndirectReference);
        this.content.append("q ");
        this.content.append(d).append(TokenParser.f809SP);
        this.content.append(d2).append(TokenParser.f809SP);
        this.content.append(d3).append(TokenParser.f809SP);
        this.content.append(d4).append(TokenParser.f809SP);
        this.content.append(d5).append(TokenParser.f809SP);
        this.content.append(d6).append(" cm ");
        this.content.append(pdfNameAddXObject.getBytes()).append(" Do Q").append_i(this.separator);
    }

    public void addTemplate(PdfTemplate pdfTemplate, float f, float f2) {
        addTemplate(pdfTemplate, 1.0f, 0.0f, 0.0f, 1.0f, f, f2);
    }

    public void addTemplate(PdfTemplate pdfTemplate, double d, double d2) {
        addTemplate(pdfTemplate, 1.0d, 0.0d, 0.0d, 1.0d, d, d2);
    }

    public void addTemplate(PdfTemplate pdfTemplate, float f, float f2, boolean z) {
        addTemplate(pdfTemplate, 1.0f, 0.0f, 0.0f, 1.0f, f, f2, z);
    }

    public void addTemplate(PdfTemplate pdfTemplate, double d, double d2, boolean z) {
        addTemplate(pdfTemplate, 1.0d, 0.0d, 0.0d, 1.0d, d, d2, z);
    }

    public void setCMYKColorFill(int i, int i2, int i3, int i4) {
        saveColor(new CMYKColor(i, i2, i3, i4), true);
        this.content.append((i & 255) / 255.0f);
        this.content.append(TokenParser.f809SP);
        this.content.append((i2 & 255) / 255.0f);
        this.content.append(TokenParser.f809SP);
        this.content.append((i3 & 255) / 255.0f);
        this.content.append(TokenParser.f809SP);
        this.content.append((i4 & 255) / 255.0f);
        this.content.append(" k").append_i(this.separator);
    }

    public void setCMYKColorStroke(int i, int i2, int i3, int i4) {
        saveColor(new CMYKColor(i, i2, i3, i4), false);
        this.content.append((i & 255) / 255.0f);
        this.content.append(TokenParser.f809SP);
        this.content.append((i2 & 255) / 255.0f);
        this.content.append(TokenParser.f809SP);
        this.content.append((i3 & 255) / 255.0f);
        this.content.append(TokenParser.f809SP);
        this.content.append((i4 & 255) / 255.0f);
        this.content.append(" K").append_i(this.separator);
    }

    public void setRGBColorFill(int i, int i2, int i3) {
        saveColor(new BaseColor(i, i2, i3), true);
        HelperRGB((i & 255) / 255.0f, (i2 & 255) / 255.0f, (i3 & 255) / 255.0f);
        this.content.append(" rg").append_i(this.separator);
    }

    public void setRGBColorStroke(int i, int i2, int i3) {
        saveColor(new BaseColor(i, i2, i3), false);
        HelperRGB((i & 255) / 255.0f, (i2 & 255) / 255.0f, (i3 & 255) / 255.0f);
        this.content.append(" RG").append_i(this.separator);
    }

    public void setColorStroke(BaseColor baseColor) {
        switch (ExtendedColor.getType(baseColor)) {
            case 1:
                setGrayStroke(((GrayColor) baseColor).getGray());
                break;
            case 2:
                CMYKColor cMYKColor = (CMYKColor) baseColor;
                setCMYKColorStrokeF(cMYKColor.getCyan(), cMYKColor.getMagenta(), cMYKColor.getYellow(), cMYKColor.getBlack());
                break;
            case 3:
                SpotColor spotColor = (SpotColor) baseColor;
                setColorStroke(spotColor.getPdfSpotColor(), spotColor.getTint());
                break;
            case 4:
                setPatternStroke(((PatternColor) baseColor).getPainter());
                break;
            case 5:
                setShadingStroke(((ShadingColor) baseColor).getPdfShadingPattern());
                break;
            case 6:
                DeviceNColor deviceNColor = (DeviceNColor) baseColor;
                setColorStroke(deviceNColor.getPdfDeviceNColor(), deviceNColor.getTints());
                break;
            case 7:
                LabColor labColor = (LabColor) baseColor;
                setColorStroke(labColor.getLabColorSpace(), labColor.getL(), labColor.getA(), labColor.getB());
                break;
            default:
                setRGBColorStroke(baseColor.getRed(), baseColor.getGreen(), baseColor.getBlue());
                break;
        }
        int alpha = baseColor.getAlpha();
        if (alpha < 255) {
            PdfGState pdfGState = new PdfGState();
            pdfGState.setStrokeOpacity(alpha / 255.0f);
            setGState(pdfGState);
        }
    }

    public void setColorFill(BaseColor baseColor) {
        switch (ExtendedColor.getType(baseColor)) {
            case 1:
                setGrayFill(((GrayColor) baseColor).getGray());
                break;
            case 2:
                CMYKColor cMYKColor = (CMYKColor) baseColor;
                setCMYKColorFillF(cMYKColor.getCyan(), cMYKColor.getMagenta(), cMYKColor.getYellow(), cMYKColor.getBlack());
                break;
            case 3:
                SpotColor spotColor = (SpotColor) baseColor;
                setColorFill(spotColor.getPdfSpotColor(), spotColor.getTint());
                break;
            case 4:
                setPatternFill(((PatternColor) baseColor).getPainter());
                break;
            case 5:
                setShadingFill(((ShadingColor) baseColor).getPdfShadingPattern());
                break;
            case 6:
                DeviceNColor deviceNColor = (DeviceNColor) baseColor;
                setColorFill(deviceNColor.getPdfDeviceNColor(), deviceNColor.getTints());
                break;
            case 7:
                LabColor labColor = (LabColor) baseColor;
                setColorFill(labColor.getLabColorSpace(), labColor.getL(), labColor.getA(), labColor.getB());
                break;
            default:
                setRGBColorFill(baseColor.getRed(), baseColor.getGreen(), baseColor.getBlue());
                break;
        }
        int alpha = baseColor.getAlpha();
        if (alpha < 255) {
            PdfGState pdfGState = new PdfGState();
            pdfGState.setFillOpacity(alpha / 255.0f);
            setGState(pdfGState);
        }
    }

    public void setColorFill(PdfSpotColor pdfSpotColor, float f) {
        checkWriter();
        this.state.colorDetails = this.writer.addSimple(pdfSpotColor);
        PdfName pdfNameAddColor = getPageResources().addColor(this.state.colorDetails.getColorSpaceName(), this.state.colorDetails.getIndirectReference());
        saveColor(new SpotColor(pdfSpotColor, f), true);
        this.content.append(pdfNameAddColor.getBytes()).append(" cs ").append(f).append(" scn").append_i(this.separator);
    }

    public void setColorFill(PdfDeviceNColor pdfDeviceNColor, float[] fArr) {
        checkWriter();
        this.state.colorDetails = this.writer.addSimple(pdfDeviceNColor);
        PdfName pdfNameAddColor = getPageResources().addColor(this.state.colorDetails.getColorSpaceName(), this.state.colorDetails.getIndirectReference());
        saveColor(new DeviceNColor(pdfDeviceNColor, fArr), true);
        this.content.append(pdfNameAddColor.getBytes()).append(" cs ");
        for (float f : fArr) {
            this.content.append(f + " ");
        }
        this.content.append("scn").append_i(this.separator);
    }

    public void setColorFill(PdfLabColor pdfLabColor, float f, float f2, float f3) {
        checkWriter();
        this.state.colorDetails = this.writer.addSimple(pdfLabColor);
        PdfName pdfNameAddColor = getPageResources().addColor(this.state.colorDetails.getColorSpaceName(), this.state.colorDetails.getIndirectReference());
        saveColor(new LabColor(pdfLabColor, f, f2, f3), true);
        this.content.append(pdfNameAddColor.getBytes()).append(" cs ");
        this.content.append(f + " " + f2 + " " + f3 + " ");
        this.content.append("scn").append_i(this.separator);
    }

    public void setColorStroke(PdfSpotColor pdfSpotColor, float f) {
        checkWriter();
        this.state.colorDetails = this.writer.addSimple(pdfSpotColor);
        PdfName pdfNameAddColor = getPageResources().addColor(this.state.colorDetails.getColorSpaceName(), this.state.colorDetails.getIndirectReference());
        saveColor(new SpotColor(pdfSpotColor, f), false);
        this.content.append(pdfNameAddColor.getBytes()).append(" CS ").append(f).append(" SCN").append_i(this.separator);
    }

    public void setColorStroke(PdfDeviceNColor pdfDeviceNColor, float[] fArr) {
        checkWriter();
        this.state.colorDetails = this.writer.addSimple(pdfDeviceNColor);
        PdfName pdfNameAddColor = getPageResources().addColor(this.state.colorDetails.getColorSpaceName(), this.state.colorDetails.getIndirectReference());
        saveColor(new DeviceNColor(pdfDeviceNColor, fArr), true);
        this.content.append(pdfNameAddColor.getBytes()).append(" CS ");
        for (float f : fArr) {
            this.content.append(f + " ");
        }
        this.content.append("SCN").append_i(this.separator);
    }

    public void setColorStroke(PdfLabColor pdfLabColor, float f, float f2, float f3) {
        checkWriter();
        this.state.colorDetails = this.writer.addSimple(pdfLabColor);
        PdfName pdfNameAddColor = getPageResources().addColor(this.state.colorDetails.getColorSpaceName(), this.state.colorDetails.getIndirectReference());
        saveColor(new LabColor(pdfLabColor, f, f2, f3), true);
        this.content.append(pdfNameAddColor.getBytes()).append(" CS ");
        this.content.append(f + " " + f2 + " " + f3 + " ");
        this.content.append("SCN").append_i(this.separator);
    }

    public void setPatternFill(PdfPatternPainter pdfPatternPainter) {
        if (pdfPatternPainter.isStencil()) {
            setPatternFill(pdfPatternPainter, pdfPatternPainter.getDefaultColor());
            return;
        }
        checkWriter();
        PdfName pdfNameAddPattern = getPageResources().addPattern(this.writer.addSimplePattern(pdfPatternPainter), pdfPatternPainter.getIndirectReference());
        saveColor(new PatternColor(pdfPatternPainter), true);
        this.content.append(PdfName.PATTERN.getBytes()).append(" cs ").append(pdfNameAddPattern.getBytes()).append(" scn").append_i(this.separator);
    }

    void outputColorNumbers(BaseColor baseColor, float f) {
        PdfWriter.checkPdfIsoConformance(this.writer, 1, baseColor);
        int type = ExtendedColor.getType(baseColor);
        if (type == 0) {
            this.content.append(baseColor.getRed() / 255.0f);
            this.content.append(TokenParser.f809SP);
            this.content.append(baseColor.getGreen() / 255.0f);
            this.content.append(TokenParser.f809SP);
            this.content.append(baseColor.getBlue() / 255.0f);
            return;
        }
        if (type == 1) {
            this.content.append(((GrayColor) baseColor).getGray());
            return;
        }
        if (type != 2) {
            if (type == 3) {
                this.content.append(f);
                return;
            }
            throw new RuntimeException(MessageLocalization.getComposedMessage("invalid.color.type", new Object[0]));
        }
        CMYKColor cMYKColor = (CMYKColor) baseColor;
        this.content.append(cMYKColor.getCyan()).append(TokenParser.f809SP).append(cMYKColor.getMagenta());
        this.content.append(TokenParser.f809SP).append(cMYKColor.getYellow()).append(TokenParser.f809SP).append(cMYKColor.getBlack());
    }

    public void setPatternFill(PdfPatternPainter pdfPatternPainter, BaseColor baseColor) {
        if (ExtendedColor.getType(baseColor) == 3) {
            setPatternFill(pdfPatternPainter, baseColor, ((SpotColor) baseColor).getTint());
        } else {
            setPatternFill(pdfPatternPainter, baseColor, 0.0f);
        }
    }

    public void setPatternFill(PdfPatternPainter pdfPatternPainter, BaseColor baseColor, float f) {
        checkWriter();
        if (!pdfPatternPainter.isStencil()) {
            throw new RuntimeException(MessageLocalization.getComposedMessage("an.uncolored.pattern.was.expected", new Object[0]));
        }
        PageResources pageResources = getPageResources();
        PdfName pdfNameAddPattern = pageResources.addPattern(this.writer.addSimplePattern(pdfPatternPainter), pdfPatternPainter.getIndirectReference());
        ColorDetails colorDetailsAddSimplePatternColorspace = this.writer.addSimplePatternColorspace(baseColor);
        PdfName pdfNameAddColor = pageResources.addColor(colorDetailsAddSimplePatternColorspace.getColorSpaceName(), colorDetailsAddSimplePatternColorspace.getIndirectReference());
        saveColor(new UncoloredPattern(pdfPatternPainter, baseColor, f), true);
        this.content.append(pdfNameAddColor.getBytes()).append(" cs").append_i(this.separator);
        outputColorNumbers(baseColor, f);
        this.content.append(TokenParser.f809SP).append(pdfNameAddPattern.getBytes()).append(" scn").append_i(this.separator);
    }

    public void setPatternStroke(PdfPatternPainter pdfPatternPainter, BaseColor baseColor) {
        if (ExtendedColor.getType(baseColor) == 3) {
            setPatternStroke(pdfPatternPainter, baseColor, ((SpotColor) baseColor).getTint());
        } else {
            setPatternStroke(pdfPatternPainter, baseColor, 0.0f);
        }
    }

    public void setPatternStroke(PdfPatternPainter pdfPatternPainter, BaseColor baseColor, float f) {
        checkWriter();
        if (!pdfPatternPainter.isStencil()) {
            throw new RuntimeException(MessageLocalization.getComposedMessage("an.uncolored.pattern.was.expected", new Object[0]));
        }
        PageResources pageResources = getPageResources();
        PdfName pdfNameAddPattern = pageResources.addPattern(this.writer.addSimplePattern(pdfPatternPainter), pdfPatternPainter.getIndirectReference());
        ColorDetails colorDetailsAddSimplePatternColorspace = this.writer.addSimplePatternColorspace(baseColor);
        PdfName pdfNameAddColor = pageResources.addColor(colorDetailsAddSimplePatternColorspace.getColorSpaceName(), colorDetailsAddSimplePatternColorspace.getIndirectReference());
        saveColor(new UncoloredPattern(pdfPatternPainter, baseColor, f), false);
        this.content.append(pdfNameAddColor.getBytes()).append(" CS").append_i(this.separator);
        outputColorNumbers(baseColor, f);
        this.content.append(TokenParser.f809SP).append(pdfNameAddPattern.getBytes()).append(" SCN").append_i(this.separator);
    }

    public void setPatternStroke(PdfPatternPainter pdfPatternPainter) {
        if (pdfPatternPainter.isStencil()) {
            setPatternStroke(pdfPatternPainter, pdfPatternPainter.getDefaultColor());
            return;
        }
        checkWriter();
        PdfName pdfNameAddPattern = getPageResources().addPattern(this.writer.addSimplePattern(pdfPatternPainter), pdfPatternPainter.getIndirectReference());
        saveColor(new PatternColor(pdfPatternPainter), false);
        this.content.append(PdfName.PATTERN.getBytes()).append(" CS ").append(pdfNameAddPattern.getBytes()).append(" SCN").append_i(this.separator);
    }

    public void paintShading(PdfShading pdfShading) {
        this.writer.addSimpleShading(pdfShading);
        PageResources pageResources = getPageResources();
        this.content.append(pageResources.addShading(pdfShading.getShadingName(), pdfShading.getShadingReference()).getBytes()).append(" sh").append_i(this.separator);
        ColorDetails colorDetails = pdfShading.getColorDetails();
        if (colorDetails != null) {
            pageResources.addColor(colorDetails.getColorSpaceName(), colorDetails.getIndirectReference());
        }
    }

    public void paintShading(PdfShadingPattern pdfShadingPattern) {
        paintShading(pdfShadingPattern.getShading());
    }

    public void setShadingFill(PdfShadingPattern pdfShadingPattern) {
        this.writer.addSimpleShadingPattern(pdfShadingPattern);
        PageResources pageResources = getPageResources();
        PdfName pdfNameAddPattern = pageResources.addPattern(pdfShadingPattern.getPatternName(), pdfShadingPattern.getPatternReference());
        saveColor(new ShadingColor(pdfShadingPattern), true);
        this.content.append(PdfName.PATTERN.getBytes()).append(" cs ").append(pdfNameAddPattern.getBytes()).append(" scn").append_i(this.separator);
        ColorDetails colorDetails = pdfShadingPattern.getColorDetails();
        if (colorDetails != null) {
            pageResources.addColor(colorDetails.getColorSpaceName(), colorDetails.getIndirectReference());
        }
    }

    public void setShadingStroke(PdfShadingPattern pdfShadingPattern) {
        this.writer.addSimpleShadingPattern(pdfShadingPattern);
        PageResources pageResources = getPageResources();
        PdfName pdfNameAddPattern = pageResources.addPattern(pdfShadingPattern.getPatternName(), pdfShadingPattern.getPatternReference());
        saveColor(new ShadingColor(pdfShadingPattern), false);
        this.content.append(PdfName.PATTERN.getBytes()).append(" CS ").append(pdfNameAddPattern.getBytes()).append(" SCN").append_i(this.separator);
        ColorDetails colorDetails = pdfShadingPattern.getColorDetails();
        if (colorDetails != null) {
            pageResources.addColor(colorDetails.getColorSpaceName(), colorDetails.getIndirectReference());
        }
    }

    protected void checkWriter() {
        if (this.writer == null) {
            throw new NullPointerException(MessageLocalization.getComposedMessage("the.writer.in.pdfcontentbyte.is.null", new Object[0]));
        }
    }

    public void showText(PdfTextArray pdfTextArray) {
        Object next;
        checkState();
        if (!this.inText && isTagged()) {
            beginText(true);
        }
        if (this.state.fontDetails == null) {
            throw new NullPointerException(MessageLocalization.getComposedMessage("font.and.size.must.be.set.before.writing.any.text", new Object[0]));
        }
        this.content.append(LatexConstant.Bracket_Left);
        Iterator<Object> it = pdfTextArray.getArrayList().iterator();
        while (true) {
            boolean z = false;
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof String) {
                        break;
                    }
                    if (z) {
                        this.content.append(TokenParser.f809SP);
                    } else {
                        z = true;
                    }
                    Float f = (Float) next;
                    this.content.append(f.floatValue());
                    updateTx("", f.floatValue());
                } else {
                    this.content.append("]TJ").append_i(this.separator);
                    return;
                }
            }
            String str = (String) next;
            showText2(str);
            updateTx(str, 0.0f);
        }
    }

    public PdfWriter getPdfWriter() {
        return this.writer;
    }

    public PdfDocument getPdfDocument() {
        return this.pdf;
    }

    public void localGoto(String str, float f, float f2, float f3, float f4) {
        this.pdf.localGoto(str, f, f2, f3, f4);
    }

    public boolean localDestination(String str, PdfDestination pdfDestination) {
        return this.pdf.localDestination(str, pdfDestination);
    }

    public PdfContentByte getDuplicate() {
        PdfContentByte pdfContentByte = new PdfContentByte(this.writer);
        pdfContentByte.duplicatedFrom = this;
        return pdfContentByte;
    }

    public PdfContentByte getDuplicate(boolean z) {
        PdfContentByte duplicate = getDuplicate();
        if (z) {
            duplicate.state = this.state;
            duplicate.stateList = this.stateList;
        }
        return duplicate;
    }

    public void inheritGraphicState(PdfContentByte pdfContentByte) {
        this.state = pdfContentByte.state;
        this.stateList = pdfContentByte.stateList;
    }

    public void remoteGoto(String str, String str2, float f, float f2, float f3, float f4) {
        this.pdf.remoteGoto(str, str2, f, f2, f3, f4);
    }

    public void remoteGoto(String str, int i, float f, float f2, float f3, float f4) {
        this.pdf.remoteGoto(str, i, f, f2, f3, f4);
    }

    public void roundRectangle(float f, float f2, float f3, float f4, float f5) {
        roundRectangle(f, f2, f3, f4, f5);
    }

    public void roundRectangle(double d, double d2, double d3, double d4, double d5) {
        double d6;
        double d7;
        double d8;
        double d9 = d3;
        if (d9 < 0.0d) {
            double d10 = d + d9;
            d9 = -d9;
            d6 = d10;
        } else {
            d6 = d;
        }
        if (d4 < 0.0d) {
            d8 = -d4;
            d7 = d2 + d4;
        } else {
            d7 = d2;
            d8 = d4;
        }
        double d11 = d5 < 0.0d ? -d5 : d5;
        double d12 = d6 + d11;
        moveTo(d12, d7);
        double d13 = d6 + d9;
        double d14 = d13 - d11;
        lineTo(d14, d7);
        double d15 = d11 * ((double) 0.4477f);
        double d16 = d13 - d15;
        double d17 = d7 + d15;
        double d18 = d7 + d11;
        double d19 = d6;
        double d20 = d7;
        curveTo(d16, d7, d13, d17, d13, d18);
        double d21 = d20 + d8;
        double d22 = d21 - d11;
        lineTo(d13, d22);
        double d23 = d21 - d15;
        curveTo(d13, d23, d16, d21, d14, d21);
        lineTo(d12, d21);
        double d24 = d19 + d15;
        curveTo(d24, d21, d19, d23, d19, d22);
        lineTo(d19, d18);
        curveTo(d19, d17, d24, d20, d12, d20);
    }

    public void setAction(PdfAction pdfAction, float f, float f2, float f3, float f4) {
        this.pdf.setAction(pdfAction, f, f2, f3, f4);
    }

    public void setLiteral(String str) {
        this.content.append(str);
    }

    public void setLiteral(char c) {
        this.content.append(c);
    }

    public void setLiteral(float f) {
        this.content.append(f);
    }

    void checkNoPattern(PdfTemplate pdfTemplate) {
        if (pdfTemplate.getType() == 3) {
            throw new RuntimeException(MessageLocalization.getComposedMessage("invalid.use.of.a.pattern.a.template.was.expected", new Object[0]));
        }
    }

    public void drawRadioField(float f, float f2, float f3, float f4, boolean z) {
        drawRadioField(f, f2, f3, f4, z);
    }

    public void drawRadioField(double d, double d2, double d3, double d4, boolean z) {
        double d5;
        double d6;
        double d7;
        double d8;
        if (d > d3) {
            d6 = d;
            d5 = d3;
        } else {
            d5 = d;
            d6 = d3;
        }
        if (d2 > d4) {
            d8 = d2;
            d7 = d4;
        } else {
            d7 = d2;
            d8 = d4;
        }
        saveState();
        setLineWidth(1.0f);
        setLineCap(1);
        setColorStroke(new BaseColor(192, 192, 192));
        double d9 = d5;
        arc(d5 + 1.0d, d7 + 1.0d, d6 - 1.0d, d8 - 1.0d, 0.0d, 360.0d);
        stroke();
        setLineWidth(1.0f);
        setLineCap(1);
        setColorStroke(new BaseColor(Opcodes.IF_ICMPNE, Opcodes.IF_ICMPNE, Opcodes.IF_ICMPNE));
        arc(d9 + 0.5d, d7 + 0.5d, d6 - 0.5d, d8 - 0.5d, 45.0d, 180.0d);
        stroke();
        setLineWidth(1.0f);
        setLineCap(1);
        setColorStroke(new BaseColor(0, 0, 0));
        arc(d9 + 1.5d, d7 + 1.5d, d6 - 1.5d, d8 - 1.5d, 45.0d, 180.0d);
        stroke();
        if (z) {
            setLineWidth(1.0f);
            setLineCap(1);
            setColorFill(new BaseColor(0, 0, 0));
            arc(d9 + 4.0d, d7 + 4.0d, d6 - 4.0d, d8 - 4.0d, 0.0d, 360.0d);
            fill();
        }
        restoreState();
    }

    public void drawTextField(float f, float f2, float f3, float f4) {
        drawTextField(f, f2, f3, f4);
    }

    public void drawTextField(double d, double d2, double d3, double d4) {
        double d5;
        double d6;
        double d7;
        double d8;
        if (d > d3) {
            d6 = d;
            d5 = d3;
        } else {
            d5 = d;
            d6 = d3;
        }
        if (d2 > d4) {
            d8 = d2;
            d7 = d4;
        } else {
            d7 = d2;
            d8 = d4;
        }
        saveState();
        setColorStroke(new BaseColor(192, 192, 192));
        setLineWidth(1.0f);
        setLineCap(0);
        double d9 = d6 - d5;
        double d10 = d8 - d7;
        double d11 = d6;
        rectangle(d5, d7, d9, d10);
        stroke();
        setLineWidth(1.0f);
        setLineCap(0);
        setColorFill(new BaseColor(255, 255, 255));
        rectangle(d5 + 0.5d, d7 + 0.5d, d9 - 1.0d, d10 - 1.0d);
        fill();
        setColorStroke(new BaseColor(192, 192, 192));
        setLineWidth(1.0f);
        setLineCap(0);
        double d12 = d5 + 1.0d;
        double d13 = d7 + 1.5d;
        moveTo(d12, d13);
        double d14 = d11 - 1.5d;
        lineTo(d14, d13);
        double d15 = d8 - 1.0d;
        lineTo(d14, d15);
        stroke();
        setColorStroke(new BaseColor(Opcodes.IF_ICMPNE, Opcodes.IF_ICMPNE, Opcodes.IF_ICMPNE));
        setLineWidth(1.0f);
        setLineCap(0);
        moveTo(d12, d7 + 1.0d);
        lineTo(d12, d15);
        lineTo(d11 - 1.0d, d15);
        stroke();
        setColorStroke(new BaseColor(0, 0, 0));
        setLineWidth(1.0f);
        setLineCap(0);
        double d16 = d5 + 2.0d;
        moveTo(d16, d7 + 2.0d);
        double d17 = d8 - 2.0d;
        lineTo(d16, d17);
        lineTo(d11 - 2.0d, d17);
        stroke();
        restoreState();
    }

    public void drawButton(float f, float f2, float f3, float f4, String str, BaseFont baseFont, float f5) {
        drawButton(f, f2, f3, f4, str, baseFont, f5);
    }

    public void drawButton(double d, double d2, double d3, double d4, String str, BaseFont baseFont, float f) {
        double d5;
        double d6;
        double d7;
        double d8;
        if (d > d3) {
            d6 = d;
            d5 = d3;
        } else {
            d5 = d;
            d6 = d3;
        }
        if (d2 > d4) {
            d8 = d2;
            d7 = d4;
        } else {
            d7 = d2;
            d8 = d4;
        }
        saveState();
        setColorStroke(new BaseColor(0, 0, 0));
        setLineWidth(1.0f);
        setLineCap(0);
        double d9 = d6 - d5;
        double d10 = d8 - d7;
        rectangle(d5, d7, d9, d10);
        stroke();
        setLineWidth(1.0f);
        setLineCap(0);
        setColorFill(new BaseColor(192, 192, 192));
        rectangle(d5 + 0.5d, d7 + 0.5d, d9 - 1.0d, d10 - 1.0d);
        fill();
        setColorStroke(new BaseColor(255, 255, 255));
        setLineWidth(1.0f);
        setLineCap(0);
        double d11 = d5 + 1.0d;
        double d12 = d7 + 1.0d;
        moveTo(d11, d12);
        double d13 = d8 - 1.0d;
        lineTo(d11, d13);
        double d14 = d6 - 1.0d;
        lineTo(d14, d13);
        stroke();
        setColorStroke(new BaseColor(Opcodes.IF_ICMPNE, Opcodes.IF_ICMPNE, Opcodes.IF_ICMPNE));
        setLineWidth(1.0f);
        setLineCap(0);
        moveTo(d11, d12);
        lineTo(d14, d12);
        lineTo(d14, d13);
        stroke();
        resetRGBColorFill();
        beginText();
        setFontAndSize(baseFont, f);
        showTextAligned(1, str, (float) (d5 + (d9 / 2.0d)), (float) (d7 + ((d10 - ((double) f)) / 2.0d)), 0.0f);
        endText();
        restoreState();
    }

    PageResources getPageResources() {
        return this.pdf.getPageResources();
    }

    public void setGState(PdfGState pdfGState) {
        PdfObject[] pdfObjectArrAddSimpleExtGState = this.writer.addSimpleExtGState(pdfGState);
        PdfName pdfNameAddExtGState = getPageResources().addExtGState((PdfName) pdfObjectArrAddSimpleExtGState[0], (PdfIndirectReference) pdfObjectArrAddSimpleExtGState[1]);
        this.state.extGState = pdfGState;
        this.content.append(pdfNameAddExtGState.getBytes()).append(" gs").append_i(this.separator);
    }

    public void beginLayer(PdfOCG pdfOCG) {
        int i = 0;
        if ((pdfOCG instanceof PdfLayer) && ((PdfLayer) pdfOCG).getTitle() != null) {
            throw new IllegalArgumentException(MessageLocalization.getComposedMessage("a.title.is.not.a.layer", new Object[0]));
        }
        if (this.layerDepth == null) {
            this.layerDepth = new ArrayList<>();
        }
        if (pdfOCG instanceof PdfLayerMembership) {
            this.layerDepth.add(1);
            beginLayer2(pdfOCG);
            return;
        }
        for (PdfLayer parent = (PdfLayer) pdfOCG; parent != null; parent = parent.getParent()) {
            if (parent.getTitle() == null) {
                beginLayer2(parent);
                i++;
            }
        }
        this.layerDepth.add(Integer.valueOf(i));
    }

    private void beginLayer2(PdfOCG pdfOCG) {
        this.content.append("/OC ").append(getPageResources().addProperty((PdfName) this.writer.addSimpleProperty(pdfOCG, pdfOCG.getRef())[0], pdfOCG.getRef()).getBytes()).append(" BDC").append_i(this.separator);
    }

    public void endLayer() {
        ArrayList<Integer> arrayList = this.layerDepth;
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList<Integer> arrayList2 = this.layerDepth;
            int iIntValue = arrayList2.get(arrayList2.size() - 1).intValue();
            ArrayList<Integer> arrayList3 = this.layerDepth;
            arrayList3.remove(arrayList3.size() - 1);
            while (true) {
                int i = iIntValue - 1;
                if (iIntValue <= 0) {
                    return;
                }
                this.content.append("EMC").append_i(this.separator);
                iIntValue = i;
            }
        } else {
            throw new IllegalPdfSyntaxException(MessageLocalization.getComposedMessage("unbalanced.layer.operators", new Object[0]));
        }
    }

    public void transform(AffineTransform affineTransform) {
        if (this.inText && isTagged()) {
            endText();
        }
        double[] dArr = new double[6];
        affineTransform.getMatrix(dArr);
        this.state.CTM.concatenate(affineTransform);
        this.content.append(dArr[0]).append(TokenParser.f809SP).append(dArr[1]).append(TokenParser.f809SP).append(dArr[2]).append(TokenParser.f809SP);
        this.content.append(dArr[3]).append(TokenParser.f809SP).append(dArr[4]).append(TokenParser.f809SP).append(dArr[5]).append(" cm").append_i(this.separator);
    }

    void addAnnotation(PdfAnnotation pdfAnnotation) {
        boolean z = isTagged() && pdfAnnotation.getRole() != null && (!(pdfAnnotation instanceof PdfFormField) || ((PdfFormField) pdfAnnotation).getKids() == null);
        if (z) {
            openMCBlock(pdfAnnotation);
        }
        this.writer.addAnnotation(pdfAnnotation);
        if (z) {
            PdfStructureElement structElement = this.pdf.getStructElement(pdfAnnotation.getId());
            if (structElement != null) {
                int structParentIndex = this.pdf.getStructParentIndex(pdfAnnotation);
                pdfAnnotation.put(PdfName.STRUCTPARENT, new PdfNumber(structParentIndex));
                structElement.setAnnotation(pdfAnnotation, getCurrentPage());
                this.writer.getStructureTreeRoot().setAnnotationMark(structParentIndex, structElement.getReference());
            }
            closeMCBlock(pdfAnnotation);
        }
    }

    public void addAnnotation(PdfAnnotation pdfAnnotation, boolean z) {
        if (z && this.state.CTM.getType() != 0) {
            pdfAnnotation.applyCTM(this.state.CTM);
        }
        addAnnotation(pdfAnnotation);
    }

    public void setDefaultColorspace(PdfName pdfName, PdfObject pdfObject) {
        getPageResources().addDefaultColor(pdfName, pdfObject);
    }

    public void beginMarkedContentSequence(PdfStructureElement pdfStructureElement) {
        beginMarkedContentSequence(pdfStructureElement, null);
    }

    private void beginMarkedContentSequence(PdfStructureElement pdfStructureElement, String str) {
        PdfArray pdfArray;
        PdfObject pdfObject = pdfStructureElement.get(PdfName.f345K);
        int[] structParentIndexAndNextMarkPoint = this.pdf.getStructParentIndexAndNextMarkPoint(getCurrentPage());
        int i = structParentIndexAndNextMarkPoint[0];
        int i2 = structParentIndexAndNextMarkPoint[1];
        if (pdfObject != null) {
            if (pdfObject.isNumber()) {
                pdfArray = new PdfArray();
                pdfArray.add(pdfObject);
                pdfStructureElement.put(PdfName.f345K, pdfArray);
            } else if (pdfObject.isArray()) {
                pdfArray = (PdfArray) pdfObject;
            } else {
                throw new IllegalArgumentException(MessageLocalization.getComposedMessage("unknown.object.at.k.1", pdfObject.getClass().toString()));
            }
            if (pdfArray.getAsNumber(0) != null) {
                PdfDictionary pdfDictionary = new PdfDictionary(PdfName.MCR);
                pdfDictionary.put(PdfName.f366PG, getCurrentPage());
                pdfDictionary.put(PdfName.MCID, new PdfNumber(i2));
                pdfArray.add(pdfDictionary);
            }
            pdfStructureElement.setPageMark(this.pdf.getStructParentIndex(getCurrentPage()), -1);
        } else {
            pdfStructureElement.setPageMark(i, i2);
            pdfStructureElement.put(PdfName.f366PG, getCurrentPage());
        }
        setMcDepth(getMcDepth() + 1);
        int size = this.content.size();
        this.content.append(pdfStructureElement.get(PdfName.f382S).getBytes()).append(" <</MCID ").append(i2);
        if (str != null) {
            this.content.append("/E (").append(str).append(LatexConstant.Parenthesis_Right);
        }
        this.content.append(">> BDC").append_i(this.separator);
        this.markedContentSize += this.content.size() - size;
    }

    protected PdfIndirectReference getCurrentPage() {
        return this.writer.getCurrentPage();
    }

    public void endMarkedContentSequence() {
        if (getMcDepth() == 0) {
            throw new IllegalPdfSyntaxException(MessageLocalization.getComposedMessage("unbalanced.begin.end.marked.content.operators", new Object[0]));
        }
        int size = this.content.size();
        setMcDepth(getMcDepth() - 1);
        this.content.append("EMC").append_i(this.separator);
        this.markedContentSize += this.content.size() - size;
    }

    public void beginMarkedContentSequence(PdfName pdfName, PdfDictionary pdfDictionary, boolean z) {
        PdfObject[] pdfObjectArrAddSimpleProperty;
        int size = this.content.size();
        if (pdfDictionary == null) {
            this.content.append(pdfName.getBytes()).append(" BMC").append_i(this.separator);
            setMcDepth(getMcDepth() + 1);
        } else {
            this.content.append(pdfName.getBytes()).append(TokenParser.f809SP);
            if (z) {
                try {
                    pdfDictionary.toPdf(this.writer, this.content);
                } catch (Exception e) {
                    throw new ExceptionConverter(e);
                }
            } else {
                if (this.writer.propertyExists(pdfDictionary)) {
                    pdfObjectArrAddSimpleProperty = this.writer.addSimpleProperty(pdfDictionary, null);
                } else {
                    PdfWriter pdfWriter = this.writer;
                    pdfObjectArrAddSimpleProperty = pdfWriter.addSimpleProperty(pdfDictionary, pdfWriter.getPdfIndirectReference());
                }
                this.content.append(getPageResources().addProperty((PdfName) pdfObjectArrAddSimpleProperty[0], (PdfIndirectReference) pdfObjectArrAddSimpleProperty[1]).getBytes());
            }
            this.content.append(" BDC").append_i(this.separator);
            setMcDepth(getMcDepth() + 1);
        }
        this.markedContentSize += this.content.size() - size;
    }

    public void beginMarkedContentSequence(PdfName pdfName) {
        beginMarkedContentSequence(pdfName, null, false);
    }

    public void sanityCheck() {
        if (getMcDepth() != 0) {
            throw new IllegalPdfSyntaxException(MessageLocalization.getComposedMessage("unbalanced.marked.content.operators", new Object[0]));
        }
        if (this.inText) {
            if (isTagged()) {
                endText();
            } else {
                throw new IllegalPdfSyntaxException(MessageLocalization.getComposedMessage("unbalanced.begin.end.text.operators", new Object[0]));
            }
        }
        ArrayList<Integer> arrayList = this.layerDepth;
        if (arrayList != null && !arrayList.isEmpty()) {
            throw new IllegalPdfSyntaxException(MessageLocalization.getComposedMessage("unbalanced.layer.operators", new Object[0]));
        }
        if (!this.stateList.isEmpty()) {
            throw new IllegalPdfSyntaxException(MessageLocalization.getComposedMessage("unbalanced.save.restore.state.operators", new Object[0]));
        }
    }

    public void openMCBlock(IAccessibleElement iAccessibleElement) {
        if (isTagged()) {
            if (this.pdf.openMCDocument) {
                this.pdf.openMCDocument = false;
                this.writer.getDirectContentUnder().openMCBlock(this.pdf);
            }
            if (iAccessibleElement == null || getMcElements().contains(iAccessibleElement)) {
                return;
            }
            PdfStructureElement pdfStructureElementOpenMCBlockInt = openMCBlockInt(iAccessibleElement);
            getMcElements().add(iAccessibleElement);
            if (pdfStructureElementOpenMCBlockInt != null) {
                this.pdf.saveStructElement(iAccessibleElement.getId(), pdfStructureElementOpenMCBlockInt);
            }
        }
    }

    private PdfDictionary getParentStructureElement() {
        PdfStructureElement structElement = getMcElements().size() > 0 ? this.pdf.getStructElement(getMcElements().get(getMcElements().size() - 1).getId()) : null;
        return structElement == null ? this.writer.getStructureTreeRoot() : structElement;
    }

    private PdfStructureElement openMCBlockInt(IAccessibleElement iAccessibleElement) {
        PdfStructureElement structElement;
        PdfDictionary pdfDictionary = null;
        if (!isTagged()) {
            return null;
        }
        this.writer.checkElementRole(iAccessibleElement, getMcElements().size() > 0 ? getMcElements().get(getMcElements().size() - 1) : null);
        if (iAccessibleElement.getRole() == null) {
            return null;
        }
        if (PdfName.ARTIFACT.equals(iAccessibleElement.getRole())) {
            structElement = null;
        } else {
            structElement = this.pdf.getStructElement(iAccessibleElement.getId());
            if (structElement == null) {
                structElement = new PdfStructureElement(getParentStructureElement(), iAccessibleElement.getRole(), iAccessibleElement.getId());
            }
        }
        if (PdfName.ARTIFACT.equals(iAccessibleElement.getRole())) {
            HashMap<PdfName, PdfObject> accessibleAttributes = iAccessibleElement.getAccessibleAttributes();
            if (accessibleAttributes != null && !accessibleAttributes.isEmpty()) {
                pdfDictionary = new PdfDictionary();
                for (Map.Entry<PdfName, PdfObject> entry : accessibleAttributes.entrySet()) {
                    pdfDictionary.put(entry.getKey(), entry.getValue());
                }
            }
            boolean z = this.inText;
            if (z) {
                endText();
            }
            beginMarkedContentSequence(iAccessibleElement.getRole(), pdfDictionary, true);
            if (z) {
                beginText(true);
            }
        } else if (this.writer.needToBeMarkedInContent(iAccessibleElement)) {
            boolean z2 = this.inText;
            if (z2) {
                endText();
            }
            if (iAccessibleElement.getAccessibleAttributes() != null && iAccessibleElement.getAccessibleAttribute(PdfName.f318E) != null) {
                beginMarkedContentSequence(structElement, iAccessibleElement.getAccessibleAttribute(PdfName.f318E).toString());
                iAccessibleElement.setAccessibleAttribute(PdfName.f318E, null);
            } else {
                beginMarkedContentSequence(structElement);
            }
            if (z2) {
                beginText(true);
            }
        }
        return structElement;
    }

    public void closeMCBlock(IAccessibleElement iAccessibleElement) {
        if (isTagged() && iAccessibleElement != null && getMcElements().contains(iAccessibleElement)) {
            closeMCBlockInt(iAccessibleElement);
            getMcElements().remove(iAccessibleElement);
        }
    }

    private void closeMCBlockInt(IAccessibleElement iAccessibleElement) {
        if (!isTagged() || iAccessibleElement.getRole() == null) {
            return;
        }
        PdfStructureElement structElement = this.pdf.getStructElement(iAccessibleElement.getId());
        if (structElement != null) {
            structElement.writeAttributes(iAccessibleElement);
        }
        if (this.writer.needToBeMarkedInContent(iAccessibleElement)) {
            boolean z = this.inText;
            if (z) {
                endText();
            }
            endMarkedContentSequence();
            if (z) {
                beginText(true);
            }
        }
    }

    protected ArrayList<IAccessibleElement> saveMCBlocks() {
        ArrayList<IAccessibleElement> arrayList = new ArrayList<>();
        if (isTagged()) {
            arrayList = getMcElements();
            for (int i = 0; i < arrayList.size(); i++) {
                closeMCBlockInt(arrayList.get(i));
            }
            setMcElements(new ArrayList<>());
        }
        return arrayList;
    }

    protected void restoreMCBlocks(ArrayList<IAccessibleElement> arrayList) {
        if (!isTagged() || arrayList == null) {
            return;
        }
        setMcElements(arrayList);
        for (int i = 0; i < getMcElements().size(); i++) {
            openMCBlockInt(getMcElements().get(i));
        }
    }

    protected int getMcDepth() {
        PdfContentByte pdfContentByte = this.duplicatedFrom;
        if (pdfContentByte != null) {
            return pdfContentByte.getMcDepth();
        }
        return this.mcDepth;
    }

    protected void setMcDepth(int i) {
        PdfContentByte pdfContentByte = this.duplicatedFrom;
        if (pdfContentByte != null) {
            pdfContentByte.setMcDepth(i);
        } else {
            this.mcDepth = i;
        }
    }

    protected ArrayList<IAccessibleElement> getMcElements() {
        PdfContentByte pdfContentByte = this.duplicatedFrom;
        if (pdfContentByte != null) {
            return pdfContentByte.getMcElements();
        }
        return this.mcElements;
    }

    protected void setMcElements(ArrayList<IAccessibleElement> arrayList) {
        PdfContentByte pdfContentByte = this.duplicatedFrom;
        if (pdfContentByte != null) {
            pdfContentByte.setMcElements(arrayList);
        } else {
            this.mcElements = arrayList;
        }
    }

    protected void updateTx(String str, float f) {
        this.state.f277tx += getEffectiveStringWidth(str, false, f);
    }

    private void saveColor(BaseColor baseColor, boolean z) {
        if (z) {
            this.state.colorFill = baseColor;
        } else {
            this.state.colorStroke = baseColor;
        }
    }

    static class UncoloredPattern extends PatternColor {
        protected BaseColor color;
        protected float tint;

        protected UncoloredPattern(PdfPatternPainter pdfPatternPainter, BaseColor baseColor, float f) {
            super(pdfPatternPainter);
            this.color = baseColor;
            this.tint = f;
        }

        @Override // com.itextpdf.text.pdf.PatternColor, com.itextpdf.text.BaseColor
        public boolean equals(Object obj) {
            if (obj instanceof UncoloredPattern) {
                UncoloredPattern uncoloredPattern = (UncoloredPattern) obj;
                if (uncoloredPattern.painter.equals(this.painter) && uncoloredPattern.color.equals(this.color) && uncoloredPattern.tint == this.tint) {
                    return true;
                }
            }
            return false;
        }
    }

    protected boolean getInText() {
        return this.inText;
    }

    protected void checkState() {
        boolean z;
        boolean z2 = false;
        if (this.state.textRenderMode == 0) {
            z = false;
            z2 = true;
        } else if (this.state.textRenderMode == 1) {
            z = true;
        } else if (this.state.textRenderMode == 2) {
            z = true;
            z2 = true;
        } else {
            z = false;
        }
        if (z2) {
            PdfWriter.checkPdfIsoConformance(this.writer, 1, this.state.colorFill);
        }
        if (z) {
            PdfWriter.checkPdfIsoConformance(this.writer, 1, this.state.colorStroke);
        }
        PdfWriter.checkPdfIsoConformance(this.writer, 6, this.state.extGState);
    }

    public Graphics2D createGraphicsShapes(float f, float f2) {
        return new PdfGraphics2D(this, f, f2, true);
    }

    public Graphics2D createPrinterGraphicsShapes(float f, float f2, PrinterJob printerJob) {
        return new PdfPrinterGraphics2D(this, f, f2, true, printerJob);
    }

    public Graphics2D createGraphics(float f, float f2) {
        return new PdfGraphics2D(this, f, f2);
    }

    public Graphics2D createPrinterGraphics(float f, float f2, PrinterJob printerJob) {
        return new PdfPrinterGraphics2D(this, f, f2, printerJob);
    }

    public Graphics2D createGraphics(float f, float f2, boolean z, float f3) {
        return new PdfGraphics2D(this, f, f2, null, false, z, f3);
    }

    public Graphics2D createPrinterGraphics(float f, float f2, boolean z, float f3, PrinterJob printerJob) {
        return new PdfPrinterGraphics2D(this, f, f2, null, false, z, f3, printerJob);
    }

    public Graphics2D createGraphicsShapes(float f, float f2, boolean z, float f3) {
        return new PdfGraphics2D(this, f, f2, null, true, z, f3);
    }

    public Graphics2D createPrinterGraphicsShapes(float f, float f2, boolean z, float f3, PrinterJob printerJob) {
        return new PdfPrinterGraphics2D(this, f, f2, null, true, z, f3, printerJob);
    }

    public Graphics2D createGraphics(float f, float f2, FontMapper fontMapper) {
        return new PdfGraphics2D(this, f, f2, fontMapper);
    }

    public Graphics2D createPrinterGraphics(float f, float f2, FontMapper fontMapper, PrinterJob printerJob) {
        return new PdfPrinterGraphics2D(this, f, f2, fontMapper, printerJob);
    }

    public Graphics2D createGraphics(float f, float f2, FontMapper fontMapper, boolean z, float f3) {
        return new PdfGraphics2D(this, f, f2, fontMapper, false, z, f3);
    }

    public Graphics2D createPrinterGraphics(float f, float f2, FontMapper fontMapper, boolean z, float f3, PrinterJob printerJob) {
        return new PdfPrinterGraphics2D(this, f, f2, fontMapper, false, z, f3, printerJob);
    }

    public void addImage(Image image, java.awt.geom.AffineTransform affineTransform) throws DocumentException {
        double[] dArr = new double[6];
        affineTransform.getMatrix(dArr);
        addImage(image, new AffineTransform(dArr));
    }

    public void addTemplate(PdfTemplate pdfTemplate, java.awt.geom.AffineTransform affineTransform) {
        double[] dArr = new double[6];
        affineTransform.getMatrix(dArr);
        addTemplate(pdfTemplate, new AffineTransform(dArr));
    }

    public void concatCTM(java.awt.geom.AffineTransform affineTransform) {
        double[] dArr = new double[6];
        affineTransform.getMatrix(dArr);
        concatCTM(new AffineTransform(dArr));
    }

    public void setTextMatrix(java.awt.geom.AffineTransform affineTransform) {
        double[] dArr = new double[6];
        affineTransform.getMatrix(dArr);
        setTextMatrix(new AffineTransform(dArr));
    }

    public void transform(java.awt.geom.AffineTransform affineTransform) {
        double[] dArr = new double[6];
        affineTransform.getMatrix(dArr);
        transform(new AffineTransform(dArr));
    }
}
