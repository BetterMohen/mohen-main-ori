package com.ebensz.widget.inkBrowser.gvt;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class RootGraphicsNode extends CompositeGraphicsNode {
    private static final float DIRTY_INSET = 2.0f;
    public static final String TAG = "GraphicsNode";
    private Path mDirtyRegion = new Path();
    private ArrayList<GraphicsNode> mDirtyNodes = new ArrayList<>();

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public RootGraphicsNode getRoot() {
        return this;
    }

    public CanvasGraphicsNode getSVGNode() {
        return (CanvasGraphicsNode) get(0);
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public Matrix getGlobalTransform(boolean z) {
        if (z) {
            return null;
        }
        return this.mTransform;
    }

    public void invalidateOnlyANode(GraphicsNode graphicsNode) {
        synchronized (this.mDirtyNodes) {
            this.mDirtyNodes.add(graphicsNode);
        }
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public void invalidate(RectF rectF) {
        if (rectF == null) {
            rectF = getSVGNode().getCanvasRect();
        }
        synchronized (this.mDirtyRegion) {
            this.mDirtyRegion.addRect(rectF.left - 2.0f, rectF.top - 2.0f, rectF.right + 2.0f, rectF.bottom + 2.0f, Path.Direction.CW);
        }
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.CompositeGraphicsNode
    public CompositeGraphicsNode invalidateChildInParent(RectF rectF) {
        invalidate(rectF);
        return null;
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public void paint(Canvas canvas) {
        synchronized (this.mDirtyRegion) {
            if (!this.mDirtyRegion.isEmpty()) {
                canvas.save();
                canvas.clipPath(this.mDirtyRegion);
                if (!isOpaque()) {
                    canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                }
                getSVGNode().paint(canvas);
                canvas.restore();
                this.mDirtyRegion.rewind();
            }
        }
        synchronized (this.mDirtyNodes) {
            for (GraphicsNode graphicsNode : this.mDirtyNodes) {
                boolean z = true;
                Matrix globalTransform = graphicsNode.getGlobalTransform(true);
                if (globalTransform == null || globalTransform.isIdentity()) {
                    z = false;
                } else {
                    canvas.save();
                }
                graphicsNode.paint(canvas);
                if (z) {
                    canvas.restore();
                }
            }
            this.mDirtyNodes.clear();
        }
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public RectF getBounds() {
        CanvasGraphicsNode sVGNode = getSVGNode();
        if (sVGNode == null) {
            return null;
        }
        return sVGNode.getGlobalBounds();
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public RectF getGlobalBounds() {
        return getBounds();
    }
}
