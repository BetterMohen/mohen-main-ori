package com.knc.superhramanager.utils;

import com.tianshaokai.mathkeyboard.manager.LatexConstant;

/* JADX INFO: loaded from: classes.dex */
public class HexUtils {
    public static boolean isOdd(int i) {
        return (i & 1) == 1;
    }

    public static int hexString2Int(String str) {
        return Integer.parseInt(str, 16);
    }

    public static byte hexString2Byte(String str) {
        return (byte) Integer.parseInt(str, 16);
    }

    public static String byte2HexString(Byte b) {
        return String.format("%02x", b).toUpperCase();
    }

    public static String byteArray2HexString(byte[] bArr) {
        return byteArray2HexString(bArr, 0, bArr.length);
    }

    public static String byteArray2HexString(byte[] bArr, int i, int i2) {
        StringBuilder sb = new StringBuilder();
        while (i < i2) {
            sb.append(byte2HexString(Byte.valueOf(bArr[i])));
            i++;
        }
        return sb.toString();
    }

    public static byte[] hexString2ByteArray(String str) {
        byte[] bArr;
        int length = str.length();
        if (isOdd(length)) {
            length++;
            bArr = new byte[length / 2];
            str = LatexConstant.Num_0 + str;
        } else {
            bArr = new byte[length / 2];
        }
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i + 2;
            bArr[i2] = hexString2Byte(str.substring(i, i3));
            i2++;
            i = i3;
        }
        return bArr;
    }
}
