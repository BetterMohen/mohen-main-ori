package com.mohen.edu.main.util;

import androidx.core.view.MotionEventCompat;
import java.nio.ByteOrder;
import java.util.Calendar;
import kotlin.UByte;
import org.bouncycastle.asn1.cmc.BodyPartID;

/* JADX INFO: loaded from: classes2.dex */
public class DataUtils {
    public static int ReadUInt16(byte b, byte b2) {
        return ((b * 256) & 65535) + (b2 & UByte.MAX_VALUE);
    }

    public static long ReadUInt32(byte b, byte b2, byte b3, byte b4) {
        return (((long) (b3 & UByte.MAX_VALUE)) << 8) | ((long) (b4 & UByte.MAX_VALUE)) | (((long) (b2 & UByte.MAX_VALUE)) << 16) | (((long) (b & UByte.MAX_VALUE)) << 24);
    }

    public static String getRandomString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 9; i++) {
            sb.append(((int) (Math.random() * 10.0d)) + "");
        }
        return sb.toString();
    }

    public static byte[] getBytes(int i) {
        byte[] bArr = new byte[2];
        if (isLittleEndian()) {
            bArr[0] = (byte) (i & 255);
            bArr[1] = (byte) ((i & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8);
        } else {
            bArr[1] = (byte) (i & 255);
            bArr[0] = (byte) ((i & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8);
        }
        return bArr;
    }

    private static boolean isLittleEndian() {
        return ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN;
    }

    public static String generateSixDigitPwd() {
        Calendar calendar = Calendar.getInstance();
        long j = ((((long) calendar.get(1)) * 1000000) + (((long) (calendar.get(2) + 1)) * 10000) + (((long) calendar.get(5)) * 100) + (((long) calendar.get(11)) * 10) + ((long) calendar.get(12))) * 314159;
        return String.format("%06d", Long.valueOf(((((j >>> 16) ^ j) * 271828) & BodyPartID.bodyIdMax) % 1000000));
    }

    public static String generateSixDigitPwdReduce() {
        Calendar calendar = Calendar.getInstance();
        long j = ((((long) calendar.get(1)) * 1000000) + (((long) (calendar.get(2) + 1)) * 10000) + (((long) calendar.get(5)) * 100) + (((long) calendar.get(11)) * 10) + ((long) (calendar.get(12) - 1))) * 314159;
        return String.format("%06d", Long.valueOf(((((j >>> 16) ^ j) * 271828) & BodyPartID.bodyIdMax) % 1000000));
    }
}
