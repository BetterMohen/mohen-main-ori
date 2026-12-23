package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class TypedAtom extends Atom {
    private final Atom atom;
    private final int leftType;
    private final int rightType;

    public TypedAtom(int leftType, int rightType, Atom atom) {
        this.leftType = leftType;
        this.rightType = rightType;
        this.atom = atom;
        this.type_limits = atom.type_limits;
    }

    public Atom getBase() {
        this.atom.type_limits = this.type_limits;
        return this.atom;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        return this.atom.createBox(env);
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public int getLeftType() {
        return this.leftType;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public int getRightType() {
        return this.rightType;
    }
}
