package com.ebensz.widget.inkBrowser.gvt;

import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public class CanvasGraphicsNode extends CompositeGraphicsNode {
    private RectF mCanvasRect = new RectF();
    private RectF mDocumentRect;

    @Override // com.ebensz.widget.inkBrowser.gvt.CompositeGraphicsNode, com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public int getNodeType() {
        return 4;
    }

    public CanvasGraphicsNode() {
    }

    public CanvasGraphicsNode(float f, float f2) {
        RectF rectF = new RectF(0.0f, 0.0f, f, f2);
        this.mDocumentRect = rectF;
        this.mCanvasRect.set(rectF);
    }

    public RectF getCanvasRect() {
        return this.mCanvasRect;
    }

    public void setCanvasRect(RectF rectF) {
        this.mCanvasRect.set(rectF);
    }

    public void setCanvasRect(float f, float f2, float f3, float f4) {
        this.mCanvasRect.set(f, f2, f3, f4);
    }

    public RectF getDocumentRect() {
        return this.mDocumentRect;
    }

    public void setDocumentRect(RectF rectF) {
        if (rectF == null) {
            this.mDocumentRect = null;
        } else {
            RectF rectF2 = this.mDocumentRect;
            if (rectF2 == null) {
                this.mDocumentRect = new RectF(rectF);
            } else {
                rectF2.set(rectF);
            }
            this.mCanvasRect.set(rectF);
        }
        fireAttrChangedEvent(3);
    }
}
