package com.mohen.edu.main.locus.transfer;

import com.mohen.edu.main.util.ByteArrayUtil;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.HandWriteUtil;
import com.mohen.edu.main.util.LocusByteUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes.dex */
public class InkHelper {
    private static int InStrB(int i, byte[] bArr, byte[] bArr2) {
        int length;
        int length2 = bArr.length;
        if (i >= length2 || (length = bArr2.length) == 0) {
            return -1;
        }
        while (i < length2) {
            boolean z = false;
            if ((bArr[i] & UByte.MAX_VALUE) == (bArr2[0] & UByte.MAX_VALUE)) {
                int i2 = i + 1;
                int i3 = 1;
                while (true) {
                    if (i3 < length && i2 < length2) {
                        if ((bArr[i2] & UByte.MAX_VALUE) != (bArr2[i3] & UByte.MAX_VALUE)) {
                            break;
                        }
                        i3++;
                        i2++;
                    } else {
                        z = true;
                        break;
                    }
                }
                if (z) {
                    return i;
                }
            }
            i++;
        }
        return -1;
    }

    public static int skipValue(byte[] bArr, int i, int i2) {
        int iStepValue = i;
        for (int i3 = 0; i3 < i2; i3++) {
            iStepValue += stepValue(bArr, iStepValue);
        }
        return iStepValue - i;
    }

    public static int stepValue(byte[] bArr, int i) {
        int i2 = bArr[i] & UByte.MAX_VALUE;
        int i3 = 1;
        while (i2 > 127) {
            i2 = bArr[i + i3] & UByte.MAX_VALUE;
            i3++;
        }
        return i3;
    }

    public static int loopValue(byte[] bArr, int i) {
        int iStepValue = stepValue(bArr, i);
        int iPow = 0;
        for (int i2 = 0; i2 < iStepValue; i2++) {
            iPow += (int) (((double) (bArr[i + i2] & ByteCompanionObject.MAX_VALUE)) * Math.pow(128.0d, i2));
        }
        return iPow;
    }

