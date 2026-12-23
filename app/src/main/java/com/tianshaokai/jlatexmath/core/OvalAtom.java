package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class OvalAtom extends FBoxAtom {
    public OvalAtom(Atom base) {
        super(base);
    }

    @Override // com.tianshaokai.jlatexmath.core.FBoxAtom, com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        return new OvalBox((FramedBox) super.createBox(env));
    }
}
