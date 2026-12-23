package com.tianshaokai.jlatexmath.core;

import android.graphics.Canvas;
import android.graphics.Point;
import com.itextpdf.text.html.HtmlTags;

/* JADX INFO: loaded from: classes2.dex */
public class RotateBox extends Box {
    public static final int BBC = 8;
    public static final int BBL = 6;
    public static final int BBR = 7;

    /* JADX INFO: renamed from: BC */
    public static final int f711BC = 1;

    /* JADX INFO: renamed from: BL */
    public static final int f712BL = 0;

    /* JADX INFO: renamed from: BR */
    public static final int f713BR = 2;

    /* JADX INFO: renamed from: CC */
    public static final int f714CC = 10;

    /* JADX INFO: renamed from: CL */
    public static final int f715CL = 9;

    /* JADX INFO: renamed from: CR */
    public static final int f716CR = 11;

    /* JADX INFO: renamed from: TC */
    public static final int f717TC = 4;

    /* JADX INFO: renamed from: TL */
    public static final int f718TL = 3;

    /* JADX INFO: renamed from: TR */
    public static final int f719TR = 5;
    protected double angle;
    private Box box;
    private int option;
    private float shiftX;
    private float shiftY;
    private float xmax;
    private float xmin;
    private float ymax;
    private float ymin;

    public RotateBox(Box b, double angle, float x, float y) {
        this.box = b;
        this.angle = (angle * 3.141592653589793d) / 180.0d;
        this.height = b.height;
        this.depth = b.depth;
        this.width = b.width;
        double dSin = Math.sin(this.angle);
        double dCos = Math.cos(this.angle);
        double d = x;
        double d2 = 1.0d - dCos;
        double d3 = y;
        this.shiftX = (float) ((d * d2) + (d3 * dSin));
        this.shiftY = (float) ((d3 * d2) - (d * dSin));
        this.xmax = ((float) Math.max(((double) (-this.height)) * dSin, Math.max(((double) this.depth) * dSin, Math.max((((double) this.width) * dCos) + (((double) this.depth) * dSin), (((double) this.width) * dCos) - (((double) this.height) * dSin))))) + this.shiftX;
        this.xmin = ((float) Math.min(((double) (-this.height)) * dSin, Math.min(((double) this.depth) * dSin, Math.min((((double) this.width) * dCos) + (((double) this.depth) * dSin), (((double) this.width) * dCos) - (((double) this.height) * dSin))))) + this.shiftX;
        this.ymax = (float) Math.max(((double) this.height) * dCos, Math.max(((double) (-this.depth)) * dCos, Math.max((((double) this.width) * dSin) - (((double) this.depth) * dCos), (((double) this.width) * dSin) + (((double) this.height) * dCos))));
        this.ymin = (float) Math.min(((double) this.height) * dCos, Math.min(((double) (-this.depth)) * dCos, Math.min((((double) this.width) * dSin) - (((double) this.depth) * dCos), (((double) this.width) * dSin) + (((double) this.height) * dCos))));
        this.width = this.xmax - this.xmin;
        this.height = this.ymax + this.shiftY;
        this.depth = (-this.ymin) - this.shiftY;
    }

    public RotateBox(Box b, double angle, Point origin) {
        this(b, angle, origin.x, origin.y);
    }

    public RotateBox(Box b, double angle, int option) {
        this(b, angle, calculateShift(b, option));
    }

    public static int getOrigin(String option) {
        if (option == null || option.length() == 0) {
            return 6;
        }
        if (option.length() == 1) {
            option = option + "c";
        }
        if (option.equals("bl") || option.equals("lb")) {
            return 0;
        }
        if (option.equals("bc") || option.equals("cb")) {
            return 1;
        }
        if (option.equals("br") || option.equals("rb")) {
            return 2;
        }
        if (option.equals("cl") || option.equals("lc")) {
            return 9;
        }
        if (option.equals("cc")) {
            return 10;
        }
        if (option.equals("cr") || option.equals("cr")) {
            return 11;
        }
        if (option.equals("tl") || option.equals("lt")) {
            return 3;
        }
        if (option.equals("tc") || option.equals("ct")) {
            return 4;
        }
        if (option.equals(HtmlTags.f233TR) || option.equals("rt")) {
            return 5;
        }
        if (option.equals("Bl") || option.equals("lB")) {
            return 6;
        }
        if (option.equals("Bc") || option.equals("cB")) {
            return 8;
        }
        return (option.equals("Br") || option.equals("rB")) ? 7 : 6;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static Point calculateShift(Box b, int option) {
        Point point = new Point(0, (int) (-b.depth));
        switch (option) {
            case 0:
                point.x = 0;
                point.y = (int) (-b.depth);
                return point;
            case 1:
                point.x = ((int) b.width) / 2;
                point.y = (int) (-b.depth);
                return point;
            case 2:
                point.x = (int) b.width;
                point.y = (int) (-b.depth);
                return point;
            case 3:
                point.x = 0;
                point.y = (int) b.height;
                return point;
            case 4:
                point.x = ((int) b.width) / 2;
                point.y = (int) b.height;
                return point;
            case 5:
                point.x = (int) b.width;
                point.y = (int) b.height;
                return point;
            case 6:
                point.x = 0;
                point.y = 0;
                return point;
            case 7:
                point.x = (int) b.width;
                point.y = 0;
                return point;
            case 8:
                point.x = ((int) b.width) / 2;
                point.y = 0;
                return point;
            case 9:
                point.x = 0;
                point.y = ((int) (b.height - b.depth)) / 2;
                return point;
            case 10:
                point.x = ((int) b.width) / 2;
                point.y = ((int) (b.height - b.depth)) / 2;
                return point;
            case 11:
                point.x = (int) b.width;
                point.y = ((int) (b.height - b.depth)) / 2;
                return point;
            default:
                return point;
        }
    }

    @Override // com.tianshaokai.jlatexmath.core.Box
    public void draw(Canvas g2, float x, float y) {
        drawDebug(g2, x, y);
        this.box.drawDebug(g2, x, y, true);
        float f = y - this.shiftY;
        float f2 = x + (this.shiftX - this.xmin);
        g2.rotate((float) Math.toDegrees((float) (-this.angle)), f2, f);
        this.box.draw(g2, f2, f);
        this.box.drawDebug(g2, f2, f, true);
        g2.rotate((float) Math.toDegrees(this.angle), f2, f);
    }

    @Override // com.tianshaokai.jlatexmath.core.Box
    public int getLastFontId() {
        return this.box.getLastFontId();
    }
}
