package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class CharFont {
    public int boldFontId;

    /* JADX INFO: renamed from: c */
    public char f682c;
    public int fontId;

    public CharFont(char ch, int f) {
        this(ch, f, f);
    }

    public CharFont(char ch, int f, int bf) {
        this.f682c = ch;
        this.fontId = f;
        this.boldFontId = bf;
    }
}
