package com.ebensz.widget.inkEditor.shapes;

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
import com.ebensz.widget.inkEditor.undoRedo.UndoRedoAction;
import com.ebensz.widget.inkEditor.undoRedo.UndoRedoActionList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractShape {
    public static final int DRAWING_END = 5;
    public static final int DRAWING_MOUSE_DOUBLE_CLICK = 4;
    public static final int DRAWING_MOUSE_DRAGGED = 2;
    public static final int DRAWING_MOUSE_MOVED = 3;
    public static final int DRAWING_MOUSE_PRESSED = 0;
    public static final int DRAWING_MOUSE_RELEASED = 1;
    protected static final int MOVE_MIN_DISTANCE = 5;
    protected ShapeCanvasPainter mActionsPainter;
    protected InkContext mEditor;
    protected Path mOutlinePath;
    protected String shapeModuleId = "";
    protected String mCreateUndoRedoLabel = "";
    protected String mTranslateUndoRedoLabel = "";
    protected String mResizeUndoRedoLabel = "";
    protected String mRotateUndoRedoLabel = "";
    protected String mSkewUndoRedoLabel = "";
    protected boolean mInActionMovie = false;
    protected boolean mInTransform = false;
    protected RectF mOutlineBounds = new RectF();
    protected boolean isTranslate = false;
    protected boolean isResize = false;
    private PointF mTmpPointF = new PointF();
    protected boolean singgleChange = false;

    public int getLevelCount() {
        return 2;
    }

    public HashSet<SelectionItem> getSelectionItems(InkCanvas inkCanvas, HashSet<GraphicsNode> hashSet, int i) {
        return null;
    }

    public abstract boolean isElementTypeSupported(GraphicsNode graphicsNode);

    protected boolean isOriginalShapeVisible(SelectionItem selectionItem) {
        return selectionItem != null;
    }

    protected boolean isSquareMode() {
        return false;
    }

    public abstract boolean notifyDrawingAction(InkCanvas inkCanvas, MotionEvent motionEvent, int i);

    public AbstractShape(InkContext inkContext) {
        this.mEditor = inkContext;
    }

    public String getId() {
        return this.shapeModuleId;
    }

    public void notifyDrawingMode() {
        this.mEditor.getSelectionManager().setSelectionMode(1, this);
    }

    public void resetDrawing() {
        this.mEditor.getSelectionManager().setDrawingShape(this.mEditor.mDefaultShapeModule);
    }

    protected GraphicsNode insertShapeElement(final InkCanvas inkCanvas, final GraphicsNode graphicsNode) {
        if (graphicsNode == null) {
            return null;
        }
        Runnable runnable = new Runnable() { // from class: com.ebensz.widget.inkEditor.shapes.AbstractShape.1
            @Override // java.lang.Runnable
            public void run() {
                inkCanvas.getSelection().clearSelection();
                graphicsNode.mStatus = 1;
            }
        };
        Runnable runnable2 = new Runnable() { // from class: com.ebensz.widget.inkEditor.shapes.AbstractShape.2
            @Override // java.lang.Runnable
            public void run() {
                graphicsNode.mStatus = 3;
            }
        };
        HashSet hashSet = new HashSet();
        hashSet.add(graphicsNode);
        UndoRedoAction undoRedoAction = ShapeToolkit.getUndoRedoAction(this.mCreateUndoRedoLabel, runnable, runnable2, hashSet);
        UndoRedoActionList undoRedoActionList = new UndoRedoActionList(this.mCreateUndoRedoLabel, false);
        undoRedoActionList.add(undoRedoAction);
        inkCanvas.getUndoRedo().addActionList(undoRedoActionList, false);
        return graphicsNode;
    }

    public void showTranslateAction(InkCanvas inkCanvas, HashSet<GraphicsNode> hashSet, PointF pointF, PointF pointF2) {
        if (!this.mInActionMovie) {
            this.isTranslate = true;
            initActionsPainter(hashSet);
            this.mActionsPainter.setViewTransform(inkCanvas.mViewMatrix);
            inkCanvas.addLayerPaintListener(2, this.mActionsPainter);
            this.mInActionMovie = true;
            if (!isOriginalShapeVisible(null)) {
                inkCanvas.getSvgBrowser().showShapeNode(hashSet.iterator().next(), false);
            }
        }
        if (this.mInTransform || Math.abs(pointF2.x - pointF.x) >= 5.0f || Math.abs(pointF2.y - pointF.y) >= 5.0f) {
            this.mInTransform = true;
            this.mActionsPainter.setPosition((this.mOutlineBounds.left + pointF2.x) - pointF.x, (this.mOutlineBounds.top + pointF2.y) - pointF.y);
        }
    }

    protected void initTranslatePainter(HashSet<GraphicsNode> hashSet) {
        if (this.mActionsPainter == null) {
            this.mActionsPainter = new ShapeCanvasPainter();
        }
        Path outline = getOutline(hashSet.iterator().next());
        outline.computeBounds(this.mOutlineBounds, true);
        this.mActionsPainter.setShape(outline, this.mOutlineBounds);
        this.mActionsPainter.setPosition(this.mOutlineBounds.left, this.mOutlineBounds.top);
        this.mActionsPainter.setColor(-16776961);
        this.mActionsPainter.setStrokeWidth(1.0f);
    }

    protected void initActionsPainter(HashSet<GraphicsNode> hashSet) {
        if (this.mActionsPainter == null) {
            this.mActionsPainter = new ShapeCanvasPainter();
        }
        GraphicsNode next = hashSet.iterator().next();
        if (!this.isTranslate) {
            this.mActionsPainter.setShape(next.getOutline(), next.getTransform());
        } else {
            Path nodeOutline = ShapeToolkit.getNodeOutline(next);
            nodeOutline.computeBounds(this.mOutlineBounds, true);
            this.mActionsPainter.setShape(nodeOutline, this.mOutlineBounds);
            this.mActionsPainter.setPosition(this.mOutlineBounds.left, this.mOutlineBounds.top);
        }
        this.mActionsPainter.setColor(-16776961);
        this.mActionsPainter.setStrokeWidth(1.0f);
    }

    public Path getOutline(GraphicsNode graphicsNode) {
        return ShapeToolkit.getNodeOutline(graphicsNode);
    }

    public UndoRedoAction validateTranslateAction(InkCanvas inkCanvas, HashSet<GraphicsNode> hashSet, PointF pointF, PointF pointF2) {
        if (this.mInActionMovie) {
            this.mInActionMovie = false;
            this.isTranslate = false;
            inkCanvas.removePaintListener(this.mActionsPainter);
            this.mActionsPainter.setShape(null);
            inkCanvas.getSvgBrowser().showShapeNode(hashSet.iterator().next(), true);
        }
        if (!this.mInTransform) {
            return null;
        }
        this.mInTransform = false;
        pointF2.offset(-pointF.x, -pointF.y);
        return translate(inkCanvas, hashSet, pointF2);
    }

    public void showAction(InkCanvas inkCanvas, int i, HashSet<GraphicsNode> hashSet, SelectionItem selectionItem, PointF pointF, PointF pointF2) {
        GraphicsNode next = hashSet.iterator().next();
        if (!this.mInActionMovie) {
            this.isTranslate = false;
            initActionsPainter(hashSet);
            this.mActionsPainter.setViewTransform(inkCanvas.mViewMatrix);
            inkCanvas.addLayerPaintListener(2, this.mActionsPainter);
            this.mInActionMovie = true;
            if (!isOriginalShapeVisible(selectionItem)) {
                inkCanvas.getSvgBrowser().showShapeNode(next, false);
            }
        }
        Matrix matrix = null;
        int i2 = selectionItem.mPosition;
        if (i2 == 4) {
            matrix = new Matrix();
            matrix.setTranslate(pointF2.x - pointF.x, pointF2.y - pointF.y);
        } else if (i2 == 5) {
            this.mActionsPainter.setTransform(getResizeTransform(next, selectionItem, pointF, pointF2), true);
            return;
        } else if (i2 == 6) {
            matrix = getRotationTransform(inkCanvas, next, pointF, pointF2);
        }
        this.mActionsPainter.setTransform(matrix);
    }

    public UndoRedoAction validateAction(InkCanvas inkCanvas, int i, HashSet<GraphicsNode> hashSet, SelectionItem selectionItem, PointF pointF, PointF pointF2) {
        if (this.mInActionMovie) {
            this.mInActionMovie = false;
            inkCanvas.removePaintListener(this.mActionsPainter);
            this.mActionsPainter.setShape(null);
            inkCanvas.getSvgBrowser().showShapeNode(hashSet.iterator().next(), true);
        }
        GraphicsNode next = hashSet.iterator().next();
        int i2 = selectionItem.mPosition;
        if (i2 == 4) {
            Matrix matrix = new Matrix();
            matrix.setTranslate(pointF2.x - pointF.x, pointF2.y - pointF.y);
            return transform(inkCanvas, hashSet, matrix, this.mTranslateUndoRedoLabel);
        }
        if (i2 != 5) {
            if (i2 != 6) {
                return null;
            }
            return transform(inkCanvas, hashSet, getRotationTransform(inkCanvas, next, pointF, pointF2), this.mRotateUndoRedoLabel);
        }
        Matrix resizeTransform = getResizeTransform(next, selectionItem, pointF, pointF2);
        this.isResize = true;
        UndoRedoAction undoRedoActionTransform = transform(inkCanvas, hashSet, resizeTransform, this.mResizeUndoRedoLabel);
        this.isResize = false;
        return undoRedoActionTransform;
    }

    public UndoRedoAction translate(InkCanvas inkCanvas, HashSet<GraphicsNode> hashSet, PointF pointF) {
        Matrix matrix = new Matrix();
        matrix.setTranslate(pointF.x, pointF.y);
        return transform(inkCanvas, hashSet, matrix, this.mTranslateUndoRedoLabel);
    }

    public UndoRedoAction transform(InkCanvas inkCanvas, HashSet<GraphicsNode> hashSet, Matrix matrix, String str) {
        return applyTransform(inkCanvas, hashSet.iterator().next(), matrix, str);
    }

    public UndoRedoAction applyTransform(InkCanvas inkCanvas, GraphicsNode graphicsNode, Matrix matrix, String str) {
        return applyTransform(inkCanvas, graphicsNode, matrix, str, false);
    }

    public UndoRedoAction applyTransform(InkCanvas inkCanvas, final GraphicsNode graphicsNode, Matrix matrix, String str, boolean z) {
        final Matrix matrix2 = new Matrix(graphicsNode.getTransform());
        final Matrix matrix3 = new Matrix(matrix2);
        if (this.isResize || z) {
            matrix3.preConcat(matrix);
        } else {
            matrix3.postConcat(matrix);
        }
        final int i = this.singgleChange ? 5 : 2;
        Runnable runnable = new Runnable() { // from class: com.ebensz.widget.inkEditor.shapes.AbstractShape.3
            @Override // java.lang.Runnable
            public void run() {
                graphicsNode.setTransform(matrix3);
                graphicsNode.mStatus = i;
            }
        };
        Runnable runnable2 = new Runnable() { // from class: com.ebensz.widget.inkEditor.shapes.AbstractShape.4
            @Override // java.lang.Runnable
            public void run() {
                graphicsNode.setTransform(matrix2);
                graphicsNode.mStatus = i;
            }
        };
        HashSet hashSet = new HashSet();
        hashSet.add(graphicsNode);
        return ShapeToolkit.getUndoRedoAction(str, runnable, runnable2, hashSet);
    }

    protected Matrix getResizeTransform(RectF rectF, SelectionItem selectionItem, PointF pointF, PointF pointF2) {
        return getResizeTransform(rectF, (Matrix) null, pointF, pointF2);
    }

    protected Matrix getResizeTransform(GraphicsNode graphicsNode, SelectionItem selectionItem, PointF pointF, PointF pointF2) {
        return getResizeTransform(graphicsNode.getPrimitiveBounds(), graphicsNode.getTransform(), pointF, pointF2);
    }

    protected Matrix getResizeTransform(RectF rectF, Matrix matrix, PointF pointF, PointF pointF2) {
        return getResizeTransform(rectF, matrix, pointF, pointF2, false);
    }

    protected Matrix getResizeTransform(RectF rectF, Matrix matrix, PointF pointF, PointF pointF2, boolean z) {
        PointF pointF3 = new PointF(rectF.left, rectF.top);
        PointF pointF4 = new PointF(rectF.right, rectF.top);
        PointF pointF5 = new PointF(rectF.left, rectF.bottom);
        PointF pointF6 = new PointF(rectF.right, rectF.bottom);
        PointF pointF7 = new PointF(pointF3.x, pointF3.y);
        if (matrix != null) {
            Helper.transform(matrix, pointF3, pointF3);
            Helper.transform(matrix, pointF4, pointF4);
            Helper.transform(matrix, pointF5, pointF5);
            Helper.transform(matrix, pointF6, pointF6);
        }
        PointF pointF8 = new PointF();
        pointF8.x = (pointF6.x + pointF2.x) - pointF.x;
        pointF8.y = (pointF6.y + pointF2.y) - pointF.y;
        return getResizeTransform(z, pointF7, pointF3, pointF5, pointF6, pointF4, pointF8);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0097  */
    /* JADX WARN: Code duplicated, block: B:18:0x00a1  */
    private Matrix getResizeTransform(boolean z, PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4, PointF pointF5, PointF pointF6) {
        float fSqrt = (float) Math.sqrt(((pointF2.x - pointF5.x) * (pointF2.x - pointF5.x)) + ((pointF2.y - pointF5.y) * (pointF2.y - pointF5.y)));
        float fSqrt2 = (float) Math.sqrt(((pointF2.x - pointF3.x) * (pointF2.x - pointF3.x)) + ((pointF2.y - pointF3.y) * (pointF2.y - pointF3.y)));
        double dSqrt = Math.sqrt(((pointF6.x - pointF2.x) * (pointF6.x - pointF2.x)) + ((pointF6.y - pointF2.y) * (pointF6.y - pointF2.y)));
        double dComputeYDegree = computeYDegree(pointF2, pointF6);
        double dComputeYDegree2 = computeYDegree(pointF2, pointF3);
        double dComputeYDegree3 = computeYDegree(pointF2, pointF5);
        if (dComputeYDegree2 < dComputeYDegree3) {
            if (dComputeYDegree >= dComputeYDegree3 || dComputeYDegree <= dComputeYDegree2) {
                double d = ((6.283185307179586d - (dComputeYDegree3 - dComputeYDegree2)) / 2.0d) + dComputeYDegree3;
                if (d <= 6.283185307179586d ? dComputeYDegree >= d || dComputeYDegree <= dComputeYDegree3 : dComputeYDegree > d - 6.283185307179586d) {
                    dComputeYDegree = dComputeYDegree2 + 0.031415926535897934d;
                } else {
                    dComputeYDegree = dComputeYDegree3 - 0.031415926535897934d;
                }
            }
        } else if (dComputeYDegree3 < dComputeYDegree2 && dComputeYDegree >= dComputeYDegree3 && dComputeYDegree <= dComputeYDegree2) {
            if (dComputeYDegree > ((dComputeYDegree2 - dComputeYDegree3) / 2.0d) + dComputeYDegree3) {
                dComputeYDegree = dComputeYDegree2 + 0.031415926535897934d;
            } else {
                dComputeYDegree = dComputeYDegree3 - 0.031415926535897934d;
            }
        }
        double d2 = dComputeYDegree - dComputeYDegree2;
        double d3 = dComputeYDegree3 - dComputeYDegree;
        double dSin = (Math.sin(d2) * Math.cos(d3)) + (Math.sin(d3) * Math.cos(d2));
        float fSin = ((float) ((Math.sin(d2) * dSqrt) / dSin)) / fSqrt;
        float fSin2 = ((float) ((dSqrt * Math.sin(d3)) / dSin)) / fSqrt2;
        Matrix matrix = new Matrix();
        if (z) {
            matrix.setScale(fSin, fSin2, pointF2.x, pointF2.y);
        } else {
            matrix.setScale(fSin, fSin2);
        }
        return matrix;
    }

    private double computeYDegree(PointF pointF, PointF pointF2) {
        double dAtan = Math.atan((pointF2.x - pointF.x) / (pointF2.y - pointF.y));
        if (dAtan < 0.0d) {
            if (pointF2.y >= pointF.y) {
                return dAtan + 6.283185307179586d;
            }
        } else if (pointF.y <= pointF2.y) {
            return dAtan;
        }
        return dAtan + 3.141592653589793d;
    }

    protected Matrix getRotationTransform(InkCanvas inkCanvas, GraphicsNode graphicsNode, PointF pointF, PointF pointF2) {
        return getRotationTransform(inkCanvas, ShapeToolkit.getNodeGeometryBounds(graphicsNode), pointF, pointF2);
    }

    protected Matrix getRotationTransform(InkCanvas inkCanvas, RectF rectF, PointF pointF, PointF pointF2) {
        PointF rotationSkewCenterPoint = getRotationSkewCenterPoint(inkCanvas, rectF);
        PointF angleSincos = ShapeToolkit.getAngleSincos(rotationSkewCenterPoint, pointF, pointF2);
        Matrix matrix = new Matrix();
        matrix.setSinCos(angleSincos.x, angleSincos.y, rotationSkewCenterPoint.x, rotationSkewCenterPoint.y);
        return matrix;
    }

    protected Matrix getSkewTransform(InkCanvas inkCanvas, GraphicsNode graphicsNode, PointF pointF, PointF pointF2, SelectionItem selectionItem) {
        return getSkewTransform(inkCanvas, ShapeToolkit.getNodeGeometryBounds(graphicsNode), pointF, pointF2, selectionItem);
    }

    protected Matrix getSkewTransform(InkCanvas inkCanvas, RectF rectF, PointF pointF, PointF pointF2, SelectionItem selectionItem) {
        float f;
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        int i = selectionItem.mPosition;
        boolean z = i == 0 || i == 2;
        float f2 = 0.0f;
        if (fWidth <= 0.0f || fHeight <= 0.0f) {
            f = 0.0f;
        } else if (z) {
            f2 = (pointF2.x - pointF.x) / fHeight;
            f = 0.0f;
        } else {
            f = (pointF2.y - pointF.y) / fWidth;
        }
        PointF rotationSkewCenterPoint = getRotationSkewCenterPoint(inkCanvas, rectF);
        Matrix matrix = new Matrix();
        matrix.setSkew(f2, f, rotationSkewCenterPoint.x, rotationSkewCenterPoint.y);
        return matrix;
    }

    public PointF getRotationSkewCenterPoint(InkCanvas inkCanvas, GraphicsNode graphicsNode) {
        return getRotationSkewCenterPoint(inkCanvas, ShapeToolkit.getNodeGeometryBounds(graphicsNode));
    }

    public PointF getRotationSkewCenterPoint(InkCanvas inkCanvas, RectF rectF) {
        PointF pointF = this.mTmpPointF;
        pointF.x = (rectF.left + rectF.right) / 2.0f;
        pointF.y = (rectF.top + rectF.bottom) / 2.0f;
        return pointF;
    }
}
