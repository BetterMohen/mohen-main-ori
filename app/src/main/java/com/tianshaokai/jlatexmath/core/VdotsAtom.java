package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class VdotsAtom extends Atom {
    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        Box boxCreateBox = SymbolAtom.get("ldotp").createBox(env);
        VerticalBox verticalBox = new VerticalBox(boxCreateBox, 0.0f, 4);
        Box boxCreateBox2 = new SpaceAtom(5, 0.0f, 4.0f, 0.0f).createBox(env);
        verticalBox.add(boxCreateBox2);
        verticalBox.add(boxCreateBox);
        verticalBox.add(boxCreateBox2);
        verticalBox.add(boxCreateBox);
        float depth = verticalBox.getDepth();
        float height = verticalBox.getHeight();
        verticalBox.setDepth(0.0f);
        verticalBox.setHeight(depth + height);
        return verticalBox;
    }
}
