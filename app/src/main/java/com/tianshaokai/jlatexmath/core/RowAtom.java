package com.tianshaokai.jlatexmath.core;

import com.tianshaokai.jlatexmath.dynamic.DynamicAtom;
import java.util.BitSet;
import java.util.LinkedList;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public class RowAtom extends Atom implements Row {
    private static BitSet binSet;
    private static BitSet ligKernSet;
    protected LinkedList<Atom> elements;
    public boolean lookAtLastAtom;
    private Dummy previousAtom;

    static {
        BitSet bitSet = new BitSet(16);
        binSet = bitSet;
        bitSet.set(2);
        binSet.set(1);
        binSet.set(3);
        binSet.set(4);
        binSet.set(6);
        BitSet bitSet2 = new BitSet(16);
        ligKernSet = bitSet2;
        bitSet2.set(0);
        ligKernSet.set(1);
        ligKernSet.set(2);
        ligKernSet.set(3);
        ligKernSet.set(4);
        ligKernSet.set(5);
        ligKernSet.set(6);
    }

    protected RowAtom() {
        this.elements = new LinkedList<>();
        this.lookAtLastAtom = false;
        this.previousAtom = null;
    }

    public RowAtom(Atom el) {
        LinkedList<Atom> linkedList = new LinkedList<>();
        this.elements = linkedList;
        this.lookAtLastAtom = false;
        this.previousAtom = null;
        if (el != null) {
            if (el instanceof RowAtom) {
                linkedList.addAll(((RowAtom) el).elements);
            } else {
                linkedList.add(el);
            }
        }
    }

    public Atom getLastAtom() {
        if (this.elements.size() != 0) {
            return this.elements.removeLast();
        }
        return new SpaceAtom(3, 0.0f, 0.0f, 0.0f);
    }

    public final void add(Atom el) {
        if (el != null) {
            this.elements.add(el);
        }
    }

    private void changeToOrd(Dummy cur, Dummy prev, Atom next) {
        if (cur.getLeftType() == 2 && (prev == null || binSet.get(prev.getRightType()) || next == null)) {
            cur.setType(0);
            return;
        }
        if (next == null || cur.getRightType() != 2) {
            return;
        }
        int leftType = next.getLeftType();
        if (leftType == 3 || leftType == 5 || leftType == 6) {
            cur.setType(0);
        }
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        float kern;
        Dummy dummy;
        TeXFont teXFont = env.getTeXFont();
        HorizontalBox horizontalBox = new HorizontalBox(env.getColor(), env.getBackground());
        env.reset();
        ListIterator<Atom> listIterator = this.elements.listIterator();
        int i = 0;
        while (true) {
            Atom next = null;
            if (listIterator.hasNext()) {
                Atom next2 = listIterator.next();
                i++;
                boolean z = false;
                while (next2 instanceof BreakMarkAtom) {
                    if (!z) {
                        z = true;
                    }
                    if (!listIterator.hasNext()) {
                        break;
                    }
                    next2 = listIterator.next();
                    i++;
                }
                if (next2 instanceof DynamicAtom) {
                    DynamicAtom dynamicAtom = (DynamicAtom) next2;
                    if (dynamicAtom.getInsertMode()) {
                        next2 = dynamicAtom.getAtom();
                        if (next2 instanceof RowAtom) {
                            int i2 = i - 1;
                            this.elements.remove(i2);
                            this.elements.addAll(i2, ((RowAtom) next2).elements);
                            listIterator = this.elements.listIterator(i2);
                            next2 = listIterator.next();
                        }
                    }
                }
                Dummy dummy2 = new Dummy(next2);
                if (listIterator.hasNext()) {
                    next = listIterator.next();
                    listIterator.previous();
                }
                changeToOrd(dummy2, this.previousAtom, next);
                while (true) {
                    if (listIterator.hasNext() && dummy2.getRightType() == 0 && dummy2.isCharSymbol()) {
                        Atom next3 = listIterator.next();
                        i++;
                        if ((next3 instanceof CharSymbol) && ligKernSet.get(next3.getLeftType())) {
                            dummy2.markAsTextSymbol();
                            CharFont charFont = dummy2.getCharFont(teXFont);
                            CharFont charFont2 = ((CharSymbol) next3).getCharFont(teXFont);
                            CharFont ligature = teXFont.getLigature(charFont, charFont2);
                            if (ligature == null) {
                                kern = teXFont.getKern(charFont, charFont2, env.getStyle());
                                listIterator.previous();
                                i--;
                                break;
                            }
                            dummy2.changeAtom(new FixedCharAtom(ligature));
                        } else {
                            listIterator.previous();
                            i--;
                        }
                    }
                    kern = 0.0f;
                    break;
                }
                if (listIterator.previousIndex() != 0 && (dummy = this.previousAtom) != null && !dummy.isKern() && !dummy2.isKern()) {
                    horizontalBox.add(Glue.get(this.previousAtom.getRightType(), dummy2.getLeftType(), env));
                }
                dummy2.setPreviousAtom(this.previousAtom);
                Box boxCreateBox = dummy2.createBox(env);
                if (z || ((next2 instanceof CharAtom) && Character.isDigit(((CharAtom) next2).getCharacter()))) {
                    horizontalBox.addBreakPosition(horizontalBox.children.size());
                }
                horizontalBox.add(boxCreateBox);
                env.setLastFontId(boxCreateBox.getLastFontId());
                if (Math.abs(kern) > 1.0E-7f) {
                    horizontalBox.add(new StrutBox(kern, 0.0f, 0.0f, 0.0f));
                }
                if (!dummy2.isKern()) {
                    this.previousAtom = dummy2;
                }
            } else {
                this.previousAtom = null;
                return horizontalBox;
            }
        }
    }

    @Override // com.tianshaokai.jlatexmath.core.Row
    public void setPreviousAtom(Dummy prev) {
        this.previousAtom = prev;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public int getLeftType() {
        if (this.elements.size() == 0) {
            return 0;
        }
        return this.elements.get(0).getLeftType();
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public int getRightType() {
        if (this.elements.size() == 0) {
            return 0;
        }
        LinkedList<Atom> linkedList = this.elements;
        return linkedList.get(linkedList.size() - 1).getRightType();
    }
}
