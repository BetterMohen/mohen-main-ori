package com.ebensz.widget.inkEditor.canvas;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import com.ebensz.util.SwingUtilities;
import com.ebensz.widget.InkEditor;
import com.ebensz.widget.inkBrowser.InkBrowser;
import com.ebensz.widget.inkBrowser.gvt.GraphicsNode;
import com.ebensz.widget.inkBrowser.isf.Strokes;
import com.ebensz.widget.inkEditor.selection.Selection;
import com.ebensz.widget.inkEditor.selection.SelectionListener;
import com.ebensz.widget.inkEditor.shapes.ShapeToolkit;
import com.ebensz.widget.inkEditor.undoRedo.UndoRedo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class InkCanvas {
    public static final int BOTTOM_LAYER = 0;
    public static final int DRAW_LAYER = 2;
    public static final int SELECTION_LAYER = 1;
    public static final int TOP_LAYER = 3;
    protected static int[] layers = {0, 1, 2, 3};
    public Activity mActivity;
    protected CanvasManager mCanvasManager;
    public CanvasView mCanvasView;
    protected InkBrowser mInkBrowser;
    public float mScaleX;
    public float mScaleY;
    public InkEditor mSvgEditor;
    private ArrayList<Drawable>[] paintListeners;
    protected Selection selection;
    public Matrix mViewMatrix = new Matrix();
    public Matrix mInvertMatrix = new Matrix();
    public boolean mCache = false;
    private boolean modified = false;
    protected UndoRedo undoRedo = new UndoRedo(this);
    private PointF mTmPointF = new PointF();
    private Drawable svgPicture = new Drawable() { // from class: com.ebensz.widget.inkEditor.canvas.InkCanvas.1
        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (InkCanvas.this.mInkBrowser != null) {
                InkCanvas.this.mInkBrowser.draw(canvas);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return InkCanvas.this.mInkBrowser != null && InkCanvas.this.mInkBrowser.isOpaque() ? -1 : -3;
        }
    };

    public InkCanvas(InkEditor inkEditor) {
        this.mSvgEditor = inkEditor;
        this.mActivity = inkEditor.mActivity;
        this.mCanvasView = inkEditor.mCanvasView;
        CanvasManager canvasManager = inkEditor.getCanvasManager();
        this.mCanvasManager = canvasManager;
        canvasManager.addSVGCanvas(this);
        ArrayList<Drawable>[] arrayListArr = new ArrayList[layers.length];
        this.paintListeners = arrayListArr;
        arrayListArr[0] = new ArrayList<>();
        this.paintListeners[1] = new ArrayList<>();
        this.paintListeners[2] = new ArrayList<>();
        this.paintListeners[3] = new ArrayList<>();
    }

    public void init() {
        this.selection = new Selection(this);
        this.mCanvasManager.setCurrentCanvas(this);
        this.mSvgEditor.setBackgroundDrawable(this.svgPicture);
    }

    public void reset() {
        onCanvasSizeChanged();
        this.mCanvasManager.canvasContentChanged();
        this.undoRedo.reset();
        this.selection.clearSelection();
    }

    public void parse(byte[] bArr) {
        getSvgBrowser().parse(bArr);
        reset();
    }

    public void setStrokes(Strokes[] strokesArr) {
        getSvgBrowser().setStrokes(strokesArr);
        reset();
    }

    public void dispose() {
        this.mCanvasManager.removeSVGCanvas(this);
        this.undoRedo.dispose();
        InkBrowser inkBrowser = this.mInkBrowser;
        if (inkBrowser != null) {
            inkBrowser.dispose();
            this.mInkBrowser = null;
        }
        this.mActivity = null;
        this.mCanvasView = null;
        this.mSvgEditor = null;
        this.undoRedo = null;
    }

    public void setCanvasSize(int i, int i2) {
        if (getSvgBrowser() != null) {
            getSvgBrowser().setCanvasSize(i, i2);
            onCanvasSizeChanged();
            this.selection.refreshSelection(false);
        }
        this.mCanvasManager.canvasSizeChanged();
    }

    public void paintComponent(Canvas canvas) {
        int length = layers.length;
        for (int i = 0; i < length; i++) {
            Iterator<Drawable> it = this.paintListeners[i].iterator();
            while (it.hasNext()) {
                it.next().draw(canvas);
            }
        }
    }

    public UndoRedo getUndoRedo() {
        return this.undoRedo;
    }

    public Selection getSelection() {
        return this.selection;
    }

    public InkBrowser getSvgBrowser() {
        if (this.mInkBrowser == null && !this.mCache) {
            InkBrowser inkBrowser = new InkBrowser();
            this.mInkBrowser = inkBrowser;
            inkBrowser.init();
        }
        return this.mInkBrowser;
    }

    public void setSvgBrowser(InkBrowser inkBrowser) {
        this.mInkBrowser = inkBrowser;
        this.selection.clearSelection();
        this.undoRedo.reset();
        if (inkBrowser != null) {
            inkBrowser.setCanvasSize(this.mSvgEditor.getWidth(), this.mSvgEditor.getHeight());
            onCanvasSizeChanged();
        }
    }

    public Context getContext() {
        return this.mSvgEditor.getContext();
    }

    public boolean isModified() {
        return this.modified;
    }

    public void setModified(boolean z) {
        this.modified = z;
    }

    public void setOnTouchListener(SelectionListener selectionListener) {
        this.mSvgEditor.setOnTouchListener(selectionListener);
    }

    public void addView(View view, RectF rectF) {
        Rect rect = new Rect();
        rectF.round(rect);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(rect.width(), rect.height(), 51);
        layoutParams.leftMargin = rect.left;
        layoutParams.topMargin = rect.top;
        this.mSvgEditor.addView(view, layoutParams);
    }

    public void addView(View view) {
        this.mSvgEditor.addView(view);
    }

    public void removeView(View view) {
        this.mSvgEditor.removeView(view);
    }

    public void addLayerPaintListener(int i, Drawable drawable) {
        if (drawable != null) {
            ArrayList<Drawable> arrayList = this.paintListeners[i];
            if (arrayList != null && !arrayList.contains(drawable)) {
                arrayList.add(drawable);
                drawable.setCallback(this.mCanvasView);
            }
            drawable.invalidateSelf();
        }
    }

    public void removePaintListener(Drawable drawable) {
        if (drawable != null) {
            drawable.invalidateSelf();
            drawable.setCallback(null);
            try {
                this.paintListeners[0].remove(drawable);
                this.paintListeners[1].remove(drawable);
                this.paintListeners[2].remove(drawable);
                this.paintListeners[3].remove(drawable);
            } catch (Exception unused) {
            }
        }
    }

    public void removePaintListener(int i, Drawable drawable) {
        if (drawable != null) {
            drawable.invalidateSelf();
            drawable.setCallback(null);
            try {
                this.paintListeners[i].remove(drawable);
            } catch (Exception unused) {
            }
        }
    }

    public void doRepaint(RectF rectF) {
        if (rectF == null) {
            if (SwingUtilities.isEventDispatchThread()) {
                this.mSvgEditor.invalidate();
                return;
            } else {
                this.mSvgEditor.postInvalidate();
                return;
            }
        }
        Rect rect = new Rect();
        rectF.roundOut(rect);
        if (SwingUtilities.isEventDispatchThread()) {
            this.mSvgEditor.invalidate(rect);
        } else {
            this.mSvgEditor.postInvalidate(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    public void invalidate(RectF rectF) {
        if (rectF == null) {
            this.mSvgEditor.invalidate();
            return;
        }
        Rect rect = new Rect();
        rectF.roundOut(rect);
        this.mSvgEditor.invalidate(rect);
    }

    public void enqueue(final Runnable runnable, final Set<GraphicsNode> set, boolean z) {
        if (runnable != null) {
            boolean zIsEventDispatchThread = SwingUtilities.isEventDispatchThread();
            if (z && !zIsEventDispatchThread) {
                SwingUtilities.invokeLater(new Runnable() { // from class: com.ebensz.widget.inkEditor.canvas.InkCanvas.2
                    @Override // java.lang.Runnable
                    public void run() {
                        InkCanvas inkCanvas = InkCanvas.this;
                        inkCanvas.invalidate(inkCanvas.enqueue(runnable, set));
                    }
                });
            } else if (zIsEventDispatchThread) {
                invalidate(enqueue(runnable, set));
            } else {
                doRepaint(enqueue(runnable, set));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF enqueue(Runnable runnable, Set<GraphicsNode> set) {
        RectF rectF = new RectF();
        for (GraphicsNode graphicsNode : set) {
            graphicsNode.invalidate();
            RectF nodeBounds = ShapeToolkit.getNodeBounds(graphicsNode);
            if (nodeBounds != null) {
                rectF.union(nodeBounds);
            }
        }
        runnable.run();
        for (GraphicsNode graphicsNode2 : set) {
            this.mInkBrowser.updateShapeNode(graphicsNode2);
            RectF nodeBounds2 = ShapeToolkit.getNodeBounds(graphicsNode2);
            if (nodeBounds2 != null) {
                rectF.union(nodeBounds2);
            }
        }
        this.mViewMatrix.mapRect(rectF);
        return rectF;
    }

    protected void onCanvasSizeChanged() {
        this.mInkBrowser.copyScale(this.mTmPointF);
        this.mScaleX = this.mTmPointF.x;
        this.mScaleY = this.mTmPointF.y;
        this.mInkBrowser.copyViewTransform(this.mViewMatrix);
        this.mViewMatrix.invert(this.mInvertMatrix);
    }
}
