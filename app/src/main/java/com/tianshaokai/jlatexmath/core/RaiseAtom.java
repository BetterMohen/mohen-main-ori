package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class RaiseAtom extends Atom {
    private Atom base;

    /* JADX INFO: renamed from: d */
    private float f704d;
    private int dunit;

    /* JADX INFO: renamed from: h */
    private float f705h;
    private int hunit;

    /* JADX INFO: renamed from: r */
    private float f706r;
    private int runit;

    public RaiseAtom(Atom base, int runit, float r, int hunit, float h, int dunit, float d) {
        this.base = base;
        this.runit = runit;
        this.f706r = r;
        this.hunit = hunit;
        this.f705h = h;
        this.dunit = dunit;
        this.f704d = d;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public int getLeftType() {
        return this.base.getLeftType();
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public int getRightType() {
        return this.base.getRightType();
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        Box boxCreateBox = this.base.createBox(env);
        int i = this.runit;
        if (i == -1) {
            boxCreateBox.setShift(0.0f);
        } else {
            boxCreateBox.setShift((-this.f706r) * SpaceAtom.getFactor(i, env));
        }
        if (this.hunit == -1) {
            return boxCreateBox;
        }
        HorizontalBox horizontalBox = new HorizontalBox(boxCreateBox);
        horizontalBox.setHeight(this.f705h * SpaceAtom.getFactor(this.hunit, env));
        int i2 = this.dunit;
        if (i2 == -1) {
            horizontalBox.setDepth(0.0f);
        } else {
            horizontalBox.setDepth(this.f704d * SpaceAtom.getFactor(i2, env));
        }
        return horizontalBox;
    }
}
