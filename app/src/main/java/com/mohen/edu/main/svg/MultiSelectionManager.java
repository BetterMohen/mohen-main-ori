package com.mohen.edu.main.svg;

import android.graphics.PointF;
import com.ebensz.widget.inkBrowser.gvt.GraphicsNode;
import com.ebensz.widget.inkEditor.canvas.InkCanvas;
import com.ebensz.widget.inkEditor.selection.Selection;
import com.ebensz.widget.inkEditor.selection.SelectionItem;
import com.ebensz.widget.inkEditor.selection.SelectionManager;
import com.ebensz.widget.inkEditor.undoRedo.UndoRedoAction;
import com.ebensz.widget.inkEditor.undoRedo.UndoRedoActionList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class MultiSelectionManager extends SelectionManager {
    private ManyShape manyShape;

    public MultiSelectionManager(Selection selection) {
        super(selection);
        this.manyShape = new ManyShape(selection.svgCanvas.mSvgEditor.getInkContext());
    }

    @Override // com.ebensz.widget.inkEditor.selection.SelectionManager
    public int getNextSelectionLevel(HashSet<GraphicsNode> hashSet) {
        int i = this.selection.mSelectionLevel;
        int levelCount = this.manyShape.getLevelCount();
        if (levelCount > 1) {
            return (i + 1) % levelCount;
        }
        return 0;
    }

    @Override // com.ebensz.widget.inkEditor.selection.SelectionManager
    public HashSet<SelectionItem> getSelectionItems(InkCanvas inkCanvas, HashSet<GraphicsNode> hashSet, int i) {
        return this.manyShape.getSelectionItems(inkCanvas, hashSet, i);
    }

    @Override // com.ebensz.widget.inkEditor.selection.SelectionManager
    public void doTranslateAction(HashSet<GraphicsNode> hashSet, PointF pointF, PointF pointF2) {
        this.manyShape.showTranslateAction(this.selection.svgCanvas, hashSet, pointF, pointF2);
    }

    @Override // com.ebensz.widget.inkEditor.selection.SelectionManager
    public boolean validateTranslateAction(HashSet<GraphicsNode> hashSet, PointF pointF, PointF pointF2) {
        UndoRedoAction undoRedoActionValidateTranslateAction = this.manyShape.validateTranslateAction(this.selection.svgCanvas, hashSet, pointF, pointF2);
        if (undoRedoActionValidateTranslateAction == null) {
            return false;
        }
        UndoRedoActionList undoRedoActionList = new UndoRedoActionList(undoRedoActionValidateTranslateAction.getName(), false);
        undoRedoActionList.add(undoRedoActionValidateTranslateAction);
        this.selection.svgCanvas.getUndoRedo().addActionList(undoRedoActionList, false);
        return true;
    }

    @Override // com.ebensz.widget.inkEditor.selection.SelectionManager
    public void doAction(HashSet<GraphicsNode> hashSet, PointF pointF, PointF pointF2, SelectionItem selectionItem) {
        this.manyShape.showAction(this.selection.svgCanvas, this.selection.mSelectionLevel, hashSet, selectionItem, pointF, pointF2);
    }

    @Override // com.ebensz.widget.inkEditor.selection.SelectionManager
    public boolean validateAction(HashSet<GraphicsNode> hashSet, PointF pointF, PointF pointF2, SelectionItem selectionItem) {
        UndoRedoAction undoRedoActionValidateAction = this.manyShape.validateAction(this.selection.svgCanvas, this.selection.mSelectionLevel, hashSet, selectionItem, pointF, pointF2);
        if (undoRedoActionValidateAction == null) {
            return false;
        }
        UndoRedoActionList undoRedoActionList = new UndoRedoActionList(undoRedoActionValidateAction.getName(), false);
        undoRedoActionList.add(undoRedoActionValidateAction);
        this.selection.svgCanvas.getUndoRedo().addActionList(undoRedoActionList, false);
        return true;
    }
}
