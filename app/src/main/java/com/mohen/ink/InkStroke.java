package com.mohen.ink;

import android.graphics.Path;
import android.graphics.PathMeasure;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class InkStroke {
    public static final String META_INFO_USER_ID = "USER_ID";
    private List<InkPoint> points = new ArrayList();
    private HashMap<String, String> metaInfo = new HashMap<>();
    private InkDrawAttributes drawAttributes = new InkDrawAttributes();

    protected InkStroke() {
    }

    protected void addPoint(InkPoint inkPoint) {
        this.points.add(inkPoint);
        int size = this.points.size();
        if (size <= 1) {
            return;
        }
        if (size == 2) {
            float smoothingRatio = getDrawAttributes().getSmoothingRatio();
            InkPoint inkPoint2 = this.points.get(0);
            InkPoint inkPoint3 = this.points.get(1);
            inkPoint2.findControlPoints(null, inkPoint3, smoothingRatio);
            inkPoint3.findControlPoints(inkPoint2, null, smoothingRatio);
            return;
        }
        float smoothingRatio2 = getDrawAttributes().getSmoothingRatio();
        InkPoint inkPoint4 = this.points.get(size - 3);
        InkPoint inkPoint5 = this.points.get(size - 2);
        InkPoint inkPoint6 = this.points.get(size - 1);
        inkPoint5.findControlPoints(inkPoint4, inkPoint6, smoothingRatio2);
        inkPoint6.findControlPoints(inkPoint5, null, smoothingRatio2);
    }

    public List<InkPoint> getInkPoints() {
        return new ArrayList(this.points);
    }

    public InkDrawAttributes getDrawAttributes() {
        return this.drawAttributes;
    }

    public void setDrawAttributes(InkDrawAttributes inkDrawAttributes) {
        this.drawAttributes = inkDrawAttributes;
    }

    public Path getPath() {
        int size = this.points.size();
        Path path = new Path();
        if (size == 1) {
            path.addCircle(this.points.get(0).x, this.points.get(0).y, getDrawAttributes().getStrokeWidth(), Path.Direction.CW);
        } else if (size > 1) {
            for (int i = 0; i < size; i++) {
                InkPoint inkPoint = this.points.get(i);
                if (i == 0) {
                    path.moveTo(inkPoint.x, inkPoint.y);
                } else {
                    path.lineTo(inkPoint.x, inkPoint.y);
                }
            }
        }
        return path;
    }

    public boolean isPointInStroke(InkPoint inkPoint) {
        if (inkPoint == null) {
            return false;
        }
        Path path = new Path();
        path.addCircle(inkPoint.x, inkPoint.y, 4.0f, Path.Direction.CW);
        path.op(getPath(), Path.Op.INTERSECT);
        boolean z = !path.isEmpty();
        if (!z) {
            PathMeasure pathMeasure = new PathMeasure(getPath(), false);
            float length = pathMeasure.getLength() / 10;
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < 10; i++) {
                float[] fArr = new float[2];
                pathMeasure.getPosTan(i * length, fArr, null);
                arrayList.add(new InkPoint(fArr[0], fArr[1], 0.0f));
            }
            float length2 = pathMeasure.getLength() / 20;
            for (int i2 = 0; i2 < 10; i2++) {
                if (inkPoint.x > ((InkPoint) arrayList.get(i2)).x - length2 && inkPoint.x < ((InkPoint) arrayList.get(i2)).x + length2 && inkPoint.y > ((InkPoint) arrayList.get(i2)).y - length2 && inkPoint.y < ((InkPoint) arrayList.get(i2)).y + length2) {
                    z = true;
                }
            }
        }
        return z;
    }

    public HashMap<String, String> getMetaInfo() {
        return (HashMap) this.metaInfo.clone();
    }

    public void putMetaInfo(String str, String str2) {
        this.metaInfo.put(str, str2);
    }
}
