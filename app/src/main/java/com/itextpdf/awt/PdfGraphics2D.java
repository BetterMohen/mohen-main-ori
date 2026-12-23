package com.itextpdf.awt;

import com.itextpdf.awt.geom.PolylineShape;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.ByteBuffer;
import com.itextpdf.text.pdf.CMYKColor;
import com.itextpdf.text.pdf.PdfAction;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfGState;
import com.itextpdf.text.pdf.PdfPatternPainter;
import com.itextpdf.text.pdf.PdfShading;
import com.itextpdf.text.pdf.PdfShadingPattern;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Composite;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GraphicsConfiguration;
import java.awt.Image;
import java.awt.MediaTracker;
import java.awt.Paint;
import java.awt.Polygon;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.Stroke;
import java.awt.TexturePaint;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphVector;
import java.awt.font.TextAttribute;
import java.awt.geom.AffineTransform;
import java.awt.geom.Arc2D;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.NoninvertibleTransformException;
import java.awt.geom.PathIterator;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.awt.image.BufferedImageOp;
import java.awt.image.ColorModel;
import java.awt.image.ImageObserver;
import java.awt.image.RenderedImage;
import java.awt.image.WritableRaster;
import java.awt.image.renderable.RenderableImage;
import java.io.ByteArrayOutputStream;
import java.text.AttributedCharacterIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriter;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.plugins.jpeg.JPEGImageWriteParam;
import javax.imageio.stream.ImageOutputStream;
import org.apache.http.message.TokenParser;

/* JADX INFO: loaded from: classes.dex */
public class PdfGraphics2D extends Graphics2D {
    public static final int AFM_DIVISOR = 1000;
    private static final int CLIP = 3;
    private static final int FILL = 1;
    private static final AffineTransform IDENTITY = new AffineTransform();
    private static final int STROKE = 2;
    private float alpha;
    protected Color background;
    protected BaseFont baseFont;
    protected HashMap<String, BaseFont> baseFonts;

    /* JADX INFO: renamed from: cb */
    protected PdfContentByte f98cb;
    protected Area clip;
    private Composite composite;
    private boolean convertImagesToJPEG;
    protected int currentFillGState;
    protected int currentStrokeGState;
    private Graphics2D dg2;
    protected boolean disposeCalled;
    protected PdfGState[] fillGState;
    protected Font font;
    protected FontMapper fontMapper;
    protected float fontSize;
    protected float height;
    private float jpegQuality;
    private boolean kid;
    private ArrayList<Kid> kids;
    private MediaTracker mediaTracker;
    private Stroke oldStroke;
    private boolean onlyShapes;
    protected Stroke originalStroke;
    protected Paint paint;
    private Paint paintFill;
    private Paint paintStroke;
    private Paint realPaint;
    protected RenderingHints rhints;
    protected boolean strikethrough;
    protected Stroke stroke;
    protected PdfGState[] strokeGState;
    private BasicStroke strokeOne;
    protected AffineTransform transform;
    protected boolean underline;
    protected float width;

    public static double asPoints(double d, int i) {
        return (d * ((double) i)) / 1000.0d;
    }

    public void copyArea(int i, int i2, int i3, int i4, int i5, int i6) {
    }

    public void setPaintMode() {
    }

    public void setXORMode(Color color) {
    }

    private static final class Kid {
        final PdfGraphics2D graphics;
        final int pos;

        Kid(int i, PdfGraphics2D pdfGraphics2D) {
            this.pos = i;
            this.graphics = pdfGraphics2D;
        }
    }

    private Graphics2D getDG2() {
        if (this.dg2 == null) {
            Graphics2D graphics2DCreateGraphics = new BufferedImage(2, 2, 1).createGraphics();
            this.dg2 = graphics2DCreateGraphics;
            graphics2DCreateGraphics.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
            setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
            setRenderingHint(HyperLinkKey.KEY_INSTANCE, HyperLinkKey.VALUE_HYPERLINKKEY_OFF);
        }
        return this.dg2;
    }

    private PdfGraphics2D() {
        this.strokeOne = new BasicStroke(1.0f);
        this.rhints = new RenderingHints((Map) null);
        this.disposeCalled = false;
        this.kid = false;
        this.onlyShapes = false;
        this.currentFillGState = 255;
        this.currentStrokeGState = 255;
        this.convertImagesToJPEG = false;
        this.jpegQuality = 0.95f;
    }

    public PdfGraphics2D(PdfContentByte pdfContentByte, float f, float f2) {
        this(pdfContentByte, f, f2, null, false, false, 0.0f);
    }

    public PdfGraphics2D(PdfContentByte pdfContentByte, float f, float f2, FontMapper fontMapper) {
        this(pdfContentByte, f, f2, fontMapper, false, false, 0.0f);
    }

    public PdfGraphics2D(PdfContentByte pdfContentByte, float f, float f2, boolean z) {
        this(pdfContentByte, f, f2, null, z, false, 0.0f);
    }

    public PdfGraphics2D(PdfContentByte pdfContentByte, float f, float f2, FontMapper fontMapper, boolean z, boolean z2, float f3) {
        this.strokeOne = new BasicStroke(1.0f);
        this.rhints = new RenderingHints((Map) null);
        this.disposeCalled = false;
        this.kid = false;
        this.currentFillGState = 255;
        this.currentStrokeGState = 255;
        this.fillGState = new PdfGState[256];
        this.strokeGState = new PdfGState[256];
        this.convertImagesToJPEG = z2;
        this.jpegQuality = f3;
        this.onlyShapes = z;
        this.transform = new AffineTransform();
        this.baseFonts = new HashMap<>();
        if (!z) {
            this.fontMapper = fontMapper;
            if (fontMapper == null) {
                this.fontMapper = new DefaultFontMapper();
            }
        }
        this.paint = Color.black;
        this.background = Color.white;
        setFont(new Font("sanserif", 0, 12));
        this.f98cb = pdfContentByte;
        pdfContentByte.saveState();
        this.width = f;
        this.height = f2;
        Area area = new Area(new Rectangle2D.Float(0.0f, 0.0f, f, f2));
        this.clip = area;
        clip(area);
        BasicStroke basicStroke = this.strokeOne;
        this.oldStroke = basicStroke;
        this.stroke = basicStroke;
        this.originalStroke = basicStroke;
        setStrokeDiff(basicStroke, null);
        pdfContentByte.saveState();
    }

    public void draw(Shape shape) {
        followPath(shape, 2);
    }

    public boolean drawImage(Image image, AffineTransform affineTransform, ImageObserver imageObserver) {
        return drawImage(image, (Image) null, affineTransform, (Color) null, imageObserver);
    }

