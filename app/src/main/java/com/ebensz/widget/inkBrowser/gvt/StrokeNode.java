package com.ebensz.widget.inkBrowser.gvt;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Stroke;
import android.util.Log;
import com.ebensz.widget.inkBrowser.domImpl.Parser;

/* JADX INFO: loaded from: classes.dex */
public class StrokeNode extends ShapeNode {
    public static final int PEN_TIP_BALLPOINT = 1;
    public static final int PEN_TIP_FOUNTAIN = 0;
    private static Paint gPaint;
    private int mStrokeData;
    private boolean mStrokeDataOwner;
    private int mStrokeStyle;

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public GraphicsNode getNode(PointF pointF) {
        return null;
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.ShapeNode, com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public int getNodeType() {
        return 0;
    }

    static {
        Paint paint = new Paint(1);
        gPaint = paint;
        paint.setStyle(Paint.Style.FILL);
    }

    public StrokeNode(Path path) {
        super(path);
    }

    public StrokeNode() {
    }

    public void setStrokeStyle(int i) {
        this.mStrokeStyle = i;
    }

    public int getStrokeStyle() {
        return this.mStrokeStyle;
    }

    public void setStrokeData(int i, boolean z) {
        if (this.mStrokeData != 0 && this.mStrokeDataOwner) {
            Log.v("StrokeNode", "reuse stroke data");
            Stroke.releasePathData(this.mStrokeData);
        }
        this.mStrokeData = i;
        this.mStrokeDataOwner = z;
        fireAttrChangedEvent(8);
        if (this.mPath == null) {
            Stroke stroke = new Stroke(this.mStrokeWidth);
            stroke.setStrokeData(i);
            Path path = new Path();
            stroke.getPath(path);
            setShape(path);
        }
    }

    public int getStrokeData() {
        return this.mStrokeData;
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.ShapeNode
    public void move(float f, float f2) {
        int i = this.mStrokeData;
        if (i != 0) {
            Parser.offsetPathData(i, f, f2);
        }
        super.move(f, f2);
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.ShapeNode
    public void setStyle(Paint.Style style) {
        throw new UnsupportedOperationException("Can't set paint style for a StrokeNode");
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.ShapeNode
    public Paint.Style getStyle() {
        return Paint.Style.FILL;
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.ShapeNode, com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    protected void primitivePaint(Canvas canvas) {
        synchronized (gPaint) {
            gPaint.setColor(this.mStrokeColor);
            canvas.drawPath(this.mPath, gPaint);
        }
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.ShapeNode
    protected void finalize() throws Throwable {
        int i = this.mStrokeData;
        if (i != 0 && this.mStrokeDataOwner) {
            Stroke.releasePathData(i);
        }
        super.finalize();
    }
}
