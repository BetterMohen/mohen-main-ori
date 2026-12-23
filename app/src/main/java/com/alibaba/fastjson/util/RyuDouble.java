package com.alibaba.fastjson.util;

import com.itextpdf.text.pdf.Barcode128;
import java.lang.reflect.Array;
import java.math.BigInteger;
import okhttp3.internal.connection.RealConnection;
import org.mozilla.thirdparty.com.google.android.exoplayer2.C2419C;

/* JADX INFO: loaded from: classes.dex */
public final class RyuDouble {
    private static final int DOUBLE_EXPONENT_BIAS = 1023;
    private static final int DOUBLE_EXPONENT_BITS = 11;
    private static final int DOUBLE_EXPONENT_MASK = 2047;
    private static final int DOUBLE_MANTISSA_BITS = 52;
    private static final long DOUBLE_MANTISSA_MASK = 4503599627370495L;
    private static final long LOG10_2_DENOMINATOR = 10000000;
    private static final long LOG10_5_DENOMINATOR = 10000000;
    private static final long LOG2_5_DENOMINATOR = 10000000;
    private static final int NEG_TABLE_SIZE = 291;
    private static final int POS_TABLE_SIZE = 326;
    private static final int POW5_BITCOUNT = 121;
    private static final int POW5_INV_BITCOUNT = 122;
    private static final int POW5_INV_QUARTER_BITCOUNT = 31;
    private static final int POW5_QUARTER_BITCOUNT = 31;
    private static final long LOG10_2_NUMERATOR = (long) (Math.log10(2.0d) * 1.0E7d);
    private static final long LOG10_5_NUMERATOR = (long) (Math.log10(5.0d) * 1.0E7d);
    private static final long LOG2_5_NUMERATOR = (long) ((Math.log(5.0d) / Math.log(2.0d)) * 1.0E7d);
    private static final int[][] POW5_SPLIT = (int[][]) Array.newInstance((Class<?>) int.class, 326, 4);
    private static final int[][] POW5_INV_SPLIT = (int[][]) Array.newInstance((Class<?>) int.class, 291, 4);

    private static int decimalLength(long j) {
        if (j >= 1000000000000000000L) {
            return 19;
        }
        if (j >= 100000000000000000L) {
            return 18;
        }
        if (j >= 10000000000000000L) {
            return 17;
        }
        if (j >= 1000000000000000L) {
            return 16;
        }
        if (j >= 100000000000000L) {
            return 15;
        }
        if (j >= 10000000000000L) {
            return 14;
        }
        if (j >= 1000000000000L) {
            return 13;
        }
        if (j >= 100000000000L) {
            return 12;
        }
        if (j >= RealConnection.IDLE_CONNECTION_HEALTHY_NS) {
            return 11;
        }
        if (j >= C2419C.NANOS_PER_SECOND) {
            return 10;
        }
        if (j >= 100000000) {
            return 9;
        }
        if (j >= 10000000) {
            return 8;
        }
        if (j >= 1000000) {
            return 7;
        }
        if (j >= 100000) {
            return 6;
        }
        if (j >= 10000) {
            return 5;
        }
        if (j >= 1000) {
            return 4;
        }
        if (j >= 100) {
            return 3;
        }
        return j >= 10 ? 2 : 1;
    }

