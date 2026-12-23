package com.mohen.edu.main.newbc;

import com.itextpdf.text.pdf.codec.TIFFConstants;

/* JADX INFO: loaded from: classes.dex */
public class GenericGF {
    public static GenericGF AZTEC_DATA_8;
    public static GenericGF DATA_MATRIX_FIELD_256;
    public static GenericGF MAXICODE_FIELD_64;
    private int alpha;
    private int[] expTable;
    private int generatorBase;
    private int[] logTable;
    private int primitive;
    private int size;
    public static GenericGF AZTEC_DATA_12 = new GenericGF(4201, 4096, 1, 2);
    public static GenericGF AZTEC_DATA_10 = new GenericGF(1033, 1024, 1, 2);
    public static GenericGF AZTEC_DATA_6 = new GenericGF(67, 64, 1, 2);
    public static GenericGF AZTEC_PARAM = new GenericGF(19, 16, 1, 2);
    public static GenericGF QR_CODE_FIELD_256 = new GenericGF(TIFFConstants.TIFFTAG_PAGENAME, 256, 0, 2);

    protected static int addOrSubtract(int i, int i2) {
        return i ^ i2;
    }

    static int multiplyNoLUT(int i, int i2, int i3, int i4) {
        int i5 = 0;
        while (i2 > 0) {
            if ((i2 & 1) != 0) {
                i5 ^= i;
            }
            i2 >>= 1;
            i <<= 1;
            if (i >= i4) {
                i = (i ^ i3) & (i4 - 1);
            }
        }
        return i5;
    }

    static {
        GenericGF genericGF = new GenericGF(301, 256, 1, 2);
        DATA_MATRIX_FIELD_256 = genericGF;
        AZTEC_DATA_8 = genericGF;
        MAXICODE_FIELD_64 = AZTEC_DATA_6;
    }

    public GenericGF(int i, int i2, int i3) {
        this(i, i2, i3, 2);
    }

    public GenericGF(int i, int i2, int i3, int i4) {
        this.primitive = i;
        this.size = i2;
        this.generatorBase = i3;
        this.alpha = i4;
        this.expTable = new int[i2];
        this.logTable = new int[i2];
        if (i4 == 2) {
            int i5 = 1;
            for (int i6 = 0; i6 < i2; i6++) {
                this.expTable[i6] = i5;
                i5 <<= 1;
                if (i5 >= i2) {
                    i5 = (i5 ^ i) & (i2 - 1);
                }
            }
        } else {
            int iMultiplyNoLUT = 1;
            for (int i7 = 0; i7 < i2; i7++) {
                this.expTable[i7] = iMultiplyNoLUT;
                iMultiplyNoLUT = multiplyNoLUT(iMultiplyNoLUT, i4, i, i2);
            }
        }
        for (int i8 = 0; i8 < i2 - 1; i8++) {
            this.logTable[this.expTable[i8]] = i8;
        }
    }

    protected int exp(int i) {
        return this.expTable[i];
    }

    protected int log(int i) {
        if (i == 0) {
            throw new ArithmeticException("log(0) is undefined");
        }
        return this.logTable[i];
    }

    protected int inverse(int i) {
        if (i == 0) {
            throw new ArithmeticException("inverse(0) is undefined");
        }
        return this.expTable[(this.size - this.logTable[i]) - 1];
    }

    protected int multiply(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.expTable;
        int[] iArr2 = this.logTable;
        return iArr[(iArr2[i] + iArr2[i2]) % (this.size - 1)];
    }

    public int getSize() {
        return this.size;
    }

    public int getPrimitive() {
        return this.primitive;
    }

    public int getGeneratorBase() {
        return this.generatorBase;
    }

    public int getAlpha() {
        return this.alpha;
    }

    public String toString() {
        return "GF(0x" + this.primitive + ',' + this.size + ',' + this.alpha + ')';
    }
}
