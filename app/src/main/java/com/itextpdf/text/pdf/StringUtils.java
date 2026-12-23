package com.itextpdf.text.pdf;

import com.itextpdf.text.DocWriter;

/* JADX INFO: loaded from: classes.dex */
public class StringUtils {

    /* JADX INFO: renamed from: r */
    private static final byte[] f436r = DocWriter.getISOBytes("\\r");

    /* JADX INFO: renamed from: n */
    private static final byte[] f435n = DocWriter.getISOBytes("\\n");

    /* JADX INFO: renamed from: t */
    private static final byte[] f437t = DocWriter.getISOBytes("\\t");

    /* JADX INFO: renamed from: b */
    private static final byte[] f433b = DocWriter.getISOBytes("\\b");

    /* JADX INFO: renamed from: f */
    private static final byte[] f434f = DocWriter.getISOBytes("\\f");

    private StringUtils() {
    }

    public static byte[] escapeString(byte[] bArr) {
        ByteBuffer byteBuffer = new ByteBuffer();
        escapeString(bArr, byteBuffer);
        return byteBuffer.toByteArray();
    }

    public static void escapeString(byte[] bArr, ByteBuffer byteBuffer) {
        byteBuffer.append_i(40);
        for (int i : bArr) {
            if (i == 12) {
                byteBuffer.append(f434f);
            } else if (i == 13) {
                byteBuffer.append(f436r);
            } else if (i != 40 && i != 41 && i != 92) {
                switch (i) {
                    case 8:
                        byteBuffer.append(f433b);
                        break;
                    case 9:
                        byteBuffer.append(f437t);
                        break;
                    case 10:
                        byteBuffer.append(f435n);
                        break;
                    default:
                        byteBuffer.append_i(i);
                        break;
                }
            } else {
                byteBuffer.append_i(92).append_i(i);
            }
        }
        byteBuffer.append_i(41);
    }

    public static byte[] convertCharsToBytes(char[] cArr) {
        byte[] bArr = new byte[cArr.length * 2];
        for (int i = 0; i < cArr.length; i++) {
            int i2 = i * 2;
            bArr[i2] = (byte) (cArr[i] / 256);
            bArr[i2 + 1] = (byte) (cArr[i] % 256);
        }
        return bArr;
    }
}
