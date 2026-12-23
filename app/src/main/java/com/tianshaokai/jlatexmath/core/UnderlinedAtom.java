package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
class UnderlinedAtom extends Atom {
    private final Atom base;

    public UnderlinedAtom(Atom f) {
        this.base = f;
        this.type = 0;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        float defaultRuleThickness = env.getTeXFont().getDefaultRuleThickness(env.getStyle());
        Atom atom = this.base;
        Box strutBox = atom == null ? new StrutBox(0.0f, 0.0f, 0.0f, 0.0f) : atom.createBox(env);
        VerticalBox verticalBox = new VerticalBox();
        verticalBox.add(strutBox);
        verticalBox.add(new StrutBox(0.0f, 3.0f * defaultRuleThickness, 0.0f, 0.0f));
        verticalBox.add(new HorizontalRule(defaultRuleThickness, strutBox.getWidth(), 0.0f));
        verticalBox.setDepth(strutBox.getDepth() + (defaultRuleThickness * 5.0f));
        verticalBox.setHeight(strutBox.getHeight());
        return verticalBox;
    }
}