    public static List<Stroke> decode(byte[] bArr) {
        ArrayList arrayList;
        int i;
        ArrayList arrayList2 = new ArrayList();
        try {
            ArrayList arrayList3 = new ArrayList();
            int i2 = 5;
            int i3 = 0;
            int i4 = 1;
            byte[] bArr2 = {2, 0, 0, 0, 0};
            int i5 = 0;
            int i6 = 0;
            while (i5 < bArr.length) {
                int iInStrB = InStrB(i5, bArr, bArr2);
                int i7 = i5 + 1;
                int iLoopValue = loopValue(bArr, i7);
                int iStepValue = stepValue(bArr, i7) + iLoopValue + i4;
                if (iStepValue < 12) {
                    i5 += iStepValue;
                    i6++;
                } else {
                    int i8 = iInStrB + i2 + i2;
                    int iLoopValue2 = loopValue(bArr, i8);
                    int i9 = i8 + 1;
                    if (iLoopValue2 > 127) {
                        i9++;
                    }
                    int i10 = i3;
                    while (i10 < iLoopValue2 / 8) {
                        DrawingAttributes drawingAttributes = new DrawingAttributes();
                        int i11 = i9 + (i10 * 8);
                        byte b = bArr[i11];
                        byte b2 = bArr[i11 + 1];
                        byte b3 = bArr[i11 + 2];
                        byte b4 = bArr[i11 + 3];
                        byte[] bArr3 = bArr2;
                        MyColor myColor = new MyColor();
                        ArrayList arrayList4 = arrayList2;
                        try {
                            myColor.setAlpha(b4 & UByte.MAX_VALUE);
                            myColor.setB(b & UByte.MAX_VALUE);
                            myColor.setG(b2 & UByte.MAX_VALUE);
                            myColor.setR(b3 & UByte.MAX_VALUE);
                            if ((bArr[i11 + 7] & 1) == 0) {
                                myColor.setAlpha(255);
                                i = 0;
                                myColor.setB(0);
                                myColor.setG(0);
                                myColor.setR(0);
                            } else {
                                i = 0;
                            }
                            drawingAttributes.setColor(myColor);
                            int i12 = i11 + 5;
                            drawingAttributes.setWidth((bArr[i12] & UByte.MAX_VALUE) / 2);
                            drawingAttributes.setHeight((bArr[i12] & UByte.MAX_VALUE) / 2);
                            arrayList3.add(drawingAttributes);
                            i10++;
                            i3 = i;
                            bArr2 = bArr3;
                            arrayList2 = arrayList4;
                        } catch (Exception e) {
                            e = e;
                            arrayList = arrayList4;
                            e.printStackTrace();
                            return arrayList;
                        }
                    }
                    ArrayList arrayList5 = arrayList2;
                    byte[] bArr4 = bArr2;
                    int i13 = i3;
                    i5 = i5 + iLoopValue + 2;
                    if (iLoopValue >= 16384) {
                        i5 += 2;
                    } else if (iLoopValue > 127) {
                        i5++;
                    }
                    int i14 = i9 + iLoopValue2;
                    int iSkipValue = i14 + skipValue(bArr, i14, 6);
                    byte b5 = bArr[iSkipValue];
                    byte b6 = UByte.MAX_VALUE;
                    if ((b5 & UByte.MAX_VALUE) != 57) {
                        int i15 = 1;
                        while (true) {
                            iSkipValue += i15;
                            if ((bArr[iSkipValue] & b6) == 57) {
                                break;
                            }
                            i15 = 1;
                            b6 = UByte.MAX_VALUE;
                        }
                    }
                    while (iSkipValue < bArr.length) {
                        if (iSkipValue >= iStepValue) {
                            i6++;
                            i5 = iStepValue;
                            break;
                        }
                        int i16 = iSkipValue + 1;
                        int iLoopValue3 = loopValue(bArr, i16) + iSkipValue + skipValue(bArr, i16, 1);
                        int iSkipValue2 = iSkipValue + skipValue(bArr, iSkipValue, 4);
                        int iLoopValue4 = loopValue(bArr, iSkipValue2);
                        int iSkipValue3 = iSkipValue2 + skipValue(bArr, iSkipValue2, 1) + 1;
                        ArrayList arrayList6 = new ArrayList();
                        int i17 = (iLoopValue4 * 4) + iSkipValue3;
                        int iSkipValue4 = i17 + skipValue(bArr, i17, 4);
                        int i18 = i13;
                        while (i18 < iLoopValue4) {
                            StylusPoint stylusPoint = new StylusPoint();
                            int i19 = (i18 * 2) + iSkipValue3;
                            int i20 = i19 + 1;
                            int i21 = iSkipValue3;
                            double d = ((bArr[i19] & UByte.MAX_VALUE) + ((bArr[i20] & UByte.MAX_VALUE) * 256)) / 16.0f;
                            int i22 = iLoopValue4 * 2;
                            float f = ((bArr[i19 + i22] & UByte.MAX_VALUE) + ((bArr[i20 + i22] & UByte.MAX_VALUE) * 256)) / 16.0f;
                            stylusPoint.setX(d);
                            stylusPoint.setY(((double) f) + ((double) (3500 * i6)));
                            stylusPoint.PressureFactor = (((bArr[iSkipValue4 + i18] & UByte.MAX_VALUE) * 1000) / 255) / 1000.0f;
                            arrayList6.add(stylusPoint);
                            i18++;
                            iStepValue = iStepValue;
                            iLoopValue4 = iLoopValue4;
                            iSkipValue3 = i21;
                        }
                        int i23 = iStepValue;
                        int iLoopValue5 = loopValue(bArr, iLoopValue3);
                        iSkipValue = iLoopValue3 + skipValue(bArr, iLoopValue3, 1);
                        Stroke stroke = new Stroke(arrayList6, (DrawingAttributes) arrayList3.get(iLoopValue5));
                        arrayList = arrayList5;
                        try {
                            arrayList.add(stroke);
                            arrayList5 = arrayList;
                            iStepValue = i23;
                            i13 = 0;
                        } catch (Exception e2) {
                            e = e2;
                            e.printStackTrace();
                            return arrayList;
                        }
                    }
                    i4 = 1;
                    arrayList2 = arrayList5;
                    bArr2 = bArr4;
                    i2 = 5;
                    i3 = 0;
                }
            }
            return arrayList2;
        } catch (Exception e3) {
            e = e3;
            arrayList = arrayList2;
        }
    }

    public static int findMaxX(List<Stroke> list) {
        int x = 0;
        for (int i = 0; i < list.size(); i++) {
            List<StylusPoint> stylusPoints = list.get(i).getStylusPoints();
            for (int i2 = 0; i2 < stylusPoints.size(); i2++) {
                if (stylusPoints.get(i2).getX() > x) {
                    x = (int) stylusPoints.get(i2).getX();
                }
            }
        }
        return x;
    }

    public static int findMinX(List<Stroke> list) {
        int x = 1280;
        for (int i = 0; i < list.size(); i++) {
            List<StylusPoint> stylusPoints = list.get(i).getStylusPoints();
            for (int i2 = 0; i2 < stylusPoints.size(); i2++) {
                if (stylusPoints.get(i2).getX() < x) {
                    x = (int) stylusPoints.get(i2).getX();
                }
            }
        }
        return x;
    }

    public static int findMaxY(List<Stroke> list) {
        int y = 0;
        for (int i = 0; i < list.size(); i++) {
            List<StylusPoint> stylusPoints = list.get(i).getStylusPoints();
            for (int i2 = 0; i2 < stylusPoints.size(); i2++) {
                if (stylusPoints.get(i2).getY() > y) {
                    y = (int) stylusPoints.get(i2).getY();
                }
            }
        }
        return y;
    }

