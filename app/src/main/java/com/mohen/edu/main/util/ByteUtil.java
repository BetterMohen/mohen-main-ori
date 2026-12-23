package com.mohen.edu.main.util;

import androidx.core.view.MotionEventCompat;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
public class ByteUtil {
    public static byte[] intToByte(int i) {
        return new byte[]{(byte) (i & 255), (byte) ((65280 & i) >> 8), (byte) ((16711680 & i) >> 16), (byte) ((i & (-16777216)) >> 24)};
    }

    public static byte[] shortTobytes(short s) {
        return new byte[]{(byte) (s & 255), (byte) ((s & 65280) >> 8)};
    }

    @Deprecated
    public static int byteArrayToInt(byte[] bArr, int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < 4; i3++) {
            i2 += (bArr[i3 + i] & 255) << ((3 - i3) * 8);
        }
        return i2;
    }

    public static byte[] twoLengthIntToByte(int i) {
        if (i < 255) {
            return new byte[]{(byte) (i / 16), (byte) (i % 16)};
        }
        return null;
    }

    public static int bytesToInt(byte[] bArr, int i) {
        int length;
        int i2;
        if (bArr == null || (length = bArr.length - i) == 0) {
            return 0;
        }
        int i3 = bArr[i + 0] & UByte.MAX_VALUE;
        if (length >= 4) {
            return ((bArr[i + 3] << 24) & (-16777216)) | ((bArr[i + 1] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | i3 | ((bArr[i + 2] << 16) & 16711680);
        }
        if (length == 3) {
            i2 = ((bArr[i + 2] << 16) & 16711680) | ((bArr[i + 1] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | i3;
        } else {
            i2 = (length == 2 ? ((bArr[i + 1] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | i3 : i3 | 0) | 0;
        }
        return i2 | 0;
    }

    public static int bytesToInt(byte[] bArr) {
        return (bArr[0] * 16) + bArr[1];
    }

    public static byte[] uintToBytes(long j) {
        return uintToBytes(j, 0);
    }

    public static byte[] uintToBytes(long j, int i) {
        byte[] bArr = new byte[4];
        bArr[i + 3] = (byte) j;
        bArr[i + 2] = (byte) ((j >> 8) & 255);
        bArr[i + 1] = (byte) ((j >> 16) & 255);
        bArr[i] = (byte) ((j >> 24) & 255);
        return bArr;
    }

    public static long bytesToUint(byte[] bArr) {
        return ((long) (bArr[3] & UByte.MAX_VALUE)) | (((long) (bArr[2] & UByte.MAX_VALUE)) << 8) | (((long) (bArr[1] & UByte.MAX_VALUE)) << 16) | (((long) (bArr[0] & UByte.MAX_VALUE)) << 24);
    }

    public static long bytesToUint(byte[] bArr, int i) {
        return (((long) (bArr[i] & UByte.MAX_VALUE)) << 24) | ((long) (bArr[i + 3] & UByte.MAX_VALUE)) | (((long) (bArr[i + 2] & UByte.MAX_VALUE)) << 8) | (((long) (bArr[i + 1] & UByte.MAX_VALUE)) << 16);
    }

    public static int bytesToShort(byte[] bArr, int i) {
        return ((bArr[i + 1] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bArr[i + 0] & UByte.MAX_VALUE);
    }

    public static long byteToLong(byte[] bArr, int i) {
        return (bArr[i + 0] & UByte.MAX_VALUE) | ((bArr[i + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i + 2] & UByte.MAX_VALUE) << 16) | ((bArr[i + 3] & UByte.MAX_VALUE) << 24) | ((bArr[i + 4] & UByte.MAX_VALUE) << 32) | ((bArr[i + 5] & UByte.MAX_VALUE) << 40) | (((long) (bArr[i + 6] & UByte.MAX_VALUE)) << 48) | (((long) (bArr[i + 7] & UByte.MAX_VALUE)) << 56);
    }

    public static int loopValue(byte[] bArr, int i) {
        int iStepValue = stepValue(bArr, i);
        int iPow = 0;
        for (int i2 = 0; i2 < iStepValue; i2++) {
            iPow += (int) (((double) (bArr[i + i2] & ByteCompanionObject.MAX_VALUE)) * Math.pow(128.0d, i2));
        }
        return iPow;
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

    public static byte[] getBytesByInputStream(InputStream inputStream) {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(byteArrayOutputStream);
        byte[] bArr = new byte[8192];
        while (true) {
            try {
                try {
                    try {
                        int i = bufferedInputStream.read(bArr);
                        if (i <= 0) {
                            break;
                        }
                        bufferedOutputStream.write(bArr, 0, i);
                    } catch (IOException e) {
                        e.printStackTrace();
                        try {
                            bufferedOutputStream.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    bufferedOutputStream.close();
                    bufferedInputStream.close();
                    throw th;
                }
                bufferedInputStream.close();
                throw th;
            } catch (IOException e4) {
                e4.printStackTrace();
                throw th;
            }
            try {
                bufferedOutputStream.close();
            } catch (IOException e5) {
                e5.printStackTrace();
            }
        }
        bufferedOutputStream.flush();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            bufferedOutputStream.close();
        } catch (IOException e6) {
            e6.printStackTrace();
        }
        try {
            bufferedInputStream.close();
            return byteArray;
        } catch (IOException e7) {
            e7.printStackTrace();
            return byteArray;
        }
    }
}
