package com.itextpdf.text.pdf;

import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.WritableDirectElement;
import com.itextpdf.text.api.Spaceable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FloatLayout {
    protected final ColumnText compositeColumn;
    protected final List<Element> content;
    protected float filledWidth;
    protected float floatLeftX;
    protected float floatRightX;
    protected float leftX;
    protected float maxY;
    protected float minY;
    protected float rightX;
    protected final boolean useAscender;
    protected float yLine;

    public float getYLine() {
        return this.yLine;
    }

    public void setYLine(float f) {
        this.yLine = f;
    }

    public float getFilledWidth() {
        return this.filledWidth;
    }

    public void setFilledWidth(float f) {
        this.filledWidth = f;
    }

    public int getRunDirection() {
        return this.compositeColumn.getRunDirection();
    }

    public void setRunDirection(int i) {
        this.compositeColumn.setRunDirection(i);
    }

    public FloatLayout(List<Element> list, boolean z) {
        ColumnText columnText = new ColumnText(null);
        this.compositeColumn = columnText;
        columnText.setUseAscender(z);
        this.useAscender = z;
        this.content = list;
    }

    public void setSimpleColumn(float f, float f2, float f3, float f4) {
        this.leftX = Math.min(f, f3);
        this.maxY = Math.max(f2, f4);
        this.minY = Math.min(f2, f4);
        float fMax = Math.max(f, f3);
        this.rightX = fMax;
        this.floatLeftX = this.leftX;
        this.floatRightX = fMax;
        this.yLine = this.maxY;
        this.filledWidth = 0.0f;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x008b  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b6 A[SYNTHETIC] */
    public int layout(PdfContentByte pdfContentByte, boolean z) throws DocumentException {
        this.compositeColumn.setCanvas(pdfContentByte);
        ArrayList arrayList = new ArrayList();
        List arrayList2 = z ? new ArrayList(this.content) : this.content;
        int iFloatingLayout = 1;
        while (!arrayList2.isEmpty()) {
            if (arrayList2.get(0) instanceof PdfDiv) {
                PdfDiv pdfDiv = (PdfDiv) arrayList2.get(0);
                if (pdfDiv.getFloatType() == PdfDiv.FloatType.LEFT || pdfDiv.getFloatType() == PdfDiv.FloatType.RIGHT) {
                    arrayList.add(pdfDiv);
                    arrayList2.remove(0);
                } else if (!arrayList.isEmpty()) {
                    iFloatingLayout = floatingLayout(arrayList, z);
                    if ((iFloatingLayout & 1) != 0) {
                        arrayList2.remove(0);
                        iFloatingLayout = pdfDiv.layout(pdfContentByte, this.useAscender, true, this.floatLeftX, this.minY, this.floatRightX, this.yLine);
                        if (!pdfDiv.getKeepTogether() && (iFloatingLayout & 1) == 0 && (this.compositeColumn.getCanvas().getPdfDocument().currentHeight > 0.0f || this.yLine != this.maxY)) {
                            arrayList2.add(0, pdfDiv);
                            break;
                        }
                        if (!z) {
                            pdfContentByte.openMCBlock(pdfDiv);
                            iFloatingLayout = pdfDiv.layout(pdfContentByte, this.useAscender, z, this.floatLeftX, this.minY, this.floatRightX, this.yLine);
                            pdfContentByte.closeMCBlock(pdfDiv);
                        }
                        if (pdfDiv.getActualWidth() > this.filledWidth) {
                            this.filledWidth = pdfDiv.getActualWidth();
                        }
                        if ((iFloatingLayout & 1) == 0) {
                            arrayList2.add(0, pdfDiv);
                            this.yLine = pdfDiv.getYLine();
                            break;
                        }
                        this.yLine -= pdfDiv.getActualHeight();
                    } else {
                        break;
                    }
                } else {
                    arrayList2.remove(0);
                    iFloatingLayout = pdfDiv.layout(pdfContentByte, this.useAscender, true, this.floatLeftX, this.minY, this.floatRightX, this.yLine);
                    if (!pdfDiv.getKeepTogether()) {
                        if (!z) {
                            pdfContentByte.openMCBlock(pdfDiv);
                            iFloatingLayout = pdfDiv.layout(pdfContentByte, this.useAscender, z, this.floatLeftX, this.minY, this.floatRightX, this.yLine);
                            pdfContentByte.closeMCBlock(pdfDiv);
                        }
                        if (pdfDiv.getActualWidth() > this.filledWidth) {
                            this.filledWidth = pdfDiv.getActualWidth();
                        }
                        if ((iFloatingLayout & 1) == 0) {
                            arrayList2.add(0, pdfDiv);
                            this.yLine = pdfDiv.getYLine();
                            break;
                        }
                        this.yLine -= pdfDiv.getActualHeight();
                    } else {
                        if (!z) {
                            pdfContentByte.openMCBlock(pdfDiv);
                            iFloatingLayout = pdfDiv.layout(pdfContentByte, this.useAscender, z, this.floatLeftX, this.minY, this.floatRightX, this.yLine);
                            pdfContentByte.closeMCBlock(pdfDiv);
                        }
                        if (pdfDiv.getActualWidth() > this.filledWidth) {
                            this.filledWidth = pdfDiv.getActualWidth();
                        }
                        if ((iFloatingLayout & 1) == 0) {
                            arrayList2.add(0, pdfDiv);
                            this.yLine = pdfDiv.getYLine();
                            break;
                        }
                        this.yLine -= pdfDiv.getActualHeight();
                    }
                }
            } else {
                arrayList.add(arrayList2.get(0));
                arrayList2.remove(0);
            }
        }
        if ((iFloatingLayout & 1) != 0 && !arrayList.isEmpty()) {
            iFloatingLayout = floatingLayout(arrayList, z);
        }
        arrayList2.addAll(0, arrayList);
        return iFloatingLayout;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0285  */
    /* JADX WARN: Code duplicated, block: B:103:0x0292  */
    /* JADX WARN: Code duplicated, block: B:105:0x029c  */
    /* JADX WARN: Code duplicated, block: B:107:0x02a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:111:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:123:0x0302  */
    /* JADX WARN: Code duplicated, block: B:150:0x02d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x02d0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x021a  */
    /* JADX WARN: Code duplicated, block: B:82:0x021f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0227  */
    /* JADX WARN: Code duplicated, block: B:86:0x022b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0233  */
    /* JADX WARN: Code duplicated, block: B:89:0x023d  */
    private int floatingLayout(List<Element> list, boolean z) throws DocumentException {
        Element element;
        boolean z2;
        boolean z3;
        int i;
        WritableDirectElement writableDirectElement;
        PdfDiv pdfDiv;
        float f;
        float f2 = this.yLine;
        ColumnText columnTextDuplicate = this.compositeColumn;
        if (z) {
            columnTextDuplicate = ColumnText.duplicate(columnTextDuplicate);
        }
        ColumnText columnText = columnTextDuplicate;
        int i2 = 0;
        float fMin = f2;
        int i3 = this.maxY == this.yLine ? 1 : 0;
        int iM54go = 1;
        float filledWidth = 0.0f;
        float filledWidth2 = 0.0f;
        while (!list.isEmpty()) {
            Element element2 = (Element) list.get(i2);
            list.remove(i2);
            if (element2 instanceof PdfDiv) {
                PdfDiv pdfDiv2 = (PdfDiv) element2;
                iM54go = pdfDiv2.layout(this.compositeColumn.getCanvas(), this.useAscender, true, this.floatLeftX, this.minY, this.floatRightX, this.yLine);
                if ((iM54go & 1) == 0) {
                    this.yLine = fMin;
                    this.floatLeftX = this.leftX;
                    this.floatRightX = this.rightX;
                    iM54go = pdfDiv2.layout(this.compositeColumn.getCanvas(), this.useAscender, true, this.floatLeftX, this.minY, this.floatRightX, this.yLine);
                    if ((iM54go & 1) == 0) {
                        list.add(i2, pdfDiv2);
                        break;
                    }
                }
                if (pdfDiv2.getFloatType() == PdfDiv.FloatType.LEFT) {
                    pdfDiv = pdfDiv2;
                    element = element2;
                    f = filledWidth;
                    iM54go = pdfDiv2.layout(this.compositeColumn.getCanvas(), this.useAscender, z, this.floatLeftX, this.minY, this.floatRightX, this.yLine);
                    this.floatLeftX += pdfDiv.getActualWidth();
                    filledWidth2 += pdfDiv.getActualWidth();
                } else {
                    pdfDiv = pdfDiv2;
                    element = element2;
                    f = filledWidth;
                    float f3 = filledWidth2;
                    if (pdfDiv.getFloatType() == PdfDiv.FloatType.RIGHT) {
                        iM54go = pdfDiv.layout(this.compositeColumn.getCanvas(), this.useAscender, z, (this.floatRightX - pdfDiv.getActualWidth()) - 0.01f, this.minY, this.floatRightX, this.yLine);
                        this.floatRightX -= pdfDiv.getActualWidth();
                        filledWidth = f + pdfDiv.getActualWidth();
                        filledWidth2 = f3;
                    } else {
                        filledWidth2 = f3;
                    }
                    z2 = z;
                    fMin = Math.min(fMin, this.yLine - pdfDiv.getActualHeight());
                    z3 = element instanceof Paragraph;
                    if (z3) {
                        for (Element element3 : (Paragraph) element) {
                            if (element3 instanceof WritableDirectElement) {
                                writableDirectElement = (WritableDirectElement) element3;
                                if (writableDirectElement.getDirectElementType() != 1 && !z2) {
                                    PdfWriter pdfWriter = this.compositeColumn.getCanvas().getPdfWriter();
                                    PdfDocument pdfDocument = this.compositeColumn.getCanvas().getPdfDocument();
                                    float f4 = pdfDocument.currentHeight;
                                    pdfDocument.currentHeight = (pdfDocument.top() - this.yLine) - pdfDocument.indentation.indentTop;
                                    writableDirectElement.write(pdfWriter, pdfDocument);
                                    pdfDocument.currentHeight = f4;
                                }
                            }
                        }
                    }
                    if (i3 == 0 && element.getChunks().size() == 0) {
                        if (z3) {
                            i = 0;
                            Element element4 = (Element) ((Paragraph) element).get(0);
                            if ((element4 instanceof WritableDirectElement) && ((WritableDirectElement) element4).getDirectElementType() != 1) {
                            }
                        } else {
                            i = 0;
                            if (element instanceof Spaceable) {
                            }
                        }
                        i2 = i;
                    } else {
                        i = 0;
                    }
                    i3 = i;
                    i2 = i;
                }
                filledWidth = f;
                z2 = z;
                fMin = Math.min(fMin, this.yLine - pdfDiv.getActualHeight());
                z3 = element instanceof Paragraph;
                if (z3) {
                    while (r5.hasNext()) {
                        if (element3 instanceof WritableDirectElement) {
                            writableDirectElement = (WritableDirectElement) element3;
                            if (writableDirectElement.getDirectElementType() != 1) {
                            }
                        }
                    }
                }
                if (i3 == 0) {
                    i = 0;
                    i3 = i;
                } else {
                    i = 0;
                    i3 = i;
                }
                i2 = i;
            } else {
                element = element2;
                float f5 = filledWidth;
                float f6 = filledWidth2;
                if (this.minY > fMin) {
                    iM54go = 2;
                    list.add(0, element);
                    if (columnText != null) {
                        columnText.setText(null);
                    }
                    filledWidth2 = f6;
                    filledWidth = f5;
                    break;
                }
                if ((element instanceof Spaceable) && (i3 == 0 || !columnText.isIgnoreSpacingBefore() || ((Spaceable) element).getPaddingTop() != 0.0f)) {
                    this.yLine -= ((Spaceable) element).getSpacingBefore();
                }
                z2 = z;
                if (z2 && (element instanceof PdfPTable)) {
                    columnText.addElement(new PdfPTable((PdfPTable) element));
                } else {
                    columnText.addElement(element);
                }
                float f7 = this.yLine;
                if (f7 > fMin) {
                    columnText.setSimpleColumn(this.floatLeftX, f7, this.floatRightX, fMin);
                } else {
                    columnText.setSimpleColumn(this.floatLeftX, f7, this.floatRightX, this.minY);
                }
                columnText.setFilledWidth(0.0f);
                iM54go = columnText.m54go(z2);
                if (this.yLine > fMin) {
                    float f8 = this.floatLeftX;
                    float f9 = this.leftX;
                    if ((f8 > f9 || this.floatRightX < this.rightX) && (iM54go & 1) == 0) {
                        this.yLine = fMin;
                        this.floatLeftX = f9;
                        float f10 = this.rightX;
                        this.floatRightX = f10;
                        if (f6 == 0.0f || f5 == 0.0f) {
                            if (f6 > this.filledWidth) {
                                this.filledWidth = f6;
                            }
                            if (f5 > this.filledWidth) {
                                this.filledWidth = f5;
                            }
                        } else {
                            this.filledWidth = f10 - f9;
                        }
                        if (z2 && (element instanceof PdfPTable)) {
                            columnText.addElement(new PdfPTable((PdfPTable) element));
                        }
                        columnText.setSimpleColumn(this.floatLeftX, this.yLine, this.floatRightX, this.minY);
                        iM54go = columnText.m54go(z2);
                        float yLine = columnText.getYLine() + columnText.getDescender();
                        this.yLine = yLine;
                        if (columnText.getFilledWidth() > this.filledWidth) {
                            this.filledWidth = columnText.getFilledWidth();
                        }
                        fMin = yLine;
                        filledWidth = 0.0f;
                        filledWidth2 = 0.0f;
                    } else {
                        if (f5 > 0.0f) {
                            filledWidth = f5 + columnText.getFilledWidth();
                        } else {
                            if (f6 > 0.0f) {
                                filledWidth2 = f6 + columnText.getFilledWidth();
                                filledWidth = f5;
                            } else {
                                if (columnText.getFilledWidth() > this.filledWidth) {
                                    this.filledWidth = columnText.getFilledWidth();
                                }
                                filledWidth = f5;
                            }
                            float fMin2 = Math.min(columnText.getYLine() + columnText.getDescender(), fMin);
                            this.yLine = columnText.getYLine() + columnText.getDescender();
                            fMin = fMin2;
                        }
                        filledWidth2 = f6;
                        float fMin3 = Math.min(columnText.getYLine() + columnText.getDescender(), fMin);
                        this.yLine = columnText.getYLine() + columnText.getDescender();
                        fMin = fMin3;
                    }
                } else {
                    if (f5 > 0.0f) {
                        filledWidth = f5 + columnText.getFilledWidth();
                    } else {
                        if (f6 > 0.0f) {
                            filledWidth2 = f6 + columnText.getFilledWidth();
                            filledWidth = f5;
                        } else {
                            if (columnText.getFilledWidth() > this.filledWidth) {
                                this.filledWidth = columnText.getFilledWidth();
                            }
                            filledWidth = f5;
                        }
                        float fMin4 = Math.min(columnText.getYLine() + columnText.getDescender(), fMin);
                        this.yLine = columnText.getYLine() + columnText.getDescender();
                        fMin = fMin4;
                    }
                    filledWidth2 = f6;
                    float fMin5 = Math.min(columnText.getYLine() + columnText.getDescender(), fMin);
                    this.yLine = columnText.getYLine() + columnText.getDescender();
                    fMin = fMin5;
                }
                if ((iM54go & 1) == 0) {
                    if (!z2) {
                        list.addAll(0, columnText.getCompositeElements());
                        columnText.getCompositeElements().clear();
                        break;
                    }
                    list.add(0, element);
                    columnText.setText(null);
                    break;
                }
                columnText.setText(null);
                z3 = element instanceof Paragraph;
                if (z3) {
                    while (r5.hasNext()) {
                        if (element3 instanceof WritableDirectElement) {
                            writableDirectElement = (WritableDirectElement) element3;
                            if (writableDirectElement.getDirectElementType() != 1) {
                            }
                        }
                    }
                }
                if (i3 == 0) {
                    i = 0;
                    i3 = i;
                } else {
                    i = 0;
                    i3 = i;
                }
                i2 = i;
            }
        }
        if (filledWidth2 == 0.0f || filledWidth == 0.0f) {
            if (filledWidth2 > this.filledWidth) {
                this.filledWidth = filledWidth2;
            }
            if (filledWidth > this.filledWidth) {
                this.filledWidth = filledWidth;
            }
        } else {
            this.filledWidth = this.rightX - this.leftX;
        }
        this.yLine = fMin;
        this.floatLeftX = this.leftX;
        this.floatRightX = this.rightX;
        return iM54go;
    }
}
