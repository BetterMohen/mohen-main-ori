package com.mohen.edu.main.svg;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public class ShapePainter extends Drawable {
    private static final int DEFAULT_PAINT_COLOR = -7829368;
    private static final float DEFAULT_PAINT_STROKE_WIDTH = 2.0f;
    private static final int DIRTY_INSET = 2;
    static final float MIN_MOVE_DISTANCE = 1.0f;
    protected boolean isModified;
    protected float mOriginLeft;
    protected Matrix mOriginMatrix;
    protected Path mOriginShape;
    protected float mOriginTop;
    protected Paint mPaint;
    protected Region mRegion;
    private RectF mTempRectF;
    protected Matrix mViewMatrix;
    protected Path mViewShape;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public ShapePainter() {
        this(null, null, null);
    }

    public ShapePainter(Path path) {
        this(path, null, null);
    }

    public ShapePainter(Path path, Matrix matrix) {
        this(path, matrix, null);
    }

    public ShapePainter(Path path, Matrix matrix, Paint paint) {
        this.mOriginLeft = 0.0f;
        this.mOriginTop = 0.0f;
        this.isModified = true;
        this.mViewMatrix = new Matrix();
        this.mViewShape = new Path();
        this.mRegion = null;
        this.mTempRectF = new RectF();
        this.mOriginLeft = 0.0f;
        this.mOriginTop = 0.0f;
        if (path == null) {
            this.mOriginShape = new Path();
        } else {
            this.mOriginShape = path;
        }
        if (matrix == null) {
            this.mOriginMatrix = new Matrix();
        } else {
            this.mOriginMatrix = matrix;
        }
        if (paint == null) {
            Paint paint2 = new Paint(1);
            this.mPaint = paint2;
            paint2.setStyle(Paint.Style.STROKE);
            this.mPaint.setStrokeJoin(Paint.Join.ROUND);
            this.mPaint.setStrokeCap(Paint.Cap.ROUND);
            this.mPaint.setColor(DEFAULT_PAINT_COLOR);
            this.mPaint.setStrokeWidth(2.0f);
        }
        resetModified();
    }

    public Paint getPaint() {
        return this.mPaint;
    }

    public void setPaint(Paint paint) {
        this.mPaint = paint;
    }

    public void doResize(Matrix matrix) {
        this.isModified = true;
        this.mViewMatrix.preConcat(matrix);
    }

    public void doTransForm(Matrix matrix) {
        this.isModified = true;
        this.mViewMatrix.postConcat(matrix);
    }

    public void doTranslate(float f, float f2) {
        if (Math.abs(f) >= 1.0f || Math.abs(f2) >= 1.0f) {
            this.isModified = true;
            this.mViewMatrix.postTranslate(f, f2);
        }
    }

    public Matrix getViewMatrix() {
        validate();
        return this.mViewMatrix;
    }

    public Path getViewShape(boolean z) {
        validate();
        if (!z) {
            return this.mViewShape;
        }
        return new Path(this.mViewShape);
    }

    protected void validate() {
        if (this.isModified) {
            doModifiedShape();
        }
    }

    protected void doModifiedShape() {
        invalidateSelf();
        this.mOriginShape.transform(this.mViewMatrix, this.mViewShape);
        this.mViewShape.computeBounds(this.mTempRectF, false);
        this.mTempRectF.inset(-2.0f, -2.0f);
        super.setBounds((int) this.mTempRectF.left, (int) this.mTempRectF.top, (int) this.mTempRectF.right, (int) this.mTempRectF.bottom);
        invalidateSelf();
        this.isModified = false;
        this.mRegion = null;
    }

    public void resetModified() {
        this.mViewMatrix.set(this.mOriginMatrix);
        this.mViewShape.reset();
    }

    public Region getRegion() {
        validate();
        if (this.mRegion == null && this.mViewShape != null) {
            this.mRegion = new Region();
            RectF rectF = new RectF();
            this.mViewShape.computeBounds(rectF, true);
            this.mRegion.setPath(this.mViewShape, new Region((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom));
        }
        return this.mRegion;
    }

    public boolean contains(int i, int i2) {
        Region region = getRegion();
        if (region != null) {
            return region.contains(i, i2);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        validate();
        canvas.drawPath(getViewShape(false), this.mPaint);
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
