package org.mozilla.geckoview;

/* JADX INFO: loaded from: classes3.dex */
public class ScreenLength {
    public static final int DOCUMENT_HEIGHT = 4;
    public static final int DOCUMENT_WIDTH = 3;
    public static final int PIXEL = 0;
    public static final int VISUAL_VIEWPORT_HEIGHT = 2;
    public static final int VISUAL_VIEWPORT_WIDTH = 1;
    private final int mType;
    private final double mValue;

    public static ScreenLength zero() {
        return new ScreenLength(0.0d, 0);
    }

    public static ScreenLength top() {
        return zero();
    }

    public static ScreenLength bottom() {
        return new ScreenLength(1.0d, 4);
    }

    public static ScreenLength fromPixels(double d) {
        return new ScreenLength(d, 0);
    }

    public static ScreenLength fromVisualViewportWidth(double d) {
        return new ScreenLength(d, 1);
    }

    public static ScreenLength fromVisualViewportHeight(double d) {
        return new ScreenLength(d, 2);
    }

    ScreenLength(double d, int i) {
        this.mValue = d;
        this.mType = i;
    }

    public double getValue() {
        return this.mValue;
    }

    public int getType() {
        return this.mType;
    }
}
