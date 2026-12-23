package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class UnderscoreAtom extends Atom {

    /* JADX INFO: renamed from: w */
    public static SpaceAtom f733w = new SpaceAtom(0, 0.7f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: s */
    public static SpaceAtom f732s = new SpaceAtom(0, 0.06f, 0.0f, 0.0f);

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        float defaultRuleThickness = env.getTeXFont().getDefaultRuleThickness(env.getStyle());
        HorizontalBox horizontalBox = new HorizontalBox(f732s.createBox(env));
        horizontalBox.add(new HorizontalRule(defaultRuleThickness, f733w.createBox(env).getWidth(), 0.0f));
        return horizontalBox;
    }
}
