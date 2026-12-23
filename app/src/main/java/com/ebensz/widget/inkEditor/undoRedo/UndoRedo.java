package com.ebensz.widget.inkEditor.undoRedo;

import com.ebensz.widget.inkEditor.canvas.InkCanvas;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public class UndoRedo {
    private static final int STACK_DEPTH = 30;
    private InkCanvas mSvgCanvas;
    private LinkedList<UndoRedoActionList> undoStack = new LinkedList<>();
    private LinkedList<UndoRedoActionList> redoStack = new LinkedList<>();

    public void redoLastAction() {
    }

    public void undoLastAction() {
    }

    public UndoRedo(InkCanvas inkCanvas) {
        this.mSvgCanvas = inkCanvas;
    }

    public void addActionList(final UndoRedoActionList undoRedoActionList, boolean z) {
        if (this.undoStack.size() >= 30) {
            this.undoStack.removeFirst();
        }
        this.undoStack.addLast(undoRedoActionList);
        this.redoStack.clear();
        HashSet hashSet = new HashSet();
        Iterator it = undoRedoActionList.iterator();
        while (it.hasNext()) {
            UndoRedoAction undoRedoAction = (UndoRedoAction) it.next();
            if (undoRedoAction.getElements() != null) {
                hashSet.addAll(undoRedoAction.getElements());
            }
        }
        this.mSvgCanvas.enqueue(new Runnable() { // from class: com.ebensz.widget.inkEditor.undoRedo.UndoRedo.1
            @Override // java.lang.Runnable
            public void run() {
                Iterator it2 = undoRedoActionList.iterator();
                while (it2.hasNext()) {
                    ((UndoRedoAction) it2.next()).execute();
                }
            }
        }, hashSet, undoRedoActionList.isInvokeInUIThread());
        if (z) {
            this.mSvgCanvas.getSelection().refreshSelection(true);
        }
        this.mSvgCanvas.setModified(true);
        this.mSvgCanvas.mSvgEditor.getCanvasManager().canvasContentChanged();
    }

    public void reset() {
        this.undoStack.clear();
        this.redoStack.clear();
    }

    public void dispose() {
        reset();
        this.mSvgCanvas = null;
    }

    public String getUndoActionListLabel() {
        if (this.undoStack.size() > 0) {
            return this.undoStack.getLast().getName();
        }
        return null;
    }

    public String getRedoActionListLabel() {
        if (this.redoStack.size() > 0) {
            return this.redoStack.getLast().getName();
        }
        return null;
    }
}
