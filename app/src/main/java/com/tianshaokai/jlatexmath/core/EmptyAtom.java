package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class EmptyAtom extends Atom {
    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        return new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
    }
}
