package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class VlineAtom extends Atom {
    private float height;

    /* JADX INFO: renamed from: n */
    private int f734n;
    private float shift;

    public VlineAtom(int n) {
        this.f734n = n;
    }

    public void setHeight(float height) {
        this.height = height;
    }

    public void setShift(float shift) {
        this.shift = shift;
    }

    public float getWidth(TeXEnvironment env) {
        if (this.f734n != 0) {
            return env.getTeXFont().getDefaultRuleThickness(env.getStyle()) * ((this.f734n * 3) - 2);
        }
        return 0.0f;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        int i;
        if (this.f734n != 0) {
            float defaultRuleThickness = env.getTeXFont().getDefaultRuleThickness(env.getStyle());
            HorizontalRule horizontalRule = new HorizontalRule(this.height, defaultRuleThickness, this.shift);
            StrutBox strutBox = new StrutBox(defaultRuleThickness * 2.0f, 0.0f, 0.0f, 0.0f);
            HorizontalBox horizontalBox = new HorizontalBox();
            int i2 = 0;
            while (true) {
                i = this.f734n;
                if (i2 >= i - 1) {
                    break;
                }
                horizontalBox.add(horizontalRule);
                horizontalBox.add(strutBox);
                i2++;
            }
            if (i > 0) {
                horizontalBox.add(horizontalRule);
            }
            return horizontalBox;
        }
        return new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
    }
}
