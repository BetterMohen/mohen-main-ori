package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class MonoScaleAtom extends ScaleAtom {
    private float factor;

    /* JADX WARN: Illegal instructions before constructor call */
    public MonoScaleAtom(Atom base, float factor) {
        double d = factor;
        super(base, d, d);
        this.factor = factor;
    }

    @Override // com.tianshaokai.jlatexmath.core.ScaleAtom, com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        TeXEnvironment teXEnvironmentCopy = env.copy();
        float scaleFactor = teXEnvironmentCopy.getScaleFactor();
        teXEnvironmentCopy.setScaleFactor(this.factor);
        return new ScaleBox(this.base.createBox(teXEnvironmentCopy), this.factor / scaleFactor);
    }
}
