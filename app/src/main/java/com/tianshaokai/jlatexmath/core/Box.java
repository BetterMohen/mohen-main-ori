package com.tianshaokai.jlatexmath.core;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.core.internal.view.SupportMenu;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Box {
    public static boolean DEBUG = false;
    protected Integer background;
    protected LinkedList<Box> children;
    protected float depth;
    protected Box elderParent;
    protected Integer foreground;
    protected float height;
    protected Integer markForDEBUG;
    protected Box parent;
    private Integer prevColor;
    protected float shift;
    protected int type;
    protected float width;

    public abstract void draw(Canvas g2, float x, float y);

    public abstract int getLastFontId();

    public void add(Box b) {
        this.children.add(b);
        b.parent = this;
        b.elderParent = this.elderParent;
    }

    public void add(int pos, Box b) {
        this.children.add(pos, b);
        b.parent = this;
        b.elderParent = this.elderParent;
    }

    protected Box() {
        this(null, null);
    }

    protected Box(Integer fg, Integer bg) {
        this.foreground = -16777216;
        this.background = -1;
        this.width = 0.0f;
        this.height = 0.0f;
        this.depth = 0.0f;
        this.shift = 0.0f;
        this.type = -1;
        this.children = new LinkedList<>();
        this.markForDEBUG = Integer.valueOf(SupportMenu.CATEGORY_MASK);
        this.foreground = fg;
        this.background = bg;
    }

    public void setParent(Box parent) {
        this.parent = parent;
    }

    public Box getParent() {
        return this.parent;
    }

    public void setElderParent(Box elderParent) {
        this.elderParent = elderParent;
    }

    public Box getElderParent() {
        return this.elderParent;
    }

    public float getWidth() {
        return this.width;
    }

    public void negWidth() {
        this.width = -this.width;
    }

    public float getHeight() {
        return this.height;
    }

    public float getDepth() {
        return this.depth;
    }

    public float getShift() {
        return this.shift;
    }

    public void setWidth(float w) {
        this.width = w;
    }

    public void setDepth(float d) {
        this.depth = d;
    }

    public void setHeight(float h) {
        this.height = h;
    }

    public void setShift(float s) {
        this.shift = s;
    }

    protected void startDraw(Canvas g2, float x, float y) {
        this.prevColor = Integer.valueOf(AjLatexMath.getPaint().getColor());
        if (this.background != null) {
            AjLatexMath.getPaint().setColor(this.background.intValue());
        }
        if (this.foreground == null) {
            AjLatexMath.getPaint().setColor(this.prevColor.intValue());
        } else {
            AjLatexMath.getPaint().setColor(this.foreground.intValue());
        }
        drawDebug(g2, x, y);
    }

    protected void drawDebug(Canvas g2, float x, float y, boolean showDepth) {
        if (DEBUG) {
            Paint paint = AjLatexMath.getPaint();
            int color = paint.getColor();
            paint.setColor(this.markForDEBUG.intValue());
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
            if (this.markForDEBUG != null) {
                float f = this.height;
                g2.drawRect(x, y - f, this.width, f + this.depth, paint);
            }
            float f2 = this.width;
            if (f2 < 0.0f) {
                x += f2;
                this.width = -f2;
            }
            float f3 = this.height;
            float f4 = x;
            g2.drawRect(f4, y - f3, this.width, f3 + this.depth, paint);
            if (showDepth) {
                paint.setColor(SupportMenu.CATEGORY_MASK);
                float f5 = this.depth;
                if (f5 > 0.0f) {
                    g2.drawRect(x, y, this.width, f5, paint);
                } else if (f5 < 0.0f) {
                    g2.drawRect(x, y + f5, this.width, -f5, paint);
                }
            }
            paint.setColor(color);
        }
    }

    protected void drawDebug(Canvas g2, float x, float y) {
        if (DEBUG) {
            drawDebug(g2, x, y, true);
        }
    }

    protected void endDraw(Canvas g2) {
        AjLatexMath.getPaint().setColor(this.prevColor.intValue());
    }
}
