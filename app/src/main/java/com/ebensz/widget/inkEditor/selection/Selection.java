package com.ebensz.widget.inkEditor.selection;

import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import com.ebensz.widget.inkBrowser.gvt.GraphicsNode;
import com.ebensz.widget.inkEditor.EditorToolkit;
import com.ebensz.widget.inkEditor.InkContext;
import com.ebensz.widget.inkEditor.canvas.InkCanvas;
import com.ebensz.widget.inkEditor.canvas.ShapeCanvasPainter;
import com.ebensz.widget.inkEditor.shapes.AbstractShape;
import com.ebensz.widget.inkEditor.shapes.ShapeToolkit;
import com.ebensz.widget.inkEditor.undoRedo.UndoRedoAction;
import com.ebensz.widget.inkEditor.undoRedo.UndoRedoActionList;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import junit.framework.Assert;

/* JADX INFO: loaded from: classes.dex */
public class Selection {
    public static final int ACTION_SUB_MODE = 3;
    static final int BOUND = 100;
    static final float ERASE_MIN_MOVE = 3.0f;
    public static final int REGULAR_SUB_MODE = 0;
    public static final int SELECTION_LEVEL_1 = 0;
    public static final int SELECTION_LEVEL_2 = 1;
    public static final int SELECTION_LEVEL_3 = 2;
    public static final int SELECTION_LEVEL_4 = 3;
    public static final int SELECTION_LEVEL_DRAWING = 10;
    public static final int SELECTION_MOUSE_DRAGGED = 2;
    public static final int SELECTION_MOUSE_PRESSED = 0;
    public static final int SELECTION_MOUSE_RELEASED = 1;
    public static final int SELECTION_SUB_MODE = 1;
    private static final int SELECTION_ZONE_MIN_DISTANCE = 10;
    public static final int TRANSLATION_SUB_MODE = 2;
    public static final DashPathEffect ZONE_GHOST_PATH_EFFECT = new DashPathEffect(new float[]{5.0f, 5.0f}, 0.0f);
    public static final Path ZONE_GHOST_SHAPE;
    public static final int ZONE_GHOST_TEMPLATE_WIDTH = 10;
    private SelectionItem actionItem;
    private SelectionManager actionSelectionManager;
    private ShapeCanvasPainter ghostSelectionZoneCanvasPainter;
    private InkContext mInkContext;
    private SelectionManager multiSelectionManager;
    private SelectionItemsCanvasPainter selectionItemsPainter;
    public SelectionListener selectionListener;
    private SelectionInfoManager selectionManager;
    private SelectionManager singleSelectionManager;
    public InkCanvas svgCanvas;
    public int mSelectionSubMode = 0;
    public int mSelectionLevel = 0;
    private HashSet<GraphicsNode> selectedElements = new HashSet<>();
    private HashSet<SelectionItem> selectionItems = new HashSet<>();
    private HashSet<SelectionChangedListener> selectionChangedListeners = new HashSet<>();
    private boolean actionDisabled = false;
    private PointF firstPoint = new PointF();
    private PointF firstDocPoint = new PointF();
    private PointF currentPoint = new PointF();
    private PointF currentDocPoint = new PointF();
    private Point actionItemPoint = new Point();
    private HashSet<GraphicsNode> translationElements = new HashSet<>();
    private boolean mDrag = false;
    private Path mPath = new Path();
    private String mDeleteUndoRedoLabel = "";
    private PointF lastMovingDocPoint = new PointF();
    private HashSet<GraphicsNode> lastMutiSelectedElements = null;
    private RectF lastMutiSeletedRectF = new RectF();
    private Matrix lastMutiSelectedMatrix = new Matrix();
    PointF lastNorthEastPoint = new PointF();
    PointF firstNorhEastPoint = new PointF();

    static {
        Path path = new Path();
        ZONE_GHOST_SHAPE = path;
        path.moveTo(0.0f, 0.0f);
        path.lineTo(10.0f, 0.0f);
        path.moveTo(10.0f, 0.0f);
        path.lineTo(10.0f, 10.0f);
        path.moveTo(0.0f, 0.0f);
        path.lineTo(0.0f, 10.0f);
        path.moveTo(0.0f, 10.0f);
        path.lineTo(10.0f, 10.0f);
    }

