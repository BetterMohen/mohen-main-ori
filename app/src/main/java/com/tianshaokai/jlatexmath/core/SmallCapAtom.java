package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class SmallCapAtom extends Atom {
    protected Atom base;

    public SmallCapAtom(Atom base) {
        this.base = base;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        boolean smallCap = env.getSmallCap();
        env.setSmallCap(true);
        Box boxCreateBox = this.base.createBox(env);
        env.setSmallCap(smallCap);
        return boxCreateBox;
    }
}
