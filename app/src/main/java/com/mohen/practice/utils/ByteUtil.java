package com.mohen.practice.utils;

import androidx.core.view.MotionEventCompat;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
public class ByteUtil {
    public static byte[] intToByte(int i) {
        return new byte[]{(byte) (i & 255), (byte) ((65280 & i) >> 8), (byte) ((16711680 & i) >> 16), (byte) ((i & (-16777216)) >> 24)};
    }

    public static byte[] shortTobytes(short num) {
        return new byte[]{(byte) (num & 255), (byte) ((num & 65280) >> 8)};
    }

    @Deprecated
    public static int byteArrayToInt(byte[] b, int offset) {
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            i += (b[i2 + offset] & 255) << ((3 - i2) * 8);
        }
        return i;
    }

    public static byte[] twoLengthIntToByte(int i) {
        if (i < 255) {
            return new byte[]{(byte) (i / 16), (byte) (i % 16)};
        }
        return null;
    }

    public static int bytesToInt(byte[] bytes, int offset) {
        int length;
        int i;
        if (bytes == null || (length = bytes.length - offset) == 0) {
            return 0;
        }
        int i2 = bytes[offset + 0] & UByte.MAX_VALUE;
        if (length >= 4) {
            return ((bytes[offset + 3] << 24) & (-16777216)) | ((bytes[offset + 1] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | i2 | ((bytes[offset + 2] << 16) & 16711680);
        }
        if (length == 3) {
            i = ((bytes[offset + 2] << 16) & 16711680) | ((bytes[offset + 1] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | i2;
        } else {
            i = (length == 2 ? ((bytes[offset + 1] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | i2 : i2 | 0) | 0;
        }
        return i | 0;
    }

    public static int bytesToInt(byte[] bytes) {
        return (bytes[0] * 16) + bytes[1];
    }

    public static byte[] uintToBytes(long n) {
        return uintToBytes(n, 0);
    }

    public static byte[] uintToBytes(long n, int offset) {
        byte[] bArr = new byte[4];
        bArr[offset + 3] = (byte) n;
        bArr[offset + 2] = (byte) ((n >> 8) & 255);
        bArr[offset + 1] = (byte) ((n >> 16) & 255);
        bArr[offset] = (byte) ((n >> 24) & 255);
        return bArr;
    }

    public static long bytesToUint(byte[] array) {
        return ((long) (array[3] & UByte.MAX_VALUE)) | (((long) (array[2] & UByte.MAX_VALUE)) << 8) | (((long) (array[1] & UByte.MAX_VALUE)) << 16) | (((long) (array[0] & UByte.MAX_VALUE)) << 24);
    }

    public static long bytesToUint(byte[] array, int offset) {
        return (((long) (array[offset] & UByte.MAX_VALUE)) << 24) | ((long) (array[offset + 3] & UByte.MAX_VALUE)) | (((long) (array[offset + 2] & UByte.MAX_VALUE)) << 8) | (((long) (array[offset + 1] & UByte.MAX_VALUE)) << 16);
    }

    public static int bytesToShort(byte[] bytes, int offset) {
        return ((bytes[offset + 1] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bytes[offset + 0] & UByte.MAX_VALUE);
    }

    public static long byteToLong(byte[] b, int offset) {
        return (b[offset + 0] & UByte.MAX_VALUE) | ((b[offset + 1] & UByte.MAX_VALUE) << 8) | ((b[offset + 2] & UByte.MAX_VALUE) << 16) | ((b[offset + 3] & UByte.MAX_VALUE) << 24) | ((b[offset + 4] & UByte.MAX_VALUE) << 32) | ((b[offset + 5] & UByte.MAX_VALUE) << 40) | (((long) (b[offset + 6] & UByte.MAX_VALUE)) << 48) | (((long) (b[offset + 7] & UByte.MAX_VALUE)) << 56);
    }

    public static int loopValue(byte[] buf, int offset) {
        int iStepValue = stepValue(buf, offset);
        int iPow = 0;
        for (int i = 0; i < iStepValue; i++) {
            iPow += (int) (((double) (buf[offset + i] & ByteCompanionObject.MAX_VALUE)) * Math.pow(128.0d, i));
        }
        return iPow;
    }

    public static int stepValue(byte[] buf, int offset) {
        int i = buf[offset] & UByte.MAX_VALUE;
        int i2 = 1;
        while (i > 127) {
            i = buf[offset + i2] & UByte.MAX_VALUE;
            i2++;
        }
        return i2;
    }
}
