package com.itextpdf.awt.geom;

import com.itextpdf.text.error_messages.MessageLocalization;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public class PolylineShapeIterator implements java.awt.geom.PathIterator {
    protected java.awt.geom.AffineTransform affine;
    protected int index;
    protected PolylineShape poly;

    public int getWindingRule() {
        return 1;
    }

    PolylineShapeIterator(PolylineShape polylineShape, java.awt.geom.AffineTransform affineTransform) {
        this.poly = polylineShape;
        this.affine = affineTransform;
    }

    public int currentSegment(double[] dArr) {
        if (isDone()) {
            throw new NoSuchElementException(MessageLocalization.getComposedMessage("line.iterator.out.of.bounds", new Object[0]));
        }
        int i = this.index == 0 ? 0 : 1;
        dArr[0] = this.poly.f134x[this.index];
        dArr[1] = this.poly.f135y[this.index];
        java.awt.geom.AffineTransform affineTransform = this.affine;
        if (affineTransform != null) {
            affineTransform.transform(dArr, 0, dArr, 0, 1);
        }
        return i;
    }

    public int currentSegment(float[] fArr) {
        if (isDone()) {
            throw new NoSuchElementException(MessageLocalization.getComposedMessage("line.iterator.out.of.bounds", new Object[0]));
        }
        int i = this.index == 0 ? 0 : 1;
        fArr[0] = this.poly.f134x[this.index];
        fArr[1] = this.poly.f135y[this.index];
        java.awt.geom.AffineTransform affineTransform = this.affine;
        if (affineTransform != null) {
            affineTransform.transform(fArr, 0, fArr, 0, 1);
        }
        return i;
    }

    public boolean isDone() {
        return this.index >= this.poly.f133np;
    }

    public void next() {
        this.index++;
    }
}
