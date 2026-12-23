package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class BigDelimiterAtom extends Atom {
    public SymbolAtom delim;
    private int size;

    public BigDelimiterAtom(SymbolAtom delim, int size) {
        this.delim = delim;
        this.size = size;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        Box boxCreate = DelimiterFactory.create(this.delim, env, this.size);
        HorizontalBox horizontalBox = new HorizontalBox();
        float height = boxCreate.getHeight();
        boxCreate.setShift((((-(boxCreate.getDepth() + height)) / 2.0f) + height) - env.getTeXFont().getAxisHeight(env.getStyle()));
        horizontalBox.add(boxCreate);
        return horizontalBox;
    }
}
