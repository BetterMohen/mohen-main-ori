package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class GeoGebraLogoAtom extends Atom {
    @Override // com.tianshaokai.jlatexmath.core.Atom
    public int getLeftType() {
        return 0;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public int getRightType() {
        return 0;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        CharBox charBox = new CharBox(env.getTeXFont().getDefaultChar('o', env.getStyle()));
        return new GeoGebraLogoBox(charBox.width, charBox.height);
    }
}
