package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class ItAtom extends Atom {
    private Atom base;

    public ItAtom(Atom base) {
        this.base = base;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        if (this.base != null) {
            TeXEnvironment teXEnvironmentCopy = env.copy(env.getTeXFont().copy());
            teXEnvironmentCopy.getTeXFont().setIt(true);
            return this.base.createBox(teXEnvironmentCopy);
        }
        return new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
    }
}