    static {
        BigInteger bigIntegerSubtract = BigInteger.valueOf(1L).shiftLeft(31).subtract(BigInteger.ONE);
        BigInteger bigIntegerSubtract2 = BigInteger.valueOf(1L).shiftLeft(31).subtract(BigInteger.ONE);
        for (int i = 0; i < 326; i++) {
            BigInteger bigIntegerPow = BigInteger.valueOf(5L).pow(i);
            int iBitLength = bigIntegerPow.bitLength();
            int iPow5bits = pow5bits(i);
            if (iPow5bits != iBitLength) {
                throw new IllegalStateException(iBitLength + " != " + iPow5bits);
            }
            if (i < POW5_SPLIT.length) {
                for (int i2 = 0; i2 < 4; i2++) {
                    POW5_SPLIT[i][i2] = bigIntegerPow.shiftRight((iBitLength - 121) + ((3 - i2) * 31)).and(bigIntegerSubtract).intValueExact();
                }
            }
            if (i < POW5_INV_SPLIT.length) {
                BigInteger bigIntegerAdd = BigInteger.ONE.shiftLeft((iBitLength - 1) + 122).divide(bigIntegerPow).add(BigInteger.ONE);
                for (int i3 = 0; i3 < 4; i3++) {
                    if (i3 == 0) {
                        POW5_INV_SPLIT[i][i3] = bigIntegerAdd.shiftRight((3 - i3) * 31).intValueExact();
                    } else {
                        POW5_INV_SPLIT[i][i3] = bigIntegerAdd.shiftRight((3 - i3) * 31).and(bigIntegerSubtract2).intValueExact();
                    }
                }
            }
        }
    }

