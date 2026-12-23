package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class RuleAtom extends Atom {

    /* JADX INFO: renamed from: h */
    private float f720h;
    private SpaceAtom height;
    private int hunit;

    /* JADX INFO: renamed from: r */
    private float f721r;
    private SpaceAtom raise;
    private int runit;

    /* JADX INFO: renamed from: w */
    private float f722w;
    private SpaceAtom width;
    private int wunit;

    public RuleAtom(int wunit, float width, int hunit, float height, int runit, float raise) {
        this.wunit = wunit;
        this.hunit = hunit;
        this.runit = runit;
        this.f722w = width;
        this.f720h = height;
        this.f721r = raise;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        return new HorizontalRule(this.f720h * SpaceAtom.getFactor(this.hunit, env), this.f722w * SpaceAtom.getFactor(this.wunit, env), this.f721r * SpaceAtom.getFactor(this.runit, env));
    }
}
