package com.tianshaokai.jlatexmath.core;

import android.graphics.Canvas;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
class VerticalBox extends Box {
    private float leftMostPos;
    private float rightMostPos;

    public VerticalBox() {
        this.leftMostPos = Float.MAX_VALUE;
        this.rightMostPos = Float.MIN_VALUE;
    }

    public VerticalBox(Box b, float rest, int alignment) {
        this();
        add(b);
        if (alignment == 2) {
            float f = rest / 2.0f;
            StrutBox strutBox = new StrutBox(0.0f, f, 0.0f, 0.0f);
            super.add(0, strutBox);
            this.height += f;
            this.depth += f;
            super.add(strutBox);
            return;
        }
        if (alignment == 3) {
            this.depth += rest;
            super.add(new StrutBox(0.0f, rest, 0.0f, 0.0f));
        } else if (alignment == 4) {
            this.height += rest;
            super.add(0, new StrutBox(0.0f, rest, 0.0f, 0.0f));
        }
    }

    @Override // com.tianshaokai.jlatexmath.core.Box
    public final void add(Box b) {
        super.add(b);
        if (this.children.size() == 1) {
            this.height = b.height;
            this.depth = b.depth;
        } else {
            this.depth += b.height + b.depth;
        }
        recalculateWidth(b);
    }

    public final void add(Box b, float interline) {
        if (this.children.size() >= 1) {
            add(new StrutBox(0.0f, interline, 0.0f, 0.0f));
        }
        add(b);
    }

    private void recalculateWidth(Box b) {
        this.leftMostPos = Math.min(this.leftMostPos, b.shift);
        float fMax = Math.max(this.rightMostPos, b.shift + (b.width > 0.0f ? b.width : 0.0f));
        this.rightMostPos = fMax;
        this.width = fMax - this.leftMostPos;
    }

    @Override // com.tianshaokai.jlatexmath.core.Box
    public void add(int pos, Box b) {
        super.add(pos, b);
        if (pos == 0) {
            this.depth += b.depth + this.height;
            this.height = b.height;
        } else {
            this.depth += b.height + b.depth;
        }
        recalculateWidth(b);
    }

    @Override // com.tianshaokai.jlatexmath.core.Box
    public void draw(Canvas g2, float x, float y) {
        float depth = y - this.height;
        for (Box box : this.children) {
            float height = depth + box.getHeight();
            box.draw(g2, (box.getShift() + x) - this.leftMostPos, height);
            depth = height + box.getDepth();
        }
    }

    public int getSize() {
        return this.children.size();
    }

    @Override // com.tianshaokai.jlatexmath.core.Box
    public int getLastFontId() {
        ListIterator<Box> listIterator = this.children.listIterator(this.children.size());
        int lastFontId = -1;
        while (lastFontId == -1 && listIterator.hasPrevious()) {
            lastFontId = listIterator.previous().getLastFontId();
        }
        return lastFontId;
    }
}
