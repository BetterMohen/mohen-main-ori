package com.ebensz.widget.inkEditor.shapes;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Stroke;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import com.ebensz.widget.SVGActivity;
import com.ebensz.widget.inkBrowser.gvt.GraphicsNode;
import com.ebensz.widget.inkBrowser.gvt.StrokeNode;
import com.ebensz.widget.inkEditor.ColorManager;
import com.ebensz.widget.inkEditor.InkContext;
import com.ebensz.widget.inkEditor.OptionsManager;
import com.ebensz.widget.inkEditor.canvas.InkCanvas;
import com.ebensz.widget.inkEditor.selection.SelectionItem;
import java.util.HashSet;
import junit.framework.Assert;

/* JADX INFO: loaded from: classes.dex */
public final class StrokeShape extends AbstractShape {
    private int mColor;
    private ColorManager mColorManager;
    private OptionsManager mOptionsManager;
    protected Stroke mStroke;
    private Paint mStrokePaint;
    protected StrokePainter mStrokePainter;
    private Path mStrokePath;
    private float mStrokeWidth;

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public int getLevelCount() {
        return 0;
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public HashSet<SelectionItem> getSelectionItems(InkCanvas inkCanvas, HashSet<GraphicsNode> hashSet, int i) {
        return null;
    }

    public StrokeShape(InkContext inkContext) {
        super(inkContext);
        this.mStroke = new Stroke();
        this.mStrokePath = new Path();
        this.shapeModuleId = "StrokeShape";
        this.mColorManager = inkContext.getColorManager();
        this.mOptionsManager = inkContext.getOptionsManager();
        Paint paint = new Paint(1);
        this.mStrokePaint = paint;
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public boolean isElementTypeSupported(GraphicsNode graphicsNode) {
        return graphicsNode != null && graphicsNode.getNodeType() == 0;
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public boolean notifyDrawingAction(InkCanvas inkCanvas, MotionEvent motionEvent, int i) {
        StrokePainter strokePainter = this.mStrokePainter;
        if (i == 0) {
            if (strokePainter == null) {
                strokePainter = new StrokePainter(this, null);
                this.mStrokePainter = strokePainter;
            }
            strokePainter.init(inkCanvas);
            strokePainter.addPoint(motionEvent.getX(), motionEvent.getY(), motionEvent.getPressure(), true);
        } else if (i != 1) {
            if (i == 2 && strokePainter != null && strokePainter.mValid) {
                int historySize = motionEvent.getHistorySize();
                for (int i2 = 0; i2 < historySize; i2++) {
                    strokePainter.addPoint(motionEvent.getHistoricalX(i2), motionEvent.getHistoricalY(i2), motionEvent.getHistoricalPressure(i2), false);
                }
                strokePainter.addPoint(motionEvent.getX(), motionEvent.getY(), motionEvent.getPressure(), false);
                inkCanvas.mCanvasView.invalidate(strokePainter.getDirtyRegion());
            }
        } else if (strokePainter != null && strokePainter.mValid) {
            this.mStroke.getPath(this.mStrokePath);
            if (!this.mStrokePath.isEmpty()) {
                StrokeNode strokeNode = new StrokeNode(this.mStrokePath);
                strokeNode.setTransform(inkCanvas.mInvertMatrix);
                strokeNode.setStrokeWidth(this.mStrokeWidth);
                strokeNode.setStrokeColor(this.mColor);
                strokeNode.setStrokeData(this.mStroke.getStrokeData(), true);
                insertShapeElement(inkCanvas, strokeNode);
            }
            return strokePainter.reset();
        }
        return true;
    }

    private final class StrokePainter extends Drawable {
        static final float MIN_MOVE = 1.0f;
        private float lastX;
        private float lastY;
        private InkCanvas mCanvas;
        private RectF mDirtyRegion;
        private SVGActivity mSvgActivity;
        private Rect mTempRect;
        private RectF mTempRectF;
        private boolean mValid;

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        private StrokePainter() {
            this.mValid = false;
            this.mDirtyRegion = new RectF();
            this.mTempRectF = new RectF();
            this.mTempRect = new Rect();
        }

        /* synthetic */ StrokePainter(StrokeShape strokeShape, StrokePainter strokePainter) {
            this();
        }

        public void init(InkCanvas inkCanvas) {
            Paint paint = StrokeShape.this.mStrokePaint;
            int currentColor = StrokeShape.this.mColorManager.getCurrentColor();
            StrokeShape.this.mColor = currentColor;
            paint.setColor(currentColor);
            float srokeWidth = StrokeShape.this.mOptionsManager.getSrokeWidth();
            StrokeShape.this.mStrokeWidth = srokeWidth;
            StrokeShape.this.mStroke.setWidth(srokeWidth * inkCanvas.mScaleX);
            this.mCanvas = inkCanvas;
            this.mValid = true;
            inkCanvas.addLayerPaintListener(2, this);
            try {
                SVGActivity sVGActivity = (SVGActivity) inkCanvas.mActivity;
                this.mSvgActivity = sVGActivity;
                sVGActivity.setOnTouchListener(inkCanvas.mCanvasView, inkCanvas.getSelection().selectionListener);
            } catch (Exception unused) {
                this.mSvgActivity = null;
            }
        }

        public boolean reset() {
            boolean z;
            computeBounds();
            SVGActivity sVGActivity = this.mSvgActivity;
            if (sVGActivity != null) {
                sVGActivity.setOnTouchListener(null, null);
                this.mSvgActivity = null;
                z = false;
            } else {
                z = true;
            }
            this.mValid = false;
            StrokeShape.this.mStroke.rewind();
            this.mCanvas.removePaintListener(2, this);
            setBounds(0, 0, 0, 0);
            this.mCanvas = null;
            return z;
        }

        private void computeBounds() {
            RectF rectF = this.mTempRectF;
            StrokeShape.this.mStroke.getPath(StrokeShape.this.mStrokePath);
            StrokeShape.this.mStrokePath.computeBounds(rectF, true);
            rectF.inset(-1.0f, -1.0f);
            rectF.roundOut(this.mTempRect);
            setBounds(this.mTempRect);
        }

        public void addPoint(float f, float f2, float f3, boolean z) {
            if (z) {
                this.mDirtyRegion.set(f, f2, f, f2);
                StrokeShape.this.mStroke.moveTo(f, f2, f3);
            } else {
                float f4 = f - this.lastX;
                float f5 = f2 - this.lastY;
                if (f4 < 1.0f && f4 > -1.0f && f5 < 1.0f && f5 > -1.0f) {
                    return;
                }
                this.mDirtyRegion.union(f, f2);
                StrokeShape.this.mStroke.lineTo(f, f2, f3);
            }
            this.lastX = f;
            this.lastY = f2;
        }

        public Rect getDirtyRegion() {
            RectF rectF = this.mDirtyRegion;
            Rect rect = this.mTempRect;
            float f = (-StrokeShape.this.mStrokeWidth) - 1.0f;
            rectF.inset(f, f);
            rectF.roundOut(rect);
            RectF rectF2 = this.mDirtyRegion;
            float f2 = this.lastX;
            float f3 = this.lastY;
            rectF2.set(f2, f3, f2, f3);
            return rect;
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            StrokeShape.this.mStroke.getPath(StrokeShape.this.mStrokePath);
            canvas.drawPath(StrokeShape.this.mStrokePath, StrokeShape.this.mStrokePaint);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            StrokeShape.this.mStrokePaint.setAlpha(i);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            StrokeShape.this.mStrokePaint.setColorFilter(colorFilter);
        }
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public void showTranslateAction(InkCanvas inkCanvas, HashSet<GraphicsNode> hashSet, PointF pointF, PointF pointF2) {
        Assert.assertTrue(false);
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    public Path getOutline(GraphicsNode graphicsNode) {
        Assert.assertTrue(false);
        return null;
    }

    @Override // com.ebensz.widget.inkEditor.shapes.AbstractShape
    protected void initActionsPainter(HashSet<GraphicsNode> hashSet) {
        Assert.assertTrue(false);
    }
}
