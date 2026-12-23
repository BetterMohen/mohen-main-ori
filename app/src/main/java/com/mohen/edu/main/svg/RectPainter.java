package com.mohen.edu.main.svg;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.ebensz.util.Helper;

/* JADX INFO: loaded from: classes.dex */
public class RectPainter extends ShapePainter {
    protected PointF mNorthEast;
    protected PointF mNorthWest;
    protected float mOriginBottom;
    protected float mOriginRight;
    protected PointF mSouthEast;
    protected PointF mSouthWest;
    private RectF mTempRectF;

    public RectPainter() {
        this.mOriginRight = -1.0f;
        this.mOriginBottom = -1.0f;
        this.mNorthWest = new PointF();
        this.mNorthEast = new PointF();
        this.mSouthWest = new PointF();
        this.mSouthEast = new PointF();
        this.mTempRectF = new RectF();
    }

    public RectPainter(Path path) {
        this(path, (Matrix) null);
    }

    public RectPainter(Path path, Matrix matrix) {
        this.mOriginRight = -1.0f;
        this.mOriginBottom = -1.0f;
        this.mNorthWest = new PointF();
        this.mNorthEast = new PointF();
        this.mSouthWest = new PointF();
        this.mSouthEast = new PointF();
        this.mTempRectF = new RectF();
        setRectShape(path, matrix);
    }

    public RectPainter(float f, float f2) {
        this.mOriginRight = -1.0f;
        this.mOriginBottom = -1.0f;
        this.mNorthWest = new PointF();
        this.mNorthEast = new PointF();
        this.mSouthWest = new PointF();
        this.mSouthEast = new PointF();
        this.mTempRectF = new RectF();
        setRectShape(f, f2, null);
    }

    public RectPainter(float f, float f2, Matrix matrix) {
        this.mOriginRight = -1.0f;
        this.mOriginBottom = -1.0f;
        this.mNorthWest = new PointF();
        this.mNorthEast = new PointF();
        this.mSouthWest = new PointF();
        this.mSouthEast = new PointF();
        this.mTempRectF = new RectF();
        setRectShape(f, f2, matrix);
    }

    public RectPainter(RectF rectF) {
        this.mOriginRight = -1.0f;
        this.mOriginBottom = -1.0f;
        this.mNorthWest = new PointF();
        this.mNorthEast = new PointF();
        this.mSouthWest = new PointF();
        this.mSouthEast = new PointF();
        this.mTempRectF = new RectF();
        setRectShape(rectF);
    }

    public void setRectShape(Path path, Matrix matrix) {
        resetModified();
        this.mOriginShape.set(path);
        if (matrix == null) {
            this.mOriginMatrix.reset();
        } else {
            this.mOriginMatrix.set(matrix);
        }
        this.mOriginShape.computeBounds(this.mTempRectF, true);
        this.mOriginLeft = 0.0f;
        this.mOriginTop = 0.0f;
        this.mOriginRight = this.mTempRectF.width();
        this.mOriginBottom = this.mTempRectF.height();
    }

    public void setRectShape(RectF rectF) {
        setRectShape(rectF.left, rectF.top, rectF.bottom, rectF.right);
    }

    public void setRectShape(float f, float f2, float f3, float f4) {
        this.mOriginLeft = 0.0f;
        this.mOriginTop = 0.0f;
        this.mOriginRight = f4 - f;
        this.mOriginBottom = f3 - f2;
        this.mOriginShape.addRect(this.mOriginLeft, this.mOriginTop, this.mOriginRight, this.mOriginBottom, Path.Direction.CW);
        this.mOriginMatrix.setTranslate(f, f2);
        resetModified();
    }

    public void setRectShape(float f, float f2, Matrix matrix) {
        resetModified();
        this.mOriginShape.addRect(0.0f, 0.0f, f, f2, Path.Direction.CW);
        this.mOriginLeft = 0.0f;
        this.mOriginTop = 0.0f;
        this.mOriginRight = f;
        this.mOriginBottom = f2;
        if (matrix == null) {
            this.mOriginMatrix.reset();
        } else {
            this.mOriginMatrix.set(matrix);
        }
        resetModified();
    }

    @Override // com.mohen.edu.main.svg.ShapePainter
    protected void doModifiedShape() {
        super.doModifiedShape();
        this.mNorthWest.x = this.mOriginLeft;
        this.mNorthWest.y = this.mOriginTop;
        this.mNorthEast.x = this.mOriginRight;
        this.mNorthEast.y = this.mOriginTop;
        this.mSouthWest.x = this.mOriginLeft;
        this.mSouthWest.y = this.mOriginBottom;
        this.mSouthEast.x = this.mOriginRight;
        this.mSouthEast.y = this.mOriginBottom;
        Matrix matrix = this.mViewMatrix;
        PointF pointF = this.mNorthWest;
        Helper.transform(matrix, pointF, pointF);
        Matrix matrix2 = this.mViewMatrix;
        PointF pointF2 = this.mNorthEast;
        Helper.transform(matrix2, pointF2, pointF2);
        Matrix matrix3 = this.mViewMatrix;
        PointF pointF3 = this.mSouthWest;
        Helper.transform(matrix3, pointF3, pointF3);
        Matrix matrix4 = this.mViewMatrix;
        PointF pointF4 = this.mSouthEast;
        Helper.transform(matrix4, pointF4, pointF4);
    }

    public PointF getNorthWestPointF() {
        super.validate();
        return this.mNorthWest;
    }

    public PointF getNorthEastPointF() {
        super.validate();
        return this.mNorthEast;
    }

    public PointF getSouthWestPointF() {
        super.validate();
        return this.mSouthWest;
    }

    public PointF getSouthEastPointF() {
        super.validate();
        return this.mSouthEast;
    }

    public RectPainter toTransformRectPainter() {
        RectPainter rectPainter = new RectPainter();
        rectPainter.mOriginShape.set(this.mOriginShape);
        rectPainter.mOriginMatrix.set(getViewMatrix());
        rectPainter.mOriginLeft = this.mOriginLeft;
        rectPainter.mOriginTop = this.mOriginTop;
        rectPainter.mOriginRight = this.mOriginRight;
        rectPainter.mOriginBottom = this.mOriginBottom;
        return rectPainter;
    }
}
