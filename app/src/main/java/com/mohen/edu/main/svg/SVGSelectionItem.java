package com.mohen.edu.main.svg;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.ebensz.widget.inkBrowser.gvt.GraphicsNode;
import com.ebensz.widget.inkEditor.canvas.InkCanvas;
import com.ebensz.widget.inkEditor.canvas.ShapeCanvasPainter;
import com.ebensz.widget.inkEditor.selection.Selection;
import com.ebensz.widget.inkEditor.selection.SelectionItem;
import com.mohen.edu.main.R;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class SVGSelectionItem extends SelectionItem {
    private static final int STYLE_SHIFT = 8;
    protected static HashMap<Integer, Drawable> shapes;
    private Rect mBounds;
    private int mOffsetX;
    private int mOffsetY;
    private HashSet<GraphicsNode> mSelectedNodes;

    private static int getIndex(int i, int i2) {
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
        SVGSelectionItem sVGSelectionItem = new SVGSelectionItem(inkCanvas, 7, 7);
        SVGSelectionItem sVGSelectionItem2 = new SVGSelectionItem(inkCanvas, 5, 7);
        SVGSelectionItem sVGSelectionItem3 = new SVGSelectionItem(inkCanvas, 6, 7);
        SVGSelectionItem sVGSelectionItem4 = new SVGSelectionItem(inkCanvas, 4, 7);
        sVGSelectionItem.init(hashSet, rectF.left, rectF.top);
        hashSet2.add(sVGSelectionItem);
        sVGSelectionItem2.init(hashSet, rectF.right, rectF.bottom);
        hashSet2.add(sVGSelectionItem2);
        sVGSelectionItem3.init(hashSet, rectF.left, rectF.bottom);
        hashSet2.add(sVGSelectionItem3);
        sVGSelectionItem4.init(hashSet, rectF.right, rectF.top);
        hashSet2.add(sVGSelectionItem4);
        SVGSelectionItem sVGSelectionItem5 = new SVGSelectionItem(inkCanvas, 9, 6);
        sVGSelectionItem5.setBounds(rectF);
        hashSet2.add(sVGSelectionItem5);
        return hashSet2;
    }

    public static HashSet<SelectionItem> getResizeSelectionItems(InkCanvas inkCanvas, HashSet<GraphicsNode> hashSet, RectF rectF) {
        HashSet<SelectionItem> hashSet2 = new HashSet<>();
        boolean z = false;
        SVGSelectionItem sVGSelectionItem = new SVGSelectionItem(inkCanvas, 0, 0);
        SVGSelectionItem sVGSelectionItem2 = new SVGSelectionItem(inkCanvas, 2, 0);
        SVGSelectionItem sVGSelectionItem3 = new SVGSelectionItem(inkCanvas, 1, 0);
        SVGSelectionItem sVGSelectionItem4 = new SVGSelectionItem(inkCanvas, 3, 0);
        float f = (rectF.left + rectF.right) / 2.0f;
        sVGSelectionItem.init(hashSet, f, rectF.top);
        hashSet2.add(sVGSelectionItem);
        sVGSelectionItem2.init(hashSet, f, rectF.bottom);
        hashSet2.add(sVGSelectionItem2);
        float f2 = (rectF.top + rectF.bottom) / 2.0f;
        sVGSelectionItem3.init(hashSet, rectF.right, f2);
        hashSet2.add(sVGSelectionItem3);
        sVGSelectionItem4.init(hashSet, rectF.left, f2);
        hashSet2.add(sVGSelectionItem4);
        Rect bounds = sVGSelectionItem.getDrawable().getBounds();
        if (rectF.width() > bounds.width() && rectF.height() > bounds.height()) {
            z = true;
        }
        if (z) {
            SVGSelectionItem sVGSelectionItem5 = new SVGSelectionItem(inkCanvas, 4, 1);
            SVGSelectionItem sVGSelectionItem6 = new SVGSelectionItem(inkCanvas, 7, 1);
            SVGSelectionItem sVGSelectionItem7 = new SVGSelectionItem(inkCanvas, 5, 1);
            SVGSelectionItem sVGSelectionItem8 = new SVGSelectionItem(inkCanvas, 6, 1);
            sVGSelectionItem5.init(hashSet, rectF.right, rectF.top);
            hashSet2.add(sVGSelectionItem5);
            sVGSelectionItem6.init(hashSet, rectF.left, rectF.top);
            hashSet2.add(sVGSelectionItem6);
            sVGSelectionItem7.init(hashSet, rectF.right, rectF.bottom);
            hashSet2.add(sVGSelectionItem7);
            sVGSelectionItem8.init(hashSet, rectF.left, rectF.bottom);
            hashSet2.add(sVGSelectionItem8);
        }
        SVGSelectionItem sVGSelectionItem9 = new SVGSelectionItem(inkCanvas, 9, 6);
        sVGSelectionItem9.setBounds(rectF);
        hashSet2.add(sVGSelectionItem9);
        return hashSet2;
    }

    public static HashSet<SelectionItem> getRotateSelectionItems(InkCanvas inkCanvas, HashSet<GraphicsNode> hashSet, RectF rectF) {
        HashSet<SelectionItem> hashSet2 = new HashSet<>();
        SVGSelectionItem sVGSelectionItem = new SVGSelectionItem(inkCanvas, 0, 3);
        SVGSelectionItem sVGSelectionItem2 = new SVGSelectionItem(inkCanvas, 2, 3);
        SVGSelectionItem sVGSelectionItem3 = new SVGSelectionItem(inkCanvas, 1, 3);
        SVGSelectionItem sVGSelectionItem4 = new SVGSelectionItem(inkCanvas, 3, 3);
        float f = (rectF.left + rectF.right) / 2.0f;
        sVGSelectionItem.init(hashSet, f, rectF.top);
        hashSet2.add(sVGSelectionItem);
        sVGSelectionItem2.init(hashSet, f, rectF.bottom);
        hashSet2.add(sVGSelectionItem2);
        float f2 = (rectF.top + rectF.bottom) / 2.0f;
        sVGSelectionItem3.init(hashSet, rectF.right, f2);
        hashSet2.add(sVGSelectionItem3);
        sVGSelectionItem4.init(hashSet, rectF.left, f2);
        hashSet2.add(sVGSelectionItem4);
        SVGSelectionItem sVGSelectionItem5 = new SVGSelectionItem(inkCanvas, 4, 2);
        SVGSelectionItem sVGSelectionItem6 = new SVGSelectionItem(inkCanvas, 7, 2);
        SVGSelectionItem sVGSelectionItem7 = new SVGSelectionItem(inkCanvas, 5, 2);
        SVGSelectionItem sVGSelectionItem8 = new SVGSelectionItem(inkCanvas, 6, 2);
        sVGSelectionItem5.init(hashSet, rectF.right, rectF.top);
        hashSet2.add(sVGSelectionItem5);
        sVGSelectionItem6.init(hashSet, rectF.left, rectF.top);
        hashSet2.add(sVGSelectionItem6);
        sVGSelectionItem7.init(hashSet, rectF.right, rectF.bottom);
        hashSet2.add(sVGSelectionItem7);
        sVGSelectionItem8.init(hashSet, rectF.left, rectF.bottom);
        hashSet2.add(sVGSelectionItem8);
        SVGSelectionItem sVGSelectionItem9 = new SVGSelectionItem(inkCanvas, 9, 6);
        sVGSelectionItem9.setBounds(rectF);
        hashSet2.add(sVGSelectionItem9);
        return hashSet2;
    }

    public static HashSet<SelectionItem> getEditSelectionItems(InkCanvas inkCanvas, HashSet<GraphicsNode> hashSet, RectF rectF) {
        HashSet<SelectionItem> hashSet2 = new HashSet<>();
        boolean z = false;
        SVGSelectionItem sVGSelectionItem = new SVGSelectionItem(inkCanvas, 0, 5);
        SVGSelectionItem sVGSelectionItem2 = new SVGSelectionItem(inkCanvas, 2, 5);
        SVGSelectionItem sVGSelectionItem3 = new SVGSelectionItem(inkCanvas, 1, 5);
        SVGSelectionItem sVGSelectionItem4 = new SVGSelectionItem(inkCanvas, 3, 5);
        float f = (rectF.left + rectF.right) / 2.0f;
        sVGSelectionItem.init(hashSet, f, rectF.top);
        hashSet2.add(sVGSelectionItem);
        sVGSelectionItem2.init(hashSet, f, rectF.bottom);
        hashSet2.add(sVGSelectionItem2);
        float f2 = (rectF.top + rectF.bottom) / 2.0f;
        sVGSelectionItem3.init(hashSet, rectF.right, f2);
        hashSet2.add(sVGSelectionItem3);
        sVGSelectionItem4.init(hashSet, rectF.left, f2);
        hashSet2.add(sVGSelectionItem4);
        Rect bounds = sVGSelectionItem.getDrawable().getBounds();
        if (rectF.width() > bounds.width() && rectF.height() > bounds.height()) {
            z = true;
        }
        if (z) {
            SVGSelectionItem sVGSelectionItem5 = new SVGSelectionItem(inkCanvas, 4, 5);
            SVGSelectionItem sVGSelectionItem6 = new SVGSelectionItem(inkCanvas, 7, 5);
            SVGSelectionItem sVGSelectionItem7 = new SVGSelectionItem(inkCanvas, 5, 5);
            SVGSelectionItem sVGSelectionItem8 = new SVGSelectionItem(inkCanvas, 6, 5);
            sVGSelectionItem5.init(hashSet, rectF.right, rectF.top);
            hashSet2.add(sVGSelectionItem5);
            sVGSelectionItem6.init(hashSet, rectF.left, rectF.top);
            hashSet2.add(sVGSelectionItem6);
            sVGSelectionItem7.init(hashSet, rectF.right, rectF.bottom);
            hashSet2.add(sVGSelectionItem7);
            sVGSelectionItem8.init(hashSet, rectF.left, rectF.bottom);
            hashSet2.add(sVGSelectionItem8);
        }
        SVGSelectionItem sVGSelectionItem9 = new SVGSelectionItem(inkCanvas, 9, 4);
        new RectF();
        sVGSelectionItem9.setBounds(rectF);
        hashSet2.add(sVGSelectionItem9);
        return hashSet2;
    }

    public SVGSelectionItem(InkCanvas inkCanvas, int i, int i2) {
        super(inkCanvas, i, i2);
        this.mSelectedNodes = new HashSet<>();
        this.mBounds = new Rect();
        Drawable drawable = getDrawable();
        this.mBounds.set(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        computeOffset();
    }

    public void init(HashSet<GraphicsNode> hashSet, float f, float f2) {
        this.mSelectedNodes.clear();
        this.mSelectedNodes.addAll(hashSet);
        setPoint(f, f2);
    }

    private void setPoint(Rect rect) {
        int i;
        int i2;
        switch (this.mPosition) {
            case 0:
                i = (rect.left + rect.right) / 2;
                i2 = rect.top;
                break;
            case 1:
                i = rect.right;
                i2 = (rect.bottom + rect.top) / 2;
                break;
            case 2:
                i = (rect.left + rect.right) / 2;
                i2 = rect.bottom;
                break;
            case 3:
                i = rect.left;
                i2 = (rect.bottom + rect.top) / 2;
                break;
            case 4:
                i = rect.right;
                i2 = rect.top;
                break;
            case 5:
                i = rect.right;
                i2 = rect.bottom;
                break;
            case 6:
                i = rect.left;
                i2 = rect.bottom;
                break;
            default:
                i = rect.left;
                i2 = rect.top;
                break;
        }
        setPoint(i, i2);
    }

    @Override // com.ebensz.widget.inkEditor.selection.SelectionItem
    public void setPoint(float f, float f2) {
        this.mBounds.offsetTo(Math.round(f) + this.mOffsetX, Math.round(f2) + this.mOffsetY);
        Drawable drawable = getDrawable();
        drawable.invalidateSelf();
        drawable.setBounds(this.mBounds);
        drawable.invalidateSelf();
    }

    public void setBounds(RectF rectF) {
        if (this.mPosition == 9) {
            rectF.roundOut(this.mBounds);
            this.mBounds.inset(this.mOffsetX * 2, this.mOffsetY * 2);
            ((ShapeCanvasPainter) getDrawable()).setShapeBounds(rectF.left + (this.mOffsetX * 2), rectF.top + (this.mOffsetY * 2), rectF.right - (this.mOffsetX * 2), rectF.bottom - (this.mOffsetY * 2));
        } else {
            Rect rect = new Rect();
            rectF.round(rect);
            setPoint(rect);
        }
    }

    @Override // com.ebensz.widget.inkEditor.selection.SelectionItem
    public void getPoint(Point point) {
        point.x = this.mBounds.left - this.mOffsetX;
        point.y = this.mBounds.top - this.mOffsetY;
    }

    @Override // com.ebensz.widget.inkEditor.selection.SelectionItem
    public Drawable getDrawable() {
        HashMap<Integer, Drawable> originalShapes = getOriginalShapes(this.mCanvas.getContext());
        int index = getIndex(this.mStyle, this.mPosition);
        Drawable drawable = originalShapes.get(Integer.valueOf(index));
        if (drawable != null || this.mPosition != 9) {
            return drawable;
        }
        ShapeCanvasPainter shapeCanvasPainter = new ShapeCanvasPainter();
        shapeCanvasPainter.getPaint();
        shapeCanvasPainter.setShape(Selection.ZONE_GHOST_SHAPE, 0.0f, 0.0f, 10.0f, 10.0f);
        shapeCanvasPainter.setIntrinsicWidth(16);
        shapeCanvasPainter.setIntrinsicHeight(16);
        originalShapes.put(Integer.valueOf(index), shapeCanvasPainter);
        return shapeCanvasPainter;
    }

    private void computeOffset() {
        int iWidth = this.mBounds.width();
        int iHeight = this.mBounds.height();
        int i = this.mPosition;
        if (i == 0) {
            this.mOffsetX = (-iWidth) / 2;
            this.mOffsetY = -iHeight;
            return;
        }
        if (i == 1) {
            this.mOffsetX = 0;
            this.mOffsetY = (-iHeight) / 2;
            return;
        }
        if (i == 2) {
            this.mOffsetX = (-iWidth) / 2;
            this.mOffsetY = 0;
            return;
        }
        if (i == 3) {
            this.mOffsetX = -iWidth;
            this.mOffsetY = (-iHeight) / 2;
            return;
        }
        if (i == 4) {
            this.mOffsetX = 0;
            this.mOffsetY = -iHeight;
            return;
        }
        if (i == 6) {
            this.mOffsetX = -iWidth;
            this.mOffsetY = 0;
        } else if (i == 7) {
            this.mOffsetX = -iWidth;
            this.mOffsetY = -iHeight;
        } else if (i == 9) {
            this.mOffsetX = (-iWidth) / 2;
            this.mOffsetY = (-iHeight) / 2;
        } else {
            this.mOffsetX = 0;
            this.mOffsetY = 0;
        }
    }

    @Override // com.ebensz.widget.inkEditor.selection.SelectionItem
    public boolean intersectsItem(float f, float f2) {
        return this.mBounds.contains((int) f, (int) f2);
    }
}
