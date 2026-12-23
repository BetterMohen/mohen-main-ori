package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class StrikeThroughAtom extends Atom {

    /* JADX INFO: renamed from: at */
    private Atom f726at;

    public StrikeThroughAtom(Atom at) {
        this.f726at = at;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        TeXFont teXFont = env.getTeXFont();
        int style = env.getStyle();
        float axisHeight = teXFont.getAxisHeight(style);
        float defaultRuleThickness = teXFont.getDefaultRuleThickness(style);
        Box boxCreateBox = this.f726at.createBox(env);
        HorizontalRule horizontalRule = new HorizontalRule(defaultRuleThickness, boxCreateBox.getWidth(), (-axisHeight) + defaultRuleThickness, false);
        HorizontalBox horizontalBox = new HorizontalBox();
        horizontalBox.add(boxCreateBox);
        horizontalBox.add(new StrutBox(-boxCreateBox.getWidth(), 0.0f, 0.0f, 0.0f));
        horizontalBox.add(horizontalRule);
        return horizontalBox;
    }
}
