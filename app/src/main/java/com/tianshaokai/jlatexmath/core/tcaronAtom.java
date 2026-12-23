package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class tcaronAtom extends Atom {
    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        CharBox charBox = new CharBox(env.getTeXFont().getChar("textapos", env.getStyle()));
        HorizontalBox horizontalBox = new HorizontalBox(new CharBox(env.getTeXFont().getChar('t', "mathnormal", env.getStyle())));
        horizontalBox.add(new SpaceAtom(0, -0.3f, 0.0f, 0.0f).createBox(env));
        horizontalBox.add(charBox);
        return horizontalBox;
    }
}
