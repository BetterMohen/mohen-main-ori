package com.mohen.edu.main.locus.transfer;

import com.itextpdf.text.pdf.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes.dex */
public class StrokeToEbenEncoder {
    private int _strokesCount = 0;
    private int _pointsCount = 0;
    private int _pressuresCount = 0;
    private int _verbsCount = 0;

    private byte[] EncodeStrokePath222(Stroke stroke) {
        return null;
    }

    private byte[] EncodeFloatToByte(float f) {
        ArrayList arrayList = new ArrayList();
        arrayList.add((byte) 0);
        arrayList.add((byte) 0);
        int i = (int) f;
        float f2 = f - i;
        int i2 = i & 4095;
        arrayList.set(1, Byte.valueOf((byte) ((i2 & 4095) >> 4)));
        arrayList.set(0, Byte.valueOf((byte) ((i2 & 15) << 4)));
        int i3 = 0;
        for (int i4 = 0; i4 < 4; i4++) {
            float f3 = f2 * 2.0f;
            i3 = (i3 << 1) | ((int) f3);
            f2 = f3 - (i3 & 1);
        }
        arrayList.set(0, Byte.valueOf((byte) ((((Byte) arrayList.get(0)).byteValue() | (i3 & 15)) & 255)));
        byte[] bArr = new byte[arrayList.size()];
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            bArr[i5] = ((Byte) arrayList.get(i5)).byteValue();
        }
        arrayList.clear();
        return bArr;
    }

    private byte[] EncodeIntToByte(int i) {
        int i2 = 1;
        int i3 = i;
        while (true) {
            i3 >>= 7;
            if (i3 <= 0) {
                break;
            }
            i2++;
        }
        byte[] bArr = new byte[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            byte b = (byte) ((i >> (i4 * 7)) & 127);
            if (i4 != i2 - 1) {
                b = (byte) (b | ByteCompanionObject.MIN_VALUE);
            }
            bArr[i4] = b;
        }
        return bArr;
    }

    private byte[] EncodePoints(List<StylusPoint> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        int size = list.size();
        byte[] bArrEncodeIntToByte = EncodeIntToByte(size);
        byte[] bArrEncodeIntToByte2 = EncodeIntToByte((size << 2) + bArrEncodeIntToByte.length + 1);
        int length = bArrEncodeIntToByte2.length + bArrEncodeIntToByte.length + 2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < size; i++) {
            for (int i2 = 0; i2 < EncodeFloatToByte((float) list.get(i).getX()).length; i2++) {
                arrayList.add(Byte.valueOf(EncodeFloatToByte((float) list.get(i).getX())[i2]));
            }
            for (int i3 = 0; i3 < EncodeFloatToByte((float) list.get(i).getY()).length; i3++) {
                arrayList2.add(Byte.valueOf(EncodeFloatToByte((float) list.get(i).getY())[i3]));
            }
        }
        byte[] bArr = new byte[length + arrayList.size() + arrayList2.size()];
        bArr[0] = 50;
        int i4 = 0;
        while (i4 < bArrEncodeIntToByte2.length) {
            int i5 = i4 + 1;
            bArr[i5] = bArrEncodeIntToByte2[i4];
            i4 = i5;
        }
        for (int i6 = 0; i6 < bArrEncodeIntToByte.length; i6++) {
            bArr[bArrEncodeIntToByte2.length + 1 + i6] = bArrEncodeIntToByte[i6];
        }
        bArr[bArrEncodeIntToByte2.length + 1 + bArrEncodeIntToByte.length] = 64;
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            bArr[bArrEncodeIntToByte2.length + 1 + bArrEncodeIntToByte.length + 1 + i7] = ((Byte) arrayList.get(i7)).byteValue();
        }
        for (int i8 = 0; i8 < arrayList2.size(); i8++) {
            bArr[bArrEncodeIntToByte2.length + 1 + bArrEncodeIntToByte.length + 1 + arrayList.size() + i8] = ((Byte) arrayList2.get(i8)).byteValue();
        }
        this._pointsCount += size;
        return bArr;
    }

    private byte[] EncodePressures(List<StylusPoint> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        int size = list.size();
        byte[] bArrEncodeIntToByte = EncodeIntToByte(size);
        byte[] bArrEncodeIntToByte2 = EncodeIntToByte(bArrEncodeIntToByte.length + 1 + size);
        byte[] bArr = new byte[bArrEncodeIntToByte2.length + 2 + bArrEncodeIntToByte.length + list.size()];
        bArr[0] = 51;
        int i = 0;
        while (i < bArrEncodeIntToByte2.length) {
            int i2 = i + 1;
            bArr[i2] = bArrEncodeIntToByte2[i];
            i = i2;
        }
        for (int i3 = 0; i3 < bArrEncodeIntToByte.length; i3++) {
            bArr[bArrEncodeIntToByte2.length + 1 + i3] = bArrEncodeIntToByte[i3];
        }
        bArr[bArrEncodeIntToByte2.length + 1 + bArrEncodeIntToByte.length] = 64;
        for (int i4 = 0; i4 < list.size(); i4++) {
            bArr[bArrEncodeIntToByte2.length + 1 + bArrEncodeIntToByte.length + 1 + i4] = (byte) (list.get(i4).PressureFactor * 255.0f);
        }
        this._pressuresCount += size;
        return bArr;
    }

    private byte[] EncodeStrokeVerbs(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        int length = bArr.length;
        byte[] bArrEncodeIntToByte = EncodeIntToByte(length);
        byte[] bArrEncodeIntToByte2 = EncodeIntToByte(bArrEncodeIntToByte.length + length + 1);
        byte[] bArr2 = new byte[bArrEncodeIntToByte2.length + 2 + bArrEncodeIntToByte.length + bArr.length];
        bArr2[0] = 52;
        int i = 0;
        while (i < bArrEncodeIntToByte2.length) {
            int i2 = i + 1;
            bArr2[i2] = bArrEncodeIntToByte2[i];
            i = i2;
        }
        for (int i3 = 0; i3 < bArrEncodeIntToByte.length; i3++) {
            bArr2[bArrEncodeIntToByte2.length + 1 + i3] = bArrEncodeIntToByte[i3];
        }
        bArr2[bArrEncodeIntToByte2.length + 1 + bArrEncodeIntToByte.length] = 0;
        for (int i4 = 0; i4 < bArr.length; i4++) {
            bArr2[bArrEncodeIntToByte2.length + 1 + bArrEncodeIntToByte.length + 1 + i4] = bArr[i4];
        }
        this._verbsCount += length;
        return bArr2;
    }

    private List<StylusPoint> GetStrokePathOutlines(Stroke stroke) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        double width = stroke.getDrawingAttributes().getWidth() / 2.0d;
        StylusPoint stylusPoint = new StylusPoint();
        StylusPoint stylusPoint2 = new StylusPoint();
        StylusPoint stylusPoint3 = new StylusPoint();
        int i = 0;
        while (i < stroke.getStylusPoints().size()) {
            StylusPoint stylusPoint4 = stroke.getStylusPoints().get(i);
            if (i == 0) {
                arrayList2.add(new StylusPoint(stylusPoint4.getX() - width, stylusPoint4.getY() + width));
                arrayList3.add(new StylusPoint(stylusPoint4.getX() - width, stylusPoint4.getY() - width));
            } else {
                double x = stylusPoint4.getX() - stylusPoint.getX();
                double y = stylusPoint4.getY() - stylusPoint.getY();
                if (0.0d == x) {
                    if (y > 0.0d) {
                        stylusPoint2 = new StylusPoint(stylusPoint4.getX() - width, stylusPoint4.getY());
                        stylusPoint3 = new StylusPoint(stylusPoint4.getX() + width, stylusPoint4.getY());
                    } else {
                        stylusPoint2 = new StylusPoint(stylusPoint4.getX() + width, stylusPoint4.getY());
                        stylusPoint3 = new StylusPoint(stylusPoint4.getX() - width, stylusPoint4.getY());
                    }
                } else if (0.0d == y) {
                    if (x > 0.0d) {
                        stylusPoint2 = new StylusPoint(stylusPoint4.getX(), stylusPoint4.getY() + width);
                        stylusPoint3 = new StylusPoint(stylusPoint4.getX(), stylusPoint4.getY() - width);
                    } else {
                        stylusPoint2 = new StylusPoint(stylusPoint4.getX(), stylusPoint4.getY() - width);
                        stylusPoint3 = new StylusPoint(stylusPoint4.getX(), stylusPoint4.getY() + width);
                    }
                } else if (x > 0.0d && y > 0.0d) {
                    stylusPoint2 = new StylusPoint(stylusPoint4.getX() - width, stylusPoint4.getY() + width);
                    stylusPoint3 = new StylusPoint(stylusPoint4.getX() + width, stylusPoint4.getY() - width);
                } else if (x > 0.0d && y < 0.0d) {
                    stylusPoint2 = new StylusPoint(stylusPoint4.getX() + width, stylusPoint4.getY() + width);
                    stylusPoint3 = new StylusPoint(stylusPoint4.getX() - width, stylusPoint4.getY() - width);
                } else if (x < 0.0d && y < 0.0d) {
                    stylusPoint2 = new StylusPoint(stylusPoint4.getX() + width, stylusPoint4.getY() - width);
                    stylusPoint3 = new StylusPoint(stylusPoint4.getX() - width, stylusPoint4.getY() + width);
                } else if (x < 0.0d && y > 0.0d) {
                    stylusPoint2 = new StylusPoint(stylusPoint4.getX() - width, stylusPoint4.getY() - width);
                    stylusPoint3 = new StylusPoint(stylusPoint4.getX() + width, stylusPoint4.getY() + width);
                }
                arrayList2.add(stylusPoint2);
                arrayList3.add(stylusPoint3);
            }
            i++;
            stylusPoint = stylusPoint4;
        }
        if (arrayList2.size() == 1) {
            arrayList2.add(new StylusPoint(((StylusPoint) arrayList2.get(0)).getX() + (width * 2.0d), ((StylusPoint) arrayList2.get(0)).getY()));
        }
        if (arrayList3.size() == 1) {
            arrayList3.add(new StylusPoint(((StylusPoint) arrayList3.get(0)).getX() + (width * 2.0d), ((StylusPoint) arrayList3.get(0)).getY()));
        }
        Collections.reverse(arrayList3);
        arrayList.addAll(arrayList2);
        arrayList.addAll(arrayList3);
        return arrayList;
    }

    private byte[] EncodeStroke(Stroke stroke) {
        if (stroke == null) {
            return null;
        }
        byte[] bArrEncodePoints = EncodePoints(stroke.getStylusPoints());
        byte[] bArrEncodePressures = EncodePressures(stroke.getStylusPoints());
        byte[] bArr = new byte[bArrEncodePoints.length + bArrEncodePressures.length];
        for (int i = 0; i < bArrEncodePoints.length; i++) {
            bArr[i] = bArrEncodePoints[i];
        }
        for (int i2 = 0; i2 < bArrEncodePressures.length; i2++) {
            bArr[bArrEncodePoints.length + i2] = bArrEncodePressures[i2];
        }
        this._strokesCount++;
        return bArr;
    }

    private byte[] EncodeStrokes(List<Stroke> list) {
        ArrayList arrayList = new ArrayList();
        if (list == null || list.size() == 0) {
            return null;
        }
        for (int i = 0; i < list.size(); i++) {
            byte[] bArrEncodeIntToByte = EncodeIntToByte(i);
            byte[] bArrEncodeStroke = EncodeStroke(list.get(i));
            byte[] bArrEncodeIntToByte2 = EncodeIntToByte(bArrEncodeIntToByte.length + bArrEncodeStroke.length + 1);
            arrayList.add((byte) 57);
            addByteArray(arrayList, bArrEncodeIntToByte2);
            addByteArray(arrayList, bArrEncodeStroke);
            arrayList.add(Byte.valueOf(ByteBuffer.ZERO));
            addByteArray(arrayList, bArrEncodeIntToByte);
        }
        byte[] bArr = new byte[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            bArr[i2] = arrayList.get(i2).byteValue();
        }
        arrayList.clear();
        return bArr;
    }

    private void addByteArray(List<Byte> list, byte[] bArr) {
        for (byte b : bArr) {
            list.add(Byte.valueOf(b));
        }
    }

    private byte[] EncodeStrokeMetadata(List<Stroke> list) {
        byte[] bArrEncodeIntToByte = EncodeIntToByte(this._strokesCount << 1);
        byte[] bArrEncodeIntToByte2 = EncodeIntToByte(this._pointsCount);
        byte[] bArrEncodeIntToByte3 = EncodeIntToByte(this._pressuresCount);
        byte[] bArr = new byte[bArrEncodeIntToByte.length + 2 + bArrEncodeIntToByte2.length + bArrEncodeIntToByte3.length + EncodeIntToByte(this._verbsCount).length];
        bArr[0] = 5;
        int i = 0;
        while (i < bArrEncodeIntToByte.length) {
            int i2 = i + 1;
            bArr[i2] = bArrEncodeIntToByte[i];
            i = i2;
        }
        bArr[bArrEncodeIntToByte.length + 1] = 7;
        for (int i3 = 0; i3 < bArrEncodeIntToByte2.length; i3++) {
            bArr[bArrEncodeIntToByte.length + 1 + 1 + i3] = bArrEncodeIntToByte2[i3];
        }
        bArr[bArrEncodeIntToByte.length + 1 + 1 + bArrEncodeIntToByte2.length] = 8;
        for (int i4 = 0; i4 < bArrEncodeIntToByte3.length; i4++) {
            bArr[bArrEncodeIntToByte.length + 1 + 1 + bArrEncodeIntToByte2.length + 1 + i4] = bArrEncodeIntToByte3[i4];
        }
        return bArr;
    }

    private byte[] EncodeStrokeAttributes(List<Stroke> list) {
        ArrayList arrayList = new ArrayList();
        if (list == null || list.size() == 0) {
            return null;
        }
        byte[] bArrEncodeIntToByte = EncodeIntToByte(list.size() << 3);
        arrayList.add((byte) 3);
        addByteArray(arrayList, bArrEncodeIntToByte);
        for (int i = 0; i < list.size(); i++) {
            DrawingAttributes drawingAttributes = list.get(i).getDrawingAttributes();
            arrayList.add(Byte.valueOf((byte) drawingAttributes.getColor().getB()));
            arrayList.add(Byte.valueOf((byte) drawingAttributes.getColor().getG()));
            arrayList.add(Byte.valueOf((byte) drawingAttributes.getColor().getR()));
            arrayList.add(Byte.valueOf((byte) drawingAttributes.getColor().getAlpha()));
            arrayList.add((byte) 0);
            arrayList.add(Byte.valueOf((byte) (drawingAttributes.getWidth() * 2.0d)));
            arrayList.add((byte) 0);
            arrayList.add((byte) 3);
        }
        byte[] bArr = new byte[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            bArr[i2] = arrayList.get(i2).byteValue();
        }
        arrayList.clear();
        return bArr;
    }

    public byte[] EncodeStrokesWithinRectangle(List<Stroke> list, double d, double d2, double d3, double d4) {
        ArrayList arrayList = new ArrayList();
        arrayList.add((byte) 0);
        byte[] bArrEncodeFloatToByte = EncodeFloatToByte((float) d);
        byte[] bArrEncodeFloatToByte2 = EncodeFloatToByte((float) d2);
        byte[] bArrEncodeFloatToByte3 = EncodeFloatToByte((float) d3);
        byte[] bArrEncodeFloatToByte4 = EncodeFloatToByte((float) d4);
        int length = bArrEncodeFloatToByte.length + 1 + bArrEncodeFloatToByte2.length + bArrEncodeFloatToByte3.length + bArrEncodeFloatToByte4.length + 0;
        if (list != null && list.size() > 0) {
            byte[] bArrEncodeStrokes = EncodeStrokes(list);
            byte[] bArrEncodeStrokeAttributes = EncodeStrokeAttributes(list);
            byte[] bArrEncodeStrokeMetadata = EncodeStrokeMetadata(list);
            addByteArray(arrayList, EncodeIntToByte(length + bArrEncodeStrokeAttributes.length + bArrEncodeStrokeMetadata.length + bArrEncodeStrokes.length));
            arrayList.add((byte) 2);
            addByteArray(arrayList, bArrEncodeFloatToByte);
            addByteArray(arrayList, bArrEncodeFloatToByte2);
            addByteArray(arrayList, bArrEncodeFloatToByte3);
            addByteArray(arrayList, bArrEncodeFloatToByte4);
            addByteArray(arrayList, bArrEncodeStrokeAttributes);
            addByteArray(arrayList, bArrEncodeStrokeMetadata);
            addByteArray(arrayList, bArrEncodeStrokes);
        } else {
            addByteArray(arrayList, EncodeIntToByte(length));
            arrayList.add((byte) 2);
            addByteArray(arrayList, bArrEncodeFloatToByte);
            addByteArray(arrayList, bArrEncodeFloatToByte2);
            addByteArray(arrayList, bArrEncodeFloatToByte3);
            addByteArray(arrayList, bArrEncodeFloatToByte4);
        }
        byte[] bArr = new byte[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            bArr[i] = arrayList.get(i).byteValue();
        }
        list.clear();
        arrayList.clear();
        return bArr;
    }
}
