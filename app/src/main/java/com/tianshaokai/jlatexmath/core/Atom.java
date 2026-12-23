package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Atom implements Cloneable {
    public int type = 0;
    public int type_limits = 1;
    public int alignment = -1;

    public abstract Box createBox(TeXEnvironment env);

    public int getLeftType() {
        return this.type;
    }

    public int getRightType() {
        return this.type;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Atom m421clone() {
        try {
            return (Atom) super.clone();
        } catch (Exception unused) {
            return null;
        }
    }
}
