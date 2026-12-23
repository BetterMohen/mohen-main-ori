package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class OgonekAtom extends Atom {
    private static final SymbolAtom ogonek = SymbolAtom.get("ogonek");
    private Atom base;

    public OgonekAtom(Atom base) {
        this.base = base;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        Box horizontalBox;
        Box boxCreateBox = this.base.createBox(env);
        VerticalBox verticalBox = new VerticalBox();
        verticalBox.add(boxCreateBox);
        Char r8 = env.getTeXFont().getChar("ogonek", env.getStyle());
        float italic = r8.getItalic();
        CharBox charBox = new CharBox(r8);
        if (Math.abs(italic) > 1.0E-7f) {
            horizontalBox = new HorizontalBox(new StrutBox(-italic, 0.0f, 0.0f, 0.0f));
            horizontalBox.add(charBox);
        } else {
            horizontalBox = charBox;
        }
        HorizontalBox horizontalBox2 = new HorizontalBox(horizontalBox, boxCreateBox.getWidth(), 1);
        verticalBox.add(new StrutBox(0.0f, -charBox.getHeight(), 0.0f, 0.0f));
        verticalBox.add(horizontalBox2);
        float height = verticalBox.getHeight() + verticalBox.getDepth();
        verticalBox.setHeight(boxCreateBox.getHeight());
        verticalBox.setDepth(height - boxCreateBox.getHeight());
        return verticalBox;
    }
}
