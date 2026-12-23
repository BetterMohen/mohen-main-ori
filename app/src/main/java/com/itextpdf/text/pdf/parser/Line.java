package com.itextpdf.text.pdf.parser;

import com.itextpdf.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Line implements Shape {

    /* JADX INFO: renamed from: p1 */
    private final Point2D f484p1;

    /* JADX INFO: renamed from: p2 */
    private final Point2D f485p2;

    public Line() {
        this(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public Line(float f, float f2, float f3, float f4) {
        this.f484p1 = new Point2D.Float(f, f2);
        this.f485p2 = new Point2D.Float(f3, f4);
    }

    public Line(Point2D point2D, Point2D point2D2) {
        this((float) point2D.getX(), (float) point2D.getY(), (float) point2D2.getX(), (float) point2D2.getY());
    }

    @Override // com.itextpdf.text.pdf.parser.Shape
    public List<Point2D> getBasePoints() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(this.f484p1);
        arrayList.add(this.f485p2);
        return arrayList;
    }
}
