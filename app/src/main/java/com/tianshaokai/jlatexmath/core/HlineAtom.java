package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class HlineAtom extends Atom {
    private float shift;
    private float width;

    public void setWidth(float width) {
        this.width = width;
    }

    public void setShift(float shift) {
        this.shift = shift;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        HorizontalRule horizontalRule = new HorizontalRule(env.getTeXFont().getDefaultRuleThickness(env.getStyle()), this.width, this.shift, false);
        VerticalBox verticalBox = new VerticalBox();
        verticalBox.add(horizontalRule);
        verticalBox.type = 13;
        return verticalBox;
    }
}
