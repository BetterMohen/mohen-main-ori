package com.mohen.edu.main.util;

import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: loaded from: classes2.dex */
public class SecretUtil {
    private static final String PASSWORD_ENC_SECRET = "thisismohenkey";

    private static boolean isLowerAscii(int i) {
        return i >= 97 && i <= 122;
    }

    public static String encryptPassword(String str) {
        try {
            SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(PASSWORD_ENC_SECRET.getBytes(StandardCharsets.UTF_8)));
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(1, secretKeyGenerateSecret);
            return Base64.encodeToString(cipher.doFinal(str.getBytes(StandardCharsets.UTF_8)), 0);
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    public static String decryptPassword(String str) {
        try {
            SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(PASSWORD_ENC_SECRET.getBytes(StandardCharsets.UTF_8)));
            byte[] bArrDecode = Base64.decode(str, 0);
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(2, secretKeyGenerateSecret);
            return new String(cipher.doFinal(bArrDecode));
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    public static String encryptNewPassword(String str) {
        try {
            SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(buildSecretKey().getBytes(StandardCharsets.UTF_8)));
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(1, secretKeyGenerateSecret);
            return Base64.encodeToString(cipher.doFinal(str.getBytes(StandardCharsets.UTF_8)), 0);
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    public static String decryptNewPassword(String str) {
        try {
            SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(buildSecretKey().getBytes(StandardCharsets.UTF_8)));
            byte[] bArrDecode = Base64.decode(str, 0);
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(2, secretKeyGenerateSecret);
            return new String(cipher.doFinal(bArrDecode));
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    public static String buildSecretKey() {
        HashMap map = new HashMap();
        int i = 0;
        map.put(0, 116);
        map.put(1, 104);
        map.put(2, 105);
        map.put(3, 115);
        map.put(4, 105);
        map.put(5, 115);
        map.put(6, 110);
        map.put(7, 101);
        map.put(8, 119);
        map.put(9, 109);
        map.put(10, 111);
        map.put(11, 104);
        map.put(12, 101);
        map.put(13, 110);
        map.put(14, 107);
        map.put(15, 101);
        map.put(16, Integer.valueOf(Imgproc.COLOR_YUV2RGBA_YVYU));
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 17; i2++) {
            arrayList.add(Integer.valueOf(i2));
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) map.get(Integer.valueOf(((Integer) it.next()).intValue()));
            if (num == null) {
                return getBackupData();
            }
            if (!isLowerAscii(num.intValue())) {
                return getBackupData();
            }
            char cIntValue = (char) num.intValue();
            sb.append(cIntValue);
            i += cIntValue ^ 7;
        }
        String string = sb.toString();
        if (string.length() != 17) {
            return getBackupData();
        }
        return i % 23 != 14 ? getBackupData() : string;
    }

    private static String getBackupData() {
        int[] iArr = {116, 104, 105, 115, 105, 115, 110, 101, 119, 109, 111, 104, 101, 110, 107, 101, Imgproc.COLOR_YUV2RGBA_YVYU};
        char[] cArr = new char[17];
        for (int i = 0; i < 17; i++) {
            cArr[i] = (char) iArr[i];
        }
        return new String(cArr);
    }
}
