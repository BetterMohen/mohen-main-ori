package com.tianshaokai.jlatexmath.core;

import android.graphics.Canvas;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public class HorizontalBox extends Box {
    protected List<Integer> breakPositions;
    private float curPos;

    public HorizontalBox(Box b, float w, int alignment) {
        this.curPos = 0.0f;
        if (w != Float.POSITIVE_INFINITY) {
            float width = w - b.getWidth();
            if (width <= 0.0f) {
                add(b);
                return;
            }
            if (alignment == 2 || alignment == 5) {
                StrutBox strutBox = new StrutBox(width / 2.0f, 0.0f, 0.0f, 0.0f);
                add(strutBox);
                add(b);
                add(strutBox);
                return;
            }
            if (alignment == 0) {
                add(b);
                add(new StrutBox(width, 0.0f, 0.0f, 0.0f));
                return;
            } else if (alignment == 1) {
                add(new StrutBox(width, 0.0f, 0.0f, 0.0f));
                add(b);
                return;
            } else {
                add(b);
                return;
            }
        }
        add(b);
    }

    public HorizontalBox(Box b) {
        this.curPos = 0.0f;
        add(b);
    }

    public HorizontalBox() {
        this.curPos = 0.0f;
    }

    public HorizontalBox(Integer fg, Integer bg) {
        super(fg, bg);
        this.curPos = 0.0f;
    }

    public HorizontalBox cloneBox() {
        HorizontalBox horizontalBox = new HorizontalBox(this.foreground, this.background);
        horizontalBox.shift = this.shift;
        return horizontalBox;
    }

    @Override // com.tianshaokai.jlatexmath.core.Box
    public void draw(Canvas g2, float x, float y) {
        startDraw(g2, x, y);
        for (Box box : this.children) {
            box.draw(g2, x, box.shift + y);
            x += box.getWidth();
        }
        endDraw(g2);
    }

    @Override // com.tianshaokai.jlatexmath.core.Box
    public final void add(Box b) {
        recalculate(b);
        super.add(b);
    }

    @Override // com.tianshaokai.jlatexmath.core.Box
    public final void add(int pos, Box b) {
        recalculate(b);
        super.add(pos, b);
    }

    private void recalculate(Box b) {
        this.width += b.getWidth();
        this.height = Math.max(this.children.size() == 0 ? Float.NEGATIVE_INFINITY : this.height, b.height - b.shift);
        this.depth = Math.max(this.children.size() != 0 ? this.depth : Float.NEGATIVE_INFINITY, b.depth + b.shift);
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

    public void addBreakPosition(int pos) {
        if (this.breakPositions == null) {
            this.breakPositions = new ArrayList();
        }
        this.breakPositions.add(Integer.valueOf(pos));
    }

    protected HorizontalBox[] split(int position) {
        return split(position, 1);
    }

    protected HorizontalBox[] splitRemove(int position) {
        return split(position, 2);
    }

    private HorizontalBox[] split(int position, int shift) {
        HorizontalBox horizontalBoxCloneBox = cloneBox();
        HorizontalBox horizontalBoxCloneBox2 = cloneBox();
        for (int i = 0; i <= position; i++) {
            horizontalBoxCloneBox.add(this.children.get(i));
        }
        for (int i2 = shift + position; i2 < this.children.size(); i2++) {
            horizontalBoxCloneBox2.add(this.children.get(i2));
        }
        if (this.breakPositions != null) {
            for (int i3 = 0; i3 < this.breakPositions.size(); i3++) {
                if (this.breakPositions.get(i3).intValue() > position + 1) {
                    horizontalBoxCloneBox2.addBreakPosition((this.breakPositions.get(i3).intValue() - position) - 1);
                }
            }
        }
        return new HorizontalBox[]{horizontalBoxCloneBox, horizontalBoxCloneBox2};
    }
}