    public void drawImage(BufferedImage bufferedImage, BufferedImageOp bufferedImageOp, int i, int i2) {
        if (bufferedImageOp != null) {
            bufferedImage = bufferedImageOp.filter(bufferedImage, bufferedImageOp.createCompatibleDestImage(bufferedImage, bufferedImage.getColorModel()));
        }
        drawImage((Image) bufferedImage, i, i2, (ImageObserver) null);
    }

    public void drawRenderedImage(RenderedImage renderedImage, AffineTransform affineTransform) {
        BufferedImage bufferedImage;
        if (renderedImage instanceof BufferedImage) {
            bufferedImage = (BufferedImage) renderedImage;
        } else {
            ColorModel colorModel = renderedImage.getColorModel();
            WritableRaster writableRasterCreateCompatibleWritableRaster = colorModel.createCompatibleWritableRaster(renderedImage.getWidth(), renderedImage.getHeight());
            boolean zIsAlphaPremultiplied = colorModel.isAlphaPremultiplied();
            Hashtable hashtable = new Hashtable();
            String[] propertyNames = renderedImage.getPropertyNames();
            if (propertyNames != null) {
                for (String str : propertyNames) {
                    hashtable.put(str, renderedImage.getProperty(str));
                }
            }
            BufferedImage bufferedImage2 = new BufferedImage(colorModel, writableRasterCreateCompatibleWritableRaster, zIsAlphaPremultiplied, hashtable);
            renderedImage.copyData(writableRasterCreateCompatibleWritableRaster);
            bufferedImage = bufferedImage2;
        }
        drawImage(bufferedImage, affineTransform, null);
    }

    public void drawRenderableImage(RenderableImage renderableImage, AffineTransform affineTransform) {
        drawRenderedImage(renderableImage.createDefaultRendering(), affineTransform);
    }

    public void drawString(String str, int i, int i2) {
        drawString(str, i, i2);
    }

