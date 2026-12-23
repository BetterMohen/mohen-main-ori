package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class UnderOverAtom extends Atom {
    private final Atom base;
    private final Atom over;
    private final boolean overScriptSize;
    private final float overSpace;
    private final int overUnit;
    private final Atom under;
    private final boolean underScriptSize;
    private final float underSpace;
    private final int underUnit;

    public UnderOverAtom(Atom base, Atom underOver, int underOverUnit, float underOverSpace, boolean underOverScriptSize, boolean over) {
        SpaceAtom.checkUnit(underOverUnit);
        this.base = base;
        this.type = this.type;
        if (over) {
            this.under = null;
            this.underSpace = 0.0f;
            this.underUnit = 0;
            this.underScriptSize = false;
            this.over = underOver;
            this.overUnit = underOverUnit;
            this.overSpace = underOverSpace;
            this.overScriptSize = underOverScriptSize;
            return;
        }
        this.under = underOver;
        this.underUnit = underOverUnit;
        this.underSpace = underOverSpace;
        this.underScriptSize = underOverScriptSize;
        this.overSpace = 0.0f;
        this.over = null;
        this.overUnit = 0;
        this.overScriptSize = false;
    }

    public UnderOverAtom(Atom base, Atom under, int underUnit, float underSpace, boolean underScriptSize, Atom over, int overUnit, float overSpace, boolean overScriptSize) throws InvalidUnitException {
        SpaceAtom.checkUnit(underUnit);
        SpaceAtom.checkUnit(overUnit);
        this.base = base;
        this.under = under;
        this.underUnit = underUnit;
        this.underSpace = underSpace;
        this.underScriptSize = underScriptSize;
        this.over = over;
        this.overUnit = overUnit;
        this.overSpace = overSpace;
        this.overScriptSize = overScriptSize;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        Box boxCreateBox;
        Atom atom = this.base;
        Box strutBox = atom == null ? new StrutBox(0.0f, 0.0f, 0.0f, 0.0f) : atom.createBox(env);
        float width = strutBox.getWidth();
        Atom atom2 = this.over;
        Box boxCreateBox2 = null;
        if (atom2 != null) {
            boxCreateBox = atom2.createBox(this.overScriptSize ? env.subStyle() : env);
            width = Math.max(width, boxCreateBox.getWidth());
        } else {
            boxCreateBox = null;
        }
        Atom atom3 = this.under;
        if (atom3 != null) {
            boxCreateBox2 = atom3.createBox(this.underScriptSize ? env.subStyle() : env);
            width = Math.max(width, boxCreateBox2.getWidth());
        }
        VerticalBox verticalBox = new VerticalBox();
        env.setLastFontId(strutBox.getLastFontId());
        if (this.over != null) {
            verticalBox.add(changeWidth(boxCreateBox, width));
            verticalBox.add(new SpaceAtom(this.overUnit, 0.0f, this.overSpace, 0.0f).createBox(env));
        }
        Box boxChangeWidth = changeWidth(strutBox, width);
        verticalBox.add(boxChangeWidth);
        float height = (verticalBox.getHeight() + verticalBox.getDepth()) - boxChangeWidth.getDepth();
        if (this.under != null) {
            verticalBox.add(new SpaceAtom(this.overUnit, 0.0f, this.underSpace, 0.0f).createBox(env));
            verticalBox.add(changeWidth(boxCreateBox2, width));
        }
        verticalBox.setDepth((verticalBox.getHeight() + verticalBox.getDepth()) - height);
        verticalBox.setHeight(height);
        return verticalBox;
    }

    private static Box changeWidth(Box b, float maxWidth) {
        return (b == null || Math.abs(maxWidth - b.getWidth()) <= 1.0E-7f) ? b : new HorizontalBox(b, maxWidth, 2);
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public int getLeftType() {
        return this.base.getLeftType();
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public int getRightType() {
        return this.base.getRightType();
    }
}
