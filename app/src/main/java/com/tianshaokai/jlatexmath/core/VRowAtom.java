package com.tianshaokai.jlatexmath.core;

import java.util.LinkedList;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public class VRowAtom extends Atom {
    protected LinkedList<Atom> elements = new LinkedList<>();
    private SpaceAtom raise = new SpaceAtom(1, 0.0f, 0.0f, 0.0f);
    protected boolean addInterline = false;

    public VRowAtom() {
    }

    public VRowAtom(Atom el) {
        if (el != null) {
            if (el instanceof VRowAtom) {
                this.elements.addAll(((VRowAtom) el).elements);
            } else {
                this.elements.add(el);
            }
        }
    }

    public void setAddInterline(boolean addInterline) {
        this.addInterline = addInterline;
    }

    public boolean getAddInterline() {
        return this.addInterline;
    }

    public void setRaise(int unit, float r) {
        this.raise = new SpaceAtom(unit, r, 0.0f, 0.0f);
    }

    public Atom getLastAtom() {
        return this.elements.removeLast();
    }

    public final void add(Atom el) {
        if (el != null) {
            this.elements.add(0, el);
        }
    }

    public final void append(Atom el) {
        if (el != null) {
            this.elements.add(el);
        }
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        VerticalBox verticalBox = new VerticalBox();
        StrutBox strutBox = new StrutBox(0.0f, env.getInterline(), 0.0f, 0.0f);
        ListIterator<Atom> listIterator = this.elements.listIterator();
        while (listIterator.hasNext()) {
            verticalBox.add(listIterator.next().createBox(env));
            if (this.addInterline && listIterator.hasNext()) {
                verticalBox.add(strutBox);
            }
        }
        verticalBox.setShift(-this.raise.createBox(env).getWidth());
        float depth = verticalBox.getSize() != 0 ? verticalBox.children.getLast().getDepth() : 0.0f;
        verticalBox.setHeight((verticalBox.getDepth() + verticalBox.getHeight()) - depth);
        verticalBox.setDepth(depth);
        return verticalBox;
    }
}
