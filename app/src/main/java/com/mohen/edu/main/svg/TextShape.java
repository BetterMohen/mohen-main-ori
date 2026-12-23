package com.mohen.edu.main.svg;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import com.ebensz.util.Helper;
import com.ebensz.widget.inkBrowser.gvt.GraphicsNode;
import com.ebensz.widget.inkEditor.ColorManager;
import com.ebensz.widget.inkEditor.InkContext;
import com.ebensz.widget.inkEditor.OptionsManager;
import com.ebensz.widget.inkEditor.canvas.CanvasesListener;
import com.ebensz.widget.inkEditor.canvas.InkCanvas;
import com.ebensz.widget.inkEditor.canvas.ShapeCanvasPainter;
import com.ebensz.widget.inkEditor.selection.Selection;
import com.ebensz.widget.inkEditor.selection.SelectionChangedListener;
import com.ebensz.widget.inkEditor.selection.SelectionItem;
import com.ebensz.widget.inkEditor.shapes.ShapeToolkit;
import com.ebensz.widget.inkEditor.undoRedo.UndoRedoAction;
import com.ebensz.widget.inkEditor.undoRedo.UndoRedoActionList;
import com.ebensz.widget.svgBrowser.gvt.TextNode;
import com.mohen.edu.main.R;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class TextShape extends SelectableSingleShape {
    private static final float DEFAULT_TEXT_HEIGHT = 70.0f;
    private static final float DEFAULT_TEXT_WIDTH = 100.0f;
    private static final float DRAWING_MIN_DISTANCE = 8.0f;
    private static final int SELECTION_LEVEL_EDIT = 0;
    protected float firstPointX;
    protected float firstPointY;
    protected ShapeCanvasPainter ghostCanvasPainter;
    private ColorManager mColorManager;
    private InkCanvas mCurrentCanvas;
    private String mEditUndoRedoLabel;
    private OptionsManager mOptionsManager;
    private SelectionChangedListener mSelectionChangedListener;
    private boolean mShowTextEdit;
    private SvgTextEditor mTextEdit;
    private ScaleLayout mTextEditContainer;
    private GraphicsNode preSelectionNode;

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public int getLevelCount() {
        return 3;
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    protected boolean isOriginalShapeVisible(SelectionItem selectionItem) {
        return false;
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public boolean notifyDrawingAction(InkCanvas inkCanvas, MotionEvent motionEvent, int i) {
        return true;
    }

    public TextShape(InkContext inkContext) {
        super(inkContext);
        this.mShowTextEdit = false;
        this.preSelectionNode = null;
        this.shapeModuleId = "TextShape";
        this.mOptionsManager = inkContext.getOptionsManager();
        this.mColorManager = inkContext.getColorManager();
        inkContext.getCanvasManager().addCanvasesListener(new CanvasesListener() { // from class: com.mohen.edu.main.svg.TextShape.1
            @Override // com.ebensz.widget.inkEditor.canvas.CanvasesListener
            public void canvasChanged(InkCanvas inkCanvas, List<InkCanvas> list) {
                if (inkCanvas != TextShape.this.mCurrentCanvas) {
                    if (TextShape.this.mCurrentCanvas != null) {
                        try {
                            TextShape textShape = TextShape.this;
                            textShape.hideTextEditor(textShape.mCurrentCanvas);
                            TextShape.this.mCurrentCanvas.getSelection().removeSelectionChangedListener(TextShape.this.mSelectionChangedListener);
                        } catch (Exception unused) {
                        }
                    }
                    int size = list.size();
                    if (size < 2) {
                        TextShape.this.mCurrentCanvas = null;
                    }
                    if (inkCanvas != null) {
                        TextShape.this.mCurrentCanvas = inkCanvas;
                    } else if (size <= 1) {
                        TextShape.this.mCurrentCanvas = null;
                    } else {
                        TextShape.this.mCurrentCanvas = list.get(size - 2);
                    }
                    if (TextShape.this.mCurrentCanvas != null) {
                        TextShape.this.initSvgTextEditor();
                        TextShape textShape2 = TextShape.this;
                        textShape2.installSelectionChangedListener(textShape2.mCurrentCanvas);
                    }
                }
            }
        });
    }

    public void initSvgTextEditor() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mCurrentCanvas.getContext());
        this.mTextEdit = null;
        this.mTextEditContainer = null;
        ScaleLayout scaleLayout = (ScaleLayout) layoutInflaterFrom.inflate(R.layout.svg_text_editor, (ViewGroup) null);
        this.mTextEditContainer = scaleLayout;
        this.mTextEdit = (SvgTextEditor) scaleLayout.findViewById(R.id.text_editor);
        this.mTextEdit.addTextChangedListener(new TextWatcher() { // from class: com.mohen.edu.main.svg.TextShape.2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                TextShape textShape = TextShape.this;
                textShape.updateTextChange(textShape.mCurrentCanvas, TextShape.this.mTextEdit.getShapeNode());
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                TextShape.this.mTextEdit.tryChangeTextContentSize();
            }
        });
        this.mShowTextEdit = false;
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public boolean isElementTypeSupported(GraphicsNode graphicsNode) {
        return graphicsNode != null && graphicsNode.getNodeType() == 2;
    }

    public void insertText() {
        TextNode.TextContent textContentInitTextContent = initTextContent(findRectF());
        TextNode textNode = new TextNode();
        insertTextElement(this.mCurrentCanvas, textNode, textContentInitTextContent);
        Selection selection = this.mCurrentCanvas.getSelection();
        selection.setSelectionSubMode(1);
        selection.setSelectionLevel(0);
        selection.handleSelection((GraphicsNode) textNode, false, true);
        this.mCurrentCanvas.removePaintListener(this.ghostCanvasPainter);
        resetDrawing();
    }

    protected TextNode insertTextElement(final InkCanvas inkCanvas, final TextNode textNode, final TextNode.TextContent textContent) {
        if (textNode == null) {
            return null;
        }
        Runnable runnable = new Runnable() { // from class: com.mohen.edu.main.svg.TextShape.3
            @Override // java.lang.Runnable
            public void run() {
                inkCanvas.getSelection().clearSelection();
                textNode.mStatus = 1;
                textNode.setTextContent(textContent);
            }
        };
        Runnable runnable2 = new Runnable() { // from class: com.mohen.edu.main.svg.TextShape.4
            @Override // java.lang.Runnable
            public void run() {
                textNode.mStatus = 3;
            }
        };
        HashSet hashSet = new HashSet();
        hashSet.add(textNode);
        UndoRedoAction undoRedoAction = ShapeToolkit.getUndoRedoAction(this.mCreateUndoRedoLabel, runnable, runnable2, hashSet);
        UndoRedoActionList undoRedoActionList = new UndoRedoActionList(this.mCreateUndoRedoLabel, false);
        undoRedoActionList.add(undoRedoAction);
        inkCanvas.getUndoRedo().addActionList(undoRedoActionList, false);
        return textNode;
    }

    private RectF findRectF() {
        float f;
        try {
            RectF canvasRectF = this.mCurrentCanvas.mSvgEditor.getSVGBrowser().getCanvasRectF();
            RectF contentBounds = this.mCurrentCanvas.mSvgEditor.getSVGBrowser().getContentBounds();
            float fWidth = (canvasRectF.width() - DEFAULT_TEXT_WIDTH) / 2.0f;
            float fHeight = (canvasRectF.height() - DEFAULT_TEXT_HEIGHT) / 2.0f;
            if (contentBounds.top - canvasRectF.top > DEFAULT_TEXT_WIDTH) {
                fHeight = canvasRectF.top + 40.0f;
            } else if (canvasRectF.bottom - contentBounds.bottom > 85.0f) {
                fHeight = contentBounds.bottom + 15.0f;
            } else {
                if (contentBounds.left - canvasRectF.left > DEFAULT_TEXT_WIDTH) {
                    f = canvasRectF.left;
                } else if (canvasRectF.right - contentBounds.right > DEFAULT_TEXT_WIDTH) {
                    f = contentBounds.right;
                }
                fWidth = f + 15.0f;
            }
            return new RectF(fWidth, fHeight, fWidth + DEFAULT_TEXT_WIDTH, fHeight + DEFAULT_TEXT_HEIGHT);
        } catch (Exception unused) {
            return new RectF(20.0f, 20.0f, DEFAULT_TEXT_WIDTH, DEFAULT_TEXT_HEIGHT);
        }
    }

    private void initDrawingPainter() {
        if (this.ghostCanvasPainter == null) {
            ShapeCanvasPainter shapeCanvasPainter = new ShapeCanvasPainter();
            this.ghostCanvasPainter = shapeCanvasPainter;
            shapeCanvasPainter.getPaint().setPathEffect(Selection.ZONE_GHOST_PATH_EFFECT);
            this.ghostCanvasPainter.setShape(Selection.ZONE_GHOST_SHAPE, 0.0f, 0.0f, 10.0f, 10.0f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0083  */
    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public void showAction(InkCanvas inkCanvas, int i, HashSet<GraphicsNode> hashSet, SelectionItem selectionItem, PointF pointF, PointF pointF2) {
        Matrix matrix;
        GraphicsNode next = hashSet.iterator().next();
        boolean z = true;
        if (!this.mInActionMovie) {
            inkCanvas.invalidate(next.getGeometryBounds());
            this.isTranslate = false;
            initActionsPainter(hashSet);
            this.mActionsPainter.setViewTransform(inkCanvas.mViewMatrix);
            inkCanvas.addLayerPaintListener(2, this.mActionsPainter);
            this.mInActionMovie = true;
            if (!isOriginalShapeVisible(selectionItem)) {
                inkCanvas.getSvgBrowser().showShapeNode(next, false);
            }
        }
        Matrix resizeTransform = null;
        if (selectionItem == null) {
            matrix = new Matrix();
            matrix.setTranslate(pointF2.x - pointF.x, pointF2.y - pointF.y);
        } else {
            int i2 = selectionItem.mPosition;
            if (i2 == 4) {
                matrix = new Matrix();
                matrix.setTranslate(pointF2.x - pointF.x, pointF2.y - pointF.y);
            } else {
                if (i2 == 5) {
                    resizeTransform = getResizeTransform(next, selectionItem, pointF, pointF2);
                    matrix = null;
                } else {
                    matrix = i2 != 6 ? null : getRotationTransform(inkCanvas, next, pointF, pointF2);
                }
                this.mTextEdit.transform(resizeTransform);
                if (resizeTransform == null) {
                    resizeTransform = matrix;
                }
                this.mActionsPainter.setTransform(resizeTransform, z);
                if (selectionItem == null && selectionItem.mPosition == 6) {
                    PointF southWestPointF = this.mActionsPainter.getSouthWestPointF();
                    selectionItem.setPoint(southWestPointF.x, southWestPointF.y);
                    return;
                }
            }
        }
        z = false;
        this.mTextEdit.transform(resizeTransform);
        if (resizeTransform == null) {
            resizeTransform = matrix;
        }
        this.mActionsPainter.setTransform(resizeTransform, z);
        if (selectionItem == null) {
        }
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public void showTranslateAction(InkCanvas inkCanvas, HashSet<GraphicsNode> hashSet, PointF pointF, PointF pointF2) {
        showAction(inkCanvas, 0, hashSet, null, pointF, pointF2);
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public UndoRedoAction validateAction(InkCanvas inkCanvas, int i, HashSet<GraphicsNode> hashSet, SelectionItem selectionItem, PointF pointF, PointF pointF2) {
        Matrix matrix;
        boolean z;
        TextNode textNode = (TextNode) hashSet.iterator().next();
        inkCanvas.invalidate(textNode.getGeometryBounds());
        if (this.mInActionMovie) {
            this.mInActionMovie = false;
            inkCanvas.removePaintListener(this.mActionsPainter);
            this.mActionsPainter.setShape(null);
            inkCanvas.getSvgBrowser().showShapeNode(textNode, true);
        }
        if (selectionItem == null) {
            matrix = new Matrix();
            matrix.setTranslate(pointF2.x - pointF.x, pointF2.y - pointF.y);
            z = false;
        } else {
            int i2 = selectionItem.mPosition;
            if (i2 == 4) {
                matrix = new Matrix();
                matrix.setTranslate(pointF2.x - pointF.x, pointF2.y - pointF.y);
            } else if (i2 == 5) {
                getResizeTransform(textNode, selectionItem, pointF, pointF2);
                matrix = null;
            } else if (i2 != 6) {
                z = false;
                matrix = null;
            } else {
                matrix = getRotationTransform(inkCanvas, textNode, pointF, pointF2);
            }
            z = true;
        }
        if (this.mTextEdit != null && this.mShowTextEdit) {
            onHideTextEditor(inkCanvas);
            this.mTextEdit.setShapeNode(null);
            inkCanvas.removeView(this.mTextEditContainer);
            this.mTextEdit.clearFocus();
            this.mShowTextEdit = false;
        }
        return updateTextTransform(textNode, !z, matrix);
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public UndoRedoAction validateTranslateAction(InkCanvas inkCanvas, HashSet<GraphicsNode> hashSet, PointF pointF, PointF pointF2) {
        return validateAction(inkCanvas, 0, hashSet, null, pointF, pointF2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void installSelectionChangedListener(InkCanvas inkCanvas) {
        if (this.mSelectionChangedListener == null) {
            this.mSelectionChangedListener = new SelectionChangedListener() { // from class: com.mohen.edu.main.svg.TextShape.5
                @Override // com.ebensz.widget.inkEditor.selection.SelectionChangedListener
                public void selectionChanged(HashSet<GraphicsNode> hashSet) {
                    if (TextShape.this.mCurrentCanvas.getSelection().mSelectionLevel == 0 && hashSet.size() == 1 && TextShape.this.isElementTypeSupported(hashSet.iterator().next())) {
                        if (TextShape.this.preSelectionNode != null && TextShape.this.preSelectionNode != hashSet.iterator().next()) {
                            TextShape textShape = TextShape.this;
                            textShape.hideTextEditor(textShape.mCurrentCanvas);
                        }
                        TextShape.this.preSelectionNode = hashSet.iterator().next();
                        TextShape textShape2 = TextShape.this;
                        textShape2.showTextEditor(textShape2.mCurrentCanvas, TextShape.this.preSelectionNode);
                        return;
                    }
                    TextShape textShape3 = TextShape.this;
                    textShape3.hideTextEditor(textShape3.mCurrentCanvas);
                }
            };
        }
        inkCanvas.getSelection().addSelectionChangedListener(this.mSelectionChangedListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTextEditor(InkCanvas inkCanvas, GraphicsNode graphicsNode) {
        SvgTextEditor svgTextEditor = this.mTextEdit;
        if (svgTextEditor == null) {
            initSvgTextEditor();
        } else if (this.mShowTextEdit && svgTextEditor.getShapeNode() == graphicsNode) {
            return;
        }
        if (!this.mShowTextEdit) {
            inkCanvas.addView(this.mTextEditContainer);
            this.mShowTextEdit = true;
        } else {
            onHideTextEditor(inkCanvas);
        }
        inkCanvas.getSvgBrowser().showShapeNode(graphicsNode, false);
        this.mTextEditContainer.setElementTransform(graphicsNode.getGlobalTransform(false));
        this.mTextEditContainer.setViewTransform(inkCanvas.mViewMatrix);
        this.mTextEdit.setShapeNode((TextNode) graphicsNode);
        this.mTextEdit.requestFocus();
        InputMethodManager inputMethodManager = (InputMethodManager) inkCanvas.getContext().getSystemService("input_method");
        if (inputMethodManager.showSoftInput(this.mTextEdit, 0)) {
            return;
        }
        inputMethodManager.toggleSoftInputFromWindow(this.mTextEdit.getWindowToken(), 2, 0);
    }

    private void onHideTextEditor(InkCanvas inkCanvas) {
        inkCanvas.getSvgBrowser().showShapeNode(this.mTextEdit.getShapeNode(), true);
        if (this.mTextEdit.isModified()) {
            updateTextChange(inkCanvas, this.mTextEdit.getShapeNode());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideTextEditor(InkCanvas inkCanvas) {
        if (this.mTextEdit == null || !this.mShowTextEdit) {
            return;
        }
        onHideTextEditor(inkCanvas);
        ((InputMethodManager) inkCanvas.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.mTextEdit.getWindowToken(), 0);
        this.mTextEdit.setShapeNode(null);
        inkCanvas.removeView(this.mTextEditContainer);
        this.mTextEdit.clearFocus();
        this.mShowTextEdit = false;
    }

    private TextNode.TextContent initTextContent(RectF rectF) {
        TextNode.TextContent textContent = new TextNode.TextContent();
        textContent.setEditArea(rectF);
        textContent.mContent = "";
        textContent.mLinesStart = new int[0];
        textContent.mLinesLeftBottom = new float[0];
        textContent.mFontSize = this.mOptionsManager.getTextSize();
        textContent.mFontStyle = this.mOptionsManager.getTextStyle();
        textContent.mSpacingMult = 1.0f;
        textContent.mSpacingAdd = 0.0f;
        return textContent;
    }

    private UndoRedoAction updateTextTransform(final TextNode textNode, boolean z, Matrix matrix) {
        Matrix transform = textNode.getTransform();
        if (transform == null) {
            transform = new Matrix();
        }
        final Matrix matrix2 = new Matrix(transform);
        final Matrix matrix3 = new Matrix(matrix2);
        if (matrix != null) {
            matrix3.postConcat(matrix);
        }
        Runnable runnable = new Runnable() { // from class: com.mohen.edu.main.svg.TextShape.6
            @Override // java.lang.Runnable
            public void run() {
                textNode.setTransform(matrix3);
                textNode.mStatus = 5;
            }
        };
        Runnable runnable2 = new Runnable() { // from class: com.mohen.edu.main.svg.TextShape.7
            @Override // java.lang.Runnable
            public void run() {
                textNode.setTransform(matrix2);
                textNode.mStatus = 5;
            }
        };
        HashSet hashSet = new HashSet();
        hashSet.add(textNode);
        return ShapeToolkit.getUndoRedoAction(this.mEditUndoRedoLabel, runnable, runnable2, hashSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTextChange(InkCanvas inkCanvas, final TextNode textNode) {
        if (textNode != null) {
            final TextNode.TextContent textContent = textNode.getTextContent();
            final TextNode.TextContent textContent2 = new TextNode.TextContent();
            this.mTextEdit.getTextContent(textContent2);
            this.mTextEdit.setModified(false);
            if (textContent2.mContent != null) {
                final Path shape = textNode.getShape();
                if (shape != null) {
                    shape = new Path(shape);
                }
                final Path textOutline = this.mTextEdit.getTextOutline();
                Runnable runnable = new Runnable() { // from class: com.mohen.edu.main.svg.TextShape.8
                    @Override // java.lang.Runnable
                    public void run() {
                        textNode.setShape(textOutline);
                        textNode.setTextContent(textContent2);
                        textNode.mStatus = 5;
                    }
                };
                Runnable runnable2 = new Runnable() { // from class: com.mohen.edu.main.svg.TextShape.9
                    @Override // java.lang.Runnable
                    public void run() {
                        Path path = shape;
                        if (path != null) {
                            textNode.setShape(path);
                        }
                        textNode.setTextContent(textContent);
                        textNode.mStatus = 5;
                    }
                };
                HashSet hashSet = new HashSet();
                hashSet.add(textNode);
                UndoRedoAction undoRedoAction = ShapeToolkit.getUndoRedoAction(this.mCreateUndoRedoLabel, runnable, runnable2, hashSet);
                UndoRedoActionList undoRedoActionList = new UndoRedoActionList(this.mCreateUndoRedoLabel, false);
                undoRedoActionList.add(undoRedoAction);
                inkCanvas.getUndoRedo().addActionList(undoRedoActionList, false);
            }
        }
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    protected Matrix getResizeTransform(GraphicsNode graphicsNode, SelectionItem selectionItem, PointF pointF, PointF pointF2) {
        RectF primitiveBounds = graphicsNode.getPrimitiveBounds();
        Matrix transform = graphicsNode.getTransform();
        PointF pointF3 = new PointF(primitiveBounds.left, primitiveBounds.top);
        PointF pointF4 = new PointF(primitiveBounds.right, primitiveBounds.top);
        PointF pointF5 = new PointF(primitiveBounds.left, primitiveBounds.bottom);
        PointF pointF6 = new PointF(primitiveBounds.right, primitiveBounds.bottom);
        float f = pointF3.x;
        float f2 = pointF3.y;
        if (transform != null) {
            Helper.transform(transform, pointF3, pointF3);
            Helper.transform(transform, pointF4, pointF4);
            Helper.transform(transform, pointF5, pointF5);
            Helper.transform(transform, pointF6, pointF6);
        }
        PointF pointF7 = new PointF();
        pointF7.x = (pointF6.x + pointF2.x) - pointF.x;
        pointF7.y = (pointF6.y + pointF2.y) - pointF.y;
        return getResizeTransform(f, f2, pointF3, pointF5, pointF6, pointF4, pointF7);
    }

    private Matrix getResizeTransform(float f, float f2, PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4, PointF pointF5) {
        float fSqrt = (float) Math.sqrt(((pointF.x - pointF4.x) * (pointF.x - pointF4.x)) + ((pointF.y - pointF4.y) * (pointF.y - pointF4.y)));
        float fSqrt2 = (float) Math.sqrt(((pointF.x - pointF2.x) * (pointF.x - pointF2.x)) + ((pointF.y - pointF2.y) * (pointF.y - pointF2.y)));
        if (fSqrt < 1.0f || fSqrt2 < 1.0f) {
            return null;
        }
        double dSqrt = Math.sqrt(((pointF5.x - pointF.x) * (pointF5.x - pointF.x)) + ((pointF5.y - pointF.y) * (pointF5.y - pointF.y)));
        double dComputeYDegree = computeYDegree(pointF, pointF5);
        double dComputeYDegree2 = computeYDegree(pointF, pointF2);
        double dComputeYDegree3 = computeYDegree(pointF, pointF4);
        if (dComputeYDegree2 < dComputeYDegree3) {
            if (dComputeYDegree >= dComputeYDegree3 || dComputeYDegree <= dComputeYDegree2) {
                double d = ((6.283185307179586d - (dComputeYDegree3 - dComputeYDegree2)) / 2.0d) + dComputeYDegree3;
                dComputeYDegree = (d <= 6.283185307179586d ? dComputeYDegree >= d || dComputeYDegree <= dComputeYDegree3 : dComputeYDegree > d - 6.283185307179586d) ? 0.031415926535897934d + dComputeYDegree2 : dComputeYDegree3 - 0.031415926535897934d;
            }
        } else if (dComputeYDegree3 < dComputeYDegree2 && dComputeYDegree >= dComputeYDegree3 && dComputeYDegree <= dComputeYDegree2) {
            dComputeYDegree = dComputeYDegree > ((dComputeYDegree2 - dComputeYDegree3) / 2.0d) + dComputeYDegree3 ? dComputeYDegree2 + 0.031415926535897934d : dComputeYDegree3 - 0.031415926535897934d;
        }
        double d2 = dComputeYDegree - dComputeYDegree2;
        double d3 = dComputeYDegree3 - dComputeYDegree;
        double dSin = (Math.sin(d2) * Math.cos(d3)) + (Math.sin(d3) * Math.cos(d2));
        float fSin = (float) ((Math.sin(d2) * dSqrt) / dSin);
        float fSin2 = ((float) ((dSqrt * Math.sin(d3)) / dSin)) / fSqrt2;
        Matrix matrix = new Matrix();
        matrix.setScale(fSin / fSqrt, fSin2, f, f2);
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
}
