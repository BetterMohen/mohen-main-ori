package com.itextpdf.text.pdf.codec.wmf;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Image;
import com.itextpdf.text.error_messages.MessageLocalization;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.codec.BmpImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import org.mozilla.thirdparty.com.google.android.exoplayer2.audio.WavUtil;
import org.opencv.p029ml.DTrees;

/* JADX INFO: loaded from: classes.dex */
public class MetaDo {
    public static final int META_ANIMATEPALETTE = 1078;
    public static final int META_ARC = 2071;
    public static final int META_BITBLT = 2338;
    public static final int META_CHORD = 2096;
    public static final int META_CREATEBRUSHINDIRECT = 764;
    public static final int META_CREATEFONTINDIRECT = 763;
    public static final int META_CREATEPALETTE = 247;
    public static final int META_CREATEPATTERNBRUSH = 505;
    public static final int META_CREATEPENINDIRECT = 762;
    public static final int META_CREATEREGION = 1791;
    public static final int META_DELETEOBJECT = 496;
    public static final int META_DIBBITBLT = 2368;
    public static final int META_DIBCREATEPATTERNBRUSH = 322;
    public static final int META_DIBSTRETCHBLT = 2881;
    public static final int META_ELLIPSE = 1048;
    public static final int META_ESCAPE = 1574;
    public static final int META_EXCLUDECLIPRECT = 1045;
    public static final int META_EXTFLOODFILL = 1352;
    public static final int META_EXTTEXTOUT = 2610;
    public static final int META_FILLREGION = 552;
    public static final int META_FLOODFILL = 1049;
    public static final int META_FRAMEREGION = 1065;
    public static final int META_INTERSECTCLIPRECT = 1046;
    public static final int META_INVERTREGION = 298;
    public static final int META_LINETO = 531;
    public static final int META_MOVETO = 532;
    public static final int META_OFFSETCLIPRGN = 544;
    public static final int META_OFFSETVIEWPORTORG = 529;
    public static final int META_OFFSETWINDOWORG = 527;
    public static final int META_PAINTREGION = 299;
    public static final int META_PATBLT = 1565;
    public static final int META_PIE = 2074;
    public static final int META_POLYGON = 804;
    public static final int META_POLYLINE = 805;
    public static final int META_POLYPOLYGON = 1336;
    public static final int META_REALIZEPALETTE = 53;
    public static final int META_RECTANGLE = 1051;
    public static final int META_RESIZEPALETTE = 313;
    public static final int META_RESTOREDC = 295;
    public static final int META_ROUNDRECT = 1564;
    public static final int META_SAVEDC = 30;
    public static final int META_SCALEVIEWPORTEXT = 1042;
    public static final int META_SCALEWINDOWEXT = 1040;
    public static final int META_SELECTCLIPREGION = 300;
    public static final int META_SELECTOBJECT = 301;
    public static final int META_SELECTPALETTE = 564;
    public static final int META_SETBKCOLOR = 513;
    public static final int META_SETBKMODE = 258;
    public static final int META_SETDIBTODEV = 3379;
    public static final int META_SETMAPMODE = 259;
    public static final int META_SETMAPPERFLAGS = 561;
    public static final int META_SETPALENTRIES = 55;
    public static final int META_SETPIXEL = 1055;
    public static final int META_SETPOLYFILLMODE = 262;
    public static final int META_SETRELABS = 261;
    public static final int META_SETROP2 = 260;
    public static final int META_SETSTRETCHBLTMODE = 263;
    public static final int META_SETTEXTALIGN = 302;
    public static final int META_SETTEXTCHAREXTRA = 264;
    public static final int META_SETTEXTCOLOR = 521;
    public static final int META_SETTEXTJUSTIFICATION = 522;
    public static final int META_SETVIEWPORTEXT = 526;
    public static final int META_SETVIEWPORTORG = 525;
    public static final int META_SETWINDOWEXT = 524;
    public static final int META_SETWINDOWORG = 523;
    public static final int META_STRETCHBLT = 2851;
    public static final int META_STRETCHDIB = 3907;
    public static final int META_TEXTOUT = 1313;
    int bottom;

    /* JADX INFO: renamed from: cb */
    public PdfContentByte f466cb;

    /* JADX INFO: renamed from: in */
    public InputMeta f467in;
    int inch;
    int left;
    int right;
    MetaState state = new MetaState();
    int top;

