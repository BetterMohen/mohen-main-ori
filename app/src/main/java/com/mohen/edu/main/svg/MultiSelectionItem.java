package com.mohen.edu.main.svg;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.ebensz.widget.inkBrowser.gvt.GraphicsNode;
import com.ebensz.widget.inkEditor.canvas.InkCanvas;
import com.ebensz.widget.inkEditor.selection.SelectionItem;
import com.ebensz.widget.inkEditor.shapes.ShapeToolkit;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class MultiSelectionItem extends SelectionItem {
    static RectPainter lastAroundPainter;
    static InkCanvas lastCanvas;
    RectPainter aroundPainter;
    private Rect mBounds;
    private int mOrginLeft;
    private int mOrginTop;

    public static void recordTransleate(float f, float f2) {
        RectPainter rectPainter = lastAroundPainter;
        if (rectPainter == null || lastCanvas == null) {
            return;
        }
        rectPainter.doTranslate(f, f2);
        lastCanvas.getSelection().setMutiSelecetedMatrix(lastAroundPainter.getViewMatrix());
    }

    public static void recordResize(Matrix matrix) {
        RectPainter rectPainter = lastAroundPainter;
        if (rectPainter != null) {
            rectPainter.doTransForm(matrix);
            lastCanvas.getSelection().setMutiSelecetedMatrix(lastAroundPainter.getViewMatrix());
        }
    }

    public static void recordRoate(Matrix matrix) {
        RectPainter rectPainter = lastAroundPainter;
        if (rectPainter == null || lastCanvas == null) {
            return;
        }
        rectPainter.doTransForm(matrix);
        lastCanvas.getSelection().setMutiSelecetedMatrix(lastAroundPainter.getViewMatrix());
    }

    static RectPainter prepareAroundPainter(InkCanvas inkCanvas, RectF rectF) {
        InkCanvas inkCanvas2 = lastCanvas;
        if (inkCanvas2 == null || inkCanvas2 != inkCanvas || inkCanvas.getSelection().isMutiSelectionObjectsChange()) {
            RectF rectF2 = new RectF(rectF);
            rectF2.inset(-5.0f, -5.0f);
            lastCanvas = inkCanvas;
            RectPainter rectPainter = new RectPainter(rectF2);
            lastAroundPainter = rectPainter;
            lastCanvas.getSelection().setMutiSelectedRectF(rectF2);
            lastCanvas.getSelection().getLastMutiSelectedMatrix().setTranslate(rectF2.left, rectF2.top);
            return rectPainter;
        }
        return lastAroundPainter;
    }

    public static HashSet<SelectionItem> getSelectionItems(InkCanvas inkCanvas, HashSet<GraphicsNode> hashSet, RectF rectF) {
        HashSet<SelectionItem> hashSet2 = new HashSet<>();
        if (rectF == null) {
            return null;
        }
        RectPainter rectPainterPrepareAroundPainter = prepareAroundPainter(inkCanvas, rectF);
        hashSet2.add(new MultiSelectionItem(inkCanvas, 9, 6, rectPainterPrepareAroundPainter));
        MultiSelectionItem multiSelectionItem = new MultiSelectionItem(inkCanvas, 7, 7, rectPainterPrepareAroundPainter);
        MultiSelectionItem multiSelectionItem2 = new MultiSelectionItem(inkCanvas, 6, 7, rectPainterPrepareAroundPainter);
        MultiSelectionItem multiSelectionItem3 = new MultiSelectionItem(inkCanvas, 4, 7, rectPainterPrepareAroundPainter);
        multiSelectionItem.init(rectPainterPrepareAroundPainter.getNorthWestPointF());
        hashSet2.add(multiSelectionItem);
        multiSelectionItem2.init(rectPainterPrepareAroundPainter.getSouthWestPointF());
        hashSet2.add(multiSelectionItem2);
        multiSelectionItem3.init(rectPainterPrepareAroundPainter.getNorthEastPointF());
        hashSet2.add(multiSelectionItem3);
        return hashSet2;
    }

    static Path getOutline(HashSet<GraphicsNode> hashSet) {
        Path path = new Path();
        Iterator<GraphicsNode> it = hashSet.iterator();
        while (it.hasNext()) {
            path.addPath(ShapeToolkit.getNodeOutline(it.next()));
        }
        return path;
    }

    public MultiSelectionItem(InkCanvas inkCanvas, int i, int i2, RectPainter rectPainter) {
        super(inkCanvas, i, i2);
        this.aroundPainter = null;
        this.mBounds = new Rect();
        this.aroundPainter = rectPainter;
        Drawable drawable = getDrawable();
        if (i != 9) {
            this.mBounds.set(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        }
    }

    @Override // com.ebensz.widget.inkEditor.selection.SelectionItem
    public void setPoint(float f, float f2) {
        this.mOrginLeft = Math.round(f);
        this.mOrginTop = Math.round(f2);
        if (this.mPosition == 9) {
            return;
        }
        this.mBounds.offsetTo(this.mOrginLeft - (this.mBounds.width() / 2), this.mOrginTop - (this.mBounds.height() / 2));
        Drawable drawable = getDrawable();
        drawable.invalidateSelf();
        drawable.setBounds(this.mBounds);
        drawable.invalidateSelf();
    }

    @Override // com.ebensz.widget.inkEditor.selection.SelectionItem
    public void getPoint(Point point) {
        point.x = this.mOrginLeft;
        point.y = this.mOrginTop;
    }

    public void init(PointF pointF) {
        setPoint(pointF.x, pointF.y);
    }

    @Override // com.ebensz.widget.inkEditor.selection.SelectionItem
    public Drawable getDrawable() {
        Drawable drawable = DynamicSVGSelectionItem.getOriginalShapes(this.mCanvas.getContext()).get(Integer.valueOf(DynamicSVGSelectionItem.getIndex(this.mStyle, this.mPosition)));
        return (drawable == null && this.mPosition == 9) ? this.aroundPainter : drawable;
    }

    @Override // com.ebensz.widget.inkEditor.selection.SelectionItem
    public boolean intersectsItem(float f, float f2) {
        if (this.mPosition != 9) {
            RectF rectF = new RectF(this.mBounds);
            rectF.inset(-3.0f, -3.0f);
            return rectF.contains((int) f, (int) f2);
        }
        return this.aroundPainter.contains((int) f, (int) f2);
    }
}
