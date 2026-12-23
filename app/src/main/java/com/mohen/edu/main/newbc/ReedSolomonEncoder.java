package com.mohen.edu.main.newbc;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ReedSolomonEncoder {
    private List<GenericGFPoly> cachedGenerators;
    private GenericGF field;

    public ReedSolomonEncoder(GenericGF genericGF) {
        this.field = genericGF;
        ArrayList arrayList = new ArrayList();
        this.cachedGenerators = arrayList;
        arrayList.add(new GenericGFPoly(genericGF, new int[]{1}, true));
    }

    private GenericGFPoly buildGenerator(int i) {
        if (i >= this.cachedGenerators.size()) {
            List<GenericGFPoly> list = this.cachedGenerators;
            GenericGFPoly genericGFPolyMultiply = list.get(list.size() - 1);
            for (int size = this.cachedGenerators.size(); size <= i; size++) {
                GenericGF genericGF = this.field;
                genericGFPolyMultiply = genericGFPolyMultiply.multiply(new GenericGFPoly(genericGF, new int[]{1, genericGF.exp((size - 1) + genericGF.getGeneratorBase())}, true));
                this.cachedGenerators.add(genericGFPolyMultiply);
            }
        }
        return this.cachedGenerators.get(i);
    }

    public void Encode(int[] iArr, int i) {
        if (iArr.length >= this.field.getSize()) {
            throw new ArgumentException("Message is too long for this field", "toEncode");
        }
        if (i <= 0) {
            throw new ArgumentException("No error correction bytes provided", "ecBytes");
        }
        int length = iArr.length - i;
        if (length <= 0) {
            throw new ArgumentException("No data bytes provided", "ecBytes");
        }
        GenericGFPoly genericGFPolyBuildGenerator = buildGenerator(i);
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        int[] coefficients = new GenericGFPoly(this.field, iArr2, true).multiplyByMonomial(i, 1).divide(genericGFPolyBuildGenerator)[1].getCoefficients();
        int length2 = i - coefficients.length;
        for (int i2 = 0; i2 < length2; i2++) {
            iArr[length + i2] = 0;
        }
        System.arraycopy(coefficients, 0, iArr, length + length2, coefficients.length);
    }

    public void Encode(byte[] bArr, int i) {
        if (bArr.length >= this.field.getSize()) {
            throw new ArgumentException("Message is too long for this field", "toEncode");
        }
        if (i <= 0) {
            throw new ArgumentException("No error correction bytes provided", "ecBytes");
        }
        int length = bArr.length - i;
        if (length <= 0) {
            throw new ArgumentException("No data bytes provided", "ecBytes");
        }
        GenericGFPoly genericGFPolyBuildGenerator = buildGenerator(i);
        int[] iArr = new int[length];
        System.arraycopy(bArr, 0, iArr, 0, length);
        int[] coefficients = new GenericGFPoly(this.field, iArr, true).multiplyByMonomial(i, 1).divide(genericGFPolyBuildGenerator)[1].getCoefficients();
        int length2 = i - coefficients.length;
        for (int i2 = 0; i2 < length2; i2++) {
            bArr[length + i2] = 0;
        }
        for (int i3 = 0; i3 < coefficients.length; i3++) {
            bArr[length + length2 + i3] = (byte) coefficients[i3];
        }
    }
}
