package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class FixedCharAtom extends CharSymbol {

    /* JADX INFO: renamed from: cf */
    private final CharFont f688cf;

    public FixedCharAtom(CharFont c) {
        this.f688cf = c;
    }

    @Override // com.tianshaokai.jlatexmath.core.CharSymbol
    public CharFont getCharFont(TeXFont tf) {
        return this.f688cf;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        return new CharBox(env.getTeXFont().getChar(this.f688cf, env.getStyle()));
    }
}
