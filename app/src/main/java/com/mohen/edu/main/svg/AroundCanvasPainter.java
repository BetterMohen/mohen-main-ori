package com.mohen.edu.main.svg;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import com.ebensz.widget.inkBrowser.gvt.GraphicsNode;

/* JADX INFO: loaded from: classes.dex */
public class AroundCanvasPainter extends Drawable {
    static final float MIN_MOVE_DISTANCE = 1.0f;
    public static final float MIN_SIZE = 16.0f;
    static float[] _tempf = new float[2];
    private float inset;
    private int mColor;
    protected float mHeight;
    protected float mLeft;
    public GraphicsNode mNode;
    private Paint mPaint;
    private Path mPath;
    private Region mRegion;
    private float mStrokeWidth;
    protected float mTop;
    private Matrix mViewMatrix;
    protected float mWidth;
    protected float origionHeight;
    protected float origionWidth;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public AroundCanvasPainter(GraphicsNode graphicsNode) {
        this(graphicsNode, 5.0f);
    }

    public AroundCanvasPainter(GraphicsNode graphicsNode, float f) {
        this.mColor = -7829368;
        this.mStrokeWidth = 2.0f;
        this.mPaint = null;
        this.mViewMatrix = null;
        this.mWidth = 1.0f;
        this.mHeight = 1.0f;
        this.mLeft = 0.0f;
        this.mTop = 0.0f;
        this.mRegion = null;
        this.mNode = graphicsNode;
        this.inset = f;
        Paint paint = new Paint(1);
        this.mPaint = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeJoin(Paint.Join.ROUND);
        this.mPaint.setStrokeCap(Paint.Cap.ROUND);
        this.mPaint.setColor(this.mColor);
        this.mPaint.setStrokeWidth(this.mStrokeWidth);
        RectF rectF = new RectF(graphicsNode.getPrimitiveBounds());
        float fWidth = rectF.width();
        this.origionWidth = fWidth;
        this.mWidth = fWidth;
        float fHeight = rectF.height();
        this.origionHeight = fHeight;
        this.mHeight = fHeight;
        this.mLeft = rectF.left;
        this.mTop = rectF.top;
        this.mViewMatrix = new Matrix();
        Matrix matrix = new Matrix();
        Matrix globalTransform = graphicsNode.getGlobalTransform(false);
        if (globalTransform != null) {
            matrix.set(globalTransform);
        }
        PointF pointF = new PointF(this.mLeft + this.mWidth, this.mTop + this.mHeight);
        PointF pointF2 = new PointF(this.mLeft, this.mTop + this.mHeight);
        PointF pointF3 = new PointF(this.mLeft, this.mTop);
        tarnsformPonitF(matrix, pointF3);
        tarnsformPonitF(matrix, pointF2);
        tarnsformPonitF(matrix, pointF);
        float f2 = ((pointF.x - pointF2.x) * (pointF.x - pointF2.x)) + ((pointF.y - pointF2.y) * (pointF.y - pointF2.y));
        float f3 = ((pointF3.x - pointF2.x) * (pointF3.x - pointF2.x)) + ((pointF3.y - pointF2.y) * (pointF3.y - pointF2.y));
        float fSqrt = (float) Math.sqrt(f2);
        float fSqrt2 = (float) Math.sqrt(f3);
        float f4 = fSqrt / this.mWidth;
        float f5 = fSqrt2 / this.mHeight;
        float f6 = 2.0f * f;
        this.mWidth = (fSqrt + f6) / f4;
        this.mHeight = (fSqrt2 + f6) / f5;
        Path path = new Path();
        this.mPath = path;
        float f7 = this.mLeft;
        float f8 = this.mTop;
        path.addRect(f7, f8, f7 + this.mWidth, f8 + this.mHeight, Path.Direction.CW);
        this.mViewMatrix.set(matrix);
        float f9 = -f;
        this.mViewMatrix.preTranslate(f9 / f4, f9 / f5);
        this.mPath.transform(this.mViewMatrix);
        float f10 = this.mLeft;
        float f11 = this.mTop;
        rectF.set(f10, f11, this.mWidth + f10, this.mHeight + f11);
        this.mViewMatrix.mapRect(rectF);
        Rect rect = new Rect();
        rectF.inset(f9, f9);
        rectF.roundOut(rect);
        setBounds(rect);
        invalidateSelf();
    }

    public GraphicsNode getNode() {
        return this.mNode;
    }

    public Matrix getMatrix() {
        return this.mViewMatrix;
    }

    private Region geRegion() {
        if (this.mRegion == null && this.mPath != null) {
            this.mRegion = new Region();
            RectF rectF = new RectF();
            this.mPath.computeBounds(rectF, true);
            this.mRegion.setPath(this.mPath, new Region((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom));
        }
        return this.mRegion;
    }

    public void getDeleteItemPoint(PointF pointF) {
        pointF.x = this.mLeft;
        pointF.y = this.mTop;
        tarnsformPonitF(this.mViewMatrix, pointF);
    }

    public void getTranslateItemPoint(PointF pointF) {
        pointF.x = this.mLeft + this.mWidth;
        pointF.y = this.mTop + this.mHeight;
        tarnsformPonitF(this.mViewMatrix, pointF);
    }

    public void getDragItemPoint(PointF pointF) {
        pointF.x = this.mLeft + this.mWidth;
        pointF.y = this.mTop;
        tarnsformPonitF(this.mViewMatrix, pointF);
    }

    public boolean contains(int i, int i2) {
        Region regionGeRegion = geRegion();
        if (regionGeRegion != null) {
            return regionGeRegion.contains(i, i2);
        }
        return false;
    }

    public void getRotateItemPoint(PointF pointF) {
        pointF.x = this.mLeft;
        pointF.y = this.mTop + this.mHeight;
        tarnsformPonitF(this.mViewMatrix, pointF);
    }

    private static void tarnsformPonitF(Matrix matrix, PointF pointF) {
        _tempf[0] = pointF.x;
        _tempf[1] = pointF.y;
        matrix.mapPoints(_tempf);
        pointF.x = _tempf[0];
        pointF.y = _tempf[1];
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.mPath != null) {
            canvas.save();
            canvas.drawPath(this.mPath, this.mPaint);
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.mPaint.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.mPaint.setColorFilter(colorFilter);
    }
}
