package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public abstract class CharSymbol extends Atom {
    private boolean textSymbol = false;

    public abstract CharFont getCharFont(TeXFont tf);

    public void markAsTextSymbol() {
        this.textSymbol = true;
    }

    public void removeMark() {
        this.textSymbol = false;
    }

    public boolean isMarkedAsTextSymbol() {
        return this.textSymbol;
    }
}
