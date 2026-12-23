package com.mohen.ink;

import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes2.dex */
public class NumberUtils {
    public static float keepOne1(float f) {
        return Float.parseFloat(new DecimalFormat("#.#").format(f));
    }

    public static float keepThree1(float f) {
        return Float.parseFloat(new DecimalFormat("#.###").format(f));
    }
}
