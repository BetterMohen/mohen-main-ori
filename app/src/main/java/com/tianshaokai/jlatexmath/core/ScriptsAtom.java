package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class ScriptsAtom extends Atom {
    private static final SpaceAtom SCRIPT_SPACE = new SpaceAtom(3, 0.5f, 0.0f, 0.0f);
    private int align;
    private final Atom base;
    private final Atom subscript;
    private final Atom superscript;

    public ScriptsAtom(Atom base, Atom sub, Atom sup) {
        this.align = 0;
        this.base = base;
        this.subscript = sub;
        this.superscript = sup;
    }

    public ScriptsAtom(Atom base, Atom sub, Atom sup, boolean left) {
        this(base, sub, sup);
        if (left) {
            return;
        }
        this.align = 1;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0172  */
    /* JADX WARN: Code duplicated, block: B:59:0x019e  */
    /* JADX WARN: Code duplicated, block: B:66:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:67:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:69:0x01db  */
    /* JADX WARN: Code duplicated, block: B:70:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:73:0x0200  */
    /* JADX WARN: Code duplicated, block: B:74:0x020a  */
    /* JADX WARN: Code duplicated, block: B:76:0x023c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0257  */
    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        float height;
        float depth;
        float subDrop;
        float f;
        HorizontalBox horizontalBox;
        Box box;
        float f2;
        float depth2;
        Atom atom;
        Box boxCreateBox;
        float width;
        Atom atom2;
        HorizontalBox horizontalBox2;
        SpaceAtom spaceAtom;
        float sup2;
        float fMax;
        Atom atom3;
        float fMax2;
        float depth3;
        float f3;
        Box box2;
        float fAbs;
        Atom atom4 = this.base;
        Box strutBox = atom4 == null ? new StrutBox(0.0f, 0.0f, 0.0f, 0.0f) : atom4.createBox(env);
        StrutBox strutBox2 = new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
        if (this.subscript == null && this.superscript == null) {
            return strutBox;
        }
        TeXFont teXFont = env.getTeXFont();
        int style = env.getStyle();
        if (this.base.type_limits == 2 || (this.base.type_limits == 0 && style == 0)) {
            return new UnderOverAtom(new UnderOverAtom(this.base, this.subscript, 3, 0.3f, true, false), this.superscript, 3, 3.0f, true, true).createBox(env);
        }
        HorizontalBox horizontalBox3 = new HorizontalBox(strutBox);
        int lastFontId = strutBox.getLastFontId();
        if (lastFontId == -1) {
            lastFontId = teXFont.getMuFontId();
        }
        TeXEnvironment teXEnvironmentSubStyle = env.subStyle();
        TeXEnvironment teXEnvironmentSupStyle = env.supStyle();
        Atom atom5 = this.base;
        if (atom5 instanceof AccentedAtom) {
            Box boxCreateBox2 = ((AccentedAtom) atom5).base.createBox(env.crampStyle());
            height = boxCreateBox2.getHeight() - teXFont.getSupDrop(teXEnvironmentSupStyle.getStyle());
            depth = boxCreateBox2.getDepth();
            subDrop = teXFont.getSubDrop(teXEnvironmentSubStyle.getStyle());
        } else {
            if ((atom5 instanceof SymbolAtom) && atom5.type == 1) {
                Char nextLarger = teXFont.getChar(((SymbolAtom) this.base).getName(), style);
                if (style < 2 && teXFont.hasNextLarger(nextLarger)) {
                    nextLarger = teXFont.getNextLarger(nextLarger, style);
                }
                CharBox charBox = new CharBox(nextLarger);
                charBox.setShift(((-(charBox.getHeight() + charBox.getDepth())) / 2.0f) - env.getTeXFont().getAxisHeight(env.getStyle()));
                HorizontalBox horizontalBox4 = new HorizontalBox(charBox);
                float italic = nextLarger.getItalic();
                Box boxCreateBox3 = new SpaceAtom(2).createBox(env);
                if (italic > 1.0E-7f && this.subscript == null) {
                    horizontalBox4.add(new StrutBox(italic, 0.0f, 0.0f, 0.0f));
                }
                float height2 = horizontalBox4.getHeight() - teXFont.getSupDrop(teXEnvironmentSupStyle.getStyle());
                f2 = italic;
                depth2 = horizontalBox4.getDepth() + teXFont.getSubDrop(teXEnvironmentSubStyle.getStyle());
                f = height2;
                horizontalBox = horizontalBox4;
                box = boxCreateBox3;
            } else {
                Atom atom6 = this.base;
                if (atom6 instanceof CharSymbol) {
                    CharFont charFont = ((CharSymbol) atom6).getCharFont(teXFont);
                    float italic2 = (((CharSymbol) this.base).isMarkedAsTextSymbol() && teXFont.hasSpace(charFont.fontId)) ? 0.0f : teXFont.getChar(charFont, style).getItalic();
                    if (italic2 > 1.0E-7f && this.subscript == null) {
                        horizontalBox3.add(new StrutBox(italic2, 0.0f, 0.0f, 0.0f));
                        italic2 = 0.0f;
                    }
                    f = 0.0f;
                    horizontalBox = horizontalBox3;
                    box = strutBox2;
                    f2 = italic2;
                    depth2 = 0.0f;
                } else {
                    height = strutBox.getHeight() - teXFont.getSupDrop(teXEnvironmentSupStyle.getStyle());
                    depth = strutBox.getDepth();
                    subDrop = teXFont.getSubDrop(teXEnvironmentSubStyle.getStyle());
                }
            }
            atom = this.superscript;
            if (atom == null) {
                Box boxCreateBox4 = this.subscript.createBox(teXEnvironmentSubStyle);
                boxCreateBox4.setShift(Math.max(Math.max(depth2, teXFont.getSub1(style)), boxCreateBox4.getHeight() - ((Math.abs(teXFont.getXHeight(style, lastFontId)) * 4.0f) / 5.0f)));
                horizontalBox.add(boxCreateBox4);
                horizontalBox.add(box);
                return horizontalBox;
            }
            boxCreateBox = atom.createBox(teXEnvironmentSupStyle);
            width = boxCreateBox.getWidth();
            atom2 = this.subscript;
            if (atom2 != null && this.align == 1) {
                width = Math.max(width, atom2.createBox(teXEnvironmentSubStyle).getWidth());
            }
            horizontalBox2 = new HorizontalBox(boxCreateBox, width, this.align);
            spaceAtom = SCRIPT_SPACE;
            horizontalBox2.add(spaceAtom.createBox(env));
            if (style == 0) {
                sup2 = teXFont.getSup1(style);
            } else if (env.crampStyle().getStyle() == style) {
                sup2 = teXFont.getSup3(style);
            } else {
                sup2 = teXFont.getSup2(style);
            }
            fMax = Math.max(Math.max(f, sup2), boxCreateBox.getDepth() + (Math.abs(teXFont.getXHeight(style, lastFontId)) / 4.0f));
            atom3 = this.subscript;
            if (atom3 == null) {
                horizontalBox2.setShift(-fMax);
                horizontalBox.add(horizontalBox2);
                box2 = box;
            } else {
                Box boxCreateBox5 = atom3.createBox(teXEnvironmentSubStyle);
                Box box3 = box;
                HorizontalBox horizontalBox5 = new HorizontalBox(boxCreateBox5, width, this.align);
                horizontalBox5.add(spaceAtom.createBox(env));
                fMax2 = Math.max(depth2, teXFont.getSub2(style));
                float defaultRuleThickness = teXFont.getDefaultRuleThickness(style);
                depth3 = ((fMax - boxCreateBox.getDepth()) + fMax2) - boxCreateBox5.getHeight();
                f3 = defaultRuleThickness * 4.0f;
                if (depth3 < f3) {
                    fMax += f3 - depth3;
                    fAbs = ((Math.abs(teXFont.getXHeight(style, lastFontId)) * 4.0f) / 5.0f) - (fMax - boxCreateBox.getDepth());
                    if (fAbs > 0.0f) {
                        fMax += fAbs;
                        fMax2 -= fAbs;
                    }
                }
                VerticalBox verticalBox = new VerticalBox();
                horizontalBox2.setShift(f2);
                verticalBox.add(horizontalBox2);
                verticalBox.add(new StrutBox(0.0f, ((fMax - boxCreateBox.getDepth()) + fMax2) - boxCreateBox5.getHeight(), 0.0f, 0.0f));
                verticalBox.add(horizontalBox5);
                verticalBox.setHeight(fMax + boxCreateBox.getHeight());
                verticalBox.setDepth(fMax2 + boxCreateBox5.getDepth());
                horizontalBox.add(verticalBox);
                box2 = box3;
            }
            horizontalBox.add(box2);
            return horizontalBox;
        }
        depth2 = depth + subDrop;
        f = height;
        horizontalBox = horizontalBox3;
        box = strutBox2;
        f2 = 0.0f;
        atom = this.superscript;
        if (atom == null) {
            Box boxCreateBox6 = this.subscript.createBox(teXEnvironmentSubStyle);
            boxCreateBox6.setShift(Math.max(Math.max(depth2, teXFont.getSub1(style)), boxCreateBox6.getHeight() - ((Math.abs(teXFont.getXHeight(style, lastFontId)) * 4.0f) / 5.0f)));
            horizontalBox.add(boxCreateBox6);
            horizontalBox.add(box);
            return horizontalBox;
        }
        boxCreateBox = atom.createBox(teXEnvironmentSupStyle);
        width = boxCreateBox.getWidth();
        atom2 = this.subscript;
        if (atom2 != null) {
            width = Math.max(width, atom2.createBox(teXEnvironmentSubStyle).getWidth());
        }
        horizontalBox2 = new HorizontalBox(boxCreateBox, width, this.align);
        spaceAtom = SCRIPT_SPACE;
        horizontalBox2.add(spaceAtom.createBox(env));
        if (style == 0) {
            sup2 = teXFont.getSup1(style);
        } else if (env.crampStyle().getStyle() == style) {
            sup2 = teXFont.getSup3(style);
        } else {
            sup2 = teXFont.getSup2(style);
        }
        fMax = Math.max(Math.max(f, sup2), boxCreateBox.getDepth() + (Math.abs(teXFont.getXHeight(style, lastFontId)) / 4.0f));
        atom3 = this.subscript;
        if (atom3 == null) {
            horizontalBox2.setShift(-fMax);
            horizontalBox.add(horizontalBox2);
            box2 = box;
        } else {
            Box boxCreateBox7 = atom3.createBox(teXEnvironmentSubStyle);
            Box box4 = box;
            HorizontalBox horizontalBox6 = new HorizontalBox(boxCreateBox7, width, this.align);
            horizontalBox6.add(spaceAtom.createBox(env));
            fMax2 = Math.max(depth2, teXFont.getSub2(style));
            float defaultRuleThickness2 = teXFont.getDefaultRuleThickness(style);
            depth3 = ((fMax - boxCreateBox.getDepth()) + fMax2) - boxCreateBox7.getHeight();
            f3 = defaultRuleThickness2 * 4.0f;
            if (depth3 < f3) {
                fMax += f3 - depth3;
                fAbs = ((Math.abs(teXFont.getXHeight(style, lastFontId)) * 4.0f) / 5.0f) - (fMax - boxCreateBox.getDepth());
                if (fAbs > 0.0f) {
                    fMax += fAbs;
                    fMax2 -= fAbs;
                }
            }
            VerticalBox verticalBox2 = new VerticalBox();
            horizontalBox2.setShift(f2);
            verticalBox2.add(horizontalBox2);
            verticalBox2.add(new StrutBox(0.0f, ((fMax - boxCreateBox.getDepth()) + fMax2) - boxCreateBox7.getHeight(), 0.0f, 0.0f));
            verticalBox2.add(horizontalBox6);
            verticalBox2.setHeight(fMax + boxCreateBox.getHeight());
            verticalBox2.setDepth(fMax2 + boxCreateBox7.getDepth());
            horizontalBox.add(verticalBox2);
            box2 = box4;
        }
        horizontalBox.add(box2);
        return horizontalBox;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public int getLeftType() {
        return this.base.getLeftType();
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public int getRightType() {
        return this.base.getRightType();
    }
}
