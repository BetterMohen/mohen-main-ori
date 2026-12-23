package com.itextpdf.text.pdf;

import com.itextpdf.text.Chunk;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.List;
import com.itextpdf.text.ListBody;
import com.itextpdf.text.ListItem;
import com.itextpdf.text.ListLabel;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.error_messages.MessageLocalization;
import com.itextpdf.text.log.Logger;
import com.itextpdf.text.log.LoggerFactory;
import com.itextpdf.text.pdf.draw.DrawInterface;
import com.itextpdf.text.pdf.interfaces.IAccessibleElement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Stack;

/* JADX INFO: loaded from: classes.dex */
public class ColumnText {
    public static final int AR_COMPOSEDTASHKEEL = 4;
    public static final int AR_LIG = 8;
    public static final int AR_NOVOWEL = 1;
    public static final int DIGITS_AN2EN = 64;
    public static final int DIGITS_EN2AN = 32;
    public static final int DIGITS_EN2AN_INIT_AL = 128;
    public static final int DIGITS_EN2AN_INIT_LR = 96;
    public static final int DIGIT_TYPE_AN = 0;
    public static final int DIGIT_TYPE_AN_EXTENDED = 256;
    public static final float GLOBAL_SPACE_CHAR_RATIO = 0.0f;
    protected static final int LINE_STATUS_NOLINE = 2;
    protected static final int LINE_STATUS_OFFLIMITS = 1;
    protected static final int LINE_STATUS_OK = 0;
    public static final int NO_MORE_COLUMN = 2;
    public static final int NO_MORE_TEXT = 1;
    public static final int START_COLUMN = 0;
    protected BidiLine bidiLine;
    protected PdfContentByte canvas;
    protected PdfContentByte[] canvases;
    protected ColumnText compositeColumn;
    protected LinkedList<Element> compositeElements;
    protected float descender;
    private float filledWidth;
    private float firstLineY;
    protected boolean isWordSplit;
    protected float lastX;
    protected ArrayList<float[]> leftWall;
    protected float leftX;
    protected int lineStatus;
    private int linesWritten;
    protected float maxY;
    protected float minY;
    protected ArrayList<float[]> rightWall;
    protected float rightX;
    protected Phrase waitPhrase;
    protected float yLine;
    private final Logger LOGGER = LoggerFactory.getLogger((Class<?>) ColumnText.class);
    protected int runDirection = 0;
    protected int alignment = 0;
    protected float currentLeading = 16.0f;
    protected float fixedLeading = 16.0f;
    protected float multipliedLeading = 0.0f;
    protected float indent = 0.0f;
    protected float followingIndent = 0.0f;
    protected float rightIndent = 0.0f;
    protected float extraParagraphSpace = 0.0f;
    protected float rectangularWidth = -1.0f;
    protected boolean rectangularMode = false;
    private float spaceCharRatio = 0.0f;
    private boolean lastWasNewline = true;
    private boolean repeatFirstLineIndent = true;
    private boolean firstLineYDone = false;
    private int arabicOptions = 0;
    protected boolean composite = false;
    protected int listIdx = 0;
    protected int rowIdx = 0;
    private int splittedRow = -2;
    private boolean useAscender = false;
    private boolean adjustFirstLine = true;
    private boolean inheritGraphicState = false;
    private boolean ignoreSpacingBefore = true;

    public static boolean hasMoreText(int i) {
        return (i & 1) == 0;
    }

    public ColumnText(PdfContentByte pdfContentByte) {
        this.canvas = pdfContentByte;
    }

    public static ColumnText duplicate(ColumnText columnText) {
        ColumnText columnText2 = new ColumnText(null);
        columnText2.setACopy(columnText);
        return columnText2;
    }

    public ColumnText setACopy(ColumnText columnText) {
        if (columnText != null) {
            setSimpleVars(columnText);
            if (columnText.bidiLine != null) {
                this.bidiLine = new BidiLine(columnText.bidiLine);
            }
        }
        return this;
    }

    protected void setSimpleVars(ColumnText columnText) {
        this.maxY = columnText.maxY;
        this.minY = columnText.minY;
        this.alignment = columnText.alignment;
        this.leftWall = null;
        if (columnText.leftWall != null) {
            this.leftWall = new ArrayList<>(columnText.leftWall);
        }
        this.rightWall = null;
        if (columnText.rightWall != null) {
            this.rightWall = new ArrayList<>(columnText.rightWall);
        }
        this.yLine = columnText.yLine;
        this.currentLeading = columnText.currentLeading;
        this.fixedLeading = columnText.fixedLeading;
        this.multipliedLeading = columnText.multipliedLeading;
        this.canvas = columnText.canvas;
        this.canvases = columnText.canvases;
        this.lineStatus = columnText.lineStatus;
        this.indent = columnText.indent;
        this.followingIndent = columnText.followingIndent;
        this.rightIndent = columnText.rightIndent;
        this.extraParagraphSpace = columnText.extraParagraphSpace;
        this.rectangularWidth = columnText.rectangularWidth;
        this.rectangularMode = columnText.rectangularMode;
        this.spaceCharRatio = columnText.spaceCharRatio;
        this.lastWasNewline = columnText.lastWasNewline;
        this.repeatFirstLineIndent = columnText.repeatFirstLineIndent;
        this.linesWritten = columnText.linesWritten;
        this.arabicOptions = columnText.arabicOptions;
        this.runDirection = columnText.runDirection;
        this.descender = columnText.descender;
        this.composite = columnText.composite;
        this.splittedRow = columnText.splittedRow;
        if (columnText.composite) {
            this.compositeElements = new LinkedList<>();
            for (Element element : columnText.compositeElements) {
                if (element instanceof PdfPTable) {
                    this.compositeElements.add(new PdfPTable((PdfPTable) element));
                } else {
                    this.compositeElements.add(element);
                }
            }
            ColumnText columnText2 = columnText.compositeColumn;
            if (columnText2 != null) {
                this.compositeColumn = duplicate(columnText2);
            }
        }
        this.listIdx = columnText.listIdx;
        this.rowIdx = columnText.rowIdx;
        this.firstLineY = columnText.firstLineY;
        this.leftX = columnText.leftX;
        this.rightX = columnText.rightX;
        this.firstLineYDone = columnText.firstLineYDone;
        this.waitPhrase = columnText.waitPhrase;
        this.useAscender = columnText.useAscender;
        this.filledWidth = columnText.filledWidth;
        this.adjustFirstLine = columnText.adjustFirstLine;
        this.inheritGraphicState = columnText.inheritGraphicState;
        this.ignoreSpacingBefore = columnText.ignoreSpacingBefore;
    }

    private void addWaitingPhrase() {
        if (this.bidiLine != null || this.waitPhrase == null) {
            return;
        }
        this.bidiLine = new BidiLine();
        Iterator<Chunk> it = this.waitPhrase.getChunks().iterator();
        while (it.hasNext()) {
            this.bidiLine.addChunk(new PdfChunk(it.next(), null, this.waitPhrase.getTabSettings()));
        }
        this.waitPhrase = null;
    }

    public void addText(Phrase phrase) {
        if (phrase == null || this.composite) {
            return;
        }
        addWaitingPhrase();
        if (this.bidiLine == null) {
            this.waitPhrase = phrase;
            return;
        }
        Iterator<Chunk> it = phrase.getChunks().iterator();
        while (it.hasNext()) {
            this.bidiLine.addChunk(new PdfChunk(it.next(), null, phrase.getTabSettings()));
        }
    }

    public void setText(Phrase phrase) {
        this.bidiLine = null;
        this.composite = false;
        this.compositeColumn = null;
        this.compositeElements = null;
        this.listIdx = 0;
        this.rowIdx = 0;
        this.splittedRow = -1;
        this.waitPhrase = phrase;
    }

