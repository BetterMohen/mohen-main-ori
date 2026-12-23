package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class UnderOverArrowAtom extends Atom {
    private String arrow;
    private Atom base;
    private boolean dble;
    private boolean left;
    private boolean over;

    public UnderOverArrowAtom(Atom base, boolean left, boolean over) {
        this.left = false;
        this.dble = false;
        this.base = base;
        this.arrow = left ? "leftarrow" : "rightarrow";
        this.left = left;
        this.over = over;
    }

    public UnderOverArrowAtom(Atom base, boolean over) {
        this.left = false;
        this.base = base;
        this.over = over;
        this.dble = true;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        Box boxCreate;
        float f;
        env.getTeXFont();
        env.getStyle();
        Atom atom = this.base;
        Box boxCreateBox = atom != null ? atom.createBox(env) : new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
        float width = new SpaceAtom(3, 1.0f, 0.0f, 0.0f).createBox(env).getWidth();
        if (this.dble) {
            boxCreate = XLeftRightArrowFactory.create(env, boxCreateBox.getWidth());
            f = width * 4.0f;
        } else {
            boxCreate = XLeftRightArrowFactory.create(this.left, env, boxCreateBox.getWidth());
            f = -width;
        }
        VerticalBox verticalBox = new VerticalBox();
        if (this.over) {
            verticalBox.add(boxCreate);
            verticalBox.add(new HorizontalBox(boxCreateBox, boxCreate.getWidth(), 2));
            float depth = verticalBox.getDepth() + verticalBox.getHeight();
            verticalBox.setDepth(boxCreateBox.getDepth());
            verticalBox.setHeight(depth - boxCreateBox.getDepth());
        } else {
            verticalBox.add(new HorizontalBox(boxCreateBox, boxCreate.getWidth(), 2));
            verticalBox.add(new StrutBox(0.0f, f, 0.0f, 0.0f));
            verticalBox.add(boxCreate);
            verticalBox.setDepth((verticalBox.getDepth() + verticalBox.getHeight()) - boxCreateBox.getHeight());
            verticalBox.setHeight(boxCreateBox.getHeight());
        }
        return verticalBox;
    }
}
