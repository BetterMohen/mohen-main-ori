package com.mohen.edu.main.svg;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import com.ebensz.widget.inkBrowser.gvt.GraphicsNode;
import com.ebensz.widget.inkBrowser.gvt.ShapeNode;
import com.ebensz.widget.inkEditor.ColorManager;
import com.ebensz.widget.inkEditor.EditorToolkit;
import com.ebensz.widget.inkEditor.InkContext;
import com.ebensz.widget.inkEditor.OptionsManager;
import com.ebensz.widget.inkEditor.canvas.InkCanvas;
import com.ebensz.widget.inkEditor.canvas.ShapeCanvasPainter;
import com.ebensz.widget.inkEditor.selection.SelectionItem;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class FigureShape extends SelectableSingleShape {
    private static final float DRAWING_MIN_DISTANCE = 8.0f;
    protected float firstPointX;
    protected float firstPointY;
    protected DefaultDrawingPainter ghostCanvasPainter;
    private boolean mDrawing;
    private Path mDrawingShape;
    private Matrix mShapeMatrix;
    private boolean mSquareMode;
    private Paint.Style mStyle;
    private RectF mTemplateRect;
    private Path mTemplateShape;

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    protected boolean isOriginalShapeVisible(SelectionItem selectionItem) {
        return false;
    }

    public FigureShape(InkContext inkContext) {
        super(inkContext);
        this.mShapeMatrix = new Matrix();
        this.mDrawingShape = new Path();
        this.mDrawing = false;
        this.mStyle = Paint.Style.STROKE;
        this.mSquareMode = false;
        this.mTemplateRect = new RectF(0.0f, 0.0f, 32.0f, 32.0f);
        Path path = new Path();
        this.mTemplateShape = path;
        path.addRect(this.mTemplateRect, Path.Direction.CW);
        this.shapeModuleId = "FigureShape";
    }

    public void setShape(Path path, RectF rectF, Paint.Style style, boolean z) {
        this.mTemplateShape.set(path);
        this.mTemplateRect.set(rectF);
        this.mSquareMode = z;
        this.mStyle = style;
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public boolean isElementTypeSupported(GraphicsNode graphicsNode) {
        return graphicsNode != null && graphicsNode.getNodeType() == 1;
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public boolean notifyDrawingAction(InkCanvas inkCanvas, MotionEvent motionEvent, int i) {
        float x;
        float y;
        RectF computedRectangle;
        RectF computedRectangle2;
        if (motionEvent != null) {
            x = motionEvent.getX();
            y = motionEvent.getY();
        } else {
            x = 0.0f;
            y = 0.0f;
        }
        if (i == 0) {
            this.firstPointX = x;
            this.firstPointY = y;
            this.mDrawing = false;
        } else if (i == 1) {
            if (this.mDrawing) {
                if (isSquareMode()) {
                    computedRectangle = EditorToolkit.getComputedSquare(this.firstPointX, this.firstPointY, x, y);
                } else {
                    computedRectangle = EditorToolkit.getComputedRectangle(this.firstPointX, this.firstPointY, x, y);
                }
                inkCanvas.mInvertMatrix.mapRect(computedRectangle);
                this.mShapeMatrix.setRectToRect(this.mTemplateRect, computedRectangle, Matrix.ScaleToFit.FILL);
                this.mTemplateShape.transform(this.mShapeMatrix, this.mDrawingShape);
                ShapeNode shapeNode = new ShapeNode(this.mDrawingShape);
                shapeNode.setStrokeColor(this.ghostCanvasPainter.getColor());
                shapeNode.setStrokeWidth(this.ghostCanvasPainter.getStrokeWidth());
                shapeNode.setStyle(this.mStyle);
                insertShapeElement(inkCanvas, shapeNode);
                inkCanvas.removePaintListener(this.ghostCanvasPainter);
                resetDrawing();
            }
        } else if (i == 2 && (this.mDrawing || Math.abs(x - this.firstPointX) >= 8.0f || Math.abs(y - this.firstPointY) >= 8.0f)) {
            if (!this.mDrawing) {
                initDrawingPainter();
                inkCanvas.addLayerPaintListener(2, this.ghostCanvasPainter);
                this.mDrawing = true;
            }
            if (isSquareMode()) {
                computedRectangle2 = EditorToolkit.getComputedSquare(this.firstPointX, this.firstPointY, motionEvent.getX(), motionEvent.getY());
            } else {
                computedRectangle2 = EditorToolkit.getComputedRectangle(this.firstPointX, this.firstPointY, motionEvent.getX(), motionEvent.getY());
            }
            this.ghostCanvasPainter.setShapeBounds(computedRectangle2);
        }
        return true;
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    protected void initActionsPainter(HashSet<GraphicsNode> hashSet) {
        if (this.mActionsPainter == null) {
            this.mActionsPainter = new ShapeCanvasPainter();
        }
        ShapeNode shapeNode = (ShapeNode) hashSet.iterator().next();
        Path outline = getOutline(shapeNode);
        outline.computeBounds(this.mOutlineBounds, true);
        this.mActionsPainter.setShape(outline, this.mOutlineBounds);
        this.mActionsPainter.setPosition(this.mOutlineBounds.left, this.mOutlineBounds.top);
        this.mActionsPainter.setColor(shapeNode.getStrokeColor());
        this.mActionsPainter.setStrokeWidth(shapeNode.getStrokeWidth());
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    protected boolean isSquareMode() {
        return this.mSquareMode;
    }

    private void initDrawingPainter() {
        if (this.ghostCanvasPainter == null) {
            DefaultDrawingPainter defaultDrawingPainter = new DefaultDrawingPainter();
            this.ghostCanvasPainter = defaultDrawingPainter;
            defaultDrawingPainter.setShape(this.mTemplateShape, this.mTemplateRect);
        }
        this.ghostCanvasPainter.init(this.mEditor);
    }

    public static class DefaultDrawingPainter extends ShapeCanvasPainter {
        private ColorManager mColorManager;
        private OptionsManager mOptionsManager;

        public void init(InkContext inkContext) {
            if (this.mColorManager == null) {
                this.mColorManager = inkContext.getColorManager();
            }
            if (this.mOptionsManager == null) {
                this.mOptionsManager = inkContext.getOptionsManager();
            }
            setColor(this.mColorManager.getCurrentColor());
            setStrokeWidth(this.mOptionsManager.getShapeWidth());
        }
    }
}