    public Selection(InkCanvas inkCanvas) {
        this.svgCanvas = inkCanvas;
        InkContext inkContext = inkCanvas.mSvgEditor.getInkContext();
        this.mInkContext = inkContext;
        this.selectionManager = inkContext.getSelectionManager();
        SingleSelectionManager singleSelectionManager = new SingleSelectionManager(this);
        this.singleSelectionManager = singleSelectionManager;
        this.multiSelectionManager = singleSelectionManager;
        this.selectionItemsPainter = new SelectionItemsCanvasPainter();
        ShapeCanvasPainter shapeCanvasPainter = new ShapeCanvasPainter();
        this.ghostSelectionZoneCanvasPainter = shapeCanvasPainter;
        shapeCanvasPainter.getPaint().setPathEffect(ZONE_GHOST_PATH_EFFECT);
        this.ghostSelectionZoneCanvasPainter.setShape(ZONE_GHOST_SHAPE, 0.0f, 0.0f, 10.0f, 10.0f);
        SelectionListener selectionListener = new SelectionListener(this);
        this.selectionListener = selectionListener;
        inkCanvas.setOnTouchListener(selectionListener);
    }

    public void setMultiSelectionManager(SelectionManager selectionManager) {
        this.multiSelectionManager = selectionManager;
    }

    public void setMutiSelecetedMatrix(Matrix matrix) {
        this.lastMutiSelectedMatrix.set(matrix);
    }

    public void setMutiSelectedRectF(RectF rectF) {
        this.lastMutiSeletedRectF.set(rectF);
    }

    public void resetMutiSelection() {
        this.lastMutiSelectedElements = null;
    }

    public RectF getLastMutiSeletedRectF() {
        return this.lastMutiSeletedRectF;
    }

    public Matrix getLastMutiSelectedMatrix() {
        return this.lastMutiSelectedMatrix;
    }

