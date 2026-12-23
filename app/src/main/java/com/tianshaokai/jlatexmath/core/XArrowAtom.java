package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class XArrowAtom extends Atom {
    private boolean left;
    private Atom over;
    private Atom under;

    public XArrowAtom(Atom over, Atom under, boolean left) {
        this.over = over;
        this.under = under;
        this.left = left;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        env.getTeXFont();
        env.getStyle();
        Atom atom = this.over;
        Box boxCreateBox = atom != null ? atom.createBox(env.supStyle()) : new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
        Atom atom2 = this.under;
        Box boxCreateBox2 = atom2 != null ? atom2.createBox(env.subStyle()) : new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
        Box boxCreateBox3 = new SpaceAtom(0, 1.5f, 0.0f, 0.0f).createBox(env.supStyle());
        Box boxCreateBox4 = new SpaceAtom(0, 1.5f, 0.0f, 0.0f).createBox(env.subStyle());
        Box boxCreateBox5 = new SpaceAtom(5, 0.0f, 2.0f, 0.0f).createBox(env);
        float fMax = Math.max(boxCreateBox.getWidth() + (boxCreateBox3.getWidth() * 2.0f), boxCreateBox2.getWidth() + (boxCreateBox4.getWidth() * 2.0f));
        Box boxCreate = XLeftRightArrowFactory.create(this.left, env, fMax);
        HorizontalBox horizontalBox = new HorizontalBox(boxCreateBox, fMax, 2);
        HorizontalBox horizontalBox2 = new HorizontalBox(boxCreateBox2, fMax, 2);
        VerticalBox verticalBox = new VerticalBox();
        verticalBox.add(horizontalBox);
        verticalBox.add(boxCreateBox5);
        verticalBox.add(boxCreate);
        verticalBox.add(boxCreateBox5);
        verticalBox.add(horizontalBox2);
        float height = verticalBox.getHeight() + verticalBox.getDepth();
        float height2 = boxCreateBox5.getHeight() + boxCreateBox5.getDepth() + horizontalBox2.getHeight() + horizontalBox2.getDepth();
        verticalBox.setDepth(height2);
        verticalBox.setHeight(height - height2);
        return new HorizontalBox(verticalBox, verticalBox.getWidth() + (boxCreateBox5.getHeight() * 2.0f), 2);
    }
}
