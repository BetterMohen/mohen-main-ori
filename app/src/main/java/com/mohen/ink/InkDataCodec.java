package com.mohen.ink;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class InkDataCodec {
    public static final byte[] MOHEN_MAGIC_CODE = {109, 111, 104, 101, 110};

    public static byte[] float2Byte(float f) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putFloat(f);
        return byteBufferAllocate.array();
    }

    public static float byte2Float(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return byteBufferWrap.getFloat();
    }

    public static byte[] int2Byte(int i) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i);
        return byteBufferAllocate.array();
    }

    public static int byte2Int(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return byteBufferWrap.getInt();
    }

    public static byte[] short2Byte(short s) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(2);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putShort(s);
        return byteBufferAllocate.array();
    }

    public static short byte2Short(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return byteBufferWrap.getShort();
    }

    public static byte[] long2Byte(long j) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putLong(j);
        return byteBufferAllocate.array();
    }

    public static long byte2Long(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return byteBufferWrap.getLong();
    }

    public static List<InkStroke> decodeData(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            int length = bArr.length;
            byte[] bArr2 = MOHEN_MAGIC_CODE;
            if (length >= bArr2.length) {
                byte[] bArr3 = new byte[bArr2.length];
                System.arraycopy(bArr, 0, bArr3, 0, bArr2.length);
                int length2 = bArr2.length + 0;
                if (!Arrays.equals(bArr3, bArr2)) {
                    return null;
                }
                byte[] bArr4 = new byte[4];
                byte[] bArr5 = new byte[24];
                ArrayList arrayList = new ArrayList();
                while (bArr.length > length2) {
                    InkStroke inkStroke = new InkStroke();
                    arrayList.add(inkStroke);
                    System.arraycopy(bArr, length2, bArr4, 0, 4);
                    int i = length2 + 4;
                    float fByte2Float = byte2Float(bArr4);
                    System.arraycopy(bArr, i, bArr4, 0, 4);
                    int i2 = i + 4;
                    int iByte2Int = byte2Int(bArr4);
                    InkDrawAttributes inkDrawAttributes = new InkDrawAttributes();
                    inkDrawAttributes.setColor(iByte2Int);
                    inkDrawAttributes.setStrokeWidth(fByte2Float);
                    inkStroke.setDrawAttributes(inkDrawAttributes);
                    System.arraycopy(bArr, i2, bArr4, 0, 4);
                    int i3 = i2 + 4;
                    int iByte2Int2 = byte2Int(bArr4);
                    System.arraycopy(bArr, i3, bArr5, 0, 24);
                    length2 = i3 + 24;
                    inkStroke.putMetaInfo(InkStroke.META_INFO_USER_ID, new String(bArr5));
                    for (int i4 = 0; i4 < iByte2Int2; i4++) {
                        System.arraycopy(bArr, length2, bArr4, 0, 4);
                        int i5 = length2 + 4;
                        float fByte2Float2 = byte2Float(bArr4);
                        System.arraycopy(bArr, i5, bArr4, 0, 4);
                        int i6 = i5 + 4;
                        float fByte2Float3 = byte2Float(bArr4);
                        System.arraycopy(bArr, i6, bArr4, 0, 4);
                        length2 = i6 + 4;
                        inkStroke.addPoint(new InkPoint(fByte2Float2, fByte2Float3, byte2Float(bArr4)));
                    }
                }
                return arrayList;
            }
        }
        return null;
    }

    public static List<InkStroke> decodeData(byte[] bArr, float f) {
        if (bArr != null && bArr.length != 0) {
            int length = bArr.length;
            byte[] bArr2 = MOHEN_MAGIC_CODE;
            if (length >= bArr2.length) {
                byte[] bArr3 = new byte[bArr2.length];
                System.arraycopy(bArr, 0, bArr3, 0, bArr2.length);
                int length2 = bArr2.length + 0;
                if (!Arrays.equals(bArr3, bArr2)) {
                    return null;
                }
                byte[] bArr4 = new byte[4];
                byte[] bArr5 = new byte[24];
                ArrayList arrayList = new ArrayList();
                while (bArr.length > length2) {
                    InkStroke inkStroke = new InkStroke();
                    arrayList.add(inkStroke);
                    System.arraycopy(bArr, length2, bArr4, 0, 4);
                    int i = length2 + 4;
                    float fByte2Float = byte2Float(bArr4);
                    System.arraycopy(bArr, i, bArr4, 0, 4);
                    int i2 = i + 4;
                    int iByte2Int = byte2Int(bArr4);
                    InkDrawAttributes inkDrawAttributes = new InkDrawAttributes();
                    inkDrawAttributes.setColor(iByte2Int);
                    inkDrawAttributes.setStrokeWidth(fByte2Float);
                    inkStroke.setDrawAttributes(inkDrawAttributes);
                    System.arraycopy(bArr, i2, bArr4, 0, 4);
                    int i3 = i2 + 4;
                    int iByte2Int2 = byte2Int(bArr4);
                    System.arraycopy(bArr, i3, bArr5, 0, 24);
                    length2 = i3 + 24;
                    inkStroke.putMetaInfo(InkStroke.META_INFO_USER_ID, new String(bArr5));
                    for (int i4 = 0; i4 < iByte2Int2; i4++) {
                        System.arraycopy(bArr, length2, bArr4, 0, 4);
                        int i5 = length2 + 4;
                        float fByte2Float2 = byte2Float(bArr4);
                        System.arraycopy(bArr, i5, bArr4, 0, 4);
                        int i6 = i5 + 4;
                        float fByte2Float3 = byte2Float(bArr4);
                        System.arraycopy(bArr, i6, bArr4, 0, 4);
                        length2 = i6 + 4;
                        inkStroke.addPoint(new InkPoint(fByte2Float2 * f, fByte2Float3 * f, byte2Float(bArr4)));
                    }
                }
                return arrayList;
            }
        }
        return null;
    }

    public static List<InkStroke> decodeDataOffset(byte[] bArr, float f, int i, int i2) {
        if (bArr != null && bArr.length != 0) {
            int length = bArr.length;
            byte[] bArr2 = MOHEN_MAGIC_CODE;
            if (length >= bArr2.length) {
                byte[] bArr3 = new byte[bArr2.length];
                System.arraycopy(bArr, 0, bArr3, 0, bArr2.length);
                int length2 = bArr2.length + 0;
                if (!Arrays.equals(bArr3, bArr2)) {
                    return null;
                }
                int i3 = 4;
                byte[] bArr4 = new byte[4];
                int i4 = 24;
                byte[] bArr5 = new byte[24];
                ArrayList arrayList = new ArrayList();
                while (bArr.length > length2) {
                    InkStroke inkStroke = new InkStroke();
                    arrayList.add(inkStroke);
                    System.arraycopy(bArr, length2, bArr4, 0, i3);
                    int i5 = length2 + 4;
                    float fByte2Float = byte2Float(bArr4);
                    System.arraycopy(bArr, i5, bArr4, 0, i3);
                    int i6 = i5 + i3;
                    int iByte2Int = byte2Int(bArr4);
                    InkDrawAttributes inkDrawAttributes = new InkDrawAttributes();
                    inkDrawAttributes.setColor(iByte2Int);
                    inkDrawAttributes.setStrokeWidth(fByte2Float);
                    inkStroke.setDrawAttributes(inkDrawAttributes);
                    System.arraycopy(bArr, i6, bArr4, 0, i3);
                    int i7 = i6 + i3;
                    int iByte2Int2 = byte2Int(bArr4);
                    System.arraycopy(bArr, i7, bArr5, 0, i4);
                    length2 = i7 + i4;
                    inkStroke.putMetaInfo(InkStroke.META_INFO_USER_ID, new String(bArr5));
                    int i8 = 0;
                    while (i8 < iByte2Int2) {
                        System.arraycopy(bArr, length2, bArr4, 0, i3);
                        int i9 = length2 + 4;
                        float fByte2Float2 = byte2Float(bArr4);
                        System.arraycopy(bArr, i9, bArr4, 0, i3);
                        int i10 = i9 + i3;
                        float fByte2Float3 = byte2Float(bArr4);
                        System.arraycopy(bArr, i10, bArr4, 0, i3);
                        length2 = i10 + i3;
                        inkStroke.addPoint(new InkPoint((fByte2Float2 * f) - i, (fByte2Float3 * f) - i2, byte2Float(bArr4)));
                        i8++;
                        i3 = 4;
                        i4 = 24;
                    }
                    i3 = 4;
                }
                return arrayList;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x006a  */
    /* JADX WARN: Code duplicated, block: B:48:0x006f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x0055 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x005f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.io.FileInputStream] */
    public static List<InkStroke> decodeContentsOfFile(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2;
        byte[] byteArray;
        try {
            if (str == 0) {
                return null;
            }
            try {
                File file = new File((String) str);
                if (!file.exists()) {
                    return null;
                }
                str = new FileInputStream(file);
                try {
                    byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        for (int i = str.read(); i != -1; i = str.read()) {
                            byteArrayOutputStream2.write(i);
                        }
                        byteArray = byteArrayOutputStream2.toByteArray();
                        try {
                            str.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        try {
                            byteArrayOutputStream2.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                    } catch (Exception e3) {
                        e = e3;
                        e.printStackTrace();
                        if (str != 0) {
                            try {
                                str.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        if (byteArrayOutputStream2 != null) {
                            try {
                                byteArrayOutputStream2.close();
                            } catch (IOException e5) {
                                e5.printStackTrace();
                            }
                        }
                        byteArray = null;
                    }
                } catch (Exception e6) {
                    e = e6;
                    byteArrayOutputStream2 = null;
                } catch (Throwable th) {
                    byteArrayOutputStream = null;
                    th = th;
                    if (str != 0) {
                        try {
                            str.close();
                        } catch (IOException e7) {
                            e7.printStackTrace();
                        }
                    }
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                            throw th;
                        } catch (IOException e8) {
                            e8.printStackTrace();
                            throw th;
                        }
                    }
                    throw th;
                }
                if (byteArray != null) {
                    return decodeData(byteArray);
                }
                return null;
            } catch (Exception e9) {
                e = e9;
                str = 0;
                byteArrayOutputStream2 = null;
            } catch (Throwable th2) {
                byteArrayOutputStream = null;
                th = th2;
                str = 0;
            }
            e.printStackTrace();
            if (str != 0) {
                str.close();
            }
            if (byteArrayOutputStream2 != null) {
                byteArrayOutputStream2.close();
            }
            byteArray = null;
            if (byteArray != null) {
                return decodeData(byteArray);
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static List<InkStroke> decodeContentsOfByteArray(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return decodeData(bArr);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0066  */
    /* JADX WARN: Code duplicated, block: B:48:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x007a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:? A[SYNTHETIC] */
    public static List<InkStroke> decodeContentsOfFile(String str, float f) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        FileInputStream fileInputStream;
        byte[] byteArray;
        FileInputStream fileInputStream2 = null;
        if (str == null) {
            return null;
        }
        try {
            File file = new File(str);
            if (!file.exists()) {
                return null;
            }
            fileInputStream = new FileInputStream(file);
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    try {
                        for (int i = fileInputStream.read(); i != -1; i = fileInputStream.read()) {
                            byteArrayOutputStream.write(i);
                        }
                        byteArray = byteArrayOutputStream.toByteArray();
                        try {
                            fileInputStream.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        try {
                            byteArrayOutputStream.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                    } catch (Exception e3) {
                        e = e3;
                        e.printStackTrace();
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (IOException e5) {
                                e5.printStackTrace();
                            }
                        }
                        byteArray = null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (IOException e6) {
                            e6.printStackTrace();
                        }
                    }
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                            throw th;
                        } catch (IOException e7) {
                            e7.printStackTrace();
                            throw th;
                        }
                    }
                    throw th;
                }
            } catch (Exception e8) {
                e = e8;
                byteArrayOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream = null;
                fileInputStream2 = fileInputStream;
                if (fileInputStream2 != null) {
                    fileInputStream2.close();
                }
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                    throw th;
                }
                throw th;
            }
            if (byteArray != null) {
                return decodeData(byteArray, f);
            }
            return null;
        } catch (Exception e9) {
            e = e9;
            fileInputStream = null;
            byteArrayOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
            if (fileInputStream2 != null) {
                fileInputStream2.close();
            }
            if (byteArrayOutputStream != null) {
                byteArrayOutputStream.close();
                throw th;
            }
            throw th;
        }
        e.printStackTrace();
        if (fileInputStream != null) {
            fileInputStream.close();
        }
        if (byteArrayOutputStream != null) {
            byteArrayOutputStream.close();
        }
        byteArray = null;
        if (byteArray != null) {
            return decodeData(byteArray, f);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0066  */
    /* JADX WARN: Code duplicated, block: B:48:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x007a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:? A[SYNTHETIC] */
    public static List<InkStroke> decodeContentsOfFileOffset(String str, float f, int i, int i2) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        FileInputStream fileInputStream;
        byte[] byteArray;
        FileInputStream fileInputStream2 = null;
        if (str == null) {
            return null;
        }
        try {
            File file = new File(str);
            if (!file.exists()) {
                return null;
            }
            fileInputStream = new FileInputStream(file);
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    try {
                        for (int i3 = fileInputStream.read(); i3 != -1; i3 = fileInputStream.read()) {
                            byteArrayOutputStream.write(i3);
                        }
                        byteArray = byteArrayOutputStream.toByteArray();
                        try {
                            fileInputStream.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        try {
                            byteArrayOutputStream.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                    } catch (Exception e3) {
                        e = e3;
                        e.printStackTrace();
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (IOException e5) {
                                e5.printStackTrace();
                            }
                        }
                        byteArray = null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (IOException e6) {
                            e6.printStackTrace();
                        }
                    }
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                            throw th;
                        } catch (IOException e7) {
                            e7.printStackTrace();
                            throw th;
                        }
                    }
                    throw th;
                }
            } catch (Exception e8) {
                e = e8;
                byteArrayOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream = null;
                fileInputStream2 = fileInputStream;
                if (fileInputStream2 != null) {
                    fileInputStream2.close();
                }
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                    throw th;
                }
                throw th;
            }
            if (byteArray != null) {
                return decodeDataOffset(byteArray, f, i, i2);
            }
            return null;
        } catch (Exception e9) {
            e = e9;
            fileInputStream = null;
            byteArrayOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
            if (fileInputStream2 != null) {
                fileInputStream2.close();
            }
            if (byteArrayOutputStream != null) {
                byteArrayOutputStream.close();
                throw th;
            }
            throw th;
        }
        e.printStackTrace();
        if (fileInputStream != null) {
            fileInputStream.close();
        }
        if (byteArrayOutputStream != null) {
            byteArrayOutputStream.close();
        }
        byteArray = null;
        if (byteArray != null) {
            return decodeDataOffset(byteArray, f, i, i2);
        }
        return null;
    }

    public static byte[] encodeData(List<InkStroke> list) {
        byte[] byteArray = null;
        if (list == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                try {
                    byteArrayOutputStream.write(MOHEN_MAGIC_CODE);
                    byte[] bArr = new byte[24];
                    for (int i = 0; i < list.size(); i++) {
                        InkStroke inkStroke = list.get(i);
                        Arrays.fill(bArr, (byte) 0);
                        float strokeWidth = inkStroke.getDrawAttributes().getStrokeWidth();
                        int color = inkStroke.getDrawAttributes().getColor();
                        String str = inkStroke.getMetaInfo().get(InkStroke.META_INFO_USER_ID);
                        if (str == null) {
                            str = "";
                        }
                        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
                        if (bytes != null && bytes.length > 0) {
                            System.arraycopy(bytes, 0, bArr, 0, Math.min(bytes.length, 24));
                        }
                        List<InkPoint> inkPoints = inkStroke.getInkPoints();
                        byteArrayOutputStream.write(float2Byte(strokeWidth));
                        byteArrayOutputStream.write(int2Byte(color));
                        byteArrayOutputStream.write(int2Byte(inkPoints.size()));
                        byteArrayOutputStream.write(bArr);
                        for (int i2 = 0; i2 < inkPoints.size(); i2++) {
                            InkPoint inkPoint = inkPoints.get(i2);
                            float f = inkPoint.x;
                            float f2 = inkPoint.y;
                            float f3 = inkPoint.pressure;
                            byteArrayOutputStream.write(float2Byte(f));
                            byteArrayOutputStream.write(float2Byte(f2));
                            byteArrayOutputStream.write(float2Byte(f3));
                        }
                    }
                    byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                    byteArrayOutputStream.close();
                }
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                throw th;
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        }
        return byteArray;
    }

    public static int[] getInkSize(String str) throws Throwable {
        int[] iArr = {0, 0, 0, 0};
        List<InkStroke> listDecodeContentsOfFile = decodeContentsOfFile(str);
        int i = Integer.MIN_VALUE;
        int i2 = Integer.MAX_VALUE;
        int i3 = Integer.MAX_VALUE;
        int i4 = Integer.MIN_VALUE;
        for (int i5 = 0; i5 < listDecodeContentsOfFile.size(); i5++) {
            List<InkPoint> inkPoints = listDecodeContentsOfFile.get(i5).getInkPoints();
            for (int i6 = 0; i6 < inkPoints.size(); i6++) {
                if (inkPoints.get(i6).x < i2) {
                    i2 = (int) inkPoints.get(i6).x;
                }
                if (inkPoints.get(i6).y < i3) {
                    i3 = (int) inkPoints.get(i6).y;
                }
                if (inkPoints.get(i6).x > i) {
                    i = (int) inkPoints.get(i6).x;
                }
                if (inkPoints.get(i6).y > i4) {
                    i4 = (int) inkPoints.get(i6).y;
                }
            }
        }
        if (i2 < 0) {
            i2 = 0;
        }
        iArr[0] = i2;
        iArr[1] = i3 >= 0 ? i3 : 0;
        iArr[2] = i;
        iArr[3] = i4;
        return iArr;
    }

    public static int[] getInkSize(byte[] bArr) {
        int[] iArr = {0, 0, 0, 0};
        List<InkStroke> listDecodeContentsOfByteArray = decodeContentsOfByteArray(bArr);
        int i = Integer.MIN_VALUE;
        int i2 = Integer.MAX_VALUE;
        int i3 = Integer.MAX_VALUE;
        int i4 = Integer.MIN_VALUE;
        for (int i5 = 0; i5 < listDecodeContentsOfByteArray.size(); i5++) {
            List<InkPoint> inkPoints = listDecodeContentsOfByteArray.get(i5).getInkPoints();
            for (int i6 = 0; i6 < inkPoints.size(); i6++) {
                if (inkPoints.get(i6).x < i2) {
                    i2 = (int) inkPoints.get(i6).x;
                }
                if (inkPoints.get(i6).y < i3) {
                    i3 = (int) inkPoints.get(i6).y;
                }
                if (inkPoints.get(i6).x > i) {
                    i = (int) inkPoints.get(i6).x;
                }
                if (inkPoints.get(i6).y > i4) {
                    i4 = (int) inkPoints.get(i6).y;
                }
            }
        }
        if (i2 < 0) {
            i2 = 0;
        }
        iArr[0] = i2;
        iArr[1] = i3 >= 0 ? i3 : 0;
        iArr[2] = i;
        iArr[3] = i4;
        return iArr;
    }

    public static int[] getInkSize(byte[] bArr, float f) {
        int[] iArr = {0, 0, 0, 0};
        List<InkStroke> listDecodeContentsOfByteArray = decodeContentsOfByteArray(bArr);
        int i = Integer.MIN_VALUE;
        int i2 = Integer.MAX_VALUE;
        int i3 = Integer.MAX_VALUE;
        int i4 = Integer.MIN_VALUE;
        for (int i5 = 0; i5 < listDecodeContentsOfByteArray.size(); i5++) {
            List<InkPoint> inkPoints = listDecodeContentsOfByteArray.get(i5).getInkPoints();
            for (int i6 = 0; i6 < inkPoints.size(); i6++) {
                if (inkPoints.get(i6).x < i2) {
                    i2 = (int) inkPoints.get(i6).x;
                }
                if (inkPoints.get(i6).y < i3) {
                    i3 = (int) inkPoints.get(i6).y;
                }
                if (inkPoints.get(i6).x > i) {
                    i = (int) inkPoints.get(i6).x;
                }
                if (inkPoints.get(i6).y > i4) {
                    i4 = (int) inkPoints.get(i6).y;
                }
            }
        }
        int i7 = (int) (i2 * f);
        if (i7 < 0) {
            i7 = 0;
        }
        iArr[0] = i7;
        int i8 = (int) (i3 * f);
        iArr[1] = i8 >= 0 ? i8 : 0;
        iArr[2] = (int) (i * f);
        iArr[3] = (int) (i4 * f);
        return iArr;
    }

    public static int[] getInkSize(List<InkStroke> list) {
        int[] iArr = {0, 0, 0, 0};
        int i = Integer.MIN_VALUE;
        int i2 = Integer.MAX_VALUE;
        int i3 = Integer.MAX_VALUE;
        int i4 = Integer.MIN_VALUE;
        for (int i5 = 0; i5 < list.size(); i5++) {
            List<InkPoint> inkPoints = list.get(i5).getInkPoints();
            for (int i6 = 0; i6 < inkPoints.size(); i6++) {
                if (inkPoints.get(i6).x < i2) {
                    i2 = (int) inkPoints.get(i6).x;
                }
                if (inkPoints.get(i6).y < i3) {
                    i3 = (int) inkPoints.get(i6).y;
                }
                if (inkPoints.get(i6).x > i) {
                    i = (int) inkPoints.get(i6).x;
                }
                if (inkPoints.get(i6).y > i4) {
                    i4 = (int) inkPoints.get(i6).y;
                }
            }
        }
        if (i2 < 0) {
            i2 = 0;
        }
        iArr[0] = i2;
        iArr[1] = i3 >= 0 ? i3 : 0;
        iArr[2] = i;
        iArr[3] = i4;
        return iArr;
    }
}
