package com.tianshaokai.jlatexmath.core;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes2.dex */
public class Insets {
    public static final Insets NONE = new Insets(0, 0, 0, 0);
    public int bottom;
    public int left;
    public int right;
    public int top;

    public Insets(int left, int top, int right, int bottom) {
        this.left = left;
        this.top = top;
        this.right = right;
        this.bottom = bottom;
    }

    /* JADX INFO: renamed from: of */
    public static Insets m92of(int left, int top, int right, int bottom) {
        if (left == 0 && top == 0 && right == 0 && bottom == 0) {
            return NONE;
        }
        return new Insets(left, top, right, bottom);
    }

    /* JADX INFO: renamed from: of */
    public static Insets m93of(Rect r) {
        return r == null ? NONE : m92of(r.left, r.top, r.right, r.bottom);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Insets insets = (Insets) o;
        return this.bottom == insets.bottom && this.left == insets.left && this.right == insets.right && this.top == insets.top;
    }

    public int hashCode() {
        return (((((this.left * 31) + this.top) * 31) + this.right) * 31) + this.bottom;
    }

    public String toString() {
        return "Insets{left=" + this.left + ", top=" + this.top + ", right=" + this.right + ", bottom=" + this.bottom + '}';
    }
}
