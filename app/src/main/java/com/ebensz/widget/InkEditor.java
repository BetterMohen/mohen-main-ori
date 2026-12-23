package com.ebensz.widget;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.ebensz.widget.inkBrowser.InkBrowser;
import com.ebensz.widget.inkBrowser.isf.Strokes;
import com.ebensz.widget.inkEditor.InkContext;
import com.ebensz.widget.inkEditor.canvas.CanvasManager;
import com.ebensz.widget.inkEditor.canvas.CanvasView;
import com.ebensz.widget.inkEditor.canvas.InkCanvas;
import com.ebensz.widget.inkEditor.shapes.AbstractShape;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class InkEditor extends FrameLayout {
    protected static final SupportedShape DEFAULT_SHAPE = SupportedShape.Stroke;
    private static AbstractShape[] SHAPE_CLASSES;
    private static CanvasManager gCanvasManager;
    protected static InkContext gContext;
    public Activity mActivity;
    public CanvasView mCanvasView;
    protected InkCanvas mInkCanvas;
    private OnSizeChangedListener mOnSizeChangedListener;

    public interface OnSizeChangedListener {
        void onSizeChanged(int i, int i2, int i3, int i4);
    }

    public enum SupportedShape {
        Stroke,
        Text,
        Image,
        Figure;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static SupportedShape[] valuesCustom() {
            SupportedShape[] supportedShapeArrValuesCustom = values();
            int length = supportedShapeArrValuesCustom.length;
            SupportedShape[] supportedShapeArr = new SupportedShape[length];
            System.arraycopy(supportedShapeArrValuesCustom, 0, supportedShapeArr, 0, length);
            return supportedShapeArr;
        }
    }

    public InkEditor(Context context) {
        super(context);
        try {
            this.mActivity = (Activity) context;
        } catch (Exception unused) {
            this.mActivity = null;
        }
    }

    public InkEditor(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        try {
            this.mActivity = (Activity) context;
        } catch (Exception unused) {
            this.mActivity = null;
        }
    }

    public InkContext getInkContext() {
        if (gContext == null) {
            gContext = InkContext.getInstance();
        }
        return gContext;
    }

    public CanvasManager getCanvasManager() {
        if (gCanvasManager == null) {
            gCanvasManager = getInkContext().getCanvasManager();
        }
        return gCanvasManager;
    }

    protected AbstractShape[] getAllShapes() {
        if (SHAPE_CLASSES == null) {
            HashSet<AbstractShape> shapeModules = getInkContext().getShapeModules();
            SupportedShape[] supportedShapeArrValuesCustom = SupportedShape.valuesCustom();
            SHAPE_CLASSES = new AbstractShape[supportedShapeArrValuesCustom.length];
            for (AbstractShape abstractShape : shapeModules) {
                String id = abstractShape.getId();
                for (SupportedShape supportedShape : supportedShapeArrValuesCustom) {
                    if (id.startsWith(supportedShape.name())) {
                        SHAPE_CLASSES[supportedShape.ordinal()] = abstractShape;
                    }
                }
            }
        }
        return SHAPE_CLASSES;
    }

    public void flush(RectF rectF) {
        getSVGBrowser().getGVTTree().invalidate(rectF);
        getSVGBrowser().updateBitmap();
    }

    public void clearSelection() {
        InkCanvas inkCanvas = this.mInkCanvas;
        if (inkCanvas != null) {
            try {
                inkCanvas.getSelection().clearSelection();
            } catch (Exception unused) {
            }
        }
    }

    public void setSVGBrowser(InkBrowser inkBrowser) {
        this.mInkCanvas.setSvgBrowser(inkBrowser);
        invalidate();
        clearModified();
    }

    public InkBrowser getSVGBrowser() {
        return this.mInkCanvas.getSvgBrowser();
    }

    public List<float[]> getAllStrokePoints() {
        return getSVGBrowser().getAllStrokePoints();
    }

    public void newDocument(float f, float f2) {
        getSVGBrowser().newDocument(f, f2);
        invalidate();
        clearModified();
    }

    public void parse(byte[] bArr) {
        this.mInkCanvas.parse(bArr);
        invalidate();
        clearModified();
    }

    public byte[] serialize() {
        clearModified();
        return getSVGBrowser().serialize();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        init();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        init();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i, 0, i2, 0);
            }
        }
        setMeasuredDimension(getDefaultSize(getSuggestedMinimumWidth(), i), getDefaultSize(getSuggestedMinimumHeight(), i2));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        OnSizeChangedListener onSizeChangedListener = this.mOnSizeChangedListener;
        if (onSizeChangedListener != null) {
            onSizeChangedListener.onSizeChanged(i, i2, i3, i4);
        }
    }

    public void updateLayout() {
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        int width = getWidth();
        int height = getHeight();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(width, height, 51);
        layoutParams.leftMargin = iArr[0];
        layoutParams.topMargin = iArr[1];
        if (this.mCanvasView.getParent() == null) {
            ((FrameLayout) getRootView()).addView(this.mCanvasView, layoutParams);
        } else {
            this.mCanvasView.setLayoutParams(layoutParams);
        }
        this.mCanvasView.measure(View.MeasureSpec.makeMeasureSpec(width, 1073741824), View.MeasureSpec.makeMeasureSpec(height, 1073741824));
        this.mCanvasView.layout(iArr[0], iArr[1], iArr[0] + width, iArr[1] + height);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            updateLayout();
            InkBrowser svgBrowser = this.mInkCanvas.getSvgBrowser();
            if (svgBrowser == null || svgBrowser.isReady()) {
                return;
            }
            Log.i("xxxx", "onLayout.................");
            newDocument(i3 - i, i4 - i2);
        }
    }

    public void setOnSizeChangeListener(OnSizeChangedListener onSizeChangedListener) {
        this.mOnSizeChangedListener = onSizeChangedListener;
    }

    public void setCacheable() {
        this.mInkCanvas.mCache = true;
    }

    public void setStrokes(Strokes[] strokesArr) {
        this.mInkCanvas.setStrokes(strokesArr);
        invalidate();
        clearModified();
    }

    public Strokes[] getStrokes() {
        return this.mInkCanvas.getSvgBrowser().getStrokes();
    }

    public void setZoom(double d) {
        InkBrowser svgBrowser = this.mInkCanvas.getSvgBrowser();
        RectF canvasRectF = svgBrowser.getCanvasRectF();
        canvasRectF.right = (float) (((double) canvasRectF.right) / d);
        canvasRectF.bottom = (float) (((double) canvasRectF.bottom) / d);
        svgBrowser.setDocumentRectF(canvasRectF);
        this.mInkCanvas.reset();
    }

    public void setDrawingShape(SupportedShape supportedShape) {
        AbstractShape abstractShape;
        if (supportedShape == null || (abstractShape = getAllShapes()[supportedShape.ordinal()]) == null) {
            return;
        }
        abstractShape.notifyDrawingMode();
    }

    public void setDrawingColor(int i) {
        getInkContext().getColorManager().setCurrentColor(i);
    }

    public void setStrokeWidth(float f) {
        getInkContext().getOptionsManager().setSrokeWidth(f);
    }

    public void setFontStyle(boolean z) {
        getInkContext().getOptionsManager().setItalicText(z);
    }

    public void setFontSize(float f) {
        getInkContext().getOptionsManager().setTextSize((int) f);
    }

    public boolean isModified() {
        return this.mInkCanvas.isModified();
    }

    public void clearModified() {
        this.mInkCanvas.setModified(false);
    }

    public void activate() {
        CanvasManager canvasManager = getCanvasManager();
        InkCanvas currentCanvas = canvasManager.getCurrentCanvas();
        InkCanvas inkCanvas = this.mInkCanvas;
        if (currentCanvas != inkCanvas) {
            canvasManager.setCurrentCanvas(inkCanvas);
        }
    }

    public void dispose() {
        this.mInkCanvas.dispose();
        this.mCanvasView = null;
        this.mActivity = null;
        this.mInkCanvas = null;
    }

    protected void init() {
        if (this.mInkCanvas == null) {
            getAllShapes()[DEFAULT_SHAPE.ordinal()].notifyDrawingMode();
            this.mCanvasView = new CanvasView(this.mActivity);
            InkCanvas inkCanvas = new InkCanvas(this);
            this.mInkCanvas = inkCanvas;
            inkCanvas.init();
            this.mCanvasView.setCanvas(this.mInkCanvas);
        }
    }
}
