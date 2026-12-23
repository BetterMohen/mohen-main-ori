package org.mozilla.gecko.media;

import android.util.Log;
import kotlin.UByte;

/* JADX INFO: loaded from: classes3.dex */
public class Utils {
    private static final char[] hexArray = "0123456789ABCDEF".toCharArray();

    public static long getThreadId() {
        return Thread.currentThread().getId();
    }

    public static String getThreadSignature() {
        Thread threadCurrentThread = Thread.currentThread();
        long id = threadCurrentThread.getId();
        return threadCurrentThread.getName() + ":(id)" + id + ":(priority)" + threadCurrentThread.getPriority() + ":(group)" + threadCurrentThread.getThreadGroup().getName();
    }

    public static void logThreadSignature() {
        Log.d("ThreadUtils", getThreadSignature());
    }

    public static String bytesToHex(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & UByte.MAX_VALUE;
            int i3 = i * 2;
            char[] cArr2 = hexArray;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }
}
