package com.tianshaokai.jlatexmath.core;

import android.graphics.Canvas;

/* JADX INFO: loaded from: classes2.dex */
public class OverUnderBox extends Box {
    private final Box base;
    private final Box del;
    private final float kern;
    private final boolean over;
    private final Box script;

    public OverUnderBox(Box b, Box d, Box script, float kern, boolean over) {
        this.base = b;
        this.del = d;
        this.script = script;
        this.kern = kern;
        this.over = over;
        this.width = b.getWidth();
        float f = 0.0f;
        this.height = b.height + (over ? d.getWidth() : 0.0f) + ((!over || script == null) ? 0.0f : script.height + script.depth + kern);
        float width = b.depth + (over ? 0.0f : d.getWidth());
        if (!over && script != null) {
            f = script.height + script.depth + kern;
        }
        this.depth = width + f;
    }

    @Override // com.tianshaokai.jlatexmath.core.Box
    public void draw(Canvas g2, float x, float y) {
        g2.save();
        drawDebug(g2, x, y);
        this.base.draw(g2, x, y);
        float width = (y - this.base.height) - this.del.getWidth();
        Box box = this.del;
        box.setDepth(box.getHeight() + this.del.getDepth());
        this.del.setHeight(0.0f);
        if (this.over) {
            g2.translate((float) (((double) x) + (((double) (this.del.height + this.del.depth)) * 0.75d)), width);
            g2.rotate((float) Math.toDegrees(1.5707963267948966d));
            this.del.draw(g2, 0.0f, 0.0f);
            g2.restore();
            Box box2 = this.script;
            if (box2 != null) {
                box2.draw(g2, x, (width - this.kern) - box2.depth);
            }
        }
        float f = y + this.base.depth;
        if (this.over) {
            return;
        }
        g2.translate((float) (((double) x) + (((double) (this.del.getHeight() + this.del.depth)) * 0.75d)), f);
        g2.rotate((float) Math.toDegrees(1.5707963705062866d));
        this.del.draw(g2, 0.0f, 0.0f);
        g2.restore();
        float width2 = f + this.del.getWidth();
        Box box3 = this.script;
        if (box3 != null) {
            box3.draw(g2, x, width2 + this.kern + box3.height);
        }
    }

    @Override // com.tianshaokai.jlatexmath.core.Box
    public int getLastFontId() {
        return this.base.getLastFontId();
    }
}
