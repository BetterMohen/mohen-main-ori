package com.mohen.edu.main.newbc;

/* JADX INFO: loaded from: classes.dex */
public class GenericGFPoly {
    private int[] coefficients;
    private boolean encoding;
    private GenericGF field;

    public GenericGFPoly(GenericGF genericGF, int[] iArr, boolean z) {
        if (z) {
            if (iArr.length == 0) {
                throw new ArgumentException("No coefficients provided", "coefficients");
            }
            this.field = genericGF;
            this.encoding = z;
            int length = iArr.length;
            if (length > 1 && iArr[0] == 0) {
                int i = 1;
                while (i < length && iArr[i] == 0) {
                    i++;
                }
                if (i == length) {
                    this.coefficients = new int[]{0};
                    return;
                }
                int[] iArr2 = new int[length - i];
                this.coefficients = iArr2;
                System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
                return;
            }
            this.coefficients = iArr;
            return;
        }
        if (iArr.length == 0) {
            throw new ArgumentException("No coefficients provided", "coefficients");
        }
        this.field = genericGF;
        this.encoding = z;
        this.coefficients = iArr;
    }

    public int[] getCoefficients() {
        return this.coefficients;
    }

    public int Degree() {
        return this.coefficients.length - 1;
    }

    public boolean isZero() {
        int i = 0;
        while (true) {
            int[] iArr = this.coefficients;
            if (i >= iArr.length) {
                return true;
            }
            if (iArr[i] != 0) {
                return false;
            }
            i++;
        }
    }

    public GenericGFPoly buildMonomial(int i, int i2) {
        if (i < 0) {
            throw new ArgumentException("Degree must be positive", "degree");
        }
        if (i2 == 0) {
            return new GenericGFPoly(this.field, new int[]{0}, this.encoding);
        }
        int[] iArr = new int[i + 1];
        iArr[0] = i2;
        return new GenericGFPoly(this.field, iArr, this.encoding);
    }

    public int getCoefficient(int i) {
        int[] iArr = this.coefficients;
        return iArr[(iArr.length - 1) - i];
    }

    public int evaluateAt(int i) {
        if (i == 0) {
            return getCoefficient(0);
        }
        int[] iArr = this.coefficients;
        int length = iArr.length;
        if (i == 1) {
            int iAddOrSubtract = 0;
            for (int i2 : iArr) {
                iAddOrSubtract = GenericGF.addOrSubtract(iAddOrSubtract, i2);
            }
            return iAddOrSubtract;
        }
        int iAddOrSubtract2 = iArr[0];
        for (int i3 = 1; i3 < length; i3++) {
            iAddOrSubtract2 = GenericGF.addOrSubtract(this.field.multiply(i, iAddOrSubtract2), this.coefficients[i3]);
        }
        return iAddOrSubtract2;
    }

    protected GenericGFPoly addOrSubtract(GenericGFPoly genericGFPoly) {
        if (!this.field.equals(genericGFPoly.field)) {
            throw new ArgumentException("GenericGFPolys do not have same GenericGF field", "");
        }
        if (isZero()) {
            return genericGFPoly;
        }
        if (genericGFPoly.isZero()) {
            return this;
        }
        int[] iArr = this.coefficients;
        int[] iArr2 = genericGFPoly.coefficients;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i = length; i < iArr.length; i++) {
            iArr3[i] = GenericGF.addOrSubtract(iArr2[i - length], iArr[i]);
        }
        return new GenericGFPoly(this.field, iArr3, this.encoding);
    }

    protected GenericGFPoly multiply(GenericGFPoly genericGFPoly) {
        if (!this.field.equals(genericGFPoly.field)) {
            throw new ArgumentException("GenericGFPolys do not have same GenericGF field", "");
        }
        if (isZero() || genericGFPoly.isZero()) {
            return new GenericGFPoly(this.field, new int[]{0}, this.encoding);
        }
        int[] iArr = this.coefficients;
        int length = iArr.length;
        int[] iArr2 = genericGFPoly.coefficients;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            for (int i3 = 0; i3 < length2; i3++) {
                int i4 = i + i3;
                iArr3[i4] = GenericGF.addOrSubtract(iArr3[i4], this.field.multiply(i2, iArr2[i3]));
            }
        }
        return new GenericGFPoly(this.field, iArr3, this.encoding);
    }

    protected GenericGFPoly multiply(int i) {
        if (i == 0) {
            return new GenericGFPoly(this.field, new int[]{0}, this.encoding);
        }
        if (i == 1) {
            return this;
        }
        int length = this.coefficients.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = this.field.multiply(this.coefficients[i2], i);
        }
        return new GenericGFPoly(this.field, iArr, this.encoding);
    }

    protected GenericGFPoly multiplyByMonomial(int i, int i2) {
        if (i < 0) {
            throw new ArgumentException("Degree must be positive", "degree");
        }
        if (i2 == 0) {
            return new GenericGFPoly(this.field, new int[]{0}, this.encoding);
        }
        int length = this.coefficients.length;
        int[] iArr = new int[i + length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = this.field.multiply(this.coefficients[i3], i2);
        }
        return new GenericGFPoly(this.field, iArr, this.encoding);
    }

    protected GenericGFPoly[] divide(GenericGFPoly genericGFPoly) {
        if (!this.field.equals(genericGFPoly.field)) {
            throw new ArgumentException("GenericGFPolys do not have same GenericGF field", "");
        }
        if (genericGFPoly.isZero()) {
            throw new ArgumentException("Divide by 0", "other");
        }
        GenericGFPoly genericGFPoly2 = new GenericGFPoly(this.field, new int[]{0}, this.encoding);
        int iInverse = this.field.inverse(genericGFPoly.getCoefficient(genericGFPoly.Degree()));
        GenericGFPoly genericGFPolyAddOrSubtract = this;
        while (genericGFPolyAddOrSubtract.Degree() >= genericGFPoly.Degree() && !genericGFPolyAddOrSubtract.isZero()) {
            int iDegree = genericGFPolyAddOrSubtract.Degree() - genericGFPoly.Degree();
            int iMultiply = this.field.multiply(genericGFPolyAddOrSubtract.getCoefficient(genericGFPolyAddOrSubtract.Degree()), iInverse);
            GenericGFPoly genericGFPolyMultiplyByMonomial = genericGFPoly.multiplyByMonomial(iDegree, iMultiply);
            genericGFPoly2 = genericGFPoly2.addOrSubtract(buildMonomial(iDegree, iMultiply));
            genericGFPolyAddOrSubtract = genericGFPolyAddOrSubtract.addOrSubtract(genericGFPolyMultiplyByMonomial);
        }
        return new GenericGFPoly[]{genericGFPoly2, genericGFPolyAddOrSubtract};
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(Degree() * 8);
        for (int iDegree = Degree(); iDegree >= 0; iDegree--) {
            int coefficient = getCoefficient(iDegree);
            if (coefficient != 0) {
                if (coefficient < 0) {
                    sb.append(" - ");
                    coefficient = -coefficient;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (iDegree == 0 || coefficient != 1) {
                    int iLog = this.field.log(coefficient);
                    if (iLog == 0) {
                        sb.append('1');
                    } else if (iLog == 1) {
                        sb.append('a');
                    } else {
                        sb.append("a^");
                        sb.append(iLog);
                    }
                }
                if (iDegree != 0) {
                    if (iDegree == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(iDegree);
                    }
                }
            }
        }
        return sb.toString();
    }
}
