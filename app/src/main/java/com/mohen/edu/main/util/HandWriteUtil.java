package com.mohen.edu.main.util;

import android.content.Context;
import com.mohen.edu.main.R;

/* JADX INFO: loaded from: classes2.dex */
public class HandWriteUtil {
    public static final byte[] MOHEN_LOCUS_SIGN = {109, 111, 104, 101, 110};

    public static boolean isSupportDevices(Context context, String str) {
        for (String str2 : context.getResources().getStringArray(R.array.device_support_forbid_hand_write)) {
            if (str.equalsIgnoreCase(str2)) {
                return true;
            }
        }
        return false;
    }

    public boolean isMoHenLocusFile(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = MOHEN_LOCUS_SIGN;
        if (length < bArr2.length) {
            return false;
        }
        int length2 = bArr2.length;
        byte[] bArr3 = new byte[length2];
        System.arraycopy(bArr, 0, bArr3, 0, bArr2.length);
        for (int i = 0; i < length2; i++) {
            if (bArr3[i] != MOHEN_LOCUS_SIGN[i]) {
                return false;
            }
        }
        return true;
    }
}
