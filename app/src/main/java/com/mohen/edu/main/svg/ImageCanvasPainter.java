package com.mohen.edu.main.svg;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import com.ebensz.util.Helper;
import com.ebensz.widget.svgBrowser.gvt.ImageNode;

/* JADX INFO: loaded from: classes.dex */
public class ImageCanvasPainter extends AroundCanvasPainter {
    private static final Paint paint;
    Bitmap bitMap;
    private Rect mTmpRect;
    private RectF mTmpRectF;
    private Matrix mViewMatrix;
    protected Matrix totalMatrix;

    static {
        Paint paint2 = new Paint();
        paint = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    public ImageCanvasPainter(ImageNode imageNode) {
        super(imageNode);
        this.bitMap = null;
        this.mViewMatrix = new Matrix();
        this.mTmpRectF = new RectF();
        this.mTmpRect = new Rect();
        this.totalMatrix = new Matrix();
        this.bitMap = imageNode.getBitmap();
        this.mViewMatrix.set(imageNode.getGlobalTransform(false));
        this.totalMatrix.set(this.mViewMatrix);
    }

    public void setTransform(Matrix matrix, boolean z) {
        this.totalMatrix.set(this.mViewMatrix);
        if (matrix != null) {
            if (!z) {
                this.totalMatrix.postConcat(matrix);
            } else {
                this.totalMatrix.preConcat(matrix);
            }
        }
        invalidateSelf();
        this.mTmpRectF.set(0.0f, 0.0f, this.origionWidth, this.origionHeight);
        this.totalMatrix.mapRect(this.mTmpRectF);
        this.mTmpRectF.inset(-2.0f, -2.0f);
        this.mTmpRectF.roundOut(this.mTmpRect);
        super.setBounds(this.mTmpRect);
        invalidateSelf();
    }

    public void setPosition(float f, float f2) {
        float[] fArr = {this.mLeft, this.mTop};
        if (fArr[0] == f && fArr[1] == f2) {
            return;
        }
        invalidateSelf();
        this.totalMatrix.set(this.mViewMatrix);
        this.totalMatrix.postTranslate(f - fArr[0], f2 - fArr[1]);
        this.mTmpRectF.set(0.0f, 0.0f, this.origionWidth, this.origionHeight);
        this.totalMatrix.mapRect(this.mTmpRectF);
        this.mTmpRectF.inset(-2.0f, -2.0f);
        this.mTmpRectF.roundOut(this.mTmpRect);
        super.setBounds(this.mTmpRect);
        invalidateSelf();
    }

    @Override // com.mohen.edu.main.svg.AroundCanvasPainter
    public void getRotateItemPoint(PointF pointF) {
        pointF.x = this.mLeft;
        pointF.y = this.mTop + this.mHeight;
        Helper.transform(this.totalMatrix, pointF, pointF);
    }

    @Override // com.mohen.edu.main.svg.AroundCanvasPainter, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.drawBitmap(this.bitMap, this.totalMatrix, paint);
    }
}
