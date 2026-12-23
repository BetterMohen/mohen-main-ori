package com.tianshaokai.mathkeyboard.utils;

/* JADX INFO: loaded from: classes2.dex */
public class Config {
    public static final String BASE_PATH = "/sdcard/mohen/practice/";
    public static final int TYPE_AUDIO = 3;
    public static final int TYPE_INPUT_MATH = 6;
    public static final int TYPE_LOCUS = 1;
    public static final int TYPE_LOCUS_EXPAND = 2;
    public static final int TYPE_PIC = 4;
    public static final int TYPE_STRING = 0;
    public static final int TYPE_UNDEFINE = -1;

    public static String getRandomString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 9; i++) {
            sb.append(((int) (Math.random() * 10.0d)) + "");
        }
        return sb.toString();
    }
}
