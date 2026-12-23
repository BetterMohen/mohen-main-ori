package com.tianshaokai.jlatexmath.core;

import android.graphics.Canvas;

/* JADX INFO: loaded from: classes2.dex */
public class OverBar extends VerticalBox {
    @Override // com.tianshaokai.jlatexmath.core.VerticalBox, com.tianshaokai.jlatexmath.core.Box
    public /* bridge */ /* synthetic */ void add(int pos, Box b) {
        super.add(pos, b);
    }

    @Override // com.tianshaokai.jlatexmath.core.VerticalBox, com.tianshaokai.jlatexmath.core.Box
    public /* bridge */ /* synthetic */ void draw(Canvas g2, float x, float y) {
        super.draw(g2, x, y);
    }

    @Override // com.tianshaokai.jlatexmath.core.VerticalBox, com.tianshaokai.jlatexmath.core.Box
    public /* bridge */ /* synthetic */ int getLastFontId() {
        return super.getLastFontId();
    }

    @Override // com.tianshaokai.jlatexmath.core.VerticalBox
    public /* bridge */ /* synthetic */ int getSize() {
        return super.getSize();
    }

    public OverBar(Box b, float kern, float thickness) {
        add(new StrutBox(0.0f, thickness, 0.0f, 0.0f));
        add(new HorizontalRule(thickness, b.getWidth(), 0.0f));
        add(new StrutBox(0.0f, kern, 0.0f, 0.0f));
        add(b);
    }
}
