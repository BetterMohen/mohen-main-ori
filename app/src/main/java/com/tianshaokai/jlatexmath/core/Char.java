package com.tianshaokai.jlatexmath.core;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes2.dex */
public class Char {

    /* JADX INFO: renamed from: c */
    private final char f678c;
    private final Typeface font;
    private final int fontCode;

    /* JADX INFO: renamed from: m */
    private final Metrics f679m;

    public Char(char c, Typeface f, int fc, Metrics m) {
        this.font = f;
        this.fontCode = fc;
        this.f678c = c;
        this.f679m = m;
    }

    public CharFont getCharFont() {
        return new CharFont(this.f678c, this.fontCode);
    }

    public char getChar() {
        return this.f678c;
    }

    public Typeface getFont() {
        return this.font;
    }

    public int getFontCode() {
        return this.fontCode;
    }

    public float getWidth() {
        return this.f679m.getWidth();
    }

    public float getItalic() {
        return this.f679m.getItalic();
    }

    public float getHeight() {
        return this.f679m.getHeight();
    }

    public float getDepth() {
        return this.f679m.getDepth();
    }

    public Metrics getMetrics() {
        return this.f679m;
    }
}
