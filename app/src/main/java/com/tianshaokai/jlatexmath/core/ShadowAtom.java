package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class ShadowAtom extends FBoxAtom {
    public ShadowAtom(Atom base) {
        super(base);
    }

    @Override // com.tianshaokai.jlatexmath.core.FBoxAtom, com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        return new ShadowBox((FramedBox) super.createBox(env), env.getTeXFont().getDefaultRuleThickness(env.getStyle()) * 4.0f);
    }
}
