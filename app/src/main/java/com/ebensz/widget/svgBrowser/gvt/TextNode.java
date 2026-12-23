package com.ebensz.widget.svgBrowser.gvt;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Region;
import com.ebensz.util.Helper;
import com.ebensz.widget.inkBrowser.gvt.ShapeNode;

/* JADX INFO: loaded from: classes.dex */
public class TextNode extends ShapeNode {
    static final int DIRTY_GLOBAL_EDIT_AREA = 1;
    private static final int DIRTY_MASK = 13;
    private static final int DIRTY_OUTLINE = 8;
    private static final int DIRTY_PRIMITIVE_BOUNDS = 4;
    public static final float MIN_SIZE = 16.0f;
    private static Paint gPaint;
    private RectF bounds;
    private RectF mGlobalEditArea;
    private Path mOutline;
    private TextContent mTextContent;

    @Override // com.ebensz.widget.inkBrowser.gvt.ShapeNode, com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public int getNodeType() {
        return 2;
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.ShapeNode
    public void setStrokeColor(int i) {
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.ShapeNode
    public void setStrokeWidth(float f) {
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.ShapeNode
    public void setStyle(Paint.Style style) {
    }

    static {
        Paint paint = new Paint(1);
        gPaint = paint;
        paint.setStyle(Paint.Style.FILL);
    }

    public TextNode() {
        this.bounds = new RectF();
        this.mStatus = 0;
    }

    public TextNode(Path path) {
        super(path);
        this.bounds = new RectF();
        this.mStatus = 0;
    }

    public void setTextContent(TextContent textContent) {
        boolean z;
        if (this.mTextContent == null) {
            this.mTextContent = textContent.m408clone();
            invalidateGlobleCache();
            return;
        }
        int i = 0;
        boolean z2 = textContent.mContent != null ? !textContent.mContent.equals(this.mTextContent.mContent) : this.mTextContent.mContent != null;
        boolean z3 = textContent.mArea != null ? !Helper.equals(textContent.mArea, this.mTextContent.mArea, 0.1f) : this.mTextContent.mArea != null;
        boolean z4 = textContent.mFontFamily != null ? !textContent.mFontFamily.equals(this.mTextContent.mFontFamily) : this.mTextContent.mFontFamily != null;
        boolean z5 = !Helper.equals(textContent.mFontSize, this.mTextContent.mFontSize, 0.1f);
        boolean z6 = textContent.mFontStyle != this.mTextContent.mFontStyle;
        boolean z7 = !Helper.equals(textContent.mSpacingMult, this.mTextContent.mSpacingMult, Float.MIN_VALUE);
        boolean z8 = !Helper.equals(textContent.mSpacingAdd, this.mTextContent.mSpacingAdd, Float.MIN_VALUE);
        boolean z9 = textContent.mLinesStart == null || textContent.mLinesStart.length != this.mTextContent.mLinesStart.length;
        if (!z9) {
            for (int i2 = 0; i2 < textContent.mLinesStart.length / 2; i2++) {
                if (textContent.mLinesStart[i2] != this.mTextContent.mLinesStart[i2]) {
                    z9 = true;
                    break;
                }
            }
        }
        boolean z10 = textContent.mLinesLeftBottom == null || textContent.mLinesLeftBottom.length != this.mTextContent.mLinesLeftBottom.length;
        if (z10) {
            z = z10;
        } else {
            while (true) {
                if (i >= textContent.mLinesLeftBottom.length / 2) {
                    z = z10;
                } else {
                    int i3 = i * 2;
                    if (Helper.equals(textContent.mLinesLeftBottom[i3], this.mTextContent.mLinesLeftBottom[i3], 0.1f)) {
                        int i4 = i3 + 1;
                        if (Helper.equals(textContent.mLinesLeftBottom[i4], this.mTextContent.mLinesLeftBottom[i4], 0.1f)) {
                            i++;
                        }
                    }
                    z = true;
                }
            }
        }
        this.mTextContent = textContent.m408clone();
        invalidateGlobleCache();
        if (z2) {
            fireAttrChangedEvent(19);
        }
        if (z3) {
            fireAttrChangedEvent(11);
        }
        if (z4) {
            fireAttrChangedEvent(12);
        }
        if (z5) {
            fireAttrChangedEvent(13);
        }
        if (z6) {
            fireAttrChangedEvent(14);
        }
        if (z7) {
            fireAttrChangedEvent(15);
        }
        if (z8) {
            fireAttrChangedEvent(16);
        }
        if (z9) {
            fireAttrChangedEvent(17);
        }
        if (z) {
            fireAttrChangedEvent(18);
        }
    }

    public TextContent getTextContent() {
        return this.mTextContent;
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public boolean contains(PointF pointF) {
        Region region = super.getRegion();
        return region != null && region.contains((int) pointF.x, (int) pointF.y);
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.ShapeNode, com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public RectF getPrimitiveBounds() {
        TextContent textContent = this.mTextContent;
        if (textContent == null || textContent.mArea == null) {
            return null;
        }
        this.bounds.set(this.mTextContent.mArea);
        this.bounds.inset(-2.0f, -2.0f);
        return this.mTextContent.mArea;
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.ShapeNode, com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public RectF getGeometryBounds() {
        return getPrimitiveBounds();
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.ShapeNode, com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public Path getOutline() {
        if (this.mTextContent == null) {
            return null;
        }
        if ((this.mDirtyFlags & 8) != 0) {
            int iWidth = (int) this.mTextContent.mArea.width();
            int iHeight = (int) this.mTextContent.mArea.height();
            Path path = this.mOutline;
            if (path == null) {
                this.mOutline = new Path();
            } else {
                path.rewind();
            }
            this.mOutline.addRect(this.mTextContent.mArea.left, this.mTextContent.mArea.top, this.mTextContent.mArea.left + iWidth, this.mTextContent.mArea.top + iHeight, Path.Direction.CW);
            this.mDirtyFlags &= -9;
        }
        return this.mOutline;
    }

    public RectF getGlobalEditArea() {
        if ((this.mDirtyFlags & 1) != 0) {
            RectF rectF = this.mTextContent.mArea;
            if (rectF != null) {
                RectF rectF2 = this.mGlobalEditArea;
                if (rectF2 == null) {
                    this.mGlobalEditArea = new RectF(rectF);
                } else {
                    rectF2.set(rectF);
                }
                Matrix globalTransform = getGlobalTransform(false);
                if (globalTransform != null) {
                    globalTransform.mapRect(this.mGlobalEditArea);
                }
            } else {
                RectF rectF3 = this.mGlobalEditArea;
                if (rectF3 != null) {
                    rectF3.setEmpty();
                }
            }
            this.mDirtyFlags &= -2;
        }
        return this.mGlobalEditArea;
    }

    public void setTextColor(int i) {
        super.setStrokeColor(i);
    }

    public int getTextColor() {
        return super.getStrokeColor();
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.ShapeNode
    public Paint.Style getStyle() {
        return Paint.Style.FILL;
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.ShapeNode, com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    protected void primitivePaint(Canvas canvas) {
        if (this.mPath != null) {
            synchronized (gPaint) {
                gPaint.setColor(this.mStrokeColor);
                canvas.drawPath(this.mPath, gPaint);
            }
        }
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    protected void invalidateGlobleCache() {
        super.invalidateGlobleCache();
        this.mDirtyFlags |= 13;
    }

    public static class TextContent implements Cloneable {
        public static final float DEFAULT_FONT_SIZE = 16.0f;
        public static final int DEFAULT_FONT_STYLE = 0;
        public static final float DEFAULT_SPACE_ADD = 0.0f;
        public static final float DEFAULT_SPACE_MULT = 1.0f;
        public static final float INVALIDE_SPACING = 888.0f;
        public RectF mArea;
        public String mContent;
        public String mFontFamily;
        public float mFontSize;
        public int mFontStyle;
        public float mSpacingAdd;
        public float mSpacingMult;
        public int[] mLinesStart = new int[0];
        public float[] mLinesLeftBottom = new float[0];

        public void setEditArea(RectF rectF) {
            RectF rectF2 = this.mArea;
            if (rectF2 == null) {
                this.mArea = new RectF(rectF);
            } else {
                rectF2.set(rectF);
            }
            if (this.mArea.width() < 16.0f) {
                RectF rectF3 = this.mArea;
                rectF3.right = rectF3.left + 16.0f;
            }
            if (this.mArea.height() < 16.0f) {
                RectF rectF4 = this.mArea;
                rectF4.bottom = rectF4.top + 16.0f;
            }
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public TextContent m408clone() {
            TextContent textContent;
            CloneNotSupportedException e;
            try {
                textContent = (TextContent) super.clone();
                try {
                    textContent.mArea = new RectF(this.mArea);
                } catch (CloneNotSupportedException e2) {
                    e = e2;
                    e.printStackTrace();
                }
            } catch (CloneNotSupportedException e3) {
                textContent = null;
                e = e3;
            }
            return textContent;
        }

        public void copyTo(TextContent textContent) {
            textContent.setEditArea(this.mArea);
            textContent.mContent = this.mContent;
            textContent.mFontFamily = this.mFontFamily;
            textContent.mFontSize = this.mFontSize;
            textContent.mFontStyle = this.mFontStyle;
            textContent.mLinesLeftBottom = this.mLinesLeftBottom;
            textContent.mLinesStart = this.mLinesStart;
            textContent.mSpacingAdd = this.mSpacingAdd;
            textContent.mSpacingMult = this.mSpacingMult;
        }
    }
}
