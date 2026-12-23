package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class DoubleFramedAtom extends FBoxAtom {
    public DoubleFramedAtom(Atom base) {
        super(base);
    }

    @Override // com.tianshaokai.jlatexmath.core.FBoxAtom, com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        Box boxCreateBox = this.base.createBox(env);
        float defaultRuleThickness = env.getTeXFont().getDefaultRuleThickness(env.getStyle());
        float factor = this.INTERSPACE * SpaceAtom.getFactor(0, env);
        float f = 1.5f * defaultRuleThickness;
        return new FramedBox(new FramedBox(boxCreateBox, defaultRuleThickness * 0.75f, factor), f, (SpaceAtom.getFactor(3, env) * 0.5f) + f);
    }
}
