package com.ebensz.widget.inkEditor.selection;

import android.graphics.PointF;
import com.ebensz.widget.inkBrowser.gvt.GraphicsNode;
import com.ebensz.widget.inkEditor.canvas.InkCanvas;
import com.ebensz.widget.inkEditor.shapes.AbstractShape;
import com.ebensz.widget.inkEditor.shapes.ShapeToolkit;
import com.ebensz.widget.inkEditor.undoRedo.UndoRedoAction;
import com.ebensz.widget.inkEditor.undoRedo.UndoRedoActionList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class SingleSelectionManager extends SelectionManager {
    public SingleSelectionManager(Selection selection) {
        super(selection);
    }

    @Override // com.ebensz.widget.inkEditor.selection.SelectionManager
    public int getNextSelectionLevel(HashSet<GraphicsNode> hashSet) {
        int levelCount;
        GraphicsNode next = hashSet.iterator().next();
        int i = this.selection.mSelectionLevel;
        AbstractShape shapeModule = ShapeToolkit.getShapeModule(this.mInkContext, next);
        if (shapeModule == null || (levelCount = shapeModule.getLevelCount()) <= 1) {
            return 0;
        }
        return (i + 1) % levelCount;
    }

    @Override // com.ebensz.widget.inkEditor.selection.SelectionManager
    public HashSet<SelectionItem> getSelectionItems(InkCanvas inkCanvas, HashSet<GraphicsNode> hashSet, int i) {
        AbstractShape shapeModule = ShapeToolkit.getShapeModule(this.mInkContext, hashSet.iterator().next());
        if (shapeModule != null) {
            return shapeModule.getSelectionItems(inkCanvas, hashSet, i);
        }
        return null;
    }

    @Override // com.ebensz.widget.inkEditor.selection.SelectionManager
    public void doTranslateAction(HashSet<GraphicsNode> hashSet, PointF pointF, PointF pointF2) {
        AbstractShape shapeModule = ShapeToolkit.getShapeModule(this.mInkContext, hashSet.iterator().next());
        if (shapeModule != null) {
            shapeModule.showTranslateAction(this.selection.svgCanvas, hashSet, pointF, pointF2);
        }
    }

    @Override // com.ebensz.widget.inkEditor.selection.SelectionManager
    public boolean validateTranslateAction(HashSet<GraphicsNode> hashSet, PointF pointF, PointF pointF2) {
        UndoRedoAction undoRedoActionValidateTranslateAction;
        AbstractShape shapeModule = ShapeToolkit.getShapeModule(this.mInkContext, hashSet.iterator().next());
        if (shapeModule == null || (undoRedoActionValidateTranslateAction = shapeModule.validateTranslateAction(this.selection.svgCanvas, hashSet, pointF, pointF2)) == null) {
            return false;
        }
        UndoRedoActionList undoRedoActionList = new UndoRedoActionList(undoRedoActionValidateTranslateAction.getName(), false);
        undoRedoActionList.add(undoRedoActionValidateTranslateAction);
        this.selection.svgCanvas.getUndoRedo().addActionList(undoRedoActionList, false);
        return true;
    }

    @Override // com.ebensz.widget.inkEditor.selection.SelectionManager
    public void doAction(HashSet<GraphicsNode> hashSet, PointF pointF, PointF pointF2, SelectionItem selectionItem) {
        AbstractShape shapeModule = ShapeToolkit.getShapeModule(this.mInkContext, hashSet.iterator().next());
        if (shapeModule != null) {
            shapeModule.showAction(this.selection.svgCanvas, this.selection.mSelectionLevel, hashSet, selectionItem, pointF, pointF2);
        }
    }

    @Override // com.ebensz.widget.inkEditor.selection.SelectionManager
    public boolean validateAction(HashSet<GraphicsNode> hashSet, PointF pointF, PointF pointF2, SelectionItem selectionItem) {
        UndoRedoAction undoRedoActionValidateAction;
        AbstractShape shapeModule = ShapeToolkit.getShapeModule(this.mInkContext, hashSet.iterator().next());
        if (shapeModule == null || (undoRedoActionValidateAction = shapeModule.validateAction(this.selection.svgCanvas, this.selection.mSelectionLevel, hashSet, selectionItem, pointF, pointF2)) == null) {
            return false;
        }
        UndoRedoActionList undoRedoActionList = new UndoRedoActionList(undoRedoActionValidateAction.getName(), false);
        undoRedoActionList.add(undoRedoActionValidateAction);
        this.selection.svgCanvas.getUndoRedo().addActionList(undoRedoActionList, false);
        return true;
    }
}