    public static int findMinY(List<Stroke> list) {
        int y = 1280;
        for (int i = 0; i < list.size(); i++) {
            List<StylusPoint> stylusPoints = list.get(i).getStylusPoints();
            for (int i2 = 0; i2 < stylusPoints.size(); i2++) {
                if (stylusPoints.get(i2).getY() < y) {
                    y = (int) stylusPoints.get(i2).getY();
                }
            }
        }
        return y;
    }

    public static int getInkWidth(List<Stroke> list) {
        return findMaxX(list) - findMinX(list);
    }

    public static int getInkHeight(List<Stroke> list) {
        return findMaxY(list) - findMinY(list);
    }

    public static int[] getLocusInfo(String str) {
        List<Stroke> listDecode = decode(FileUtil.getBytesFromFile(str));
        int x = 1280;
        int y = 800;
        int x2 = 0;
        int y2 = 0;
        for (int i = 0; i < listDecode.size(); i++) {
            List<StylusPoint> stylusPoints = listDecode.get(i).getStylusPoints();
            for (int i2 = 0; i2 < stylusPoints.size(); i2++) {
                if (stylusPoints.get(i2).getX() < x) {
                    x = (int) stylusPoints.get(i2).getX();
                }
                if (stylusPoints.get(i2).getY() < y) {
                    y = (int) stylusPoints.get(i2).getY();
                }
                if (stylusPoints.get(i2).getX() > x2) {
                    x2 = (int) stylusPoints.get(i2).getX();
                }
                if (stylusPoints.get(i2).getY() > y2) {
                    y2 = (int) stylusPoints.get(i2).getY();
                }
            }
        }
        return new int[]{x, y, x2, y2};
    }

    public static int[] getOffset(String str, String str2) {
        List<Stroke> listDecode = decode(FileUtil.getBytesFromFile(str));
        int y = 800;
        int x = 1280;
        int y2 = 800;
        int x2 = 1280;
        for (int i = 0; i < listDecode.size(); i++) {
            List<StylusPoint> stylusPoints = listDecode.get(i).getStylusPoints();
            for (int i2 = 0; i2 < stylusPoints.size(); i2++) {
                if (stylusPoints.get(i2).getX() < x2) {
                    x2 = (int) stylusPoints.get(i2).getX();
                }
                if (stylusPoints.get(i2).getY() < y2) {
                    y2 = (int) stylusPoints.get(i2).getY();
                }
            }
        }
        List<Stroke> listDecode2 = decode(FileUtil.getBytesFromFile(str2));
        for (int i3 = 0; i3 < listDecode2.size(); i3++) {
            List<StylusPoint> stylusPoints2 = listDecode2.get(i3).getStylusPoints();
            for (int i4 = 0; i4 < stylusPoints2.size(); i4++) {
                if (stylusPoints2.get(i4).getX() < x) {
                    x = (int) stylusPoints2.get(i4).getX();
                }
                if (stylusPoints2.get(i4).getY() < y) {
                    y = (int) stylusPoints2.get(i4).getY();
                }
            }
        }
        return new int[]{x - x2, y - y2};
    }

    public static byte[] transferToSelfLocus(List<Stroke> list, String str) {
        ByteArrayUtil byteArrayUtil = new ByteArrayUtil();
        byteArrayUtil.startPut();
        byteArrayUtil.putData(HandWriteUtil.MOHEN_LOCUS_SIGN);
        for (Stroke stroke : list) {
            byte[] bArrFloat2byte = LocusByteUtil.float2byte((float) (stroke.getDrawingAttributes().getWidth() + stroke.getDrawingAttributes().getHeight()));
            byte[] bArrIntToByte = LocusByteUtil.intToByte(stroke.getDrawingAttributes().getColor().getIntColor());
            byte[] bArrIntToByte2 = LocusByteUtil.intToByte(stroke.getStylusPoints().size());
            byte[] bytes = str.getBytes();
            byteArrayUtil.putData(bArrFloat2byte);
            byteArrayUtil.putData(bArrIntToByte);
            byteArrayUtil.putData(bArrIntToByte2);
            byteArrayUtil.putData(bytes);
            for (StylusPoint stylusPoint : stroke.getStylusPoints()) {
                byte[] bArrFloat2byte2 = LocusByteUtil.float2byte((float) stylusPoint.getX());
                byte[] bArrFloat2byte3 = LocusByteUtil.float2byte((float) stylusPoint.getY());
                byte[] bArrFloat2byte4 = LocusByteUtil.float2byte(stylusPoint.PressureFactor);
                byteArrayUtil.putData(bArrFloat2byte2);
                byteArrayUtil.putData(bArrFloat2byte3);
                byteArrayUtil.putData(bArrFloat2byte4);
            }
        }
        byteArrayUtil.endPut();
        return byteArrayUtil.connectArray();
    }
}
