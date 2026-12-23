package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class OverUnderDelimiter extends Atom {
    private final Atom base;
    private final SpaceAtom kern;
    private final boolean over;
    private Atom script;
    private final SymbolAtom symbol;

    public OverUnderDelimiter(Atom base, Atom script, SymbolAtom s, int kernUnit, float kern, boolean over) throws InvalidUnitException {
        this.type = 7;
        this.base = base;
        this.script = script;
        this.symbol = s;
        this.kern = new SpaceAtom(kernUnit, 0.0f, kern, 0.0f);
        this.over = over;
    }

    public void addScript(Atom script) {
        this.script = script;
    }

    public boolean isOver() {
        return this.over;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        Atom atom = this.base;
        Box strutBox = atom == null ? new StrutBox(0.0f, 0.0f, 0.0f, 0.0f) : atom.createBox(env);
        Box boxCreate = DelimiterFactory.create(this.symbol.getName(), env, strutBox.getWidth());
        Box boxCreateBox = null;
        Atom atom2 = this.script;
        if (atom2 != null) {
            boxCreateBox = atom2.createBox(this.over ? env.supStyle() : env.subStyle());
        }
        float maxWidth = getMaxWidth(strutBox, boxCreate, boxCreateBox);
        return new OverUnderBox(maxWidth - strutBox.getWidth() > 1.0E-7f ? new HorizontalBox(strutBox, maxWidth, 2) : strutBox, new VerticalBox(boxCreate, maxWidth, 2), (boxCreateBox == null || maxWidth - boxCreateBox.getWidth() <= 1.0E-7f) ? boxCreateBox : new HorizontalBox(boxCreateBox, maxWidth, 2), this.kern.createBox(env).getHeight(), this.over);
    }

    private static float getMaxWidth(Box b, Box del, Box script) {
        float fMax = Math.max(b.getWidth(), del.getHeight() + del.getDepth());
        return script != null ? Math.max(fMax, script.getWidth()) : fMax;
    }
}
