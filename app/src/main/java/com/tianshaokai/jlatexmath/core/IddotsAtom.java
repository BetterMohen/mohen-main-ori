package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class IddotsAtom extends Atom {
    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        float width = TeXFormula.get("ldots").root.createBox(env).getWidth();
        Box boxCreateBox = SymbolAtom.get("ldotp").createBox(env);
        HorizontalBox horizontalBox = new HorizontalBox(boxCreateBox, width, 1);
        HorizontalBox horizontalBox2 = new HorizontalBox(boxCreateBox, width, 2);
        HorizontalBox horizontalBox3 = new HorizontalBox(boxCreateBox, width, 0);
        Box boxCreateBox2 = new SpaceAtom(5, 0.0f, 4.0f, 0.0f).createBox(env);
        VerticalBox verticalBox = new VerticalBox();
        verticalBox.add(horizontalBox);
        verticalBox.add(boxCreateBox2);
        verticalBox.add(horizontalBox2);
        verticalBox.add(boxCreateBox2);
        verticalBox.add(horizontalBox3);
        verticalBox.setHeight(verticalBox.getHeight() + verticalBox.getDepth());
        verticalBox.setDepth(0.0f);
        return verticalBox;
    }
}
