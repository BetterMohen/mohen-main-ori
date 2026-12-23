package com.tianshaokai.jlatexmath.core;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FencedAtom extends Atom {
    private static final int DELIMITER_FACTOR = 901;
    private static final float DELIMITER_SHORTFALL = 5.0f;
    private final Atom base;
    private SymbolAtom left;
    private final List<MiddleAtom> middle;
    private SymbolAtom right;

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public int getLeftType() {
        return 7;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public int getRightType() {
        return 7;
    }

    public FencedAtom(Atom base, SymbolAtom l, SymbolAtom r) {
        this(base, l, null, r);
    }

    public FencedAtom(Atom base, SymbolAtom l, List m, SymbolAtom r) {
        this.left = null;
        this.right = null;
        if (base == null) {
            this.base = new RowAtom();
        } else {
            this.base = base;
        }
        if (l == null || !l.getName().equals("normaldot")) {
            this.left = l;
        }
        if (r == null || !r.getName().equals("normaldot")) {
            this.right = r;
        }
        this.middle = m;
    }

    private static void center(Box box, float axis) {
        float height = box.getHeight();
        box.setShift((-(((box.getDepth() + height) / 2.0f) - height)) - axis);
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        TeXFont teXFont = env.getTeXFont();
        Box boxCreateBox = this.base.createBox(env);
        float factor = SpaceAtom.getFactor(3, env) * DELIMITER_SHORTFALL;
        float axisHeight = teXFont.getAxisHeight(env.getStyle());
        float fMax = Math.max(boxCreateBox.getHeight() - axisHeight, boxCreateBox.getDepth() + axisHeight);
        float fMax2 = Math.max((fMax / 500.0f) * 901.0f, (fMax * 2.0f) - factor);
        HorizontalBox horizontalBox = new HorizontalBox();
        if (this.middle != null) {
            for (int i = 0; i < this.middle.size(); i++) {
                MiddleAtom middleAtom = this.middle.get(i);
                if (middleAtom.base instanceof SymbolAtom) {
                    Box boxCreate = DelimiterFactory.create(((SymbolAtom) middleAtom.base).getName(), env, fMax2);
                    center(boxCreate, axisHeight);
                    middleAtom.box = boxCreate;
                }
            }
            if (this.middle.size() != 0) {
                boxCreateBox = this.base.createBox(env);
            }
        }
        SymbolAtom symbolAtom = this.left;
        if (symbolAtom != null) {
            Box boxCreate2 = DelimiterFactory.create(symbolAtom.getName(), env, fMax2);
            center(boxCreate2, axisHeight);
            horizontalBox.add(boxCreate2);
        }
        Atom atom = this.base;
        if (!(atom instanceof SpaceAtom)) {
            horizontalBox.add(Glue.get(4, atom.getLeftType(), env));
        }
        horizontalBox.add(boxCreateBox);
        Atom atom2 = this.base;
        if (!(atom2 instanceof SpaceAtom)) {
            horizontalBox.add(Glue.get(atom2.getRightType(), 5, env));
        }
        SymbolAtom symbolAtom2 = this.right;
        if (symbolAtom2 != null) {
            Box boxCreate3 = DelimiterFactory.create(symbolAtom2.getName(), env, fMax2);
            center(boxCreate3, axisHeight);
            horizontalBox.add(boxCreate3);
        }
        return horizontalBox;
    }
}
