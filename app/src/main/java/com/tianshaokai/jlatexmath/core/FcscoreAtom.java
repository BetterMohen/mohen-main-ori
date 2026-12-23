package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class FcscoreAtom extends Atom {

    /* JADX INFO: renamed from: N */
    private int f686N;

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public int getLeftType() {
        return 0;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public int getRightType() {
        return 0;
    }

    public FcscoreAtom(int N) {
        this.f686N = N;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        float factor = SpaceAtom.getFactor(5, env) * 12.0f;
        int i = this.f686N;
        return new FcscoreBox(i == 5 ? 4 : i, 1.0f * factor, 0.07f * factor, 0.125f * factor, i == 5);
    }
}
