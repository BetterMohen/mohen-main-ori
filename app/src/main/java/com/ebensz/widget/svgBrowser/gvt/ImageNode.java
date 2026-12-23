package com.ebensz.widget.svgBrowser.gvt;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Region;
import com.ebensz.util.Helper;
import com.ebensz.widget.inkBrowser.gvt.GraphicsNode;

/* JADX INFO: loaded from: classes.dex */
public class ImageNode extends GraphicsNode {
    private static final int DIRTY_MASK = 6;
    private static final int DIRTY_OUTLINE = 4;
    private static final int DIRTY_PRIMITIVE_BOUNDS = 2;
    private static final Paint paint;
    private Bitmap mBitmap;
    private Path mOutline;
    private RectF mPrimitiveBounds;

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public int getNodeType() {
        return 3;
    }

    static {
        Paint paint2 = new Paint();
        paint = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    public void setBitmap(Bitmap bitmap) {
        this.mBitmap = bitmap;
        invalidateGeometryCache();
    }

    public Bitmap getBitmap() {
        return this.mBitmap;
    }

    public void setPosition(RectF rectF) {
        RectF primitiveBounds = getPrimitiveBounds();
        if (primitiveBounds == null || Helper.equals(rectF, primitiveBounds, 1.0f)) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.setRectToRect(primitiveBounds, rectF, Matrix.ScaleToFit.FILL);
        setTransform(matrix);
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    protected void primitivePaint(Canvas canvas) {
        Bitmap bitmap = this.mBitmap;
        if (bitmap == null) {
            return;
        }
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    protected void invalidateGeometryCache() {
        super.invalidateGeometryCache();
        this.mDirtyFlags |= 6;
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public RectF getPrimitiveBounds() {
        if (this.mBitmap == null) {
            return null;
        }
        if ((this.mDirtyFlags & 2) != 0) {
            int width = this.mBitmap.getWidth();
            int height = this.mBitmap.getHeight();
            RectF rectF = this.mPrimitiveBounds;
            if (rectF == null) {
                this.mPrimitiveBounds = new RectF(0.0f, 0.0f, width, height);
            } else {
                rectF.set(0.0f, 0.0f, width, height);
            }
            this.mDirtyFlags &= -3;
        }
        return this.mPrimitiveBounds;
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public RectF getGeometryBounds() {
        return getPrimitiveBounds();
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public Path getOutline() {
        if (this.mBitmap == null) {
            return null;
        }
        if ((this.mDirtyFlags & 4) != 0) {
            int width = this.mBitmap.getWidth();
            int height = this.mBitmap.getHeight();
            Path path = this.mOutline;
            if (path == null) {
                this.mOutline = new Path();
            } else {
                path.rewind();
            }
            this.mOutline.addRect(0.0f, 0.0f, width, height, Path.Direction.CW);
            this.mDirtyFlags &= -5;
        }
        return this.mOutline;
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public boolean contains(PointF pointF) {
        Region region = super.getRegion();
        return region != null && region.contains((int) pointF.x, (int) pointF.y);
    }
}
