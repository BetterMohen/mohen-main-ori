package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class Dummy {

    /* JADX INFO: renamed from: el */
    private Atom f684el;
    private boolean textSymbol = false;
    private int type = -1;

    public Dummy(Atom a2) {
        this.f684el = a2;
    }

    public void setType(int t) {
        this.type = t;
    }

    public int getType() {
        return this.type;
    }

    public int getLeftType() {
        int i = this.type;
        return i >= 0 ? i : this.f684el.getLeftType();
    }

    public int getRightType() {
        int i = this.type;
        return i >= 0 ? i : this.f684el.getRightType();
    }

    public boolean isCharSymbol() {
        return this.f684el instanceof CharSymbol;
    }

    public CharFont getCharFont(TeXFont tf) {
        return ((CharSymbol) this.f684el).getCharFont(tf);
    }

    public void changeAtom(FixedCharAtom a2) {
        this.textSymbol = false;
        this.type = -1;
        this.f684el = a2;
    }

    public Box createBox(TeXEnvironment rs) {
        if (this.textSymbol) {
            ((CharSymbol) this.f684el).markAsTextSymbol();
        }
        Box boxCreateBox = this.f684el.createBox(rs);
        if (this.textSymbol) {
            ((CharSymbol) this.f684el).removeMark();
        }
        return boxCreateBox;
    }

    public void markAsTextSymbol() {
        this.textSymbol = true;
    }

    public boolean isKern() {
        return this.f684el instanceof SpaceAtom;
    }

    public void setPreviousAtom(Dummy prev) {
        Cloneable cloneable = this.f684el;
        if (cloneable instanceof Row) {
            ((Row) cloneable).setPreviousAtom(prev);
        }
    }
}
