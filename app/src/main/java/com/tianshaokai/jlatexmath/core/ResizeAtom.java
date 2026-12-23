package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class ResizeAtom extends Atom {
    private Atom base;

    /* JADX INFO: renamed from: h */
    private float f707h;
    private int hunit;
    private boolean keepaspectratio;

    /* JADX INFO: renamed from: w */
    private float f708w;
    private int wunit;

    public ResizeAtom(Atom base, String ws, String hs, boolean keepaspectratio) {
        this.type = base.type;
        this.base = base;
        this.keepaspectratio = keepaspectratio;
        float[] length = SpaceAtom.getLength(ws == null ? "" : ws);
        float[] length2 = SpaceAtom.getLength(hs == null ? "" : hs);
        if (length.length != 2) {
            this.wunit = -1;
        } else {
            this.wunit = (int) length[0];
            this.f708w = length[1];
        }
        if (length2.length != 2) {
            this.hunit = -1;
        } else {
            this.hunit = (int) length2[0];
            this.f707h = length2[1];
        }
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
        double factor;
        double d;
        double d2;
        Box boxCreateBox = this.base.createBox(env);
        int i = this.wunit;
        if (i == -1 && this.hunit == -1) {
            return boxCreateBox;
        }
        if (i != -1 && this.hunit != -1) {
            double factor2 = (this.f708w * SpaceAtom.getFactor(i, env)) / boxCreateBox.width;
            double factor3 = (this.f707h * SpaceAtom.getFactor(this.hunit, env)) / boxCreateBox.height;
            if (this.keepaspectratio) {
                factor = Math.min(factor2, factor3);
            } else {
                d = factor3;
                d2 = factor2;
            }
            return new ScaleBox(boxCreateBox, d2, d);
        }
        if (i != -1 && this.hunit == -1) {
            factor = (this.f708w * SpaceAtom.getFactor(i, env)) / boxCreateBox.width;
        } else {
            factor = (this.f707h * SpaceAtom.getFactor(this.hunit, env)) / boxCreateBox.height;
        }
        d2 = factor;
        d = d2;
        return new ScaleBox(boxCreateBox, d2, d);
    }
}
