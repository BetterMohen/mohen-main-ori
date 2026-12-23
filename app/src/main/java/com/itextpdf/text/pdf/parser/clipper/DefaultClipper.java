package com.itextpdf.text.pdf.parser.clipper;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public class DefaultClipper extends ClipperBase {
    private static final Logger LOGGER = Logger.getLogger(DefaultClipper.class.getName());
    private Edge activeEdges;
    private Clipper.PolyFillType clipFillType;
    private Clipper.ClipType clipType;
    private final List<Path.Join> ghostJoins;
    private final List<IntersectNode> intersectList;
    private final Comparator<IntersectNode> intersectNodeComparer;
    private final List<Path.Join> joins;
    private Path.Maxima maxima;
    protected final List<Path.OutRec> polyOuts;
    private final boolean reverseSolution;
    private ClipperBase.Scanbeam scanbeam;
    private Edge sortedEdges;
    private final boolean strictlySimple;
    private Clipper.PolyFillType subjFillType;
    private boolean usingPolyTree;
    public Clipper.ZFillCallback zFillFunction;

    private boolean doHorzSegmentsOverlap(long j, long j2, long j3, long j4) {
        if (j > j2) {
            j = j2;
            j2 = j;
        }
        if (j3 <= j4) {
            j3 = j4;
            j4 = j3;
        }
        return j < j3 && j4 < j2;
    }

    private class IntersectNode {
        Edge Edge2;
        Edge edge1;

        /* JADX INFO: renamed from: pt */
        private Point.LongPoint f494pt;

        private IntersectNode() {
        }

        public Point.LongPoint getPt() {
            return this.f494pt;
        }

        public void setPt(Point.LongPoint longPoint) {
            this.f494pt = longPoint;
        }
    }

    private static void getHorzDirection(Edge edge, Clipper.Direction[] directionArr, long[] jArr, long[] jArr2) {
        if (edge.getBot().getX() < edge.getTop().getX()) {
            jArr[0] = edge.getBot().getX();
            jArr2[0] = edge.getTop().getX();
            directionArr[0] = Clipper.Direction.LEFT_TO_RIGHT;
        } else {
            jArr[0] = edge.getTop().getX();
            jArr2[0] = edge.getBot().getX();
            directionArr[0] = Clipper.Direction.RIGHT_TO_LEFT;
        }
    }

    private static boolean getOverlap(long j, long j2, long j3, long j4, long[] jArr, long[] jArr2) {
        if (j < j2) {
            if (j3 < j4) {
                jArr[0] = Math.max(j, j3);
                jArr2[0] = Math.min(j2, j4);
            } else {
                jArr[0] = Math.max(j, j4);
                jArr2[0] = Math.min(j2, j3);
            }
        } else if (j3 < j4) {
            jArr[0] = Math.max(j2, j3);
            jArr2[0] = Math.min(j, j4);
        } else {
            jArr[0] = Math.max(j2, j4);
            jArr2[0] = Math.min(j, j3);
        }
        return jArr[0] < jArr2[0];
    }

    private static boolean isParam1RightOfParam2(Path.OutRec outRec, Path.OutRec outRec2) {
        do {
            outRec = outRec.firstLeft;
            if (outRec == outRec2) {
                return true;
            }
        } while (outRec != null);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d6 A[LOOP:0: B:3:0x001b->B:62:0x00d6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00d5 A[SYNTHETIC] */
    private static int isPointInPolygon(Point.LongPoint longPoint, Path.OutPt outPt) {
        long j;
        long x = longPoint.getX();
        long y = longPoint.getY();
        long x2 = outPt.getPt().getX();
        long y2 = outPt.getPt().getY();
        Path.OutPt outPt2 = outPt;
        int i = 0;
        while (true) {
            Path.OutPt outPt3 = outPt2.next;
            long x3 = outPt3.getPt().getX();
            long y3 = outPt3.getPt().getY();
            if (y3 != y) {
                outPt3 = outPt3;
            } else {
                if (x3 == x) {
                    break;
                }
                if (y2 == y) {
                    if ((x3 > x) == (x2 < x)) {
                        break;
                    }
                } else {
                    outPt3 = outPt3;
                }
            }
            if ((y2 < y) == (y3 < y)) {
                j = x;
            } else if (x2 >= x) {
                if (x3 > x) {
                    i = 1 - i;
                    j = x;
                } else {
                    j = x;
                    double d = ((x2 - x) * (y3 - y)) - ((x3 - x) * (y2 - y));
                    if (d == 0.0d) {
                        return -1;
                    }
                    if ((d > 0.0d) == (y3 > y2)) {
                        i = 1 - i;
                    }
                }
                if (outPt == outPt3) {
                    return i;
                }
                outPt2 = outPt3;
                x2 = x3;
                y2 = y3;
                x = j;
            } else {
                j = x;
                if (x3 > j) {
                    double d2 = ((x2 - j) * (y3 - y)) - ((x3 - j) * (y2 - y));
                    if (d2 == 0.0d) {
                        return -1;
                    }
                    if ((d2 > 0.0d) == (y3 > y2)) {
                        i = 1 - i;
                    }
                }
            }
            if (outPt == outPt3) {
                return i;
            }
            outPt2 = outPt3;
            x2 = x3;
            y2 = y3;
            x = j;
        }
        return -1;
    }

    private static boolean joinHorz(Path.OutPt outPt, Path.OutPt outPt2, Path.OutPt outPt3, Path.OutPt outPt4, Point.LongPoint longPoint, boolean z) {
        Path.OutPt outPtDuplicate;
        Path.OutPt outPtDuplicate2;
        Path.OutPt outPtDuplicate3;
        Path.OutPt outPtDuplicate4;
        Clipper.Direction direction = outPt.getPt().getX() > outPt2.getPt().getX() ? Clipper.Direction.RIGHT_TO_LEFT : Clipper.Direction.LEFT_TO_RIGHT;
        Clipper.Direction direction2 = outPt3.getPt().getX() > outPt4.getPt().getX() ? Clipper.Direction.RIGHT_TO_LEFT : Clipper.Direction.LEFT_TO_RIGHT;
        if (direction == direction2) {
            return false;
        }
        if (direction == Clipper.Direction.LEFT_TO_RIGHT) {
            while (outPt.next.getPt().getX() <= longPoint.getX() && outPt.next.getPt().getX() >= outPt.getPt().getX() && outPt.next.getPt().getY() == longPoint.getY()) {
                outPt = outPt.next;
            }
            if (z && outPt.getPt().getX() != longPoint.getX()) {
                outPt = outPt.next;
            }
            outPtDuplicate = outPt.duplicate(!z);
            if (!outPtDuplicate.getPt().equals(longPoint)) {
                outPtDuplicate.setPt(longPoint);
                outPtDuplicate2 = outPtDuplicate.duplicate(!z);
                Path.OutPt outPt5 = outPtDuplicate;
                outPtDuplicate = outPtDuplicate2;
                outPt = outPt5;
            }
        } else {
            while (outPt.next.getPt().getX() >= longPoint.getX() && outPt.next.getPt().getX() <= outPt.getPt().getX() && outPt.next.getPt().getY() == longPoint.getY()) {
                outPt = outPt.next;
            }
            if (!z && outPt.getPt().getX() != longPoint.getX()) {
                outPt = outPt.next;
            }
            outPtDuplicate = outPt.duplicate(z);
            if (!outPtDuplicate.getPt().equals(longPoint)) {
                outPtDuplicate.setPt(longPoint);
                outPtDuplicate2 = outPtDuplicate.duplicate(z);
                Path.OutPt outPt6 = outPtDuplicate;
                outPtDuplicate = outPtDuplicate2;
                outPt = outPt6;
            }
        }
        if (direction2 == Clipper.Direction.LEFT_TO_RIGHT) {
            while (outPt3.next.getPt().getX() <= longPoint.getX() && outPt3.next.getPt().getX() >= outPt3.getPt().getX() && outPt3.next.getPt().getY() == longPoint.getY()) {
                outPt3 = outPt3.next;
            }
            if (z && outPt3.getPt().getX() != longPoint.getX()) {
                outPt3 = outPt3.next;
            }
            outPtDuplicate3 = outPt3.duplicate(!z);
            if (!outPtDuplicate3.getPt().equals(longPoint)) {
                outPtDuplicate3.setPt(longPoint);
                outPtDuplicate4 = outPtDuplicate3.duplicate(!z);
                Path.OutPt outPt7 = outPtDuplicate3;
                outPtDuplicate3 = outPtDuplicate4;
                outPt3 = outPt7;
            }
        } else {
            while (outPt3.next.getPt().getX() >= longPoint.getX() && outPt3.next.getPt().getX() <= outPt3.getPt().getX() && outPt3.next.getPt().getY() == longPoint.getY()) {
                outPt3 = outPt3.next;
            }
            if (!z && outPt3.getPt().getX() != longPoint.getX()) {
                outPt3 = outPt3.next;
            }
            outPtDuplicate3 = outPt3.duplicate(z);
            if (!outPtDuplicate3.getPt().equals(longPoint)) {
                outPtDuplicate3.setPt(longPoint);
                outPtDuplicate4 = outPtDuplicate3.duplicate(z);
                Path.OutPt outPt8 = outPtDuplicate3;
                outPtDuplicate3 = outPtDuplicate4;
                outPt3 = outPt8;
            }
        }
        if ((direction == Clipper.Direction.LEFT_TO_RIGHT) == z) {
            outPt.prev = outPt3;
            outPt3.next = outPt;
            outPtDuplicate.next = outPtDuplicate3;
            outPtDuplicate3.prev = outPtDuplicate;
        } else {
            outPt.next = outPt3;
            outPt3.prev = outPt;
            outPtDuplicate.prev = outPtDuplicate3;
            outPtDuplicate3.next = outPtDuplicate;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:91:0x01de A[PHI: r3
      0x01de: PHI (r3v30 com.itextpdf.text.pdf.parser.clipper.Point$LongPoint) = 
      (r3v25 com.itextpdf.text.pdf.parser.clipper.Point$LongPoint)
      (r3v27 com.itextpdf.text.pdf.parser.clipper.Point$LongPoint)
      (r3v28 com.itextpdf.text.pdf.parser.clipper.Point$LongPoint)
      (r3v31 com.itextpdf.text.pdf.parser.clipper.Point$LongPoint)
     binds: [B:108:0x026a, B:105:0x024c, B:98:0x0216, B:89:0x01db] A[DONT_GENERATE, DONT_INLINE]] */
    private boolean joinPoints(Path.Join join, Path.OutRec outRec, Path.OutRec outRec2) {
        Point.LongPoint longPoint;
        Path.OutPt outPt = join.outPt1;
        Path.OutPt outPt2 = join.outPt2;
        boolean z = true;
        boolean z2 = join.outPt1.getPt().getY() == join.getOffPt().getY();
        if (z2 && join.getOffPt().equals(join.outPt1.getPt()) && join.getOffPt().equals(join.outPt2.getPt())) {
            if (outRec != outRec2) {
                return false;
            }
            Path.OutPt outPt3 = join.outPt1.next;
            while (outPt3 != outPt && outPt3.getPt().equals(join.getOffPt())) {
                outPt3 = outPt3.next;
            }
            boolean z3 = outPt3.getPt().getY() > join.getOffPt().getY();
            Path.OutPt outPt4 = join.outPt2.next;
            while (outPt4 != outPt2 && outPt4.getPt().equals(join.getOffPt())) {
                outPt4 = outPt4.next;
            }
            if (z3 == (outPt4.getPt().getY() > join.getOffPt().getY())) {
                return false;
            }
            if (z3) {
                Path.OutPt outPtDuplicate = outPt.duplicate(false);
                Path.OutPt outPtDuplicate2 = outPt2.duplicate(true);
                outPt.prev = outPt2;
                outPt2.next = outPt;
                outPtDuplicate.next = outPtDuplicate2;
                outPtDuplicate2.prev = outPtDuplicate;
                join.outPt1 = outPt;
                join.outPt2 = outPtDuplicate;
                return true;
            }
            Path.OutPt outPtDuplicate3 = outPt.duplicate(true);
            Path.OutPt outPtDuplicate4 = outPt2.duplicate(false);
            outPt.next = outPt2;
            outPt2.prev = outPt;
            outPtDuplicate3.prev = outPtDuplicate4;
            outPtDuplicate4.next = outPtDuplicate3;
            join.outPt1 = outPt;
            join.outPt2 = outPtDuplicate3;
            return true;
        }
        if (z2) {
            Path.OutPt outPt5 = outPt;
            while (outPt5.prev.getPt().getY() == outPt5.getPt().getY() && outPt5.prev != outPt && outPt5.prev != outPt2) {
                outPt5 = outPt5.prev;
            }
            Path.OutPt outPt6 = outPt;
            while (outPt6.next.getPt().getY() == outPt6.getPt().getY() && outPt6.next != outPt5 && outPt6.next != outPt2) {
                outPt6 = outPt6.next;
            }
            if (outPt6.next != outPt5 && outPt6.next != outPt2) {
                Path.OutPt outPt7 = outPt2;
                while (outPt7.prev.getPt().getY() == outPt7.getPt().getY() && outPt7.prev != outPt2 && outPt7.prev != outPt6) {
                    outPt7 = outPt7.prev;
                }
                Path.OutPt outPt8 = outPt2;
                while (outPt8.next.getPt().getY() == outPt8.getPt().getY() && outPt8.next != outPt7 && outPt8.next != outPt5) {
                    outPt8 = outPt8.next;
                }
                if (outPt8.next != outPt7 && outPt8.next != outPt5) {
                    long[] jArr = new long[1];
                    long[] jArr2 = new long[1];
                    if (!getOverlap(outPt5.getPt().getX(), outPt6.getPt().getX(), outPt7.getPt().getX(), outPt8.getPt().getX(), jArr, jArr2)) {
                        return false;
                    }
                    long j = jArr[0];
                    long j2 = jArr2[0];
                    if (outPt5.getPt().getX() >= j && outPt5.getPt().getX() <= j2) {
                        longPoint = new Point.LongPoint(outPt5.getPt());
                        if (outPt5.getPt().getX() <= outPt6.getPt().getX()) {
                            z = false;
                        }
                    } else if (outPt7.getPt().getX() >= j && outPt7.getPt().getX() <= j2) {
                        longPoint = new Point.LongPoint(outPt7.getPt());
                        if (outPt7.getPt().getX() <= outPt8.getPt().getX()) {
                            z = false;
                        }
                    } else if (outPt6.getPt().getX() >= j && outPt6.getPt().getX() <= j2) {
                        longPoint = new Point.LongPoint(outPt6.getPt());
                        if (outPt6.getPt().getX() <= outPt5.getPt().getX()) {
                            z = false;
                        }
                    } else {
                        longPoint = new Point.LongPoint(outPt8.getPt());
                        if (outPt8.getPt().getX() <= outPt7.getPt().getX()) {
                            z = false;
                        }
                    }
                    Point.LongPoint longPoint2 = longPoint;
                    boolean z4 = z;
                    join.outPt1 = outPt5;
                    join.outPt2 = outPt7;
                    return joinHorz(outPt5, outPt6, outPt7, outPt8, longPoint2, z4);
                }
            }
            return false;
        }
        Path.OutPt outPt9 = outPt.next;
        while (outPt9.getPt().equals(outPt.getPt()) && outPt9 != outPt) {
            outPt9 = outPt9.next;
        }
        boolean z5 = outPt9.getPt().getY() > outPt.getPt().getY() || !Point.slopesEqual(outPt.getPt(), outPt9.getPt(), join.getOffPt(), this.useFullRange);
        if (z5) {
            outPt9 = outPt.prev;
            while (outPt9.getPt().equals(outPt.getPt()) && outPt9 != outPt) {
                outPt9 = outPt9.prev;
            }
            if (outPt9.getPt().getY() > outPt.getPt().getY() || !Point.slopesEqual(outPt.getPt(), outPt9.getPt(), join.getOffPt(), this.useFullRange)) {
                return false;
            }
        }
        Path.OutPt outPt10 = outPt2.next;
        while (outPt10.getPt().equals(outPt2.getPt()) && outPt10 != outPt2) {
            outPt10 = outPt10.next;
        }
        boolean z6 = outPt10.getPt().getY() > outPt2.getPt().getY() || !Point.slopesEqual(outPt2.getPt(), outPt10.getPt(), join.getOffPt(), this.useFullRange);
        if (z6) {
            outPt10 = outPt2.prev;
            while (outPt10.getPt().equals(outPt2.getPt()) && outPt10 != outPt2) {
                outPt10 = outPt10.prev;
            }
            if (outPt10.getPt().getY() > outPt2.getPt().getY() || !Point.slopesEqual(outPt2.getPt(), outPt10.getPt(), join.getOffPt(), this.useFullRange)) {
                return false;
            }
        }
        if (outPt9 == outPt || outPt10 == outPt2 || outPt9 == outPt10 || (outRec == outRec2 && z5 == z6)) {
            return false;
        }
        if (z5) {
            Path.OutPt outPtDuplicate5 = outPt.duplicate(false);
            Path.OutPt outPtDuplicate6 = outPt2.duplicate(true);
            outPt.prev = outPt2;
            outPt2.next = outPt;
            outPtDuplicate5.next = outPtDuplicate6;
            outPtDuplicate6.prev = outPtDuplicate5;
            join.outPt1 = outPt;
            join.outPt2 = outPtDuplicate5;
            return true;
        }
        Path.OutPt outPtDuplicate7 = outPt.duplicate(true);
        Path.OutPt outPtDuplicate8 = outPt2.duplicate(false);
        outPt.next = outPt2;
        outPt2.prev = outPt;
        outPtDuplicate7.prev = outPtDuplicate8;
        outPtDuplicate8.next = outPtDuplicate7;
        join.outPt1 = outPt;
        join.outPt2 = outPtDuplicate7;
        return true;
    }

    private static Paths minkowski(Path path, Path path2, boolean z, boolean z2) {
        int size = path.size();
        int size2 = path2.size();
        Paths paths = new Paths(size2);
        if (z) {
            for (int i = 0; i < size2; i++) {
                Path path3 = new Path(size);
                for (Point.LongPoint longPoint : path) {
                    path3.add(new Point.LongPoint(path2.get(i).getX() + longPoint.getX(), path2.get(i).getY() + longPoint.getY(), 0L));
                }
                paths.add(path3);
            }
        } else {
            for (int i2 = 0; i2 < size2; i2++) {
                Path path4 = new Path(size);
                for (Point.LongPoint longPoint2 : path) {
                    path4.add(new Point.LongPoint(path2.get(i2).getX() - longPoint2.getX(), path2.get(i2).getY() - longPoint2.getY(), 0L));
                }
                paths.add(path4);
            }
        }
        Paths paths2 = new Paths((size2 + (z2 ? 1 : 0)) * (size + 1));
        for (int i3 = 0; i3 < (size2 - 1) + (z2 ? 1 : 0); i3++) {
            int i4 = 0;
            while (i4 < size) {
                Path path5 = new Path(4);
                int i5 = i3 % size2;
                int i6 = i4 % size;
                path5.add(paths.get(i5).get(i6));
                int i7 = (i3 + 1) % size2;
                path5.add(paths.get(i7).get(i6));
                i4++;
                int i8 = i4 % size;
                path5.add(paths.get(i7).get(i8));
                path5.add(paths.get(i5).get(i8));
                if (!path5.orientation()) {
                    Collections.reverse(path5);
                }
                paths2.add(path5);
            }
        }
        return paths2;
    }

    public static Paths minkowskiDiff(Path path, Path path2) {
        Paths pathsMinkowski = minkowski(path, path2, false, true);
        DefaultClipper defaultClipper = new DefaultClipper();
        defaultClipper.addPaths(pathsMinkowski, Clipper.PolyType.SUBJECT, true);
        defaultClipper.execute(Clipper.ClipType.UNION, pathsMinkowski, Clipper.PolyFillType.NON_ZERO, Clipper.PolyFillType.NON_ZERO);
        return pathsMinkowski;
    }

    public static Paths minkowskiSum(Path path, Path path2, boolean z) {
        Paths pathsMinkowski = minkowski(path, path2, true, z);
        DefaultClipper defaultClipper = new DefaultClipper();
        defaultClipper.addPaths(pathsMinkowski, Clipper.PolyType.SUBJECT, true);
        defaultClipper.execute(Clipper.ClipType.UNION, pathsMinkowski, Clipper.PolyFillType.NON_ZERO, Clipper.PolyFillType.NON_ZERO);
        return pathsMinkowski;
    }

    public static Paths minkowskiSum(Path path, Paths paths, boolean z) {
        Paths paths2 = new Paths();
        DefaultClipper defaultClipper = new DefaultClipper();
        for (int i = 0; i < paths.size(); i++) {
            defaultClipper.addPaths(minkowski(path, paths.get(i), true, z), Clipper.PolyType.SUBJECT, true);
            if (z) {
                defaultClipper.addPath(paths.get(i).TranslatePath(path.get(0)), Clipper.PolyType.CLIP, true);
            }
        }
        defaultClipper.execute(Clipper.ClipType.UNION, paths2, Clipper.PolyFillType.NON_ZERO, Clipper.PolyFillType.NON_ZERO);
        return paths2;
    }

    private static boolean poly2ContainsPoly1(Path.OutPt outPt, Path.OutPt outPt2) {
        Path.OutPt outPt3 = outPt;
        do {
            int iIsPointInPolygon = isPointInPolygon(outPt3.getPt(), outPt2);
            if (iIsPointInPolygon >= 0) {
                return iIsPointInPolygon > 0;
            }
            outPt3 = outPt3.next;
        } while (outPt3 != outPt);
        return true;
    }

    public static Paths simplifyPolygon(Path path) {
        return simplifyPolygon(path, Clipper.PolyFillType.EVEN_ODD);
    }

    public static Paths simplifyPolygon(Path path, Clipper.PolyFillType polyFillType) {
        Paths paths = new Paths();
        DefaultClipper defaultClipper = new DefaultClipper(2);
        defaultClipper.addPath(path, Clipper.PolyType.SUBJECT, true);
        defaultClipper.execute(Clipper.ClipType.UNION, paths, polyFillType, polyFillType);
        return paths;
    }

    public static Paths simplifyPolygons(Paths paths) {
        return simplifyPolygons(paths, Clipper.PolyFillType.EVEN_ODD);
    }

    public static Paths simplifyPolygons(Paths paths, Clipper.PolyFillType polyFillType) {
        Paths paths2 = new Paths();
        DefaultClipper defaultClipper = new DefaultClipper(2);
        defaultClipper.addPaths(paths, Clipper.PolyType.SUBJECT, true);
        defaultClipper.execute(Clipper.ClipType.UNION, paths2, polyFillType, polyFillType);
        return paths2;
    }

    public DefaultClipper() {
        this(0);
    }

    public DefaultClipper(int i) {
        super((i & 4) != 0);
        this.scanbeam = null;
        this.maxima = null;
        this.activeEdges = null;
        this.sortedEdges = null;
        this.intersectList = new ArrayList();
        this.intersectNodeComparer = new Comparator<IntersectNode>() { // from class: com.itextpdf.text.pdf.parser.clipper.DefaultClipper.1
            @Override // java.util.Comparator
            public int compare(IntersectNode intersectNode, IntersectNode intersectNode2) {
                long y = intersectNode2.getPt().getY() - intersectNode.getPt().getY();
                if (y > 0) {
                    return 1;
                }
                return y < 0 ? -1 : 0;
            }
        };
        this.usingPolyTree = false;
        this.polyOuts = new ArrayList();
        this.joins = new ArrayList();
        this.ghostJoins = new ArrayList();
        this.reverseSolution = (i & 1) != 0;
        this.strictlySimple = (i & 2) != 0;
        this.zFillFunction = null;
    }

    private void insertScanbeam(long j) {
        ClipperBase.Scanbeam scanbeam = this.scanbeam;
        if (scanbeam == null) {
            ClipperBase.Scanbeam scanbeam2 = new ClipperBase.Scanbeam();
            this.scanbeam = scanbeam2;
            scanbeam2.next = null;
            this.scanbeam.f492y = j;
            return;
        }
        if (j > scanbeam.f492y) {
            ClipperBase.Scanbeam scanbeam3 = new ClipperBase.Scanbeam();
            scanbeam3.f492y = j;
            scanbeam3.next = this.scanbeam;
            this.scanbeam = scanbeam3;
            return;
        }
        ClipperBase.Scanbeam scanbeam4 = this.scanbeam;
        while (scanbeam4.next != null && j <= scanbeam4.next.f492y) {
            scanbeam4 = scanbeam4.next;
        }
        if (j == scanbeam4.f492y) {
            return;
        }
        ClipperBase.Scanbeam scanbeam5 = new ClipperBase.Scanbeam();
        scanbeam5.f492y = j;
        scanbeam5.next = scanbeam4.next;
        scanbeam4.next = scanbeam5;
    }

    private void InsertMaxima(long j) {
        Path.Maxima maxima = new Path.Maxima();
        maxima.f496X = j;
        Path.Maxima maxima2 = this.maxima;
        if (maxima2 == null) {
            this.maxima = maxima;
            maxima.Next = null;
            this.maxima.Prev = null;
            return;
        }
        if (j < maxima2.f496X) {
            maxima.Next = this.maxima;
            maxima.Prev = null;
            this.maxima = maxima;
            return;
        }
        Path.Maxima maxima3 = this.maxima;
        while (maxima3.Next != null && j >= maxima3.Next.f496X) {
            maxima3 = maxima3.Next;
        }
        if (j == maxima3.f496X) {
            return;
        }
        maxima.Next = maxima3.Next;
        maxima.Prev = maxima3;
        if (maxima3.Next != null) {
            maxima3.Next.Prev = maxima;
        }
        maxima3.Next = maxima;
    }

    private void addEdgeToSEL(Edge edge) {
        LOGGER.entering(DefaultClipper.class.getName(), "addEdgeToSEL");
        Edge edge2 = this.sortedEdges;
        if (edge2 == null) {
            this.sortedEdges = edge;
            edge.prevInSEL = null;
            edge.nextInSEL = null;
        } else {
            edge.nextInSEL = edge2;
            edge.prevInSEL = null;
            this.sortedEdges.prevInSEL = edge;
            this.sortedEdges = edge;
        }
    }

    private void addGhostJoin(Path.OutPt outPt, Point.LongPoint longPoint) {
        Path.Join join = new Path.Join();
        join.outPt1 = outPt;
        join.setOffPt(longPoint);
        this.ghostJoins.add(join);
    }

    private void addJoin(Path.OutPt outPt, Path.OutPt outPt2, Point.LongPoint longPoint) {
        LOGGER.entering(DefaultClipper.class.getName(), "addJoin");
        Path.Join join = new Path.Join();
        join.outPt1 = outPt;
        join.outPt2 = outPt2;
        join.setOffPt(longPoint);
        this.joins.add(join);
    }

    private void addLocalMaxPoly(Edge edge, Edge edge2, Point.LongPoint longPoint) {
        addOutPt(edge, longPoint);
        if (edge2.windDelta == 0) {
            addOutPt(edge2, longPoint);
        }
        if (edge.outIdx == edge2.outIdx) {
            edge.outIdx = -1;
            edge2.outIdx = -1;
        } else if (edge.outIdx < edge2.outIdx) {
            appendPolygon(edge, edge2);
        } else {
            appendPolygon(edge2, edge);
        }
    }

    private Path.OutPt addLocalMinPoly(Edge edge, Edge edge2, Point.LongPoint longPoint) {
        Path.OutPt outPtAddOutPt;
        Edge edge3;
        Edge edge4;
        LOGGER.entering(DefaultClipper.class.getName(), "addLocalMinPoly");
        if (edge2.isHorizontal() || edge.deltaX > edge2.deltaX) {
            outPtAddOutPt = addOutPt(edge, longPoint);
            edge2.outIdx = edge.outIdx;
            edge.side = Edge.Side.LEFT;
            edge2.side = Edge.Side.RIGHT;
            if (edge.prevInAEL == edge2) {
                edge3 = edge2.prevInAEL;
            } else {
                edge3 = edge.prevInAEL;
            }
            Edge edge5 = edge3;
            edge2 = edge;
            edge4 = edge5;
        } else {
            outPtAddOutPt = addOutPt(edge2, longPoint);
            edge.outIdx = edge2.outIdx;
            edge.side = Edge.Side.RIGHT;
            edge2.side = Edge.Side.LEFT;
            if (edge2.prevInAEL == edge) {
                edge4 = edge.prevInAEL;
            } else {
                edge4 = edge2.prevInAEL;
            }
        }
        if (edge4 != null && edge4.outIdx >= 0 && Edge.topX(edge4, longPoint.getY()) == Edge.topX(edge2, longPoint.getY()) && Edge.slopesEqual(edge2, edge4, this.useFullRange) && edge2.windDelta != 0 && edge4.windDelta != 0) {
            addJoin(outPtAddOutPt, addOutPt(edge4, longPoint), edge2.getTop());
        }
        return outPtAddOutPt;
    }

    private Path.OutPt addOutPt(Edge edge, Point.LongPoint longPoint) {
        Logger logger = LOGGER;
        logger.entering(DefaultClipper.class.getName(), "addOutPt");
        if (edge.outIdx < 0) {
            Path.OutRec outRecCreateOutRec = createOutRec();
            outRecCreateOutRec.isOpen = edge.windDelta == 0;
            Path.OutPt outPt = new Path.OutPt();
            outRecCreateOutRec.pts = outPt;
            outPt.idx = outRecCreateOutRec.Idx;
            outPt.f497pt = longPoint;
            outPt.next = outPt;
            outPt.prev = outPt;
            if (!outRecCreateOutRec.isOpen) {
                setHoleState(edge, outRecCreateOutRec);
            }
            edge.outIdx = outRecCreateOutRec.Idx;
            return outPt;
        }
        Path.OutRec outRec = this.polyOuts.get(edge.outIdx);
        Path.OutPt points = outRec.getPoints();
        boolean z = edge.side == Edge.Side.LEFT;
        logger.finest("op=" + points.getPointCount());
        logger.finest(z + " " + longPoint + " " + points.getPt());
        if (z && longPoint.equals(points.getPt())) {
            return points;
        }
        if (!z && longPoint.equals(points.prev.getPt())) {
            return points.prev;
        }
        Path.OutPt outPt2 = new Path.OutPt();
        outPt2.idx = outRec.Idx;
        outPt2.setPt(new Point.LongPoint(longPoint));
        outPt2.next = points;
        outPt2.prev = points.prev;
        outPt2.prev.next = outPt2;
        points.prev = outPt2;
        if (z) {
            outRec.setPoints(outPt2);
        }
        return outPt2;
    }

    private Path.OutPt GetLastOutPt(Edge edge) {
        Path.OutRec outRec = this.polyOuts.get(edge.outIdx);
        if (edge.side == Edge.Side.LEFT) {
            return outRec.pts;
        }
        return outRec.pts.prev;
    }

    private void appendPolygon(Edge edge, Edge edge2) {
        Path.OutRec lowerMostRec;
        Edge.Side side;
        Logger logger = LOGGER;
        logger.entering(DefaultClipper.class.getName(), "appendPolygon");
        Path.OutRec outRec = this.polyOuts.get(edge.outIdx);
        Path.OutRec outRec2 = this.polyOuts.get(edge2.outIdx);
        logger.finest("" + edge.outIdx);
        logger.finest("" + edge2.outIdx);
        if (isParam1RightOfParam2(outRec, outRec2)) {
            lowerMostRec = outRec2;
        } else {
            lowerMostRec = isParam1RightOfParam2(outRec2, outRec) ? outRec : Path.OutPt.getLowerMostRec(outRec, outRec2);
        }
        Path.OutPt points = outRec.getPoints();
        Path.OutPt outPt = points.prev;
        Path.OutPt points2 = outRec2.getPoints();
        Path.OutPt outPt2 = points2.prev;
        logger.finest("p1_lft.getPointCount() = " + points.getPointCount());
        logger.finest("p1_rt.getPointCount() = " + outPt.getPointCount());
        logger.finest("p2_lft.getPointCount() = " + points2.getPointCount());
        logger.finest("p2_rt.getPointCount() = " + outPt2.getPointCount());
        if (edge.side == Edge.Side.LEFT) {
            if (edge2.side == Edge.Side.LEFT) {
                points2.reversePolyPtLinks();
                points2.next = points;
                points.prev = points2;
                outPt.next = outPt2;
                outPt2.prev = outPt;
                outRec.setPoints(outPt2);
            } else {
                outPt2.next = points;
                points.prev = outPt2;
                points2.prev = outPt;
                outPt.next = points2;
                outRec.setPoints(points2);
            }
            side = Edge.Side.LEFT;
        } else {
            if (edge2.side == Edge.Side.RIGHT) {
                points2.reversePolyPtLinks();
                outPt.next = outPt2;
                outPt2.prev = outPt;
                points2.next = points;
                points.prev = points2;
            } else {
                outPt.next = points2;
                points2.prev = outPt;
                points.prev = outPt2;
                outPt2.next = points;
            }
            side = Edge.Side.RIGHT;
        }
        outRec.bottomPt = null;
        if (lowerMostRec.equals(outRec2)) {
            if (outRec2.firstLeft != outRec) {
                outRec.firstLeft = outRec2.firstLeft;
            }
            outRec.isHole = outRec2.isHole;
        }
        outRec2.setPoints(null);
        outRec2.bottomPt = null;
        outRec2.firstLeft = outRec;
        int i = edge.outIdx;
        int i2 = edge2.outIdx;
        edge.outIdx = -1;
        edge2.outIdx = -1;
        for (Edge edge3 = this.activeEdges; edge3 != null; edge3 = edge3.nextInAEL) {
            if (edge3.outIdx == i2) {
                edge3.outIdx = i;
                edge3.side = side;
                break;
            }
        }
        outRec2.Idx = outRec.Idx;
    }

    private void buildIntersectList(long j) {
        Edge edge;
        Edge edge2 = this.activeEdges;
        if (edge2 == null) {
            return;
        }
        this.sortedEdges = edge2;
        while (edge2 != null) {
            edge2.prevInSEL = edge2.prevInAEL;
            edge2.nextInSEL = edge2.nextInAEL;
            edge2.getCurrent().setX(Long.valueOf(Edge.topX(edge2, j)));
            edge2 = edge2.nextInAEL;
        }
        boolean z = true;
        while (true) {
            if (z && (edge = this.sortedEdges) != null) {
                boolean z2 = false;
                while (edge.nextInSEL != null) {
                    Edge edge3 = edge.nextInSEL;
                    Point.LongPoint[] longPointArr = new Point.LongPoint[1];
                    if (edge.getCurrent().getX() > edge3.getCurrent().getX()) {
                        intersectPoint(edge, edge3, longPointArr);
                        IntersectNode intersectNode = new IntersectNode();
                        intersectNode.edge1 = edge;
                        intersectNode.Edge2 = edge3;
                        intersectNode.setPt(longPointArr[0]);
                        this.intersectList.add(intersectNode);
                        swapPositionsInSEL(edge, edge3);
                        z2 = true;
                    } else {
                        edge = edge3;
                    }
                }
                if (edge.prevInSEL == null) {
                    break;
                }
                edge.prevInSEL.nextInSEL = null;
                z = z2;
            } else {
                break;
            }
        }
        this.sortedEdges = null;
    }

    private void buildResult(Paths paths) {
        paths.clear();
        for (int i = 0; i < this.polyOuts.size(); i++) {
            Path.OutRec outRec = this.polyOuts.get(i);
            if (outRec.getPoints() != null) {
                Path.OutPt outPt = outRec.getPoints().prev;
                int pointCount = outPt.getPointCount();
                LOGGER.finest("cnt = " + pointCount);
                if (pointCount >= 2) {
                    Path path = new Path(pointCount);
                    for (int i2 = 0; i2 < pointCount; i2++) {
                        path.add(outPt.getPt());
                        outPt = outPt.prev;
                    }
                    paths.add(path);
                }
            }
        }
    }

    private void buildResult2(PolyTree polyTree) {
        polyTree.Clear();
        for (int i = 0; i < this.polyOuts.size(); i++) {
            Path.OutRec outRec = this.polyOuts.get(i);
            int pointCount = outRec.getPoints() != null ? outRec.getPoints().getPointCount() : 0;
            if ((!outRec.isOpen || pointCount >= 2) && (outRec.isOpen || pointCount >= 3)) {
                outRec.fixHoleLinkage();
                PolyNode polyNode = new PolyNode();
                polyTree.getAllPolys().add(polyNode);
                outRec.polyNode = polyNode;
                Path.OutPt outPt = outRec.getPoints().prev;
                for (int i2 = 0; i2 < pointCount; i2++) {
                    polyNode.getPolygon().add(outPt.getPt());
                    outPt = outPt.prev;
                }
            }
        }
        for (int i3 = 0; i3 < this.polyOuts.size(); i3++) {
            Path.OutRec outRec2 = this.polyOuts.get(i3);
            if (outRec2.polyNode != null) {
                if (outRec2.isOpen) {
                    outRec2.polyNode.setOpen(true);
                    polyTree.addChild(outRec2.polyNode);
                } else if (outRec2.firstLeft != null && outRec2.firstLeft.polyNode != null) {
                    outRec2.firstLeft.polyNode.addChild(outRec2.polyNode);
                } else {
                    polyTree.addChild(outRec2.polyNode);
                }
            }
        }
    }

    private void copyAELToSEL() {
        Edge edge = this.activeEdges;
        this.sortedEdges = edge;
        while (edge != null) {
            edge.prevInSEL = edge.prevInAEL;
            edge.nextInSEL = edge.nextInAEL;
            edge = edge.nextInAEL;
        }
    }

    private Path.OutRec createOutRec() {
        Path.OutRec outRec = new Path.OutRec();
        outRec.Idx = -1;
        outRec.isHole = false;
        outRec.isOpen = false;
        outRec.firstLeft = null;
        outRec.setPoints(null);
        outRec.bottomPt = null;
        outRec.polyNode = null;
        this.polyOuts.add(outRec);
        outRec.Idx = this.polyOuts.size() - 1;
        return outRec;
    }

    private void deleteFromAEL(Edge edge) {
        Logger logger = LOGGER;
        logger.entering(DefaultClipper.class.getName(), "deleteFromAEL");
        Edge edge2 = edge.prevInAEL;
        Edge edge3 = edge.nextInAEL;
        if (edge2 == null && edge3 == null && edge != this.activeEdges) {
            return;
        }
        if (edge2 != null) {
            edge2.nextInAEL = edge3;
        } else {
            this.activeEdges = edge3;
        }
        if (edge3 != null) {
            edge3.prevInAEL = edge2;
        }
        edge.nextInAEL = null;
        edge.prevInAEL = null;
        logger.exiting(DefaultClipper.class.getName(), "deleteFromAEL");
    }

    private void deleteFromSEL(Edge edge) {
        LOGGER.entering(DefaultClipper.class.getName(), "deleteFromSEL");
        Edge edge2 = edge.prevInSEL;
        Edge edge3 = edge.nextInSEL;
        if (edge2 == null && edge3 == null && !edge.equals(this.sortedEdges)) {
            return;
        }
        if (edge2 != null) {
            edge2.nextInSEL = edge3;
        } else {
            this.sortedEdges = edge3;
        }
        if (edge3 != null) {
            edge3.prevInSEL = edge2;
        }
        edge.nextInSEL = null;
        edge.prevInSEL = null;
    }

    private void doMaxima(Edge edge) {
        Edge maximaPair = edge.getMaximaPair();
        if (maximaPair == null) {
            if (edge.outIdx >= 0) {
                addOutPt(edge, edge.getTop());
            }
            deleteFromAEL(edge);
            return;
        }
        Edge edge2 = edge.nextInAEL;
        while (edge2 != null && edge2 != maximaPair) {
            Point.LongPoint longPoint = new Point.LongPoint(edge.getTop());
            intersectEdges(edge, edge2, longPoint);
            edge.setTop(longPoint);
            swapPositionsInAEL(edge, edge2);
            edge2 = edge.nextInAEL;
        }
        if (edge.outIdx == -1 && maximaPair.outIdx == -1) {
            deleteFromAEL(edge);
            deleteFromAEL(maximaPair);
            return;
        }
        if (edge.outIdx >= 0 && maximaPair.outIdx >= 0) {
            if (edge.outIdx >= 0) {
                addLocalMaxPoly(edge, maximaPair, edge.getTop());
            }
            deleteFromAEL(edge);
            deleteFromAEL(maximaPair);
            return;
        }
        if (edge.windDelta == 0) {
            if (edge.outIdx >= 0) {
                addOutPt(edge, edge.getTop());
                edge.outIdx = -1;
            }
            deleteFromAEL(edge);
            if (maximaPair.outIdx >= 0) {
                addOutPt(maximaPair, edge.getTop());
                maximaPair.outIdx = -1;
            }
            deleteFromAEL(maximaPair);
            return;
        }
        throw new IllegalStateException("DoMaxima error");
    }

    private void doSimplePolygons() {
        int i = 0;
        while (i < this.polyOuts.size()) {
            int i2 = i + 1;
            Path.OutRec outRec = this.polyOuts.get(i);
            Path.OutPt points = outRec.getPoints();
            if (points != null && !outRec.isOpen) {
                do {
                    Path.OutPt outPt = points.next;
                    while (outPt != outRec.getPoints()) {
                        if (points.getPt().equals(outPt.getPt()) && !outPt.next.equals(points) && !outPt.prev.equals(points)) {
                            Path.OutPt outPt2 = points.prev;
                            Path.OutPt outPt3 = outPt.prev;
                            points.prev = outPt3;
                            outPt3.next = points;
                            outPt.prev = outPt2;
                            outPt2.next = outPt;
                            outRec.setPoints(points);
                            Path.OutRec outRecCreateOutRec = createOutRec();
                            outRecCreateOutRec.setPoints(outPt);
                            updateOutPtIdxs(outRecCreateOutRec);
                            if (poly2ContainsPoly1(outRecCreateOutRec.getPoints(), outRec.getPoints())) {
                                outRecCreateOutRec.isHole = !outRec.isHole;
                                outRecCreateOutRec.firstLeft = outRec;
                                if (this.usingPolyTree) {
                                    fixupFirstLefts2(outRecCreateOutRec, outRec);
                                }
                            } else if (poly2ContainsPoly1(outRec.getPoints(), outRecCreateOutRec.getPoints())) {
                                outRecCreateOutRec.isHole = outRec.isHole;
                                outRec.isHole = !outRecCreateOutRec.isHole;
                                outRecCreateOutRec.firstLeft = outRec.firstLeft;
                                outRec.firstLeft = outRecCreateOutRec;
                                if (this.usingPolyTree) {
                                    fixupFirstLefts2(outRec, outRecCreateOutRec);
                                }
                            } else {
                                outRecCreateOutRec.isHole = outRec.isHole;
                                outRecCreateOutRec.firstLeft = outRec.firstLeft;
                                if (this.usingPolyTree) {
                                    fixupFirstLefts1(outRec, outRecCreateOutRec);
                                }
                            }
                            outPt = points;
                        }
                        outPt = outPt.next;
                    }
                    points = points.next;
                } while (points != outRec.getPoints());
            }
            i = i2;
        }
    }

    private boolean EdgesAdjacent(IntersectNode intersectNode) {
        return intersectNode.edge1.nextInSEL == intersectNode.Edge2 || intersectNode.edge1.prevInSEL == intersectNode.Edge2;
    }

    public boolean execute(Clipper.ClipType clipType, Paths paths, Clipper.PolyFillType polyFillType) {
        return execute(clipType, paths, polyFillType, polyFillType);
    }

    @Override // com.itextpdf.text.pdf.parser.clipper.Clipper
    public boolean execute(Clipper.ClipType clipType, PolyTree polyTree) {
        return execute(clipType, polyTree, Clipper.PolyFillType.EVEN_ODD);
    }

    public boolean execute(Clipper.ClipType clipType, PolyTree polyTree, Clipper.PolyFillType polyFillType) {
        return execute(clipType, polyTree, polyFillType, polyFillType);
    }

    @Override // com.itextpdf.text.pdf.parser.clipper.Clipper
    public boolean execute(Clipper.ClipType clipType, Paths paths) {
        return execute(clipType, paths, Clipper.PolyFillType.EVEN_ODD);
    }

    @Override // com.itextpdf.text.pdf.parser.clipper.Clipper
    public boolean execute(Clipper.ClipType clipType, Paths paths, Clipper.PolyFillType polyFillType, Clipper.PolyFillType polyFillType2) {
        boolean zExecuteInternal;
        synchronized (this) {
            if (this.hasOpenPaths) {
                throw new IllegalStateException("Error: PolyTree struct is needed for open path clipping.");
            }
            paths.clear();
            this.subjFillType = polyFillType;
            this.clipFillType = polyFillType2;
            this.clipType = clipType;
            this.usingPolyTree = false;
            try {
                zExecuteInternal = executeInternal();
                if (zExecuteInternal) {
                    buildResult(paths);
                }
                this.polyOuts.clear();
            } catch (Throwable th) {
                this.polyOuts.clear();
                throw th;
            }
        }
        return zExecuteInternal;
    }

    @Override // com.itextpdf.text.pdf.parser.clipper.Clipper
    public boolean execute(Clipper.ClipType clipType, PolyTree polyTree, Clipper.PolyFillType polyFillType, Clipper.PolyFillType polyFillType2) {
        boolean zExecuteInternal;
        synchronized (this) {
            this.subjFillType = polyFillType;
            this.clipFillType = polyFillType2;
            this.clipType = clipType;
            this.usingPolyTree = true;
            try {
                zExecuteInternal = executeInternal();
                if (zExecuteInternal) {
                    buildResult2(polyTree);
                }
                this.polyOuts.clear();
            } catch (Throwable th) {
                this.polyOuts.clear();
                throw th;
            }
        }
        return zExecuteInternal;
    }

    private boolean executeInternal() {
        try {
            reset();
            if (this.currentLM != null) {
                long jPopScanbeam = popScanbeam();
                while (true) {
                    insertLocalMinimaIntoAEL(jPopScanbeam);
                    processHorizontals();
                    this.ghostJoins.clear();
                    if (this.scanbeam == null) {
                        break;
                    }
                    jPopScanbeam = popScanbeam();
                    if (processIntersections(jPopScanbeam)) {
                        processEdgesAtTopOfScanbeam(jPopScanbeam);
                        if (this.scanbeam == null && this.currentLM == null) {
                            break;
                        }
                    }
                }
                int i = 0;
                while (true) {
                    boolean z = true;
                    if (i >= this.polyOuts.size()) {
                        break;
                    }
                    Path.OutRec outRec = this.polyOuts.get(i);
                    if (outRec.pts != null && !outRec.isOpen) {
                        boolean z2 = outRec.isHole ^ this.reverseSolution;
                        if (outRec.area() <= 0.0d) {
                            z = false;
                        }
                        if (z2 == z) {
                            outRec.getPoints().reversePolyPtLinks();
                        }
                    }
                    i++;
                }
                joinCommonEdges();
                for (int i2 = 0; i2 < this.polyOuts.size(); i2++) {
                    Path.OutRec outRec2 = this.polyOuts.get(i2);
                    if (outRec2.getPoints() != null) {
                        if (outRec2.isOpen) {
                            fixupOutPolyline(outRec2);
                        } else {
                            fixupOutPolygon(outRec2);
                        }
                    }
                }
                if (this.strictlySimple) {
                    doSimplePolygons();
                }
                return true;
            }
            return false;
        } finally {
            this.joins.clear();
            this.ghostJoins.clear();
        }
    }

    private void fixupFirstLefts1(Path.OutRec outRec, Path.OutRec outRec2) {
        for (int i = 0; i < this.polyOuts.size(); i++) {
            Path.OutRec outRec3 = this.polyOuts.get(i);
            if (outRec3.getPoints() != null && outRec3.firstLeft != null && parseFirstLeft(outRec3.firstLeft).equals(outRec) && poly2ContainsPoly1(outRec3.getPoints(), outRec2.getPoints())) {
                outRec3.firstLeft = outRec2;
            }
        }
    }

    private void fixupFirstLefts2(Path.OutRec outRec, Path.OutRec outRec2) {
        for (Path.OutRec outRec3 : this.polyOuts) {
            if (outRec3.firstLeft == outRec) {
                outRec3.firstLeft = outRec2;
            }
        }
    }

    private boolean fixupIntersectionOrder() {
        Collections.sort(this.intersectList, this.intersectNodeComparer);
        copyAELToSEL();
        int size = this.intersectList.size();
        for (int i = 0; i < size; i++) {
            if (!EdgesAdjacent(this.intersectList.get(i))) {
                int i2 = i + 1;
                while (i2 < size && !EdgesAdjacent(this.intersectList.get(i2))) {
                    i2++;
                }
                if (i2 == size) {
                    return false;
                }
                IntersectNode intersectNode = this.intersectList.get(i);
                List<IntersectNode> list = this.intersectList;
                list.set(i, list.get(i2));
                this.intersectList.set(i2, intersectNode);
            }
            swapPositionsInSEL(this.intersectList.get(i).edge1, this.intersectList.get(i).Edge2);
        }
        return true;
    }

    private void fixupOutPolyline(Path.OutRec outRec) {
        Path.OutPt outPt = outRec.pts;
        Path.OutPt outPt2 = outPt.prev;
        while (outPt != outPt2) {
            outPt = outPt.next;
            if (outPt.f497pt.equals(outPt.prev.f497pt)) {
                if (outPt == outPt2) {
                    outPt2 = outPt.prev;
                }
                Path.OutPt outPt3 = outPt.prev;
                outPt3.next = outPt.next;
                outPt.next.prev = outPt3;
                outPt = outPt3;
            }
        }
        if (outPt == outPt.prev) {
            outRec.pts = null;
        }
    }

    private void fixupOutPolygon(Path.OutRec outRec) {
        outRec.bottomPt = null;
        Path.OutPt points = outRec.getPoints();
        boolean z = this.preserveCollinear || this.strictlySimple;
        loop0: while (true) {
            Path.OutPt outPt = null;
            while (points.prev != points && points.prev != points.next) {
                if (points.getPt().equals(points.next.getPt()) || points.getPt().equals(points.prev.getPt()) || (Point.slopesEqual(points.prev.getPt(), points.getPt(), points.next.getPt(), this.useFullRange) && !(z && Point.isPt2BetweenPt1AndPt3(points.prev.getPt(), points.getPt(), points.next.getPt())))) {
                    points.prev.next = points.next;
                    points.next.prev = points.prev;
                    points = points.prev;
                } else if (points != outPt) {
                    if (outPt == null) {
                        outPt = points;
                    }
                    points = points.next;
                } else {
                    outRec.setPoints(points);
                    return;
                }
            }
            break loop0;
        }
        outRec.setPoints(null);
    }

    private Path.OutRec getOutRec(int i) {
        Path.OutRec outRec = this.polyOuts.get(i);
        while (true) {
            Path.OutRec outRec2 = outRec;
            if (outRec2 == this.polyOuts.get(outRec2.Idx)) {
                return outRec2;
            }
            outRec = this.polyOuts.get(outRec2.Idx);
        }
    }

    private void insertEdgeIntoAEL(Edge edge, Edge edge2) {
        Logger logger = LOGGER;
        logger.entering(DefaultClipper.class.getName(), "insertEdgeIntoAEL");
        Edge edge3 = this.activeEdges;
        if (edge3 == null) {
            edge.prevInAEL = null;
            edge.nextInAEL = null;
            logger.finest("Edge " + edge.outIdx + " -> " + ((Object) null));
            this.activeEdges = edge;
            return;
        }
        if (edge2 == null && Edge.doesE2InsertBeforeE1(edge3, edge)) {
            edge.prevInAEL = null;
            edge.nextInAEL = this.activeEdges;
            logger.finest("Edge " + edge.outIdx + " -> " + edge.nextInAEL.outIdx);
            this.activeEdges.prevInAEL = edge;
            this.activeEdges = edge;
            return;
        }
        logger.finest("activeEdges unchanged");
        if (edge2 == null) {
            edge2 = this.activeEdges;
        }
        while (edge2.nextInAEL != null && !Edge.doesE2InsertBeforeE1(edge2.nextInAEL, edge)) {
            edge2 = edge2.nextInAEL;
        }
        edge.nextInAEL = edge2.nextInAEL;
        if (edge2.nextInAEL != null) {
            edge2.nextInAEL.prevInAEL = edge;
        }
        edge.prevInAEL = edge2;
        edge2.nextInAEL = edge;
    }

    private void insertLocalMinimaIntoAEL(long j) {
        LOGGER.entering(DefaultClipper.class.getName(), "insertLocalMinimaIntoAEL");
        while (this.currentLM != null && this.currentLM.f491y == j) {
            Edge edge = this.currentLM.leftBound;
            Edge edge2 = this.currentLM.rightBound;
            popLocalMinima();
            Path.OutPt outPtAddLocalMinPoly = null;
            if (edge == null) {
                insertEdgeIntoAEL(edge2, null);
                updateWindingCount(edge2);
                if (edge2.isContributing(this.clipFillType, this.subjFillType, this.clipType)) {
                    outPtAddLocalMinPoly = addOutPt(edge2, edge2.getBot());
                }
            } else if (edge2 == null) {
                insertEdgeIntoAEL(edge, null);
                updateWindingCount(edge);
                outPtAddLocalMinPoly = edge.isContributing(this.clipFillType, this.subjFillType, this.clipType) ? addOutPt(edge, edge.getBot()) : null;
                insertScanbeam(edge.getTop().getY());
            } else {
                insertEdgeIntoAEL(edge, null);
                insertEdgeIntoAEL(edge2, edge);
                updateWindingCount(edge);
                edge2.windCnt = edge.windCnt;
                edge2.windCnt2 = edge.windCnt2;
                outPtAddLocalMinPoly = edge.isContributing(this.clipFillType, this.subjFillType, this.clipType) ? addLocalMinPoly(edge, edge2, edge.getBot()) : null;
                insertScanbeam(edge.getTop().getY());
            }
            Path.OutPt outPt = outPtAddLocalMinPoly;
            if (edge2 != null) {
                if (edge2.isHorizontal()) {
                    addEdgeToSEL(edge2);
                } else {
                    insertScanbeam(edge2.getTop().getY());
                }
            }
            if (edge != null && edge2 != null) {
                if (outPt != null && edge2.isHorizontal() && this.ghostJoins.size() > 0 && edge2.windDelta != 0) {
                    for (int i = 0; i < this.ghostJoins.size(); i++) {
                        Path.Join join = this.ghostJoins.get(i);
                        if (doHorzSegmentsOverlap(join.outPt1.getPt().getX(), join.getOffPt().getX(), edge2.getBot().getX(), edge2.getTop().getX())) {
                            addJoin(join.outPt1, outPt, join.getOffPt());
                        }
                    }
                }
                if (edge.outIdx >= 0 && edge.prevInAEL != null && edge.prevInAEL.getCurrent().getX() == edge.getBot().getX() && edge.prevInAEL.outIdx >= 0 && Edge.slopesEqual(edge.prevInAEL, edge, this.useFullRange) && edge.windDelta != 0 && edge.prevInAEL.windDelta != 0) {
                    addJoin(outPt, addOutPt(edge.prevInAEL, edge.getBot()), edge.getTop());
                }
                if (edge.nextInAEL != edge2) {
                    if (edge2.outIdx >= 0 && edge2.prevInAEL.outIdx >= 0 && Edge.slopesEqual(edge2.prevInAEL, edge2, this.useFullRange) && edge2.windDelta != 0 && edge2.prevInAEL.windDelta != 0) {
                        addJoin(outPt, addOutPt(edge2.prevInAEL, edge2.getBot()), edge2.getTop());
                    }
                    Edge edge3 = edge.nextInAEL;
                    if (edge3 != null) {
                        while (edge3 != edge2) {
                            intersectEdges(edge2, edge3, edge.getCurrent());
                            edge3 = edge3.nextInAEL;
                        }
                    }
                }
            }
        }
    }

    private void intersectEdges(Edge edge, Edge edge2, Point.LongPoint longPoint) {
        Clipper.PolyFillType polyFillType;
        Clipper.PolyFillType polyFillType2;
        Clipper.PolyFillType polyFillType3;
        Clipper.PolyFillType polyFillType4;
        int iAbs;
        int iAbs2;
        int iAbs3;
        int iAbs4;
        LOGGER.entering(DefaultClipper.class.getName(), "insersectEdges");
        boolean z = edge.outIdx >= 0;
        boolean z2 = edge2.outIdx >= 0;
        setZ(longPoint, edge, edge2);
        if (edge.windDelta == 0 || edge2.windDelta == 0) {
            if (edge.windDelta == 0 && edge2.windDelta == 0) {
                return;
            }
            if (edge.polyTyp == edge2.polyTyp && edge.windDelta != edge2.windDelta && this.clipType == Clipper.ClipType.UNION) {
                if (edge.windDelta == 0) {
                    if (z2) {
                        addOutPt(edge, longPoint);
                        if (z) {
                            edge.outIdx = -1;
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (z) {
                    addOutPt(edge2, longPoint);
                    if (z2) {
                        edge2.outIdx = -1;
                        return;
                    }
                    return;
                }
                return;
            }
            if (edge.polyTyp != edge2.polyTyp) {
                if (edge.windDelta == 0 && Math.abs(edge2.windCnt) == 1 && (this.clipType != Clipper.ClipType.UNION || edge2.windCnt2 == 0)) {
                    addOutPt(edge, longPoint);
                    if (z) {
                        edge.outIdx = -1;
                        return;
                    }
                    return;
                }
                if (edge2.windDelta == 0 && Math.abs(edge.windCnt) == 1) {
                    if (this.clipType != Clipper.ClipType.UNION || edge.windCnt2 == 0) {
                        addOutPt(edge2, longPoint);
                        if (z2) {
                            edge2.outIdx = -1;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (edge.polyTyp == edge2.polyTyp) {
            if (edge.isEvenOddFillType(this.clipFillType, this.subjFillType)) {
                int i = edge.windCnt;
                edge.windCnt = edge2.windCnt;
                edge2.windCnt = i;
            } else {
                if (edge.windCnt + edge2.windDelta == 0) {
                    edge.windCnt = -edge.windCnt;
                } else {
                    edge.windCnt += edge2.windDelta;
                }
                if (edge2.windCnt - edge.windDelta == 0) {
                    edge2.windCnt = -edge2.windCnt;
                } else {
                    edge2.windCnt -= edge.windDelta;
                }
            }
        } else {
            if (!edge2.isEvenOddFillType(this.clipFillType, this.subjFillType)) {
                edge.windCnt2 += edge2.windDelta;
            } else {
                edge.windCnt2 = edge.windCnt2 == 0 ? 1 : 0;
            }
            if (!edge.isEvenOddFillType(this.clipFillType, this.subjFillType)) {
                edge2.windCnt2 -= edge.windDelta;
            } else {
                edge2.windCnt2 = edge2.windCnt2 == 0 ? 1 : 0;
            }
        }
        if (edge.polyTyp == Clipper.PolyType.SUBJECT) {
            polyFillType = this.subjFillType;
            polyFillType2 = this.clipFillType;
        } else {
            polyFillType = this.clipFillType;
            polyFillType2 = this.subjFillType;
        }
        if (edge2.polyTyp == Clipper.PolyType.SUBJECT) {
            polyFillType3 = this.subjFillType;
            polyFillType4 = this.clipFillType;
        } else {
            polyFillType3 = this.clipFillType;
            polyFillType4 = this.subjFillType;
        }
        int i2 = C05622.f493xe9aea078[polyFillType.ordinal()];
        if (i2 == 1) {
            iAbs = edge.windCnt;
        } else if (i2 == 2) {
            iAbs = -edge.windCnt;
        } else {
            iAbs = Math.abs(edge.windCnt);
        }
        int i3 = C05622.f493xe9aea078[polyFillType3.ordinal()];
        if (i3 == 1) {
            iAbs2 = edge2.windCnt;
        } else if (i3 == 2) {
            iAbs2 = -edge2.windCnt;
        } else {
            iAbs2 = Math.abs(edge2.windCnt);
        }
        if (z && z2) {
            if ((iAbs != 0 && iAbs != 1) || ((iAbs2 != 0 && iAbs2 != 1) || (edge.polyTyp != edge2.polyTyp && this.clipType != Clipper.ClipType.XOR))) {
                addLocalMaxPoly(edge, edge2, longPoint);
                return;
            }
            addOutPt(edge, longPoint);
            addOutPt(edge2, longPoint);
            Edge.swapSides(edge, edge2);
            Edge.swapPolyIndexes(edge, edge2);
            return;
        }
        if (z) {
            if (iAbs2 == 0 || iAbs2 == 1) {
                addOutPt(edge, longPoint);
                Edge.swapSides(edge, edge2);
                Edge.swapPolyIndexes(edge, edge2);
                return;
            }
            return;
        }
        if (z2) {
            if (iAbs == 0 || iAbs == 1) {
                addOutPt(edge2, longPoint);
                Edge.swapSides(edge, edge2);
                Edge.swapPolyIndexes(edge, edge2);
                return;
            }
            return;
        }
        if (iAbs == 0 || iAbs == 1) {
            if (iAbs2 == 0 || iAbs2 == 1) {
                int i4 = C05622.f493xe9aea078[polyFillType2.ordinal()];
                if (i4 == 1) {
                    iAbs3 = edge.windCnt2;
                } else if (i4 == 2) {
                    iAbs3 = -edge.windCnt2;
                } else {
                    iAbs3 = Math.abs(edge.windCnt2);
                }
                int i5 = C05622.f493xe9aea078[polyFillType4.ordinal()];
                if (i5 == 1) {
                    iAbs4 = edge2.windCnt2;
                } else if (i5 == 2) {
                    iAbs4 = -edge2.windCnt2;
                } else {
                    iAbs4 = Math.abs(edge2.windCnt2);
                }
                if (edge.polyTyp != edge2.polyTyp) {
                    addLocalMinPoly(edge, edge2, longPoint);
                    return;
                }
                if (iAbs == 1 && iAbs2 == 1) {
                    int i6 = C05622.$SwitchMap$com$itextpdf$text$pdf$parser$clipper$Clipper$ClipType[this.clipType.ordinal()];
                    if (i6 == 1) {
                        if (iAbs3 <= 0 || iAbs4 <= 0) {
                            return;
                        }
                        addLocalMinPoly(edge, edge2, longPoint);
                        return;
                    }
                    if (i6 == 2) {
                        if (iAbs3 > 0 || iAbs4 > 0) {
                            return;
                        }
                        addLocalMinPoly(edge, edge2, longPoint);
                        return;
                    }
                    if (i6 != 3) {
                        if (i6 != 4) {
                            return;
                        }
                        addLocalMinPoly(edge, edge2, longPoint);
                        return;
                    } else {
                        if ((edge.polyTyp != Clipper.PolyType.CLIP || iAbs3 <= 0 || iAbs4 <= 0) && (edge.polyTyp != Clipper.PolyType.SUBJECT || iAbs3 > 0 || iAbs4 > 0)) {
                            return;
                        }
                        addLocalMinPoly(edge, edge2, longPoint);
                        return;
                    }
                }
                Edge.swapSides(edge, edge2);
            }
        }
    }

    /* JADX INFO: renamed from: com.itextpdf.text.pdf.parser.clipper.DefaultClipper$2 */
    static /* synthetic */ class C05622 {
        static final /* synthetic */ int[] $SwitchMap$com$itextpdf$text$pdf$parser$clipper$Clipper$ClipType;

        /* JADX INFO: renamed from: $SwitchMap$com$itextpdf$text$pdf$parser$clipper$Clipper$PolyFillType */
        static final /* synthetic */ int[] f493xe9aea078;

        static {
            int[] iArr = new int[Clipper.ClipType.values().length];
            $SwitchMap$com$itextpdf$text$pdf$parser$clipper$Clipper$ClipType = iArr;
            try {
                iArr[Clipper.ClipType.INTERSECTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$itextpdf$text$pdf$parser$clipper$Clipper$ClipType[Clipper.ClipType.UNION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$itextpdf$text$pdf$parser$clipper$Clipper$ClipType[Clipper.ClipType.DIFFERENCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$itextpdf$text$pdf$parser$clipper$Clipper$ClipType[Clipper.ClipType.XOR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[Clipper.PolyFillType.values().length];
            f493xe9aea078 = iArr2;
            try {
                iArr2[Clipper.PolyFillType.POSITIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f493xe9aea078[Clipper.PolyFillType.NEGATIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private void intersectPoint(Edge edge, Edge edge2, Point.LongPoint[] longPointArr) {
        Point.LongPoint longPoint = new Point.LongPoint();
        longPointArr[0] = longPoint;
        if (edge.deltaX == edge2.deltaX) {
            longPoint.setY(Long.valueOf(edge.getCurrent().getY()));
            longPoint.setX(Long.valueOf(Edge.topX(edge, longPoint.getY())));
            return;
        }
        if (edge.getDelta().getX() == 0) {
            longPoint.setX(Long.valueOf(edge.getBot().getX()));
            if (edge2.isHorizontal()) {
                longPoint.setY(Long.valueOf(edge2.getBot().getY()));
            } else {
                longPoint.setY(Long.valueOf(Math.round((longPoint.getX() / edge2.deltaX) + (edge2.getBot().getY() - (edge2.getBot().getX() / edge2.deltaX)))));
            }
        } else if (edge2.getDelta().getX() == 0) {
            longPoint.setX(Long.valueOf(edge2.getBot().getX()));
            if (edge.isHorizontal()) {
                longPoint.setY(Long.valueOf(edge.getBot().getY()));
            } else {
                longPoint.setY(Long.valueOf(Math.round((longPoint.getX() / edge.deltaX) + (edge.getBot().getY() - (edge.getBot().getX() / edge.deltaX)))));
            }
        } else {
            double x = edge.getBot().getX() - (edge.getBot().getY() * edge.deltaX);
            double x2 = edge2.getBot().getX() - (edge2.getBot().getY() * edge2.deltaX);
            double d = (x2 - x) / (edge.deltaX - edge2.deltaX);
            longPoint.setY(Long.valueOf(Math.round(d)));
            if (Math.abs(edge.deltaX) < Math.abs(edge2.deltaX)) {
                longPoint.setX(Long.valueOf(Math.round((edge.deltaX * d) + x)));
            } else {
                longPoint.setX(Long.valueOf(Math.round((edge2.deltaX * d) + x2)));
            }
        }
        if (longPoint.getY() < edge.getTop().getY() || longPoint.getY() < edge2.getTop().getY()) {
            if (edge.getTop().getY() > edge2.getTop().getY()) {
                longPoint.setY(Long.valueOf(edge.getTop().getY()));
            } else {
                longPoint.setY(Long.valueOf(edge2.getTop().getY()));
            }
            if (Math.abs(edge.deltaX) < Math.abs(edge2.deltaX)) {
                longPoint.setX(Long.valueOf(Edge.topX(edge, longPoint.getY())));
            } else {
                longPoint.setX(Long.valueOf(Edge.topX(edge2, longPoint.getY())));
            }
        }
        if (longPoint.getY() > edge.getCurrent().getY()) {
            longPoint.setY(Long.valueOf(edge.getCurrent().getY()));
            if (Math.abs(edge.deltaX) > Math.abs(edge2.deltaX)) {
                longPoint.setX(Long.valueOf(Edge.topX(edge2, longPoint.getY())));
            } else {
                longPoint.setX(Long.valueOf(Edge.topX(edge, longPoint.getY())));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004b  */
    private void joinCommonEdges() {
        Path.OutRec lowerMostRec;
        for (int i = 0; i < this.joins.size(); i++) {
            Path.Join join = this.joins.get(i);
            Path.OutRec outRec = getOutRec(join.outPt1.idx);
            Path.OutRec outRec2 = getOutRec(join.outPt2.idx);
            if (outRec.getPoints() != null && outRec2.getPoints() != null && !outRec.isOpen && !outRec2.isOpen) {
                if (outRec == outRec2) {
                    lowerMostRec = outRec;
                } else if (isParam1RightOfParam2(outRec, outRec2)) {
                    lowerMostRec = outRec2;
                } else if (isParam1RightOfParam2(outRec2, outRec)) {
                    lowerMostRec = outRec;
                } else {
                    lowerMostRec = Path.OutPt.getLowerMostRec(outRec, outRec2);
                }
                if (joinPoints(join, outRec, outRec2)) {
                    if (outRec == outRec2) {
                        outRec.setPoints(join.outPt1);
                        outRec.bottomPt = null;
                        Path.OutRec outRecCreateOutRec = createOutRec();
                        outRecCreateOutRec.setPoints(join.outPt2);
                        updateOutPtIdxs(outRecCreateOutRec);
                        if (this.usingPolyTree) {
                            for (int i2 = 0; i2 < this.polyOuts.size() - 1; i2++) {
                                Path.OutRec outRec3 = this.polyOuts.get(i2);
                                if (outRec3.getPoints() != null && parseFirstLeft(outRec3.firstLeft) == outRec && outRec3.isHole != outRec.isHole && poly2ContainsPoly1(outRec3.getPoints(), join.outPt2)) {
                                    outRec3.firstLeft = outRecCreateOutRec;
                                }
                            }
                        }
                        if (poly2ContainsPoly1(outRecCreateOutRec.getPoints(), outRec.getPoints())) {
                            outRecCreateOutRec.isHole = !outRec.isHole;
                            outRecCreateOutRec.firstLeft = outRec;
                            if (this.usingPolyTree) {
                                fixupFirstLefts2(outRecCreateOutRec, outRec);
                            }
                            if ((outRecCreateOutRec.isHole ^ this.reverseSolution) == (outRecCreateOutRec.area() > 0.0d)) {
                                outRecCreateOutRec.getPoints().reversePolyPtLinks();
                            }
                        } else if (poly2ContainsPoly1(outRec.getPoints(), outRecCreateOutRec.getPoints())) {
                            outRecCreateOutRec.isHole = outRec.isHole;
                            outRec.isHole = !outRecCreateOutRec.isHole;
                            outRecCreateOutRec.firstLeft = outRec.firstLeft;
                            outRec.firstLeft = outRecCreateOutRec;
                            if (this.usingPolyTree) {
                                fixupFirstLefts2(outRec, outRecCreateOutRec);
                            }
                            if ((outRec.isHole ^ this.reverseSolution) == (outRec.area() > 0.0d)) {
                                outRec.getPoints().reversePolyPtLinks();
                            }
                        } else {
                            outRecCreateOutRec.isHole = outRec.isHole;
                            outRecCreateOutRec.firstLeft = outRec.firstLeft;
                            if (this.usingPolyTree) {
                                fixupFirstLefts1(outRec, outRecCreateOutRec);
                            }
                        }
                    } else {
                        outRec2.setPoints(null);
                        outRec2.bottomPt = null;
                        outRec2.Idx = outRec.Idx;
                        outRec.isHole = lowerMostRec.isHole;
                        if (lowerMostRec == outRec2) {
                            outRec.firstLeft = outRec2.firstLeft;
                        }
                        outRec2.firstLeft = outRec;
                        if (this.usingPolyTree) {
                            fixupFirstLefts2(outRec2, outRec);
                        }
                    }
                }
            }
        }
    }

    private long popScanbeam() {
        LOGGER.entering(DefaultClipper.class.getName(), "popBeam");
        long j = this.scanbeam.f492y;
        this.scanbeam = this.scanbeam.next;
        return j;
    }

    private void processEdgesAtTopOfScanbeam(long j) {
        LOGGER.entering(DefaultClipper.class.getName(), "processEdgesAtTopOfScanbeam");
        Edge edge = this.activeEdges;
        while (edge != null) {
            double d = j;
            boolean zIsMaxima = edge.isMaxima(d);
            if (zIsMaxima) {
                Edge maximaPair = edge.getMaximaPair();
                zIsMaxima = maximaPair == null || !maximaPair.isHorizontal();
            }
            if (zIsMaxima) {
                if (this.strictlySimple) {
                    InsertMaxima(edge.getTop().getX());
                }
                Edge edge2 = edge.prevInAEL;
                doMaxima(edge);
                if (edge2 == null) {
                    edge = this.activeEdges;
                } else {
                    edge = edge2.nextInAEL;
                }
            } else {
                if (edge.isIntermediate(d) && edge.nextInLML.isHorizontal()) {
                    Edge[] edgeArr = {edge};
                    updateEdgeIntoAEL(edgeArr);
                    edge = edgeArr[0];
                    if (edge.outIdx >= 0) {
                        addOutPt(edge, edge.getBot());
                    }
                    addEdgeToSEL(edge);
                } else {
                    edge.getCurrent().setX(Long.valueOf(Edge.topX(edge, j)));
                    edge.getCurrent().setY(Long.valueOf(j));
                }
                if (this.strictlySimple) {
                    Edge edge3 = edge.prevInAEL;
                    if (edge.outIdx >= 0 && edge.windDelta != 0 && edge3 != null && edge3.outIdx >= 0 && edge3.getCurrent().getX() == edge.getCurrent().getX() && edge3.windDelta != 0) {
                        Point.LongPoint longPoint = new Point.LongPoint(edge.getCurrent());
                        setZ(longPoint, edge3, edge);
                        addJoin(addOutPt(edge3, longPoint), addOutPt(edge, longPoint), longPoint);
                    }
                }
                edge = edge.nextInAEL;
            }
        }
        processHorizontals();
        this.maxima = null;
        Edge edge4 = this.activeEdges;
        while (edge4 != null) {
            if (edge4.isIntermediate(j)) {
                Path.OutPt outPtAddOutPt = edge4.outIdx >= 0 ? addOutPt(edge4, edge4.getTop()) : null;
                Edge[] edgeArr2 = {edge4};
                updateEdgeIntoAEL(edgeArr2);
                edge4 = edgeArr2[0];
                Edge edge5 = edge4.prevInAEL;
                Edge edge6 = edge4.nextInAEL;
                if (edge5 != null && edge5.getCurrent().getX() == edge4.getBot().getX() && edge5.getCurrent().getY() == edge4.getBot().getY() && outPtAddOutPt != null && edge5.outIdx >= 0 && edge5.getCurrent().getY() > edge5.getTop().getY() && Edge.slopesEqual(edge4, edge5, this.useFullRange) && edge4.windDelta != 0 && edge5.windDelta != 0) {
                    addJoin(outPtAddOutPt, addOutPt(edge5, edge4.getBot()), edge4.getTop());
                } else if (edge6 != null && edge6.getCurrent().getX() == edge4.getBot().getX() && edge6.getCurrent().getY() == edge4.getBot().getY() && outPtAddOutPt != null && edge6.outIdx >= 0 && edge6.getCurrent().getY() > edge6.getTop().getY() && Edge.slopesEqual(edge4, edge6, this.useFullRange) && edge4.windDelta != 0 && edge6.windDelta != 0) {
                    addJoin(outPtAddOutPt, addOutPt(edge6, edge4.getBot()), edge4.getTop());
                }
            }
            edge4 = edge4.nextInAEL;
        }
        LOGGER.exiting(DefaultClipper.class.getName(), "processEdgesAtTopOfScanbeam");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    private void processHorizontal(Edge edge) {
        Clipper.Direction[] directionArr;
        Edge edge2;
        Edge edge3;
        Path.Maxima maxima;
        boolean z;
        Edge edge4;
        Edge edge5;
        Edge edge6;
        Edge edge7;
        Edge edge8;
        Path.Maxima maxima2;
        boolean z2;
        Edge edge9;
        Edge edge10;
        LOGGER.entering(DefaultClipper.class.getName(), "isHorizontal");
        boolean z3 = true;
        Clipper.Direction[] directionArr2 = new Clipper.Direction[1];
        long[] jArr = new long[1];
        long[] jArr2 = new long[1];
        char c = 0;
        boolean z4 = edge.outIdx >= 0 && this.polyOuts.get(edge.outIdx).isOpen;
        getHorzDirection(edge, directionArr2, jArr, jArr2);
        Edge edge11 = edge;
        while (edge11.nextInLML != null && edge11.nextInLML.isHorizontal()) {
            edge11 = edge11.nextInLML;
        }
        Path.OutPt outPt = null;
        Edge maximaPair = edge11.nextInLML == null ? edge11.getMaximaPair() : null;
        Path.Maxima maxima3 = this.maxima;
        if (maxima3 != null) {
            if (directionArr2[0] == Clipper.Direction.LEFT_TO_RIGHT) {
                while (maxima3 != null && maxima3.f496X <= edge.getBot().getX()) {
                    maxima3 = maxima3.Next;
                }
                if (maxima3 != null && maxima3.f496X >= edge11.getBot().getX()) {
                    maxima3 = null;
                }
            } else {
                while (maxima3.Next != null && maxima3.Next.f496X < edge.getBot().getX()) {
                    maxima3 = maxima3.Next;
                }
                if (maxima3.f496X <= edge11.getTop().getX()) {
                    maxima3 = null;
                }
            }
        }
        Edge edge12 = edge;
        while (true) {
            ?? r16 = edge12 == edge11 ? z3 : c;
            Edge nextInAEL = edge12.getNextInAEL(directionArr2[c]);
            while (true) {
                if (nextInAEL == null) {
                    directionArr = directionArr2;
                    break;
                }
                if (maxima3 == null) {
                    directionArr = directionArr2;
                } else if (directionArr2[c] == Clipper.Direction.LEFT_TO_RIGHT) {
                    while (maxima3 != null && maxima3.f496X < nextInAEL.getCurrent().getX()) {
                        if (edge12.outIdx >= 0 && !z4) {
                            addOutPt(edge12, new Point.LongPoint(maxima3.f496X, edge12.getBot().getY()));
                        }
                        maxima3 = maxima3.Next;
                        directionArr2 = directionArr2;
                    }
                    directionArr = directionArr2;
                } else {
                    directionArr = directionArr2;
                    while (maxima3 != null && maxima3.f496X > nextInAEL.getCurrent().getX()) {
                        if (edge12.outIdx >= 0 && !z4) {
                            addOutPt(edge12, new Point.LongPoint(maxima3.f496X, edge12.getBot().getY()));
                        }
                        maxima3 = maxima3.Prev;
                    }
                }
                Path.Maxima maxima4 = maxima3;
                if ((directionArr[c] == Clipper.Direction.LEFT_TO_RIGHT && nextInAEL.getCurrent().getX() > jArr2[c]) || ((directionArr[c] == Clipper.Direction.RIGHT_TO_LEFT && nextInAEL.getCurrent().getX() < jArr[c]) || (nextInAEL.getCurrent().getX() == edge12.getTop().getX() && edge12.nextInLML != null && nextInAEL.deltaX < edge12.nextInLML.deltaX))) {
                    maxima3 = maxima4;
                    break;
                }
                if (edge12.outIdx < 0 || z4) {
                    edge2 = edge12;
                    edge3 = edge11;
                    maxima = maxima4;
                    z = z4;
                    edge4 = nextInAEL;
                    edge5 = maximaPair;
                } else {
                    Path.OutPt outPtAddOutPt = addOutPt(edge12, nextInAEL.getCurrent());
                    Edge edge13 = this.sortedEdges;
                    while (edge13 != null) {
                        if (edge13.outIdx >= 0) {
                            edge6 = edge13;
                            edge7 = edge12;
                            maxima2 = maxima4;
                            edge9 = nextInAEL;
                            edge8 = edge11;
                            z2 = z4;
                            edge10 = maximaPair;
                            if (doHorzSegmentsOverlap(edge12.getBot().getX(), edge12.getTop().getX(), edge13.getBot().getX(), edge13.getTop().getX())) {
                                addJoin(GetLastOutPt(edge6), outPtAddOutPt, edge6.getTop());
                            }
                        } else {
                            edge6 = edge13;
                            edge7 = edge12;
                            edge8 = edge11;
                            maxima2 = maxima4;
                            z2 = z4;
                            edge9 = nextInAEL;
                            edge10 = maximaPair;
                        }
                        edge13 = edge6.nextInSEL;
                        edge12 = edge7;
                        nextInAEL = edge9;
                        maximaPair = edge10;
                        maxima4 = maxima2;
                        edge11 = edge8;
                        z4 = z2;
                    }
                    edge2 = edge12;
                    edge3 = edge11;
                    maxima = maxima4;
                    z = z4;
                    edge4 = nextInAEL;
                    edge5 = maximaPair;
                    addGhostJoin(outPtAddOutPt, edge2.getBot());
                    outPt = outPtAddOutPt;
                }
                if (edge4 == edge5 && r16 != 0) {
                    Edge edge14 = edge2;
                    if (edge14.outIdx >= 0) {
                        addLocalMaxPoly(edge14, edge5, edge14.getTop());
                    }
                    deleteFromAEL(edge14);
                    deleteFromAEL(edge5);
                    return;
                }
                Edge edge15 = edge2;
                if (directionArr[0] == Clipper.Direction.LEFT_TO_RIGHT) {
                    intersectEdges(edge15, edge4, new Point.LongPoint(edge4.getCurrent().getX(), edge15.getCurrent().getY()));
                } else {
                    intersectEdges(edge4, edge15, new Point.LongPoint(edge4.getCurrent().getX(), edge15.getCurrent().getY()));
                }
                nextInAEL = edge4.getNextInAEL(directionArr[0]);
                swapPositionsInAEL(edge15, edge4);
                edge12 = edge15;
                maximaPair = edge5;
                directionArr2 = directionArr;
                maxima3 = maxima;
                edge11 = edge3;
                z4 = z;
                c = 0;
            }
            Edge edge16 = maximaPair;
            if (edge12.nextInLML != null && edge12.nextInLML.isHorizontal()) {
                Edge[] edgeArr = {edge12};
                updateEdgeIntoAEL(edgeArr);
                edge12 = edgeArr[0];
                if (edge12.outIdx >= 0) {
                    addOutPt(edge12, edge12.getBot());
                }
                Clipper.Direction[] directionArr3 = directionArr;
                getHorzDirection(edge12, directionArr3, jArr, jArr2);
                directionArr2 = directionArr3;
                maximaPair = edge16;
                edge11 = edge11;
                z4 = z4;
                z3 = true;
                c = 0;
            } else {
                if (edge12.outIdx >= 0 && outPt == null) {
                    Path.OutPt outPtGetLastOutPt = GetLastOutPt(edge12);
                    for (Edge edge17 = this.sortedEdges; edge17 != null; edge17 = edge17.nextInSEL) {
                        if (edge17.outIdx >= 0 && doHorzSegmentsOverlap(edge12.getBot().getX(), edge12.getTop().getX(), edge17.getBot().getX(), edge17.getTop().getX())) {
                            addJoin(GetLastOutPt(edge17), outPtGetLastOutPt, edge17.getTop());
                        }
                    }
                    addGhostJoin(outPtGetLastOutPt, edge12.getTop());
                }
                if (edge12.nextInLML != null) {
                    if (edge12.outIdx >= 0) {
                        Path.OutPt outPtAddOutPt2 = addOutPt(edge12, edge12.getTop());
                        Edge[] edgeArr2 = {edge12};
                        updateEdgeIntoAEL(edgeArr2);
                        Edge edge18 = edgeArr2[0];
                        if (edge18.windDelta == 0) {
                            return;
                        }
                        Edge edge19 = edge18.prevInAEL;
                        Edge edge20 = edge18.nextInAEL;
                        if (edge19 != null && edge19.getCurrent().getX() == edge18.getBot().getX() && edge19.getCurrent().getY() == edge18.getBot().getY() && edge19.windDelta != 0 && edge19.outIdx >= 0 && edge19.getCurrent().getY() > edge19.getTop().getY() && Edge.slopesEqual(edge18, edge19, this.useFullRange)) {
                            addJoin(outPtAddOutPt2, addOutPt(edge19, edge18.getBot()), edge18.getTop());
                            return;
                        }
                        if (edge20 == null || edge20.getCurrent().getX() != edge18.getBot().getX() || edge20.getCurrent().getY() != edge18.getBot().getY() || edge20.windDelta == 0 || edge20.outIdx < 0 || edge20.getCurrent().getY() <= edge20.getTop().getY() || !Edge.slopesEqual(edge18, edge20, this.useFullRange)) {
                            return;
                        }
                        addJoin(outPtAddOutPt2, addOutPt(edge20, edge18.getBot()), edge18.getTop());
                        return;
                    }
                    Edge[] edgeArr3 = {edge12};
                    updateEdgeIntoAEL(edgeArr3);
                    Edge edge21 = edgeArr3[0];
                    return;
                }
                if (edge12.outIdx >= 0) {
                    addOutPt(edge12, edge12.getTop());
                }
                deleteFromAEL(edge12);
                return;
            }
        }
    }

    private void processHorizontals() {
        LOGGER.entering(DefaultClipper.class.getName(), "processHorizontals");
        Edge edge = this.sortedEdges;
        while (edge != null) {
            deleteFromSEL(edge);
            processHorizontal(edge);
            edge = this.sortedEdges;
        }
    }

    private boolean processIntersections(long j) {
        LOGGER.entering(DefaultClipper.class.getName(), "processIntersections");
        if (this.activeEdges == null) {
            return true;
        }
        try {
            buildIntersectList(j);
            if (this.intersectList.size() == 0) {
                return true;
            }
            if (this.intersectList.size() != 1 && !fixupIntersectionOrder()) {
                return false;
            }
            processIntersectList();
            this.sortedEdges = null;
            return true;
        } catch (Exception e) {
            this.sortedEdges = null;
            this.intersectList.clear();
            throw new IllegalStateException("ProcessIntersections error", e);
        }
    }

    private void processIntersectList() {
        for (int i = 0; i < this.intersectList.size(); i++) {
            IntersectNode intersectNode = this.intersectList.get(i);
            intersectEdges(intersectNode.edge1, intersectNode.Edge2, intersectNode.getPt());
            swapPositionsInAEL(intersectNode.edge1, intersectNode.Edge2);
        }
        this.intersectList.clear();
    }

    @Override // com.itextpdf.text.pdf.parser.clipper.ClipperBase
    protected void reset() {
        super.reset();
        this.scanbeam = null;
        this.maxima = null;
        this.activeEdges = null;
        this.sortedEdges = null;
        for (ClipperBase.LocalMinima localMinima = this.minimaList; localMinima != null; localMinima = localMinima.next) {
            insertScanbeam(localMinima.f491y);
        }
    }

    private void setHoleState(Edge edge, Path.OutRec outRec) {
        boolean z = false;
        for (Edge edge2 = edge.prevInAEL; edge2 != null; edge2 = edge2.prevInAEL) {
            if (edge2.outIdx >= 0 && edge2.windDelta != 0) {
                z = !z;
                if (outRec.firstLeft == null) {
                    outRec.firstLeft = this.polyOuts.get(edge2.outIdx);
                }
            }
        }
        if (z) {
            outRec.isHole = true;
        }
    }

    private void setZ(Point.LongPoint longPoint, Edge edge, Edge edge2) {
        if (longPoint.getZ() != 0 || this.zFillFunction == null) {
            return;
        }
        if (longPoint.equals(edge.getBot())) {
            longPoint.setZ(Long.valueOf(edge.getBot().getZ()));
            return;
        }
        if (longPoint.equals(edge.getTop())) {
            longPoint.setZ(Long.valueOf(edge.getTop().getZ()));
            return;
        }
        if (longPoint.equals(edge2.getBot())) {
            longPoint.setZ(Long.valueOf(edge2.getBot().getZ()));
        } else if (longPoint.equals(edge2.getTop())) {
            longPoint.setZ(Long.valueOf(edge2.getTop().getZ()));
        } else {
            this.zFillFunction.zFill(edge.getBot(), edge.getTop(), edge2.getBot(), edge2.getTop(), longPoint);
        }
    }

    private void swapPositionsInAEL(Edge edge, Edge edge2) {
        Logger logger = LOGGER;
        logger.entering(DefaultClipper.class.getName(), "swapPositionsInAEL");
        if (edge.nextInAEL == edge.prevInAEL || edge2.nextInAEL == edge2.prevInAEL) {
            return;
        }
        if (edge.nextInAEL == edge2) {
            Edge edge3 = edge2.nextInAEL;
            if (edge3 != null) {
                edge3.prevInAEL = edge;
            }
            Edge edge4 = edge.prevInAEL;
            if (edge4 != null) {
                edge4.nextInAEL = edge2;
            }
            edge2.prevInAEL = edge4;
            edge2.nextInAEL = edge;
            edge.prevInAEL = edge2;
            edge.nextInAEL = edge3;
        } else if (edge2.nextInAEL == edge) {
            Edge edge5 = edge.nextInAEL;
            if (edge5 != null) {
                edge5.prevInAEL = edge2;
            }
            Edge edge6 = edge2.prevInAEL;
            if (edge6 != null) {
                edge6.nextInAEL = edge;
            }
            edge.prevInAEL = edge6;
            edge.nextInAEL = edge2;
            edge2.prevInAEL = edge;
            edge2.nextInAEL = edge5;
        } else {
            Edge edge7 = edge.nextInAEL;
            Edge edge8 = edge.prevInAEL;
            edge.nextInAEL = edge2.nextInAEL;
            if (edge.nextInAEL != null) {
                edge.nextInAEL.prevInAEL = edge;
            }
            edge.prevInAEL = edge2.prevInAEL;
            if (edge.prevInAEL != null) {
                edge.prevInAEL.nextInAEL = edge;
            }
            edge2.nextInAEL = edge7;
            if (edge2.nextInAEL != null) {
                edge2.nextInAEL.prevInAEL = edge2;
            }
            edge2.prevInAEL = edge8;
            if (edge2.prevInAEL != null) {
                edge2.prevInAEL.nextInAEL = edge2;
            }
        }
        if (edge.prevInAEL == null) {
            this.activeEdges = edge;
        } else if (edge2.prevInAEL == null) {
            this.activeEdges = edge2;
        }
        logger.exiting(DefaultClipper.class.getName(), "swapPositionsInAEL");
    }

    private void swapPositionsInSEL(Edge edge, Edge edge2) {
        if (edge.nextInSEL == null && edge.prevInSEL == null) {
            return;
        }
        if (edge2.nextInSEL == null && edge2.prevInSEL == null) {
            return;
        }
        if (edge.nextInSEL == edge2) {
            Edge edge3 = edge2.nextInSEL;
            if (edge3 != null) {
                edge3.prevInSEL = edge;
            }
            Edge edge4 = edge.prevInSEL;
            if (edge4 != null) {
                edge4.nextInSEL = edge2;
            }
            edge2.prevInSEL = edge4;
            edge2.nextInSEL = edge;
            edge.prevInSEL = edge2;
            edge.nextInSEL = edge3;
        } else if (edge2.nextInSEL == edge) {
            Edge edge5 = edge.nextInSEL;
            if (edge5 != null) {
                edge5.prevInSEL = edge2;
            }
            Edge edge6 = edge2.prevInSEL;
            if (edge6 != null) {
                edge6.nextInSEL = edge;
            }
            edge.prevInSEL = edge6;
            edge.nextInSEL = edge2;
            edge2.prevInSEL = edge;
            edge2.nextInSEL = edge5;
        } else {
            Edge edge7 = edge.nextInSEL;
            Edge edge8 = edge.prevInSEL;
            edge.nextInSEL = edge2.nextInSEL;
            if (edge.nextInSEL != null) {
                edge.nextInSEL.prevInSEL = edge;
            }
            edge.prevInSEL = edge2.prevInSEL;
            if (edge.prevInSEL != null) {
                edge.prevInSEL.nextInSEL = edge;
            }
            edge2.nextInSEL = edge7;
            if (edge2.nextInSEL != null) {
                edge2.nextInSEL.prevInSEL = edge2;
            }
            edge2.prevInSEL = edge8;
            if (edge2.prevInSEL != null) {
                edge2.prevInSEL.nextInSEL = edge2;
            }
        }
        if (edge.prevInSEL == null) {
            this.sortedEdges = edge;
        } else if (edge2.prevInSEL == null) {
            this.sortedEdges = edge2;
        }
    }

    private void updateEdgeIntoAEL(Edge[] edgeArr) {
        Edge edge = edgeArr[0];
        if (edge.nextInLML == null) {
            throw new IllegalStateException("UpdateEdgeIntoAEL: invalid call");
        }
        Edge edge2 = edge.prevInAEL;
        Edge edge3 = edge.nextInAEL;
        edge.nextInLML.outIdx = edge.outIdx;
        if (edge2 != null) {
            edge2.nextInAEL = edge.nextInLML;
        } else {
            this.activeEdges = edge.nextInLML;
        }
        if (edge3 != null) {
            edge3.prevInAEL = edge.nextInLML;
        }
        edge.nextInLML.side = edge.side;
        edge.nextInLML.windDelta = edge.windDelta;
        edge.nextInLML.windCnt = edge.windCnt;
        edge.nextInLML.windCnt2 = edge.windCnt2;
        Edge edge4 = edge.nextInLML;
        edgeArr[0] = edge4;
        edge4.setCurrent(edge4.getBot());
        edge4.prevInAEL = edge2;
        edge4.nextInAEL = edge3;
        if (edge4.isHorizontal()) {
            return;
        }
        insertScanbeam(edge4.getTop().getY());
    }

    private void updateOutPtIdxs(Path.OutRec outRec) {
        Path.OutPt points = outRec.getPoints();
        do {
            points.idx = outRec.Idx;
            points = points.prev;
        } while (points != outRec.getPoints());
    }

    private void updateWindingCount(Edge edge) {
        Edge edge2;
        LOGGER.entering(DefaultClipper.class.getName(), "updateWindingCount");
        Edge edge3 = edge.prevInAEL;
        while (edge3 != null && (edge3.polyTyp != edge.polyTyp || edge3.windDelta == 0)) {
            edge3 = edge3.prevInAEL;
        }
        if (edge3 == null) {
            edge.windCnt = edge.windDelta == 0 ? 1 : edge.windDelta;
            edge.windCnt2 = 0;
            edge2 = this.activeEdges;
        } else if (edge.windDelta == 0 && this.clipType != Clipper.ClipType.UNION) {
            edge.windCnt = 1;
            edge.windCnt2 = edge3.windCnt2;
            edge2 = edge3.nextInAEL;
        } else if (edge.isEvenOddFillType(this.clipFillType, this.subjFillType)) {
            if (edge.windDelta == 0) {
                int i = 1;
                for (Edge edge4 = edge3.prevInAEL; edge4 != null; edge4 = edge4.prevInAEL) {
                    if (edge4.polyTyp == edge3.polyTyp && edge4.windDelta != 0) {
                        i ^= 1;
                    }
                }
                edge.windCnt = i ^ 1;
            } else {
                edge.windCnt = edge.windDelta;
            }
            edge.windCnt2 = edge3.windCnt2;
            edge2 = edge3.nextInAEL;
        } else {
            if (edge3.windCnt * edge3.windDelta < 0) {
                if (Math.abs(edge3.windCnt) > 1) {
                    if (edge3.windDelta * edge.windDelta < 0) {
                        edge.windCnt = edge3.windCnt;
                    } else {
                        edge.windCnt = edge3.windCnt + edge.windDelta;
                    }
                } else {
                    edge.windCnt = edge.windDelta == 0 ? 1 : edge.windDelta;
                }
            } else if (edge.windDelta == 0) {
                edge.windCnt = edge3.windCnt < 0 ? edge3.windCnt - 1 : edge3.windCnt + 1;
            } else if (edge3.windDelta * edge.windDelta < 0) {
                edge.windCnt = edge3.windCnt;
            } else {
                edge.windCnt = edge3.windCnt + edge.windDelta;
            }
            edge.windCnt2 = edge3.windCnt2;
            edge2 = edge3.nextInAEL;
        }
        if (!edge.isEvenOddAltFillType(this.clipFillType, this.subjFillType)) {
            while (edge2 != edge) {
                edge.windCnt2 += edge2.windDelta;
                edge2 = edge2.nextInAEL;
            }
        } else {
            while (edge2 != edge) {
                if (edge2.windDelta != 0) {
                    edge.windCnt2 = edge.windCnt2 == 0 ? 1 : 0;
                }
                edge2 = edge2.nextInAEL;
            }
        }
    }
}
