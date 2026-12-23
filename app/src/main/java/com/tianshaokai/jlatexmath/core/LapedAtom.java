package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class LapedAtom extends Atom {

    /* JADX INFO: renamed from: at */
    private Atom f692at;
    private char type;

    public LapedAtom(Atom at, char type) {
        this.f692at = at;
        this.type = type;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        Box boxCreateBox = this.f692at.createBox(env);
        VerticalBox verticalBox = new VerticalBox();
        verticalBox.add(boxCreateBox);
        verticalBox.setWidth(0.0f);
        char c = this.type;
        if (c == 'l') {
            boxCreateBox.setShift(-boxCreateBox.getWidth());
        } else if (c == 'r') {
            boxCreateBox.setShift(0.0f);
        } else {
            boxCreateBox.setShift((-boxCreateBox.getWidth()) / 2.0f);
        }
        return verticalBox;
    }
}
