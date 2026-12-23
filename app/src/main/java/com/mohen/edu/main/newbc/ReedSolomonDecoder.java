package com.mohen.edu.main.newbc;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ReedSolomonDecoder {
    private GenericGF field;

    public ReedSolomonDecoder(GenericGF genericGF) {
        this.field = genericGF;
    }

    public boolean Decode(int[] iArr, int i) {
        return Decode(iArr, i, null);
    }

    public boolean Decode(int[] iArr, int i, int[] iArr2) {
        int[] iArrFindErrorLocations;
        if (iArr.length >= this.field.getSize()) {
            throw new ArgumentException("Message is too long for this field", "received");
        }
        if (i <= 0) {
            throw new ArgumentException("No error correction bytes provided", "twoS");
        }
        if (iArr.length - i <= 0) {
            throw new ArgumentException("No data bytes provided", "twoS");
        }
        int[] iArr3 = new int[i];
        if (iArr2 == null) {
            iArr2 = new int[0];
        } else {
            for (int i2 : iArr2) {
                iArr[i2] = 0;
            }
        }
        if (iArr2.length > i) {
            return false;
        }
        GenericGFPoly genericGFPoly = new GenericGFPoly(this.field, iArr, false);
        boolean z = true;
        for (int i3 = 0; i3 < i; i3++) {
            GenericGF genericGF = this.field;
            int iEvaluateAt = genericGFPoly.evaluateAt(genericGF.exp(genericGF.getGeneratorBase() + i3));
            iArr3[(i - 1) - i3] = iEvaluateAt;
            if (iEvaluateAt != 0) {
                z = false;
            }
        }
        if (z) {
            return true;
        }
        GenericGFPoly genericGFPoly2 = new GenericGFPoly(this.field, iArr3, false);
        GenericGFPoly genericGFPolyRunBerlekampMasseyAlgorithm = runBerlekampMasseyAlgorithm(calculateForneySyndromes(genericGFPoly2, iArr2, iArr.length), iArr2.length);
        if (genericGFPolyRunBerlekampMasseyAlgorithm == null || (iArrFindErrorLocations = findErrorLocations(genericGFPolyRunBerlekampMasseyAlgorithm)) == null) {
            return false;
        }
        int length = iArrFindErrorLocations.length;
        int[] iArr4 = new int[length];
        for (int i4 = 0; i4 < iArrFindErrorLocations.length; i4++) {
            iArr4[i4] = this.field.log(iArrFindErrorLocations[i4]);
        }
        int length2 = iArr2.length;
        int[] iArr5 = new int[length2];
        for (int i5 = 0; i5 < iArr2.length; i5++) {
            iArr5[i5] = (iArr.length - 1) - iArr2[i5];
        }
        int i6 = length + length2;
        int[] iArr6 = new int[i6];
        System.arraycopy(iArr4, 0, iArr6, 0, length);
        System.arraycopy(iArr5, 0, iArr6, length, length2);
        GenericGFPoly genericGFPolyFindErrorEvaluator = findErrorEvaluator(genericGFPoly2, findErrataLocator(iArr6));
        if (genericGFPolyFindErrorEvaluator == null) {
            return false;
        }
        int[] iArr7 = new int[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            iArr7[i7] = this.field.exp(iArr6[i7]);
        }
        int[] iArrFindErrorMagnitudes = findErrorMagnitudes(genericGFPolyFindErrorEvaluator, iArr7);
        if (iArrFindErrorMagnitudes == null) {
            return false;
        }
        for (int i8 = 0; i8 < i6; i8++) {
            int length3 = (iArr.length - 1) - this.field.log(iArr7[i8]);
            if (length3 < 0) {
                return false;
            }
            iArr[length3] = GenericGF.addOrSubtract(iArr[length3], iArrFindErrorMagnitudes[i8]);
        }
        GenericGFPoly genericGFPoly3 = new GenericGFPoly(this.field, iArr, false);
        boolean z2 = false;
        for (int i9 = 0; i9 < i; i9++) {
            GenericGF genericGF2 = this.field;
            if (genericGFPoly3.evaluateAt(genericGF2.exp(genericGF2.getGeneratorBase() + i9)) != 0) {
                z2 = true;
            }
        }
        return !z2;
    }

    protected GenericGFPoly calculateForneySyndromes(GenericGFPoly genericGFPoly, int[] iArr, int i) {
        int[] iArr2 = new int[iArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            iArr2[i2] = (i - 1) - iArr[i2];
        }
        int length = genericGFPoly.getCoefficients().length;
        int[] iArr3 = new int[genericGFPoly.getCoefficients().length];
        System.arraycopy(genericGFPoly.getCoefficients(), 0, iArr3, 0, genericGFPoly.getCoefficients().length);
        GenericGFPoly genericGFPoly2 = new GenericGFPoly(this.field, iArr3, false);
        for (int i3 = 0; i3 < iArr.length; i3++) {
            int iExp = this.field.exp(iArr2[i3]);
            int i4 = 0;
            while (i4 < genericGFPoly2.getCoefficients().length - 1) {
                int[] coefficients = genericGFPoly2.getCoefficients();
                int i5 = (length - i4) - 1;
                int iMultiply = this.field.multiply(genericGFPoly2.getCoefficient(i4), iExp);
                i4++;
                coefficients[i5] = GenericGF.addOrSubtract(iMultiply, genericGFPoly2.getCoefficient(i4));
            }
        }
        return genericGFPoly2;
    }

    protected GenericGFPoly runBerlekampMasseyAlgorithm(GenericGFPoly genericGFPoly, int i) {
        GenericGFPoly genericGFPoly2 = new GenericGFPoly(this.field, new int[]{1}, false);
        GenericGFPoly genericGFPoly3 = new GenericGFPoly(this.field, new int[]{1}, false);
        for (int i2 = 0; i2 < genericGFPoly.getCoefficients().length - i; i2++) {
            int coefficient = genericGFPoly.getCoefficient(i2);
            for (int i3 = 1; i3 < genericGFPoly2.getCoefficients().length; i3++) {
                coefficient ^= this.field.multiply(genericGFPoly2.getCoefficient(i3), genericGFPoly.getCoefficient(i2 - i3));
            }
            ArrayList arrayList = new ArrayList();
            for (int i4 : genericGFPoly3.getCoefficients()) {
                arrayList.add(Integer.valueOf(i4));
            }
            arrayList.add(0);
            int[] iArr = new int[arrayList.size()];
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                iArr[i5] = ((Integer) arrayList.get(i5)).intValue();
            }
            GenericGFPoly genericGFPoly4 = new GenericGFPoly(this.field, iArr, false);
            if (coefficient != 0) {
                if (genericGFPoly4.getCoefficients().length > genericGFPoly2.getCoefficients().length) {
                    GenericGFPoly genericGFPolyMultiply = genericGFPoly4.multiply(coefficient);
                    genericGFPoly4 = genericGFPoly2.multiply(this.field.inverse(coefficient));
                    genericGFPoly2 = genericGFPolyMultiply;
                }
                genericGFPoly2 = genericGFPoly2.addOrSubtract(genericGFPoly4.multiply(coefficient));
            }
            genericGFPoly3 = genericGFPoly4;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i6 : genericGFPoly2.getCoefficients()) {
            arrayList2.add(Integer.valueOf(i6));
        }
        while (arrayList2.size() != 0 && ((Integer) arrayList2.get(0)).intValue() == 0) {
            arrayList2.remove(0);
        }
        int[] iArr2 = new int[arrayList2.size()];
        for (int i7 = 0; i7 < arrayList2.size(); i7++) {
            iArr2[i7] = ((Integer) arrayList2.get(i7)).intValue();
        }
        return new GenericGFPoly(this.field, iArr2, false);
    }

    private GenericGFPoly findErrataLocator(int[] iArr) {
        GenericGFPoly genericGFPoly = new GenericGFPoly(this.field, new int[]{1}, false);
        for (int i : iArr) {
            GenericGFPoly genericGFPoly2 = new GenericGFPoly(this.field, new int[]{1}, false);
            GenericGF genericGF = this.field;
            genericGFPoly = genericGFPoly.multiply(genericGFPoly2.addOrSubtract(new GenericGFPoly(genericGF, new int[]{genericGF.exp(i), 0}, false)));
        }
        return genericGFPoly;
    }

    private GenericGFPoly findErrorEvaluator(GenericGFPoly genericGFPoly, GenericGFPoly genericGFPoly2) {
        int[] coefficients = genericGFPoly.multiply(genericGFPoly2).getCoefficients();
        int length = genericGFPoly2.getCoefficients().length - 1;
        int[] iArr = new int[length];
        System.arraycopy(coefficients, (coefficients.length - genericGFPoly2.getCoefficients().length) + 1, iArr, 0, length);
        if (length == 0) {
            return null;
        }
        return new GenericGFPoly(this.field, iArr, false);
    }

    private int[] findErrorLocations(GenericGFPoly genericGFPoly) {
        int iDegree = genericGFPoly.Degree();
        int i = 0;
        if (iDegree == 1) {
            return new int[]{genericGFPoly.getCoefficient(1)};
        }
        int[] iArr = new int[iDegree];
        for (int i2 = 1; i2 < this.field.getSize() && i < iDegree; i2++) {
            if (genericGFPoly.evaluateAt(i2) == 0) {
                iArr[i] = this.field.inverse(i2);
                i++;
            }
        }
        if (i != iDegree) {
            return null;
        }
        return iArr;
    }

    private int[] findErrorMagnitudes(GenericGFPoly genericGFPoly, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i = 0; i < length; i++) {
            int iInverse = this.field.inverse(iArr[i]);
            int iMultiply = 1;
            for (int i2 = 0; i2 < length; i2++) {
                if (i != i2) {
                    GenericGF genericGF = this.field;
                    iMultiply = genericGF.multiply(iMultiply, GenericGF.addOrSubtract(1, genericGF.multiply(iArr[i2], iInverse)));
                }
            }
            if (iMultiply == 0) {
                return null;
            }
            iArr2[i] = this.field.multiply(genericGFPoly.evaluateAt(iInverse), this.field.inverse(iMultiply));
            if (this.field.getGeneratorBase() != 0) {
                iArr2[i] = this.field.multiply(iArr2[i], iInverse);
            }
        }
        return iArr2;
    }
}
