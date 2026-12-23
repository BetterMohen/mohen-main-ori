package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class XLeftRightArrowFactory {
    private static final Atom MINUS = SymbolAtom.get("minus");
    private static final Atom LEFT = SymbolAtom.get("leftarrow");
    private static final Atom RIGHT = SymbolAtom.get("rightarrow");

    public static Box create(boolean left, TeXEnvironment env, float width) {
        float f;
        env.getTeXFont();
        env.getStyle();
        Box boxCreateBox = (left ? LEFT : RIGHT).createBox(env);
        float height = boxCreateBox.getHeight();
        float depth = boxCreateBox.getDepth();
        float width2 = boxCreateBox.getWidth();
        if (width <= width2) {
            boxCreateBox.setDepth(depth / 2.0f);
            return boxCreateBox;
        }
        Box boxCreateBox2 = new SmashedAtom(MINUS, "").createBox(env);
        Box boxCreateBox3 = new SpaceAtom(5, -4.0f, 0.0f, 0.0f).createBox(env);
        float width3 = boxCreateBox2.getWidth() + boxCreateBox3.getWidth();
        float width4 = width2 + boxCreateBox3.getWidth();
        HorizontalBox horizontalBox = new HorizontalBox();
        float f2 = 0.0f;
        while (true) {
            f = width - width4;
            if (f2 >= f - width3) {
                break;
            }
            horizontalBox.add(boxCreateBox2);
            horizontalBox.add(boxCreateBox3);
            f2 += width3;
        }
        float width5 = (f - f2) / boxCreateBox2.getWidth();
        float f3 = (-2.0f) * width5;
        horizontalBox.add(new SpaceAtom(5, f3, 0.0f, 0.0f).createBox(env));
        horizontalBox.add(new ScaleAtom(MINUS, width5, 1.0d).createBox(env));
        if (left) {
            horizontalBox.add(0, new SpaceAtom(5, -3.5f, 0.0f, 0.0f).createBox(env));
            horizontalBox.add(0, boxCreateBox);
        } else {
            horizontalBox.add(new SpaceAtom(5, f3 - 2.0f, 0.0f, 0.0f).createBox(env));
            horizontalBox.add(boxCreateBox);
        }
        horizontalBox.setDepth(depth / 2.0f);
        horizontalBox.setHeight(height);
        return horizontalBox;
    }

    public static Box create(TeXEnvironment env, float width) {
        env.getTeXFont();
        env.getStyle();
        Box boxCreateBox = LEFT.createBox(env);
        Box boxCreateBox2 = RIGHT.createBox(env);
        float width2 = boxCreateBox.getWidth() + boxCreateBox2.getWidth();
        float f = 0.0f;
        if (width < width2) {
            HorizontalBox horizontalBox = new HorizontalBox(boxCreateBox);
            horizontalBox.add(new StrutBox(-Math.min(width2 - width, boxCreateBox.getWidth()), 0.0f, 0.0f, 0.0f));
            horizontalBox.add(boxCreateBox2);
            return horizontalBox;
        }
        Box boxCreateBox3 = new SmashedAtom(MINUS, "").createBox(env);
        Box boxCreateBox4 = new SpaceAtom(5, -3.4f, 0.0f, 0.0f).createBox(env);
        float width3 = boxCreateBox3.getWidth() + boxCreateBox4.getWidth();
        float width4 = width2 + (boxCreateBox4.getWidth() * 2.0f);
        HorizontalBox horizontalBox2 = new HorizontalBox();
        while (true) {
            float f2 = width - width4;
            if (f < f2 - width3) {
                horizontalBox2.add(boxCreateBox3);
                horizontalBox2.add(boxCreateBox4);
                f += width3;
            } else {
                horizontalBox2.add(new ScaleBox(boxCreateBox3, (f2 - f) / boxCreateBox3.getWidth(), 1.0d));
                horizontalBox2.add(0, boxCreateBox4);
                horizontalBox2.add(0, boxCreateBox);
                horizontalBox2.add(boxCreateBox4);
                horizontalBox2.add(boxCreateBox2);
                return horizontalBox2;
            }
        }
    }
}
