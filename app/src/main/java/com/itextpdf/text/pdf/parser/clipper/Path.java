package com.itextpdf.text.pdf.parser.clipper;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public class Path extends ArrayList<Point.LongPoint> {
    private static final long serialVersionUID = -7120161578077546673L;

    static class Join {
        private Point.LongPoint offPt;
        OutPt outPt1;
        OutPt outPt2;

        Join() {
        }

        public Point.LongPoint getOffPt() {
            return this.offPt;
        }

        public void setOffPt(Point.LongPoint longPoint) {
            this.offPt = longPoint;
        }
    }

    static class OutPt {
        int idx;
        OutPt next;
        OutPt prev;

        /* JADX INFO: renamed from: pt */
        protected Point.LongPoint f497pt;

        OutPt() {
        }

        public static OutRec getLowerMostRec(OutRec outRec, OutRec outRec2) {
            if (outRec.bottomPt == null) {
                outRec.bottomPt = outRec.pts.getBottomPt();
            }
            if (outRec2.bottomPt == null) {
                outRec2.bottomPt = outRec2.pts.getBottomPt();
            }
            OutPt outPt = outRec.bottomPt;
            OutPt outPt2 = outRec2.bottomPt;
            if (outPt.getPt().getY() > outPt2.getPt().getY()) {
                return outRec;
            }
            if (outPt.getPt().getY() < outPt2.getPt().getY()) {
                return outRec2;
            }
            if (outPt.getPt().getX() < outPt2.getPt().getX()) {
                return outRec;
            }
            if (outPt.getPt().getX() <= outPt2.getPt().getX() && outPt.next != outPt) {
                return (outPt2.next == outPt2 || isFirstBottomPt(outPt, outPt2)) ? outRec : outRec2;
            }
            return outRec2;
        }

        private static boolean isFirstBottomPt(OutPt outPt, OutPt outPt2) {
            OutPt outPt3 = outPt.prev;
            while (outPt3.getPt().equals(outPt.getPt()) && !outPt3.equals(outPt)) {
                outPt3 = outPt3.prev;
            }
            double dAbs = Math.abs(Point.LongPoint.getDeltaX(outPt.getPt(), outPt3.getPt()));
            OutPt outPt4 = outPt.next;
            while (outPt4.getPt().equals(outPt.getPt()) && !outPt4.equals(outPt)) {
                outPt4 = outPt4.next;
            }
            double dAbs2 = Math.abs(Point.LongPoint.getDeltaX(outPt.getPt(), outPt4.getPt()));
            OutPt outPt5 = outPt2.prev;
            while (outPt5.getPt().equals(outPt2.getPt()) && !outPt5.equals(outPt2)) {
                outPt5 = outPt5.prev;
            }
            double dAbs3 = Math.abs(Point.LongPoint.getDeltaX(outPt2.getPt(), outPt5.getPt()));
            OutPt outPt6 = outPt2.next;
            while (outPt6.getPt().equals(outPt2.getPt()) && outPt6.equals(outPt2)) {
                outPt6 = outPt6.next;
            }
            double dAbs4 = Math.abs(Point.LongPoint.getDeltaX(outPt2.getPt(), outPt6.getPt()));
            return (dAbs >= dAbs3 && dAbs >= dAbs4) || (dAbs2 >= dAbs3 && dAbs2 >= dAbs4);
        }

        public OutPt duplicate(boolean z) {
            OutPt outPt = new OutPt();
            outPt.setPt(new Point.LongPoint(getPt()));
            outPt.idx = this.idx;
            if (z) {
                outPt.next = this.next;
                outPt.prev = this;
                this.next.prev = outPt;
                this.next = outPt;
            } else {
                outPt.prev = this.prev;
                outPt.next = this;
                this.prev.next = outPt;
                this.prev = outPt;
            }
            return outPt;
        }

        /* JADX WARN: Code duplicated, block: B:6:0x001b  */
        OutPt getBottomPt() {
            OutPt outPt = this.next;
            OutPt outPt2 = this;
            OutPt outPt3 = null;
            while (outPt != outPt2) {
                if (outPt.getPt().getY() > outPt2.getPt().getY()) {
                    outPt2 = outPt;
                    outPt3 = null;
                } else if (outPt.getPt().getY() == outPt2.getPt().getY() && outPt.getPt().getX() <= outPt2.getPt().getX()) {
                    if (outPt.getPt().getX() < outPt2.getPt().getX()) {
                        outPt2 = outPt;
                        outPt3 = null;
                    } else if (outPt.next != outPt2 && outPt.prev != outPt2) {
                        outPt3 = outPt;
                    }
                }
                outPt = outPt.next;
            }
            if (outPt3 != null) {
                while (outPt3 != outPt) {
                    if (!isFirstBottomPt(outPt, outPt3)) {
                        outPt2 = outPt3;
                    }
                    outPt3 = outPt3.next;
                    while (!outPt3.getPt().equals(outPt2.getPt())) {
                        outPt3 = outPt3.next;
                    }
                }
            }
            return outPt2;
        }

        public int getPointCount() {
            int i = 0;
            OutPt outPt = this;
            do {
                i++;
                outPt = outPt.next;
                if (outPt == this) {
                    break;
                }
            } while (outPt != null);
            return i;
        }

        public Point.LongPoint getPt() {
            return this.f497pt;
        }

        public void reversePolyPtLinks() {
            OutPt outPt = this;
            while (true) {
                OutPt outPt2 = outPt.next;
                outPt.next = outPt.prev;
                outPt.prev = outPt2;
                if (outPt2 == this) {
                    return;
                } else {
                    outPt = outPt2;
                }
            }
        }

        public void setPt(Point.LongPoint longPoint) {
            this.f497pt = longPoint;
        }
    }

    protected static class Maxima {
        protected Maxima Next;
        protected Maxima Prev;

        /* JADX INFO: renamed from: X */
        protected long f496X;

        protected Maxima() {
        }
    }

    static class OutRec {
        int Idx;
        OutPt bottomPt;
        OutRec firstLeft;
        boolean isHole;
        boolean isOpen;
        PolyNode polyNode;
        protected OutPt pts;

        OutRec() {
        }

        public double area() {
            OutPt outPt = this.pts;
            double x = 0.0d;
            if (outPt == null) {
                return 0.0d;
            }
            do {
                x += (outPt.prev.getPt().getX() + outPt.getPt().getX()) * (outPt.prev.getPt().getY() - outPt.getPt().getY());
                outPt = outPt.next;
            } while (outPt != this.pts);
            return x * 0.5d;
        }

        public void fixHoleLinkage() {
            OutRec outRec = this.firstLeft;
            if (outRec != null) {
                if (this.isHole == outRec.isHole || outRec.pts == null) {
                    while (outRec != null && (outRec.isHole == this.isHole || outRec.pts == null)) {
                        outRec = outRec.firstLeft;
                    }
                    this.firstLeft = outRec;
                }
            }
        }

        public OutPt getPoints() {
            return this.pts;
        }

        public void setPoints(OutPt outPt) {
            this.pts = outPt;
        }
    }

    private static OutPt excludeOp(OutPt outPt) {
        OutPt outPt2 = outPt.prev;
        outPt2.next = outPt.next;
        outPt.next.prev = outPt2;
        outPt2.idx = 0;
        return outPt2;
    }

    public Path() {
    }

    public Path(Point.LongPoint[] longPointArr) {
        this();
        for (Point.LongPoint longPoint : longPointArr) {
            add(longPoint);
        }
    }

    public Path(int i) {
        super(i);
    }

    public Path(Collection<? extends Point.LongPoint> collection) {
        super(collection);
    }

    public double area() {
        int size = size();
        double x = 0.0d;
        if (size < 3) {
            return 0.0d;
        }
        int i = size - 1;
        for (int i2 = 0; i2 < size; i2++) {
            x += (get(i).getX() + get(i2).getX()) * (get(i).getY() - get(i2).getY());
            i = i2;
        }
        return (-x) * 0.5d;
    }

    public Path cleanPolygon() {
        return cleanPolygon(1.415d);
    }

    public Path cleanPolygon(double d) {
        int size = size();
        if (size == 0) {
            return new Path();
        }
        OutPt[] outPtArr = new OutPt[size];
        for (int i = 0; i < size; i++) {
            outPtArr[i] = new OutPt();
        }
        int i2 = 0;
        while (i2 < size) {
            outPtArr[i2].f497pt = get(i2);
            int i3 = i2 + 1;
            outPtArr[i2].next = outPtArr[i3 % size];
            outPtArr[i2].next.prev = outPtArr[i2];
            outPtArr[i2].idx = 0;
            i2 = i3;
        }
        double d2 = d * d;
        OutPt outPtExcludeOp = outPtArr[0];
        while (outPtExcludeOp.idx == 0 && outPtExcludeOp.next != outPtExcludeOp.prev) {
            if (Point.arePointsClose(outPtExcludeOp.f497pt, outPtExcludeOp.prev.f497pt, d2)) {
                outPtExcludeOp = excludeOp(outPtExcludeOp);
            } else if (Point.arePointsClose(outPtExcludeOp.prev.f497pt, outPtExcludeOp.next.f497pt, d2)) {
                excludeOp(outPtExcludeOp.next);
                outPtExcludeOp = excludeOp(outPtExcludeOp);
                size -= 2;
            } else if (Point.slopesNearCollinear(outPtExcludeOp.prev.f497pt, outPtExcludeOp.f497pt, outPtExcludeOp.next.f497pt, d2)) {
                outPtExcludeOp = excludeOp(outPtExcludeOp);
            } else {
                outPtExcludeOp.idx = 1;
                outPtExcludeOp = outPtExcludeOp.next;
            }
            size--;
        }
        if (size < 3) {
            size = 0;
        }
        Path path = new Path(size);
        for (int i4 = 0; i4 < size; i4++) {
            path.add(outPtExcludeOp.f497pt);
            outPtExcludeOp = outPtExcludeOp.next;
        }
        return path;
    }

    public int isPointInPolygon(Point.LongPoint longPoint) {
        int i;
        int size = size();
        if (size < 3) {
            return 0;
        }
        Point.LongPoint longPoint2 = get(0);
        int i2 = 0;
        int i3 = 1;
        while (i3 <= size) {
            Point.LongPoint longPoint3 = i3 == size ? get(0) : get(i3);
            if (longPoint3.getY() == longPoint.getY()) {
                if (longPoint3.getX() != longPoint.getX()) {
                    if (longPoint2.getY() == longPoint.getY()) {
                        if ((longPoint3.getX() > longPoint.getX()) == (longPoint2.getX() < longPoint.getX())) {
                        }
                    }
                }
                return -1;
            }
            if ((longPoint2.getY() < longPoint.getY()) == (longPoint3.getY() < longPoint.getY())) {
                i = i3;
            } else if (longPoint2.getX() < longPoint.getX()) {
                i = i3;
                if (longPoint3.getX() > longPoint.getX()) {
                    double x = ((longPoint2.getX() - longPoint.getX()) * (longPoint3.getY() - longPoint.getY())) - ((longPoint3.getX() - longPoint.getX()) * (longPoint2.getY() - longPoint.getY()));
                    if (x == 0.0d) {
                        return -1;
                    }
                    if ((x > 0.0d) == (longPoint3.getY() > longPoint2.getY())) {
                        i2 = 1 - i2;
                    }
                } else {
                    continue;
                }
            } else if (longPoint3.getX() > longPoint.getX()) {
                i2 = 1 - i2;
                i = i3;
            } else {
                i = i3;
                double x2 = ((longPoint2.getX() - longPoint.getX()) * (longPoint3.getY() - longPoint.getY())) - ((longPoint3.getX() - longPoint.getX()) * (longPoint2.getY() - longPoint.getY()));
                if (x2 == 0.0d) {
                    return -1;
                }
                if ((x2 > 0.0d) == (longPoint3.getY() > longPoint2.getY())) {
                    i2 = 1 - i2;
                }
            }
            i3 = i + 1;
            longPoint2 = longPoint3;
        }
        return i2;
    }

    public boolean orientation() {
        return area() >= 0.0d;
    }

    public void reverse() {
        Collections.reverse(this);
    }

    public Path TranslatePath(Point.LongPoint longPoint) {
        Path path = new Path(size());
        for (int i = 0; i < size(); i++) {
            path.add(new Point.LongPoint(get(i).getX() + longPoint.getX(), get(i).getY() + longPoint.getY()));
        }
        return path;
    }
}
