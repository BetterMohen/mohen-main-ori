package com.mohen.edu.main.util;

import com.itextpdf.text.html.HtmlTags;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class NumberUtil {
    public static String[] chnNumChar = {"零", "一", "二", "三", "四", "五", "六", "七", "八", "九"};
    public static char[] chnNumChinese = {38646, 19968, 20108, 19977, 22235, 20116, 20845, 19971, 20843, 20061};
    public static String[] chnUnitSection = {"", "万", "亿", "万亿"};
    public static String[] chnUnitChar = {"", "十", "百", "千"};
    public static HashMap intList = new HashMap();

    public static int getNumOne() {
        return 127;
    }

    static {
        for (int i = 0; i < chnNumChar.length; i++) {
            intList.put(Character.valueOf(chnNumChinese[i]), Integer.valueOf(i));
        }
        intList.put((char) 21313, 10);
        intList.put((char) 30334, 100);
        intList.put((char) 21315, 1000);
    }

    public static String toChinese(int i) {
        String strNumberToChinese = numberToChinese(i);
        return (strNumberToChinese.length() != 1 && strNumberToChinese.substring(1, 2).equals("十") && strNumberToChinese.substring(0, 1).equals("一")) ? strNumberToChinese.substring(1, strNumberToChinese.length()) : strNumberToChinese;
    }

    public static String numberToChinese(int i) {
        String str;
        if (i == 0) {
            return "零";
        }
        String str2 = new String();
        String str3 = new String();
        new String();
        boolean z = false;
        int i2 = 0;
        while (i > 0) {
            int i3 = i % 10000;
            if (z) {
                str2 = chnNumChar[0] + str2;
            }
            String strSectionTOChinese = sectionTOChinese(i3, str3);
            if (i3 != 0) {
                str = strSectionTOChinese + chnUnitSection[i2];
            } else {
                str = chnUnitSection[0] + strSectionTOChinese;
            }
            str2 = str + str2;
            z = i3 < 1000 && i3 > 0;
            i /= 10000;
            i2++;
            str3 = "";
        }
        return str2;
    }

    public static String sectionTOChinese(int i, String str) {
        new String();
        boolean z = true;
        int i2 = 0;
        while (i > 0) {
            int i3 = i % 10;
            if (i3 != 0) {
                str = (chnNumChar[i3] + chnUnitChar[i2]) + str;
                z = false;
            } else if (!z) {
                str = chnNumChar[0] + str;
                z = true;
            }
            i2++;
            i /= 10;
        }
        return str;
    }

    public static int getNumTwo() {
        boolean z;
        int i = 200;
        while (true) {
            int i2 = 2;
            while (true) {
                if (i2 * i2 > i) {
                    z = true;
                    break;
                }
                if (i % i2 == 0) {
                    z = false;
                    break;
                }
                i2++;
            }
            if (z && i == 211) {
                return i;
            }
            i++;
        }
    }

    public static int getNumThree() {
        return HtmlTags.A.charAt(0);
    }

    public static int getNumFour() {
        int[] iArr = {12, 7, 22, 9};
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            i ^= iArr[i2];
        }
        return i + 40;
    }

    public static int getNumFive() {
        return (Integer.rotateRight(69, 2) % 37) % 20;
    }
}
