package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class HdotsforAtom extends MulticolumnAtom {
    private static final Atom ldotp = SymbolAtom.get("ldotp");
    private static final Atom thin = new SpaceAtom(1);
    private float coeff;

    public HdotsforAtom(int n, float coeff) {
        super(n, "c", ldotp);
        this.coeff = coeff;
    }

    @Override // com.tianshaokai.jlatexmath.core.MulticolumnAtom, com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        StrutBox strutBox = new StrutBox(this.coeff * thin.createBox(env).getWidth(), 0.0f, 0.0f, 0.0f);
        HorizontalBox horizontalBox = new HorizontalBox(strutBox);
        horizontalBox.add(ldotp.createBox(env));
        horizontalBox.add(strutBox);
        if (this.f699w != 0.0f) {
            horizontalBox.getWidth();
            HorizontalBox horizontalBox2 = new HorizontalBox(horizontalBox);
            while (horizontalBox2.getWidth() < this.f699w) {
                horizontalBox2.add(horizontalBox);
            }
            horizontalBox = new HorizontalBox(horizontalBox2, this.f699w, 2);
        }
        horizontalBox.type = 12;
        return horizontalBox;
    }
}
