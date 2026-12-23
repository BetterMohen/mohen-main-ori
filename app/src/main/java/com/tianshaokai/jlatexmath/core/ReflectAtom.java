package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class ReflectAtom extends Atom {
    private Atom base;

    public ReflectAtom(Atom base) {
        this.type = base.type;
        this.base = base;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        return new ReflectBox(this.base.createBox(env));
    }
}
