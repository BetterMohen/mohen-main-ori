package com.mohen.edu.main.util;

import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.security.SecureRandom;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class IDUtils {
    public static String getUniqueID() {
        return UUID.randomUUID().toString().replace(LatexConstant.MINUS, "").toLowerCase();
    }

    public static String getSixteenId() {
        StringBuilder sb = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        for (int i = 0; i < 16; i++) {
            int iNextInt = secureRandom.nextInt(3);
            if (iNextInt == 0) {
                sb.append(secureRandom.nextInt(10));
            } else if (iNextInt == 1) {
                sb.append((char) (secureRandom.nextInt(25) + 65));
            } else if (iNextInt == 2) {
                sb.append((char) (secureRandom.nextInt(25) + 97));
            }
        }
        return sb.toString().toLowerCase();
    }
}
