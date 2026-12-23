package com.tianshaokai.jlatexmath.core;

import android.graphics.Canvas;
import android.graphics.Color;

/* JADX INFO: loaded from: classes2.dex */
public class TeXIcon {
    private static final Integer defaultColor = Integer.valueOf(Color.rgb(0, 0, 0));
    public static float defaultSize = -1.0f;
    public static float magFactor = 0.0f;
    private Box box;

    /* JADX INFO: renamed from: fg */
    private Integer f729fg;
    private Insets insets;
    public boolean isColored;
    private final float size;

    protected TeXIcon(Box b, float size) {
        this(b, size, false);
    }

    protected TeXIcon(Box b, float size, boolean trueValues) {
        this.insets = new Insets(0, 0, 0, 0);
        this.f729fg = null;
        this.isColored = false;
        this.box = b;
        float f = defaultSize;
        size = f != -1.0f ? f : size;
        float f2 = magFactor;
        if (f2 != 0.0f) {
            this.size = Math.abs(f2) * size;
        } else {
            this.size = size;
        }
        if (trueValues) {
            return;
        }
        int i = (int) (size * 0.18f);
        this.insets.top += i;
        this.insets.bottom += i;
        this.insets.left += i;
        this.insets.right += i;
    }

    public void setForeground(Integer fg) {
        this.f729fg = fg;
    }

    public Insets getInsets() {
        return this.insets;
    }

    public void setInsets(Insets insets, boolean trueValues) {
        this.insets = insets;
        if (trueValues) {
            return;
        }
        insets.top += (int) (this.size * 0.18f);
        this.insets.bottom += (int) (this.size * 0.18f);
        this.insets.left += (int) (this.size * 0.18f);
        this.insets.right += (int) (this.size * 0.18f);
    }

    public void setInsets(Insets insets) {
        setInsets(insets, false);
    }

    public void setIconWidth(int width, int alignment) {
        float iconWidth = width - getIconWidth();
        if (iconWidth > 0.0f) {
            Box box = this.box;
            this.box = new HorizontalBox(box, box.getWidth() + iconWidth, alignment);
        }
    }

    public void setIconHeight(int height, int alignment) {
        float iconHeight = height - getIconHeight();
        if (iconHeight > 0.0f) {
            this.box = new VerticalBox(this.box, iconHeight, alignment);
        }
    }

    public int getIconHeight() {
        return ((int) (((double) (this.box.getHeight() * this.size)) + 0.99d + ((double) this.insets.top))) + ((int) (((double) (this.box.getDepth() * this.size)) + 0.99d + ((double) this.insets.bottom)));
    }

    public int getIconDepth() {
        return (int) (((double) (this.box.getDepth() * this.size)) + 0.99d + ((double) this.insets.bottom));
    }

    public int getIconWidth() {
        return (int) (((double) (this.box.getWidth() * this.size)) + 0.99d + ((double) this.insets.left) + ((double) this.insets.right));
    }

    public float getTrueIconHeight() {
        return (this.box.getHeight() + this.box.getDepth()) * this.size;
    }

    public float getTrueIconDepth() {
        return this.box.getDepth() * this.size;
    }

    public float getTrueIconWidth() {
        return this.box.getWidth() * this.size;
    }

    public float getBaseLine() {
        return (float) (((((double) (this.box.getHeight() * this.size)) + 0.99d) + ((double) this.insets.top)) / (((((double) ((this.box.getHeight() + this.box.getDepth()) * this.size)) + 0.99d) + ((double) this.insets.top)) + ((double) this.insets.bottom)));
    }

    public Box getBox() {
        return this.box;
    }

    public void paintIcon(Canvas g, int x, int y) {
        float f = this.size;
        g.scale(f, f);
        this.box.draw(g, (x + this.insets.left) / this.size, ((y + this.insets.top) / this.size) + this.box.getHeight());
    }
}
