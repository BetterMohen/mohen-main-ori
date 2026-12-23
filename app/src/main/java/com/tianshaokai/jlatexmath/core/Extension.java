package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class Extension {
    private final Char bottom;
    private final Char middle;
    private final Char repeat;
    private final Char top;

    public Extension(Char t, Char m, Char r, Char b) {
        this.top = t;
        this.middle = m;
        this.repeat = r;
        this.bottom = b;
    }

    public boolean hasTop() {
        return this.top != null;
    }

    public boolean hasMiddle() {
        return this.middle != null;
    }

    public boolean hasBottom() {
        return this.bottom != null;
    }

    public Char getTop() {
        return this.top;
    }

    public Char getMiddle() {
        return this.middle;
    }

    public Char getRepeat() {
        return this.repeat;
    }

    public Char getBottom() {
        return this.bottom;
    }
}