    public MetaDo(InputStream inputStream, PdfContentByte pdfContentByte) {
        this.f466cb = pdfContentByte;
        this.f467in = new InputMeta(inputStream);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x00bf  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v54, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v89, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v114 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54, types: [int] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [int] */
    /* JADX WARN: Type inference failed for: r4v64 */
    /* JADX WARN: Type inference failed for: r9v1, types: [com.itextpdf.text.pdf.codec.wmf.MetaDo] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [com.itextpdf.text.pdf.codec.wmf.MetaDo] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public void readAll() throws DocumentException, IOException {
        boolean z;
        int i;
        int i2;
        String str;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        String str2;
        MetaDo metaDo = this;
        int i8 = 0;
        if (metaDo.f467in.readInt() != -1698247209) {
            throw new DocumentException(MessageLocalization.getComposedMessage("not.a.placeable.windows.metafile", new Object[0]));
        }
        metaDo.f467in.readWord();
        metaDo.left = metaDo.f467in.readShort();
        metaDo.top = metaDo.f467in.readShort();
        metaDo.right = metaDo.f467in.readShort();
        metaDo.bottom = metaDo.f467in.readShort();
        int word = metaDo.f467in.readWord();
        metaDo.inch = word;
        metaDo.state.setScalingX(((metaDo.right - metaDo.left) / word) * 72.0f);
        metaDo.state.setScalingY(((metaDo.bottom - metaDo.top) / metaDo.inch) * 72.0f);
        metaDo.state.setOffsetWx(metaDo.left);
        metaDo.state.setOffsetWy(metaDo.top);
        metaDo.state.setExtentWx(metaDo.right - metaDo.left);
        metaDo.state.setExtentWy(metaDo.bottom - metaDo.top);
        metaDo.f467in.readInt();
        metaDo.f467in.readWord();
        metaDo.f467in.skip(18);
        boolean z2 = true;
        metaDo.f466cb.setLineCap(1);
        metaDo.f466cb.setLineJoin(1);
        ?? r9 = metaDo;
        while (true) {
            int length = r9.f467in.getLength();
            int i9 = r9.f467in.readInt();
            if (i9 >= 3) {
                int word2 = r9.f467in.readWord();
                switch (word2) {
                    case 30:
                        z = z2;
                        i = length;
                        r9.state.saveState(r9.f466cb);
                        break;
                    case META_CREATEPALETTE /* 247 */:
                    case 322:
                    case META_CREATEREGION /* 1791 */:
                        z = z2;
                        i = length;
                        r9.state.addMetaObject(new MetaObject());
                        break;
                    case 258:
                        z = z2;
                        i = length;
                        r9.state.setBackgroundMode(r9.f467in.readWord());
                        break;
                    case 262:
                        z = z2;
                        i = length;
                        r9.state.setPolyFillMode(r9.f467in.readWord());
                        break;
                    case META_RESTOREDC /* 295 */:
                        z = z2;
                        i = length;
                        r9.state.restoreState(r9.f467in.readShort(), r9.f466cb);
                        break;
                    case 301:
                        z = z2;
                        i = length;
                        r9.state.selectMetaObject(r9.f467in.readWord(), r9.f466cb);
                        break;
                    case 302:
                        z = z2;
                        i = length;
                        r9.state.setTextAlign(r9.f467in.readWord());
                        break;
                    case META_DELETEOBJECT /* 496 */:
                        z = z2;
                        i = length;
                        r9.state.deleteMetaObject(r9.f467in.readWord());
                        break;
                    case 513:
                        z = z2;
                        i = length;
                        r9.state.setCurrentBackgroundColor(r9.f467in.readColor());
                        break;
                    case 521:
                        z = z2;
                        i = length;
                        r9.state.setCurrentTextColor(r9.f467in.readColor());
                        break;
                    case META_SETWINDOWORG /* 523 */:
                        z = z2;
                        i = length;
                        r9.state.setOffsetWy(r9.f467in.readShort());
                        r9.state.setOffsetWx(r9.f467in.readShort());
                        break;
                    case META_SETWINDOWEXT /* 524 */:
                        z = z2;
                        i = length;
                        r9.state.setExtentWy(r9.f467in.readShort());
                        r9.state.setExtentWx(r9.f467in.readShort());
                        break;
                    case 531:
                        z = z2;
                        i = length;
                        int i10 = r9.f467in.readShort();
                        int i11 = r9.f467in.readShort();
                        Point currentPoint = r9.state.getCurrentPoint();
                        r9.f466cb.moveTo(r9.state.transformX(currentPoint.f468x), r9.state.transformY(currentPoint.f469y));
                        r9.f466cb.lineTo(r9.state.transformX(i11), r9.state.transformY(i10));
                        r9.f466cb.stroke();
                        r9.state.setCurrentPoint(new Point(i11, i10));
                        break;
                    case 532:
                        z = z2;
                        i = length;
                        r9.state.setCurrentPoint(new Point(r9.f467in.readShort(), r9.f467in.readShort()));
                        break;
                    case META_CREATEPENINDIRECT /* 762 */:
                        z = z2;
                        i = length;
                        MetaPen metaPen = new MetaPen();
                        metaPen.init(r9.f467in);
                        r9.state.addMetaObject(metaPen);
                        break;
                    case META_CREATEFONTINDIRECT /* 763 */:
                        z = z2;
                        i = length;
                        MetaFont metaFont = new MetaFont();
                        metaFont.init(r9.f467in);
                        r9.state.addMetaObject(metaFont);
                        break;
                    case META_CREATEBRUSHINDIRECT /* 764 */:
                        z = z2;
                        i = length;
                        MetaBrush metaBrush = new MetaBrush();
                        metaBrush.init(r9.f467in);
                        r9.state.addMetaObject(metaBrush);
                        break;
                    case META_POLYGON /* 804 */:
                        z = z2;
                        i = length;
                        if (!r9.isNullStrokeFill(i8)) {
                            int word3 = r9.f467in.readWord();
                            int i12 = r9.f467in.readShort();
                            int i13 = r9.f467in.readShort();
                            r9.f466cb.moveTo(r9.state.transformX(i12), r9.state.transformY(i13));
                            for (?? r4 = z; r4 < word3; r4++) {
                                r9.f466cb.lineTo(r9.state.transformX(r9.f467in.readShort()), r9.state.transformY(r9.f467in.readShort()));
                            }
                            r9.f466cb.lineTo(r9.state.transformX(i12), r9.state.transformY(i13));
                            strokeAndFill();
                        }
                        break;
                    case META_POLYLINE /* 805 */:
                        z = z2;
                        i = length;
                        r9.state.setLineJoinPolygon(r9.f466cb);
                        int word4 = r9.f467in.readWord();
                        r9.f466cb.moveTo(r9.state.transformX(r9.f467in.readShort()), r9.state.transformY(r9.f467in.readShort()));
                        for (?? r2 = z; r2 < word4; r2++) {
                            r9.f466cb.lineTo(r9.state.transformX(r9.f467in.readShort()), r9.state.transformY(r9.f467in.readShort()));
                        }
                        r9.f466cb.stroke();
                        break;
                    case 1046:
                        z = z2;
                        i = length;
                        float fTransformY = r9.state.transformY(r9.f467in.readShort());
                        float fTransformX = r9.state.transformX(r9.f467in.readShort());
                        float fTransformY2 = r9.state.transformY(r9.f467in.readShort());
                        float fTransformX2 = r9.state.transformX(r9.f467in.readShort());
                        r9.f466cb.rectangle(fTransformX2, fTransformY, fTransformX - fTransformX2, fTransformY2 - fTransformY);
                        r9.f466cb.eoClip();
                        r9.f466cb.newPath();
                        break;
                    case META_ELLIPSE /* 1048 */:
                        z = z2;
                        i = length;
                        if (!r9.isNullStrokeFill(r9.state.getLineNeutral())) {
                            r9.f466cb.arc(r9.state.transformX(r9.f467in.readShort()), r9.state.transformY(r9.f467in.readShort()), r9.state.transformX(r9.f467in.readShort()), r9.state.transformY(r9.f467in.readShort()), 0.0f, 360.0f);
                            strokeAndFill();
                        }
                        break;
                    case META_RECTANGLE /* 1051 */:
                        z = z2;
                        i = length;
                        if (!r9.isNullStrokeFill(z)) {
                            float fTransformY3 = r9.state.transformY(r9.f467in.readShort());
                            float fTransformX3 = r9.state.transformX(r9.f467in.readShort());
                            float fTransformY4 = r9.state.transformY(r9.f467in.readShort());
                            float fTransformX4 = r9.state.transformX(r9.f467in.readShort());
                            r9.f466cb.rectangle(fTransformX4, fTransformY3, fTransformX3 - fTransformX4, fTransformY4 - fTransformY3);
                            strokeAndFill();
                        }
                        break;
                    case META_SETPIXEL /* 1055 */:
                        i = length;
                        BaseColor color = r9.f467in.readColor();
                        int i14 = r9.f467in.readShort();
                        int i15 = r9.f467in.readShort();
                        r9.f466cb.saveState();
                        r9.f466cb.setColorFill(color);
                        r9.f466cb.rectangle(r9.state.transformX(i15), r9.state.transformY(i14), 0.2f, 0.2f);
                        r9.f466cb.fill();
                        r9.f466cb.restoreState();
                        r9 = r9;
                        z = true;
                        break;
                    case META_TEXTOUT /* 1313 */:
                        i = length;
                        int word5 = r9.f467in.readWord();
                        byte[] bArr = new byte[word5];
                        int i16 = 0;
                        while (i16 < word5) {
                            byte b = (byte) r9.f467in.readByte();
                            if (b != 0) {
                                bArr[i16] = b;
                                i16++;
                            }
                        }
                        try {
                            i2 = 0;
                            try {
                                str = new String(bArr, 0, i16, "Cp1252");
                            } catch (UnsupportedEncodingException unused) {
                                str = new String(bArr, i2, i16);
                            }
                        } catch (UnsupportedEncodingException unused2) {
                            i2 = 0;
                        }
                        r9.f467in.skip(((word5 + 1) & WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE) - i16);
                        outputText(r9.f467in.readShort(), r9.f467in.readShort(), 0, 0, 0, 0, 0, str);
                        r9 = r9;
                        z = true;
                        break;
                    case META_POLYPOLYGON /* 1336 */:
                        i = length;
                        boolean zIsNullStrokeFill = r9.isNullStrokeFill(i8);
                        r9 = r9;
                        if (!zIsNullStrokeFill) {
                            int word6 = r9.f467in.readWord();
                            int[] iArr = new int[word6];
                            for (int i17 = 0; i17 < word6; i17++) {
                                iArr[i17] = r9.f467in.readWord();
                            }
                            for (int i18 = 0; i18 < word6; i18++) {
                                int i19 = iArr[i18];
                                int i20 = r9.f467in.readShort();
                                int i21 = r9.f467in.readShort();
                                r9.f466cb.moveTo(r9.state.transformX(i20), r9.state.transformY(i21));
                                for (int i22 = 1; i22 < i19; i22++) {
                                    r9.f466cb.lineTo(r9.state.transformX(r9.f467in.readShort()), r9.state.transformY(r9.f467in.readShort()));
                                }
                                r9.f466cb.lineTo(r9.state.transformX(i20), r9.state.transformY(i21));
                            }
                            strokeAndFill();
                            r9 = r9;
                        }
                        z = true;
                        break;
                    case META_ROUNDRECT /* 1564 */:
                        i = length;
                        boolean zIsNullStrokeFill2 = r9.isNullStrokeFill(z2);
                        r9 = r9;
                        if (!zIsNullStrokeFill2) {
                            float fTransformY5 = r9.state.transformY(0) - r9.state.transformY(r9.f467in.readShort());
                            float fTransformX5 = r9.state.transformX(r9.f467in.readShort()) - r9.state.transformX(0);
                            float fTransformY6 = r9.state.transformY(r9.f467in.readShort());
                            float fTransformX6 = r9.state.transformX(r9.f467in.readShort());
                            float fTransformY7 = r9.state.transformY(r9.f467in.readShort());
                            float fTransformX7 = r9.state.transformX(r9.f467in.readShort());
                            r9.f466cb.roundRectangle(fTransformX7, fTransformY6, fTransformX6 - fTransformX7, fTransformY7 - fTransformY6, (fTransformY5 + fTransformX5) / 4.0f);
                            strokeAndFill();
                            r9 = r9;
                        }
                        z = true;
                        break;
                    case META_ARC /* 2071 */:
                        i = length;
                        boolean zIsNullStrokeFill3 = r9.isNullStrokeFill(r9.state.getLineNeutral());
                        r9 = r9;
                        if (!zIsNullStrokeFill3) {
                            float fTransformY8 = r9.state.transformY(r9.f467in.readShort());
                            float fTransformX8 = r9.state.transformX(r9.f467in.readShort());
                            float fTransformY9 = r9.state.transformY(r9.f467in.readShort());
                            float fTransformX9 = r9.state.transformX(r9.f467in.readShort());
                            float fTransformY10 = r9.state.transformY(r9.f467in.readShort());
                            float fTransformX10 = r9.state.transformX(r9.f467in.readShort());
                            float fTransformY11 = r9.state.transformY(r9.f467in.readShort());
                            float fTransformX11 = r9.state.transformX(r9.f467in.readShort());
                            float f = (fTransformX10 + fTransformX11) / 2.0f;
                            float f2 = (fTransformY11 + fTransformY10) / 2.0f;
                            float arc = getArc(f, f2, fTransformX9, fTransformY9);
                            float arc2 = getArc(f, f2, fTransformX8, fTransformY8) - arc;
                            if (arc2 <= 0.0f) {
                                arc2 += 360.0f;
                            }
                            r9.f466cb.arc(fTransformX11, fTransformY10, fTransformX10, fTransformY11, arc, arc2);
                            r9.f466cb.stroke();
                            r9 = r9;
                        }
                        z = true;
                        break;
                    case META_PIE /* 2074 */:
                        i = length;
                        boolean zIsNullStrokeFill4 = r9.isNullStrokeFill(r9.state.getLineNeutral());
                        r9 = r9;
                        if (!zIsNullStrokeFill4) {
                            float fTransformY12 = r9.state.transformY(r9.f467in.readShort());
                            float fTransformX12 = r9.state.transformX(r9.f467in.readShort());
                            float fTransformY13 = r9.state.transformY(r9.f467in.readShort());
                            float fTransformX13 = r9.state.transformX(r9.f467in.readShort());
                            float fTransformY14 = r9.state.transformY(r9.f467in.readShort());
                            float fTransformX14 = r9.state.transformX(r9.f467in.readShort());
                            float fTransformY15 = r9.state.transformY(r9.f467in.readShort());
                            float fTransformX15 = r9.state.transformX(r9.f467in.readShort());
                            float f3 = (fTransformX14 + fTransformX15) / 2.0f;
                            float f4 = (fTransformY15 + fTransformY14) / 2.0f;
                            double arc3 = getArc(f3, f4, fTransformX13, fTransformY13);
                            double arc4 = ((double) getArc(f3, f4, fTransformX12, fTransformY12)) - arc3;
                            if (arc4 <= 0.0d) {
                                arc4 += 360.0d;
                            }
                            ArrayList<double[]> arrayListBezierArc = PdfContentByte.bezierArc(fTransformX15, fTransformY14, fTransformX14, fTransformY15, arc3, arc4);
                            r9 = r9;
                            if (!arrayListBezierArc.isEmpty()) {
                                double[] dArr = arrayListBezierArc.get(0);
                                r9.f466cb.moveTo(f3, f4);
                                r9.f466cb.lineTo(dArr[0], dArr[1]);
                                for (int i23 = 0; i23 < arrayListBezierArc.size(); i23++) {
                                    double[] dArr2 = arrayListBezierArc.get(i23);
                                    r9.f466cb.curveTo(dArr2[2], dArr2[3], dArr2[4], dArr2[5], dArr2[6], dArr2[7]);
                                }
                                r9.f466cb.lineTo(f3, f4);
                                strokeAndFill();
                                r9 = r9;
                            }
                        }
                        z = true;
                        break;
                    case META_CHORD /* 2096 */:
                        if (r9.isNullStrokeFill(r9.state.getLineNeutral())) {
                            z = z2;
                            i = length;
                        } else {
                            float fTransformY16 = r9.state.transformY(r9.f467in.readShort());
                            float fTransformX16 = r9.state.transformX(r9.f467in.readShort());
                            float fTransformY17 = r9.state.transformY(r9.f467in.readShort());
                            float fTransformX17 = r9.state.transformX(r9.f467in.readShort());
                            float fTransformY18 = r9.state.transformY(r9.f467in.readShort());
                            float fTransformX18 = r9.state.transformX(r9.f467in.readShort());
                            float fTransformY19 = r9.state.transformY(r9.f467in.readShort());
                            float fTransformX19 = r9.state.transformX(r9.f467in.readShort());
                            double d = (fTransformX18 + fTransformX19) / 2.0f;
                            double d2 = (fTransformY19 + fTransformY18) / 2.0f;
                            i = length;
                            double arc5 = getArc(d, d2, fTransformX17, fTransformY17);
                            double arc6 = getArc(d, d2, fTransformX16, fTransformY16) - arc5;
                            if (arc6 <= 0.0d) {
                                arc6 += 360.0d;
                            }
                            ArrayList<double[]> arrayListBezierArc2 = PdfContentByte.bezierArc(fTransformX19, fTransformY18, fTransformX18, fTransformY19, arc5, arc6);
                            if (arrayListBezierArc2.isEmpty()) {
                                z = true;
                                r9 = this;
                            } else {
                                double[] dArr3 = arrayListBezierArc2.get(0);
                                double d3 = dArr3[0];
                                double d4 = dArr3[1];
                                MetaDo metaDo2 = this;
                                metaDo2.f466cb.moveTo(d3, d4);
                                for (int i24 = 0; i24 < arrayListBezierArc2.size(); i24++) {
                                    double[] dArr4 = arrayListBezierArc2.get(i24);
                                    metaDo2.f466cb.curveTo(dArr4[2], dArr4[3], dArr4[4], dArr4[5], dArr4[6], dArr4[7]);
                                }
                                metaDo2.f466cb.lineTo(d3, d4);
                                strokeAndFill();
                                r9 = metaDo2;
                                z = true;
                            }
                        }
                        break;
                    case META_EXTTEXTOUT /* 2610 */:
                        int i25 = r9.f467in.readShort();
                        int i26 = r9.f467in.readShort();
                        int word7 = r9.f467in.readWord();
                        int word8 = r9.f467in.readWord();
                        if ((word8 & 6) != 0) {
                            i3 = r9.f467in.readShort();
                            i4 = r9.f467in.readShort();
                            i5 = r9.f467in.readShort();
                            i6 = r9.f467in.readShort();
                        } else {
                            i3 = 0;
                            i4 = 0;
                            i5 = 0;
                            i6 = 0;
                        }
                        byte[] bArr2 = new byte[word7];
                        int i27 = 0;
                        while (i27 < word7) {
                            byte b2 = (byte) r9.f467in.readByte();
                            if (b2 != 0) {
                                bArr2[i27] = b2;
                                i27++;
                            }
                        }
                        try {
                            i7 = 0;
                            try {
                                str2 = new String(bArr2, 0, i27, "Cp1252");
                            } catch (UnsupportedEncodingException unused3) {
                                str2 = new String(bArr2, i7, i27);
                            }
                        } catch (UnsupportedEncodingException unused4) {
                            i7 = 0;
                        }
                        outputText(i26, i25, word8, i3, i4, i5, i6, str2);
                        z = z2;
                        i = length;
                        break;
                    case META_DIBSTRETCHBLT /* 2881 */:
                    case META_STRETCHDIB /* 3907 */:
                        r9.f467in.readInt();
                        if (word2 == 3907) {
                            r9.f467in.readWord();
                        }
                        int i28 = r9.f467in.readShort();
                        int i29 = r9.f467in.readShort();
                        int i30 = r9.f467in.readShort();
                        int i31 = r9.f467in.readShort();
                        float fTransformY20 = r9.state.transformY(r9.f467in.readShort()) - r9.state.transformY(i8);
                        float fTransformX20 = r9.state.transformX(r9.f467in.readShort()) - r9.state.transformX(i8);
                        float fTransformY21 = r9.state.transformY(r9.f467in.readShort());
                        float fTransformX21 = r9.state.transformX(r9.f467in.readShort());
                        int length2 = (i9 * 2) - (r9.f467in.getLength() - length);
                        byte[] bArr3 = new byte[length2];
                        for (int i32 = i8; i32 < length2; i32++) {
                            bArr3[i32] = (byte) r9.f467in.readByte();
                        }
                        try {
                            Image image = BmpImage.getImage(new ByteArrayInputStream(bArr3), z2, length2);
                            r9.f466cb.saveState();
                            r9.f466cb.rectangle(fTransformX21, fTransformY21, fTransformX20, fTransformY20);
                            r9.f466cb.clip();
                            r9.f466cb.newPath();
                            float f5 = i29;
                            float f6 = i28;
                            image.scaleAbsolute((image.getWidth() * fTransformX20) / f5, ((-fTransformY20) * image.getHeight()) / f6);
                            image.setAbsolutePosition(fTransformX21 - ((fTransformX20 * i31) / f5), (fTransformY21 + ((fTransformY20 * i30) / f6)) - image.getScaledHeight());
                            r9.f466cb.addImage(image);
                            r9.f466cb.restoreState();
                            break;
                        } catch (Exception unused5) {
                        }
                        z = z2;
                        i = length;
                        break;
                    default:
                        z = z2;
                        i = length;
                        break;
                }
                InputMeta inputMeta = r9.f467in;
                inputMeta.skip((i9 * 2) - (inputMeta.getLength() - i));
                z2 = z;
                i8 = 0;
                r9 = r9;
            } else {
                r9.state.cleanup(r9.f466cb);
                return;
            }
        }
    }

    public void outputText(int i, int i2, int i3, int i4, int i5, int i6, int i7, String str) {
        float f;
        MetaFont currentFont = this.state.getCurrentFont();
        float fTransformX = this.state.transformX(i);
        float fTransformY = this.state.transformY(i2);
        double dTransformAngle = this.state.transformAngle(currentFont.getAngle());
        float fSin = (float) Math.sin(dTransformAngle);
        float fCos = (float) Math.cos(dTransformAngle);
        float fontSize = currentFont.getFontSize(this.state);
        BaseFont font = currentFont.getFont();
        int textAlign = this.state.getTextAlign();
        float widthPoint = font.getWidthPoint(str, fontSize);
        float fontDescriptor = font.getFontDescriptor(3, fontSize);
        float fontDescriptor2 = font.getFontDescriptor(8, fontSize);
        this.f466cb.saveState();
        this.f466cb.concatCTM(fCos, fSin, -fSin, fCos, fTransformX, fTransformY);
        float f2 = 0.0f;
        if ((textAlign & 6) == 6) {
            f = (-widthPoint) / 2.0f;
        } else {
            f = (textAlign & 2) == 2 ? -widthPoint : 0.0f;
        }
        if ((textAlign & 24) != 24) {
            f2 = (textAlign & 8) == 8 ? -fontDescriptor : -fontDescriptor2;
        }
        if (this.state.getBackgroundMode() == 2) {
            this.f466cb.setColorFill(this.state.getCurrentBackgroundColor());
            this.f466cb.rectangle(f, f2 + fontDescriptor, widthPoint, fontDescriptor2 - fontDescriptor);
            this.f466cb.fill();
        }
        this.f466cb.setColorFill(this.state.getCurrentTextColor());
        this.f466cb.beginText();
        this.f466cb.setFontAndSize(font, fontSize);
        this.f466cb.setTextMatrix(f, f2);
        this.f466cb.showText(str);
        this.f466cb.endText();
        if (currentFont.isUnderline()) {
            this.f466cb.rectangle(f, f2 - (fontSize / 4.0f), widthPoint, fontSize / 15.0f);
            this.f466cb.fill();
        }
        if (currentFont.isStrikeout()) {
            this.f466cb.rectangle(f, f2 + (fontSize / 3.0f), widthPoint, fontSize / 15.0f);
            this.f466cb.fill();
        }
        this.f466cb.restoreState();
    }

    public boolean isNullStrokeFill(boolean z) {
        MetaPen currentPen = this.state.getCurrentPen();
        MetaBrush currentBrush = this.state.getCurrentBrush();
        boolean z2 = currentPen.getStyle() == 5;
        int style = currentBrush.getStyle();
        boolean z3 = z2 && !(style == 0 || (style == 2 && this.state.getBackgroundMode() == 2));
        if (!z2) {
            if (z) {
                this.state.setLineJoinRectangle(this.f466cb);
            } else {
                this.state.setLineJoinPolygon(this.f466cb);
            }
        }
        return z3;
    }

    public void strokeAndFill() {
        MetaPen currentPen = this.state.getCurrentPen();
        MetaBrush currentBrush = this.state.getCurrentBrush();
        int style = currentPen.getStyle();
        int style2 = currentBrush.getStyle();
        if (style == 5) {
            this.f466cb.closePath();
            if (this.state.getPolyFillMode() == 1) {
                this.f466cb.eoFill();
                return;
            } else {
                this.f466cb.fill();
                return;
            }
        }
        if (style2 == 0 || (style2 == 2 && this.state.getBackgroundMode() == 2)) {
            if (this.state.getPolyFillMode() == 1) {
                this.f466cb.closePathEoFillStroke();
                return;
            } else {
                this.f466cb.closePathFillStroke();
                return;
            }
        }
        this.f466cb.closePathStroke();
    }

    static float getArc(float f, float f2, float f3, float f4) {
        return (float) getArc(f, f2, f3, f4);
    }

    static double getArc(double d, double d2, double d3, double d4) {
        double dAtan2 = Math.atan2(d4 - d2, d3 - d);
        if (dAtan2 < 0.0d) {
            dAtan2 += 6.283185307179586d;
        }
        return (float) ((dAtan2 / 3.141592653589793d) * 180.0d);
    }

    public static byte[] wrapBMP(Image image) throws IOException {
        byte[] originalData;
        if (image.getOriginalType() != 4) {
            throw new IOException(MessageLocalization.getComposedMessage("only.bmp.can.be.wrapped.in.wmf", new Object[0]));
        }
        if (image.getOriginalData() == null) {
            InputStream inputStreamOpenStream = image.getUrl().openStream();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                int i = inputStreamOpenStream.read();
                if (i == -1) {
                    break;
                }
                byteArrayOutputStream.write(i);
            }
            inputStreamOpenStream.close();
            originalData = byteArrayOutputStream.toByteArray();
        } else {
            originalData = image.getOriginalData();
        }
        int length = ((originalData.length - 14) + 1) >>> 1;
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        writeWord(byteArrayOutputStream2, 1);
        writeWord(byteArrayOutputStream2, 9);
        writeWord(byteArrayOutputStream2, DTrees.PREDICT_MASK);
        writeDWord(byteArrayOutputStream2, length + 36 + 3);
        writeWord(byteArrayOutputStream2, 1);
        writeDWord(byteArrayOutputStream2, length + 14);
        writeWord(byteArrayOutputStream2, 0);
        writeDWord(byteArrayOutputStream2, 4);
        writeWord(byteArrayOutputStream2, 259);
        writeWord(byteArrayOutputStream2, 8);
        writeDWord(byteArrayOutputStream2, 5);
        writeWord(byteArrayOutputStream2, META_SETWINDOWORG);
        writeWord(byteArrayOutputStream2, 0);
        writeWord(byteArrayOutputStream2, 0);
        writeDWord(byteArrayOutputStream2, 5);
        writeWord(byteArrayOutputStream2, META_SETWINDOWEXT);
        writeWord(byteArrayOutputStream2, (int) image.getHeight());
        writeWord(byteArrayOutputStream2, (int) image.getWidth());
        writeDWord(byteArrayOutputStream2, length + 13);
        writeWord(byteArrayOutputStream2, META_DIBSTRETCHBLT);
        writeDWord(byteArrayOutputStream2, 13369376);
        writeWord(byteArrayOutputStream2, (int) image.getHeight());
        writeWord(byteArrayOutputStream2, (int) image.getWidth());
        writeWord(byteArrayOutputStream2, 0);
        writeWord(byteArrayOutputStream2, 0);
        writeWord(byteArrayOutputStream2, (int) image.getHeight());
        writeWord(byteArrayOutputStream2, (int) image.getWidth());
        writeWord(byteArrayOutputStream2, 0);
        writeWord(byteArrayOutputStream2, 0);
        byteArrayOutputStream2.write(originalData, 14, originalData.length - 14);
        if ((originalData.length & 1) == 1) {
            byteArrayOutputStream2.write(0);
        }
        writeDWord(byteArrayOutputStream2, 3);
        writeWord(byteArrayOutputStream2, 0);
        byteArrayOutputStream2.close();
        return byteArrayOutputStream2.toByteArray();
    }

    public static void writeWord(OutputStream outputStream, int i) throws IOException {
        outputStream.write(i & 255);
        outputStream.write((i >>> 8) & 255);
    }

    public static void writeDWord(OutputStream outputStream, int i) throws IOException {
        writeWord(outputStream, i & 65535);
        writeWord(outputStream, (i >>> 16) & 65535);
    }
}
