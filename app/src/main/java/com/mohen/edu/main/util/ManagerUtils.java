package com.mohen.edu.main.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: loaded from: classes2.dex */
public class ManagerUtils {
    private static boolean isValidPrintAscii(int i) {
        return i >= 33 && i <= 126;
    }

    public static String getEncryptResult() {
        HashMap map = new HashMap();
        int i = 0;
        map.put(0, 48);
        map.put(1, 104);
        map.put(2, 102);
        map.put(3, 74);
        map.put(4, 114);
        map.put(5, 118);
        map.put(6, 111);
        map.put(7, 51);
        map.put(8, 74);
        map.put(9, 105);
        map.put(10, 116);
        map.put(11, Integer.valueOf(Imgproc.COLOR_YUV2RGBA_YVYU));
        map.put(12, 120);
        map.put(13, 89);
        map.put(14, 69);
        map.put(15, 103);
        map.put(16, 89);
        map.put(17, 115);
        map.put(18, 83);
        map.put(19, 86);
        map.put(20, 50);
        map.put(21, 81);
        map.put(22, 61);
        map.put(23, 61);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 24; i2++) {
            arrayList.add(Integer.valueOf(i2));
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) map.get(Integer.valueOf(((Integer) it.next()).intValue()));
            if (num == null) {
                return getBackupSource();
            }
            if (!isValidPrintAscii(num.intValue())) {
                return getBackupSource();
            }
            char cIntValue = (char) num.intValue();
            sb.append(cIntValue);
            i += cIntValue ^ 11;
        }
        String string = sb.toString();
        if (string.length() != 24) {
            return getBackupSource();
        }
        return i % 29 != 17 ? getBackupSource() : string;
    }

    private static String getBackupSource() {
        int[] iArr = {48, 104, 102, 74, 114, 118, 111, 51, 74, 105, 116, Imgproc.COLOR_YUV2RGBA_YVYU, 120, 89, 69, 103, 89, 115, 83, 86, 50, 81, 61, 61};
        char[] cArr = new char[24];
        for (int i = 0; i < 24; i++) {
            cArr[i] = (char) iArr[i];
        }
        return new String(cArr);
    }
}