    public boolean isMutiSelectionObjectsChange() {
        HashSet<GraphicsNode> hashSet = this.lastMutiSelectedElements;
        if (hashSet == null) {
            return true;
        }
        int size = hashSet.size();
        int size2 = this.selectedElements.size();
        if (size < 2 || size2 < 2) {
            return false;
        }
        if (size != size2) {
            return true;
        }
        Iterator<GraphicsNode> it = this.selectedElements.iterator();
        while (it.hasNext()) {
            if (!this.lastMutiSelectedElements.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    public void selectionModeChanged() {
        for (AbstractShape abstractShape : this.mInkContext.getShapeModules()) {
            if (abstractShape != null) {
                abstractShape.notifyDrawingAction(this.svgCanvas, null, 5);
            }
        }
    }

    public void setSelectionSubMode(int i) {
        int i2 = this.mSelectionSubMode;
        this.mSelectionSubMode = i;
        if (i2 == 1 && i == 0) {
            this.mSelectionLevel = 0;
            refreshSelection(true);
        } else if (i == 1) {
            refreshSelection(true);
        }
    }

    public void setSelectionLevel(int i) {
        this.mSelectionLevel = i;
    }

    public boolean drawingAction(MotionEvent motionEvent, int i) {
        AbstractShape drawingShape = this.selectionManager.getDrawingShape();
        if (drawingShape != null) {
            return drawingShape.notifyDrawingAction(this.svgCanvas, motionEvent, i);
        }
        return false;
    }

    private boolean addErasePoint(float f, float f2) {
        float f3 = f - this.currentPoint.x;
        float f4 = f2 - this.currentPoint.y;
        if (f3 < 3.0f && f3 > -3.0f && f4 < 3.0f && f4 > -3.0f) {
            return false;
        }
        this.mPath.lineTo(f, f2);
        this.currentPoint.set(f, f2);
        return true;
    }

    public void erasingSelections() {
        if (!this.selectedElements.isEmpty()) {
            ArrayList<GraphicsNode> arrayList = new ArrayList<>();
            Iterator<GraphicsNode> it = this.selectedElements.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            this.selectedElements.clear();
            deleteShapeNodes(arrayList);
        }
        this.mSelectionSubMode = 0;
    }

    public void erasingAction(MotionEvent motionEvent, int i) {
        if (this.mSelectionSubMode == 0) {
            erasingStroke(motionEvent, i);
        } else if (!this.selectedElements.isEmpty() && i == 1) {
            this.currentPoint.set(motionEvent.getX(), motionEvent.getY());
            if (this.selectedElements.contains(this.svgCanvas.getSvgBrowser().getShapeNode(this.currentPoint))) {
                erasingSelections();
            }
        }
        this.mSelectionSubMode = 0;
    }

    private void erasingStroke(MotionEvent motionEvent, int i) {
        Path path = this.mPath;
        if (i == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            path.moveTo(x, y);
            this.currentPoint.set(x, y);
            return;
        }
        boolean z = true;
        if (i == 1) {
            path.rewind();
            return;
        }
        if (i != 2) {
            return;
        }
        int historySize = motionEvent.getHistorySize();
        boolean z2 = false;
        for (int i2 = 0; i2 < historySize; i2++) {
            z2 = addErasePoint(motionEvent.getHistoricalX(i2), motionEvent.getHistoricalY(i2)) || z2;
        }
        if (!addErasePoint(motionEvent.getX(), motionEvent.getY()) && !z2) {
            z = false;
        }
        if (z) {
            ArrayList<GraphicsNode> intersectingNodes = this.svgCanvas.getSvgBrowser().getIntersectingNodes(path, 5.0f);
            ArrayList<GraphicsNode> arrayList = new ArrayList<>();
            for (GraphicsNode graphicsNode : intersectingNodes) {
                if (graphicsNode.getNodeType() == 0) {
                    arrayList.add(graphicsNode);
                }
            }
            deleteShapeNodes(arrayList);
            path.rewind();
            path.moveTo(this.currentPoint.x, this.currentPoint.y);
        }
    }

    public void deleteShapeNodes(final ArrayList<GraphicsNode> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.ebensz.widget.inkEditor.selection.Selection.1
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((GraphicsNode) it.next()).mStatus = 3;
                }
            }
        };
        Runnable runnable2 = new Runnable() { // from class: com.ebensz.widget.inkEditor.selection.Selection.2
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((GraphicsNode) it.next()).mStatus = 1;
                }
            }
        };
        HashSet hashSet = new HashSet();
        hashSet.addAll(arrayList);
        UndoRedoAction undoRedoAction = ShapeToolkit.getUndoRedoAction(this.mDeleteUndoRedoLabel, runnable, runnable2, hashSet);
        UndoRedoActionList undoRedoActionList = new UndoRedoActionList(this.mDeleteUndoRedoLabel, false);
        undoRedoActionList.add(undoRedoAction);
        this.svgCanvas.getUndoRedo().addActionList(undoRedoActionList, true);
    }

    public void handleSelectionZone(float f, float f2, int i, boolean z) {
        InkCanvas inkCanvas = this.svgCanvas;
        if (i == 0) {
            this.firstPoint.set(f, f2);
            this.mDrag = false;
            return;
        }
        if (i == 1) {
            if (this.mDrag) {
                handleSelection(EditorToolkit.getComputedRectangle(this.firstPoint.x, this.firstPoint.y, f, f2), z);
            } else {
                setSelection(f, f2, z);
            }
            if (this.mDrag) {
                this.mDrag = false;
                inkCanvas.removePaintListener(this.ghostSelectionZoneCanvasPainter);
                return;
            }
            return;
        }
        if (i != 2) {
            return;
        }
        if (this.mDrag || Math.abs(f - this.firstPoint.x) >= 10.0f || Math.abs(f2 - this.firstPoint.y) >= 10.0f) {
            if (!this.mDrag) {
                inkCanvas.addLayerPaintListener(1, this.ghostSelectionZoneCanvasPainter);
                this.mDrag = true;
            }
            this.ghostSelectionZoneCanvasPainter.setShapeBounds(EditorToolkit.getComputedRectangle(this.firstPoint.x, this.firstPoint.y, f, f2));
        }
    }

    public void clearSelection() {
        this.selectedElements.clear();
        setSelectionSubMode(0);
        this.actionDisabled = false;
    }

    public void refreshSelection(boolean z) {
        HashSet<SelectionItem> selectionItems;
        this.selectionItemsPainter.clean();
        this.selectionItems.clear();
        for (GraphicsNode graphicsNode : new HashSet(this.selectedElements)) {
            if (graphicsNode.mStatus == 4) {
                this.selectedElements.remove(graphicsNode);
            }
        }
        if (this.selectedElements.size() > 0 && (selectionItems = getSelectionManager().getSelectionItems(this.svgCanvas, this.selectedElements, this.mSelectionLevel)) != null) {
            this.selectionItems.addAll(selectionItems);
        }
        this.selectionItemsPainter.reinitialize();
        if (z) {
            notifySelectionChanged();
        }
    }

    public void addSelectionChangedListener(SelectionChangedListener selectionChangedListener) {
        HashSet<SelectionChangedListener> hashSet = this.selectionChangedListeners;
        if (hashSet != null) {
            hashSet.add(selectionChangedListener);
        }
    }

    public void removeSelectionChangedListener(SelectionChangedListener selectionChangedListener) {
        HashSet<SelectionChangedListener> hashSet = this.selectionChangedListeners;
        if (hashSet != null) {
            hashSet.remove(selectionChangedListener);
        }
    }

    protected void notifySelectionChanged() {
        if (this.selectedElements.size() > 1) {
            this.lastMutiSelectedElements = new HashSet<>(this.selectedElements);
        }
        Iterator<SelectionChangedListener> it = this.selectionChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().selectionChanged(this.selectedElements);
        }
    }

    public void setSelection(float f, float f2, boolean z) {
        PointF pointF = new PointF();
        pointF.set(f, f2);
        handleSelection(this.svgCanvas.getSvgBrowser().getShapeNode(pointF), z, false);
        this.actionDisabled = false;
    }

    public void handleSelection(GraphicsNode graphicsNode, boolean z, boolean z2) {
        if (graphicsNode == null) {
            this.selectedElements.clear();
        } else if (z) {
            if (this.selectedElements.contains(graphicsNode)) {
                this.selectedElements.remove(graphicsNode);
            } else {
                this.selectedElements.add(graphicsNode);
            }
        } else if (this.selectedElements.contains(graphicsNode)) {
            SelectionManager selectionManager = getSelectionManager();
            if (!z2) {
                this.mSelectionLevel = selectionManager.getNextSelectionLevel(this.selectedElements);
            }
        } else {
            this.selectedElements.clear();
            this.selectedElements.add(graphicsNode);
            if (!z2) {
                this.mSelectionLevel = 0;
            }
        }
        if (this.selectedElements.size() == 0) {
            setSelectionSubMode(0);
        } else {
            setSelectionSubMode(1);
        }
    }

    public void handleSelection(HashSet<GraphicsNode> hashSet, boolean z, boolean z2) {
        if (hashSet == null || hashSet.size() == 0) {
            this.selectedElements.clear();
        } else {
            if (!z) {
                this.selectedElements.clear();
            }
            for (GraphicsNode graphicsNode : hashSet) {
                if (z && this.selectedElements.contains(graphicsNode)) {
                    this.selectedElements.remove(graphicsNode);
                } else {
                    this.selectedElements.add(graphicsNode);
                }
            }
        }
        if (this.selectedElements.size() == 0) {
            setSelectionSubMode(0);
        } else {
            setSelectionSubMode(1);
        }
    }

    public void handleSelection(RectF rectF, boolean z) {
        this.mSelectionLevel = 0;
        HashSet<GraphicsNode> hashSet = new HashSet<>();
        hashSet.addAll(this.svgCanvas.getSvgBrowser().getShapeNodes(rectF));
        handleSelection(hashSet, z, true);
    }

    public SelectionItem getCurrentSelectionItem() {
        return this.actionItem;
    }

    public void doAction(float f, float f2) {
        SelectionItem selectionItem;
        if (this.actionDisabled) {
            return;
        }
        if (!this.mDrag) {
            this.firstPoint.set(f, f2);
            ShapeToolkit.mapPoint(f, f2, this.svgCanvas.mInvertMatrix, this.firstDocPoint);
            this.lastMovingDocPoint.set(this.firstDocPoint);
            this.currentPoint.set(1.0f + f, f2);
            SelectionItem selectionItem2 = getSelectionItem(f, f2);
            this.actionItem = selectionItem2;
            if (selectionItem2 == null || selectionItem2.mPosition == 9) {
                GraphicsNode shapeNode = this.svgCanvas.getSvgBrowser().getShapeNode(this.firstPoint);
                if (shapeNode == null && (selectionItem = this.actionItem) != null && selectionItem.mPosition == 9) {
                    shapeNode = this.actionItem.getGraphicsNode();
                }
                this.actionItem = null;
                if (shapeNode != null && this.selectedElements.contains(shapeNode)) {
                    this.translationElements.addAll(this.selectedElements);
                }
            }
            if (this.actionItem == null && this.translationElements.size() == 0) {
                this.actionDisabled = true;
                return;
            }
            SelectionItem selectionItem3 = this.actionItem;
            if (selectionItem3 != null && selectionItem3.mPosition != 9) {
                this.actionItem.setPressDownStatus(true);
                setSelectionSubMode(3);
                this.actionSelectionManager = getSelectionManager();
                this.actionItem.getPoint(this.actionItemPoint);
                if (this.actionItem.mPosition == 4) {
                    this.firstNorhEastPoint.x = this.actionItemPoint.x;
                    this.firstNorhEastPoint.y = this.actionItemPoint.y;
                    this.lastNorthEastPoint.set(this.firstNorhEastPoint);
                }
            } else {
                setSelectionSubMode(2);
                this.actionSelectionManager = this.translationElements.size() > 1 ? this.multiSelectionManager : this.singleSelectionManager;
            }
            setBlockSelectionItemsPaint(true, this.actionItem);
            this.mDrag = true;
        }
        if (this.currentPoint.x == f && this.currentPoint.y == f2) {
            return;
        }
        this.currentPoint.set(f, f2);
        ShapeToolkit.mapPoint(f, f2, this.svgCanvas.mInvertMatrix, this.currentDocPoint);
        int i = this.mSelectionSubMode;
        if (i == 2) {
            modifyLastMovingPointF(this.firstDocPoint, this.currentDocPoint, null, 0.0f, 0.0f);
            this.actionSelectionManager.doTranslateAction(this.translationElements, this.firstDocPoint, this.lastMovingDocPoint);
            return;
        }
        if (i != 3) {
            return;
        }
        if (this.actionItem.mPosition == 4) {
            modifyLastMovingPointF(this.firstDocPoint, this.currentDocPoint, this.actionItem, this.actionItemPoint.x + ((int) (f - this.firstPoint.x)), this.actionItemPoint.y + ((int) (f2 - this.firstPoint.y)));
        } else {
            this.lastMovingDocPoint.set(this.currentDocPoint);
        }
        if (this.actionItem.mPosition == 7) {
            this.actionItem.setPoint(this.actionItemPoint.x, this.actionItemPoint.y);
        } else if (this.actionItem.mPosition != 9 && this.actionItem.mPosition != 4) {
            this.actionItem.setPoint(this.actionItemPoint.x + ((int) (f - this.firstPoint.x)), this.actionItemPoint.y + ((int) (f2 - this.firstPoint.y)));
        }
        this.actionSelectionManager.doAction(this.selectedElements, this.firstDocPoint, this.lastMovingDocPoint, this.actionItem);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002f  */
    public boolean validateAction(float f, float f2) {
        boolean zValidateTranslateAction;
        SelectionManager selectionManager = this.actionSelectionManager;
        ShapeToolkit.mapPoint(f, f2, this.svgCanvas.mInvertMatrix, this.currentDocPoint);
        if (selectionManager == null) {
            zValidateTranslateAction = false;
        } else {
            int i = this.mSelectionSubMode;
            if (i == 2) {
                zValidateTranslateAction = selectionManager.validateTranslateAction(this.translationElements, this.firstDocPoint, this.lastMovingDocPoint);
            } else if (i != 3) {
                zValidateTranslateAction = false;
            } else {
                zValidateTranslateAction = selectionManager.validateAction(this.selectedElements, this.firstDocPoint, this.lastMovingDocPoint, this.actionItem);
            }
        }
        this.actionItem = null;
        this.actionSelectionManager = null;
        this.translationElements.clear();
        this.mDrag = false;
        if (!zValidateTranslateAction) {
            this.mSelectionLevel = selectionManager.getNextSelectionLevel(this.selectedElements);
        }
        setSelectionSubMode(1);
        this.actionDisabled = false;
        return true;
    }

    public void setBlockSelectionItemsPaint(boolean z, SelectionItem selectionItem) {
        if (z) {
            this.selectionItemsPainter.hide(selectionItem);
        } else {
            this.selectionItemsPainter.reinitialize();
        }
    }

    SelectionItem getSelectionItem(float f, float f2) {
        SelectionItem selectionItem = null;
        for (SelectionItem selectionItem2 : this.selectionItems) {
            if (selectionItem2.intersectsItem(f, f2) && (selectionItem == null || selectionItem.mPosition == 9)) {
                selectionItem = selectionItem2;
            }
        }
        return selectionItem;
    }

    private SelectionManager getSelectionManager() {
        if (this.selectedElements.size() == 1) {
            return this.singleSelectionManager;
        }
        if (this.selectedElements.size() > 1) {
            return this.multiSelectionManager;
        }
        return null;
    }

    protected class SelectionItemsCanvasPainter {
        boolean mVisible = false;
        boolean mHide = false;

        protected SelectionItemsCanvasPainter() {
        }

        protected void clean() {
            if (this.mVisible) {
                Iterator it = Selection.this.selectionItems.iterator();
                while (it.hasNext()) {
                    Selection.this.svgCanvas.removePaintListener(((SelectionItem) it.next()).getDrawable());
                }
                this.mVisible = false;
            }
        }

        protected void hide(SelectionItem selectionItem) {
            if (selectionItem == null) {
                clean();
                return;
            }
            if (!this.mVisible || this.mHide) {
                return;
            }
            for (SelectionItem selectionItem2 : Selection.this.selectionItems) {
                if (selectionItem2 != selectionItem && !selectionItem2.isPersistent()) {
                    Selection.this.svgCanvas.removePaintListener(selectionItem2.getDrawable());
                }
            }
            this.mHide = true;
        }

        protected void reinitialize() {
            Assert.assertFalse(this.mVisible);
            for (SelectionItem selectionItem : Selection.this.selectionItems) {
                if (selectionItem.mPosition == 9) {
                    Selection.this.svgCanvas.addLayerPaintListener(0, selectionItem.getDrawable());
                } else {
                    Selection.this.svgCanvas.addLayerPaintListener(1, selectionItem.getDrawable());
                }
            }
            this.mVisible = true;
            this.mHide = false;
        }
    }

    public void modifyLastMovingPointF(PointF pointF, PointF pointF2, SelectionItem selectionItem, float f, float f2) {
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12 = pointF2.x;
        float f13 = pointF2.y;
        float f14 = pointF.x - pointF2.x;
        float f15 = pointF.y - pointF2.y;
        Point point = new Point();
        float f16 = -1.0f;
        if (this.selectionItems.size() > 0) {
            RectF canvasRectF = this.svgCanvas.getSvgBrowser().getCanvasRectF();
            float f17 = canvasRectF.left;
            float f18 = canvasRectF.right;
            float f19 = canvasRectF.bottom;
            float f20 = canvasRectF.top;
            f5 = -1.0f;
            f6 = -1.0f;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            f7 = -1.0f;
            for (SelectionItem selectionItem2 : this.selectionItems) {
                f12 = f12;
                f13 = f13;
                if (selectionItem2.mPosition != 9) {
                    selectionItem2.getPoint(point);
                    float f21 = point.x - f14;
                    float f22 = point.y - f15;
                    if (f21 >= f17 || f21 >= point.x) {
                        float f23 = f21 - f17;
                        if (f16 < f23) {
                            f16 = f23;
                        }
                    } else {
                        z2 = true;
                    }
                    if (f21 <= f18 || f21 <= point.x) {
                        float f24 = f18 - f21;
                        if (f7 < f24) {
                            f7 = f24;
                        }
                    } else {
                        z = true;
                    }
                    if (f22 >= f20 || f22 >= point.y) {
                        float f25 = f22 - f20;
                        if (f5 < f25) {
                            f5 = f25;
                        }
                    } else {
                        z3 = true;
                    }
                    if (f22 <= f19 || f22 <= point.y) {
                        float f26 = f19 - f22;
                        if (f6 < f26) {
                            f6 = f26;
                        }
                    } else {
                        z4 = true;
                    }
                }
            }
            f3 = f12;
            f4 = f13;
        } else {
            f3 = f12;
            f4 = f13;
            f5 = -1.0f;
            f6 = -1.0f;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            f7 = -1.0f;
        }
        if (!z2 || f16 >= 100.0f) {
            f8 = f;
            f9 = f3;
        } else {
            f9 = this.lastMovingDocPoint.x;
            f8 = this.lastNorthEastPoint.x;
        }
        if (z && f7 < 100.0f) {
            f9 = this.lastMovingDocPoint.x;
            f8 = this.lastNorthEastPoint.x;
        }
        if (!z3 || f5 >= 100.0f) {
            f10 = f2;
            f11 = f4;
        } else {
            f11 = this.lastMovingDocPoint.y;
            f10 = this.lastNorthEastPoint.y;
        }
        if (z4 && f6 < 100.0f) {
            f11 = this.lastMovingDocPoint.y;
            f10 = this.lastNorthEastPoint.y;
        }
        if (selectionItem != null) {
            selectionItem.setPoint(f8, f10);
            this.lastNorthEastPoint.set(f8, f10);
        }
        this.lastMovingDocPoint.set(f9, f11);
    }
}
