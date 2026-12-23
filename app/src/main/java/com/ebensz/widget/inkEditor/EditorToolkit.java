package com.ebensz.widget.inkEditor;

import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public class EditorToolkit {
    public static RectF getComputedRectangle(float f, float f2, float f3, float f4) {
        RectF rectF = new RectF(f, f2, f3, f4);
        rectF.sort();
        return rectF;
    }

    public static RectF getComputedSquare(float f, float f2, float f3, float f4) {
        float f5;
        float f6;
        float f7;
        float f8;
        if (f <= f3 || f2 <= f4) {
            if (f <= f3 || f2 > f4) {
                if (f > f3 || f2 <= f4) {
                    f5 = f3 - f;
                    f6 = f4 - f2;
                    if (f5 < f6) {
                    }
                } else {
                    f5 = f3 - f;
                    f7 = f2 - f4;
                    if (f5 < f7) {
                        f2 = (f7 - f5) + f4;
                    }
                }
                f4 = f2;
                f7 = f5;
            } else {
                f8 = f - f3;
                f6 = f4 - f2;
                if (f8 < f6) {
                    f4 = f2;
                    f7 = f8;
                    f = f3;
                } else {
                    f = (f8 - f6) + f3;
                }
            }
            float f9 = f6;
            f4 = f2;
            f7 = f9;
        } else {
            f8 = f - f3;
            f7 = f2 - f4;
            if (f8 < f7) {
                f2 = (f7 - f8) + f4;
                f4 = f2;
                f7 = f8;
                f = f3;
            } else {
                f = (f8 - f7) + f3;
            }
        }
        return new RectF(f, f4, f + f7, f7 + f4);
    }
}
