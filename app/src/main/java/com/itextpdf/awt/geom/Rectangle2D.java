package com.itextpdf.awt.geom;

import com.itextpdf.awt.geom.misc.HashCode;
import com.itextpdf.awt.geom.misc.Messages;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class Rectangle2D extends RectangularShape {
    public static final int OUT_BOTTOM = 8;
    public static final int OUT_LEFT = 1;
    public static final int OUT_RIGHT = 4;
    public static final int OUT_TOP = 2;

    public abstract Rectangle2D createIntersection(Rectangle2D rectangle2D);

    public abstract Rectangle2D createUnion(Rectangle2D rectangle2D);

    public abstract int outcode(double d, double d2);

    public abstract void setRect(double d, double d2, double d3, double d4);

    public static class Float extends Rectangle2D {
        public float height;
        public float width;

        /* JADX INFO: renamed from: x */
        public float f150x;

        /* JADX INFO: renamed from: y */
        public float f151y;

        public Float() {
        }

        public Float(float f, float f2, float f3, float f4) {
            setRect(f, f2, f3, f4);
        }

        @Override // com.itextpdf.awt.geom.RectangularShape
        public double getX() {
            return this.f150x;
        }

        @Override // com.itextpdf.awt.geom.RectangularShape
        public double getY() {
            return this.f151y;
        }

        @Override // com.itextpdf.awt.geom.RectangularShape
        public double getWidth() {
            return this.width;
        }

        @Override // com.itextpdf.awt.geom.RectangularShape
        public double getHeight() {
            return this.height;
        }

        @Override // com.itextpdf.awt.geom.RectangularShape
        public boolean isEmpty() {
            return this.width <= 0.0f || this.height <= 0.0f;
        }

        public void setRect(float f, float f2, float f3, float f4) {
            this.f150x = f;
            this.f151y = f2;
            this.width = f3;
            this.height = f4;
        }

        @Override // com.itextpdf.awt.geom.Rectangle2D
        public void setRect(double d, double d2, double d3, double d4) {
            this.f150x = (float) d;
            this.f151y = (float) d2;
            this.width = (float) d3;
            this.height = (float) d4;
        }

        @Override // com.itextpdf.awt.geom.Rectangle2D
        public void setRect(Rectangle2D rectangle2D) {
            this.f150x = (float) rectangle2D.getX();
            this.f151y = (float) rectangle2D.getY();
            this.width = (float) rectangle2D.getWidth();
            this.height = (float) rectangle2D.getHeight();
        }

        @Override // com.itextpdf.awt.geom.Rectangle2D
        public int outcode(double d, double d2) {
            int i;
            float f = this.width;
            if (f <= 0.0f) {
                i = 5;
            } else {
                float f2 = this.f150x;
                if (d < f2) {
                    i = 1;
                } else {
                    i = d > ((double) (f2 + f)) ? 4 : 0;
                }
            }
            float f3 = this.height;
            if (f3 <= 0.0f) {
                return i | 10;
            }
            float f4 = this.f151y;
            if (d2 < f4) {
                return i | 2;
            }
            return d2 > ((double) (f4 + f3)) ? i | 8 : i;
        }

        @Override // com.itextpdf.awt.geom.Rectangle2D, com.itextpdf.awt.geom.Shape
        public Rectangle2D getBounds2D() {
            return new Float(this.f150x, this.f151y, this.width, this.height);
        }

        @Override // com.itextpdf.awt.geom.Rectangle2D
        public Rectangle2D createIntersection(Rectangle2D rectangle2D) {
            Rectangle2D rectangle2D2;
            if (rectangle2D instanceof Double) {
                rectangle2D2 = new Double();
            } else {
                rectangle2D2 = new Float();
            }
            Rectangle2D.intersect(this, rectangle2D, rectangle2D2);
            return rectangle2D2;
        }

        @Override // com.itextpdf.awt.geom.Rectangle2D
        public Rectangle2D createUnion(Rectangle2D rectangle2D) {
            Rectangle2D rectangle2D2;
            if (rectangle2D instanceof Double) {
                rectangle2D2 = new Double();
            } else {
                rectangle2D2 = new Float();
            }
            Rectangle2D.union(this, rectangle2D, rectangle2D2);
            return rectangle2D2;
        }

        public String toString() {
            return getClass().getName() + "[x=" + this.f150x + ",y=" + this.f151y + ",width=" + this.width + ",height=" + this.height + LatexConstant.Bracket_Right;
        }
    }

    public static class Double extends Rectangle2D {
        public double height;
        public double width;

        /* JADX INFO: renamed from: x */
        public double f148x;

        /* JADX INFO: renamed from: y */
        public double f149y;

        public Double() {
        }

        public Double(double d, double d2, double d3, double d4) {
            setRect(d, d2, d3, d4);
        }

        @Override // com.itextpdf.awt.geom.RectangularShape
        public double getX() {
            return this.f148x;
        }

        @Override // com.itextpdf.awt.geom.RectangularShape
        public double getY() {
            return this.f149y;
        }

        @Override // com.itextpdf.awt.geom.RectangularShape
        public double getWidth() {
            return this.width;
        }

        @Override // com.itextpdf.awt.geom.RectangularShape
        public double getHeight() {
            return this.height;
        }

        @Override // com.itextpdf.awt.geom.RectangularShape
        public boolean isEmpty() {
            return this.width <= 0.0d || this.height <= 0.0d;
        }

        @Override // com.itextpdf.awt.geom.Rectangle2D
        public void setRect(double d, double d2, double d3, double d4) {
            this.f148x = d;
            this.f149y = d2;
            this.width = d3;
            this.height = d4;
        }

        @Override // com.itextpdf.awt.geom.Rectangle2D
        public void setRect(Rectangle2D rectangle2D) {
            this.f148x = rectangle2D.getX();
            this.f149y = rectangle2D.getY();
            this.width = rectangle2D.getWidth();
            this.height = rectangle2D.getHeight();
        }

        @Override // com.itextpdf.awt.geom.Rectangle2D
        public int outcode(double d, double d2) {
            int i;
            double d3 = this.width;
            if (d3 <= 0.0d) {
                i = 5;
            } else {
                double d4 = this.f148x;
                if (d < d4) {
                    i = 1;
                } else {
                    i = d > d4 + d3 ? 4 : 0;
                }
            }
            double d5 = this.height;
            if (d5 <= 0.0d) {
                return i | 10;
            }
            double d6 = this.f149y;
            if (d2 < d6) {
                return i | 2;
            }
            return d2 > d6 + d5 ? i | 8 : i;
        }

        @Override // com.itextpdf.awt.geom.Rectangle2D, com.itextpdf.awt.geom.Shape
        public Rectangle2D getBounds2D() {
            return new Double(this.f148x, this.f149y, this.width, this.height);
        }

        @Override // com.itextpdf.awt.geom.Rectangle2D
        public Rectangle2D createIntersection(Rectangle2D rectangle2D) {
            Double r0 = new Double();
            Rectangle2D.intersect(this, rectangle2D, r0);
            return r0;
        }

        @Override // com.itextpdf.awt.geom.Rectangle2D
        public Rectangle2D createUnion(Rectangle2D rectangle2D) {
            Double r0 = new Double();
            Rectangle2D.union(this, rectangle2D, r0);
            return r0;
        }

        public String toString() {
            return getClass().getName() + "[x=" + this.f148x + ",y=" + this.f149y + ",width=" + this.width + ",height=" + this.height + LatexConstant.Bracket_Right;
        }
    }

    class Iterator implements PathIterator {
        double height;
        int index;

        /* JADX INFO: renamed from: t */
        AffineTransform f152t;
        double width;

        /* JADX INFO: renamed from: x */
        double f153x;

        /* JADX INFO: renamed from: y */
        double f154y;

        @Override // com.itextpdf.awt.geom.PathIterator
        public int getWindingRule() {
            return 1;
        }

        Iterator(Rectangle2D rectangle2D, AffineTransform affineTransform) {
            this.f153x = rectangle2D.getX();
            this.f154y = rectangle2D.getY();
            this.width = rectangle2D.getWidth();
            double height = rectangle2D.getHeight();
            this.height = height;
            this.f152t = affineTransform;
            if (this.width < 0.0d || height < 0.0d) {
                this.index = 6;
            }
        }

        @Override // com.itextpdf.awt.geom.PathIterator
        public boolean isDone() {
            return this.index > 5;
        }

        @Override // com.itextpdf.awt.geom.PathIterator
        public void next() {
            this.index++;
        }

        @Override // com.itextpdf.awt.geom.PathIterator
        public int currentSegment(double[] dArr) {
            if (isDone()) {
                throw new NoSuchElementException(Messages.getString("awt.4B"));
            }
            int i = this.index;
            if (i == 5) {
                return 4;
            }
            int i2 = 0;
            if (i == 0) {
                dArr[0] = this.f153x;
                dArr[1] = this.f154y;
            } else {
                if (i == 1) {
                    dArr[0] = this.f153x + this.width;
                    dArr[1] = this.f154y;
                } else if (i == 2) {
                    dArr[0] = this.f153x + this.width;
                    dArr[1] = this.f154y + this.height;
                } else if (i == 3) {
                    dArr[0] = this.f153x;
                    dArr[1] = this.f154y + this.height;
                } else if (i == 4) {
                    dArr[0] = this.f153x;
                    dArr[1] = this.f154y;
                }
                i2 = 1;
            }
            AffineTransform affineTransform = this.f152t;
            if (affineTransform != null) {
                affineTransform.transform(dArr, 0, dArr, 0, 1);
            }
            return i2;
        }

        @Override // com.itextpdf.awt.geom.PathIterator
        public int currentSegment(float[] fArr) {
            if (isDone()) {
                throw new NoSuchElementException(Messages.getString("awt.4B"));
            }
            int i = this.index;
            if (i == 5) {
                return 4;
            }
            int i2 = 0;
            if (i == 0) {
                fArr[0] = (float) this.f153x;
                fArr[1] = (float) this.f154y;
            } else {
                if (i == 1) {
                    fArr[0] = (float) (this.f153x + this.width);
                    fArr[1] = (float) this.f154y;
                } else if (i == 2) {
                    fArr[0] = (float) (this.f153x + this.width);
                    fArr[1] = (float) (this.f154y + this.height);
                } else if (i == 3) {
                    fArr[0] = (float) this.f153x;
                    fArr[1] = (float) (this.f154y + this.height);
                } else if (i == 4) {
                    fArr[0] = (float) this.f153x;
                    fArr[1] = (float) this.f154y;
                }
                i2 = 1;
            }
            AffineTransform affineTransform = this.f152t;
            if (affineTransform != null) {
                affineTransform.transform(fArr, 0, fArr, 0, 1);
            }
            return i2;
        }
    }

    protected Rectangle2D() {
    }

    public void setRect(Rectangle2D rectangle2D) {
        setRect(rectangle2D.getX(), rectangle2D.getY(), rectangle2D.getWidth(), rectangle2D.getHeight());
    }

    @Override // com.itextpdf.awt.geom.RectangularShape
    public void setFrame(double d, double d2, double d3, double d4) {
        setRect(d, d2, d3, d4);
    }

    @Override // com.itextpdf.awt.geom.Shape
    public Rectangle2D getBounds2D() {
        return (Rectangle2D) clone();
    }

    public boolean intersectsLine(double d, double d2, double d3, double d4) {
        double x = getX();
        double y = getY();
        double width = x + getWidth();
        double height = y + getHeight();
        return (x <= d && d <= width && y <= d2 && d2 <= height) || (x <= d3 && d3 <= width && y <= d4 && d4 <= height) || Line2D.linesIntersect(x, y, width, height, d, d2, d3, d4) || Line2D.linesIntersect(width, y, x, height, d, d2, d3, d4);
    }

    public boolean intersectsLine(Line2D line2D) {
        return intersectsLine(line2D.getX1(), line2D.getY1(), line2D.getX2(), line2D.getY2());
    }

    public int outcode(Point2D point2D) {
        return outcode(point2D.getX(), point2D.getY());
    }

    @Override // com.itextpdf.awt.geom.Shape
    public boolean contains(double d, double d2) {
        if (isEmpty()) {
            return false;
        }
        double x = getX();
        double y = getY();
        return x <= d && d < getWidth() + x && y <= d2 && d2 < getHeight() + y;
    }

    @Override // com.itextpdf.awt.geom.Shape
    public boolean intersects(double d, double d2, double d3, double d4) {
        if (isEmpty() || d3 <= 0.0d || d4 <= 0.0d) {
            return false;
        }
        double x = getX();
        double y = getY();
        return d + d3 > x && d < getWidth() + x && d2 + d4 > y && d2 < getHeight() + y;
    }

    @Override // com.itextpdf.awt.geom.Shape
    public boolean contains(double d, double d2, double d3, double d4) {
        if (isEmpty() || d3 <= 0.0d || d4 <= 0.0d) {
            return false;
        }
        double x = getX();
        double y = getY();
        return x <= d && d + d3 <= getWidth() + x && y <= d2 && d2 + d4 <= getHeight() + y;
    }

    public static void intersect(Rectangle2D rectangle2D, Rectangle2D rectangle2D2, Rectangle2D rectangle2D3) {
        double dMax = Math.max(rectangle2D.getMinX(), rectangle2D2.getMinX());
        double dMax2 = Math.max(rectangle2D.getMinY(), rectangle2D2.getMinY());
        rectangle2D3.setFrame(dMax, dMax2, Math.min(rectangle2D.getMaxX(), rectangle2D2.getMaxX()) - dMax, Math.min(rectangle2D.getMaxY(), rectangle2D2.getMaxY()) - dMax2);
    }

    public static void union(Rectangle2D rectangle2D, Rectangle2D rectangle2D2, Rectangle2D rectangle2D3) {
        double dMin = Math.min(rectangle2D.getMinX(), rectangle2D2.getMinX());
        double dMin2 = Math.min(rectangle2D.getMinY(), rectangle2D2.getMinY());
        rectangle2D3.setFrame(dMin, dMin2, Math.max(rectangle2D.getMaxX(), rectangle2D2.getMaxX()) - dMin, Math.max(rectangle2D.getMaxY(), rectangle2D2.getMaxY()) - dMin2);
    }

    public void add(double d, double d2) {
        double dMin = Math.min(getMinX(), d);
        double dMin2 = Math.min(getMinY(), d2);
        setRect(dMin, dMin2, Math.max(getMaxX(), d) - dMin, Math.max(getMaxY(), d2) - dMin2);
    }

    public void add(Point2D point2D) {
        add(point2D.getX(), point2D.getY());
    }

    public void add(Rectangle2D rectangle2D) {
        union(this, rectangle2D, this);
    }

    @Override // com.itextpdf.awt.geom.Shape
    public PathIterator getPathIterator(AffineTransform affineTransform) {
        return new Iterator(this, affineTransform);
    }

    @Override // com.itextpdf.awt.geom.RectangularShape, com.itextpdf.awt.geom.Shape
    public PathIterator getPathIterator(AffineTransform affineTransform, double d) {
        return new Iterator(this, affineTransform);
    }

    public int hashCode() {
        HashCode hashCode = new HashCode();
        hashCode.append(getX());
        hashCode.append(getY());
        hashCode.append(getWidth());
        hashCode.append(getHeight());
        return hashCode.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Rectangle2D)) {
            return false;
        }
        Rectangle2D rectangle2D = (Rectangle2D) obj;
        return getX() == rectangle2D.getX() && getY() == rectangle2D.getY() && getWidth() == rectangle2D.getWidth() && getHeight() == rectangle2D.getHeight();
    }
}
