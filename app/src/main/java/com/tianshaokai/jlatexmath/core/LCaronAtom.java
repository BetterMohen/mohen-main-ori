package com.tianshaokai.jlatexmath.core;

import org.bouncycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes2.dex */
public class LCaronAtom extends Atom {
    private boolean upper;

    public LCaronAtom(boolean upper) {
        this.upper = upper;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        CharBox charBox = new CharBox(env.getTeXFont().getChar("textapos", env.getStyle()));
        HorizontalBox horizontalBox = new HorizontalBox(new CharBox(env.getTeXFont().getChar(this.upper ? Matrix.MATRIX_TYPE_RANDOM_LT : 'l', "mathnormal", env.getStyle())));
        if (this.upper) {
            horizontalBox.add(new SpaceAtom(0, -0.3f, 0.0f, 0.0f).createBox(env));
        } else {
            horizontalBox.add(new SpaceAtom(0, -0.13f, 0.0f, 0.0f).createBox(env));
        }
        horizontalBox.add(charBox);
        return horizontalBox;
    }
}
