package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class VCenteredAtom extends Atom {
    private final Atom atom;

    public VCenteredAtom(Atom atom) {
        this.atom = atom;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        Box boxCreateBox = this.atom.createBox(env);
        boxCreateBox.setShift((-((boxCreateBox.getHeight() + boxCreateBox.getDepth()) / 2.0f)) - env.getTeXFont().getAxisHeight(env.getStyle()));
        return new HorizontalBox(boxCreateBox);
    }
}
