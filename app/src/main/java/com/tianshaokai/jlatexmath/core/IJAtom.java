package com.tianshaokai.jlatexmath.core;

import com.itextpdf.text.pdf.Barcode128;

/* JADX INFO: loaded from: classes2.dex */
public class IJAtom extends Atom {
    private boolean upper;

    public IJAtom(boolean upper) {
        this.upper = upper;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        CharBox charBox = new CharBox(env.getTeXFont().getChar(this.upper ? 'I' : Barcode128.START_C, "mathnormal", env.getStyle()));
        CharBox charBox2 = new CharBox(env.getTeXFont().getChar(this.upper ? 'J' : 'j', "mathnormal", env.getStyle()));
        HorizontalBox horizontalBox = new HorizontalBox(charBox);
        horizontalBox.add(new SpaceAtom(0, -0.065f, 0.0f, 0.0f).createBox(env));
        horizontalBox.add(charBox2);
        return horizontalBox;
    }
}
