package com.itextpdf.text.pdf;

import com.itextpdf.text.AccessibleElementId;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.Image;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.log.Logger;
import com.itextpdf.text.log.LoggerFactory;
import com.itextpdf.text.pdf.interfaces.IAccessibleElement;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class PdfPRow implements IAccessibleElement {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final float BOTTOM_LIMIT = -1.07374182E9f;
    public static final float RIGHT_LIMIT = 20000.0f;
    private final Logger LOGGER;
    protected HashMap<PdfName, PdfObject> accessibleAttributes;
    protected boolean adjusted;
    protected boolean calculated;
    private int[] canvasesPos;
    protected PdfPCell[] cells;
    protected float[] extraHeights;

    /* JADX INFO: renamed from: id */
    protected AccessibleElementId f421id;
    protected float maxHeight;
    public boolean mayNotBreak;
    protected PdfName role;
    protected float[] widths;

    @Override // com.itextpdf.text.pdf.interfaces.IAccessibleElement
    public boolean isInline() {
        return false;
    }

    public PdfPRow(PdfPCell[] pdfPCellArr) {
        this(pdfPCellArr, null);
    }

    public PdfPRow(PdfPCell[] pdfPCellArr, PdfPRow pdfPRow) {
        this.LOGGER = LoggerFactory.getLogger((Class<?>) PdfPRow.class);
        this.mayNotBreak = false;
        this.maxHeight = 0.0f;
        this.calculated = false;
        this.adjusted = false;
        this.role = PdfName.f395TR;
        this.accessibleAttributes = null;
        this.f421id = new AccessibleElementId();
        this.cells = pdfPCellArr;
        this.widths = new float[pdfPCellArr.length];
        initExtraHeights();
        if (pdfPRow != null) {
            this.f421id = pdfPRow.f421id;
            this.role = pdfPRow.role;
            if (pdfPRow.accessibleAttributes != null) {
                this.accessibleAttributes = new HashMap<>(pdfPRow.accessibleAttributes);
            }
        }
    }

    public PdfPRow(PdfPRow pdfPRow) {
        PdfPCell[] pdfPCellArr;
        this.LOGGER = LoggerFactory.getLogger((Class<?>) PdfPRow.class);
        this.mayNotBreak = false;
        this.maxHeight = 0.0f;
        this.calculated = false;
        this.adjusted = false;
        this.role = PdfName.f395TR;
        this.accessibleAttributes = null;
        this.f421id = new AccessibleElementId();
        this.mayNotBreak = pdfPRow.mayNotBreak;
        this.maxHeight = pdfPRow.maxHeight;
        this.calculated = pdfPRow.calculated;
        this.cells = new PdfPCell[pdfPRow.cells.length];
        int i = 0;
        while (true) {
            pdfPCellArr = this.cells;
            if (i >= pdfPCellArr.length) {
                break;
            }
            PdfPCell[] pdfPCellArr2 = pdfPRow.cells;
            if (pdfPCellArr2[i] != null) {
                if (pdfPCellArr2[i] instanceof PdfPHeaderCell) {
                    pdfPCellArr[i] = new PdfPHeaderCell((PdfPHeaderCell) pdfPRow.cells[i]);
                } else {
                    pdfPCellArr[i] = new PdfPCell(pdfPRow.cells[i]);
                }
            }
            i++;
        }
        float[] fArr = new float[pdfPCellArr.length];
        this.widths = fArr;
        System.arraycopy(pdfPRow.widths, 0, fArr, 0, pdfPCellArr.length);
        initExtraHeights();
        this.f421id = pdfPRow.f421id;
        this.role = pdfPRow.role;
        if (pdfPRow.accessibleAttributes != null) {
            this.accessibleAttributes = new HashMap<>(pdfPRow.accessibleAttributes);
        }
    }

    public boolean setWidths(float[] fArr) {
        int length = fArr.length;
        PdfPCell[] pdfPCellArr = this.cells;
        int i = 0;
        if (length != pdfPCellArr.length) {
            return false;
        }
        System.arraycopy(fArr, 0, this.widths, 0, pdfPCellArr.length);
        this.calculated = false;
        float f = 0.0f;
        while (i < fArr.length) {
            PdfPCell pdfPCell = this.cells[i];
            if (pdfPCell == null) {
                f += fArr[i];
            } else {
                pdfPCell.setLeft(f);
                int colspan = pdfPCell.getColspan() + i;
                while (i < colspan) {
                    f += fArr[i];
                    i++;
                }
                i--;
                pdfPCell.setRight(f);
                pdfPCell.setTop(0.0f);
            }
            i++;
        }
        return true;
    }

    protected void initExtraHeights() {
        this.extraHeights = new float[this.cells.length];
        int i = 0;
        while (true) {
            float[] fArr = this.extraHeights;
            if (i >= fArr.length) {
                return;
            }
            fArr[i] = 0.0f;
            i++;
        }
    }

    public void setExtraHeight(int i, float f) {
        if (i < 0 || i >= this.cells.length) {
            return;
        }
        this.extraHeights[i] = f;
    }

    protected void calculateHeights() {
        float maxHeight;
        this.maxHeight = 0.0f;
        this.LOGGER.info("calculateHeights");
        int i = 0;
        while (true) {
            PdfPCell[] pdfPCellArr = this.cells;
            if (i < pdfPCellArr.length) {
                PdfPCell pdfPCell = pdfPCellArr[i];
                if (pdfPCell != null) {
                    if (pdfPCell.hasCalculatedHeight()) {
                        maxHeight = pdfPCell.getCalculatedHeight();
                    } else {
                        maxHeight = pdfPCell.getMaxHeight();
                    }
                    if (maxHeight > this.maxHeight && pdfPCell.getRowspan() == 1) {
                        this.maxHeight = maxHeight;
                    }
                }
                i++;
            } else {
                this.calculated = true;
                return;
            }
        }
    }

    public void setMayNotBreak(boolean z) {
        this.mayNotBreak = z;
    }

    public boolean isMayNotBreak() {
        return this.mayNotBreak;
    }

    public void writeBorderAndBackground(float f, float f2, float f3, PdfPCell pdfPCell, PdfContentByte[] pdfContentByteArr) {
        BaseColor backgroundColor = pdfPCell.getBackgroundColor();
        if (backgroundColor != null || pdfPCell.hasBorders()) {
            float right = pdfPCell.getRight() + f;
            float top = pdfPCell.getTop() + f2;
            float left = pdfPCell.getLeft() + f;
            float f4 = top - f3;
            if (backgroundColor != null) {
                PdfContentByte pdfContentByte = pdfContentByteArr[1];
                pdfContentByte.setColorFill(backgroundColor);
                pdfContentByte.rectangle(left, f4, right - left, top - f4);
                pdfContentByte.fill();
            }
            if (pdfPCell.hasBorders()) {
                Rectangle rectangle = new Rectangle(left, f4, right, top);
                rectangle.cloneNonPositionParameters(pdfPCell);
                rectangle.setBackgroundColor(null);
                pdfContentByteArr[2].rectangle(rectangle);
            }
        }
    }

    protected void saveAndRotateCanvases(PdfContentByte[] pdfContentByteArr, float f, float f2, float f3, float f4, float f5, float f6) {
        if (this.canvasesPos == null) {
            this.canvasesPos = new int[8];
        }
        for (int i = 0; i < 4; i++) {
            ByteBuffer internalBuffer = pdfContentByteArr[i].getInternalBuffer();
            int i2 = i * 2;
            this.canvasesPos[i2] = internalBuffer.size();
            pdfContentByteArr[i].saveState();
            pdfContentByteArr[i].concatCTM(f, f2, f3, f4, f5, f6);
            this.canvasesPos[i2 + 1] = internalBuffer.size();
        }
    }

    protected void restoreCanvases(PdfContentByte[] pdfContentByteArr) {
        for (int i = 0; i < 4; i++) {
            ByteBuffer internalBuffer = pdfContentByteArr[i].getInternalBuffer();
            int size = internalBuffer.size();
            pdfContentByteArr[i].restoreState();
            int[] iArr = this.canvasesPos;
            int i2 = i * 2;
            if (size == iArr[i2 + 1]) {
                internalBuffer.setSize(iArr[i2]);
            }
        }
    }

    public static float setColumn(ColumnText columnText, float f, float f2, float f3, float f4) {
        if (f > f3) {
            f3 = f;
        }
        if (f2 > f4) {
            f4 = f2;
        }
        columnText.setSimpleColumn(f, f2, f3, f4);
        return f4;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x028b */
    /* JADX WARN: Bottom block not found for handler: all -> 0x03bf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void writeCells(int r20, int r21, float r22, float r23, com.itextpdf.text.pdf.PdfContentByte[] r24, boolean r25) {
        /*
            Method dump skipped, instruction units count: 1053
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.itextpdf.text.pdf.PdfPRow.writeCells(int, int, float, float, com.itextpdf.text.pdf.PdfContentByte[], boolean):void");
    }

    public boolean isCalculated() {
        return this.calculated;
    }

    public float getMaxHeights() {
        if (!this.calculated) {
            calculateHeights();
        }
        return this.maxHeight;
    }

    public void setMaxHeights(float f) {
        this.maxHeight = f;
    }

    float[] getEventWidth(float f, float[] fArr) {
        int i = 1;
        int colspan = 0;
        int i2 = 1;
        while (true) {
            PdfPCell[] pdfPCellArr = this.cells;
            if (colspan >= pdfPCellArr.length) {
                break;
            }
            if (pdfPCellArr[colspan] != null) {
                i2++;
                colspan += pdfPCellArr[colspan].getColspan();
            } else {
                while (true) {
                    PdfPCell[] pdfPCellArr2 = this.cells;
                    if (colspan >= pdfPCellArr2.length || pdfPCellArr2[colspan] != null) {
                        break;
                    }
                    i2++;
                    colspan++;
                }
            }
        }
        float[] fArr2 = new float[i2];
        fArr2[0] = f;
        int i3 = 0;
        while (true) {
            PdfPCell[] pdfPCellArr3 = this.cells;
            if (i3 >= pdfPCellArr3.length || i >= i2) {
                break;
            }
            if (pdfPCellArr3[i3] != null) {
                int colspan2 = pdfPCellArr3[i3].getColspan();
                fArr2[i] = fArr2[i - 1];
                int i4 = 0;
                while (i4 < colspan2 && i3 < fArr.length) {
                    fArr2[i] = fArr2[i] + fArr[i3];
                    i4++;
                    i3++;
                }
            } else {
                fArr2[i] = fArr2[i - 1];
                while (true) {
                    PdfPCell[] pdfPCellArr4 = this.cells;
                    if (i3 >= pdfPCellArr4.length || pdfPCellArr4[i3] != null) {
                        break;
                    }
                    fArr2[i] = fArr2[i] + fArr[i3];
                    i3++;
                }
            }
            i++;
        }
        return fArr2;
    }

    public void copyRowContent(PdfPTable pdfPTable, int i) {
        if (pdfPTable == null) {
            return;
        }
        for (int i2 = 0; i2 < this.cells.length; i2++) {
            PdfPCell pdfPCell = pdfPTable.getRow(i).getCells()[i2];
            int i3 = i;
            while (pdfPCell == null && i3 > 0) {
                i3--;
                pdfPCell = pdfPTable.getRow(i3).getCells()[i2];
            }
            PdfPCell[] pdfPCellArr = this.cells;
            if (pdfPCellArr[i2] != null && pdfPCell != null) {
                pdfPCellArr[i2].setColumn(pdfPCell.getColumn());
                this.calculated = false;
            }
        }
    }

    public PdfPRow splitRow(PdfPTable pdfPTable, int i, float f) {
        float column;
        boolean z;
        boolean z2 = false;
        this.LOGGER.info(String.format("Splitting row %s available height: %s", Integer.valueOf(i), Float.valueOf(f)));
        PdfPCell[] pdfPCellArr = this.cells;
        PdfPCell[] pdfPCellArr2 = new PdfPCell[pdfPCellArr.length];
        float[] fArr = new float[pdfPCellArr.length];
        float[] fArr2 = new float[pdfPCellArr.length];
        float[] fArr3 = new float[pdfPCellArr.length];
        int i2 = 0;
        boolean z3 = true;
        while (true) {
            PdfPCell[] pdfPCellArr3 = this.cells;
            if (i2 >= pdfPCellArr3.length) {
                break;
            }
            PdfPCell pdfPCell = pdfPCellArr3[i2];
            if (pdfPCell == null) {
                if (pdfPTable.rowSpanAbove(i, i2)) {
                    int i3 = i;
                    while (true) {
                        i3--;
                        if (!pdfPTable.rowSpanAbove(i3, i2)) {
                            break;
                        }
                        pdfPTable.getRow(i3).getMaxHeights();
                    }
                    PdfPRow row = pdfPTable.getRow(i3);
                    if (row != null && row.getCells()[i2] != null) {
                        pdfPCellArr2[i2] = new PdfPCell(row.getCells()[i2]);
                        pdfPCellArr2[i2].setColumn(null);
                        pdfPCellArr2[i2].setRowspan((row.getCells()[i2].getRowspan() - i) + i3);
                        z3 = z2;
                    }
                }
                fArr3 = fArr3;
            } else {
                fArr[i2] = pdfPCell.getCalculatedHeight();
                fArr2[i2] = pdfPCell.getFixedHeight();
                fArr3[i2] = pdfPCell.getMinimumHeight();
                Image image = pdfPCell.getImage();
                PdfPCell pdfPCell2 = new PdfPCell(pdfPCell);
                if (image != null) {
                    float effectivePaddingBottom = pdfPCell.getEffectivePaddingBottom() + pdfPCell.getEffectivePaddingTop() + 2.0f;
                    if ((image.isScaleToFitHeight() || image.getScaledHeight() + effectivePaddingBottom < f) && f > effectivePaddingBottom) {
                        pdfPCell2.setPhrase(null);
                        z3 = false;
                    }
                } else {
                    ColumnText columnTextDuplicate = ColumnText.duplicate(pdfPCell.getColumn());
                    float left = pdfPCell.getLeft() + pdfPCell.getEffectivePaddingLeft();
                    float top = (pdfPCell.getTop() + pdfPCell.getEffectivePaddingBottom()) - f;
                    float right = pdfPCell.getRight() - pdfPCell.getEffectivePaddingRight();
                    float top2 = pdfPCell.getTop() - pdfPCell.getEffectivePaddingTop();
                    int rotation = pdfPCell.getRotation();
                    if (rotation == 90 || rotation == 270) {
                        column = setColumn(columnTextDuplicate, top, left, top2, right);
                    } else {
                        float f2 = top + 1.0E-5f;
                        if (pdfPCell.isNoWrap()) {
                            right = 20000.0f;
                        }
                        column = setColumn(columnTextDuplicate, left, f2, right, top2);
                    }
                    try {
                        int iM54go = columnTextDuplicate.m54go(true);
                        boolean z4 = columnTextDuplicate.getYLine() == column;
                        if (z4) {
                            pdfPCell2.setColumn(ColumnText.duplicate(pdfPCell.getColumn()));
                            columnTextDuplicate.setFilledWidth(0.0f);
                            z = true;
                        } else {
                            z = true;
                            if ((iM54go & 1) == 0) {
                                pdfPCell2.setColumn(columnTextDuplicate);
                                columnTextDuplicate.setFilledWidth(0.0f);
                            } else {
                                pdfPCell2.setPhrase(null);
                            }
                        }
                        z3 = (z3 && z4) ? z : false;
                    } catch (DocumentException e) {
                        throw new ExceptionConverter(e);
                    }
                }
                pdfPCellArr2[i2] = pdfPCell2;
                pdfPCell.setCalculatedHeight(f);
            }
            i2++;
            fArr3 = fArr3;
            z2 = false;
        }
        float[] fArr4 = fArr3;
        if (!z3) {
            calculateHeights();
            PdfPRow pdfPRow = new PdfPRow(pdfPCellArr2, this);
            pdfPRow.widths = (float[]) this.widths.clone();
            return pdfPRow;
        }
        int i4 = 0;
        while (true) {
            PdfPCell[] pdfPCellArr4 = this.cells;
            if (i4 >= pdfPCellArr4.length) {
                return null;
            }
            PdfPCell pdfPCell3 = pdfPCellArr4[i4];
            if (pdfPCell3 != null) {
                pdfPCell3.setCalculatedHeight(fArr[i4]);
                if (fArr2[i4] > 0.0f) {
                    pdfPCell3.setFixedHeight(fArr2[i4]);
                } else {
                    pdfPCell3.setMinimumHeight(fArr4[i4]);
                }
            }
            i4++;
        }
    }

    public float getMaxRowHeightsWithoutCalculating() {
        return this.maxHeight;
    }

    public void setFinalMaxHeights(float f) {
        setMaxHeights(f);
        this.calculated = true;
    }

    public void splitRowspans(PdfPTable pdfPTable, int i, PdfPTable pdfPTable2, int i2) {
        if (pdfPTable == null || pdfPTable2 == null) {
            return;
        }
        int colspan = 0;
        while (true) {
            PdfPCell[] pdfPCellArr = this.cells;
            if (colspan >= pdfPCellArr.length) {
                return;
            }
            if (pdfPCellArr[colspan] == null) {
                int cellStartRowIndex = pdfPTable.getCellStartRowIndex(i, colspan);
                int cellStartRowIndex2 = pdfPTable2.getCellStartRowIndex(i2, colspan);
                PdfPCell pdfPCell = pdfPTable.getRow(cellStartRowIndex).getCells()[colspan];
                PdfPCell pdfPCell2 = pdfPTable2.getRow(cellStartRowIndex2).getCells()[colspan];
                if (pdfPCell != null) {
                    this.cells[colspan] = new PdfPCell(pdfPCell2);
                    int i3 = (i2 - cellStartRowIndex2) + 1;
                    this.cells[colspan].setRowspan(pdfPCell2.getRowspan() - i3);
                    pdfPCell.setRowspan(i3);
                    this.calculated = false;
                }
                colspan++;
            } else {
                colspan += pdfPCellArr[colspan].getColspan();
            }
        }
    }

    public PdfPCell[] getCells() {
        return this.cells;
    }

    public boolean hasRowspan() {
        int i = 0;
        while (true) {
            PdfPCell[] pdfPCellArr = this.cells;
            if (i >= pdfPCellArr.length) {
                return false;
            }
            if (pdfPCellArr[i] != null && pdfPCellArr[i].getRowspan() > 1) {
                return true;
            }
            i++;
        }
    }

    public boolean isAdjusted() {
        return this.adjusted;
    }

    public void setAdjusted(boolean z) {
        this.adjusted = z;
    }

    @Override // com.itextpdf.text.pdf.interfaces.IAccessibleElement
    public PdfObject getAccessibleAttribute(PdfName pdfName) {
        HashMap<PdfName, PdfObject> map = this.accessibleAttributes;
        if (map != null) {
            return map.get(pdfName);
        }
        return null;
    }

    @Override // com.itextpdf.text.pdf.interfaces.IAccessibleElement
    public void setAccessibleAttribute(PdfName pdfName, PdfObject pdfObject) {
        if (this.accessibleAttributes == null) {
            this.accessibleAttributes = new HashMap<>();
        }
        this.accessibleAttributes.put(pdfName, pdfObject);
    }

    @Override // com.itextpdf.text.pdf.interfaces.IAccessibleElement
    public HashMap<PdfName, PdfObject> getAccessibleAttributes() {
        return this.accessibleAttributes;
    }

    @Override // com.itextpdf.text.pdf.interfaces.IAccessibleElement
    public PdfName getRole() {
        return this.role;
    }

    @Override // com.itextpdf.text.pdf.interfaces.IAccessibleElement
    public void setRole(PdfName pdfName) {
        this.role = pdfName;
    }

    @Override // com.itextpdf.text.pdf.interfaces.IAccessibleElement
    public AccessibleElementId getId() {
        return this.f421id;
    }

    @Override // com.itextpdf.text.pdf.interfaces.IAccessibleElement
    public void setId(AccessibleElementId accessibleElementId) {
        this.f421id = accessibleElementId;
    }

    private static boolean isTagged(PdfContentByte pdfContentByte) {
        return (pdfContentByte == null || pdfContentByte.writer == null || !pdfContentByte.writer.isTagged()) ? false : true;
    }
}
