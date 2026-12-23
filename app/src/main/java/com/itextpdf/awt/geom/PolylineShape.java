package com.itextpdf.awt.geom;

/* JADX INFO: loaded from: classes.dex */
public class PolylineShape implements java.awt.Shape {

    /* JADX INFO: renamed from: np */
    protected int f133np;

    /* JADX INFO: renamed from: x */
    protected int[] f134x;

    /* JADX INFO: renamed from: y */
    protected int[] f135y;

    public boolean contains(double d, double d2) {
        return false;
    }

    public boolean contains(double d, double d2, double d3, double d4) {
        return false;
    }

    public boolean contains(java.awt.geom.Point2D point2D) {
        return false;
    }

    public boolean contains(java.awt.geom.Rectangle2D rectangle2D) {
        return false;
    }

    public PolylineShape(int[] iArr, int[] iArr2, int i) {
        this.f133np = i;
        int[] iArr3 = new int[i];
        this.f134x = iArr3;
        this.f135y = new int[i];
        System.arraycopy(iArr, 0, iArr3, 0, i);
        System.arraycopy(iArr2, 0, this.f135y, 0, this.f133np);
    }

    public java.awt.geom.Rectangle2D getBounds2D() {
        int[] iArrRect = rect();
        if (iArrRect == null) {
            return null;
        }
        return new java.awt.geom.Rectangle2D.Double(iArrRect[0], iArrRect[1], iArrRect[2], iArrRect[3]);
    }

    public java.awt.Rectangle getBounds() {
        return getBounds2D().getBounds();
    }

    private int[] rect() {
        if (this.f133np == 0) {
            return null;
        }
        int[] iArr = this.f134x;
        int i = iArr[0];
        int[] iArr2 = this.f135y;
        int i2 = iArr2[0];
        int i3 = iArr[0];
        int i4 = iArr2[0];
        for (int i5 = 1; i5 < this.f133np; i5++) {
            int[] iArr3 = this.f134x;
            if (iArr3[i5] < i) {
                i = iArr3[i5];
            } else if (iArr3[i5] > i3) {
                i3 = iArr3[i5];
            }
            int[] iArr4 = this.f135y;
            if (iArr4[i5] < i2) {
                i2 = iArr4[i5];
            } else if (iArr4[i5] > i4) {
                i4 = iArr4[i5];
            }
        }
        return new int[]{i, i2, i3 - i, i4 - i2};
    }

    public boolean intersects(double d, double d2, double d3, double d4) {
        return intersects(new java.awt.geom.Rectangle2D.Double(d, d2, d3, d4));
    }

    public boolean intersects(java.awt.geom.Rectangle2D rectangle2D) {
        if (this.f133np == 0) {
            return false;
        }
        int[] iArr = this.f134x;
        double d = iArr[0];
        int[] iArr2 = this.f135y;
        java.awt.geom.Line2D.Double r1 = new java.awt.geom.Line2D.Double(d, iArr2[0], iArr[0], iArr2[0]);
        for (int i = 1; i < this.f133np; i++) {
            int[] iArr3 = this.f134x;
            int i2 = i - 1;
            double d2 = iArr3[i2];
            int[] iArr4 = this.f135y;
            r1.setLine(d2, iArr4[i2], iArr3[i], iArr4[i]);
            if (r1.intersects(rectangle2D)) {
                return true;
            }
        }
        return false;
    }

    public java.awt.geom.PathIterator getPathIterator(java.awt.geom.AffineTransform affineTransform) {
        return new PolylineShapeIterator(this, affineTransform);
    }

    public java.awt.geom.PathIterator getPathIterator(java.awt.geom.AffineTransform affineTransform, double d) {
        return new PolylineShapeIterator(this, affineTransform);
    }
}