    public void addText(Chunk chunk) {
        if (chunk == null || this.composite) {
            return;
        }
        addText(new Phrase(chunk));
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f9  */
    public void addElement(Element element) {
        Paragraph paragraph;
        if (element == null) {
            return;
        }
        if (element instanceof Image) {
            Image image = (Image) element;
            PdfPTable pdfPTable = new PdfPTable(1);
            float widthPercentage = image.getWidthPercentage();
            if (widthPercentage == 0.0f) {
                pdfPTable.setTotalWidth(image.getScaledWidth());
                pdfPTable.setLockedWidth(true);
            } else {
                pdfPTable.setWidthPercentage(widthPercentage);
            }
            pdfPTable.setSpacingAfter(image.getSpacingAfter());
            pdfPTable.setSpacingBefore(image.getSpacingBefore());
            int alignment = image.getAlignment();
            if (alignment == 0) {
                pdfPTable.setHorizontalAlignment(0);
            } else if (alignment == 2) {
                pdfPTable.setHorizontalAlignment(2);
            } else {
                pdfPTable.setHorizontalAlignment(1);
            }
            PdfPCell pdfPCell = new PdfPCell(image, true);
            pdfPCell.setPadding(0.0f);
            pdfPCell.setBorder(image.getBorder());
            pdfPCell.setBorderColor(image.getBorderColor());
            pdfPCell.setBorderWidth(image.getBorderWidth());
            pdfPCell.setBackgroundColor(image.getBackgroundColor());
            pdfPTable.addCell(pdfPCell);
            element = pdfPTable;
        }
        if (element.type() == 10) {
            paragraph = new Paragraph((Chunk) element);
        } else {
            if (element.type() == 11) {
                paragraph = new Paragraph((Phrase) element);
            } else if (element.type() == 23) {
                ((PdfPTable) element).init();
            }
            if (element.type() == 12 && element.type() != 14 && element.type() != 23 && element.type() != 55 && element.type() != 37) {
                throw new IllegalArgumentException(MessageLocalization.getComposedMessage("element.not.allowed", new Object[0]));
            }
            if (!this.composite) {
                this.composite = true;
                this.compositeElements = new LinkedList<>();
                this.bidiLine = null;
                this.waitPhrase = null;
            }
            if (element.type() == 12) {
                this.compositeElements.addAll(((Paragraph) element).breakUp());
            } else {
                this.compositeElements.add(element);
            }
        }
        element = paragraph;
        if (element.type() == 12) {
        }
        if (!this.composite) {
            this.composite = true;
            this.compositeElements = new LinkedList<>();
            this.bidiLine = null;
            this.waitPhrase = null;
        }
        if (element.type() == 12) {
            this.compositeElements.addAll(((Paragraph) element).breakUp());
        } else {
            this.compositeElements.add(element);
        }
    }

    public static boolean isAllowedElement(Element element) {
        int iType = element.type();
        return iType == 10 || iType == 11 || iType == 37 || iType == 12 || iType == 14 || iType == 55 || iType == 23 || (element instanceof Image);
    }

    protected ArrayList<float[]> convertColumn(float[] fArr) {
        if (fArr.length < 4) {
            throw new RuntimeException(MessageLocalization.getComposedMessage("no.valid.column.line.found", new Object[0]));
        }
        ArrayList<float[]> arrayList = new ArrayList<>();
        int i = 0;
        while (i < fArr.length - 2) {
            float f = fArr[i];
            float f2 = fArr[i + 1];
            int i2 = i + 2;
            float f3 = fArr[i2];
            float f4 = fArr[i + 3];
            if (f2 != f4) {
                float f5 = (f - f3) / (f2 - f4);
                float[] fArr2 = {Math.min(f2, f4), Math.max(f2, f4), f5, f - (f5 * f2)};
                arrayList.add(fArr2);
                this.maxY = Math.max(this.maxY, fArr2[1]);
                this.minY = Math.min(this.minY, fArr2[0]);
            }
            i = i2;
        }
        if (arrayList.isEmpty()) {
            throw new RuntimeException(MessageLocalization.getComposedMessage("no.valid.column.line.found", new Object[0]));
        }
        return arrayList;
    }

    protected float findLimitsPoint(ArrayList<float[]> arrayList) {
        this.lineStatus = 0;
        float f = this.yLine;
        if (f < this.minY || f > this.maxY) {
            this.lineStatus = 1;
            return 0.0f;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            float[] fArr = arrayList.get(i);
            float f2 = this.yLine;
            if (f2 >= fArr[0] && f2 <= fArr[1]) {
                return (fArr[2] * f2) + fArr[3];
            }
        }
        this.lineStatus = 2;
        return 0.0f;
    }

    protected float[] findLimitsOneLine() {
        float fFindLimitsPoint = findLimitsPoint(this.leftWall);
        int i = this.lineStatus;
        if (i == 1 || i == 2) {
            return null;
        }
        float fFindLimitsPoint2 = findLimitsPoint(this.rightWall);
        if (this.lineStatus == 2) {
            return null;
        }
        return new float[]{fFindLimitsPoint, fFindLimitsPoint2};
    }

    protected float[] findLimitsTwoLines() {
        boolean z = false;
        while (true) {
            if (z && this.currentLeading == 0.0f) {
                return null;
            }
            float[] fArrFindLimitsOneLine = findLimitsOneLine();
            int i = this.lineStatus;
            if (i == 1) {
                return null;
            }
            this.yLine -= this.currentLeading;
            if (i != 2) {
                float[] fArrFindLimitsOneLine2 = findLimitsOneLine();
                int i2 = this.lineStatus;
                if (i2 == 1) {
                    return null;
                }
                if (i2 == 2) {
                    this.yLine -= this.currentLeading;
                } else if (fArrFindLimitsOneLine[0] < fArrFindLimitsOneLine2[1] && fArrFindLimitsOneLine2[0] < fArrFindLimitsOneLine[1]) {
                    return new float[]{fArrFindLimitsOneLine[0], fArrFindLimitsOneLine[1], fArrFindLimitsOneLine2[0], fArrFindLimitsOneLine2[1]};
                }
            }
            z = true;
        }
    }

    public void setColumns(float[] fArr, float[] fArr2) {
        this.maxY = -1.0E21f;
        this.minY = 1.0E21f;
        setYLine(Math.max(fArr[1], fArr[fArr.length - 1]));
        this.rightWall = convertColumn(fArr2);
        this.leftWall = convertColumn(fArr);
        this.rectangularWidth = -1.0f;
        this.rectangularMode = false;
    }

    public void setSimpleColumn(Phrase phrase, float f, float f2, float f3, float f4, float f5, int i) {
        addText(phrase);
        setSimpleColumn(f, f2, f3, f4, f5, i);
    }

    public void setSimpleColumn(float f, float f2, float f3, float f4, float f5, int i) {
        setLeading(f5);
        this.alignment = i;
        setSimpleColumn(f, f2, f3, f4);
    }

    public void setSimpleColumn(float f, float f2, float f3, float f4) {
        this.leftX = Math.min(f, f3);
        this.maxY = Math.max(f2, f4);
        this.minY = Math.min(f2, f4);
        float fMax = Math.max(f, f3);
        this.rightX = fMax;
        this.yLine = this.maxY;
        float f5 = fMax - this.leftX;
        this.rectangularWidth = f5;
        if (f5 < 0.0f) {
            this.rectangularWidth = 0.0f;
        }
        this.rectangularMode = true;
    }

    public void setSimpleColumn(Rectangle rectangle) {
        setSimpleColumn(rectangle.getLeft(), rectangle.getBottom(), rectangle.getRight(), rectangle.getTop());
    }

    public void setLeading(float f) {
        this.fixedLeading = f;
        this.multipliedLeading = 0.0f;
    }

    public void setLeading(float f, float f2) {
        this.fixedLeading = f;
        this.multipliedLeading = f2;
    }

    public float getLeading() {
        return this.fixedLeading;
    }

    public float getMultipliedLeading() {
        return this.multipliedLeading;
    }

    public void setYLine(float f) {
        this.yLine = f;
    }

    public float getYLine() {
        return this.yLine;
    }

    public int getRowsDrawn() {
        return this.rowIdx;
    }

    public void setAlignment(int i) {
        this.alignment = i;
    }

    public int getAlignment() {
        return this.alignment;
    }

    public void setIndent(float f) {
        setIndent(f, true);
    }

    public void setIndent(float f, boolean z) {
        this.indent = f;
        this.lastWasNewline = true;
        this.repeatFirstLineIndent = z;
    }

    public float getIndent() {
        return this.indent;
    }

    public void setFollowingIndent(float f) {
        this.followingIndent = f;
        this.lastWasNewline = true;
    }

    public float getFollowingIndent() {
        return this.followingIndent;
    }

    public void setRightIndent(float f) {
        this.rightIndent = f;
        this.lastWasNewline = true;
    }

    public float getRightIndent() {
        return this.rightIndent;
    }

    public float getCurrentLeading() {
        return this.currentLeading;
    }

    public boolean getInheritGraphicState() {
        return this.inheritGraphicState;
    }

    public void setInheritGraphicState(boolean z) {
        this.inheritGraphicState = z;
    }

    public boolean isIgnoreSpacingBefore() {
        return this.ignoreSpacingBefore;
    }

    public void setIgnoreSpacingBefore(boolean z) {
        this.ignoreSpacingBefore = z;
    }

    /* JADX INFO: renamed from: go */
    public int m53go() throws DocumentException {
        return m54go(false);
    }

    /* JADX INFO: renamed from: go */
    public int m54go(boolean z) throws DocumentException {
        return m55go(z, null);
    }

    /* JADX WARN: Code duplicated, block: B:139:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:141:0x02ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:142:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:145:0x02df  */
    /* JADX WARN: Code duplicated, block: B:146:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:148:0x0305  */
    /* JADX WARN: Code duplicated, block: B:154:0x0312  */
    /* JADX WARN: Code duplicated, block: B:157:0x031d  */
    /* JADX WARN: Code duplicated, block: B:158:0x0320  */
    /* JADX INFO: renamed from: go */
    public int m55go(boolean z, IAccessibleElement iAccessibleElement) throws DocumentException {
        PdfContentByte pdfContentByte;
        PdfContentByte pdfContentByte2;
        PdfDocument pdfDocument;
        boolean z2;
        PdfLine pdfLineProcessLine;
        boolean z3;
        float f;
        boolean z4;
        boolean z5;
        ListBody listBody;
        boolean z6;
        float f2;
        float f3;
        PdfContentByte duplicate;
        this.isWordSplit = false;
        if (this.composite) {
            return goComposite(z);
        }
        ListBody listBody2 = (isTagged(this.canvas) && (iAccessibleElement instanceof ListItem)) ? ((ListItem) iAccessibleElement).getListBody() : null;
        addWaitingPhrase();
        int i = 1;
        if (this.bidiLine == null) {
            return 1;
        }
        this.descender = 0.0f;
        this.linesWritten = 0;
        this.lastX = 0.0f;
        float spaceCharRatio = this.spaceCharRatio;
        int i2 = 2;
        Object[] objArr = new Object[2];
        objArr[1] = new Float(0.0f);
        this.firstLineY = Float.NaN;
        int i3 = this.runDirection;
        int i4 = i3 != 0 ? i3 : 1;
        PdfContentByte pdfContentByte3 = this.canvas;
        if (pdfContentByte3 != null) {
            PdfDocument pdfDocument2 = pdfContentByte3.getPdfDocument();
            if (!isTagged(this.canvas)) {
                duplicate = this.canvas.getDuplicate(this.inheritGraphicState);
            } else {
                duplicate = this.canvas;
            }
            pdfContentByte2 = pdfContentByte3;
            pdfDocument = pdfDocument2;
            pdfContentByte = duplicate;
        } else {
            if (!z) {
                throw new NullPointerException(MessageLocalization.getComposedMessage("columntext.go.with.simulate.eq.eq.false.and.text.eq.eq.null", new Object[0]));
            }
            pdfContentByte = null;
            pdfContentByte2 = null;
            pdfDocument = null;
        }
        if (!z) {
            if (spaceCharRatio == 0.0f) {
                spaceCharRatio = pdfContentByte.getPdfWriter().getSpaceCharRatio();
            } else if (spaceCharRatio < 0.001f) {
                spaceCharRatio = 0.001f;
            }
        }
        if (!this.rectangularMode) {
            Iterator<PdfChunk> it = this.bidiLine.chunks.iterator();
            float fMax = 0.0f;
            while (it.hasNext()) {
                fMax = Math.max(fMax, it.next().height());
            }
            this.currentLeading = this.fixedLeading + (fMax * this.multipliedLeading);
        }
        boolean z7 = false;
        boolean z8 = false;
        PdfFont pdfFont = null;
        while (true) {
            float f4 = this.lastWasNewline ? this.indent : this.followingIndent;
            if (!this.rectangularMode) {
                z2 = z8;
                float f5 = this.yLine - this.currentLeading;
                float[] fArrFindLimitsTwoLines = findLimitsTwoLines();
                if (fArrFindLimitsTwoLines == null) {
                    i = this.bidiLine.isEmpty() ? 3 : 2;
                    this.yLine = f5;
                    z8 = z2;
                } else {
                    if (this.bidiLine.isEmpty()) {
                        this.yLine = f5;
                        z8 = z2;
                    } else {
                        float fMax2 = Math.max(fArrFindLimitsTwoLines[0], fArrFindLimitsTwoLines[2]);
                        float fMin = Math.min(fArrFindLimitsTwoLines[1], fArrFindLimitsTwoLines[3]) - fMax2;
                        float f6 = this.rightIndent;
                        if (fMin <= f4 + f6) {
                            i2 = 2;
                            z8 = z2;
                            i = 1;
                        } else {
                            PdfLine pdfLineProcessLine2 = this.bidiLine.processLine(fMax2, (fMin - f4) - f6, this.alignment, i4, this.arabicOptions, this.minY, this.yLine, this.descender);
                            if (z || z7) {
                                z8 = z2;
                            } else {
                                if (pdfLineProcessLine2.isRTL && this.canvas.isTagged()) {
                                    this.canvas.beginMarkedContentSequence(PdfName.REVERSEDCHARS);
                                    z8 = true;
                                } else {
                                    z8 = z2;
                                }
                                pdfContentByte.beginText();
                                z7 = true;
                            }
                            if (pdfLineProcessLine2 == null) {
                                this.yLine = f5;
                            } else {
                                pdfLineProcessLine = pdfLineProcessLine2;
                                f = fMax2;
                                z4 = z7;
                                z5 = z8;
                                if (isTagged(this.canvas)) {
                                    listBody = null;
                                } else {
                                    listBody = null;
                                }
                                if (z) {
                                    if (listBody2 != null) {
                                        this.canvas.openMCBlock(listBody2);
                                        listBody2 = listBody;
                                    }
                                    objArr[0] = pdfFont;
                                    if (pdfLineProcessLine.isRTL()) {
                                        f3 = this.rightIndent;
                                    } else {
                                        f3 = f4;
                                    }
                                    pdfContentByte.setTextMatrix(f + f3 + pdfLineProcessLine.indentLeft(), this.yLine);
                                    this.lastX = pdfDocument.writeLineToContent(pdfLineProcessLine, pdfContentByte, pdfContentByte2, objArr, spaceCharRatio);
                                    pdfFont = (PdfFont) objArr[0];
                                }
                                if (this.repeatFirstLineIndent) {
                                    z6 = false;
                                } else {
                                    z6 = false;
                                }
                                this.lastWasNewline = z6;
                                float f7 = this.yLine;
                                if (pdfLineProcessLine.isNewlineSplit()) {
                                    f2 = this.extraParagraphSpace;
                                } else {
                                    f2 = 0.0f;
                                }
                                this.yLine = f7 - f2;
                                this.linesWritten++;
                                this.descender = pdfLineProcessLine.getDescender();
                                pdfContentByte = pdfContentByte;
                                z7 = z4;
                                i2 = 2;
                                z8 = z5;
                                i = 1;
                            }
                        }
                    }
                    i = 1;
                }
            } else if (this.rectangularWidth <= this.rightIndent + f4) {
                i = this.bidiLine.isEmpty() ? 3 : i2;
            } else if (!this.bidiLine.isEmpty()) {
                z2 = z8;
                pdfLineProcessLine = this.bidiLine.processLine(this.leftX, (this.rectangularWidth - f4) - this.rightIndent, this.alignment, i4, this.arabicOptions, this.minY, this.yLine, this.descender);
                this.isWordSplit |= this.bidiLine.isWordSplit();
                if (pdfLineProcessLine == null) {
                    z8 = z2;
                    i = 1;
                } else {
                    float[] maxSize = pdfLineProcessLine.getMaxSize(this.fixedLeading, this.multipliedLeading);
                    if (isUseAscender() && Float.isNaN(this.firstLineY)) {
                        this.currentLeading = pdfLineProcessLine.getAscender();
                    } else {
                        this.currentLeading = Math.max(maxSize[0], maxSize[1] - this.descender);
                    }
                    float f8 = this.yLine;
                    if (f8 <= this.maxY) {
                        float f9 = this.currentLeading;
                        if (f8 - f9 >= this.minY) {
                            this.yLine = f8 - f9;
                            if (z || z7) {
                                z3 = z2;
                            } else {
                                if (pdfLineProcessLine.isRTL && this.canvas.isTagged()) {
                                    this.canvas.beginMarkedContentSequence(PdfName.REVERSEDCHARS);
                                    z3 = true;
                                } else {
                                    z3 = z2;
                                }
                                pdfContentByte.beginText();
                                z7 = true;
                            }
                            if (Float.isNaN(this.firstLineY)) {
                                this.firstLineY = this.yLine;
                            }
                            updateFilledWidth(this.rectangularWidth - pdfLineProcessLine.widthLeft());
                            f = this.leftX;
                            z4 = z7;
                            z5 = z3;
                            if (isTagged(this.canvas) || !(iAccessibleElement instanceof ListItem) || Float.isNaN(this.firstLineY) || this.firstLineYDone) {
                                listBody = null;
                            } else {
                                if (z) {
                                    listBody = null;
                                } else {
                                    ListItem listItem = (ListItem) iAccessibleElement;
                                    ListLabel listLabel = listItem.getListLabel();
                                    this.canvas.openMCBlock(listLabel);
                                    Chunk chunk = new Chunk(listItem.getListSymbol());
                                    listBody = null;
                                    chunk.setRole(null);
                                    showTextAligned(this.canvas, 0, new Phrase(chunk), this.leftX + listLabel.getIndentation(), this.firstLineY, 0.0f);
                                    this.canvas.closeMCBlock(listLabel);
                                }
                                this.firstLineYDone = true;
                            }
                            if (z) {
                                if (listBody2 != null) {
                                    this.canvas.openMCBlock(listBody2);
                                    listBody2 = listBody;
                                }
                                objArr[0] = pdfFont;
                                if (pdfLineProcessLine.isRTL()) {
                                    f3 = this.rightIndent;
                                } else {
                                    f3 = f4;
                                }
                                pdfContentByte.setTextMatrix(f + f3 + pdfLineProcessLine.indentLeft(), this.yLine);
                                this.lastX = pdfDocument.writeLineToContent(pdfLineProcessLine, pdfContentByte, pdfContentByte2, objArr, spaceCharRatio);
                                pdfFont = (PdfFont) objArr[0];
                            }
                            if (this.repeatFirstLineIndent || !pdfLineProcessLine.isNewlineSplit()) {
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            this.lastWasNewline = z6;
                            float f10 = this.yLine;
                            if (pdfLineProcessLine.isNewlineSplit()) {
                                f2 = this.extraParagraphSpace;
                            } else {
                                f2 = 0.0f;
                            }
                            this.yLine = f10 - f2;
                            this.linesWritten++;
                            this.descender = pdfLineProcessLine.getDescender();
                            pdfContentByte = pdfContentByte;
                            z7 = z4;
                            i2 = 2;
                            z8 = z5;
                            i = 1;
                        }
                    }
                    this.bidiLine.restore();
                    z8 = z2;
                    i = 2;
                }
            }
            if (z7) {
                pdfContentByte.endText();
                PdfContentByte pdfContentByte4 = this.canvas;
                if (pdfContentByte4 != pdfContentByte) {
                    pdfContentByte4.add(pdfContentByte);
                }
                if (z8 && this.canvas.isTagged()) {
                    this.canvas.endMarkedContentSequence();
                }
            }
            return i;
        }
    }

    public boolean isWordSplit() {
        return this.isWordSplit;
    }

    public float getExtraParagraphSpace() {
        return this.extraParagraphSpace;
    }

    public void setExtraParagraphSpace(float f) {
        this.extraParagraphSpace = f;
    }

    public void clearChunks() {
        BidiLine bidiLine = this.bidiLine;
        if (bidiLine != null) {
            bidiLine.clearChunks();
        }
    }

    public float getSpaceCharRatio() {
        return this.spaceCharRatio;
    }

    public void setSpaceCharRatio(float f) {
        this.spaceCharRatio = f;
    }

    public void setRunDirection(int i) {
        if (i < 0 || i > 3) {
            throw new RuntimeException(MessageLocalization.getComposedMessage("invalid.run.direction.1", i));
        }
        this.runDirection = i;
    }

    public int getRunDirection() {
        return this.runDirection;
    }

    public int getLinesWritten() {
        return this.linesWritten;
    }

    public float getLastX() {
        return this.lastX;
    }

    public int getArabicOptions() {
        return this.arabicOptions;
    }

    public void setArabicOptions(int i) {
        this.arabicOptions = i;
    }

    public float getDescender() {
        return this.descender;
    }

    public static float getWidth(Phrase phrase, int i, int i2) {
        ColumnText columnText = new ColumnText(null);
        columnText.addText(phrase);
        columnText.addWaitingPhrase();
        PdfLine pdfLineProcessLine = columnText.bidiLine.processLine(0.0f, 20000.0f, 0, i, i2, 0.0f, 0.0f, 0.0f);
        if (pdfLineProcessLine == null) {
            return 0.0f;
        }
        return 20000.0f - pdfLineProcessLine.widthLeft();
    }

    public static float getWidth(Phrase phrase) {
        return getWidth(phrase, 1, 0);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0083  */
    public static void showTextAligned(PdfContentByte pdfContentByte, int i, Phrase phrase, float f, float f2, float f3, int i2, int i3) {
        float f4;
        float f5;
        float f6;
        float f7;
        int i4 = 0;
        int i5 = (i == 0 || i == 1 || i == 2) ? i : 0;
        pdfContentByte.saveState();
        ColumnText columnText = new ColumnText(pdfContentByte);
        if (i5 == 0) {
            f4 = 20000.0f;
            f5 = 0.0f;
        } else if (i5 != 2) {
            f5 = -20000.0f;
            f4 = 20000.0f;
        } else {
            f5 = -20000.0f;
            f4 = 0.0f;
        }
        if (f3 == 0.0f) {
            f5 += f;
            f6 = f2 - 1.0f;
            f4 += f;
            f7 = f2 + 2.0f;
        } else {
            double d = (((double) f3) * 3.141592653589793d) / 180.0d;
            float fCos = (float) Math.cos(d);
            float fSin = (float) Math.sin(d);
            pdfContentByte.concatCTM(fCos, fSin, -fSin, fCos, f, f2);
            f6 = -1.0f;
            f7 = 2.0f;
        }
        int i6 = i5;
        columnText.setSimpleColumn(phrase, f5, f6, f4, f7, 2.0f, i6);
        if (i2 != 3) {
            i4 = i6;
        } else if (i6 == 0) {
            i4 = 2;
        } else if (i6 != 2) {
            i4 = i6;
        }
        columnText.setAlignment(i4);
        columnText.setArabicOptions(i3);
        columnText.setRunDirection(i2);
        try {
            columnText.m53go();
            pdfContentByte.restoreState();
        } catch (DocumentException e) {
            throw new ExceptionConverter(e);
        }
    }

    public static void showTextAligned(PdfContentByte pdfContentByte, int i, Phrase phrase, float f, float f2, float f3) {
        showTextAligned(pdfContentByte, i, phrase, f, f2, f3, 1, 0);
    }

    public static float fitText(Font font, String str, Rectangle rectangle, float f, int i) {
        float fAbs;
        if (f <= 0.0f) {
            try {
                char[] charArray = str.toCharArray();
                int i2 = 0;
                int i3 = 0;
                for (int i4 = 0; i4 < charArray.length; i4++) {
                    if (charArray[i4] == '\n') {
                        i3++;
                    } else if (charArray[i4] == '\r') {
                        i2++;
                    }
                }
                fAbs = (Math.abs(rectangle.getHeight()) / (Math.max(i2, i3) + 1)) - 0.001f;
            } catch (Exception e) {
                throw new ExceptionConverter(e);
            }
        } else {
            fAbs = f;
        }
        font.setSize(fAbs);
        Phrase phrase = new Phrase(str, font);
        ColumnText columnText = new ColumnText(null);
        columnText.setSimpleColumn(phrase, rectangle.getLeft(), rectangle.getBottom(), rectangle.getRight(), rectangle.getTop(), fAbs, 0);
        columnText.setRunDirection(i);
        if ((columnText.m54go(true) & 1) != 0) {
            return fAbs;
        }
        float f2 = 0.0f;
        float f3 = fAbs;
        for (int i5 = 0; i5 < 50; i5++) {
            fAbs = (f2 + f3) / 2.0f;
            ColumnText columnText2 = new ColumnText(null);
            font.setSize(fAbs);
            columnText2.setSimpleColumn(new Phrase(str, font), rectangle.getLeft(), rectangle.getBottom(), rectangle.getRight(), rectangle.getTop(), fAbs, 0);
            columnText2.setRunDirection(i);
            if ((columnText2.m54go(true) & 1) == 0) {
                f3 = fAbs;
            } else {
                if (f3 - f2 < fAbs * 0.1f) {
                    return fAbs;
                }
                f2 = fAbs;
            }
        }
        return fAbs;
    }

    /* JADX WARN: Code duplicated, block: B:241:0x0508  */
    /* JADX WARN: Code duplicated, block: B:340:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:343:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:346:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:347:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:356:0x0716  */
    /* JADX WARN: Code duplicated, block: B:359:0x071d  */
    /* JADX WARN: Code duplicated, block: B:361:0x0730  */
    /* JADX WARN: Code duplicated, block: B:362:0x073e  */
    /* JADX WARN: Code duplicated, block: B:364:0x0741  */
    /* JADX WARN: Code duplicated, block: B:366:0x0749  */
    /* JADX WARN: Code duplicated, block: B:369:0x0752  */
    /* JADX WARN: Code duplicated, block: B:371:0x075b  */
    /* JADX WARN: Code duplicated, block: B:374:0x0780  */
    /* JADX WARN: Code duplicated, block: B:375:0x0788  */
    /* JADX WARN: Code duplicated, block: B:377:0x0791  */
    /* JADX WARN: Code duplicated, block: B:380:0x07b1  */
    /* JADX WARN: Code duplicated, block: B:383:0x07bc  */
    /* JADX WARN: Code duplicated, block: B:389:0x07d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:390:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:395:0x07ee  */
    /* JADX WARN: Code duplicated, block: B:397:0x07f3  */
    /* JADX WARN: Code duplicated, block: B:399:0x07fb  */
    /* JADX WARN: Code duplicated, block: B:400:0x0805  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v34 */
    /* JADX WARN: Type inference failed for: r10v35, types: [int] */
    /* JADX WARN: Type inference failed for: r10v42, types: [int] */
    /* JADX WARN: Type inference failed for: r10v46 */
    /* JADX WARN: Type inference failed for: r10v47 */
    /* JADX WARN: Type inference failed for: r10v48 */
    /* JADX WARN: Type inference failed for: r10v50 */
    /* JADX WARN: Type inference failed for: r10v51 */
    /* JADX WARN: Type inference failed for: r10v52 */
    /* JADX WARN: Type inference failed for: r10v53 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r13v12, types: [com.itextpdf.text.pdf.ColumnText] */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v33, types: [com.itextpdf.text.pdf.ColumnText] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v44 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v9, types: [com.itextpdf.text.pdf.ColumnText] */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25, types: [int] */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r14v29 */
    /* JADX WARN: Type inference failed for: r14v43 */
    /* JADX WARN: Type inference failed for: r14v47, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v62 */
    /* JADX WARN: Type inference failed for: r14v65 */
    /* JADX WARN: Type inference failed for: r14v66, types: [int] */
    /* JADX WARN: Type inference failed for: r14v68 */
    /* JADX WARN: Type inference failed for: r14v69, types: [int] */
    /* JADX WARN: Type inference failed for: r14v70, types: [com.itextpdf.text.pdf.ColumnText] */
    /* JADX WARN: Type inference failed for: r14v74 */
    /* JADX WARN: Type inference failed for: r14v75, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v76 */
    /* JADX WARN: Type inference failed for: r14v89 */
    /* JADX WARN: Type inference failed for: r14v90 */
    /* JADX WARN: Type inference failed for: r14v91 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v18, types: [com.itextpdf.text.pdf.ColumnText] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v32 */
    /* JADX WARN: Type inference failed for: r15v33 */
    /* JADX WARN: Type inference failed for: r15v37, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v48, types: [com.itextpdf.text.pdf.ColumnText] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v51 */
    /* JADX WARN: Type inference failed for: r15v56 */
    /* JADX WARN: Type inference failed for: r15v57 */
    /* JADX WARN: Type inference failed for: r15v58 */
    /* JADX WARN: Type inference failed for: r15v59 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8, types: [int] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r5v48, types: [int] */
    /* JADX WARN: Type inference failed for: r5v59 */
    /* JADX WARN: Type inference failed for: r5v60, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v63 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v54 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v55 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23, types: [int] */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    protected int goComposite(boolean z) throws DocumentException {
        int i;
        float f;
        ?? r7;
        float widthPercentage;
        PdfPTable.FittingRows fittingRows;
        float f2;
        float f3;
        float f4;
        PdfPTable pdfPTableShallowCopy;
        ArrayList<PdfPRow> rows;
        ArrayList<PdfPRow> rows2;
        boolean z2;
        boolean z3;
        int size;
        PdfPRow pdfPRow;
        float maxHeights;
        PdfContentByte[] pdfContentByteArr;
        PdfPTableEvent tableEvent;
        PdfPTableEvent tableEvent2;
        float f5;
        boolean z4;
        ListItem listItem;
        ?? r13;
        ColumnText columnText;
        ?? r14;
        PdfContentByte pdfContentByte = this.canvas;
        if (pdfContentByte != null) {
            PdfDocument pdfDocument = pdfContentByte.pdf;
        }
        ?? r3 = 0;
        if (!this.rectangularMode) {
            throw new DocumentException(MessageLocalization.getComposedMessage("irregular.columns.are.not.supported.in.composite.mode", new Object[0]));
        }
        this.linesWritten = 0;
        float f6 = 0.0f;
        this.descender = 0.0f;
        int i2 = 3;
        ?? r6 = 1;
        boolean z5 = this.runDirection == 3;
        ?? r8 = 1;
        while (!this.compositeElements.isEmpty()) {
            Element first = this.compositeElements.getFirst();
            if (first.type() == 12) {
                Paragraph paragraph = (Paragraph) first;
                ?? r9 = r3;
                ?? r10 = r9;
                ?? r11 = r9;
                while (r11 < 2) {
                    float f7 = this.yLine;
                    if (this.compositeColumn == null) {
                        ColumnText columnText2 = new ColumnText(this.canvas);
                        this.compositeColumn = columnText2;
                        columnText2.setAlignment(paragraph.getAlignment());
                        this.compositeColumn.setIndent(paragraph.getIndentationLeft() + paragraph.getFirstLineIndent(), r3);
                        this.compositeColumn.setExtraParagraphSpace(paragraph.getExtraParagraphSpace());
                        this.compositeColumn.setFollowingIndent(paragraph.getIndentationLeft());
                        this.compositeColumn.setRightIndent(paragraph.getIndentationRight());
                        this.compositeColumn.setLeading(paragraph.getLeading(), paragraph.getMultipliedLeading());
                        this.compositeColumn.setRunDirection(this.runDirection);
                        this.compositeColumn.setArabicOptions(this.arabicOptions);
                        this.compositeColumn.setSpaceCharRatio(this.spaceCharRatio);
                        this.compositeColumn.addText(paragraph);
                        if (r8 == 0 || !this.adjustFirstLine) {
                            this.yLine -= paragraph.getSpacingBefore();
                        }
                        r14 = r6;
                    } else {
                        r14 = r3;
                    }
                    this.compositeColumn.setUseAscender(((r8 != 0 || this.descender == f6) && this.adjustFirstLine) ? this.useAscender : r3);
                    this.compositeColumn.setInheritGraphicState(this.inheritGraphicState);
                    ColumnText columnText3 = this.compositeColumn;
                    columnText3.leftX = this.leftX;
                    columnText3.rightX = this.rightX;
                    columnText3.yLine = this.yLine;
                    columnText3.rectangularWidth = this.rectangularWidth;
                    columnText3.rectangularMode = this.rectangularMode;
                    columnText3.minY = this.minY;
                    columnText3.maxY = this.maxY;
                    ?? r15 = (!paragraph.getKeepTogether() || r14 == 0 || (r8 != 0 && this.adjustFirstLine)) ? r3 : r6;
                    ?? r16 = (z || (r15 != 0 && r11 == 0)) ? r6 : r3;
                    if (isTagged(this.canvas) && r16 == 0) {
                        this.canvas.openMCBlock(paragraph);
                    }
                    int iM54go = this.compositeColumn.m54go(r16);
                    if (isTagged(this.canvas) && r16 == 0) {
                        this.canvas.closeMCBlock(paragraph);
                    }
                    this.lastX = this.compositeColumn.getLastX();
                    updateFilledWidth(this.compositeColumn.filledWidth);
                    if ((iM54go & 1) == 0 && r15 != 0) {
                        this.compositeColumn = null;
                        this.yLine = f7;
                        return 2;
                    }
                    if (z || r15 == 0) {
                        r10 = iM54go;
                        break;
                    }
                    if (r11 == 0) {
                        this.compositeColumn = null;
                        this.yLine = f7;
                    }
                    r10 = iM54go;
                    f6 = 0.0f;
                    r11++;
                }
                if (this.compositeColumn.getLinesWritten() > 0) {
                    ColumnText columnText4 = this.compositeColumn;
                    this.yLine = columnText4.yLine;
                    this.linesWritten += columnText4.linesWritten;
                    this.descender = columnText4.descender;
                    this.isWordSplit = columnText4.isWordSplit() | this.isWordSplit;
                }
                this.currentLeading = this.compositeColumn.currentLeading;
                if ((r10 & 1) != 0) {
                    this.compositeColumn = null;
                    this.compositeElements.removeFirst();
                    this.yLine -= paragraph.getSpacingAfter();
                }
                if ((r10 & 2) != 0) {
                    return 2;
                }
                r7 = r3;
                i = i2;
                f = 0.0f;
            } else {
                if (first.type() == 14) {
                    List list = (List) first;
                    ArrayList<Element> items = list.getItems();
                    float indentationLeft = list.getIndentationLeft();
                    Stack stack = new Stack();
                    ?? r17 = r3;
                    ?? r18 = r17;
                    ?? IntValue = r17;
                    while (true) {
                        if (IntValue >= items.size()) {
                            listItem = null;
                            break;
                        }
                        Element element = items.get(IntValue);
                        if (element instanceof ListItem) {
                            if (r18 == this.listIdx) {
                                listItem = (ListItem) element;
                                break;
                            }
                            r18++;
                        } else {
                            r18 = r18;
                            if (element instanceof List) {
                                Object[] objArr = new Object[i2];
                                objArr[r3] = list;
                                objArr[r6] = Integer.valueOf((int) IntValue);
                                objArr[2] = new Float(indentationLeft);
                                stack.push(objArr);
                                List list2 = (List) element;
                                items = list2.getItems();
                                indentationLeft += list2.getIndentationLeft();
                                list = list2;
                                IntValue = -1;
                            }
                            IntValue += r6;
                            r18 = r18;
                        }
                        while (IntValue == items.size() - r6 && !stack.isEmpty()) {
                            Object[] objArr2 = (Object[]) stack.pop();
                            list = (List) objArr2[r3];
                            ArrayList<Element> items2 = list.getItems();
                            IntValue = ((Integer) objArr2[r6]).intValue();
                            indentationLeft = ((Float) objArr2[2]).floatValue();
                            items = items2;
                        }
                        IntValue += r6;
                        r18 = r18;
                    }
                    ?? r12 = r3;
                    ?? r19 = r12;
                    ?? r110 = r12;
                    while (true) {
                        if (r110 < 2) {
                            float f8 = this.yLine;
                            if (this.compositeColumn != null) {
                                r13 = r3;
                            } else if (listItem == null) {
                                this.listIdx = r3;
                                this.compositeElements.removeFirst();
                                r7 = r8;
                                f6 = 0.0f;
                                z4 = false;
                                i2 = 3;
                            } else {
                                ?? columnText5 = new ColumnText(this.canvas);
                                this.compositeColumn = columnText5;
                                columnText5.setUseAscender(((r8 != 0 || this.descender == 0.0f) && this.adjustFirstLine) ? this.useAscender : r3);
                                this.compositeColumn.setInheritGraphicState(this.inheritGraphicState);
                                this.compositeColumn.setAlignment(listItem.getAlignment());
                                this.compositeColumn.setIndent(listItem.getIndentationLeft() + indentationLeft + listItem.getFirstLineIndent(), r3);
                                this.compositeColumn.setExtraParagraphSpace(listItem.getExtraParagraphSpace());
                                ColumnText columnText6 = this.compositeColumn;
                                columnText6.setFollowingIndent(columnText6.getIndent());
                                this.compositeColumn.setRightIndent(listItem.getIndentationRight() + list.getIndentationRight());
                                this.compositeColumn.setLeading(listItem.getLeading(), listItem.getMultipliedLeading());
                                this.compositeColumn.setRunDirection(this.runDirection);
                                this.compositeColumn.setArabicOptions(this.arabicOptions);
                                this.compositeColumn.setSpaceCharRatio(this.spaceCharRatio);
                                this.compositeColumn.addText(listItem);
                                if (r8 == 0 || !this.adjustFirstLine) {
                                    this.yLine -= listItem.getSpacingBefore();
                                }
                                r13 = r6;
                            }
                            ColumnText columnText7 = this.compositeColumn;
                            columnText7.leftX = this.leftX;
                            columnText7.rightX = this.rightX;
                            columnText7.yLine = this.yLine;
                            columnText7.rectangularWidth = this.rectangularWidth;
                            columnText7.rectangularMode = this.rectangularMode;
                            columnText7.minY = this.minY;
                            columnText7.maxY = this.maxY;
                            ?? r111 = (!listItem.getKeepTogether() || r13 == 0 || (r8 != 0 && this.adjustFirstLine)) ? r3 : r6;
                            ?? r112 = (z || (r111 != 0 && r110 == 0)) ? r6 : r3;
                            if (isTagged(this.canvas) && r112 == 0) {
                                listItem.getListLabel().setIndentation(indentationLeft);
                                if (list.getFirstItem() == listItem || ((columnText = this.compositeColumn) != null && columnText.bidiLine != null)) {
                                    this.canvas.openMCBlock(list);
                                }
                                this.canvas.openMCBlock(listItem);
                            }
                            int iM55go = this.compositeColumn.m55go((z || (r111 != 0 && r110 == 0)) ? r6 : r3, listItem);
                            if (isTagged(this.canvas) && r112 == 0) {
                                this.canvas.closeMCBlock(listItem.getListBody());
                                this.canvas.closeMCBlock(listItem);
                                if ((list.getLastItem() == listItem && (iM55go & 1) != 0) || (iM55go & 2) != 0) {
                                    this.canvas.closeMCBlock(list);
                                }
                            }
                            this.lastX = this.compositeColumn.getLastX();
                            updateFilledWidth(this.compositeColumn.filledWidth);
                            if ((iM55go & 1) == 0 && r111 != 0) {
                                this.compositeColumn = null;
                                this.yLine = f8;
                                return 2;
                            }
                            if (z || r111 == 0) {
                                r19 = iM55go;
                            } else {
                                if (r110 == 0) {
                                    this.compositeColumn = null;
                                    this.yLine = f8;
                                }
                                r19 = iM55go;
                                r110++;
                            }
                        }
                        ColumnText columnText8 = this.compositeColumn;
                        this.yLine = columnText8.yLine;
                        this.linesWritten += columnText8.linesWritten;
                        this.descender = columnText8.descender;
                        this.currentLeading = columnText8.currentLeading;
                        if (!isTagged(this.canvas) && !Float.isNaN(this.compositeColumn.firstLineY) && !this.compositeColumn.firstLineYDone) {
                            if (!z) {
                                if (z5) {
                                    showTextAligned(this.canvas, 2, new Phrase(listItem.getListSymbol()), this.compositeColumn.lastX + listItem.getIndentationLeft(), this.compositeColumn.firstLineY, 0.0f, this.runDirection, this.arabicOptions);
                                } else {
                                    PdfContentByte pdfContentByte2 = this.canvas;
                                    Phrase phrase = new Phrase(listItem.getListSymbol());
                                    ColumnText columnText9 = this.compositeColumn;
                                    showTextAligned(pdfContentByte2, 0, phrase, columnText9.leftX + indentationLeft, columnText9.firstLineY, 0.0f);
                                }
                            }
                            this.compositeColumn.firstLineYDone = r6;
                        }
                        if ((r19 & 1) != 0) {
                            this.compositeColumn = null;
                            this.listIdx += r6;
                            this.yLine -= listItem.getSpacingAfter();
                        }
                        if ((r19 & 2) != 0) {
                            return 2;
                        }
                        r7 = r3;
                        f = 0.0f;
                        i = 3;
                    }
                } else if (first.type() == 23) {
                    PdfPTable pdfPTable = (PdfPTable) first;
                    if (pdfPTable.size() <= pdfPTable.getHeaderRows()) {
                        this.compositeElements.removeFirst();
                    } else {
                        float fSpacingBefore = this.yLine + this.descender;
                        if (this.rowIdx == 0 && this.adjustFirstLine) {
                            fSpacingBefore -= pdfPTable.spacingBefore();
                        }
                        float f9 = fSpacingBefore;
                        if (f9 < this.minY || f9 > this.maxY) {
                            return 2;
                        }
                        float f10 = this.leftX;
                        this.currentLeading = 0.0f;
                        if (pdfPTable.isLockedWidth()) {
                            widthPercentage = pdfPTable.getTotalWidth();
                            updateFilledWidth(widthPercentage);
                        } else {
                            widthPercentage = (this.rectangularWidth * pdfPTable.getWidthPercentage()) / 100.0f;
                            pdfPTable.setTotalWidth(widthPercentage);
                        }
                        pdfPTable.normalizeHeadersFooters();
                        int headerRows = pdfPTable.getHeaderRows();
                        int footerRows = pdfPTable.getFooterRows();
                        int i3 = headerRows - footerRows;
                        float footerHeight = pdfPTable.getFooterHeight();
                        float headerHeight = pdfPTable.getHeaderHeight() - footerHeight;
                        ?? r113 = (!pdfPTable.isSkipFirstHeader() || this.rowIdx > i3 || (!pdfPTable.isComplete() && this.rowIdx == i3)) ? r3 : r6;
                        float f11 = r113 == 0 ? f9 - headerHeight : f9;
                        if (this.rowIdx < headerRows) {
                            this.rowIdx = headerRows;
                        }
                        PdfPTable.FittingRows fittingRows2 = pdfPTable.isSkipLastFooter() ? pdfPTable.getFittingRows(f11 - this.minY, this.rowIdx) : null;
                        if (pdfPTable.isSkipLastFooter()) {
                            PdfPTable.FittingRows fittingRows3 = fittingRows2;
                            if (fittingRows2.lastRow < pdfPTable.size() - 1) {
                                f11 -= footerHeight;
                                fittingRows = pdfPTable.getFittingRows(f11 - this.minY, this.rowIdx);
                            } else {
                                fittingRows = fittingRows3;
                            }
                        } else {
                            f11 -= footerHeight;
                            fittingRows = pdfPTable.getFittingRows(f11 - this.minY, this.rowIdx);
                        }
                        if (f11 < this.minY || f11 > this.maxY) {
                            return 2;
                        }
                        int i4 = fittingRows.lastRow + r6;
                        float f12 = f11 - fittingRows.height;
                        this.LOGGER.info("Want to split at row " + i4);
                        int i5 = i4;
                        while (i5 > this.rowIdx && i5 < pdfPTable.size() && pdfPTable.getRow(i5).isMayNotBreak()) {
                            i5--;
                        }
                        if (i5 < pdfPTable.size() - 1 && !pdfPTable.getRow(i5).isMayNotBreak()) {
                            i5++;
                        }
                        if ((i5 <= this.rowIdx || i5 >= i4) && !(i5 == headerRows && pdfPTable.getRow(headerRows).isMayNotBreak() && pdfPTable.isLoopCheck())) {
                            f2 = f12;
                        } else {
                            f2 = this.minY;
                            pdfPTable.setLoopCheck(false);
                            i4 = i5;
                        }
                        this.LOGGER.info("Will split at row " + i4);
                        if (pdfPTable.isSplitLate() && i4 > 0) {
                            fittingRows.correctLastRowChosen(pdfPTable, i4 - 1);
                        }
                        if (!pdfPTable.isComplete()) {
                            f2 += footerHeight;
                        }
                        if (!pdfPTable.isSplitRows()) {
                            this.splittedRow = -1;
                            if (i4 == this.rowIdx) {
                                if (i4 == pdfPTable.size()) {
                                    this.compositeElements.removeFirst();
                                } else {
                                    if (!pdfPTable.isComplete() && i4 == 1) {
                                        return 2;
                                    }
                                    pdfPTable.getRows().remove(i4);
                                    return 2;
                                }
                            }
                        } else if (pdfPTable.isSplitLate() && (this.rowIdx < i4 || (this.splittedRow == -2 && (pdfPTable.getHeaderRows() == 0 || pdfPTable.isSkipFirstHeader())))) {
                            this.splittedRow = -1;
                        } else if (i4 < pdfPTable.size()) {
                            f2 -= fittingRows.completedRowsHeight - fittingRows.height;
                            PdfPRow pdfPRowSplitRow = pdfPTable.getRow(i4).splitRow(pdfPTable, i4, f2 - this.minY);
                            if (pdfPRowSplitRow == null) {
                                this.LOGGER.info("Didn't split row!");
                                this.splittedRow = -1;
                                if (this.rowIdx == i4) {
                                    return 2;
                                }
                            } else {
                                if (i4 != this.splittedRow) {
                                    this.splittedRow = i4 + 1;
                                    PdfPTable pdfPTable2 = new PdfPTable(pdfPTable);
                                    this.compositeElements.set(0, pdfPTable2);
                                    ArrayList<PdfPRow> rows3 = pdfPTable2.getRows();
                                    for (int i6 = headerRows; i6 < this.rowIdx; i6++) {
                                        rows3.set(i6, null);
                                    }
                                    pdfPTable = pdfPTable2;
                                }
                                f2 = this.minY;
                                i4++;
                                pdfPTable.getRows().add(i4, pdfPRowSplitRow);
                                this.LOGGER.info("Inserting row at position " + i4);
                            }
                        }
                        if (!z) {
                            int horizontalAlignment = pdfPTable.getHorizontalAlignment();
                            if (horizontalAlignment == 1) {
                                f3 = (this.rectangularWidth - widthPercentage) / 2.0f;
                            } else {
                                if (horizontalAlignment != 2) {
                                    if (z5) {
                                        f5 = this.rectangularWidth;
                                        f3 = f5 - widthPercentage;
                                    }
                                } else if (!z5) {
                                    f5 = this.rectangularWidth;
                                    f3 = f5 - widthPercentage;
                                }
                                f4 = f10;
                                pdfPTableShallowCopy = PdfPTable.shallowCopy(pdfPTable);
                                rows = pdfPTableShallowCopy.getRows();
                                if (r113 != 0 && i3 > 0) {
                                    ArrayList<PdfPRow> rows4 = pdfPTable.getRows(0, i3);
                                    if (isTagged(this.canvas)) {
                                        pdfPTableShallowCopy.getHeader().rows = rows4;
                                    }
                                    rows.addAll(rows4);
                                } else {
                                    pdfPTableShallowCopy.setHeaderRows(footerRows);
                                }
                                rows2 = pdfPTable.getRows(this.rowIdx, i4);
                                if (isTagged(this.canvas)) {
                                    pdfPTableShallowCopy.getBody().rows = rows2;
                                }
                                rows.addAll(rows2);
                                z2 = !pdfPTable.isSkipLastFooter();
                                if (i4 < pdfPTable.size()) {
                                    pdfPTableShallowCopy.setComplete(true);
                                    z2 = true;
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (footerRows <= 0 && pdfPTableShallowCopy.isComplete() && z2) {
                                    ArrayList<PdfPRow> rows5 = pdfPTable.getRows(i3, i3 + footerRows);
                                    if (isTagged(this.canvas)) {
                                        pdfPTableShallowCopy.getFooter().rows = rows5;
                                    }
                                    rows.addAll(rows5);
                                } else {
                                    footerRows = 0;
                                }
                                if (rows.size() > 0) {
                                    size = (rows.size() - 1) - footerRows;
                                    pdfPRow = rows.get(size);
                                    if (pdfPTable.isExtendLastRow(z3)) {
                                        maxHeights = pdfPRow.getMaxHeights();
                                        pdfPRow.setMaxHeights((f2 - this.minY) + maxHeights);
                                        f2 = this.minY;
                                    } else {
                                        maxHeights = 0.0f;
                                    }
                                    if (z3) {
                                        tableEvent2 = pdfPTable.getTableEvent();
                                        if (tableEvent2 instanceof PdfPTableEventSplit) {
                                            ((PdfPTableEventSplit) tableEvent2).splitTable(pdfPTable);
                                        }
                                    }
                                    pdfContentByteArr = this.canvases;
                                    if (pdfContentByteArr != null) {
                                        if (isTagged(pdfContentByteArr[3])) {
                                            this.canvases[3].openMCBlock(pdfPTable);
                                        }
                                        pdfPTableShallowCopy.writeSelectedRows(0, -1, 0, -1, f4, f9, this.canvases, false);
                                        i = 3;
                                        if (isTagged(this.canvases[3])) {
                                            this.canvases[3].closeMCBlock(pdfPTable);
                                        }
                                    } else {
                                        i = 3;
                                        if (isTagged(this.canvas)) {
                                            this.canvas.openMCBlock(pdfPTable);
                                        }
                                        pdfPTableShallowCopy.writeSelectedRows(0, -1, 0, -1, f4, f9, this.canvas, false);
                                        if (isTagged(this.canvas)) {
                                            this.canvas.closeMCBlock(pdfPTable);
                                        }
                                    }
                                    if (!pdfPTable.isComplete()) {
                                        pdfPTable.addNumberOfRowsWritten(i4);
                                    }
                                    if (this.splittedRow != i4 && i4 < pdfPTable.size()) {
                                        pdfPTable.getRows().get(i4).copyRowContent(pdfPTableShallowCopy, size);
                                    } else if (i4 > 0 && i4 < pdfPTable.size()) {
                                        pdfPTable.getRow(i4).splitRowspans(pdfPTable, i4 - 1, pdfPTableShallowCopy, size);
                                    }
                                    if (pdfPTable.isExtendLastRow(z3)) {
                                        pdfPRow.setMaxHeights(maxHeights);
                                    }
                                    if (z3) {
                                        tableEvent = pdfPTable.getTableEvent();
                                        if (tableEvent instanceof PdfPTableEventAfterSplit) {
                                            ((PdfPTableEventAfterSplit) tableEvent).afterSplitTable(pdfPTable, pdfPTable.getRow(i4), i4);
                                        }
                                    }
                                } else {
                                    i = 3;
                                }
                            }
                            f10 += f3;
                            f4 = f10;
                            pdfPTableShallowCopy = PdfPTable.shallowCopy(pdfPTable);
                            rows = pdfPTableShallowCopy.getRows();
                            if (r113 != 0) {
                                pdfPTableShallowCopy.setHeaderRows(footerRows);
                            } else {
                                pdfPTableShallowCopy.setHeaderRows(footerRows);
                            }
                            rows2 = pdfPTable.getRows(this.rowIdx, i4);
                            if (isTagged(this.canvas)) {
                                pdfPTableShallowCopy.getBody().rows = rows2;
                            }
                            rows.addAll(rows2);
                            z2 = !pdfPTable.isSkipLastFooter();
                            if (i4 < pdfPTable.size()) {
                                pdfPTableShallowCopy.setComplete(true);
                                z2 = true;
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (footerRows <= 0) {
                                footerRows = 0;
                            } else {
                                footerRows = 0;
                            }
                            if (rows.size() > 0) {
                                size = (rows.size() - 1) - footerRows;
                                pdfPRow = rows.get(size);
                                if (pdfPTable.isExtendLastRow(z3)) {
                                    maxHeights = pdfPRow.getMaxHeights();
                                    pdfPRow.setMaxHeights((f2 - this.minY) + maxHeights);
                                    f2 = this.minY;
                                } else {
                                    maxHeights = 0.0f;
                                }
                                if (z3) {
                                    tableEvent2 = pdfPTable.getTableEvent();
                                    if (tableEvent2 instanceof PdfPTableEventSplit) {
                                        ((PdfPTableEventSplit) tableEvent2).splitTable(pdfPTable);
                                    }
                                }
                                pdfContentByteArr = this.canvases;
                                if (pdfContentByteArr != null) {
                                    if (isTagged(pdfContentByteArr[3])) {
                                        this.canvases[3].openMCBlock(pdfPTable);
                                    }
                                    pdfPTableShallowCopy.writeSelectedRows(0, -1, 0, -1, f4, f9, this.canvases, false);
                                    i = 3;
                                    if (isTagged(this.canvases[3])) {
                                        this.canvases[3].closeMCBlock(pdfPTable);
                                    }
                                } else {
                                    i = 3;
                                    if (isTagged(this.canvas)) {
                                        this.canvas.openMCBlock(pdfPTable);
                                    }
                                    pdfPTableShallowCopy.writeSelectedRows(0, -1, 0, -1, f4, f9, this.canvas, false);
                                    if (isTagged(this.canvas)) {
                                        this.canvas.closeMCBlock(pdfPTable);
                                    }
                                }
                                if (!pdfPTable.isComplete()) {
                                    pdfPTable.addNumberOfRowsWritten(i4);
                                }
                                if (this.splittedRow != i4) {
                                    if (i4 > 0) {
                                        pdfPTable.getRow(i4).splitRowspans(pdfPTable, i4 - 1, pdfPTableShallowCopy, size);
                                    }
                                } else if (i4 > 0) {
                                    pdfPTable.getRow(i4).splitRowspans(pdfPTable, i4 - 1, pdfPTableShallowCopy, size);
                                }
                                if (pdfPTable.isExtendLastRow(z3)) {
                                    pdfPRow.setMaxHeights(maxHeights);
                                }
                                if (z3) {
                                    tableEvent = pdfPTable.getTableEvent();
                                    if (tableEvent instanceof PdfPTableEventAfterSplit) {
                                        ((PdfPTableEventAfterSplit) tableEvent).afterSplitTable(pdfPTable, pdfPTable.getRow(i4), i4);
                                    }
                                }
                            } else {
                                i = 3;
                            }
                        } else {
                            i = 3;
                            if (pdfPTable.isExtendLastRow()) {
                                float f13 = this.minY;
                                if (f13 > -1.07374182E9f) {
                                    f2 = f13;
                                }
                            }
                        }
                        this.yLine = f2;
                        this.descender = 0.0f;
                        this.currentLeading = 0.0f;
                        if (r113 == 0 && !pdfPTable.isComplete()) {
                            this.yLine += footerHeight;
                        }
                        while (i4 < pdfPTable.size() && pdfPTable.getRowHeight(i4) <= 0.0f && !pdfPTable.hasRowspan(i4)) {
                            i4++;
                        }
                        if (i4 >= pdfPTable.size()) {
                            float fSpacingAfter = this.yLine - pdfPTable.spacingAfter();
                            float f14 = this.minY;
                            if (fSpacingAfter < f14) {
                                this.yLine = f14;
                            } else {
                                this.yLine -= pdfPTable.spacingAfter();
                            }
                            this.compositeElements.removeFirst();
                            this.splittedRow = -1;
                            this.rowIdx = 0;
                            f = 0.0f;
                            r7 = 0;
                        } else {
                            if (this.splittedRow > -1) {
                                ArrayList<PdfPRow> rows6 = pdfPTable.getRows();
                                for (int i7 = this.rowIdx; i7 < i4; i7++) {
                                    rows6.set(i7, null);
                                }
                            }
                            this.rowIdx = i4;
                            return 2;
                        }
                    }
                    r7 = r8;
                    f6 = 0.0f;
                    z4 = false;
                    i2 = 3;
                } else {
                    ?? r114 = r8;
                    i = 3;
                    if (first.type() == 55) {
                        if (!z) {
                            ((DrawInterface) first).draw(this.canvas, this.leftX, this.minY, this.rightX, this.maxY, this.yLine);
                        }
                        this.compositeElements.removeFirst();
                        f = 0.0f;
                    } else if (first.type() == 37) {
                        ArrayList arrayList = new ArrayList();
                        do {
                            arrayList.add(first);
                            this.compositeElements.removeFirst();
                            first = !this.compositeElements.isEmpty() ? this.compositeElements.getFirst() : null;
                            if (first == null) {
                                break;
                            }
                        } while (first.type() == 37);
                        FloatLayout floatLayout = new FloatLayout(arrayList, this.useAscender);
                        floatLayout.setSimpleColumn(this.leftX, this.minY, this.rightX, this.yLine);
                        floatLayout.compositeColumn.setIgnoreSpacingBefore(isIgnoreSpacingBefore());
                        int iLayout = floatLayout.layout(this.canvas, z);
                        this.yLine = floatLayout.getYLine();
                        f = 0.0f;
                        this.descender = 0.0f;
                        if ((iLayout & 1) == 0) {
                            this.compositeElements.addAll(arrayList);
                            return iLayout;
                        }
                    } else {
                        f = 0.0f;
                        this.compositeElements.removeFirst();
                    }
                    r7 = r114 == true ? 1 : 0;
                }
                r6 = 1;
                r3 = z4;
                r8 = r7;
            }
            f6 = f;
            i2 = i;
            z4 = false;
            r6 = 1;
            r3 = z4;
            r8 = r7;
        }
        return r6;
    }

    public PdfContentByte getCanvas() {
        return this.canvas;
    }

    public void setCanvas(PdfContentByte pdfContentByte) {
        this.canvas = pdfContentByte;
        this.canvases = null;
        ColumnText columnText = this.compositeColumn;
        if (columnText != null) {
            columnText.setCanvas(pdfContentByte);
        }
    }

    public void setCanvases(PdfContentByte[] pdfContentByteArr) {
        this.canvases = pdfContentByteArr;
        this.canvas = pdfContentByteArr[3];
        ColumnText columnText = this.compositeColumn;
        if (columnText != null) {
            columnText.setCanvases(pdfContentByteArr);
        }
    }

    public PdfContentByte[] getCanvases() {
        return this.canvases;
    }

    public boolean zeroHeightElement() {
        return this.composite && !this.compositeElements.isEmpty() && this.compositeElements.getFirst().type() == 55;
    }

    public java.util.List<Element> getCompositeElements() {
        return this.compositeElements;
    }

    public boolean isUseAscender() {
        return this.useAscender;
    }

    public void setUseAscender(boolean z) {
        this.useAscender = z;
    }

    public float getFilledWidth() {
        return this.filledWidth;
    }

    public void setFilledWidth(float f) {
        this.filledWidth = f;
    }

    public void updateFilledWidth(float f) {
        if (f > this.filledWidth) {
            this.filledWidth = f;
        }
    }

    public boolean isAdjustFirstLine() {
        return this.adjustFirstLine;
    }

    public void setAdjustFirstLine(boolean z) {
        this.adjustFirstLine = z;
    }

    private static boolean isTagged(PdfContentByte pdfContentByte) {
        return (pdfContentByte == null || pdfContentByte.pdf == null || pdfContentByte.writer == null || !pdfContentByte.writer.isTagged()) ? false : true;
    }
}
