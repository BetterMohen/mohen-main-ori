package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class SsAtom extends Atom {
    private Atom base;

    public SsAtom(Atom base) {
        this.base = base;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        TeXEnvironment teXEnvironmentCopy = env.copy(env.getTeXFont().copy());
        teXEnvironmentCopy.getTeXFont().setSs(true);
        Box boxCreateBox = this.base.createBox(teXEnvironmentCopy);
        teXEnvironmentCopy.getTeXFont().setSs(false);
        return boxCreateBox;
    }
}
