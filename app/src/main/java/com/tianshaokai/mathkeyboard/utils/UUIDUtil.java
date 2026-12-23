package com.tianshaokai.mathkeyboard.utils;

import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class UUIDUtil {
    public static String generator() {
        String string = UUID.randomUUID().toString();
        return string.substring(0, 8) + string.substring(9, 13) + string.substring(14, 18) + string.substring(19, 23) + string.substring(24);
    }
}
