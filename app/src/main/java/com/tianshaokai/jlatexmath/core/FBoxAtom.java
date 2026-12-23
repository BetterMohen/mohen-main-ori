package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class FBoxAtom extends Atom {
    public float INTERSPACE;
    protected final Atom base;

    /* JADX INFO: renamed from: bg */
    protected Integer f685bg;
    protected Integer line;

    public FBoxAtom(Atom base) {
        this.INTERSPACE = 0.65f;
        this.f685bg = null;
        this.line = null;
        if (base == null) {
            this.base = new RowAtom();
        } else {
            this.base = base;
            this.type = base.type;
        }
    }

    public FBoxAtom(Atom base, Integer bg, Integer line) {
        this(base);
        this.f685bg = bg;
        this.line = line;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        Box boxCreateBox = this.base.createBox(env);
        float defaultRuleThickness = env.getTeXFont().getDefaultRuleThickness(env.getStyle());
        float factor = this.INTERSPACE * SpaceAtom.getFactor(0, env);
        if (this.f685bg == null) {
            return new FramedBox(boxCreateBox, defaultRuleThickness, factor);
        }
        env.isColored = true;
        return new FramedBox(boxCreateBox, defaultRuleThickness, factor, this.line, this.f685bg);
    }
}
