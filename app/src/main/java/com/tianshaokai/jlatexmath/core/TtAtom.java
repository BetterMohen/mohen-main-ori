package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class TtAtom extends Atom {
    private Atom base;

    public TtAtom(Atom base) {
        this.base = base;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        TeXEnvironment teXEnvironmentCopy = env.copy(env.getTeXFont().copy());
        teXEnvironmentCopy.getTeXFont().setTt(true);
        Box boxCreateBox = this.base.createBox(teXEnvironmentCopy);
        teXEnvironmentCopy.getTeXFont().setTt(false);
        return boxCreateBox;
    }
}
