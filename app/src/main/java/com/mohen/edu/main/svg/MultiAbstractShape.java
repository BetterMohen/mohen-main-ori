package com.mohen.edu.main.svg;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import com.ebensz.util.Helper;
import com.ebensz.widget.inkBrowser.gvt.GraphicsNode;
import com.ebensz.widget.inkEditor.InkContext;
import com.ebensz.widget.inkEditor.canvas.InkCanvas;
import com.ebensz.widget.inkEditor.canvas.ShapeCanvasPainter;
import com.ebensz.widget.inkEditor.selection.SelectionItem;
import com.ebensz.widget.inkEditor.shapes.AbstractShape;
import com.ebensz.widget.inkEditor.shapes.ShapeToolkit;
import com.ebensz.widget.inkEditor.undoRedo.UndoRedoAction;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class MultiAbstractShape extends AbstractShape {
    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public Path getOutline(GraphicsNode graphicsNode) {
        return null;
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    protected boolean isOriginalShapeVisible(SelectionItem selectionItem) {
        return true;
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public boolean notifyDrawingAction(InkCanvas inkCanvas, MotionEvent motionEvent, int i) {
        return false;
    }

    public MultiAbstractShape(InkContext inkContext) {
        super(inkContext);
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public HashSet<SelectionItem> getSelectionItems(InkCanvas inkCanvas, HashSet<GraphicsNode> hashSet, int i) {
        RectF bounds = getBounds(hashSet);
        inkCanvas.mViewMatrix.mapRect(bounds);
        return MultiSelectionItem.getSelectionItems(inkCanvas, hashSet, bounds);
    }

    public RectF getBounds(HashSet<GraphicsNode> hashSet) {
        RectF rectF = new RectF();
        Iterator<GraphicsNode> it = hashSet.iterator();
        while (it.hasNext()) {
            RectF nodeGeometryBounds = ShapeToolkit.getNodeGeometryBounds(it.next());
            if (nodeGeometryBounds != null) {
                rectF.union(nodeGeometryBounds);
            }
        }
        return rectF;
    }

    public Path getOutline(HashSet<GraphicsNode> hashSet) {
        if (this.mOutlinePath == null) {
            this.mOutlinePath = new Path();
        } else {
            this.mOutlinePath.rewind();
        }
        Iterator<GraphicsNode> it = hashSet.iterator();
        while (it.hasNext()) {
            this.mOutlinePath.addPath(ShapeToolkit.getNodeOutline(it.next()));
        }
        return this.mOutlinePath;
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    protected void initActionsPainter(HashSet<GraphicsNode> hashSet) {
        if (this.mActionsPainter == null) {
            this.mActionsPainter = new ShapeCanvasPainter();
            this.mActionsPainter.setColor(-16776961);
        }
        Path outline = getOutline(hashSet);
        this.mOutlineBounds.set(getBounds(hashSet));
        this.mActionsPainter.setShape(outline, this.mOutlineBounds);
        this.mActionsPainter.setPosition(this.mOutlineBounds.left, this.mOutlineBounds.top);
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public void showAction(InkCanvas inkCanvas, int i, HashSet<GraphicsNode> hashSet, SelectionItem selectionItem, PointF pointF, PointF pointF2) {
        if (!this.mInActionMovie) {
            initActionsPainter(hashSet);
            this.mActionsPainter.setViewTransform(inkCanvas.mViewMatrix);
            inkCanvas.addLayerPaintListener(2, this.mActionsPainter);
            this.mInActionMovie = true;
        }
        RectF bounds = getBounds(hashSet);
        Matrix matrix = null;
        int i2 = selectionItem.mPosition;
        if (i2 == 4) {
            matrix = new Matrix();
            matrix.setTranslate(pointF2.x - pointF.x, pointF2.y - pointF.y);
        } else if (i2 == 5) {
            this.mActionsPainter.setTransform(getResizeTransform(inkCanvas.getSelection().getLastMutiSeletedRectF(), inkCanvas.getSelection().getLastMutiSelectedMatrix(), pointF, pointF2, true));
            return;
        } else if (i2 == 6) {
            matrix = getRotationTransform(inkCanvas, bounds, pointF, pointF2);
        }
        this.mActionsPainter.setTransform(matrix);
        if (selectionItem == null || selectionItem.mPosition != 6) {
            return;
        }
        RectF lastMutiSeletedRectF = inkCanvas.getSelection().getLastMutiSeletedRectF();
        Matrix lastMutiSelectedMatrix = inkCanvas.getSelection().getLastMutiSelectedMatrix();
        PointF pointF3 = new PointF(0.0f, lastMutiSeletedRectF.height());
        Helper.transform(lastMutiSelectedMatrix, pointF3, pointF3);
        Helper.transform(matrix, pointF3, pointF3);
        selectionItem.setPoint(pointF3.x, pointF3.y);
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public UndoRedoAction validateAction(InkCanvas inkCanvas, int i, HashSet<GraphicsNode> hashSet, SelectionItem selectionItem, PointF pointF, PointF pointF2) {
        if (this.mInActionMovie) {
            this.mInActionMovie = false;
            inkCanvas.removePaintListener(this.mActionsPainter);
            this.mActionsPainter.setShape(null);
        }
        RectF bounds = getBounds(hashSet);
        int i2 = selectionItem.mPosition;
        if (i2 == 4) {
            Matrix matrix = new Matrix();
            matrix.setTranslate(pointF2.x - pointF.x, pointF2.y - pointF.y);
            UndoRedoAction undoRedoActionTransform = transform(inkCanvas, hashSet, matrix, this.mTranslateUndoRedoLabel);
            MultiSelectionItem.recordTransleate(pointF2.x - pointF.x, pointF2.y - pointF.y);
            return undoRedoActionTransform;
        }
        if (i2 == 5) {
            Matrix resizeTransform = getResizeTransform(inkCanvas.getSelection().getLastMutiSeletedRectF(), inkCanvas.getSelection().getLastMutiSelectedMatrix(), pointF, pointF2, true);
            UndoRedoAction undoRedoActionTransform2 = transform(inkCanvas, hashSet, resizeTransform, this.mResizeUndoRedoLabel);
            MultiSelectionItem.recordResize(resizeTransform);
            return undoRedoActionTransform2;
        }
        if (i2 != 6) {
            return null;
        }
        Matrix rotationTransform = getRotationTransform(inkCanvas, bounds, pointF, pointF2);
        UndoRedoAction undoRedoActionTransform3 = transform(inkCanvas, hashSet, rotationTransform, this.mRotateUndoRedoLabel);
        MultiSelectionItem.recordRoate(rotationTransform);
        return undoRedoActionTransform3;
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public UndoRedoAction transform(InkCanvas inkCanvas, HashSet<GraphicsNode> hashSet, Matrix matrix, String str) {
        UndoRedoAction undoRedoActionApplyTransform;
        HashSet<UndoRedoAction> hashSet2 = new HashSet<>();
        for (GraphicsNode graphicsNode : hashSet) {
            AbstractShape shapeModule = ShapeToolkit.getShapeModule(this.mEditor, graphicsNode);
            if (shapeModule != null && (undoRedoActionApplyTransform = shapeModule.applyTransform(inkCanvas, graphicsNode, matrix, str, this.isResize)) != null) {
                hashSet2.add(undoRedoActionApplyTransform);
            }
        }
        return getUndoRedoAction(hashSet2, hashSet, str);
    }

    protected UndoRedoAction getUndoRedoAction(final HashSet<UndoRedoAction> hashSet, HashSet<GraphicsNode> hashSet2, String str) {
        return ShapeToolkit.getUndoRedoAction(str, new Runnable() { // from class: com.mohen.edu.main.svg.MultiAbstractShape.1
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((UndoRedoAction) it.next()).execute();
                }
            }
        }, new Runnable() { // from class: com.mohen.edu.main.svg.MultiAbstractShape.2
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((UndoRedoAction) it.next()).undo();
                }
            }
        }, hashSet2);
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public void showTranslateAction(InkCanvas inkCanvas, HashSet<GraphicsNode> hashSet, PointF pointF, PointF pointF2) {
        if (!this.mInActionMovie) {
            initActionsPainter(hashSet);
            this.mActionsPainter.setViewTransform(inkCanvas.mViewMatrix);
            inkCanvas.addLayerPaintListener(2, this.mActionsPainter);
            this.mInActionMovie = true;
        }
        Matrix matrix = new Matrix();
        matrix.setTranslate(pointF2.x - pointF.x, pointF2.y - pointF.y);
        this.mActionsPainter.setTransform(matrix);
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public UndoRedoAction validateTranslateAction(InkCanvas inkCanvas, HashSet<GraphicsNode> hashSet, PointF pointF, PointF pointF2) {
        if (this.mInActionMovie) {
            this.mInActionMovie = false;
            inkCanvas.removePaintListener(this.mActionsPainter);
            this.mActionsPainter.setShape(null);
        }
        getBounds(hashSet);
        Matrix matrix = new Matrix();
        matrix.setTranslate(pointF2.x - pointF.x, pointF2.y - pointF.y);
        UndoRedoAction undoRedoActionTransform = transform(inkCanvas, hashSet, matrix, this.mTranslateUndoRedoLabel);
        MultiSelectionItem.recordTransleate(pointF2.x - pointF.x, pointF2.y - pointF.y);
        return undoRedoActionTransform;
    }
}
