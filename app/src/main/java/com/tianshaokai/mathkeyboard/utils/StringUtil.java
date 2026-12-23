package com.tianshaokai.mathkeyboard.utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class StringUtil {
    public static int appearNumber(String srcText, String findText) {
        Matcher matcher = Pattern.compile(findText).matcher(srcText);
        int i = 0;
        while (matcher.find()) {
            i++;
        }
        return i;
    }
}
