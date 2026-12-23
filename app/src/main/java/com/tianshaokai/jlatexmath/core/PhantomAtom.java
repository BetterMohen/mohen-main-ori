package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class PhantomAtom extends Atom implements Row {

    /* JADX INFO: renamed from: d */
    private boolean f700d;
    private RowAtom elements;

    /* JADX INFO: renamed from: h */
    private boolean f701h;

    /* JADX INFO: renamed from: w */
    private boolean f702w;

    public PhantomAtom(Atom el) {
        this.f702w = true;
        this.f701h = true;
        this.f700d = true;
        if (el == null) {
            this.elements = new RowAtom();
        } else {
            this.elements = new RowAtom(el);
        }
    }

    public PhantomAtom(Atom el, boolean width, boolean height, boolean depth) {
        this(el);
        this.f702w = width;
        this.f701h = height;
        this.f700d = depth;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        Box boxCreateBox = this.elements.createBox(env);
        return new StrutBox(this.f702w ? boxCreateBox.getWidth() : 0.0f, this.f701h ? boxCreateBox.getHeight() : 0.0f, this.f700d ? boxCreateBox.getDepth() : 0.0f, boxCreateBox.getShift());
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public int getLeftType() {
        return this.elements.getLeftType();
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public int getRightType() {
        return this.elements.getRightType();
    }

    @Override // com.tianshaokai.jlatexmath.core.Row
    public void setPreviousAtom(Dummy prev) {
        this.elements.setPreviousAtom(prev);
    }
}
