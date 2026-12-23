package com.ebensz.widget.inkBrowser.gvt;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import com.ebensz.util.HaltingThread;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class GraphicsNode {
    public static final int ALL = 7;
    public static final boolean DEFAULT_VISIBILITY = true;
    static final int DIRTY_BOUNDS = 16777216;
    static final int DIRTY_GLOBAL = 1040187392;
    static final int DIRTY_GLOBAL_BOUNDS = 33554432;
    static final int DIRTY_GLOBAL_GEOMETRY_BOUNDS = 536870912;
    static final int DIRTY_GLOBAL_OUTLINE = 134217728;
    static final int DIRTY_GLOBAL_TRANSFORM = 67108864;
    static final int DIRTY_REGION = 268435456;
    public static final int FILL = 5;
    public static final int NONE = 8;
    public static final int PAINTED = 4;
    public static final int STATUS_CHANGING = 2;
    public static final int STATUS_DELETE = 3;
    public static final int STATUS_DELETED = 4;
    public static final int STATUS_NEW = 1;
    public static final int STATUS_SINGLE_CHANGING = 5;
    public static final int STATUS_UNCHANGED = 0;
    public static final int STROKE = 6;
    public static final int TYPE_CANVAS = 4;
    public static final int TYPE_IMAGE = 3;
    public static final int TYPE_OTHER = 5;
    public static final int TYPE_SHAPE = 1;
    public static final int TYPE_STROKE = 0;
    public static final int TYPE_TEXT = 2;
    public static final int VISIBLE = 3;
    public static final int VISIBLE_FILL = 1;
    public static final int VISIBLE_PAINTED = 0;
    public static final int VISIBLE_STROKE = 2;
    private RectF mBounds;
    protected int mDirtyFlags;
    protected MutationEventListener mEventListener;
    private RectF mGlobalBounds;
    private RectF mGlobalGeometryBounds;
    private Path mGlobalOutline;
    private Matrix mGlobalTransform;
    protected Matrix mInverseTransform;
    protected CompositeGraphicsNode mParent;
    private Region mRegion;
    protected RootGraphicsNode mRoot;
    private Rect mTempRect;
    private RectF mTempRectF;
    private Region mTempRegion;
    protected Matrix mTransform;
    public int mStatus = 1;
    protected boolean mVisible = true;

    public abstract RectF getGeometryBounds();

    public abstract int getNodeType();

    public abstract Path getOutline();

    public abstract RectF getPrimitiveBounds();

    public boolean isOpaque() {
        return false;
    }

    protected abstract void primitivePaint(Canvas canvas);

    public void setModified() {
        if (this.mStatus == 0) {
            this.mStatus = 2;
        }
    }

    public void setTransform(Matrix matrix) {
        if (matrix == null || !matrix.equals(this.mTransform)) {
            if (matrix == null && this.mTransform == null) {
                return;
            }
            if (matrix == null) {
                this.mTransform = null;
                this.mInverseTransform = null;
            } else {
                Matrix matrix2 = this.mTransform;
                if (matrix2 == null) {
                    this.mTransform = new Matrix(matrix);
                } else {
                    matrix2.set(matrix);
                }
                if (this.mInverseTransform == null) {
                    this.mInverseTransform = new Matrix();
                }
                if (!matrix.invert(this.mInverseTransform)) {
                    this.mInverseTransform.set(matrix);
                }
            }
            CompositeGraphicsNode compositeGraphicsNode = this.mParent;
            if (compositeGraphicsNode != null) {
                compositeGraphicsNode.invalidateGeometryCache();
            }
            invalidateGlobleCache();
            fireAttrChangedEvent(1);
        }
    }

    public final Matrix getTransform() {
        return this.mTransform;
    }

    public Matrix getInverseTransform() {
        return this.mInverseTransform;
    }

    public Matrix getGlobalTransform(boolean z) {
        Matrix matrix = this.mGlobalTransform;
        if ((this.mDirtyFlags & 67108864) != 0) {
            if (matrix != null) {
                matrix.reset();
            }
            for (GraphicsNode parent = this; parent != null; parent = parent.getParent()) {
                Matrix transform = parent.getTransform();
                if (transform != null) {
                    if (matrix == null) {
                        matrix = new Matrix(transform);
                        this.mGlobalTransform = matrix;
                    } else {
                        matrix.postConcat(transform);
                    }
                }
            }
            this.mDirtyFlags &= -67108865;
        }
        if (!z || matrix == null || getTransform() == null) {
            return matrix;
        }
        Matrix matrix2 = new Matrix(matrix);
        matrix2.preConcat(this.mInverseTransform);
        return matrix2;
    }

    public void setVisible(boolean z) {
        if (this.mVisible != z) {
            this.mVisible = z;
            invalidateGeometryCache();
            fireAttrChangedEvent(2);
        }
    }

    public final boolean isVisible() {
        return this.mVisible;
    }

    public final CompositeGraphicsNode getParent() {
        return this.mParent;
    }

    public RootGraphicsNode getRoot() {
        return this.mRoot;
    }

    protected void setRoot(RootGraphicsNode rootGraphicsNode) {
        this.mRoot = rootGraphicsNode;
    }

    protected void setParent(CompositeGraphicsNode compositeGraphicsNode) {
        this.mParent = compositeGraphicsNode;
    }

    public void setMutationEventListener(MutationEventListener mutationEventListener) {
        this.mEventListener = mutationEventListener;
    }

    public void fireAttrChangedEvent(int i) {
        if (this.mEventListener == null || this.mRoot == null) {
            return;
        }
        MutationEvent mutationEvent = new MutationEvent();
        mutationEvent.initMutationEvent(this, 2, i, null);
        this.mEventListener.onMutation(mutationEvent);
    }

    public void invalidate() {
        invalidate(null);
    }

    public void invalidate(RectF rectF) {
        RectF rectF2;
        if (this.mParent == null || this.mRoot == null) {
            return;
        }
        if (rectF == null) {
            rectF2 = new RectF(getBounds());
        } else {
            rectF2 = new RectF(rectF);
        }
        Matrix matrix = this.mTransform;
        if (matrix != null) {
            matrix.mapRect(rectF2);
        }
        this.mParent.invalidateChild(this, rectF2);
    }

    public void paint(Canvas canvas) {
        RectF bounds = getBounds();
        if (bounds == null || !isVisible()) {
            return;
        }
        if (this.mTransform != null) {
            canvas.save();
            canvas.concat(this.mTransform);
        }
        if (!canvas.quickReject(bounds, Canvas.EdgeType.BW)) {
            primitivePaint(canvas);
        }
        if (this.mTransform != null) {
            canvas.restore();
        }
    }

    protected void invalidateGeometryCache() {
        CompositeGraphicsNode compositeGraphicsNode = this.mParent;
        if (compositeGraphicsNode != null) {
            compositeGraphicsNode.invalidateGeometryCache();
        }
        this.mDirtyFlags |= 1056964608;
    }

    protected void invalidateGlobleCache() {
        this.mDirtyFlags |= DIRTY_GLOBAL;
    }

    public RectF getBounds() {
        if ((this.mDirtyFlags & 16777216) != 0) {
            RectF primitiveBounds = getPrimitiveBounds();
            if (primitiveBounds != null) {
                RectF rectF = this.mBounds;
                if (rectF == null) {
                    this.mBounds = new RectF(primitiveBounds);
                } else {
                    rectF.set(primitiveBounds);
                }
            } else {
                RectF rectF2 = this.mBounds;
                if (rectF2 != null) {
                    rectF2.setEmpty();
                }
            }
            this.mDirtyFlags &= -16777217;
            if (HaltingThread.hasBeenHalted()) {
                invalidateGeometryCache();
            }
        }
        return this.mBounds;
    }

    public RectF getTransformedBounds(Matrix matrix) {
        return getTransformedPrimitiveBounds(matrix);
    }

    public RectF getGlobalBounds() {
        if ((this.mDirtyFlags & 33554432) != 0) {
            RectF bounds = getBounds();
            if (bounds != null) {
                RectF rectF = this.mGlobalBounds;
                if (rectF == null) {
                    this.mGlobalBounds = new RectF(bounds);
                } else {
                    rectF.set(bounds);
                }
                Matrix globalTransform = getGlobalTransform(false);
                if (globalTransform != null) {
                    globalTransform.mapRect(this.mGlobalBounds);
                }
            } else {
                RectF rectF2 = this.mGlobalBounds;
                if (rectF2 != null) {
                    rectF2.setEmpty();
                }
            }
            this.mDirtyFlags &= -33554433;
        }
        return this.mGlobalBounds;
    }

    public RectF getTransformedPrimitiveBounds(Matrix matrix) {
        RectF primitiveBounds = getPrimitiveBounds();
        if (primitiveBounds == null) {
            return null;
        }
        RectF rectF = new RectF(primitiveBounds);
        Matrix matrix2 = this.mTransform;
        if (matrix2 != null) {
            matrix2.mapRect(rectF);
        }
        if (matrix != null) {
            matrix.mapRect(rectF);
        }
        return rectF;
    }

    public RectF getTransformedGeometryBounds(Matrix matrix) {
        RectF geometryBounds = getGeometryBounds();
        if (geometryBounds == null) {
            return null;
        }
        RectF rectF = new RectF(geometryBounds);
        Matrix matrix2 = this.mTransform;
        if (matrix2 != null) {
            matrix2.mapRect(rectF);
        }
        if (matrix != null) {
            matrix.mapRect(rectF);
        }
        return rectF;
    }

    public RectF getGlobalGeometryBounds() {
        if ((this.mDirtyFlags & 536870912) != 0) {
            Matrix globalTransform = getGlobalTransform(false);
            if (globalTransform != null && !globalTransform.rectStaysRect()) {
                Path globalOutline = getGlobalOutline();
                if (globalOutline != null) {
                    if (this.mGlobalGeometryBounds == null) {
                        this.mGlobalGeometryBounds = new RectF();
                    }
                    globalOutline.computeBounds(this.mGlobalGeometryBounds, true);
                } else {
                    RectF rectF = this.mGlobalGeometryBounds;
                    if (rectF != null) {
                        rectF.setEmpty();
                    }
                }
            } else {
                RectF geometryBounds = getGeometryBounds();
                if (geometryBounds != null) {
                    RectF rectF2 = this.mGlobalGeometryBounds;
                    if (rectF2 == null) {
                        this.mGlobalGeometryBounds = new RectF(geometryBounds);
                    } else {
                        rectF2.set(geometryBounds);
                    }
                    if (globalTransform != null) {
                        globalTransform.mapRect(this.mGlobalGeometryBounds);
                    }
                } else {
                    RectF rectF3 = this.mGlobalGeometryBounds;
                    if (rectF3 != null) {
                        rectF3.setEmpty();
                    }
                }
            }
            this.mDirtyFlags &= -536870913;
        }
        return this.mGlobalGeometryBounds;
    }

    public Path getGlobalOutline() {
        if ((this.mDirtyFlags & DIRTY_GLOBAL_OUTLINE) != 0) {
            Path outline = getOutline();
            if (outline != null) {
                Matrix globalTransform = getGlobalTransform(false);
                if (globalTransform != null) {
                    Path path = this.mGlobalOutline;
                    if (path == null || path == outline) {
                        this.mGlobalOutline = new Path(outline);
                    } else {
                        path.set(outline);
                    }
                    this.mGlobalOutline.transform(globalTransform);
                } else {
                    this.mGlobalOutline = outline;
                }
            } else {
                Path path2 = this.mGlobalOutline;
                if (path2 != null) {
                    path2.reset();
                }
            }
            this.mDirtyFlags &= -134217729;
        }
        return this.mGlobalOutline;
    }

    public Region getRegion() {
        if ((this.mDirtyFlags & 268435456) != 0) {
            Path globalOutline = getGlobalOutline();
            if (globalOutline != null) {
                if (this.mRegion == null) {
                    this.mRegion = new Region();
                }
                RectF globalBounds = getGlobalBounds();
                if (globalBounds != null) {
                    Rect tempRect = getTempRect();
                    globalBounds.roundOut(tempRect);
                    this.mRegion.set(tempRect);
                }
                Region region = this.mRegion;
                region.setPath(globalOutline, region);
            } else {
                Region region2 = this.mRegion;
                if (region2 != null) {
                    region2.setEmpty();
                }
            }
            this.mDirtyFlags &= -268435457;
        }
        return this.mRegion;
    }

    public boolean contains(PointF pointF) {
        RectF globalBounds = getGlobalBounds();
        return globalBounds != null && globalBounds.contains(pointF.x, pointF.y);
    }

    public boolean entirelyInArea(RectF rectF) {
        RectF globalBounds = getGlobalBounds();
        if (globalBounds == null) {
            return false;
        }
        return rectF.contains(globalBounds);
    }

    public boolean mostlyInArea(RectF rectF) {
        RectF globalBounds = getGlobalBounds();
        if (globalBounds == null) {
            return false;
        }
        RectF tempRectF = getTempRectF();
        return tempRectF.setIntersect(rectF, globalBounds) && (tempRectF.width() * tempRectF.height()) * 2.0f > globalBounds.width() * globalBounds.height();
    }

    public boolean intersects(Region region) {
        Region region2;
        RectF globalBounds = getGlobalBounds();
        if (globalBounds != null && region != null) {
            Rect tempRect = getTempRect();
            globalBounds.roundOut(tempRect);
            if (!region.quickReject(tempRect) && (region2 = getRegion()) != null) {
                return getTempRegion().op(region, region2, Region.Op.INTERSECT);
            }
        }
        return false;
    }

    public GraphicsNode getNode(PointF pointF) {
        if (isVisible() && contains(pointF)) {
            return this;
        }
        return null;
    }

    public void getNodesEntirelyInArea(RectF rectF, ArrayList<GraphicsNode> arrayList) {
        if (entirelyInArea(rectF)) {
            arrayList.add(this);
        }
    }

    public void getNodesMostlyInArea(RectF rectF, ArrayList<GraphicsNode> arrayList) {
        if (mostlyInArea(rectF)) {
            arrayList.add(this);
        }
    }

    public void getIntersectingNodes(Region region, ArrayList<GraphicsNode> arrayList) {
        if (intersects(region)) {
            arrayList.add(this);
        }
    }

    protected void getAllNodes(ArrayList<GraphicsNode> arrayList) {
        arrayList.add(this);
    }

    private Rect getTempRect() {
        if (this.mTempRect == null) {
            this.mTempRect = new Rect();
        }
        return this.mTempRect;
    }

    private RectF getTempRectF() {
        if (this.mTempRectF == null) {
            this.mTempRectF = new RectF();
        }
        return this.mTempRectF;
    }

    private Region getTempRegion() {
        if (this.mTempRegion == null) {
            this.mTempRegion = new Region();
        }
        return this.mTempRegion;
    }
}
