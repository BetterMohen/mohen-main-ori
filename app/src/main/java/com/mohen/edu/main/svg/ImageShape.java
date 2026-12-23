package com.mohen.edu.main.svg;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import com.ebensz.widget.inkBrowser.gvt.GraphicsNode;
import com.ebensz.widget.inkEditor.InkContext;
import com.ebensz.widget.inkEditor.canvas.InkCanvas;
import com.ebensz.widget.inkEditor.selection.Selection;
import com.ebensz.widget.inkEditor.selection.SelectionItem;
import com.ebensz.widget.inkEditor.shapes.ShapeToolkit;
import com.ebensz.widget.inkEditor.undoRedo.UndoRedoAction;
import com.ebensz.widget.svgBrowser.gvt.ImageNode;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class ImageShape extends SelectableSingleShape {
    public static final float INSET = 10.0f;
    ImageCanvasPainter imageAroundPainter;
    PointF southWestPoint;

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    protected boolean isOriginalShapeVisible(SelectionItem selectionItem) {
        return true;
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public boolean notifyDrawingAction(InkCanvas inkCanvas, MotionEvent motionEvent, int i) {
        return false;
    }

    public ImageShape(InkContext inkContext) {
        super(inkContext);
        this.imageAroundPainter = null;
        this.southWestPoint = new PointF();
        this.shapeModuleId = "ImageShape";
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public boolean isElementTypeSupported(GraphicsNode graphicsNode) {
        return graphicsNode != null && graphicsNode.getNodeType() == 3;
    }

    public void addImage(SVGCanvas sVGCanvas, Bitmap bitmap, RectF rectF) {
        sVGCanvas.mInvertMatrix.mapRect(rectF);
        ImageNode imageNode = new ImageNode();
        imageNode.setBitmap(bitmap);
        imageNode.setPosition(rectF);
        GraphicsNode graphicsNodeInsertShapeElement = insertShapeElement(sVGCanvas, imageNode);
        resetDrawing();
        Selection selection = sVGCanvas.getSelection();
        selection.setSelectionSubMode(1);
        selection.setSelectionLevel(0);
        selection.handleSelection(graphicsNodeInsertShapeElement, false, true);
    }

    @Override // com.mohen.edu.main.svg.SelectableSingleShape, com.ebensz.widget.inkEditor.shapes.AbstractShape
    public HashSet<SelectionItem> getSelectionItems(InkCanvas inkCanvas, HashSet<GraphicsNode> hashSet, int i) {
        return DynamicSVGSelectionItem.getImageSelectionItems(inkCanvas, hashSet, ShapeToolkit.getNodeGeometryBounds(inkCanvas, hashSet.iterator().next()));
    }

    private void initimageAroundPainter(ImageNode imageNode) {
        if (this.imageAroundPainter == null) {
            this.imageAroundPainter = new ImageCanvasPainter(imageNode);
        }
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public void showAction(InkCanvas inkCanvas, int i, HashSet<GraphicsNode> hashSet, SelectionItem selectionItem, PointF pointF, PointF pointF2) {
        Matrix resizeTransform;
        ImageNode imageNode = (ImageNode) hashSet.iterator().next();
        boolean z = true;
        if (!this.mInActionMovie) {
            this.mInActionMovie = true;
            initimageAroundPainter(imageNode);
            inkCanvas.addLayerPaintListener(0, this.imageAroundPainter);
            inkCanvas.getSvgBrowser().showShapeNode(imageNode, false);
            inkCanvas.invalidate(new RectF(imageNode.getGlobalGeometryBounds()));
        }
        int i2 = selectionItem.mPosition;
        if (i2 == 5) {
            resizeTransform = getResizeTransform(imageNode, selectionItem, pointF, pointF2);
        } else {
            resizeTransform = i2 == 6 ? getRotationTransform(inkCanvas, imageNode, pointF, pointF2) : null;
            z = false;
        }
        this.imageAroundPainter.setTransform(resizeTransform, z);
        if (selectionItem.mPosition == 6) {
            PointF pointF3 = new PointF();
            this.imageAroundPainter.getRotateItemPoint(pointF3);
            selectionItem.setPoint(pointF3.x, pointF3.y);
        }
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public UndoRedoAction validateAction(InkCanvas inkCanvas, int i, HashSet<GraphicsNode> hashSet, SelectionItem selectionItem, PointF pointF, PointF pointF2) {
        ImageNode imageNode = (ImageNode) hashSet.iterator().next();
        inkCanvas.invalidate(new RectF(imageNode.getGlobalGeometryBounds()));
        UndoRedoAction undoRedoActionTransform = null;
        if (this.mInActionMovie) {
            this.mInActionMovie = false;
            inkCanvas.removePaintListener(this.imageAroundPainter);
            this.imageAroundPainter = null;
            inkCanvas.getSvgBrowser().showShapeNode(imageNode, true);
        }
        this.singgleChange = true;
        int i2 = selectionItem.mPosition;
        if (i2 == 5) {
            Matrix resizeTransform = getResizeTransform(imageNode, selectionItem, pointF, pointF2);
            this.isResize = true;
            undoRedoActionTransform = transform(inkCanvas, hashSet, resizeTransform, this.mResizeUndoRedoLabel);
            this.isResize = false;
        } else if (i2 == 6) {
            undoRedoActionTransform = transform(inkCanvas, hashSet, getRotationTransform(inkCanvas, imageNode, pointF, pointF2), this.mRotateUndoRedoLabel);
        }
        this.singgleChange = false;
        return undoRedoActionTransform;
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public void showTranslateAction(InkCanvas inkCanvas, HashSet<GraphicsNode> hashSet, PointF pointF, PointF pointF2) {
        ImageNode imageNode = (ImageNode) hashSet.iterator().next();
        if (!this.mInActionMovie) {
            this.mInActionMovie = true;
            initimageAroundPainter(imageNode);
            inkCanvas.addLayerPaintListener(0, this.imageAroundPainter);
            inkCanvas.getSvgBrowser().showShapeNode(imageNode, false);
            inkCanvas.invalidate(new RectF(imageNode.getGlobalGeometryBounds()));
        }
        if (this.mInTransform || Math.abs(pointF2.x - pointF.x) >= 5.0f || Math.abs(pointF2.y - pointF.y) >= 5.0f) {
            this.mInTransform = true;
            this.imageAroundPainter.setPosition((this.mOutlineBounds.left + pointF2.x) - pointF.x, (this.mOutlineBounds.top + pointF2.y) - pointF.y);
        }
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public UndoRedoAction validateTranslateAction(InkCanvas inkCanvas, HashSet<GraphicsNode> hashSet, PointF pointF, PointF pointF2) {
        ImageNode imageNode = (ImageNode) hashSet.iterator().next();
        inkCanvas.invalidate(new RectF(imageNode.getGlobalGeometryBounds()));
        UndoRedoAction undoRedoActionTranslate = null;
        if (this.mInActionMovie) {
            this.mInActionMovie = false;
            inkCanvas.removePaintListener(this.imageAroundPainter);
            this.imageAroundPainter = null;
            inkCanvas.getSvgBrowser().showShapeNode(imageNode, true);
        }
        this.singgleChange = true;
        if (this.mInTransform) {
            this.mInTransform = false;
            pointF2.offset(-pointF.x, -pointF.y);
            undoRedoActionTranslate = translate(inkCanvas, hashSet, pointF2);
        }
        this.singgleChange = false;
        return undoRedoActionTranslate;
    }
}
