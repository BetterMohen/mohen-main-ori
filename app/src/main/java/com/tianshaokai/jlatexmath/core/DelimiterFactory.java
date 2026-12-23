package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class DelimiterFactory {
    public static Box create(SymbolAtom symbol, TeXEnvironment env, int size) {
        if (size > 4) {
            return symbol.createBox(env);
        }
        TeXFont teXFont = env.getTeXFont();
        int style = env.getStyle();
        Char nextLarger = teXFont.getChar(symbol.getName(), style);
        int i = 1;
        while (i <= size && teXFont.hasNextLarger(nextLarger)) {
            nextLarger = teXFont.getNextLarger(nextLarger, style);
            i++;
        }
        if (i <= size && !teXFont.hasNextLarger(nextLarger)) {
            CharBox charBox = new CharBox(teXFont.getChar('A', "mathnormal", style));
            return create(symbol.getName(), env, size * (charBox.getHeight() + charBox.getDepth()));
        }
        return new CharBox(nextLarger);
    }

    public static Box create(String symbol, TeXEnvironment env, float minHeight) {
        float f;
        TeXFont teXFont = env.getTeXFont();
        int style = env.getStyle();
        Char nextLarger = teXFont.getChar(symbol, style);
        Metrics metrics = nextLarger.getMetrics();
        float height = metrics.getHeight();
        float depth = metrics.getDepth();
        while (true) {
            f = height + depth;
            if (f >= minHeight || !teXFont.hasNextLarger(nextLarger)) {
                break;
            }
            nextLarger = teXFont.getNextLarger(nextLarger, style);
            Metrics metrics2 = nextLarger.getMetrics();
            height = metrics2.getHeight();
            depth = metrics2.getDepth();
        }
        if (f >= minHeight) {
            return new CharBox(nextLarger);
        }
        if (teXFont.isExtensionChar(nextLarger)) {
            VerticalBox verticalBox = new VerticalBox();
            Extension extension = teXFont.getExtension(nextLarger, style);
            if (extension.hasTop()) {
                verticalBox.add(new CharBox(extension.getTop()));
            }
            boolean zHasMiddle = extension.hasMiddle();
            if (zHasMiddle) {
                verticalBox.add(new CharBox(extension.getMiddle()));
            }
            if (extension.hasBottom()) {
                verticalBox.add(new CharBox(extension.getBottom()));
            }
            CharBox charBox = new CharBox(extension.getRepeat());
            while (verticalBox.getHeight() + verticalBox.getDepth() <= minHeight) {
                if (extension.hasTop() && extension.hasBottom()) {
                    verticalBox.add(1, charBox);
                    if (zHasMiddle) {
                        verticalBox.add(verticalBox.getSize() - 1, charBox);
                    }
                } else if (extension.hasBottom()) {
                    verticalBox.add(0, charBox);
                } else {
                    verticalBox.add(charBox);
                }
            }
            return verticalBox;
        }
        return new CharBox(nextLarger);
    }
}
