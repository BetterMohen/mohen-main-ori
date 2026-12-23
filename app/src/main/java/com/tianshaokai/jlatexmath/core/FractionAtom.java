package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class FractionAtom extends Atom {
    private float defFactor;
    private boolean defFactorSet;
    private int denomAlign;
    private Atom denominator;
    private boolean noDefault;
    private int numAlign;
    private Atom numerator;
    private float thickness;
    private int unit;

    private int checkAlignment(int align) {
        if (align == 0 || align == 1) {
            return align;
        }
        return 2;
    }

    public FractionAtom(Atom num, Atom den) {
        this(num, den, true);
    }

    public FractionAtom(Atom num, Atom den, boolean rule) {
        this(num, den, !rule, 2, 0.0f);
    }

    public FractionAtom(Atom num, Atom den, boolean noDef, int unit, float t) throws InvalidUnitException {
        this.noDefault = false;
        this.numAlign = 2;
        this.denomAlign = 2;
        this.defFactorSet = false;
        SpaceAtom.checkUnit(unit);
        this.numerator = num;
        this.denominator = den;
        this.noDefault = noDef;
        this.thickness = t;
        this.unit = unit;
        this.type = 7;
    }

    public FractionAtom(Atom num, Atom den, boolean rule, int numAlign, int denomAlign) {
        this(num, den, rule);
        this.numAlign = checkAlignment(numAlign);
        this.denomAlign = checkAlignment(denomAlign);
    }

    public FractionAtom(Atom num, Atom den, float defFactor, int numAlign, int denomAlign) {
        this(num, den, true, numAlign, denomAlign);
        this.defFactor = defFactor;
        this.defFactorSet = true;
    }

    public FractionAtom(Atom num, Atom den, int unit, float t, int numAlign, int denomAlign) {
        this(num, den, unit, t);
        this.numAlign = checkAlignment(numAlign);
        this.denomAlign = checkAlignment(denomAlign);
    }

    public FractionAtom(Atom num, Atom den, int unit, float t) {
        this(num, den, true, unit, t);
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        float denom2;
        float num3;
        TeXFont teXFont = env.getTeXFont();
        int style = env.getStyle();
        float defaultRuleThickness = teXFont.getDefaultRuleThickness(style);
        if (this.noDefault) {
            this.thickness *= SpaceAtom.getFactor(this.unit, env);
        } else {
            this.thickness = this.defFactorSet ? this.defFactor * defaultRuleThickness : defaultRuleThickness;
        }
        Atom atom = this.numerator;
        Box strutBox = atom == null ? new StrutBox(0.0f, 0.0f, 0.0f, 0.0f) : atom.createBox(env.numStyle());
        Atom atom2 = this.denominator;
        Box strutBox2 = atom2 == null ? new StrutBox(0.0f, 0.0f, 0.0f, 0.0f) : atom2.createBox(env.denomStyle());
        if (strutBox.getWidth() < strutBox2.getWidth()) {
            strutBox = new HorizontalBox(strutBox, strutBox2.getWidth(), this.numAlign);
        } else {
            strutBox2 = new HorizontalBox(strutBox2, strutBox.getWidth(), this.denomAlign);
        }
        if (style < 2) {
            num3 = teXFont.getNum1(style);
            denom2 = teXFont.getDenom1(style);
        } else {
            denom2 = teXFont.getDenom2(style);
            if (this.thickness > 0.0f) {
                num3 = teXFont.getNum2(style);
            } else {
                num3 = teXFont.getNum3(style);
            }
        }
        VerticalBox verticalBox = new VerticalBox();
        verticalBox.add(strutBox);
        float axisHeight = teXFont.getAxisHeight(style);
        float f = this.thickness;
        if (f > 0.0f) {
            float f2 = style < 2 ? 3.0f * f : f;
            float f3 = f / 2.0f;
            float depth = (num3 - strutBox.getDepth()) - (axisHeight + f3);
            float height = (axisHeight - f3) - (strutBox2.getHeight() - denom2);
            float f4 = f2 - depth;
            float f5 = f2 - height;
            if (f4 > 0.0f) {
                num3 += f4;
                depth += f4;
            }
            if (f5 > 0.0f) {
                denom2 += f5;
                height += f5;
            }
            verticalBox.add(new StrutBox(0.0f, depth, 0.0f, 0.0f));
            verticalBox.add(new HorizontalRule(this.thickness, strutBox.getWidth(), 0.0f));
            verticalBox.add(new StrutBox(0.0f, height, 0.0f, 0.0f));
        } else {
            float f6 = style < 2 ? defaultRuleThickness * 7.0f : defaultRuleThickness * 3.0f;
            float depth2 = (num3 - strutBox.getDepth()) - (strutBox2.getHeight() - denom2);
            float f7 = (f6 - depth2) / 2.0f;
            if (f7 > 0.0f) {
                num3 += f7;
                denom2 += f7;
                depth2 += f7 * 2.0f;
            }
            verticalBox.add(new StrutBox(0.0f, depth2, 0.0f, 0.0f));
        }
        verticalBox.add(strutBox2);
        verticalBox.setHeight(num3 + strutBox.getHeight());
        verticalBox.setDepth(denom2 + strutBox2.getDepth());
        return new HorizontalBox(verticalBox, verticalBox.getWidth() + (new SpaceAtom(0, 0.12f, 0.0f, 0.0f).createBox(env).getWidth() * 2.0f), 2);
    }
}
