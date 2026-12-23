package com.mohen.edu.main.util;

import android.util.Log;
import java.util.Arrays;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class TcpUtil {
    private static Vector<Object> result = new Vector<>(2);

    public static Vector<Object> decode(byte[] bArr, int i) {
        if (bArr == null) {
            return null;
        }
        int iBytesToInt = 0;
        try {
            result.clear();
            iBytesToInt = ByteUtil.bytesToInt(bArr, i);
            int i2 = i + 4;
            result.add(Byte.valueOf(bArr[i2]));
            result.add(Arrays.copyOfRange(bArr, i2, (i2 + iBytesToInt) - 4));
            result.add(Integer.valueOf(iBytesToInt));
            return result;
        } catch (Exception unused) {
            return null;
        } catch (OutOfMemoryError e) {
            log("Arrays.copyOfRange-----内存溢出------" + iBytesToInt + "-------" + e.getMessage());
            return null;
        }
    }

    public static Vector<Object> decode(byte[] bArr) {
        return decode(bArr, 0);
    }

    public static byte[] encode(byte[] bArr) {
        if (bArr == null) {
            return bArr;
        }
        int length = bArr.length + 4;
        byte[] bArr2 = new byte[length];
        for (int i = 0; i < 4; i++) {
            bArr2[i] = ByteUtil.intToByte(length)[i];
        }
        for (int i2 = 0; i2 < bArr.length; i2++) {
            bArr2[i2 + 4] = bArr[i2];
        }
        return bArr2;
    }

    private static void log(String str) {
        if (StringUtil.isNull(str)) {
            return;
        }
        Log.i("TCPUtil", str);
    }
}
