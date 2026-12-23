package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class MathAtom extends Atom {
    protected Atom base;
    private int style;

    public MathAtom(Atom base, int style) {
        this.base = base;
        this.style = style;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        TeXEnvironment teXEnvironmentCopy = env.copy(env.getTeXFont().copy());
        teXEnvironmentCopy.getTeXFont().setRoman(false);
        int style = teXEnvironmentCopy.getStyle();
        teXEnvironmentCopy.setStyle(this.style);
        Box boxCreateBox = this.base.createBox(teXEnvironmentCopy);
        teXEnvironmentCopy.setStyle(style);
        return boxCreateBox;
    }
}
