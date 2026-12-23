package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class StyleAtom extends Atom {

    /* JADX INFO: renamed from: at */
    private Atom f727at;
    private int style;

    public StyleAtom(int style, Atom at) {
        this.style = style;
        this.f727at = at;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        int style = env.getStyle();
        env.setStyle(this.style);
        Box boxCreateBox = this.f727at.createBox(env);
        env.setStyle(style);
        return boxCreateBox;
    }
}
