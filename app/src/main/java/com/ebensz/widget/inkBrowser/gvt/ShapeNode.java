package com.ebensz.widget.inkBrowser.gvt;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Stroke;
import com.ebensz.widget.inkBrowser.domImpl.Parser;

/* JADX INFO: loaded from: classes.dex */
public class ShapeNode extends GraphicsNode {
    public static final int DEFAULT_STROKE_COLOR = -16777216;
    public static final float DEFAULT_STROKE_WIDTH = 1.0f;
    private static final int DIRTY_GEOMETRY_BOUNDS = 131072;
    private static final int DIRTY_MASK = 196608;
    private static final int DIRTY_PRIMITIVE_BOUNDS = 65536;
    private RectF mGeometryBounds;
    protected Path mPath;
    private int mPathData;
    private boolean mPathDataDirty;
    private boolean mPathDataOwner;
    private RectF mPrimitiveBounds;
    public static final Paint.Style DEFAULT_PAINT_STYLE = Paint.Style.FILL;
    private static Paint gPaint = new Paint(1);
    protected float mStrokeWidth = 1.0f;
    protected int mStrokeColor = -16777216;
    protected Paint.Style mStyle = DEFAULT_PAINT_STYLE;

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public int getNodeType() {
        return 1;
    }

    public ShapeNode() {
    }

    public ShapeNode(Path path) {
        setShape(path);
    }

    public void setShape(Path path) {
        if (path != null) {
            Path path2 = this.mPath;
            if (path2 == null) {
                this.mPath = new Path(path);
            } else {
                path2.set(path);
            }
        } else {
            Path path3 = this.mPath;
            if (path3 != null) {
                path3.reset();
            }
        }
        this.mPathDataDirty = true;
        invalidateGeometryCache();
        fireAttrChangedEvent(7);
    }

    public void setPathData(int i) {
        int i2;
        if (this.mPathDataOwner && (i2 = this.mPathData) != 0) {
            Stroke.releasePathData(i2);
        }
        this.mPathData = i;
        this.mPathDataOwner = false;
        this.mPathDataDirty = false;
        if (i != 0) {
            if (this.mPath == null) {
                this.mPath = new Path();
            }
            Stroke.setPathData(this.mPath, i);
        } else {
            Path path = this.mPath;
            if (path != null) {
                path.reset();
            }
        }
        invalidateGeometryCache();
        fireAttrChangedEvent(7);
    }

    public int getPathData() {
        if (this.mPathDataDirty) {
            if (!this.mPathDataOwner || this.mPathData == 0) {
                this.mPathData = Stroke.newPathData();
                this.mPathDataOwner = true;
            }
            Stroke.getPathData(this.mPath, this.mPathData);
            this.mPathDataDirty = true;
        }
        return this.mPathData;
    }

    public Path getShape() {
        return this.mPath;
    }

    public void move(float f, float f2) {
        int i;
        Path path = this.mPath;
        if (path != null) {
            path.offset(f, f2);
        }
        if (!this.mPathDataDirty && (i = this.mPathData) != 0) {
            Parser.offsetPathData(i, f, f2);
        }
        invalidateGeometryCache();
        fireAttrChangedEvent(7);
    }

    public void setStrokeWidth(float f) {
        this.mStrokeWidth = f;
        int i = this.mDirtyFlags & 131072;
        invalidateGeometryCache();
        this.mDirtyFlags = i | this.mDirtyFlags;
        fireAttrChangedEvent(4);
    }

    public float getStrokeWidth() {
        return this.mStrokeWidth;
    }

    public void setStrokeColor(int i) {
        this.mStrokeColor = i;
        fireAttrChangedEvent(5);
    }

    public int getStrokeColor() {
        return this.mStrokeColor;
    }

    public void setStyle(Paint.Style style) {
        this.mStyle = style;
        fireAttrChangedEvent(6);
    }

    public Paint.Style getStyle() {
        return this.mStyle;
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    protected void primitivePaint(Canvas canvas) {
        synchronized (gPaint) {
            gPaint.setColor(this.mStrokeColor);
            gPaint.setStrokeWidth(this.mStrokeWidth);
            gPaint.setStyle(this.mStyle);
            canvas.drawPath(this.mPath, gPaint);
        }
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    protected void invalidateGeometryCache() {
        super.invalidateGeometryCache();
        this.mDirtyFlags |= DIRTY_MASK;
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public RectF getGeometryBounds() {
        if (this.mPath == null) {
            return null;
        }
        if ((this.mDirtyFlags & 131072) != 0) {
            if (this.mGeometryBounds == null) {
                this.mGeometryBounds = new RectF();
            }
            this.mPath.computeBounds(this.mGeometryBounds, true);
            this.mDirtyFlags &= -131073;
        }
        return this.mGeometryBounds;
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public Path getOutline() {
        return this.mPath;
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public RectF getPrimitiveBounds() {
        if (this.mPath == null) {
            return null;
        }
        if ((this.mDirtyFlags & 65536) != 0) {
            RectF geometryBounds = getGeometryBounds();
            RectF rectF = this.mPrimitiveBounds;
            if (rectF == null) {
                this.mPrimitiveBounds = new RectF(geometryBounds);
            } else {
                rectF.set(geometryBounds);
            }
            RectF rectF2 = this.mPrimitiveBounds;
            float f = this.mStrokeWidth;
            rectF2.inset((-f) - 1.0f, (-f) - 1.0f);
            this.mDirtyFlags &= -65537;
        }
        return this.mPrimitiveBounds;
    }

    protected void finalize() throws Throwable {
        int i;
        if (this.mPathDataOwner && (i = this.mPathData) != 0) {
            Stroke.releasePathData(i);
        }
        super.finalize();
    }
}
