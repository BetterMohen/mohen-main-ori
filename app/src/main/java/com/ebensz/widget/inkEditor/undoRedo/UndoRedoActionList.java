package com.ebensz.widget.inkEditor.undoRedo;

import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public class UndoRedoActionList extends LinkedList<UndoRedoAction> {
    private boolean invokeInUIThread;
    private String name;

    public UndoRedoActionList(String str, boolean z) {
        this.name = str;
        this.invokeInUIThread = z;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public boolean isInvokeInUIThread() {
        return this.invokeInUIThread;
    }

    @Override // java.util.AbstractCollection
    public synchronized String toString() {
        String str;
        str = String.valueOf(getName()) + "=[";
        Iterator it = iterator();
        while (it.hasNext()) {
            str = String.valueOf(str) + ((UndoRedoAction) it.next()).toString() + ", ";
        }
        return String.valueOf(str) + LatexConstant.Bracket_Right;
    }
}