    public static String doubleToString(double d) {
        char[] cArr = new char[24];
        return new String(cArr, 0, doubleToString(d, cArr, 0));
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0204 A[PHI: r5 r6
      0x0204: PHI (r5v7 int) = (r5v5 int), (r5v30 int) binds: [B:110:0x0201, B:97:0x01dd] A[DONT_GENERATE, DONT_INLINE]
      0x0204: PHI (r6v8 long) = (r6v6 long), (r6v23 long) binds: [B:110:0x0201, B:97:0x01dd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:113:0x0206 A[PHI: r5 r6
      0x0206: PHI (r5v27 int) = (r5v5 int), (r5v5 int), (r5v30 int), (r5v30 int), (r5v30 int) binds: [B:108:0x01fe, B:110:0x0201, B:97:0x01dd, B:94:0x01d8, B:95:0x01da] A[DONT_GENERATE, DONT_INLINE]
      0x0206: PHI (r6v21 long) = (r6v6 long), (r6v6 long), (r6v23 long), (r6v23 long), (r6v23 long) binds: [B:108:0x01fe, B:110:0x0201, B:97:0x01dd, B:94:0x01d8, B:95:0x01da] A[DONT_GENERATE, DONT_INLINE]] */
    public static int doubleToString(double d, char[] cArr, int i) {
        int i2;
        long jMulPow5divPow2;
        long jMulPow5divPow3;
        int iMax;
        long jMulPow5InvDivPow2;
        boolean zMultipleOfPowerOf5;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (!Double.isNaN(d)) {
            if (d == Double.POSITIVE_INFINITY) {
                int i9 = i + 1;
                cArr[i] = 'I';
                int i10 = i9 + 1;
                cArr[i9] = 'n';
                int i11 = i10 + 1;
                cArr[i10] = Barcode128.FNC1_INDEX;
                int i12 = i11 + 1;
                cArr[i11] = Barcode128.START_C;
                int i13 = i12 + 1;
                cArr[i12] = 'n';
                int i14 = i13 + 1;
                cArr[i13] = Barcode128.START_C;
                int i15 = i14 + 1;
                cArr[i14] = 't';
                i8 = i15 + 1;
                cArr[i15] = 'y';
            } else if (d == Double.NEGATIVE_INFINITY) {
                int i16 = i + 1;
                cArr[i] = '-';
                int i17 = i16 + 1;
                cArr[i16] = 'I';
                int i18 = i17 + 1;
                cArr[i17] = 'n';
                int i19 = i18 + 1;
                cArr[i18] = Barcode128.FNC1_INDEX;
                int i20 = i19 + 1;
                cArr[i19] = Barcode128.START_C;
                int i21 = i20 + 1;
                cArr[i20] = 'n';
                int i22 = i21 + 1;
                cArr[i21] = Barcode128.START_C;
                int i23 = i22 + 1;
                cArr[i22] = 't';
                i7 = i23 + 1;
                cArr[i23] = 'y';
            } else {
                long jDoubleToLongBits = Double.doubleToLongBits(d);
                if (jDoubleToLongBits == 0) {
                    int i24 = i + 1;
                    cArr[i] = '0';
                    int i25 = i24 + 1;
                    cArr[i24] = '.';
                    i7 = i25 + 1;
                    cArr[i25] = '0';
                } else if (jDoubleToLongBits == Long.MIN_VALUE) {
                    int i26 = i + 1;
                    cArr[i] = '-';
                    int i27 = i26 + 1;
                    cArr[i26] = '0';
                    int i28 = i27 + 1;
                    cArr[i27] = '.';
                    i8 = i28 + 1;
                    cArr[i28] = '0';
                } else {
                    int i29 = (int) ((jDoubleToLongBits >>> 52) & 2047);
                    long j = jDoubleToLongBits & DOUBLE_MANTISSA_MASK;
                    if (i29 == 0) {
                        i2 = -1074;
                    } else {
                        i2 = (i29 - 1023) - 52;
                        j |= 4503599627370496L;
                    }
                    int i30 = 0;
                    boolean z = jDoubleToLongBits < 0;
                    boolean z2 = (j & 1) == 0;
                    long j2 = j * 4;
                    boolean z3 = z;
                    long j3 = j2 + 2;
                    long j4 = j2 - ((long) ((j != 4503599627370496L || i29 <= 1) ? 2 : 1));
                    int i31 = i2 - 2;
                    if (i31 >= 0) {
                        iMax = Math.max(0, ((int) ((((long) i31) * LOG10_2_NUMERATOR) / 10000000)) - 1);
                        int iPow5bits = (-i31) + iMax + ((pow5bits(iMax) + 122) - 1);
                        jMulPow5divPow2 = mulPow5InvDivPow2(j2, iMax, iPow5bits);
                        jMulPow5InvDivPow2 = mulPow5InvDivPow2(j3, iMax, iPow5bits);
                        jMulPow5divPow3 = mulPow5InvDivPow2(j4, iMax, iPow5bits);
                        if (iMax > 21) {
                            zMultipleOfPowerOf5 = false;
                        } else if (j4 % 5 == 0) {
                            zMultipleOfPowerOf5 = multipleOfPowerOf5(j4, iMax);
                        } else {
                            if (multipleOfPowerOf5(j3, iMax) && !z2) {
                                jMulPow5InvDivPow2--;
                            }
                            zMultipleOfPowerOf5 = false;
                        }
                    } else {
                        int i32 = -i31;
                        int iMax2 = Math.max(0, ((int) ((((long) i32) * LOG10_5_NUMERATOR) / 10000000)) - 1);
                        int i33 = i32 - iMax2;
                        int iPow5bits2 = iMax2 - (pow5bits(i33) - 121);
                        jMulPow5divPow2 = mulPow5divPow2(j2, i33, iPow5bits2);
                        long jMulPow5divPow4 = mulPow5divPow2(j3, i33, iPow5bits2);
                        jMulPow5divPow3 = mulPow5divPow2(j4, i33, iPow5bits2);
                        iMax = iMax2 + i31;
                        if (iMax2 <= 1) {
                            zMultipleOfPowerOf5 = ((~j4) & 1) >= ((long) iMax2);
                            jMulPow5InvDivPow2 = !z2 ? jMulPow5divPow4 - 1 : jMulPow5divPow4;
                        } else {
                            jMulPow5InvDivPow2 = jMulPow5divPow4;
                            zMultipleOfPowerOf5 = false;
                        }
                    }
                    int iDecimalLength = decimalLength(jMulPow5InvDivPow2);
                    int i34 = (iMax + iDecimalLength) - 1;
                    boolean z4 = i34 < -3 || i34 >= 7;
                    if (zMultipleOfPowerOf5 && z2) {
                        i3 = 0;
                        int i35 = 0;
                        while (true) {
                            long j5 = jMulPow5InvDivPow2 / 10;
                            long j6 = jMulPow5divPow3 / 10;
                            if (j5 <= j6 || (jMulPow5InvDivPow2 < 100 && z4)) {
                                break;
                            }
                            zMultipleOfPowerOf5 &= jMulPow5divPow3 % 10 == 0;
                            i35 = (int) (jMulPow5divPow2 % 10);
                            jMulPow5divPow2 /= 10;
                            i3++;
                            jMulPow5InvDivPow2 = j5;
                            jMulPow5divPow3 = j6;
                        }
                        if (zMultipleOfPowerOf5 && z2) {
                            for (long j7 = 0; jMulPow5divPow3 % 10 == j7 && (jMulPow5InvDivPow2 >= 100 || !z4); j7 = 0) {
                                jMulPow5InvDivPow2 /= 10;
                                i35 = (int) (jMulPow5divPow2 % 10);
                                jMulPow5divPow2 /= 10;
                                jMulPow5divPow3 /= 10;
                                i3++;
                            }
                        }
                        if ((jMulPow5divPow2 != jMulPow5divPow3 || (zMultipleOfPowerOf5 && z2)) && i35 < 5) {
                            i4 = 0;
                        } else {
                            i4 = 1;
                        }
                    } else {
                        int i36 = 0;
                        i3 = 0;
                        while (true) {
                            long j8 = jMulPow5InvDivPow2 / 10;
                            long j9 = jMulPow5divPow3 / 10;
                            if (j8 <= j9 || (jMulPow5InvDivPow2 < 100 && z4)) {
                                break;
                            }
                            i36 = (int) (jMulPow5divPow2 % 10);
                            jMulPow5divPow2 /= 10;
                            i3++;
                            jMulPow5InvDivPow2 = j8;
                            jMulPow5divPow3 = j9;
                        }
                        if (jMulPow5divPow2 == jMulPow5divPow3 || i36 >= 5) {
                            i4 = 1;
                        } else {
                            i4 = 0;
                        }
                    }
                    long j10 = jMulPow5divPow2 + ((long) i4);
                    int i37 = iDecimalLength - i3;
                    if (z3) {
                        i5 = i + 1;
                        cArr[i] = '-';
                    } else {
                        i5 = i;
                    }
                    if (!z4) {
                        if (i34 < 0) {
                            int i38 = i5 + 1;
                            cArr[i5] = '0';
                            int i39 = i38 + 1;
                            cArr[i38] = '.';
                            int i40 = -1;
                            while (i40 > i34) {
                                cArr[i39] = '0';
                                i40--;
                                i39++;
                            }
                            i6 = i39;
                            while (i30 < i37) {
                                cArr[((i39 + i37) - i30) - 1] = (char) ((j10 % 10) + 48);
                                j10 /= 10;
                                i6++;
                                i30++;
                            }
                        } else {
                            int i41 = i34 + 1;
                            if (i41 >= i37) {
                                while (i30 < i37) {
                                    cArr[((i5 + i37) - i30) - 1] = (char) ((j10 % 10) + 48);
                                    j10 /= 10;
                                    i30++;
                                }
                                int i42 = i5 + i37;
                                while (i37 < i41) {
                                    cArr[i42] = '0';
                                    i37++;
                                    i42++;
                                }
                                int i43 = i42 + 1;
                                cArr[i42] = '.';
                                i6 = i43 + 1;
                                cArr[i43] = '0';
                            } else {
                                int i44 = i5 + 1;
                                while (i30 < i37) {
                                    if ((i37 - i30) - 1 == i34) {
                                        cArr[((i44 + i37) - i30) - 1] = '.';
                                        i44--;
                                    }
                                    cArr[((i44 + i37) - i30) - 1] = (char) ((j10 % 10) + 48);
                                    j10 /= 10;
                                    i30++;
                                }
                                i6 = i5 + i37 + 1;
                            }
                        }
                        return i6 - i;
                    }
                    while (i30 < i37 - 1) {
                        int i45 = (int) (j10 % 10);
                        j10 /= 10;
                        cArr[(i5 + i37) - i30] = (char) (i45 + 48);
                        i30++;
                    }
                    cArr[i5] = (char) ((j10 % 10) + 48);
                    cArr[i5 + 1] = '.';
                    int i46 = i5 + i37 + 1;
                    if (i37 == 1) {
                        cArr[i46] = '0';
                        i46++;
                    }
                    int i47 = i46 + 1;
                    cArr[i46] = 'E';
                    if (i34 < 0) {
                        cArr[i47] = '-';
                        i34 = -i34;
                        i47++;
                    }
                    if (i34 >= 100) {
                        int i48 = i47 + 1;
                        cArr[i47] = (char) ((i34 / 100) + 48);
                        i34 %= 100;
                        i47 = i48 + 1;
                        cArr[i48] = (char) ((i34 / 10) + 48);
                    } else if (i34 >= 10) {
                        cArr[i47] = (char) ((i34 / 10) + 48);
                        i47++;
                    }
                    i7 = i47 + 1;
                    cArr[i47] = (char) ((i34 % 10) + 48);
                }
            }
            return i8 - i;
        }
        int i49 = i + 1;
        cArr[i] = 'N';
        int i50 = i49 + 1;
        cArr[i49] = 'a';
        i7 = i50 + 1;
        cArr[i50] = 'N';
        return i7 - i;
    }

    private static int pow5bits(int i) {
        if (i == 0) {
            return 1;
        }
        return (int) ((((((long) i) * LOG2_5_NUMERATOR) + 10000000) - 1) / 10000000);
    }

    private static boolean multipleOfPowerOf5(long j, int i) {
        return pow5Factor(j) >= i;
    }

    private static int pow5Factor(long j) {
        if (j % 5 != 0) {
            return 0;
        }
        if (j % 25 != 0) {
            return 1;
        }
        if (j % 125 != 0) {
            return 2;
        }
        if (j % 625 != 0) {
            return 3;
        }
        int i = 4;
        long j2 = j / 625;
        while (j2 > 0) {
            if (j2 % 5 != 0) {
                return i;
            }
            j2 /= 5;
            i++;
        }
        throw new IllegalArgumentException("" + j2);
    }

    private static long mulPow5divPow2(long j, int i, int i2) {
        long j2 = j >>> 31;
        long j3 = j & 2147483647L;
        int[][] iArr = POW5_SPLIT;
        long j4 = ((long) iArr[i][0]) * j2;
        long j5 = ((long) iArr[i][0]) * j3;
        long j6 = ((long) iArr[i][1]) * j2;
        long j7 = ((long) iArr[i][1]) * j3;
        long j8 = ((long) iArr[i][2]) * j2;
        long j9 = ((long) iArr[i][2]) * j3;
        long j10 = j2 * ((long) iArr[i][3]);
        long j11 = j3 * ((long) iArr[i][3]);
        int i3 = (i2 - 93) - 21;
        if (i3 >= 0) {
            return (((((((((((j11 >>> 31) + j9) + j10) >>> 31) + j7) + j8) >>> 31) + j5) + j6) >>> 21) + (j4 << 10)) >>> i3;
        }
        throw new IllegalArgumentException("" + i3);
    }

    private static long mulPow5InvDivPow2(long j, int i, int i2) {
        long j2 = j >>> 31;
        long j3 = j & 2147483647L;
        int[][] iArr = POW5_INV_SPLIT;
        long j4 = ((long) iArr[i][0]) * j2;
        long j5 = ((long) iArr[i][0]) * j3;
        long j6 = ((long) iArr[i][1]) * j2;
        long j7 = ((long) iArr[i][1]) * j3;
        long j8 = ((long) iArr[i][2]) * j2;
        long j9 = ((long) iArr[i][2]) * j3;
        long j10 = j2 * ((long) iArr[i][3]);
        long j11 = j3 * ((long) iArr[i][3]);
        int i3 = (i2 - 93) - 21;
        if (i3 >= 0) {
            return (((((((((((j11 >>> 31) + j9) + j10) >>> 31) + j7) + j8) >>> 31) + j5) + j6) >>> 21) + (j4 << 10)) >>> i3;
        }
        throw new IllegalArgumentException("" + i3);
    }
}
