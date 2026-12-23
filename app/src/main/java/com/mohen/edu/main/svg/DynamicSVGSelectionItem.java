package com.mohen.edu.main.svg;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.ebensz.widget.inkBrowser.gvt.GraphicsNode;
import com.ebensz.widget.inkEditor.canvas.InkCanvas;
import com.ebensz.widget.inkEditor.selection.SelectionItem;
import com.ebensz.widget.svgBrowser.gvt.TextNode;
import com.mohen.edu.main.R;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class DynamicSVGSelectionItem extends SelectionItem {
    private static final int STYLE_SHIFT = 8;
    protected static HashMap<Integer, Drawable> shapes;
    private AroundCanvasPainter aroundPainter;
    private Rect mBounds;
    private GraphicsNode mNode;
    private int mOrginLeft;
    private int mOrginTop;

    static int getIndex(int i, int i2) {
        return i2 == 9 ? i2 : (i << 8) | i2;
    }

    private static Drawable getShape(Resources resources, int i, int i2) {
        return resources.getDrawable(i);
    }

    static HashMap<Integer, Drawable> getOriginalShapes(Context context) {
        if (shapes == null) {
            shapes = new HashMap<>();
            Resources resources = context.getResources();
            shapes.put(Integer.valueOf(getIndex(0, 0)), getShape(resources, R.drawable.selection_north, 0));
            shapes.put(Integer.valueOf(getIndex(0, 2)), getShape(resources, R.drawable.selection_south, 2));
            shapes.put(Integer.valueOf(getIndex(0, 1)), getShape(resources, R.drawable.selection_east, 1));
            shapes.put(Integer.valueOf(getIndex(0, 3)), getShape(resources, R.drawable.selection_west, 3));
            shapes.put(Integer.valueOf(getIndex(1, 4)), getShape(resources, R.drawable.selection_northeast, 4));
            shapes.put(Integer.valueOf(getIndex(1, 7)), getShape(resources, R.drawable.selection_northwest, 7));
            shapes.put(Integer.valueOf(getIndex(1, 5)), getShape(resources, R.drawable.selection_southeast, 5));
            shapes.put(Integer.valueOf(getIndex(1, 6)), getShape(resources, R.drawable.selection_southwest, 6));
            shapes.put(Integer.valueOf(getIndex(3, 0)), getShape(resources, R.drawable.skew_north, 0));
            shapes.put(Integer.valueOf(getIndex(3, 2)), getShape(resources, R.drawable.skew_south, 2));
            shapes.put(Integer.valueOf(getIndex(3, 1)), getShape(resources, R.drawable.skew_east, 1));
            shapes.put(Integer.valueOf(getIndex(3, 3)), getShape(resources, R.drawable.skew_west, 3));
            shapes.put(Integer.valueOf(getIndex(2, 4)), getShape(resources, R.drawable.rotate_northeast, 4));
            shapes.put(Integer.valueOf(getIndex(2, 7)), getShape(resources, R.drawable.rotate_northwest, 7));
            shapes.put(Integer.valueOf(getIndex(2, 5)), getShape(resources, R.drawable.rotate_southeast, 5));
            shapes.put(Integer.valueOf(getIndex(2, 6)), getShape(resources, R.drawable.rotate_southwest, 6));
            shapes.put(Integer.valueOf(getIndex(5, 0)), getShape(resources, R.drawable.edit_north, 0));
            shapes.put(Integer.valueOf(getIndex(5, 2)), getShape(resources, R.drawable.edit_south, 2));
            shapes.put(Integer.valueOf(getIndex(5, 1)), getShape(resources, R.drawable.edit_east, 1));
            shapes.put(Integer.valueOf(getIndex(5, 3)), getShape(resources, R.drawable.edit_west, 3));
            shapes.put(Integer.valueOf(getIndex(5, 4)), getShape(resources, R.drawable.edit_northeast, 4));
            shapes.put(Integer.valueOf(getIndex(5, 7)), getShape(resources, R.drawable.edit_northwest, 7));
            shapes.put(Integer.valueOf(getIndex(5, 5)), getShape(resources, R.drawable.edit_southeast, 5));
            shapes.put(Integer.valueOf(getIndex(5, 6)), getShape(resources, R.drawable.edit_southwest, 6));
            shapes.put(Integer.valueOf(getIndex(7, 7)), getShape(resources, R.drawable.selection_northwest_up, 1));
            shapes.put(Integer.valueOf(getIndex(8, 7)), getShape(resources, R.drawable.selection_northwest_down, 3));
            shapes.put(Integer.valueOf(getIndex(7, 5)), getShape(resources, R.drawable.selection_southeast_up, 4));
            shapes.put(Integer.valueOf(getIndex(8, 5)), getShape(resources, R.drawable.selection_southeast_down, 7));
            shapes.put(Integer.valueOf(getIndex(7, 6)), getShape(resources, R.drawable.selection_southwest_up, 5));
            shapes.put(Integer.valueOf(getIndex(8, 6)), getShape(resources, R.drawable.selection_southwest_down, 6));
            shapes.put(Integer.valueOf(getIndex(8, 4)), getShape(resources, R.drawable.selection_northeast_down, 4));
            shapes.put(Integer.valueOf(getIndex(7, 4)), getShape(resources, R.drawable.selection_northeast_up, 4));
        }
        return shapes;
    }

    public static HashSet<SelectionItem> getSelectionItems(InkCanvas inkCanvas, HashSet<GraphicsNode> hashSet, RectF rectF) {
        HashSet<SelectionItem> hashSet2 = new HashSet<>();
        hashSet.size();
        GraphicsNode next = hashSet.iterator().next();
        AroundCanvasPainter aroundCanvasPainter = new AroundCanvasPainter(next, next instanceof TextNode ? 10.0f : 5.0f);
        DynamicSVGSelectionItem dynamicSVGSelectionItem = new DynamicSVGSelectionItem(inkCanvas, 7, 7, aroundCanvasPainter);
        DynamicSVGSelectionItem dynamicSVGSelectionItem2 = new DynamicSVGSelectionItem(inkCanvas, 5, 7, aroundCanvasPainter);
        DynamicSVGSelectionItem dynamicSVGSelectionItem3 = new DynamicSVGSelectionItem(inkCanvas, 6, 7, aroundCanvasPainter);
        DynamicSVGSelectionItem dynamicSVGSelectionItem4 = new DynamicSVGSelectionItem(inkCanvas, 4, 7, aroundCanvasPainter);
        PointF pointF = new PointF();
        aroundCanvasPainter.getDeleteItemPoint(pointF);
        dynamicSVGSelectionItem.init(pointF);
        hashSet2.add(dynamicSVGSelectionItem);
        aroundCanvasPainter.getTranslateItemPoint(pointF);
        dynamicSVGSelectionItem2.init(pointF);
        hashSet2.add(dynamicSVGSelectionItem2);
        aroundCanvasPainter.getRotateItemPoint(pointF);
        dynamicSVGSelectionItem3.init(pointF);
        hashSet2.add(dynamicSVGSelectionItem3);
        aroundCanvasPainter.getDragItemPoint(pointF);
        dynamicSVGSelectionItem4.init(pointF);
        hashSet2.add(dynamicSVGSelectionItem4);
        hashSet2.add(new DynamicSVGSelectionItem(inkCanvas, 9, 6, aroundCanvasPainter));
        return hashSet2;
    }

    public static HashSet<SelectionItem> getImageSelectionItems(InkCanvas inkCanvas, HashSet<GraphicsNode> hashSet, RectF rectF) {
        HashSet<SelectionItem> hashSet2 = new HashSet<>();
        AroundCanvasPainter aroundCanvasPainter = new AroundCanvasPainter(hashSet.iterator().next());
        DynamicSVGSelectionItem dynamicSVGSelectionItem = new DynamicSVGSelectionItem(inkCanvas, 7, 7, aroundCanvasPainter);
        DynamicSVGSelectionItem dynamicSVGSelectionItem2 = new DynamicSVGSelectionItem(inkCanvas, 5, 7, aroundCanvasPainter);
        DynamicSVGSelectionItem dynamicSVGSelectionItem3 = new DynamicSVGSelectionItem(inkCanvas, 6, 7, aroundCanvasPainter);
        PointF pointF = new PointF();
        aroundCanvasPainter.getDeleteItemPoint(pointF);
        dynamicSVGSelectionItem.init(pointF);
        hashSet2.add(dynamicSVGSelectionItem);
        aroundCanvasPainter.getTranslateItemPoint(pointF);
        dynamicSVGSelectionItem2.init(pointF);
        hashSet2.add(dynamicSVGSelectionItem2);
        aroundCanvasPainter.getRotateItemPoint(pointF);
        dynamicSVGSelectionItem3.init(pointF);
        hashSet2.add(dynamicSVGSelectionItem3);
        hashSet2.add(new DynamicSVGSelectionItem(inkCanvas, 9, 6, aroundCanvasPainter));
        return hashSet2;
    }

    public DynamicSVGSelectionItem(InkCanvas inkCanvas, int i, int i2, AroundCanvasPainter aroundCanvasPainter) {
        super(inkCanvas, i, i2);
        this.mNode = null;
        this.mBounds = new Rect();
        this.aroundPainter = aroundCanvasPainter;
        this.mNode = aroundCanvasPainter.mNode;
        Drawable drawable = getDrawable();
        if (i == 9) {
            return;
        }
        this.mBounds.set(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    public void init(PointF pointF) {
        setPoint(pointF.x, pointF.y);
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

    @Override // com.ebensz.widget.inkEditor.selection.SelectionItem
    public Drawable getDrawable() {
        Drawable drawable = getOriginalShapes(this.mCanvas.getContext()).get(Integer.valueOf(getIndex(this.mStyle, this.mPosition)));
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

    @Override // com.ebensz.widget.inkEditor.selection.SelectionItem
    public GraphicsNode getGraphicsNode() {
        return this.mNode;
    }
}
