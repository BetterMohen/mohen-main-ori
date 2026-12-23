package org.bouncycastle.math.p025ec.rfc8032;

import com.alibaba.fastjson.asm.Opcodes;
import java.security.SecureRandom;
import java.util.Objects;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import org.bouncycastle.crypto.Xof;
import org.bouncycastle.crypto.digests.SHAKEDigest;
import org.bouncycastle.math.p025ec.rfc7748.X448;
import org.bouncycastle.math.p025ec.rfc7748.X448Field;
import org.bouncycastle.math.raw.Nat;
import org.bouncycastle.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Ed448 {
    private static final int C_d = -39081;
    private static final int L4_0 = 43969588;
    private static final int L4_1 = 30366549;
    private static final int L4_2 = 163752818;
    private static final int L4_3 = 258169998;
    private static final int L4_4 = 96434764;
    private static final int L4_5 = 227822194;
    private static final int L4_6 = 149865618;
    private static final int L4_7 = 550336261;
    private static final int L_0 = 78101261;
    private static final int L_1 = 141809365;
    private static final int L_2 = 175155932;
    private static final int L_3 = 64542499;
    private static final int L_4 = 158326419;
    private static final int L_5 = 191173276;
    private static final int L_6 = 104575268;
    private static final int L_7 = 137584065;
    private static final long M26L = 67108863;
    private static final long M28L = 268435455;
    private static final long M32L = 4294967295L;
    private static final int POINT_BYTES = 57;
    private static final int PRECOMP_BLOCKS = 5;
    private static final int PRECOMP_MASK = 15;
    private static final int PRECOMP_POINTS = 16;
    private static final int PRECOMP_SPACING = 18;
    private static final int PRECOMP_TEETH = 5;
    public static final int PREHASH_SIZE = 64;
    public static final int PUBLIC_KEY_SIZE = 57;
    private static final int SCALAR_BYTES = 57;
    private static final int SCALAR_INTS = 14;
    public static final int SECRET_KEY_SIZE = 57;
    public static final int SIGNATURE_SIZE = 114;
    private static final int WNAF_WIDTH_BASE = 7;
    private static final byte[] DOM4_PREFIX = {83, 105, 103, 69, 100, 52, 52, 56};

    /* JADX INFO: renamed from: P */
    private static final int[] f1613P = {-1, -1, -1, -1, -1, -1, -1, -2, -1, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: L */
    private static final int[] f1612L = {-1420278541, 595116690, -1916432555, 560775794, -1361693040, -1001465015, 2093622249, -1, -1, -1, -1, -1, -1, LockFreeTaskQueueCore.MAX_CAPACITY_MASK};
    private static final int[] B_x = {118276190, 40534716, 9670182, 135141552, 85017403, 259173222, 68333082, 171784774, 174973732, 15824510, 73756743, 57518561, 94773951, 248652241, 107736333, 82941708};
    private static final int[] B_y = {36764180, 8885695, 130592152, 20104429, 163904957, 30304195, 121295871, 5901357, 125344798, 171541512, 175338348, 209069246, 3626697, 38307682, 24032956, 110359655};
    private static final Object precompLock = new Object();
    private static PointExt[] precompBaseTable = null;
    private static int[] precompBase = null;

    public static final class Algorithm {
        public static final int Ed448 = 0;
        public static final int Ed448ph = 1;
    }

    /* JADX INFO: renamed from: org.bouncycastle.math.ec.rfc8032.Ed448$F */
    private static class C2293F extends X448Field {
        private C2293F() {
        }
    }

    private static class PointExt {

        /* JADX INFO: renamed from: x */
        int[] f1614x;

        /* JADX INFO: renamed from: y */
        int[] f1615y;

        /* JADX INFO: renamed from: z */
        int[] f1616z;

        private PointExt() {
            this.f1614x = C2293F.create();
            this.f1615y = C2293F.create();
            this.f1616z = C2293F.create();
        }
    }

    private static class PointPrecomp {

        /* JADX INFO: renamed from: x */
        int[] f1617x;

        /* JADX INFO: renamed from: y */
        int[] f1618y;

        private PointPrecomp() {
            this.f1617x = C2293F.create();
            this.f1618y = C2293F.create();
        }
    }

    private static byte[] calculateS(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int[] iArr = new int[28];
        decodeScalar(bArr, 0, iArr);
        int[] iArr2 = new int[14];
        decodeScalar(bArr2, 0, iArr2);
        int[] iArr3 = new int[14];
        decodeScalar(bArr3, 0, iArr3);
        Nat.mulAddTo(14, iArr2, iArr3, iArr);
        byte[] bArr4 = new byte[114];
        for (int i = 0; i < 28; i++) {
            encode32(iArr[i], bArr4, i * 4);
        }
        return reduceScalar(bArr4);
    }

    private static boolean checkContextVar(byte[] bArr) {
        return bArr != null && bArr.length < 256;
    }

    private static int checkPoint(int[] iArr, int[] iArr2) {
        int[] iArrCreate = C2293F.create();
        int[] iArrCreate2 = C2293F.create();
        int[] iArrCreate3 = C2293F.create();
        C2293F.sqr(iArr, iArrCreate2);
        C2293F.sqr(iArr2, iArrCreate3);
        C2293F.mul(iArrCreate2, iArrCreate3, iArrCreate);
        C2293F.add(iArrCreate2, iArrCreate3, iArrCreate2);
        C2293F.mul(iArrCreate, 39081, iArrCreate);
        C2293F.subOne(iArrCreate);
        C2293F.add(iArrCreate, iArrCreate2, iArrCreate);
        C2293F.normalize(iArrCreate);
        return C2293F.isZero(iArrCreate);
    }

    private static int checkPoint(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreate = C2293F.create();
        int[] iArrCreate2 = C2293F.create();
        int[] iArrCreate3 = C2293F.create();
        int[] iArrCreate4 = C2293F.create();
        C2293F.sqr(iArr, iArrCreate2);
        C2293F.sqr(iArr2, iArrCreate3);
        C2293F.sqr(iArr3, iArrCreate4);
        C2293F.mul(iArrCreate2, iArrCreate3, iArrCreate);
        C2293F.add(iArrCreate2, iArrCreate3, iArrCreate2);
        C2293F.mul(iArrCreate2, iArrCreate4, iArrCreate2);
        C2293F.sqr(iArrCreate4, iArrCreate4);
        C2293F.mul(iArrCreate, 39081, iArrCreate);
        C2293F.sub(iArrCreate, iArrCreate4, iArrCreate);
        C2293F.add(iArrCreate, iArrCreate2, iArrCreate);
        C2293F.normalize(iArrCreate);
        return C2293F.isZero(iArrCreate);
    }

    private static boolean checkPointVar(byte[] bArr) {
        if ((bArr[56] & ByteCompanionObject.MAX_VALUE) != 0) {
            return false;
        }
        int[] iArr = new int[14];
        decode32(bArr, 0, iArr, 0, 14);
        return !Nat.gte(14, iArr, f1613P);
    }

    private static boolean checkScalarVar(byte[] bArr) {
        if (bArr[56] != 0) {
            return false;
        }
        int[] iArr = new int[14];
        decodeScalar(bArr, 0, iArr);
        return !Nat.gte(14, iArr, f1612L);
    }

    public static Xof createPrehash() {
        return createXof();
    }

    private static Xof createXof() {
        return new SHAKEDigest(256);
    }

    private static int decode16(byte[] bArr, int i) {
        return ((bArr[i + 1] & UByte.MAX_VALUE) << 8) | (bArr[i] & UByte.MAX_VALUE);
    }

    private static int decode24(byte[] bArr, int i) {
        int i2 = bArr[i] & UByte.MAX_VALUE;
        int i3 = i + 1;
        return ((bArr[i3 + 1] & UByte.MAX_VALUE) << 16) | i2 | ((bArr[i3] & UByte.MAX_VALUE) << 8);
    }

    private static int decode32(byte[] bArr, int i) {
        int i2 = bArr[i] & UByte.MAX_VALUE;
        int i3 = i + 1;
        int i4 = i2 | ((bArr[i3] & UByte.MAX_VALUE) << 8);
        int i5 = i3 + 1;
        return (bArr[i5 + 1] << 24) | i4 | ((bArr[i5] & UByte.MAX_VALUE) << 16);
    }

    private static void decode32(byte[] bArr, int i, int[] iArr, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            iArr[i2 + i4] = decode32(bArr, (i4 * 4) + i);
        }
    }

    private static boolean decodePointVar(byte[] bArr, int i, boolean z, PointExt pointExt) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i + 57);
        if (!checkPointVar(bArrCopyOfRange)) {
            return false;
        }
        int i2 = (bArrCopyOfRange[56] & ByteCompanionObject.MIN_VALUE) >>> 7;
        bArrCopyOfRange[56] = (byte) (bArrCopyOfRange[56] & ByteCompanionObject.MAX_VALUE);
        C2293F.decode(bArrCopyOfRange, 0, pointExt.f1615y);
        int[] iArrCreate = C2293F.create();
        int[] iArrCreate2 = C2293F.create();
        C2293F.sqr(pointExt.f1615y, iArrCreate);
        C2293F.mul(iArrCreate, 39081, iArrCreate2);
        C2293F.negate(iArrCreate, iArrCreate);
        C2293F.addOne(iArrCreate);
        C2293F.addOne(iArrCreate2);
        if (!C2293F.sqrtRatioVar(iArrCreate, iArrCreate2, pointExt.f1614x)) {
            return false;
        }
        C2293F.normalize(pointExt.f1614x);
        if (i2 == 1 && C2293F.isZeroVar(pointExt.f1614x)) {
            return false;
        }
        if (z ^ (i2 != (pointExt.f1614x[0] & 1))) {
            C2293F.negate(pointExt.f1614x, pointExt.f1614x);
        }
        pointExtendXY(pointExt);
        return true;
    }

    private static void decodeScalar(byte[] bArr, int i, int[] iArr) {
        decode32(bArr, i, iArr, 0, 14);
    }

    private static void dom4(Xof xof, byte b, byte[] bArr) {
        byte[] bArr2 = DOM4_PREFIX;
        int length = bArr2.length;
        int i = length + 2;
        int length2 = bArr.length + i;
        byte[] bArr3 = new byte[length2];
        System.arraycopy(bArr2, 0, bArr3, 0, length);
        bArr3[length] = b;
        bArr3[length + 1] = (byte) bArr.length;
        System.arraycopy(bArr, 0, bArr3, i, bArr.length);
        xof.update(bArr3, 0, length2);
    }

    private static void encode24(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) i;
        int i3 = i2 + 1;
        bArr[i3] = (byte) (i >>> 8);
        bArr[i3 + 1] = (byte) (i >>> 16);
    }

    private static void encode32(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) i;
        int i3 = i2 + 1;
        bArr[i3] = (byte) (i >>> 8);
        int i4 = i3 + 1;
        bArr[i4] = (byte) (i >>> 16);
        bArr[i4 + 1] = (byte) (i >>> 24);
    }

    private static void encode56(long j, byte[] bArr, int i) {
        encode32((int) j, bArr, i);
        encode24((int) (j >>> 32), bArr, i + 4);
    }

    private static int encodePoint(PointExt pointExt, byte[] bArr, int i) {
        int[] iArrCreate = C2293F.create();
        int[] iArrCreate2 = C2293F.create();
        C2293F.inv(pointExt.f1616z, iArrCreate2);
        C2293F.mul(pointExt.f1614x, iArrCreate2, iArrCreate);
        C2293F.mul(pointExt.f1615y, iArrCreate2, iArrCreate2);
        C2293F.normalize(iArrCreate);
        C2293F.normalize(iArrCreate2);
        int iCheckPoint = checkPoint(iArrCreate, iArrCreate2);
        C2293F.encode(iArrCreate2, bArr, i);
        bArr[(i + 57) - 1] = (byte) ((iArrCreate[0] & 1) << 7);
        return iCheckPoint;
    }

    public static void generatePrivateKey(SecureRandom secureRandom, byte[] bArr) {
        secureRandom.nextBytes(bArr);
    }

    public static void generatePublicKey(byte[] bArr, int i, byte[] bArr2, int i2) {
        Xof xofCreateXof = createXof();
        byte[] bArr3 = new byte[114];
        xofCreateXof.update(bArr, i, 57);
        xofCreateXof.doFinal(bArr3, 0, 114);
        byte[] bArr4 = new byte[57];
        pruneScalar(bArr3, 0, bArr4);
        scalarMultBaseEncoded(bArr4, bArr2, i2);
    }

    private static int getWindow4(int[] iArr, int i) {
        return (iArr[i >>> 3] >>> ((i & 7) << 2)) & 15;
    }

    private static byte[] getWnafVar(int[] iArr, int i) {
        int[] iArr2 = new int[28];
        int i2 = 0;
        int i3 = 14;
        int i4 = 28;
        int i5 = 0;
        while (true) {
            i3--;
            if (i3 < 0) {
                break;
            }
            int i6 = iArr[i3];
            int i7 = i4 - 1;
            iArr2[i7] = (i5 << 16) | (i6 >>> 16);
            i4 = i7 - 1;
            iArr2[i4] = i6;
            i5 = i6;
        }
        byte[] bArr = new byte[447];
        int i8 = 1 << i;
        int i9 = i8 - 1;
        int i10 = i8 >>> 1;
        int i11 = 0;
        int i12 = 0;
        while (i2 < 28) {
            int i13 = iArr2[i2];
            while (i11 < 16) {
                int i14 = i13 >>> i11;
                if ((i14 & 1) == i12) {
                    i11++;
                } else {
                    int i15 = (i14 & i9) + i12;
                    int i16 = i15 & i10;
                    int i17 = i15 - (i16 << 1);
                    i12 = i16 >>> (i - 1);
                    bArr[(i2 << 4) + i11] = (byte) i17;
                    i11 += i;
                }
            }
            i2++;
            i11 -= 16;
        }
        return bArr;
    }

    private static void implSign(Xof xof, byte[] bArr, byte[] bArr2, byte[] bArr3, int i, byte[] bArr4, byte b, byte[] bArr5, int i2, int i3, byte[] bArr6, int i4) {
        dom4(xof, b, bArr4);
        xof.update(bArr, 57, 57);
        xof.update(bArr5, i2, i3);
        xof.doFinal(bArr, 0, bArr.length);
        byte[] bArrReduceScalar = reduceScalar(bArr);
        byte[] bArr7 = new byte[57];
        scalarMultBaseEncoded(bArrReduceScalar, bArr7, 0);
        dom4(xof, b, bArr4);
        xof.update(bArr7, 0, 57);
        xof.update(bArr3, i, 57);
        xof.update(bArr5, i2, i3);
        xof.doFinal(bArr, 0, bArr.length);
        byte[] bArrCalculateS = calculateS(bArrReduceScalar, reduceScalar(bArr), bArr2);
        System.arraycopy(bArr7, 0, bArr6, i4, 57);
        System.arraycopy(bArrCalculateS, 0, bArr6, i4 + 57, 57);
    }

    private static void implSign(byte[] bArr, int i, byte[] bArr2, byte b, byte[] bArr3, int i2, int i3, byte[] bArr4, int i4) {
        if (!checkContextVar(bArr2)) {
            throw new IllegalArgumentException("ctx");
        }
        Xof xofCreateXof = createXof();
        byte[] bArr5 = new byte[114];
        xofCreateXof.update(bArr, i, 57);
        xofCreateXof.doFinal(bArr5, 0, 114);
        byte[] bArr6 = new byte[57];
        pruneScalar(bArr5, 0, bArr6);
        byte[] bArr7 = new byte[57];
        scalarMultBaseEncoded(bArr6, bArr7, 0);
        implSign(xofCreateXof, bArr5, bArr6, bArr7, 0, bArr2, b, bArr3, i2, i3, bArr4, i4);
    }

    private static void implSign(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, byte b, byte[] bArr4, int i3, int i4, byte[] bArr5, int i5) {
        if (!checkContextVar(bArr3)) {
            throw new IllegalArgumentException("ctx");
        }
        Xof xofCreateXof = createXof();
        byte[] bArr6 = new byte[114];
        xofCreateXof.update(bArr, i, 57);
        xofCreateXof.doFinal(bArr6, 0, 114);
        byte[] bArr7 = new byte[57];
        pruneScalar(bArr6, 0, bArr7);
        implSign(xofCreateXof, bArr6, bArr7, bArr2, i2, bArr3, b, bArr4, i3, i4, bArr5, i5);
    }

    private static boolean implVerify(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, byte b, byte[] bArr4, int i3, int i4) {
        if (!checkContextVar(bArr3)) {
            throw new IllegalArgumentException("ctx");
        }
        int i5 = i + 57;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i5);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, i5, i + 114);
        if (!checkPointVar(bArrCopyOfRange) || !checkScalarVar(bArrCopyOfRange2)) {
            return false;
        }
        PointExt pointExt = new PointExt();
        if (!decodePointVar(bArr2, i2, true, pointExt)) {
            return false;
        }
        Xof xofCreateXof = createXof();
        byte[] bArr5 = new byte[114];
        dom4(xofCreateXof, b, bArr3);
        xofCreateXof.update(bArrCopyOfRange, 0, 57);
        xofCreateXof.update(bArr2, i2, 57);
        xofCreateXof.update(bArr4, i3, i4);
        xofCreateXof.doFinal(bArr5, 0, 114);
        byte[] bArrReduceScalar = reduceScalar(bArr5);
        int[] iArr = new int[14];
        decodeScalar(bArrCopyOfRange2, 0, iArr);
        int[] iArr2 = new int[14];
        decodeScalar(bArrReduceScalar, 0, iArr2);
        PointExt pointExt2 = new PointExt();
        scalarMultStrausVar(iArr, iArr2, pointExt, pointExt2);
        byte[] bArr6 = new byte[57];
        return encodePoint(pointExt2, bArr6, 0) != 0 && Arrays.areEqual(bArr6, bArrCopyOfRange);
    }

    private static void pointAdd(PointExt pointExt, PointExt pointExt2) {
        int[] iArrCreate = C2293F.create();
        int[] iArrCreate2 = C2293F.create();
        int[] iArrCreate3 = C2293F.create();
        int[] iArrCreate4 = C2293F.create();
        int[] iArrCreate5 = C2293F.create();
        int[] iArrCreate6 = C2293F.create();
        int[] iArrCreate7 = C2293F.create();
        int[] iArrCreate8 = C2293F.create();
        C2293F.mul(pointExt.f1616z, pointExt2.f1616z, iArrCreate);
        C2293F.sqr(iArrCreate, iArrCreate2);
        C2293F.mul(pointExt.f1614x, pointExt2.f1614x, iArrCreate3);
        C2293F.mul(pointExt.f1615y, pointExt2.f1615y, iArrCreate4);
        C2293F.mul(iArrCreate3, iArrCreate4, iArrCreate5);
        C2293F.mul(iArrCreate5, 39081, iArrCreate5);
        C2293F.add(iArrCreate2, iArrCreate5, iArrCreate6);
        C2293F.sub(iArrCreate2, iArrCreate5, iArrCreate7);
        C2293F.add(pointExt.f1614x, pointExt.f1615y, iArrCreate2);
        C2293F.add(pointExt2.f1614x, pointExt2.f1615y, iArrCreate5);
        C2293F.mul(iArrCreate2, iArrCreate5, iArrCreate8);
        C2293F.add(iArrCreate4, iArrCreate3, iArrCreate2);
        C2293F.sub(iArrCreate4, iArrCreate3, iArrCreate5);
        C2293F.carry(iArrCreate2);
        C2293F.sub(iArrCreate8, iArrCreate2, iArrCreate8);
        C2293F.mul(iArrCreate8, iArrCreate, iArrCreate8);
        C2293F.mul(iArrCreate5, iArrCreate, iArrCreate5);
        C2293F.mul(iArrCreate6, iArrCreate8, pointExt2.f1614x);
        C2293F.mul(iArrCreate5, iArrCreate7, pointExt2.f1615y);
        C2293F.mul(iArrCreate6, iArrCreate7, pointExt2.f1616z);
    }

    private static void pointAddPrecomp(PointPrecomp pointPrecomp, PointExt pointExt) {
        int[] iArrCreate = C2293F.create();
        int[] iArrCreate2 = C2293F.create();
        int[] iArrCreate3 = C2293F.create();
        int[] iArrCreate4 = C2293F.create();
        int[] iArrCreate5 = C2293F.create();
        int[] iArrCreate6 = C2293F.create();
        int[] iArrCreate7 = C2293F.create();
        C2293F.sqr(pointExt.f1616z, iArrCreate);
        C2293F.mul(pointPrecomp.f1617x, pointExt.f1614x, iArrCreate2);
        C2293F.mul(pointPrecomp.f1618y, pointExt.f1615y, iArrCreate3);
        C2293F.mul(iArrCreate2, iArrCreate3, iArrCreate4);
        C2293F.mul(iArrCreate4, 39081, iArrCreate4);
        C2293F.add(iArrCreate, iArrCreate4, iArrCreate5);
        C2293F.sub(iArrCreate, iArrCreate4, iArrCreate6);
        C2293F.add(pointPrecomp.f1617x, pointPrecomp.f1618y, iArrCreate);
        C2293F.add(pointExt.f1614x, pointExt.f1615y, iArrCreate4);
        C2293F.mul(iArrCreate, iArrCreate4, iArrCreate7);
        C2293F.add(iArrCreate3, iArrCreate2, iArrCreate);
        C2293F.sub(iArrCreate3, iArrCreate2, iArrCreate4);
        C2293F.carry(iArrCreate);
        C2293F.sub(iArrCreate7, iArrCreate, iArrCreate7);
        C2293F.mul(iArrCreate7, pointExt.f1616z, iArrCreate7);
        C2293F.mul(iArrCreate4, pointExt.f1616z, iArrCreate4);
        C2293F.mul(iArrCreate5, iArrCreate7, pointExt.f1614x);
        C2293F.mul(iArrCreate4, iArrCreate6, pointExt.f1615y);
        C2293F.mul(iArrCreate5, iArrCreate6, pointExt.f1616z);
    }

    private static void pointAddVar(boolean z, PointExt pointExt, PointExt pointExt2) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] iArrCreate = C2293F.create();
        int[] iArrCreate2 = C2293F.create();
        int[] iArrCreate3 = C2293F.create();
        int[] iArrCreate4 = C2293F.create();
        int[] iArrCreate5 = C2293F.create();
        int[] iArrCreate6 = C2293F.create();
        int[] iArrCreate7 = C2293F.create();
        int[] iArrCreate8 = C2293F.create();
        if (z) {
            C2293F.sub(pointExt.f1615y, pointExt.f1614x, iArrCreate8);
            iArr2 = iArrCreate2;
            iArr = iArrCreate5;
            iArr4 = iArrCreate6;
            iArr3 = iArrCreate7;
        } else {
            C2293F.add(pointExt.f1615y, pointExt.f1614x, iArrCreate8);
            iArr = iArrCreate2;
            iArr2 = iArrCreate5;
            iArr3 = iArrCreate6;
            iArr4 = iArrCreate7;
        }
        C2293F.mul(pointExt.f1616z, pointExt2.f1616z, iArrCreate);
        C2293F.sqr(iArrCreate, iArrCreate2);
        C2293F.mul(pointExt.f1614x, pointExt2.f1614x, iArrCreate3);
        C2293F.mul(pointExt.f1615y, pointExt2.f1615y, iArrCreate4);
        C2293F.mul(iArrCreate3, iArrCreate4, iArrCreate5);
        C2293F.mul(iArrCreate5, 39081, iArrCreate5);
        C2293F.add(iArrCreate2, iArrCreate5, iArr3);
        C2293F.sub(iArrCreate2, iArrCreate5, iArr4);
        C2293F.add(pointExt2.f1614x, pointExt2.f1615y, iArrCreate5);
        C2293F.mul(iArrCreate8, iArrCreate5, iArrCreate8);
        C2293F.add(iArrCreate4, iArrCreate3, iArr);
        C2293F.sub(iArrCreate4, iArrCreate3, iArr2);
        C2293F.carry(iArr);
        C2293F.sub(iArrCreate8, iArrCreate2, iArrCreate8);
        C2293F.mul(iArrCreate8, iArrCreate, iArrCreate8);
        C2293F.mul(iArrCreate5, iArrCreate, iArrCreate5);
        C2293F.mul(iArrCreate6, iArrCreate8, pointExt2.f1614x);
        C2293F.mul(iArrCreate5, iArrCreate7, pointExt2.f1615y);
        C2293F.mul(iArrCreate6, iArrCreate7, pointExt2.f1616z);
    }

    private static PointExt pointCopy(PointExt pointExt) {
        PointExt pointExt2 = new PointExt();
        pointCopy(pointExt, pointExt2);
        return pointExt2;
    }

    private static void pointCopy(PointExt pointExt, PointExt pointExt2) {
        C2293F.copy(pointExt.f1614x, 0, pointExt2.f1614x, 0);
        C2293F.copy(pointExt.f1615y, 0, pointExt2.f1615y, 0);
        C2293F.copy(pointExt.f1616z, 0, pointExt2.f1616z, 0);
    }

    private static void pointDouble(PointExt pointExt) {
        int[] iArrCreate = C2293F.create();
        int[] iArrCreate2 = C2293F.create();
        int[] iArrCreate3 = C2293F.create();
        int[] iArrCreate4 = C2293F.create();
        int[] iArrCreate5 = C2293F.create();
        int[] iArrCreate6 = C2293F.create();
        C2293F.add(pointExt.f1614x, pointExt.f1615y, iArrCreate);
        C2293F.sqr(iArrCreate, iArrCreate);
        C2293F.sqr(pointExt.f1614x, iArrCreate2);
        C2293F.sqr(pointExt.f1615y, iArrCreate3);
        C2293F.add(iArrCreate2, iArrCreate3, iArrCreate4);
        C2293F.carry(iArrCreate4);
        C2293F.sqr(pointExt.f1616z, iArrCreate5);
        C2293F.add(iArrCreate5, iArrCreate5, iArrCreate5);
        C2293F.carry(iArrCreate5);
        C2293F.sub(iArrCreate4, iArrCreate5, iArrCreate6);
        C2293F.sub(iArrCreate, iArrCreate4, iArrCreate);
        C2293F.sub(iArrCreate2, iArrCreate3, iArrCreate2);
        C2293F.mul(iArrCreate, iArrCreate6, pointExt.f1614x);
        C2293F.mul(iArrCreate4, iArrCreate2, pointExt.f1615y);
        C2293F.mul(iArrCreate4, iArrCreate6, pointExt.f1616z);
    }

    private static void pointExtendXY(PointExt pointExt) {
        C2293F.one(pointExt.f1616z);
    }

    private static void pointLookup(int i, int i2, PointPrecomp pointPrecomp) {
        int i3 = i * 16 * 2 * 16;
        for (int i4 = 0; i4 < 16; i4++) {
            int i5 = ((i4 ^ i2) - 1) >> 31;
            C2293F.cmov(i5, precompBase, i3, pointPrecomp.f1617x, 0);
            int i6 = i3 + 16;
            C2293F.cmov(i5, precompBase, i6, pointPrecomp.f1618y, 0);
            i3 = i6 + 16;
        }
    }

    private static void pointLookup(int[] iArr, int i, int[] iArr2, PointExt pointExt) {
        int window4 = getWindow4(iArr, i);
        int i2 = (window4 >>> 3) ^ 1;
        int i3 = (window4 ^ (-i2)) & 7;
        int i4 = 0;
        for (int i5 = 0; i5 < 8; i5++) {
            int i6 = ((i5 ^ i3) - 1) >> 31;
            C2293F.cmov(i6, iArr2, i4, pointExt.f1614x, 0);
            int i7 = i4 + 16;
            C2293F.cmov(i6, iArr2, i7, pointExt.f1615y, 0);
            int i8 = i7 + 16;
            C2293F.cmov(i6, iArr2, i8, pointExt.f1616z, 0);
            i4 = i8 + 16;
        }
        C2293F.cnegate(i2, pointExt.f1614x);
    }

    private static int[] pointPrecompute(PointExt pointExt, int i) {
        PointExt pointExtPointCopy = pointCopy(pointExt);
        PointExt pointExtPointCopy2 = pointCopy(pointExtPointCopy);
        pointDouble(pointExtPointCopy2);
        int[] iArrCreateTable = C2293F.createTable(i * 3);
        int i2 = 0;
        int i3 = 0;
        while (true) {
            C2293F.copy(pointExtPointCopy.f1614x, 0, iArrCreateTable, i2);
            int i4 = i2 + 16;
            C2293F.copy(pointExtPointCopy.f1615y, 0, iArrCreateTable, i4);
            int i5 = i4 + 16;
            C2293F.copy(pointExtPointCopy.f1616z, 0, iArrCreateTable, i5);
            i2 = i5 + 16;
            i3++;
            if (i3 == i) {
                return iArrCreateTable;
            }
            pointAdd(pointExtPointCopy2, pointExtPointCopy);
        }
    }

    private static PointExt[] pointPrecomputeVar(PointExt pointExt, int i) {
        PointExt pointExtPointCopy = pointCopy(pointExt);
        pointDouble(pointExtPointCopy);
        PointExt[] pointExtArr = new PointExt[i];
        pointExtArr[0] = pointCopy(pointExt);
        for (int i2 = 1; i2 < i; i2++) {
            pointExtArr[i2] = pointCopy(pointExtArr[i2 - 1]);
            pointAddVar(false, pointExtPointCopy, pointExtArr[i2]);
        }
        return pointExtArr;
    }

    private static void pointSetNeutral(PointExt pointExt) {
        C2293F.zero(pointExt.f1614x);
        C2293F.one(pointExt.f1615y);
        C2293F.one(pointExt.f1616z);
    }

    public static void precompute() {
        synchronized (precompLock) {
            if (precompBase != null) {
                return;
            }
            PointExt pointExt = new PointExt();
            C2293F.copy(B_x, 0, pointExt.f1614x, 0);
            C2293F.copy(B_y, 0, pointExt.f1615y, 0);
            pointExtendXY(pointExt);
            precompBaseTable = pointPrecomputeVar(pointExt, 32);
            precompBase = C2293F.createTable(Opcodes.IF_ICMPNE);
            int i = 0;
            for (int i2 = 0; i2 < 5; i2++) {
                PointExt[] pointExtArr = new PointExt[5];
                PointExt pointExt2 = new PointExt();
                pointSetNeutral(pointExt2);
                int i3 = 0;
                while (true) {
                    if (i3 >= 5) {
                        break;
                    }
                    pointAddVar(true, pointExt, pointExt2);
                    pointDouble(pointExt);
                    pointExtArr[i3] = pointCopy(pointExt);
                    if (i2 + i3 != 8) {
                        for (int i4 = 1; i4 < 18; i4++) {
                            pointDouble(pointExt);
                        }
                    }
                    i3++;
                }
                PointExt[] pointExtArr2 = new PointExt[16];
                pointExtArr2[0] = pointExt2;
                int i5 = 1;
                for (int i6 = 0; i6 < 4; i6++) {
                    int i7 = 1 << i6;
                    int i8 = 0;
                    while (i8 < i7) {
                        pointExtArr2[i5] = pointCopy(pointExtArr2[i5 - i7]);
                        pointAddVar(false, pointExtArr[i6], pointExtArr2[i5]);
                        i8++;
                        i5++;
                    }
                }
                int[] iArrCreateTable = C2293F.createTable(16);
                int[] iArrCreate = C2293F.create();
                C2293F.copy(pointExtArr2[0].f1616z, 0, iArrCreate, 0);
                C2293F.copy(iArrCreate, 0, iArrCreateTable, 0);
                int i9 = 0;
                while (true) {
                    i9++;
                    if (i9 >= 16) {
                        break;
                    }
                    C2293F.mul(iArrCreate, pointExtArr2[i9].f1616z, iArrCreate);
                    C2293F.copy(iArrCreate, 0, iArrCreateTable, i9 * 16);
                }
                C2293F.invVar(iArrCreate, iArrCreate);
                int i10 = i9 - 1;
                int[] iArrCreate2 = C2293F.create();
                while (i10 > 0) {
                    int i11 = i10 - 1;
                    C2293F.copy(iArrCreateTable, i11 * 16, iArrCreate2, 0);
                    C2293F.mul(iArrCreate2, iArrCreate, iArrCreate2);
                    C2293F.copy(iArrCreate2, 0, iArrCreateTable, i10 * 16);
                    C2293F.mul(iArrCreate, pointExtArr2[i10].f1616z, iArrCreate);
                    i10 = i11;
                }
                C2293F.copy(iArrCreate, 0, iArrCreateTable, 0);
                for (int i12 = 0; i12 < 16; i12++) {
                    PointExt pointExt3 = pointExtArr2[i12];
                    C2293F.copy(iArrCreateTable, i12 * 16, pointExt3.f1616z, 0);
                    C2293F.mul(pointExt3.f1614x, pointExt3.f1616z, pointExt3.f1614x);
                    C2293F.mul(pointExt3.f1615y, pointExt3.f1616z, pointExt3.f1615y);
                    C2293F.copy(pointExt3.f1614x, 0, precompBase, i);
                    int i13 = i + 16;
                    C2293F.copy(pointExt3.f1615y, 0, precompBase, i13);
                    i = i13 + 16;
                }
            }
        }
    }

    private static void pruneScalar(byte[] bArr, int i, byte[] bArr2) {
        System.arraycopy(bArr, i, bArr2, 0, 56);
        bArr2[0] = (byte) (bArr2[0] & 252);
        bArr2[55] = (byte) (bArr2[55] | ByteCompanionObject.MIN_VALUE);
        bArr2[56] = 0;
    }

    private static byte[] reduceScalar(byte[] bArr) {
        long jDecode32 = ((long) decode32(bArr, 0)) & 4294967295L;
        long jDecode24 = ((long) (decode24(bArr, 4) << 4)) & 4294967295L;
        long jDecode33 = ((long) decode32(bArr, 7)) & 4294967295L;
        long jDecode25 = ((long) (decode24(bArr, 11) << 4)) & 4294967295L;
        long jDecode34 = ((long) decode32(bArr, 14)) & 4294967295L;
        long jDecode26 = ((long) (decode24(bArr, 18) << 4)) & 4294967295L;
        long jDecode35 = ((long) decode32(bArr, 21)) & 4294967295L;
        long jDecode27 = ((long) (decode24(bArr, 25) << 4)) & 4294967295L;
        long jDecode36 = ((long) decode32(bArr, 28)) & 4294967295L;
        long jDecode28 = ((long) (decode24(bArr, 32) << 4)) & 4294967295L;
        long jDecode37 = ((long) decode32(bArr, 35)) & 4294967295L;
        long jDecode29 = ((long) (decode24(bArr, 39) << 4)) & 4294967295L;
        long jDecode38 = ((long) decode32(bArr, 42)) & 4294967295L;
        long jDecode210 = ((long) (decode24(bArr, 46) << 4)) & 4294967295L;
        long jDecode39 = ((long) decode32(bArr, 49)) & 4294967295L;
        long jDecode211 = ((long) (decode24(bArr, 53) << 4)) & 4294967295L;
        long jDecode310 = ((long) decode32(bArr, 56)) & 4294967295L;
        long jDecode212 = ((long) (decode24(bArr, 60) << 4)) & 4294967295L;
        long jDecode311 = ((long) decode32(bArr, 63)) & 4294967295L;
        long jDecode213 = ((long) (decode24(bArr, 67) << 4)) & 4294967295L;
        long jDecode312 = ((long) decode32(bArr, 70)) & 4294967295L;
        long jDecode214 = ((long) (decode24(bArr, 74) << 4)) & 4294967295L;
        long jDecode313 = ((long) decode32(bArr, 77)) & 4294967295L;
        long jDecode215 = ((long) (decode24(bArr, 81) << 4)) & 4294967295L;
        long jDecode314 = ((long) decode32(bArr, 84)) & 4294967295L;
        long jDecode216 = ((long) (decode24(bArr, 88) << 4)) & 4294967295L;
        long jDecode315 = ((long) decode32(bArr, 91)) & 4294967295L;
        long jDecode217 = ((long) (decode24(bArr, 95) << 4)) & 4294967295L;
        long jDecode316 = ((long) decode32(bArr, 98)) & 4294967295L;
        long jDecode218 = ((long) (decode24(bArr, 102) << 4)) & 4294967295L;
        long jDecode317 = ((long) decode32(bArr, 105)) & 4294967295L;
        long jDecode219 = ((long) (decode24(bArr, 109) << 4)) & 4294967295L;
        long jDecode16 = ((long) decode16(bArr, 112)) & 4294967295L;
        long j = jDecode219 + (jDecode317 >>> 28);
        long j2 = jDecode317 & M28L;
        long j3 = jDecode214 + (jDecode16 * 227822194) + (j * 149865618);
        long j4 = jDecode313 + (jDecode16 * 149865618) + (j * 550336261);
        long j5 = jDecode39 + (j2 * 43969588);
        long j6 = jDecode211 + (j * 43969588) + (j2 * 30366549);
        long j7 = jDecode310 + (jDecode16 * 43969588) + (j * 30366549) + (j2 * 163752818);
        long j8 = jDecode212 + (jDecode16 * 30366549) + (j * 163752818) + (j2 * 258169998);
        long j9 = jDecode311 + (jDecode16 * 163752818) + (j * 258169998) + (j2 * 96434764);
        long j10 = jDecode213 + (jDecode16 * 258169998) + (j * 96434764) + (j2 * 227822194);
        long j11 = jDecode312 + (jDecode16 * 96434764) + (j * 227822194) + (j2 * 149865618);
        long j12 = jDecode218 + (jDecode316 >>> 28);
        long j13 = jDecode316 & M28L;
        long j14 = jDecode210 + (j12 * 43969588);
        long j15 = j10 + (j12 * 149865618);
        long j16 = j11 + (j12 * 550336261);
        long j17 = jDecode38 + (j13 * 43969588);
        long j18 = j5 + (j12 * 30366549) + (j13 * 163752818);
        long j19 = j6 + (j12 * 163752818) + (j13 * 258169998);
        long j20 = j7 + (j12 * 258169998) + (j13 * 96434764);
        long j21 = j8 + (j12 * 96434764) + (j13 * 227822194);
        long j22 = j9 + (j12 * 227822194) + (j13 * 149865618);
        long j23 = jDecode217 + (jDecode315 >>> 28);
        long j24 = jDecode315 & M28L;
        long j25 = jDecode29 + (j23 * 43969588);
        long j26 = j22 + (j23 * 550336261);
        long j27 = jDecode37 + (j24 * 43969588);
        long j28 = j17 + (j23 * 30366549) + (j24 * 163752818);
        long j29 = j14 + (j13 * 30366549) + (j23 * 163752818) + (j24 * 258169998);
        long j30 = j18 + (j23 * 258169998) + (j24 * 96434764);
        long j31 = j19 + (j23 * 96434764) + (j24 * 227822194);
        long j32 = j20 + (j23 * 227822194) + (j24 * 149865618);
        long j33 = j21 + (j23 * 149865618) + (j24 * 550336261);
        long j34 = jDecode216 + (jDecode314 >>> 28);
        long j35 = jDecode314 & M28L;
        long j36 = j3 + (j2 * 550336261) + (j16 >>> 28);
        long j37 = j16 & M28L;
        long j38 = j4 + (j36 >>> 28);
        long j39 = j36 & M28L;
        long j40 = jDecode215 + (jDecode16 * 550336261) + (j38 >>> 28);
        long j41 = j38 & M28L;
        long j42 = j35 + (j40 >>> 28);
        long j43 = j40 & M28L;
        long j44 = jDecode27 + (j43 * 43969588);
        long j45 = jDecode36 + (j42 * 43969588) + (j43 * 30366549);
        long j46 = jDecode28 + (j34 * 43969588) + (j42 * 30366549) + (j43 * 163752818);
        long j47 = j27 + (j34 * 30366549) + (j42 * 163752818) + (j43 * 258169998);
        long j48 = j25 + (j24 * 30366549) + (j34 * 163752818) + (j42 * 258169998) + (j43 * 96434764);
        long j49 = j28 + (j34 * 258169998) + (j42 * 96434764) + (j43 * 227822194);
        long j50 = j29 + (j34 * 96434764) + (j42 * 227822194) + (j43 * 149865618);
        long j51 = j30 + (j34 * 227822194) + (j42 * 149865618) + (j43 * 550336261);
        long j52 = jDecode35 + (j41 * 43969588);
        long j53 = j26 + (j33 >>> 28);
        long j54 = j33 & M28L;
        long j55 = j15 + (j13 * 550336261) + (j53 >>> 28);
        long j56 = j53 & M28L;
        long j57 = j37 + (j55 >>> 28);
        long j58 = j55 & M28L;
        long j59 = j39 + (j57 >>> 28);
        long j60 = j57 & M28L;
        long j61 = jDecode34 + (j60 * 43969588);
        long j62 = jDecode26 + (j59 * 43969588) + (j60 * 30366549);
        long j63 = j52 + (j59 * 30366549) + (j60 * 163752818);
        long j64 = j44 + (j41 * 30366549) + (j59 * 163752818) + (j60 * 258169998);
        long j65 = j45 + (j41 * 163752818) + (j59 * 258169998) + (j60 * 96434764);
        long j66 = j46 + (j41 * 258169998) + (j59 * 96434764) + (j60 * 227822194);
        long j67 = j47 + (j41 * 96434764) + (j59 * 227822194) + (j60 * 149865618);
        long j68 = j48 + (j41 * 227822194) + (j59 * 149865618) + (j60 * 550336261);
        long j69 = jDecode25 + (j58 * 43969588);
        long j70 = j61 + (j58 * 30366549);
        long j71 = j62 + (j58 * 163752818);
        long j72 = j63 + (j58 * 258169998);
        long j73 = j64 + (j58 * 96434764);
        long j74 = j65 + (j58 * 227822194);
        long j75 = j66 + (j58 * 149865618);
        long j76 = j67 + (j58 * 550336261);
        long j77 = j31 + (j34 * 149865618) + (j42 * 550336261) + (j51 >>> 28);
        long j78 = j51 & M28L;
        long j79 = j32 + (j34 * 550336261) + (j77 >>> 28);
        long j80 = j77 & M28L;
        long j81 = j54 + (j79 >>> 28);
        long j82 = j79 & M28L;
        long j83 = j56 + (j81 >>> 28);
        long j84 = j81 & M28L;
        long j85 = jDecode33 + (j83 * 43969588);
        long j86 = j69 + (j83 * 30366549);
        long j87 = j70 + (j83 * 163752818);
        long j88 = j71 + (j83 * 258169998);
        long j89 = j72 + (j83 * 96434764);
        long j90 = j73 + (j83 * 227822194);
        long j91 = j74 + (j83 * 149865618);
        long j92 = j75 + (j83 * 550336261);
        long j93 = j80 & M26L;
        long j94 = (j82 * 4) + (j80 >>> 26) + 1;
        long j95 = jDecode32 + (78101261 * j94);
        long j96 = j85 + (30366549 * j84) + (175155932 * j94);
        long j97 = j86 + (163752818 * j84) + (64542499 * j94);
        long j98 = j87 + (258169998 * j84) + (158326419 * j94);
        long j99 = j88 + (96434764 * j84) + (191173276 * j94);
        long j100 = j89 + (227822194 * j84) + (104575268 * j94);
        long j101 = j90 + (149865618 * j84) + (j94 * 137584065);
        long j102 = jDecode24 + (43969588 * j84) + (141809365 * j94) + (j95 >>> 28);
        long j103 = j95 & M28L;
        long j104 = j96 + (j102 >>> 28);
        long j105 = j102 & M28L;
        long j106 = j97 + (j104 >>> 28);
        long j107 = j104 & M28L;
        long j108 = j98 + (j106 >>> 28);
        long j109 = j106 & M28L;
        long j110 = j99 + (j108 >>> 28);
        long j111 = j108 & M28L;
        long j112 = j100 + (j110 >>> 28);
        long j113 = j110 & M28L;
        long j114 = j101 + (j112 >>> 28);
        long j115 = j112 & M28L;
        long j116 = j91 + (j84 * 550336261) + (j114 >>> 28);
        long j117 = j114 & M28L;
        long j118 = j92 + (j116 >>> 28);
        long j119 = j116 & M28L;
        long j120 = j76 + (j118 >>> 28);
        long j121 = j118 & M28L;
        long j122 = j68 + (j120 >>> 28);
        long j123 = j120 & M28L;
        long j124 = j49 + (j41 * 149865618) + (j59 * 550336261) + (j122 >>> 28);
        long j125 = j122 & M28L;
        long j126 = j50 + (j41 * 550336261) + (j124 >>> 28);
        long j127 = j124 & M28L;
        long j128 = j78 + (j126 >>> 28);
        long j129 = j126 & M28L;
        long j130 = j93 + (j128 >>> 28);
        long j131 = j128 & M28L;
        long j132 = j130 & M26L;
        long j133 = (j130 >>> 26) - 1;
        long j134 = j103 - (j133 & 78101261);
        long j135 = (j105 - (j133 & 141809365)) + (j134 >> 28);
        long j136 = j134 & M28L;
        long j137 = (j107 - (j133 & 175155932)) + (j135 >> 28);
        long j138 = j135 & M28L;
        long j139 = (j109 - (j133 & 64542499)) + (j137 >> 28);
        long j140 = j137 & M28L;
        long j141 = (j111 - (j133 & 158326419)) + (j139 >> 28);
        long j142 = j139 & M28L;
        long j143 = (j113 - (j133 & 191173276)) + (j141 >> 28);
        long j144 = j141 & M28L;
        long j145 = (j115 - (j133 & 104575268)) + (j143 >> 28);
        long j146 = j143 & M28L;
        long j147 = (j117 - (j133 & 137584065)) + (j145 >> 28);
        long j148 = j145 & M28L;
        long j149 = j119 + (j147 >> 28);
        long j150 = j147 & M28L;
        long j151 = j121 + (j149 >> 28);
        long j152 = j149 & M28L;
        long j153 = j123 + (j151 >> 28);
        long j154 = j151 & M28L;
        long j155 = j125 + (j153 >> 28);
        long j156 = j153 & M28L;
        long j157 = j127 + (j155 >> 28);
        long j158 = j155 & M28L;
        long j159 = j129 + (j157 >> 28);
        long j160 = j157 & M28L;
        long j161 = j131 + (j159 >> 28);
        long j162 = j159 & M28L;
        long j163 = j132 + (j161 >> 28);
        long j164 = j161 & M28L;
        byte[] bArr2 = new byte[57];
        encode56((j138 << 28) | j136, bArr2, 0);
        encode56((j142 << 28) | j140, bArr2, 7);
        encode56(j144 | (j146 << 28), bArr2, 14);
        encode56(j148 | (j150 << 28), bArr2, 21);
        encode56(j152 | (j154 << 28), bArr2, 28);
        encode56(j156 | (j158 << 28), bArr2, 35);
        encode56(j160 | (j162 << 28), bArr2, 42);
        encode56((j163 << 28) | j164, bArr2, 49);
        return bArr2;
    }

    private static void scalarMult(byte[] bArr, PointExt pointExt, PointExt pointExt2) {
        int[] iArr = new int[14];
        decodeScalar(bArr, 0, iArr);
        Nat.shiftDownBits(14, iArr, 2, 0);
        Nat.cadd(14, (~iArr[0]) & 1, iArr, f1612L, iArr);
        Nat.shiftDownBit(14, iArr, 1);
        int[] iArrPointPrecompute = pointPrecompute(pointExt, 8);
        PointExt pointExt3 = new PointExt();
        pointLookup(iArr, 111, iArrPointPrecompute, pointExt2);
        for (int i = 110; i >= 0; i--) {
            for (int i2 = 0; i2 < 4; i2++) {
                pointDouble(pointExt2);
            }
            pointLookup(iArr, i, iArrPointPrecompute, pointExt3);
            pointAdd(pointExt3, pointExt2);
        }
        for (int i3 = 0; i3 < 2; i3++) {
            pointDouble(pointExt2);
        }
    }

    private static void scalarMultBase(byte[] bArr, PointExt pointExt) {
        precompute();
        int[] iArr = new int[15];
        decodeScalar(bArr, 0, iArr);
        iArr[14] = Nat.cadd(14, (~iArr[0]) & 1, iArr, f1612L, iArr) + 4;
        Nat.shiftDownBit(15, iArr, 0);
        PointPrecomp pointPrecomp = new PointPrecomp();
        pointSetNeutral(pointExt);
        int i = 17;
        while (true) {
            int i2 = i;
            for (int i3 = 0; i3 < 5; i3++) {
                int i4 = 0;
                for (int i5 = 0; i5 < 5; i5++) {
                    i4 = (i4 & (~(1 << i5))) ^ ((iArr[i2 >>> 5] >>> (i2 & 31)) << i5);
                    i2 += 18;
                }
                int i6 = (i4 >>> 4) & 1;
                pointLookup(i3, ((-i6) ^ i4) & 15, pointPrecomp);
                C2293F.cnegate(i6, pointPrecomp.f1617x);
                pointAddPrecomp(pointPrecomp, pointExt);
            }
            i--;
            if (i < 0) {
                return;
            } else {
                pointDouble(pointExt);
            }
        }
    }

    private static void scalarMultBaseEncoded(byte[] bArr, byte[] bArr2, int i) {
        PointExt pointExt = new PointExt();
        scalarMultBase(bArr, pointExt);
        if (encodePoint(pointExt, bArr2, i) == 0) {
            throw new IllegalStateException();
        }
    }

    public static void scalarMultBaseXY(X448.Friend friend, byte[] bArr, int i, int[] iArr, int[] iArr2) {
        Objects.requireNonNull(friend, "This method is only for use by X448");
        byte[] bArr2 = new byte[57];
        pruneScalar(bArr, i, bArr2);
        PointExt pointExt = new PointExt();
        scalarMultBase(bArr2, pointExt);
        if (checkPoint(pointExt.f1614x, pointExt.f1615y, pointExt.f1616z) == 0) {
            throw new IllegalStateException();
        }
        C2293F.copy(pointExt.f1614x, 0, iArr, 0);
        C2293F.copy(pointExt.f1615y, 0, iArr2, 0);
    }

    private static void scalarMultStrausVar(int[] iArr, int[] iArr2, PointExt pointExt, PointExt pointExt2) {
        precompute();
        byte[] wnafVar = getWnafVar(iArr, 7);
        byte[] wnafVar2 = getWnafVar(iArr2, 5);
        PointExt[] pointExtArrPointPrecomputeVar = pointPrecomputeVar(pointExt, 8);
        pointSetNeutral(pointExt2);
        int i = 446;
        while (true) {
            byte b = wnafVar[i];
            if (b != 0) {
                int i2 = b >> 31;
                pointAddVar(i2 != 0, precompBaseTable[(b ^ i2) >>> 1], pointExt2);
            }
            byte b2 = wnafVar2[i];
            if (b2 != 0) {
                int i3 = b2 >> 31;
                pointAddVar(i3 != 0, pointExtArrPointPrecomputeVar[(b2 ^ i3) >>> 1], pointExt2);
            }
            i--;
            if (i < 0) {
                return;
            } else {
                pointDouble(pointExt2);
            }
        }
    }

    public static void sign(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, byte[] bArr4, int i3, int i4, byte[] bArr5, int i5) {
        implSign(bArr, i, bArr2, i2, bArr3, (byte) 0, bArr4, i3, i4, bArr5, i5);
    }

    public static void sign(byte[] bArr, int i, byte[] bArr2, byte[] bArr3, int i2, int i3, byte[] bArr4, int i4) {
        implSign(bArr, i, bArr2, (byte) 0, bArr3, i2, i3, bArr4, i4);
    }

    public static void signPrehash(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, Xof xof, byte[] bArr4, int i3) {
        byte[] bArr5 = new byte[64];
        if (64 != xof.doFinal(bArr5, 0, 64)) {
            throw new IllegalArgumentException("ph");
        }
        implSign(bArr, i, bArr2, i2, bArr3, (byte) 1, bArr5, 0, 64, bArr4, i3);
    }

    public static void signPrehash(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, byte[] bArr4, int i3, byte[] bArr5, int i4) {
        implSign(bArr, i, bArr2, i2, bArr3, (byte) 1, bArr4, i3, 64, bArr5, i4);
    }

    public static void signPrehash(byte[] bArr, int i, byte[] bArr2, Xof xof, byte[] bArr3, int i2) {
        byte[] bArr4 = new byte[64];
        if (64 != xof.doFinal(bArr4, 0, 64)) {
            throw new IllegalArgumentException("ph");
        }
        implSign(bArr, i, bArr2, (byte) 1, bArr4, 0, 64, bArr3, i2);
    }

    public static void signPrehash(byte[] bArr, int i, byte[] bArr2, byte[] bArr3, int i2, byte[] bArr4, int i3) {
        implSign(bArr, i, bArr2, (byte) 1, bArr3, i2, 64, bArr4, i3);
    }

    public static boolean verify(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, byte[] bArr4, int i3, int i4) {
        return implVerify(bArr, i, bArr2, i2, bArr3, (byte) 0, bArr4, i3, i4);
    }

    public static boolean verifyPrehash(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, Xof xof) {
        byte[] bArr4 = new byte[64];
        if (64 == xof.doFinal(bArr4, 0, 64)) {
            return implVerify(bArr, i, bArr2, i2, bArr3, (byte) 1, bArr4, 0, 64);
        }
        throw new IllegalArgumentException("ph");
    }

    public static boolean verifyPrehash(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, byte[] bArr4, int i3) {
        return implVerify(bArr, i, bArr2, i2, bArr3, (byte) 1, bArr4, i3, 64);
    }
}