    protected void doAttributes(AttributedCharacterIterator attributedCharacterIterator) {
        this.underline = false;
        this.strikethrough = false;
        for (AttributedCharacterIterator.Attribute attribute : attributedCharacterIterator.getAttributes().keySet()) {
            if (attribute instanceof TextAttribute) {
                TextAttribute textAttribute = (TextAttribute) attribute;
                if (textAttribute.equals(TextAttribute.FONT)) {
                    setFont((Font) attributedCharacterIterator.getAttributes().get(textAttribute));
                } else if (textAttribute.equals(TextAttribute.UNDERLINE)) {
                    if (attributedCharacterIterator.getAttributes().get(textAttribute) == TextAttribute.UNDERLINE_ON) {
                        this.underline = true;
                    }
                } else if (textAttribute.equals(TextAttribute.STRIKETHROUGH)) {
                    if (attributedCharacterIterator.getAttributes().get(textAttribute) == TextAttribute.STRIKETHROUGH_ON) {
                        this.strikethrough = true;
                    }
                } else if (textAttribute.equals(TextAttribute.SIZE)) {
                    Object obj = attributedCharacterIterator.getAttributes().get(textAttribute);
                    if (obj instanceof Integer) {
                        setFont(getFont().deriveFont(getFont().getStyle(), ((Integer) obj).intValue()));
                    } else if (obj instanceof Float) {
                        setFont(getFont().deriveFont(getFont().getStyle(), ((Float) obj).floatValue()));
                    }
                } else if (textAttribute.equals(TextAttribute.FOREGROUND)) {
                    setColor((Color) attributedCharacterIterator.getAttributes().get(textAttribute));
                } else if (textAttribute.equals(TextAttribute.FAMILY)) {
                    Font font = getFont();
                    Map attributes = font.getAttributes();
                    attributes.put(TextAttribute.FAMILY, attributedCharacterIterator.getAttributes().get(textAttribute));
                    setFont(font.deriveFont(attributes));
                } else if (textAttribute.equals(TextAttribute.POSTURE)) {
                    Font font2 = getFont();
                    Map attributes2 = font2.getAttributes();
                    attributes2.put(TextAttribute.POSTURE, attributedCharacterIterator.getAttributes().get(textAttribute));
                    setFont(font2.deriveFont(attributes2));
                } else if (textAttribute.equals(TextAttribute.WEIGHT)) {
                    Font font3 = getFont();
                    Map attributes3 = font3.getAttributes();
                    attributes3.put(TextAttribute.WEIGHT, attributedCharacterIterator.getAttributes().get(textAttribute));
                    setFont(font3.deriveFont(attributes3));
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x01d8  */
    public void drawString(String str, float f, float f2) {
        boolean z;
        double width;
        Float f3;
        if (str.length() == 0) {
            return;
        }
        setFillPaint();
        if (this.onlyShapes) {
            drawGlyphVector(this.font.layoutGlyphVector(getFontRenderContext(), str.toCharArray(), 0, str.length(), 0), f, f2);
            return;
        }
        AffineTransform transform = getTransform();
        AffineTransform transform2 = getTransform();
        double d = f;
        double d2 = f2;
        transform2.translate(d, d2);
        transform2.concatenate(this.font.getTransform());
        setTransform(transform2);
        AffineTransform affineTransformNormalizeMatrix = normalizeMatrix();
        affineTransformNormalizeMatrix.concatenate(AffineTransform.getScaleInstance(1.0d, -1.0d));
        this.f98cb.beginText();
        this.f98cb.setFontAndSize(this.baseFont, this.fontSize);
        if (this.font.isItalic()) {
            float fontDescriptor = this.baseFont.getFontDescriptor(4, 1000.0f);
            float italicAngle = this.font.getItalicAngle();
            if (this.font.getFontName().equals(this.font.getName()) || (fontDescriptor == 0.0f && italicAngle == 0.0f)) {
                float f4 = italicAngle == 0.0f ? 10.0f : -italicAngle;
                if (fontDescriptor == 0.0f) {
                    AffineTransform affineTransform = new AffineTransform();
                    affineTransform.setTransform(1.0d, 0.0d, (float) Math.tan((((double) f4) * 3.141592653589793d) / 180.0d), 1.0d, 0.0d, 0.0d);
                    affineTransformNormalizeMatrix.concatenate(affineTransform);
                }
            }
        }
        double[] dArr = new double[6];
        affineTransformNormalizeMatrix.getMatrix(dArr);
        this.f98cb.setTextMatrix((float) dArr[0], (float) dArr[1], (float) dArr[2], (float) dArr[3], (float) dArr[4], (float) dArr[5]);
        Float f5 = (Float) this.font.getAttributes().get(TextAttribute.WIDTH);
        if (f5 == null) {
            f5 = TextAttribute.WIDTH_REGULAR;
        }
        if (!TextAttribute.WIDTH_REGULAR.equals(f5)) {
            this.f98cb.setHorizontalScaling(100.0f / f5.floatValue());
        }
        if (this.baseFont.getPostscriptFontName().toLowerCase().indexOf("bold") >= 0) {
            z = false;
        } else {
            Float f6 = (Float) this.font.getAttributes().get(TextAttribute.WEIGHT);
            if (f6 == null) {
                f6 = this.font.isBold() ? TextAttribute.WEIGHT_BOLD : TextAttribute.WEIGHT_REGULAR;
            }
            if (!this.font.isBold() || (f6.floatValue() < TextAttribute.WEIGHT_SEMIBOLD.floatValue() && !this.font.getFontName().equals(this.font.getName()))) {
                z = false;
            } else {
                float size2D = (this.font.getSize2D() * (f6.floatValue() - TextAttribute.WEIGHT_REGULAR.floatValue())) / 20.0f;
                if (this.realPaint instanceof Color) {
                    this.f98cb.setTextRenderingMode(2);
                    this.f98cb.setLineWidth(size2D);
                    Color color = this.realPaint;
                    int alpha = color.getAlpha();
                    if (alpha != this.currentStrokeGState) {
                        this.currentStrokeGState = alpha;
                        PdfGState pdfGState = this.strokeGState[alpha];
                        if (pdfGState == null) {
                            pdfGState = new PdfGState();
                            pdfGState.setStrokeOpacity(alpha / 255.0f);
                            this.strokeGState[alpha] = pdfGState;
                        }
                        this.f98cb.setGState(pdfGState);
                    }
                    this.f98cb.setColorStroke(prepareColor(color));
                    z = true;
                } else {
                    z = false;
                }
            }
        }
        double d3 = 0.0d;
        if (this.font.getSize2D() > 0.0f) {
            double size2D2 = 1000.0f / this.font.getSize2D();
            Font fontDeriveFont = this.font.deriveFont(AffineTransform.getScaleInstance(size2D2, size2D2));
            width = fontDeriveFont.getStringBounds(str, getFontRenderContext()).getWidth();
            if (fontDeriveFont.isTransformed()) {
                d3 = width / size2D2;
                width = d3;
            }
        } else {
            width = d3;
        }
        Object renderingHint = getRenderingHint(HyperLinkKey.KEY_INSTANCE);
        if (renderingHint == null || renderingHint.equals(HyperLinkKey.VALUE_HYPERLINKKEY_OFF)) {
            f3 = f5;
        } else {
            Float f7 = f5;
            double size2D3 = 1000.0f / this.font.getSize2D();
            Font fontDeriveFont2 = this.font.deriveFont(AffineTransform.getScaleInstance(size2D3, size2D3));
            double height = fontDeriveFont2.getStringBounds(str, getFontRenderContext()).getHeight();
            if (fontDeriveFont2.isTransformed()) {
                height /= size2D3;
            }
            double xtlm = this.f98cb.getXTLM();
            double ytlm = this.f98cb.getYTLM();
            f3 = f7;
            this.f98cb.setAction(new PdfAction(renderingHint.toString()), (float) xtlm, (float) ytlm, (float) (xtlm + width), (float) (ytlm + height));
        }
        if (str.length() > 1) {
            this.f98cb.setCharacterSpacing((((float) width) - this.baseFont.getWidthPoint(str, this.fontSize)) / (str.length() - 1));
        }
        this.f98cb.showText(str);
        if (str.length() > 1) {
            this.f98cb.setCharacterSpacing(0.0f);
        }
        if (!TextAttribute.WIDTH_REGULAR.equals(f3)) {
            this.f98cb.setHorizontalScaling(100.0f);
        }
        if (z) {
            this.f98cb.setTextRenderingMode(0);
        }
        this.f98cb.endText();
        setTransform(transform);
        if (this.underline) {
            double dAsPoints = asPoints(50, (int) this.fontSize);
            Stroke stroke = this.originalStroke;
            setStroke(new BasicStroke((float) dAsPoints));
            double d4 = (float) (d2 + (dAsPoints * 2.0d));
            draw(new Line2D.Double(d, d4, width + d, d4));
            setStroke(stroke);
        }
        if (this.strikethrough) {
            double d5 = 50;
            double dAsPoints2 = asPoints(d5, (int) this.fontSize);
            double dAsPoints3 = asPoints(350, (int) this.fontSize);
            Stroke stroke2 = this.originalStroke;
            setStroke(new BasicStroke((float) dAsPoints2));
            double dAsPoints4 = ((double) ((float) (d2 + asPoints(d5, (int) this.fontSize)))) - dAsPoints3;
            draw(new Line2D.Double(d, dAsPoints4, width + 
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0346: INVOKE 
                  (r32v0 'this' com.itextpdf.awt.PdfGraphics2D A[IMMUTABLE_TYPE, THIS])
                  (wrap java.awt.geom.Line2D$Double:0x0343: CONSTRUCTOR 
                  (r13v0 'd' double)
                  (r13v3 'dAsPoints4' double)
                  (wrap double:0x033e: ARITH (r13v2 'width' double) + (r24v0 double) A[WRAPPED])
                  (r13v3 'dAsPoints4' double)
                 A[WRAPPED] (LINE:575) call: java.awt.geom.Line2D.Double.<init>(double, double, double, double):void type: CONSTRUCTOR)
                 VIRTUAL call: com.itextpdf.awt.PdfGraphics2D.draw(java.awt.Shape):void A[MD:(java.awt.Shape):void (m)] (LINE:576) in method: com.itextpdf.awt.PdfGraphics2D.drawString(java.lang.String, float, float):void, file: classes.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r24v0 double
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 845
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.itextpdf.awt.PdfGraphics2D.drawString(java.lang.String, float, float):void");
        }

        public void drawString(AttributedCharacterIterator attributedCharacterIterator, int i, int i2) {
            drawString(attributedCharacterIterator, i, i2);
        }

        public void drawString(AttributedCharacterIterator attributedCharacterIterator, float f, float f2) {
            StringBuffer stringBuffer = new StringBuffer(attributedCharacterIterator.getEndIndex());
            char cFirst = attributedCharacterIterator.first();
            while (cFirst != 65535) {
                if (attributedCharacterIterator.getIndex() == attributedCharacterIterator.getRunStart()) {
                    if (stringBuffer.length() > 0) {
                        drawString(stringBuffer.toString(), f, f2);
                        f = (float) (((double) f) + getFontMetrics().getStringBounds(stringBuffer.toString(), this).getWidth());
                        stringBuffer.delete(0, stringBuffer.length());
                    }
                    doAttributes(attributedCharacterIterator);
                }
                stringBuffer.append(cFirst);
                cFirst = attributedCharacterIterator.next();
            }
            drawString(stringBuffer.toString(), f, f2);
            this.underline = false;
            this.strikethrough = false;
        }

        public void drawGlyphVector(GlyphVector glyphVector, float f, float f2) {
            fill(glyphVector.getOutline(f, f2));
        }

        public void fill(Shape shape) {
            followPath(shape, 1);
        }

        public boolean hit(Rectangle rectangle, Shape shape, boolean z) {
            if (z) {
                shape = this.stroke.createStrokedShape(shape);
            }
            Area area = new Area(this.transform.createTransformedShape(shape));
            Area area2 = this.clip;
            if (area2 != null) {
                area.intersect(area2);
            }
            return area.intersects(rectangle.x, rectangle.y, rectangle.width, rectangle.height);
        }

        public GraphicsConfiguration getDeviceConfiguration() {
            return getDG2().getDeviceConfiguration();
        }

        public void setComposite(Composite composite) {
            if (composite instanceof AlphaComposite) {
                AlphaComposite alphaComposite = (AlphaComposite) composite;
                if (alphaComposite.getRule() == 3) {
                    this.alpha = alphaComposite.getAlpha();
                    this.composite = alphaComposite;
                    Color color = this.realPaint;
                    if (color == null || !(color instanceof Color)) {
                        return;
                    }
                    Color color2 = color;
                    this.paint = new Color(color2.getRed(), color2.getGreen(), color2.getBlue(), (int) (color2.getAlpha() * this.alpha));
                    return;
                }
            }
            this.composite = composite;
            this.alpha = 1.0f;
        }

        public void setPaint(Paint paint) {
            if (paint == null) {
                return;
            }
            this.paint = paint;
            this.realPaint = paint;
            AlphaComposite alphaComposite = this.composite;
            if ((alphaComposite instanceof AlphaComposite) && (paint instanceof Color) && alphaComposite.getRule() == 3) {
                Color color = (Color) paint;
                this.paint = new Color(color.getRed(), color.getGreen(), color.getBlue(), (int) (color.getAlpha() * this.alpha));
                this.realPaint = paint;
            }
        }

        private Stroke transformStroke(Stroke stroke) {
            if (!(stroke instanceof BasicStroke)) {
                return stroke;
            }
            BasicStroke basicStroke = (BasicStroke) stroke;
            float fSqrt = (float) Math.sqrt(Math.abs(this.transform.getDeterminant()));
            float[] dashArray = basicStroke.getDashArray();
            if (dashArray != null) {
                for (int i = 0; i < dashArray.length; i++) {
                    dashArray[i] = dashArray[i] * fSqrt;
                }
            }
            return new BasicStroke(basicStroke.getLineWidth() * fSqrt, basicStroke.getEndCap(), basicStroke.getLineJoin(), basicStroke.getMiterLimit(), dashArray, basicStroke.getDashPhase() * fSqrt);
        }

        private void setStrokeDiff(Stroke stroke, Stroke stroke2) {
            if (stroke != stroke2 && (stroke instanceof BasicStroke)) {
                BasicStroke basicStroke = (BasicStroke) stroke;
                boolean z = stroke2 instanceof BasicStroke;
                BasicStroke basicStroke2 = z ? (BasicStroke) stroke2 : null;
                if (!z || basicStroke.getLineWidth() != basicStroke2.getLineWidth()) {
                    this.f98cb.setLineWidth(basicStroke.getLineWidth());
                }
                boolean z2 = true;
                if (!z || basicStroke.getEndCap() != basicStroke2.getEndCap()) {
                    int endCap = basicStroke.getEndCap();
                    if (endCap == 0) {
                        this.f98cb.setLineCap(0);
                    } else if (endCap == 2) {
                        this.f98cb.setLineCap(2);
                    } else {
                        this.f98cb.setLineCap(1);
                    }
                }
                if (!z || basicStroke.getLineJoin() != basicStroke2.getLineJoin()) {
                    int lineJoin = basicStroke.getLineJoin();
                    if (lineJoin == 0) {
                        this.f98cb.setLineJoin(0);
                    } else if (lineJoin == 2) {
                        this.f98cb.setLineJoin(2);
                    } else {
                        this.f98cb.setLineJoin(1);
                    }
                }
                if (!z || basicStroke.getMiterLimit() != basicStroke2.getMiterLimit()) {
                    this.f98cb.setMiterLimit(basicStroke.getMiterLimit());
                }
                if (z && (basicStroke.getDashArray() == null ? basicStroke2.getDashArray() == null : basicStroke.getDashPhase() == basicStroke2.getDashPhase() && Arrays.equals(basicStroke.getDashArray(), basicStroke2.getDashArray()))) {
                    z2 = false;
                }
                if (z2) {
                    float[] dashArray = basicStroke.getDashArray();
                    if (dashArray == null) {
                        this.f98cb.setLiteral("[]0 d\n");
                        return;
                    }
                    this.f98cb.setLiteral('[');
                    for (float f : dashArray) {
                        this.f98cb.setLiteral(f);
                        this.f98cb.setLiteral(TokenParser.f809SP);
                    }
                    this.f98cb.setLiteral(']');
                    this.f98cb.setLiteral(basicStroke.getDashPhase());
                    this.f98cb.setLiteral(" d\n");
                }
            }
        }

        public void setStroke(Stroke stroke) {
            this.originalStroke = stroke;
            this.stroke = transformStroke(stroke);
        }

        public void setRenderingHint(RenderingHints.Key key, Object obj) {
            if (obj != null) {
                this.rhints.put(key, obj);
            } else if (key instanceof HyperLinkKey) {
                this.rhints.put(key, HyperLinkKey.VALUE_HYPERLINKKEY_OFF);
            } else {
                this.rhints.remove(key);
            }
        }

        public Object getRenderingHint(RenderingHints.Key key) {
            return this.rhints.get(key);
        }

        public void setRenderingHints(Map<?, ?> map) {
            this.rhints.clear();
            this.rhints.putAll(map);
        }

        public void addRenderingHints(Map<?, ?> map) {
            this.rhints.putAll(map);
        }

        public RenderingHints getRenderingHints() {
            return this.rhints;
        }

        public void translate(int i, int i2) {
            translate(i, i2);
        }

        public void translate(double d, double d2) {
            this.transform.translate(d, d2);
        }

        public void rotate(double d) {
            this.transform.rotate(d);
        }

        public void rotate(double d, double d2, double d3) {
            this.transform.rotate(d, d2, d3);
        }

        public void scale(double d, double d2) {
            this.transform.scale(d, d2);
            this.stroke = transformStroke(this.originalStroke);
        }

        public void shear(double d, double d2) {
            this.transform.shear(d, d2);
        }

        public void transform(AffineTransform affineTransform) {
            this.transform.concatenate(affineTransform);
            this.stroke = transformStroke(this.originalStroke);
        }

        public void setTransform(AffineTransform affineTransform) {
            this.transform = new AffineTransform(affineTransform);
            this.stroke = transformStroke(this.originalStroke);
        }

        public AffineTransform getTransform() {
            return new AffineTransform(this.transform);
        }

        public Paint getPaint() {
            Paint paint = this.realPaint;
            return paint != null ? paint : this.paint;
        }

        public Composite getComposite() {
            return this.composite;
        }

        public void setBackground(Color color) {
            this.background = color;
        }

        public Color getBackground() {
            return this.background;
        }

        public Stroke getStroke() {
            return this.originalStroke;
        }

        public FontRenderContext getFontRenderContext() {
            return new FontRenderContext(new AffineTransform(), RenderingHints.VALUE_TEXT_ANTIALIAS_ON.equals(getRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING)), RenderingHints.VALUE_FRACTIONALMETRICS_ON.equals(getRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS)));
        }

        public Graphics create() {
            PdfGraphics2D pdfGraphics2D = new PdfGraphics2D();
            pdfGraphics2D.rhints.putAll(this.rhints);
            pdfGraphics2D.onlyShapes = this.onlyShapes;
            pdfGraphics2D.transform = new AffineTransform(this.transform);
            pdfGraphics2D.baseFonts = this.baseFonts;
            pdfGraphics2D.fontMapper = this.fontMapper;
            pdfGraphics2D.paint = this.paint;
            pdfGraphics2D.fillGState = this.fillGState;
            pdfGraphics2D.currentFillGState = this.currentFillGState;
            pdfGraphics2D.strokeGState = this.strokeGState;
            pdfGraphics2D.background = this.background;
            pdfGraphics2D.mediaTracker = this.mediaTracker;
            pdfGraphics2D.convertImagesToJPEG = this.convertImagesToJPEG;
            pdfGraphics2D.jpegQuality = this.jpegQuality;
            pdfGraphics2D.setFont(this.font);
            PdfContentByte duplicate = this.f98cb.getDuplicate();
            pdfGraphics2D.f98cb = duplicate;
            duplicate.saveState();
            pdfGraphics2D.width = this.width;
            pdfGraphics2D.height = this.height;
            pdfGraphics2D.followPath(new Area(new Rectangle2D.Float(0.0f, 0.0f, this.width, this.height)), 3);
            if (this.clip != null) {
                pdfGraphics2D.clip = new Area(this.clip);
            }
            pdfGraphics2D.composite = this.composite;
            pdfGraphics2D.stroke = this.stroke;
            pdfGraphics2D.originalStroke = this.originalStroke;
            BasicStroke basicStrokeTransformStroke = pdfGraphics2D.transformStroke(pdfGraphics2D.strokeOne);
            pdfGraphics2D.strokeOne = basicStrokeTransformStroke;
            pdfGraphics2D.oldStroke = basicStrokeTransformStroke;
            pdfGraphics2D.setStrokeDiff(basicStrokeTransformStroke, null);
            pdfGraphics2D.f98cb.saveState();
            Area area = pdfGraphics2D.clip;
            if (area != null) {
                pdfGraphics2D.followPath(area, 3);
            }
            pdfGraphics2D.kid = true;
            if (this.kids == null) {
                this.kids = new ArrayList<>();
            }
            this.kids.add(new Kid(this.f98cb.getInternalBuffer().size(), pdfGraphics2D));
            return pdfGraphics2D;
        }

        public PdfContentByte getContent() {
            return this.f98cb;
        }

        public Color getColor() {
            Color color = this.paint;
            if (color instanceof Color) {
                return color;
            }
            return Color.black;
        }

        public void setColor(Color color) {
            setPaint(color);
        }

        public Font getFont() {
            return this.font;
        }

        public void setFont(Font font) {
            if (font == null) {
                return;
            }
            if (this.onlyShapes) {
                this.font = font;
            } else {
                if (font == this.font) {
                    return;
                }
                this.font = font;
                this.fontSize = font.getSize2D();
                this.baseFont = getCachedBaseFont(font);
            }
        }

        private BaseFont getCachedBaseFont(Font font) {
            BaseFont baseFontAwtToPdf;
            synchronized (this.baseFonts) {
                baseFontAwtToPdf = this.baseFonts.get(font.getFontName());
                if (baseFontAwtToPdf == null) {
                    baseFontAwtToPdf = this.fontMapper.awtToPdf(font);
                    this.baseFonts.put(font.getFontName(), baseFontAwtToPdf);
                }
            }
            return baseFontAwtToPdf;
        }

        public FontMetrics getFontMetrics(Font font) {
            return getDG2().getFontMetrics(font);
        }

        public Rectangle getClipBounds() {
            if (this.clip == null) {
                return null;
            }
            return getClip().getBounds();
        }

        public void clipRect(int i, int i2, int i3, int i4) {
            clip(new Rectangle2D.Double(i, i2, i3, i4));
        }

        public void setClip(int i, int i2, int i3, int i4) {
            setClip(new Rectangle2D.Double(i, i2, i3, i4));
        }

        public void clip(Shape shape) {
            if (shape == null) {
                setClip(null);
                return;
            }
            Shape shapeCreateTransformedShape = this.transform.createTransformedShape(shape);
            Area area = this.clip;
            if (area == null) {
                this.clip = new Area(shapeCreateTransformedShape);
            } else {
                area.intersect(new Area(shapeCreateTransformedShape));
            }
            followPath(shapeCreateTransformedShape, 3);
        }

        public Shape getClip() {
            try {
                return this.transform.createInverse().createTransformedShape(this.clip);
            } catch (NoninvertibleTransformException unused) {
                return null;
            }
        }

        public void setClip(Shape shape) {
            this.f98cb.restoreState();
            this.f98cb.saveState();
            if (shape != null) {
                shape = this.transform.createTransformedShape(shape);
            }
            if (shape == null) {
                this.clip = null;
            } else {
                this.clip = new Area(shape);
                followPath(shape, 3);
            }
            this.paintStroke = null;
            this.paintFill = null;
            this.currentStrokeGState = -1;
            this.currentFillGState = -1;
            this.oldStroke = this.strokeOne;
        }

        public void drawLine(int i, int i2, int i3, int i4) {
            draw(new Line2D.Double(i, i2, i3, i4));
        }

        public void drawRect(int i, int i2, int i3, int i4) {
            draw(new Rectangle(i, i2, i3, i4));
        }

        public void fillRect(int i, int i2, int i3, int i4) {
            fill(new Rectangle(i, i2, i3, i4));
        }

        public void clearRect(int i, int i2, int i3, int i4) {
            Paint paint = this.paint;
            setPaint(this.background);
            fillRect(i, i2, i3, i4);
            setPaint(paint);
        }

        public void drawRoundRect(int i, int i2, int i3, int i4, int i5, int i6) {
            draw(new RoundRectangle2D.Double(i, i2, i3, i4, i5, i6));
        }

        public void fillRoundRect(int i, int i2, int i3, int i4, int i5, int i6) {
            fill(new RoundRectangle2D.Double(i, i2, i3, i4, i5, i6));
        }

        public void drawOval(int i, int i2, int i3, int i4) {
            draw(new Ellipse2D.Float(i, i2, i3, i4));
        }

        public void fillOval(int i, int i2, int i3, int i4) {
            fill(new Ellipse2D.Float(i, i2, i3, i4));
        }

        public void drawArc(int i, int i2, int i3, int i4, int i5, int i6) {
            draw(new Arc2D.Double(i, i2, i3, i4, i5, i6, 0));
        }

        public void fillArc(int i, int i2, int i3, int i4, int i5, int i6) {
            fill(new Arc2D.Double(i, i2, i3, i4, i5, i6, 2));
        }

        public void drawPolyline(int[] iArr, int[] iArr2, int i) {
            draw(new PolylineShape(iArr, iArr2, i));
        }

        public void drawPolygon(int[] iArr, int[] iArr2, int i) {
            draw(new Polygon(iArr, iArr2, i));
        }

        public void fillPolygon(int[] iArr, int[] iArr2, int i) {
            Polygon polygon = new Polygon();
            for (int i2 = 0; i2 < i; i2++) {
                polygon.addPoint(iArr[i2], iArr2[i2]);
            }
            fill(polygon);
        }

        public boolean drawImage(Image image, int i, int i2, ImageObserver imageObserver) {
            return drawImage(image, i, i2, (Color) null, imageObserver);
        }

        public boolean drawImage(Image image, int i, int i2, int i3, int i4, ImageObserver imageObserver) {
            return drawImage(image, i, i2, i3, i4, null, imageObserver);
        }

        public boolean drawImage(Image image, int i, int i2, Color color, ImageObserver imageObserver) {
            waitForImage(image);
            return drawImage(image, i, i2, image.getWidth(imageObserver), image.getHeight(imageObserver), color, imageObserver);
        }

        public boolean drawImage(Image image, int i, int i2, int i3, int i4, Color color, ImageObserver imageObserver) {
            waitForImage(image);
            double width = ((double) i3) / ((double) image.getWidth(imageObserver));
            double height = ((double) i4) / ((double) image.getHeight(imageObserver));
            AffineTransform translateInstance = AffineTransform.getTranslateInstance(i, i2);
            translateInstance.scale(width, height);
            return drawImage(image, (Image) null, translateInstance, color, imageObserver);
        }

        public boolean drawImage(Image image, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, ImageObserver imageObserver) {
            return drawImage(image, i, i2, i3, i4, i5, i6, i7, i8, null, imageObserver);
        }

        public boolean drawImage(Image image, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, Color color, ImageObserver imageObserver) {
            waitForImage(image);
            double d = i;
            double d2 = ((double) i3) - d;
            double d3 = i2;
            double d4 = ((double) i4) - d3;
            double d5 = i5;
            double d6 = ((double) i7) - d5;
            double d7 = i6;
            double d8 = ((double) i8) - d7;
            if (d2 != 0.0d && d4 != 0.0d && d6 != 0.0d && d8 != 0.0d) {
                double d9 = d2 / d6;
                double d10 = d4 / d8;
                AffineTransform translateInstance = AffineTransform.getTranslateInstance(d - (d5 * d9), d3 - (d7 * d10));
                translateInstance.scale(d9, d10);
                BufferedImage bufferedImage = new BufferedImage(image.getWidth(imageObserver), image.getHeight(imageObserver), 12);
                Graphics graphics = bufferedImage.getGraphics();
                graphics.fillRect(i5, i6, (int) d6, (int) d8);
                drawImage(image, (Image) bufferedImage, translateInstance, (Color) null, imageObserver);
                graphics.dispose();
            }
            return true;
        }

        public void dispose() {
            if (this.kid || this.disposeCalled) {
                return;
            }
            this.disposeCalled = true;
            this.f98cb.restoreState();
            this.f98cb.restoreState();
            Graphics2D graphics2D = this.dg2;
            if (graphics2D != null) {
                graphics2D.dispose();
                this.dg2 = null;
            }
            if (this.kids != null) {
                ByteBuffer byteBuffer = new ByteBuffer();
                internalDispose(byteBuffer);
                ByteBuffer internalBuffer = this.f98cb.getInternalBuffer();
                internalBuffer.reset();
                internalBuffer.append(byteBuffer);
            }
        }

        private void internalDispose(ByteBuffer byteBuffer) {
            ByteBuffer internalBuffer = this.f98cb.getInternalBuffer();
            ArrayList<Kid> arrayList = this.kids;
            int i = 0;
            if (arrayList != null) {
                for (Kid kid : arrayList) {
                    int i2 = kid.pos;
                    PdfGraphics2D pdfGraphics2D = kid.graphics;
                    pdfGraphics2D.f98cb.restoreState();
                    pdfGraphics2D.f98cb.restoreState();
                    byteBuffer.append(internalBuffer.getBuffer(), i, i2 - i);
                    Graphics2D graphics2D = pdfGraphics2D.dg2;
                    if (graphics2D != null) {
                        graphics2D.dispose();
                        pdfGraphics2D.dg2 = null;
                    }
                    pdfGraphics2D.internalDispose(byteBuffer);
                    i = i2;
                }
            }
            byteBuffer.append(internalBuffer.getBuffer(), i, internalBuffer.size() - i);
        }

        private void followPath(Shape shape, int i) {
            PathIterator pathIterator;
            int i2;
            if (shape == null) {
                return;
            }
            if (i == 2) {
                Stroke stroke = this.stroke;
                if (!(stroke instanceof BasicStroke)) {
                    followPath(stroke.createStrokedShape(shape), 1);
                    return;
                }
            }
            if (i == 2) {
                setStrokeDiff(this.stroke, this.oldStroke);
                this.oldStroke = this.stroke;
                setStrokePaint();
            } else if (i == 1) {
                setFillPaint();
            }
            if (i == 3) {
                pathIterator = shape.getPathIterator(IDENTITY);
            } else {
                pathIterator = shape.getPathIterator(this.transform);
            }
            float[] fArr = new float[6];
            double[] dArr = new double[6];
            int i3 = 0;
            while (!pathIterator.isDone()) {
                i3++;
                int iCurrentSegment = pathIterator.currentSegment(dArr);
                if (iCurrentSegment == 4) {
                    i2 = 0;
                } else if (iCurrentSegment == 2) {
                    i2 = 2;
                } else {
                    i2 = iCurrentSegment == 3 ? 3 : 1;
                }
                for (int i4 = 0; i4 < i2 * 2; i4++) {
                    fArr[i4] = (float) dArr[i4];
                }
                normalizeY(fArr);
                if (iCurrentSegment == 0) {
                    this.f98cb.moveTo(fArr[0], fArr[1]);
                } else if (iCurrentSegment == 1) {
                    this.f98cb.lineTo(fArr[0], fArr[1]);
                } else if (iCurrentSegment == 2) {
                    this.f98cb.curveTo(fArr[0], fArr[1], fArr[2], fArr[3]);
                } else if (iCurrentSegment == 3) {
                    this.f98cb.curveTo(fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5]);
                } else if (iCurrentSegment == 4) {
                    this.f98cb.closePath();
                }
                pathIterator.next();
            }
            if (i == 1) {
                if (i3 > 0) {
                    if (pathIterator.getWindingRule() == 0) {
                        this.f98cb.eoFill();
                        return;
                    } else {
                        this.f98cb.fill();
                        return;
                    }
                }
                return;
            }
            if (i == 2) {
                if (i3 > 0) {
                    this.f98cb.stroke();
                }
            } else {
                if (i3 == 0) {
                    this.f98cb.rectangle(0.0f, 0.0f, 0.0f, 0.0f);
                }
                if (pathIterator.getWindingRule() == 0) {
                    this.f98cb.eoClip();
                } else {
                    this.f98cb.clip();
                }
                this.f98cb.newPath();
            }
        }

        private float normalizeY(float f) {
            return this.height - f;
        }

        private void normalizeY(float[] fArr) {
            fArr[1] = normalizeY(fArr[1]);
            fArr[3] = normalizeY(fArr[3]);
            fArr[5] = normalizeY(fArr[5]);
        }

        protected AffineTransform normalizeMatrix() {
            double[] dArr = new double[6];
            AffineTransform.getTranslateInstance(0.0d, 0.0d).getMatrix(dArr);
            dArr[3] = -1.0d;
            dArr[5] = this.height;
            AffineTransform affineTransform = new AffineTransform(dArr);
            affineTransform.concatenate(this.transform);
            return affineTransform;
        }

        private boolean drawImage(Image image, Image image2, AffineTransform affineTransform, Color color, ImageObserver imageObserver) {
            AffineTransform affineTransform2;
            com.itextpdf.text.Image image3;
            if (affineTransform == null) {
                affineTransform2 = new AffineTransform();
            } else {
                affineTransform2 = new AffineTransform(affineTransform);
            }
            affineTransform2.translate(0.0d, image.getHeight(imageObserver));
            affineTransform2.scale(image.getWidth(imageObserver), image.getHeight(imageObserver));
            AffineTransform affineTransformNormalizeMatrix = normalizeMatrix();
            AffineTransform scaleInstance = AffineTransform.getScaleInstance(1.0d, -1.0d);
            affineTransformNormalizeMatrix.concatenate(affineTransform2);
            affineTransformNormalizeMatrix.concatenate(scaleInstance);
            double[] dArr = new double[6];
            affineTransformNormalizeMatrix.getMatrix(dArr);
            if (this.currentFillGState != 255) {
                PdfGState pdfGState = this.fillGState[255];
                if (pdfGState == null) {
                    pdfGState = new PdfGState();
                    pdfGState.setFillOpacity(1.0f);
                    this.fillGState[255] = pdfGState;
                }
                this.f98cb.setGState(pdfGState);
            }
            try {
                if (!this.convertImagesToJPEG) {
                    image3 = com.itextpdf.text.Image.getInstance(image, color);
                } else {
                    BufferedImage bufferedImage = new BufferedImage(image.getWidth((ImageObserver) null), image.getHeight((ImageObserver) null), 1);
                    Graphics2D graphics2DCreateGraphics = bufferedImage.createGraphics();
                    graphics2DCreateGraphics.drawImage(image, 0, 0, image.getWidth((ImageObserver) null), image.getHeight((ImageObserver) null), (ImageObserver) null);
                    graphics2DCreateGraphics.dispose();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    JPEGImageWriteParam jPEGImageWriteParam = new JPEGImageWriteParam(Locale.getDefault());
                    jPEGImageWriteParam.setCompressionMode(2);
                    jPEGImageWriteParam.setCompressionQuality(this.jpegQuality);
                    ImageWriter imageWriter = (ImageWriter) ImageIO.getImageWritersByFormatName("jpg").next();
                    ImageOutputStream imageOutputStreamCreateImageOutputStream = ImageIO.createImageOutputStream(byteArrayOutputStream);
                    imageWriter.setOutput(imageOutputStreamCreateImageOutputStream);
                    imageWriter.write((IIOMetadata) null, new IIOImage(bufferedImage, (List) null, (IIOMetadata) null), jPEGImageWriteParam);
                    imageWriter.dispose();
                    imageOutputStreamCreateImageOutputStream.close();
                    bufferedImage.flush();
                    image3 = com.itextpdf.text.Image.getInstance(byteArrayOutputStream.toByteArray());
                }
                com.itextpdf.text.Image image4 = image3;
                if (image2 != null) {
                    com.itextpdf.text.Image image5 = com.itextpdf.text.Image.getInstance(image2, (Color) null, true);
                    image5.makeMask();
                    image5.setInverted(true);
                    image4.setImageMask(image5);
                }
                this.f98cb.addImage(image4, (float) dArr[0], (float) dArr[1], (float) dArr[2], (float) dArr[3], (float) dArr[4], (float) dArr[5]);
                Object renderingHint = getRenderingHint(HyperLinkKey.KEY_INSTANCE);
                if (renderingHint != null && !renderingHint.equals(HyperLinkKey.VALUE_HYPERLINKKEY_OFF)) {
                    this.f98cb.setAction(new PdfAction(renderingHint.toString()), (float) dArr[4], (float) dArr[5], (float) (dArr[0] + dArr[4]), (float) (dArr[3] + dArr[5]));
                }
                int i = this.currentFillGState;
                if (i >= 0 && i != 255) {
                    this.f98cb.setGState(this.fillGState[i]);
                }
                return true;
            } catch (Exception e) {
                throw new IllegalArgumentException(e);
            }
        }

        private boolean checkNewPaint(Paint paint) {
            Paint paint2 = this.paint;
            if (paint2 == paint) {
                return false;
            }
            return ((paint2 instanceof Color) && paint2.equals(paint)) ? false : true;
        }

        private void setFillPaint() {
            if (checkNewPaint(this.paintFill)) {
                this.paintFill = this.paint;
                setPaint(false, 0.0d, 0.0d, true);
            }
        }

        private void setStrokePaint() {
            if (checkNewPaint(this.paintStroke)) {
                this.paintStroke = this.paint;
                setPaint(false, 0.0d, 0.0d, false);
            }
        }

        public static BaseColor prepareColor(Color color) {
            if (color.getColorSpace().getType() == 9) {
                float[] colorComponents = color.getColorComponents((float[]) null);
                return new CMYKColor(colorComponents[0], colorComponents[1], colorComponents[2], colorComponents[3]);
            }
            return new BaseColor(color.getRGB());
        }

        private void setPaint(boolean z, double d, double d2, boolean z2) {
            Color color;
            Color color2 = this.paint;
            if (color2 instanceof Color) {
                Color color3 = color2;
                int alpha = color3.getAlpha();
                if (z2) {
                    if (alpha != this.currentFillGState) {
                        this.currentFillGState = alpha;
                        PdfGState pdfGState = this.fillGState[alpha];
                        if (pdfGState == null) {
                            pdfGState = new PdfGState();
                            pdfGState.setFillOpacity(alpha / 255.0f);
                            this.fillGState[alpha] = pdfGState;
                        }
                        this.f98cb.setGState(pdfGState);
                    }
                    this.f98cb.setColorFill(prepareColor(color3));
                    return;
                }
                if (alpha != this.currentStrokeGState) {
                    this.currentStrokeGState = alpha;
                    PdfGState pdfGState2 = this.strokeGState[alpha];
                    if (pdfGState2 == null) {
                        pdfGState2 = new PdfGState();
                        pdfGState2.setStrokeOpacity(alpha / 255.0f);
                        this.strokeGState[alpha] = pdfGState2;
                    }
                    this.f98cb.setGState(pdfGState2);
                }
                this.f98cb.setColorStroke(prepareColor(color3));
                return;
            }
            if (color2 instanceof GradientPaint) {
                GradientPaint gradientPaint = (GradientPaint) color2;
                Point2D point1 = gradientPaint.getPoint1();
                this.transform.transform(point1, point1);
                Point2D point2 = gradientPaint.getPoint2();
                this.transform.transform(point2, point2);
                PdfShadingPattern pdfShadingPattern = new PdfShadingPattern(PdfShading.simpleAxial(this.f98cb.getPdfWriter(), (float) point1.getX(), normalizeY((float) point1.getY()), (float) point2.getX(), normalizeY((float) point2.getY()), new BaseColor(gradientPaint.getColor1().getRGB()), new BaseColor(gradientPaint.getColor2().getRGB())));
                if (z2) {
                    this.f98cb.setShadingFill(pdfShadingPattern);
                    return;
                } else {
                    this.f98cb.setShadingStroke(pdfShadingPattern);
                    return;
                }
            }
            int i = 5;
            if (color2 instanceof TexturePaint) {
                try {
                    TexturePaint texturePaint = (TexturePaint) color2;
                    BufferedImage image = texturePaint.getImage();
                    Rectangle2D anchorRect = texturePaint.getAnchorRect();
                    com.itextpdf.text.Image image2 = com.itextpdf.text.Image.getInstance((Image) image, (Color) null);
                    PdfPatternPainter pdfPatternPainterCreatePattern = this.f98cb.createPattern(image2.getWidth(), image2.getHeight());
                    AffineTransform affineTransformNormalizeMatrix = normalizeMatrix();
                    affineTransformNormalizeMatrix.translate(anchorRect.getX(), anchorRect.getY());
                    affineTransformNormalizeMatrix.scale(anchorRect.getWidth() / ((double) image2.getWidth()), (-anchorRect.getHeight()) / ((double) image2.getHeight()));
                    double[] dArr = new double[6];
                    affineTransformNormalizeMatrix.getMatrix(dArr);
                    pdfPatternPainterCreatePattern.setPatternMatrix((float) dArr[0], (float) dArr[1], (float) dArr[2], (float) dArr[3], (float) dArr[4], (float) dArr[5]);
                    image2.setAbsolutePosition(0.0f, 0.0f);
                    pdfPatternPainterCreatePattern.addImage(image2);
                    if (z2) {
                        this.f98cb.setPatternFill(pdfPatternPainterCreatePattern);
                    } else {
                        this.f98cb.setPatternStroke(pdfPatternPainterCreatePattern);
                    }
                    return;
                } catch (Exception unused) {
                    if (z2) {
                        this.f98cb.setColorFill(BaseColor.GRAY);
                        return;
                    } else {
                        this.f98cb.setColorStroke(BaseColor.GRAY);
                        return;
                    }
                }
            }
            try {
                if (color2.getTransparency() != 1) {
                    i = 6;
                }
                BufferedImage bufferedImage = new BufferedImage((int) this.width, (int) this.height, i);
                Graphics2D graphics = bufferedImage.getGraphics();
                graphics.transform(this.transform);
                Shape shapeCreateTransformedShape = this.transform.createInverse().createTransformedShape(new Rectangle2D.Double(0.0d, 0.0d, bufferedImage.getWidth(), bufferedImage.getHeight()));
                graphics.setPaint(this.paint);
                graphics.fill(shapeCreateTransformedShape);
                if (z) {
                    AffineTransform affineTransform = new AffineTransform();
                    affineTransform.scale(1.0d, -1.0d);
                    affineTransform.translate(-d, -d2);
                    color = null;
                    graphics.drawImage(bufferedImage, affineTransform, (ImageObserver) null);
                } else {
                    color = null;
                }
                graphics.dispose();
                com.itextpdf.text.Image image3 = com.itextpdf.text.Image.getInstance((Image) bufferedImage, color);
                PdfPatternPainter pdfPatternPainterCreatePattern2 = this.f98cb.createPattern(this.width, this.height);
                image3.setAbsolutePosition(0.0f, 0.0f);
                pdfPatternPainterCreatePattern2.addImage(image3);
                if (z2) {
                    this.f98cb.setPatternFill(pdfPatternPainterCreatePattern2);
                } else {
                    this.f98cb.setPatternStroke(pdfPatternPainterCreatePattern2);
                }
            } catch (Exception unused2) {
                if (z2) {
                    this.f98cb.setColorFill(BaseColor.GRAY);
                } else {
                    this.f98cb.setColorStroke(BaseColor.GRAY);
                }
            }
        }

        private synchronized void waitForImage(Image image) {
            if (this.mediaTracker == null) {
                this.mediaTracker = new MediaTracker(new FakeComponent());
            }
            this.mediaTracker.addImage(image, 0);
            try {
                this.mediaTracker.waitForID(0);
            } catch (InterruptedException unused) {
            }
            this.mediaTracker.removeImage(image);
        }

        private static class FakeComponent extends Component {
            private static final long serialVersionUID = 6450197945596086638L;

            private FakeComponent() {
            }
        }

        public static class HyperLinkKey extends RenderingHints.Key {
            public static final HyperLinkKey KEY_INSTANCE = new HyperLinkKey(9999);
            public static final Object VALUE_HYPERLINKKEY_OFF = LatexConstant.Num_0;

            public boolean isCompatibleValue(Object obj) {
                return true;
            }

            public String toString() {
                return "HyperLinkKey";
            }

            protected HyperLinkKey(int i) {
                super(i);
            }
        }
    }
