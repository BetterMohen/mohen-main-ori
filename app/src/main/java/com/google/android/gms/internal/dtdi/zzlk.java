package com.google.android.gms.internal.dtdi;

import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
final class zzlk<T> implements zzlr<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzmh.zzn();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzlh zzg;
    private final boolean zzh;
    private final int[] zzi;
    private final int zzj;
    private final int zzk;
    private final zzma zzl;
    private final zzjt zzm;

    private zzlk(int[] iArr, Object[] objArr, int i, int i2, zzlh zzlhVar, boolean z, int[] iArr2, int i3, int i4, zzlm zzlmVar, zzky zzkyVar, zzma zzmaVar, zzjt zzjtVar, zzld zzldVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        boolean z2 = false;
        if (zzjtVar != null && (zzlhVar instanceof zzkd)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzi = iArr2;
        this.zzj = i3;
        this.zzk = i4;
        this.zzl = zzmaVar;
        this.zzm = zzjtVar;
        this.zzg = zzlhVar;
    }

    private static void zzA(Object obj) {
        if (zzz(obj)) {
            return;
        }
        String strValueOf = String.valueOf(obj);
        String.valueOf(strValueOf);
        throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(strValueOf)));
    }

    private static int zzB(Object obj, long j) {
        return ((Integer) zzmh.zzl(obj, j)).intValue();
    }

    private static long zzC(Object obj, long j) {
        return ((Long) zzmh.zzl(obj, j)).longValue();
    }

    private final boolean zzD(Object obj, Object obj2, int i) {
        return zzF(obj, i) == zzF(obj2, i);
    }

    private final boolean zzE(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzF(obj, i);
        }
        return (i3 & i4) != 0;
    }

    private final boolean zzF(Object obj, int i) {
        int iZzy = zzy(i);
        long j = iZzy & 1048575;
        if (j != 1048575) {
            return (zzmh.zzb(obj, j) & (1 << (iZzy >>> 20))) != 0;
        }
        int iZzx = zzx(i);
        long j2 = iZzx & 1048575;
        switch ((iZzx >>> 20) & 255) {
            case 0:
                return Double.doubleToRawLongBits(zzmh.zzj(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzmh.zzh(obj, j2)) != 0;
            case 2:
                return zzmh.zzd(obj, j2) != 0;
            case 3:
                return zzmh.zzd(obj, j2) != 0;
            case 4:
                return zzmh.zzb(obj, j2) != 0;
            case 5:
                return zzmh.zzd(obj, j2) != 0;
            case 6:
                return zzmh.zzb(obj, j2) != 0;
            case 7:
                return zzmh.zzf(obj, j2);
            case 8:
                Object objZzl = zzmh.zzl(obj, j2);
                if (objZzl instanceof String) {
                    return !((String) objZzl).isEmpty();
                }
                if (objZzl instanceof zzjf) {
                    return !zzjf.zza.equals(objZzl);
                }
                return zzL();
            case 9:
                return zzmh.zzl(obj, j2) != null;
            case 10:
                return !zzjf.zza.equals(zzmh.zzl(obj, j2));
            case 11:
                return zzmh.zzb(obj, j2) != 0;
            case 12:
                return zzmh.zzb(obj, j2) != 0;
            case 13:
                return zzmh.zzb(obj, j2) != 0;
            case 14:
                return zzmh.zzd(obj, j2) != 0;
            case 15:
                return zzmh.zzb(obj, j2) != 0;
            case 16:
                return zzmh.zzd(obj, j2) != 0;
            case 17:
                return zzmh.zzl(obj, j2) != null;
            default:
                return zzL();
        }
    }

    private final void zzG(Object obj, int i) {
        int iZzy = zzy(i);
        long j = 1048575 & iZzy;
        if (j == 1048575) {
            return;
        }
        zzmh.zzc(obj, j, (1 << (iZzy >>> 20)) | zzmh.zzb(obj, j));
    }

    private final boolean zzH(Object obj, int i, int i2) {
        return zzmh.zzb(obj, (long) (zzy(i2) & 1048575)) == i;
    }

    private final boolean zzI(Object obj, Object obj2, int i) {
        long jZzy = zzy(i) & 1048575;
        return zzmh.zzb(obj, jZzy) == zzmh.zzb(obj2, jZzy);
    }

    private final void zzJ(Object obj, int i, int i2) {
        zzmh.zzc(obj, zzy(i2) & 1048575, i);
    }

    private final int zzK(int i, int i2) {
        int[] iArr = this.zzc;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private boolean zzL() {
        throw new IllegalArgumentException();
    }

    private static final void zzM(int i, Object obj, zzjm zzjmVar) throws IOException {
        if (obj instanceof String) {
            zzjmVar.zzm(i, (String) obj);
        } else {
            zzjmVar.zzn(i, (zzjf) obj);
        }
    }

    static zzmb zzg(Object obj) {
        zzkg zzkgVar = (zzkg) obj;
        zzmb zzmbVar = zzkgVar.zzc;
        if (zzmbVar != zzmb.zza()) {
            return zzmbVar;
        }
        zzmb zzmbVarZzb = zzmb.zzb();
        zzkgVar.zzc = zzmbVarZzb;
        return zzmbVarZzb;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x025b  */
    /* JADX WARN: Code duplicated, block: B:127:0x025e  */
    /* JADX WARN: Code duplicated, block: B:130:0x027b  */
    /* JADX WARN: Code duplicated, block: B:131:0x027e  */
    /* JADX WARN: Code duplicated, block: B:184:0x0394  */
    static zzlk zzl(Class cls, zzlf zzlfVar, zzlm zzlmVar, zzky zzkyVar, zzma zzmaVar, zzjt zzjtVar, zzld zzldVar) {
        int i;
        int iCharAt;
        int iCharAt2;
        int i2;
        int[] iArr;
        int i3;
        int i4;
        int i5;
        int i6;
        char cCharAt;
        int i7;
        int i8;
        char cCharAt2;
        int i9;
        char cCharAt3;
        int i10;
        char cCharAt4;
        int i11;
        char cCharAt5;
        int i12;
        char cCharAt6;
        int i13;
        char cCharAt7;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int iObjectFieldOffset;
        int i19;
        Field fieldZzm;
        int i20;
        char cCharAt8;
        int i21;
        int i22;
        int i23;
        Object obj;
        Field fieldZzm2;
        int i24;
        Object obj2;
        Field fieldZzm3;
        int i25;
        char cCharAt9;
        int i26;
        char cCharAt10;
        int i27;
        char cCharAt11;
        int i28;
        char cCharAt12;
        Unsafe unsafe = zzb;
        if (unsafe == null) {
            throw new RuntimeException("Lite gencode is primarily intended for Android use and uses sun.misc.Unsafe which is not available in the current environment. To run in this environment, you may need to switch to standard gencode.");
        }
        if (!(zzlfVar instanceof zzlq)) {
            throw null;
        }
        zzlq zzlqVar = (zzlq) zzlfVar;
        String strZzd = zzlqVar.zzd();
        int length = strZzd.length();
        int i29 = 0;
        char c = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i30 = 1;
            while (true) {
                i = i30 + 1;
                if (strZzd.charAt(i30) < 55296) {
                    break;
                }
                i30 = i;
            }
        } else {
            i = 1;
        }
        int i31 = i + 1;
        int iCharAt3 = strZzd.charAt(i);
        if (iCharAt3 >= 55296) {
            int i32 = iCharAt3 & 8191;
            int i33 = 13;
            while (true) {
                i28 = i31 + 1;
                cCharAt12 = strZzd.charAt(i31);
                if (cCharAt12 < 55296) {
                    break;
                }
                i32 |= (cCharAt12 & 8191) << i33;
                i33 += 13;
                i31 = i28;
            }
            iCharAt3 = i32 | (cCharAt12 << i33);
            i31 = i28;
        }
        if (iCharAt3 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            i5 = 0;
            i2 = 0;
            i4 = 0;
            iArr = zza;
            i3 = 0;
        } else {
            int i34 = i31 + 1;
            int iCharAt4 = strZzd.charAt(i31);
            if (iCharAt4 >= 55296) {
                int i35 = iCharAt4 & 8191;
                int i36 = 13;
                while (true) {
                    i13 = i34 + 1;
                    cCharAt7 = strZzd.charAt(i34);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i35 |= (cCharAt7 & 8191) << i36;
                    i36 += 13;
                    i34 = i13;
                }
                iCharAt4 = i35 | (cCharAt7 << i36);
                i34 = i13;
            }
            int i37 = i34 + 1;
            int iCharAt5 = strZzd.charAt(i34);
            if (iCharAt5 >= 55296) {
                int i38 = iCharAt5 & 8191;
                int i39 = 13;
                while (true) {
                    i12 = i37 + 1;
                    cCharAt6 = strZzd.charAt(i37);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i38 |= (cCharAt6 & 8191) << i39;
                    i39 += 13;
                    i37 = i12;
                }
                iCharAt5 = i38 | (cCharAt6 << i39);
                i37 = i12;
            }
            int i40 = i37 + 1;
            int iCharAt6 = strZzd.charAt(i37);
            if (iCharAt6 >= 55296) {
                int i41 = iCharAt6 & 8191;
                int i42 = 13;
                while (true) {
                    i11 = i40 + 1;
                    cCharAt5 = strZzd.charAt(i40);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt5 & 8191) << i42;
                    i42 += 13;
                    i40 = i11;
                }
                iCharAt6 = i41 | (cCharAt5 << i42);
                i40 = i11;
            }
            int i43 = i40 + 1;
            int iCharAt7 = strZzd.charAt(i40);
            if (iCharAt7 >= 55296) {
                int i44 = iCharAt7 & 8191;
                int i45 = 13;
                while (true) {
                    i10 = i43 + 1;
                    cCharAt4 = strZzd.charAt(i43);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt4 & 8191) << i45;
                    i45 += 13;
                    i43 = i10;
                }
                iCharAt7 = i44 | (cCharAt4 << i45);
                i43 = i10;
            }
            int i46 = i43 + 1;
            iCharAt = strZzd.charAt(i43);
            if (iCharAt >= 55296) {
                int i47 = iCharAt & 8191;
                int i48 = 13;
                while (true) {
                    i9 = i46 + 1;
                    cCharAt3 = strZzd.charAt(i46);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt3 & 8191) << i48;
                    i48 += 13;
                    i46 = i9;
                }
                iCharAt = i47 | (cCharAt3 << i48);
                i46 = i9;
            }
            int i49 = i46 + 1;
            iCharAt2 = strZzd.charAt(i46);
            if (iCharAt2 >= 55296) {
                int i50 = iCharAt2 & 8191;
                int i51 = 13;
                while (true) {
                    i8 = i49 + 1;
                    cCharAt2 = strZzd.charAt(i49);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt2 & 8191) << i51;
                    i51 += 13;
                    i49 = i8;
                }
                iCharAt2 = i50 | (cCharAt2 << i51);
                i49 = i8;
            }
            int i52 = i49 + 1;
            if (strZzd.charAt(i49) >= 55296) {
                while (true) {
                    i7 = i52 + 1;
                    if (strZzd.charAt(i52) < 55296) {
                        break;
                    }
                    i52 = i7;
                }
                i52 = i7;
            }
            int i53 = i52 + 1;
            int iCharAt8 = strZzd.charAt(i52);
            if (iCharAt8 >= 55296) {
                int i54 = iCharAt8 & 8191;
                int i55 = 13;
                while (true) {
                    i6 = i53 + 1;
                    cCharAt = strZzd.charAt(i53);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i54 |= (cCharAt & 8191) << i55;
                    i55 += 13;
                    i53 = i6;
                }
                iCharAt8 = i54 | (cCharAt << i55);
                i53 = i6;
            }
            i2 = iCharAt4 + iCharAt4 + iCharAt5;
            i29 = iCharAt4;
            iArr = new int[iCharAt8 + iCharAt2 + iCharAt4];
            i3 = iCharAt6;
            i31 = i53;
            i4 = iCharAt8;
            i5 = iCharAt7;
        }
        Object[] objArrZze = zzlqVar.zze();
        Class<?> cls2 = zzlqVar.zzb().getClass();
        int i56 = i4 + iCharAt2;
        int i57 = iCharAt + iCharAt;
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr = new Object[i57];
        int i58 = i4;
        int i59 = i56;
        int i60 = 0;
        int i61 = 0;
        while (i31 < length) {
            int i62 = i31 + 1;
            int iCharAt9 = strZzd.charAt(i31);
            if (iCharAt9 >= c) {
                int i63 = iCharAt9 & 8191;
                int i64 = i62;
                int i65 = 13;
                while (true) {
                    i27 = i64 + 1;
                    cCharAt11 = strZzd.charAt(i64);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i63 |= (cCharAt11 & 8191) << i65;
                    i65 += 13;
                    i64 = i27;
                }
                iCharAt9 = i63 | (cCharAt11 << i65);
                i14 = i27;
            } else {
                i14 = i62;
            }
            int i66 = i14 + 1;
            int iCharAt10 = strZzd.charAt(i14);
            if (iCharAt10 >= c) {
                int i67 = iCharAt10 & 8191;
                int i68 = i66;
                int i69 = 13;
                while (true) {
                    i26 = i68 + 1;
                    cCharAt10 = strZzd.charAt(i68);
                    if (cCharAt10 < c) {
                        break;
                    }
                    i67 |= (cCharAt10 & 8191) << i69;
                    i69 += 13;
                    i68 = i26;
                }
                iCharAt10 = i67 | (cCharAt10 << i69);
                i15 = i26;
            } else {
                i15 = i66;
            }
            if ((iCharAt10 & 1024) != 0) {
                iArr[i60] = i61;
                i60++;
            }
            int i70 = iCharAt10 & 255;
            int i71 = length;
            int i72 = iCharAt10 & 2048;
            int i73 = i60;
            int iObjectFieldOffset2 = 1048575;
            if (i70 >= 51) {
                int i74 = i15 + 1;
                int iCharAt11 = strZzd.charAt(i15);
                if (iCharAt11 >= 55296) {
                    int i75 = iCharAt11 & 8191;
                    int i76 = i74;
                    int i77 = 13;
                    while (true) {
                        i25 = i76 + 1;
                        cCharAt9 = strZzd.charAt(i76);
                        i16 = i5;
                        if (cCharAt9 < 55296) {
                            break;
                        }
                        i75 |= (cCharAt9 & 8191) << i77;
                        i77 += 13;
                        i76 = i25;
                        i5 = i16;
                    }
                    iCharAt11 = i75 | (cCharAt9 << i77);
                    i21 = i25;
                } else {
                    i16 = i5;
                    i21 = i74;
                }
                int i78 = i70 - 51;
                int i79 = i21;
                if (i78 == 9 || i78 == 17) {
                    i22 = i2 + 1;
                    int i80 = i61 / 3;
                    objArr[i80 + i80 + 1] = objArrZze[i2];
                } else {
                    if (i78 == 12) {
                        if (zzlqVar.zzc() == 1 || i72 != 0) {
                            i22 = i2 + 1;
                            int i81 = i61 / 3;
                            objArr[i81 + i81 + 1] = objArrZze[i2];
                        } else {
                            i72 = 0;
                        }
                    }
                    i23 = iCharAt11 + iCharAt11;
                    obj = objArrZze[i23];
                    if (obj instanceof Field) {
                        fieldZzm2 = (Field) obj;
                    } else {
                        fieldZzm2 = zzm(cls2, (String) obj);
                        objArrZze[i23] = fieldZzm2;
                        iArr[i59] = i61;
                        i59++;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzm2);
                    i24 = i23 + 1;
                    obj2 = objArrZze[i24];
                    int i82 = i72;
                    if (obj2 instanceof Field) {
                        fieldZzm3 = (Field) obj2;
                    } else {
                        fieldZzm3 = zzm(cls2, (String) obj2);
                        objArrZze[i24] = fieldZzm3;
                    }
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i72 = i82;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzm3);
                    i15 = i79;
                    zzlqVar = zzlqVar;
                    i19 = 0;
                    int i83 = i2;
                    i17 = i3;
                    i18 = i83;
                }
                i2 = i22;
                i23 = iCharAt11 + iCharAt11;
                obj = objArrZze[i23];
                if (obj instanceof Field) {
                    fieldZzm2 = (Field) obj;
                } else {
                    fieldZzm2 = zzm(cls2, (String) obj);
                    objArrZze[i23] = fieldZzm2;
                    iArr[i59] = i61;
                    i59++;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzm2);
                i24 = i23 + 1;
                obj2 = objArrZze[i24];
                int i84 = i72;
                if (obj2 instanceof Field) {
                    fieldZzm3 = (Field) obj2;
                } else {
                    fieldZzm3 = zzm(cls2, (String) obj2);
                    objArrZze[i24] = fieldZzm3;
                }
                iObjectFieldOffset = iObjectFieldOffset4;
                i72 = i84;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzm3);
                i15 = i79;
                zzlqVar = zzlqVar;
                i19 = 0;
                int i85 = i2;
                i17 = i3;
                i18 = i85;
            } else {
                i16 = i5;
                int i86 = i2 + 1;
                Field fieldZzm4 = zzm(cls2, (String) objArrZze[i2]);
                i17 = i3;
                if (i70 == 9 || i70 == 17) {
                    int i87 = i61 / 3;
                    objArr[i87 + i87 + 1] = fieldZzm4.getType();
                } else {
                    if (i70 == 27 || i70 == 49) {
                        i18 = i86 + 1;
                        int i88 = i61 / 3;
                        objArr[i88 + i88 + 1] = objArrZze[i86];
                    } else if (i70 == 12 || i70 == 30 || i70 == 44) {
                        zzlqVar = zzlqVar;
                        if (zzlqVar.zzc() == 1 || i72 != 0) {
                            i18 = i86 + 1;
                            int i89 = i61 / 3;
                            objArr[i89 + i89 + 1] = objArrZze[i86];
                        } else {
                            i18 = i86;
                            i72 = 0;
                        }
                    } else if (i70 == 50) {
                        i18 = i86 + 1;
                        i58++;
                        iArr[i58] = i61;
                        int i90 = i61 / 3;
                        int i91 = i90 + i90;
                        objArr[i91] = objArrZze[i86];
                        if (i72 != 0) {
                            objArr[i91 + 1] = objArrZze[i18];
                            i18++;
                        } else {
                            i72 = 0;
                        }
                        zzlqVar = zzlqVar;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzm4);
                    if ((iCharAt10 & 4096) != 0 || i70 > 17) {
                        i19 = 0;
                    } else {
                        int i92 = i15 + 1;
                        int iCharAt12 = strZzd.charAt(i15);
                        if (iCharAt12 >= 55296) {
                            int i93 = iCharAt12 & 8191;
                            int i94 = 13;
                            while (true) {
                                i20 = i92 + 1;
                                cCharAt8 = strZzd.charAt(i92);
                                if (cCharAt8 < 55296) {
                                    break;
                                }
                                i93 |= (cCharAt8 & 8191) << i94;
                                i94 += 13;
                                i92 = i20;
                            }
                            iCharAt12 = i93 | (cCharAt8 << i94);
                            i92 = i20;
                        }
                        int i95 = i29 + i29 + (iCharAt12 / 32);
                        Object obj3 = objArrZze[i95];
                        if (obj3 instanceof Field) {
                            fieldZzm = (Field) obj3;
                        } else {
                            fieldZzm = zzm(cls2, (String) obj3);
                            objArrZze[i95] = fieldZzm;
                        }
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzm);
                        i19 = iCharAt12 % 32;
                        i15 = i92;
                        i72 = i72;
                    }
                }
                i18 = i86;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzm4);
                if ((iCharAt10 & 4096) != 0) {
                    i19 = 0;
                } else {
                    i19 = 0;
                }
            }
            int i96 = i61 + 1;
            iArr2[i61] = iCharAt9;
            int i97 = i96 + 1;
            iArr2[i96] = (i72 != 0 ? Integer.MIN_VALUE : 0) | ((iCharAt10 & 256) != 0 ? 268435456 : 0) | ((iCharAt10 & 512) != 0 ? 536870912 : 0) | (i70 << 20) | iObjectFieldOffset;
            i61 = i97 + 1;
            iArr2[i97] = (i19 << 20) | iObjectFieldOffset2;
            i31 = i15;
            length = i71;
            i60 = i73;
            zzlqVar = zzlqVar;
            strZzd = strZzd;
            i5 = i16;
            c = 55296;
            int i98 = i17;
            i2 = i18;
            i3 = i98;
        }
        return new zzlk(iArr2, objArr, i3, i5, zzlqVar.zzb(), false, iArr, i4, i56, zzlmVar, zzkyVar, zzmaVar, zzjtVar, zzldVar);
    }

    private static Field zzm(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 11 + String.valueOf(name).length() + 29 + String.valueOf(string).length());
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            sb.append(" not found. Known fields are ");
            sb.append(string);
            throw new RuntimeException(sb.toString(), e);
        }
    }

    private final void zzn(Object obj, Object obj2, int i) {
        if (zzF(obj2, i)) {
            int iZzx = zzx(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzx;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                int i2 = this.zzc[i];
                String string = obj2.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 38 + string.length());
                sb.append("Source subfield ");
                sb.append(i2);
                sb.append(" is present but null: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            zzlr zzlrVarZzp = zzp(i);
            if (!zzF(obj, i)) {
                if (zzz(object)) {
                    Object objZza = zzlrVarZzp.zza();
                    zzlrVarZzp.zzd(objZza, object);
                    unsafe.putObject(obj, j, objZza);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzG(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzz(object2)) {
                Object objZza2 = zzlrVarZzp.zza();
                zzlrVarZzp.zzd(objZza2, object2);
                unsafe.putObject(obj, j, objZza2);
                object2 = objZza2;
            }
            zzlrVarZzp.zzd(object2, object);
        }
    }

    private final void zzo(Object obj, Object obj2, int i) {
        int[] iArr = this.zzc;
        int i2 = iArr[i];
        if (zzH(obj2, i2, i)) {
            int iZzx = zzx(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzx;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                int i3 = iArr[i];
                String string = obj2.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 38 + string.length());
                sb.append("Source subfield ");
                sb.append(i3);
                sb.append(" is present but null: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            zzlr zzlrVarZzp = zzp(i);
            if (!zzH(obj, i2, i)) {
                if (zzz(object)) {
                    Object objZza = zzlrVarZzp.zza();
                    zzlrVarZzp.zzd(objZza, object);
                    unsafe.putObject(obj, j, objZza);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzJ(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzz(object2)) {
                Object objZza2 = zzlrVarZzp.zza();
                zzlrVarZzp.zzd(objZza2, object2);
                unsafe.putObject(obj, j, objZza2);
                object2 = objZza2;
            }
            zzlrVarZzp.zzd(object2, object);
        }
    }

    private final zzlr zzp(int i) {
        Object[] objArr = this.zzd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzlr zzlrVar = (zzlr) objArr[i3];
        if (zzlrVar != null) {
            return zzlrVar;
        }
        zzlr zzlrVarZzb = zzlo.zza().zzb((Class) objArr[i3 + 1]);
        objArr[i3] = zzlrVarZzb;
        return zzlrVarZzb;
    }

    private final Object zzq(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private final zzkl zzr(int i) {
        int i2 = i / 3;
        return (zzkl) this.zzd[i2 + i2 + 1];
    }

    private final Object zzs(Object obj, int i) {
        zzlr zzlrVarZzp = zzp(i);
        int iZzx = zzx(i) & 1048575;
        if (!zzF(obj, i)) {
            return zzlrVarZzp.zza();
        }
        Object object = zzb.getObject(obj, iZzx);
        if (zzz(object)) {
            return object;
        }
        Object objZza = zzlrVarZzp.zza();
        if (object != null) {
            zzlrVarZzp.zzd(objZza, object);
        }
        return objZza;
    }

    private final void zzt(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzx(i) & 1048575, obj2);
        zzG(obj, i);
    }

    private final Object zzu(Object obj, int i, int i2) {
        zzlr zzlrVarZzp = zzp(i2);
        if (!zzH(obj, i, i2)) {
            return zzlrVarZzp.zza();
        }
        Object object = zzb.getObject(obj, zzx(i2) & 1048575);
        if (zzz(object)) {
            return object;
        }
        Object objZza = zzlrVarZzp.zza();
        if (object != null) {
            zzlrVarZzp.zzd(objZza, object);
        }
        return objZza;
    }

    private final void zzv(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzx(i2) & 1048575, obj2);
        zzJ(obj, i, i2);
    }

    private static boolean zzw(Object obj, int i, zzlr zzlrVar) {
        return zzlrVar.zzk(zzmh.zzl(obj, i & 1048575));
    }

    private final int zzx(int i) {
        return this.zzc[i + 1];
    }

    private final int zzy(int i) {
        return this.zzc[i + 2];
    }

    private static boolean zzz(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzkg) {
            return ((zzkg) obj).zzr();
        }
        return true;
    }

    @Override // com.google.android.gms.internal.dtdi.zzlr
    public final Object zza() {
        return ((zzkg) this.zzg).zzw();
    }

    @Override // com.google.android.gms.internal.dtdi.zzlr
    public final boolean zzb(Object obj, Object obj2) {
        boolean zZzz;
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzx = zzx(i);
            int i2 = (iZzx >>> 20) & 255;
            if (i2 <= 50 || i2 >= 69) {
                long j = iZzx & 1048575;
                switch (i2) {
                    case 0:
                        if (!zzD(obj, obj2, i) || Double.doubleToLongBits(zzmh.zzj(obj, j)) != Double.doubleToLongBits(zzmh.zzj(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 1:
                        if (!zzD(obj, obj2, i) || Float.floatToIntBits(zzmh.zzh(obj, j)) != Float.floatToIntBits(zzmh.zzh(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 2:
                        if (!zzD(obj, obj2, i) || zzmh.zzd(obj, j) != zzmh.zzd(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 3:
                        if (!zzD(obj, obj2, i) || zzmh.zzd(obj, j) != zzmh.zzd(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 4:
                        if (!zzD(obj, obj2, i) || zzmh.zzb(obj, j) != zzmh.zzb(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 5:
                        if (!zzD(obj, obj2, i) || zzmh.zzd(obj, j) != zzmh.zzd(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 6:
                        if (!zzD(obj, obj2, i) || zzmh.zzb(obj, j) != zzmh.zzb(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 7:
                        if (!zzD(obj, obj2, i) || zzmh.zzf(obj, j) != zzmh.zzf(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 8:
                        if (!zzD(obj, obj2, i) || !zzls.zzz(zzmh.zzl(obj, j), zzmh.zzl(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 9:
                        if (!zzD(obj, obj2, i) || !zzls.zzz(zzmh.zzl(obj, j), zzmh.zzl(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 10:
                        if (!zzD(obj, obj2, i) || !zzls.zzz(zzmh.zzl(obj, j), zzmh.zzl(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 11:
                        if (!zzD(obj, obj2, i) || zzmh.zzb(obj, j) != zzmh.zzb(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 12:
                        if (!zzD(obj, obj2, i) || zzmh.zzb(obj, j) != zzmh.zzb(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 13:
                        if (!zzD(obj, obj2, i) || zzmh.zzb(obj, j) != zzmh.zzb(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 14:
                        if (!zzD(obj, obj2, i) || zzmh.zzd(obj, j) != zzmh.zzd(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 15:
                        if (!zzD(obj, obj2, i) || zzmh.zzb(obj, j) != zzmh.zzb(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 16:
                        if (!zzD(obj, obj2, i) || zzmh.zzd(obj, j) != zzmh.zzd(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 17:
                        if (!zzD(obj, obj2, i) || !zzls.zzz(zzmh.zzl(obj, j), zzmh.zzl(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        zZzz = zzls.zzz(zzmh.zzl(obj, j), zzmh.zzl(obj2, j));
                        break;
                    case 50:
                        zZzz = zzls.zzz(zzmh.zzl(obj, j), zzmh.zzl(obj2, j));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        if (!zzI(obj, obj2, i) || !zzls.zzz(zzmh.zzl(obj, j), zzmh.zzl(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    default:
                        continue;
                }
                if (!zZzz) {
                    return false;
                }
            }
        }
        int i3 = this.zzk;
        while (true) {
            int[] iArr = this.zzi;
            if (i3 >= iArr.length) {
                if (!((zzkg) obj).zzc.equals(((zzkg) obj2).zzc)) {
                    return false;
                }
                if (this.zzh) {
                    return ((zzkd) obj).zzb.equals(((zzkd) obj2).zzb);
                }
                return true;
            }
            int i4 = iArr[i3];
            if (!zzI(obj, obj2, i4)) {
                return false;
            }
            if (!zzH(obj, 0, i4)) {
                long jZzx = zzx(i4) & 1048575;
                if (!zzls.zzz(zzmh.zzl(obj, jZzx), zzmh.zzl(obj2, jZzx))) {
                    return false;
                }
            }
            i3++;
        }
    }

    @Override // com.google.android.gms.internal.dtdi.zzlr
    public final int zzc(Object obj) {
        int i;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i2;
        int iHashCode = 0;
        for (int i3 = 0; i3 < this.zzc.length; i3 += 3) {
            int iZzx = zzx(i3);
            int i4 = (iZzx >>> 20) & 255;
            if (i4 <= 50 || i4 >= 69) {
                long j = iZzx & 1048575;
                int iHashCode2 = 37;
                switch (i4) {
                    case 0:
                        i = iHashCode * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzmh.zzj(obj, j));
                        byte[] bArr = zzkq.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 1:
                        i = iHashCode * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzmh.zzh(obj, j));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 2:
                        i = iHashCode * 53;
                        jDoubleToLongBits = zzmh.zzd(obj, j);
                        byte[] bArr2 = zzkq.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 3:
                        i = iHashCode * 53;
                        jDoubleToLongBits = zzmh.zzd(obj, j);
                        byte[] bArr3 = zzkq.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 4:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzmh.zzb(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 5:
                        i = iHashCode * 53;
                        jDoubleToLongBits = zzmh.zzd(obj, j);
                        byte[] bArr4 = zzkq.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 6:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzmh.zzb(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 7:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzkq.zza(zzmh.zzf(obj, j));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 8:
                        i = iHashCode * 53;
                        iFloatToIntBits = ((String) zzmh.zzl(obj, j)).hashCode();
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 9:
                        i2 = iHashCode * 53;
                        Object objZzl = zzmh.zzl(obj, j);
                        if (objZzl != null) {
                            iHashCode2 = objZzl.hashCode();
                        }
                        iHashCode = i2 + iHashCode2;
                        break;
                    case 10:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzmh.zzl(obj, j).hashCode();
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 11:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzmh.zzb(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 12:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzmh.zzb(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 13:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzmh.zzb(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 14:
                        i = iHashCode * 53;
                        jDoubleToLongBits = zzmh.zzd(obj, j);
                        byte[] bArr5 = zzkq.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 15:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzmh.zzb(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 16:
                        i = iHashCode * 53;
                        jDoubleToLongBits = zzmh.zzd(obj, j);
                        byte[] bArr6 = zzkq.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 17:
                        i2 = iHashCode * 53;
                        Object objZzl2 = zzmh.zzl(obj, j);
                        if (objZzl2 != null) {
                            iHashCode2 = objZzl2.hashCode();
                        }
                        iHashCode = i2 + iHashCode2;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzmh.zzl(obj, j).hashCode();
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 50:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzmh.zzl(obj, j).hashCode();
                        iHashCode = i + iFloatToIntBits;
                        break;
                }
            }
        }
        int i5 = this.zzk;
        while (true) {
            int[] iArr = this.zzi;
            if (i5 >= iArr.length) {
                int iHashCode3 = (iHashCode * 53) + ((zzkg) obj).zzc.hashCode();
                return this.zzh ? (iHashCode3 * 53) + ((zzkd) obj).zzb.zza.hashCode() : iHashCode3;
            }
            int i6 = iArr[i5];
            if (!zzH(obj, 0, i6)) {
                iHashCode = (iHashCode * 53) + zzmh.zzl(obj, zzx(i6) & 1048575).hashCode();
            }
            i5++;
        }
    }

    @Override // com.google.android.gms.internal.dtdi.zzlr
    public final void zzd(Object obj, Object obj2) {
        zzA(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i >= iArr.length) {
                zzls.zzB(this.zzl, obj, obj2);
                if (this.zzh) {
                    zzls.zzA(this.zzm, obj, obj2);
                    return;
                }
                return;
            }
            int iZzx = zzx(i);
            int i2 = iArr[i];
            long j = 1048575 & iZzx;
            switch ((iZzx >>> 20) & 255) {
                case 0:
                    if (zzF(obj2, i)) {
                        zzmh.zzk(obj, j, zzmh.zzj(obj2, j));
                        zzG(obj, i);
                    }
                    break;
                case 1:
                    if (zzF(obj2, i)) {
                        zzmh.zzi(obj, j, zzmh.zzh(obj2, j));
                        zzG(obj, i);
                    }
                    break;
                case 2:
                    if (zzF(obj2, i)) {
                        zzmh.zze(obj, j, zzmh.zzd(obj2, j));
                        zzG(obj, i);
                    }
                    break;
                case 3:
                    if (zzF(obj2, i)) {
                        zzmh.zze(obj, j, zzmh.zzd(obj2, j));
                        zzG(obj, i);
                    }
                    break;
                case 4:
                    if (zzF(obj2, i)) {
                        zzmh.zzc(obj, j, zzmh.zzb(obj2, j));
                        zzG(obj, i);
                    }
                    break;
                case 5:
                    if (zzF(obj2, i)) {
                        zzmh.zze(obj, j, zzmh.zzd(obj2, j));
                        zzG(obj, i);
                    }
                    break;
                case 6:
                    if (zzF(obj2, i)) {
                        zzmh.zzc(obj, j, zzmh.zzb(obj2, j));
                        zzG(obj, i);
                    }
                    break;
                case 7:
                    if (zzF(obj2, i)) {
                        zzmh.zzg(obj, j, zzmh.zzf(obj2, j));
                        zzG(obj, i);
                    }
                    break;
                case 8:
                    if (zzF(obj2, i)) {
                        zzmh.zzm(obj, j, zzmh.zzl(obj2, j));
                        zzG(obj, i);
                    }
                    break;
                case 9:
                    zzn(obj, obj2, i);
                    break;
                case 10:
                    if (zzF(obj2, i)) {
                        zzmh.zzm(obj, j, zzmh.zzl(obj2, j));
                        zzG(obj, i);
                    }
                    break;
                case 11:
                    if (zzF(obj2, i)) {
                        zzmh.zzc(obj, j, zzmh.zzb(obj2, j));
                        zzG(obj, i);
                    }
                    break;
                case 12:
                    if (zzF(obj2, i)) {
                        zzmh.zzc(obj, j, zzmh.zzb(obj2, j));
                        zzG(obj, i);
                    }
                    break;
                case 13:
                    if (zzF(obj2, i)) {
                        zzmh.zzc(obj, j, zzmh.zzb(obj2, j));
                        zzG(obj, i);
                    }
                    break;
                case 14:
                    if (zzF(obj2, i)) {
                        zzmh.zze(obj, j, zzmh.zzd(obj2, j));
                        zzG(obj, i);
                    }
                    break;
                case 15:
                    if (zzF(obj2, i)) {
                        zzmh.zzc(obj, j, zzmh.zzb(obj2, j));
                        zzG(obj, i);
                    }
                    break;
                case 16:
                    if (zzF(obj2, i)) {
                        zzmh.zze(obj, j, zzmh.zzd(obj2, j));
                        zzG(obj, i);
                    }
                    break;
                case 17:
                    zzn(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zzkp zzkpVarZzg = (zzkp) zzmh.zzl(obj, j);
                    zzkp zzkpVar = (zzkp) zzmh.zzl(obj2, j);
                    int size = zzkpVarZzg.size();
                    int size2 = zzkpVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzkpVarZzg.zza()) {
                            zzkpVarZzg = zzkpVarZzg.zzg(size2 + size);
                        }
                        zzkpVarZzg.addAll(zzkpVar);
                    }
                    if (size > 0) {
                        zzkpVar = zzkpVarZzg;
                    }
                    zzmh.zzm(obj, j, zzkpVar);
                    break;
                case 50:
                    int i3 = zzls.zza;
                    zzmh.zzm(obj, j, zzld.zza(zzmh.zzl(obj, j), zzmh.zzl(obj2, j)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzH(obj2, i2, i)) {
                        zzmh.zzm(obj, j, zzmh.zzl(obj2, j));
                        zzJ(obj, i2, i);
                    }
                    break;
                case 60:
                    zzo(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzH(obj2, i2, i)) {
                        zzmh.zzm(obj, j, zzmh.zzl(obj2, j));
                        zzJ(obj, i2, i);
                    }
                    break;
                case 68:
                    zzo(obj, obj2, i);
                    break;
            }
            i += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:137:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:203:0x05e2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v124, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v127, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v129, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v146 */
    /* JADX WARN: Type inference failed for: r0v200, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v300, types: [int] */
    /* JADX WARN: Type inference failed for: r0v308 */
    /* JADX WARN: Type inference failed for: r0v310 */
    /* JADX WARN: Type inference failed for: r0v311 */
    /* JADX WARN: Type inference failed for: r0v312 */
    /* JADX WARN: Type inference failed for: r0v313 */
    /* JADX WARN: Type inference failed for: r0v314 */
    /* JADX WARN: Type inference failed for: r0v315 */
    /* JADX WARN: Type inference failed for: r0v316 */
    /* JADX WARN: Type inference failed for: r0v317 */
    /* JADX WARN: Type inference failed for: r0v318 */
    /* JADX WARN: Type inference failed for: r0v319 */
    /* JADX WARN: Type inference failed for: r0v320 */
    /* JADX WARN: Type inference failed for: r0v321 */
    /* JADX WARN: Type inference failed for: r0v322 */
    /* JADX WARN: Type inference failed for: r0v323 */
    /* JADX WARN: Type inference failed for: r0v324 */
    /* JADX WARN: Type inference failed for: r0v325 */
    /* JADX WARN: Type inference failed for: r12v4, types: [int] */
    /* JADX WARN: Type inference failed for: r12v5, types: [int] */
    /* JADX WARN: Type inference failed for: r12v6, types: [int] */
    /* JADX WARN: Type inference failed for: r12v7, types: [int] */
    /* JADX WARN: Type inference failed for: r12v9, types: [int] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v140, types: [int] */
    /* JADX WARN: Type inference failed for: r1v145, types: [int] */
    /* JADX WARN: Type inference failed for: r1v195 */
    /* JADX WARN: Type inference failed for: r1v198 */
    /* JADX WARN: Type inference failed for: r1v199 */
    /* JADX WARN: Type inference failed for: r1v201 */
    /* JADX WARN: Type inference failed for: r1v202 */
    /* JADX WARN: Type inference failed for: r1v203 */
    /* JADX WARN: Type inference failed for: r1v81, types: [int] */
    /* JADX WARN: Type inference failed for: r1v83 */
    /* JADX WARN: Type inference failed for: r2v105 */
    /* JADX WARN: Type inference failed for: r2v106 */
    /* JADX WARN: Type inference failed for: r2v107 */
    /* JADX WARN: Type inference failed for: r2v108 */
    /* JADX WARN: Type inference failed for: r2v109 */
    /* JADX WARN: Type inference failed for: r2v32, types: [int] */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38, types: [int] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int] */
    /* JADX WARN: Type inference failed for: r2v47, types: [int] */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57, types: [int] */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28, types: [int] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31, types: [int] */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v41, types: [int] */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v48, types: [int] */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35, types: [int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r4v45, types: [int] */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v66 */
    /* JADX WARN: Type inference failed for: r4v67 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    @Override // com.google.android.gms.internal.dtdi.zzlr
    public final int zze(Object obj) {
        int i;
        ?? r16;
        ?? r5;
        int iNumberOfLeadingZeros;
        int iNumberOfLeadingZeros2;
        int iNumberOfLeadingZeros3;
        int iNumberOfLeadingZeros4;
        int iNumberOfLeadingZeros5;
        int iNumberOfLeadingZeros6;
        int iZzb;
        int iNumberOfLeadingZeros7;
        int iNumberOfLeadingZeros8;
        int iNumberOfLeadingZeros9;
        ?? Zzo;
        int size;
        int iZzp;
        int iNumberOfLeadingZeros10;
        int iZzb2;
        int iNumberOfLeadingZeros11;
        int iZzb3;
        int iNumberOfLeadingZeros12;
        ?? NumberOfLeadingZeros;
        ?? NumberOfLeadingZeros2;
        int i2;
        ?? Zzx;
        int size2;
        int iNumberOfLeadingZeros13;
        int iNumberOfLeadingZeros14;
        ?? r4;
        int i3;
        Unsafe unsafe = zzb;
        int i4 = 1048575;
        boolean z = false;
        int i5 = 1048575;
        ?? r1 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i6 >= iArr.length) {
                int iZzi = i7 + ((zzkg) obj).zzc.zzi();
                if (!this.zzh) {
                    return iZzi;
                }
                zzlw zzlwVar = ((zzkd) obj).zzb.zza;
                int size3 = zzlwVar.size();
                int iZze = 0;
                for (int i8 = 0; i8 < size3; i8++) {
                    Map.Entry entryZzb = zzlwVar.zzb(i8);
                    iZze += zzjx.zze(((zzlt) entryZzb).zza(), entryZzb.getValue());
                }
                return iZzi + iZze;
            }
            int iZzx = zzx(i6);
            int i9 = iArr[i6];
            int i10 = iArr[i6 + 2];
            int i11 = i10 & i4;
            int i12 = (iZzx >>> 20) & 255;
            ?? r2 = r1;
            if (i12 <= 17) {
                if (i11 != i5) {
                    r2 = i11 == i4 ? z : unsafe.getInt(obj, i11);
                    i5 = i11;
                }
                i = i5;
                r16 = r2;
                r5 = 1 << (i10 >>> 20);
            } else {
                i = i5;
                r16 = r1 == true ? 1 : 0;
                r5 = z;
            }
            int i13 = iZzx & i4;
            if (i12 >= zzjy.DOUBLE_LIST_PACKED.zza()) {
                zzjy.SINT64_LIST_PACKED.zza();
            }
            long j = i13;
            switch (i12) {
                case 0:
                    if (zzE(obj, i6, i, r16 == true ? 1 : 0, r5)) {
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i9 << 3);
                        Zzx = ((352 - (iNumberOfLeadingZeros * 9)) >>> 6) + 8;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 1:
                    if (zzE(obj, i6, i, r16 == true ? 1 : 0, r5)) {
                        iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(i9 << 3);
                        Zzx = ((352 - (iNumberOfLeadingZeros2 * 9)) >>> 6) + 4;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 2:
                    if (zzE(obj, i6, i, r16 == true ? 1 : 0, r5)) {
                        long j2 = unsafe.getLong(obj, j);
                        iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iNumberOfLeadingZeros4 = Long.numberOfLeadingZeros(j2);
                        iZzp = (352 - iNumberOfLeadingZeros3) >>> 6;
                        i3 = 640 - (iNumberOfLeadingZeros4 * 9);
                        i2 = i3 >>> 6;
                        Zzx = iZzp + i2;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 3:
                    if (zzE(obj, i6, i, r16 == true ? 1 : 0, r5)) {
                        long j3 = unsafe.getLong(obj, j);
                        iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iNumberOfLeadingZeros4 = Long.numberOfLeadingZeros(j3);
                        iZzp = (352 - iNumberOfLeadingZeros3) >>> 6;
                        i3 = 640 - (iNumberOfLeadingZeros4 * 9);
                        i2 = i3 >>> 6;
                        Zzx = iZzp + i2;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 4:
                    if (zzE(obj, i6, i, r16 == true ? 1 : 0, r5)) {
                        int i14 = unsafe.getInt(obj, j);
                        iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iNumberOfLeadingZeros4 = Long.numberOfLeadingZeros(i14);
                        iZzp = (352 - iNumberOfLeadingZeros3) >>> 6;
                        i3 = 640 - (iNumberOfLeadingZeros4 * 9);
                        i2 = i3 >>> 6;
                        Zzx = iZzp + i2;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 5:
                    if (zzE(obj, i6, i, r16 == true ? 1 : 0, r5)) {
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i9 << 3);
                        Zzx = ((352 - (iNumberOfLeadingZeros * 9)) >>> 6) + 8;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 6:
                    if (zzE(obj, i6, i, r16 == true ? 1 : 0, r5)) {
                        iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(i9 << 3);
                        Zzx = ((352 - (iNumberOfLeadingZeros2 * 9)) >>> 6) + 4;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 7:
                    if (zzE(obj, i6, i, r16 == true ? 1 : 0, r5)) {
                        iNumberOfLeadingZeros5 = Integer.numberOfLeadingZeros(i9 << 3);
                        Zzx = ((352 - (iNumberOfLeadingZeros5 * 9)) >>> 6) + 1;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 8:
                    if (zzE(obj, i6, i, r16 == true ? 1 : 0, r5)) {
                        int i15 = i9 << 3;
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zzjf) {
                            iNumberOfLeadingZeros6 = Integer.numberOfLeadingZeros(i15) * 9;
                            iZzb = ((zzjf) object).zzb();
                            iNumberOfLeadingZeros7 = Integer.numberOfLeadingZeros(iZzb);
                        } else {
                            iNumberOfLeadingZeros6 = Integer.numberOfLeadingZeros(i15) * 9;
                            iZzb = zzmm.zzb((String) object);
                            iNumberOfLeadingZeros7 = Integer.numberOfLeadingZeros(iZzb);
                        }
                        Zzx = ((352 - iNumberOfLeadingZeros6) >>> 6) + ((352 - (iNumberOfLeadingZeros7 * 9)) >>> 6) + iZzb;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 9:
                    if (zzE(obj, i6, i, r16 == true ? 1 : 0, r5)) {
                        Object object2 = unsafe.getObject(obj, j);
                        zzlr zzlrVarZzp = zzp(i6);
                        int i16 = zzls.zza;
                        iNumberOfLeadingZeros6 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iZzb = ((zzir) object2).zzq(zzlrVarZzp);
                        iNumberOfLeadingZeros7 = Integer.numberOfLeadingZeros(iZzb);
                        Zzx = ((352 - iNumberOfLeadingZeros6) >>> 6) + ((352 - (iNumberOfLeadingZeros7 * 9)) >>> 6) + iZzb;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 10:
                    if (zzE(obj, i6, i, r16 == true ? 1 : 0, r5)) {
                        zzjf zzjfVar = (zzjf) unsafe.getObject(obj, j);
                        iNumberOfLeadingZeros6 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iZzb = zzjfVar.zzb();
                        iNumberOfLeadingZeros7 = Integer.numberOfLeadingZeros(iZzb);
                        Zzx = ((352 - iNumberOfLeadingZeros6) >>> 6) + ((352 - (iNumberOfLeadingZeros7 * 9)) >>> 6) + iZzb;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 11:
                    if (zzE(obj, i6, i, r16 == true ? 1 : 0, r5)) {
                        int i17 = unsafe.getInt(obj, j);
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iNumberOfLeadingZeros9 = Integer.numberOfLeadingZeros(i17);
                        iZzp = (352 - iNumberOfLeadingZeros8) >>> 6;
                        i3 = 352 - (iNumberOfLeadingZeros9 * 9);
                        i2 = i3 >>> 6;
                        Zzx = iZzp + i2;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 12:
                    if (zzE(obj, i6, i, r16 == true ? 1 : 0, r5)) {
                        int i18 = unsafe.getInt(obj, j);
                        iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iNumberOfLeadingZeros4 = Long.numberOfLeadingZeros(i18);
                        iZzp = (352 - iNumberOfLeadingZeros3) >>> 6;
                        i3 = 640 - (iNumberOfLeadingZeros4 * 9);
                        i2 = i3 >>> 6;
                        Zzx = iZzp + i2;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 13:
                    if (zzE(obj, i6, i, r16 == true ? 1 : 0, r5)) {
                        iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(i9 << 3);
                        Zzx = ((352 - (iNumberOfLeadingZeros2 * 9)) >>> 6) + 4;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 14:
                    if (zzE(obj, i6, i, r16 == true ? 1 : 0, r5)) {
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i9 << 3);
                        Zzx = ((352 - (iNumberOfLeadingZeros * 9)) >>> 6) + 8;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 15:
                    if (zzE(obj, i6, i, r16 == true ? 1 : 0, r5)) {
                        int i19 = unsafe.getInt(obj, j);
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iNumberOfLeadingZeros9 = Integer.numberOfLeadingZeros((i19 >> 31) ^ (i19 + i19));
                        iZzp = (352 - iNumberOfLeadingZeros8) >>> 6;
                        i3 = 352 - (iNumberOfLeadingZeros9 * 9);
                        i2 = i3 >>> 6;
                        Zzx = iZzp + i2;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 16:
                    if (zzE(obj, i6, i, r16 == true ? 1 : 0, r5)) {
                        long j4 = unsafe.getLong(obj, j);
                        iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iNumberOfLeadingZeros4 = Long.numberOfLeadingZeros((j4 >> 63) ^ (j4 + j4));
                        iZzp = (352 - iNumberOfLeadingZeros3) >>> 6;
                        i3 = 640 - (iNumberOfLeadingZeros4 * 9);
                        i2 = i3 >>> 6;
                        Zzx = iZzp + i2;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 17:
                    if (zzE(obj, i6, i, r16 == true ? 1 : 0, r5)) {
                        Zzx = zzls.zzx(i9, (zzlh) unsafe.getObject(obj, j), zzp(i6));
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 18:
                    Zzx = zzls.zzw(i9, (List) unsafe.getObject(obj, j), z);
                    i7 += Zzx;
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 19:
                    Zzx = zzls.zzv(i9, (List) unsafe.getObject(obj, j), z);
                    i7 += Zzx;
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j);
                    int i20 = zzls.zza;
                    if (list.size() == 0) {
                        Zzo = z;
                    } else {
                        Zzo = zzls.zzo(list) + (list.size() * ((352 - (Integer.numberOfLeadingZeros(i9 << 3) * 9)) >>> 6));
                    }
                    i7 += Zzo;
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j);
                    int i21 = zzls.zza;
                    size = list2.size();
                    if (size == 0) {
                        Zzx = z;
                    } else {
                        iZzp = zzls.zzp(list2);
                        iNumberOfLeadingZeros10 = Integer.numberOfLeadingZeros(i9 << 3);
                        i2 = size * ((352 - (iNumberOfLeadingZeros10 * 9)) >>> 6);
                        Zzx = iZzp + i2;
                    }
                    i7 += Zzx;
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i22 = zzls.zza;
                    size = list3.size();
                    if (size == 0) {
                        Zzx = z;
                    } else {
                        iZzp = zzls.zzs(list3);
                        iNumberOfLeadingZeros10 = Integer.numberOfLeadingZeros(i9 << 3);
                        i2 = size * ((352 - (iNumberOfLeadingZeros10 * 9)) >>> 6);
                        Zzx = iZzp + i2;
                    }
                    i7 += Zzx;
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 23:
                    Zzx = zzls.zzw(i9, (List) unsafe.getObject(obj, j), z);
                    i7 += Zzx;
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 24:
                    Zzx = zzls.zzv(i9, (List) unsafe.getObject(obj, j), z);
                    i7 += Zzx;
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j);
                    int i23 = zzls.zza;
                    int size4 = list4.size();
                    if (size4 == 0) {
                        Zzx = z;
                    } else {
                        Zzx = size4 * (((352 - (Integer.numberOfLeadingZeros(i9 << 3) * 9)) >>> 6) + 1);
                    }
                    i7 += Zzx;
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 26:
                    ?? r0 = (List) unsafe.getObject(obj, j);
                    int i24 = zzls.zza;
                    int size5 = r0.size();
                    if (size5 == 0) {
                        Zzo = z;
                    } else {
                        boolean z2 = r0 instanceof zzkx;
                        int iNumberOfLeadingZeros15 = ((352 - (Integer.numberOfLeadingZeros(i9 << 3) * 9)) >>> 6) * size5;
                        if (z2) {
                            zzkx zzkxVar = (zzkx) r0;
                            Zzo = iNumberOfLeadingZeros15;
                            for (?? r3 = z; r3 < size5; r3++) {
                                Object objZza = zzkxVar.zza();
                                if (objZza instanceof zzjf) {
                                    iZzb3 = ((zzjf) objZza).zzb();
                                    iNumberOfLeadingZeros12 = Integer.numberOfLeadingZeros(iZzb3);
                                } else {
                                    iZzb3 = zzmm.zzb((String) objZza);
                                    iNumberOfLeadingZeros12 = Integer.numberOfLeadingZeros(iZzb3);
                                }
                                Zzo += ((352 - (iNumberOfLeadingZeros12 * 9)) >>> 6) + iZzb3;
                            }
                        } else {
                            Zzo = iNumberOfLeadingZeros15;
                            for (?? r6 = z; r6 < size5; r6++) {
                                Object obj2 = r0.get(r6);
                                if (obj2 instanceof zzjf) {
                                    iZzb2 = ((zzjf) obj2).zzb();
                                    iNumberOfLeadingZeros11 = Integer.numberOfLeadingZeros(iZzb2);
                                } else {
                                    iZzb2 = zzmm.zzb((String) obj2);
                                    iNumberOfLeadingZeros11 = Integer.numberOfLeadingZeros(iZzb2);
                                }
                                Zzo += ((352 - (iNumberOfLeadingZeros11 * 9)) >>> 6) + iZzb2;
                            }
                        }
                    }
                    i7 += Zzo;
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 27:
                    ?? r7 = (List) unsafe.getObject(obj, j);
                    zzlr zzlrVarZzp2 = zzp(i6);
                    int i25 = zzls.zza;
                    int size6 = r7.size();
                    if (size6 == 0) {
                        NumberOfLeadingZeros = z;
                    } else {
                        NumberOfLeadingZeros = ((352 - (Integer.numberOfLeadingZeros(i9 << 3) * 9)) >>> 6) * size6;
                        for (?? r8 = z; r8 < size6; r8++) {
                            int iZzq = ((zzir) r7.get(r8)).zzq(zzlrVarZzp2);
                            NumberOfLeadingZeros = (NumberOfLeadingZeros == true ? 1 : 0) + ((352 - (Integer.numberOfLeadingZeros(iZzq) * 9)) >>> 6) + iZzq;
                        }
                    }
                    i7 += NumberOfLeadingZeros;
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 28:
                    ?? r9 = (List) unsafe.getObject(obj, j);
                    int i26 = zzls.zza;
                    int size7 = r9.size();
                    if (size7 == 0) {
                        NumberOfLeadingZeros2 = z;
                    } else {
                        NumberOfLeadingZeros2 = size7 * ((352 - (Integer.numberOfLeadingZeros(i9 << 3) * 9)) >>> 6);
                        for (?? r10 = z; r10 < r9.size(); r10++) {
                            int iZzb4 = ((zzjf) r9.get(r10)).zzb();
                            NumberOfLeadingZeros2 += ((352 - (Integer.numberOfLeadingZeros(iZzb4) * 9)) >>> 6) + iZzb4;
                        }
                    }
                    i7 += NumberOfLeadingZeros2;
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 29:
                    List list5 = (List) unsafe.getObject(obj, j);
                    int i27 = zzls.zza;
                    size = list5.size();
                    if (size == 0) {
                        Zzx = z;
                    } else {
                        iZzp = zzls.zzt(list5);
                        iNumberOfLeadingZeros10 = Integer.numberOfLeadingZeros(i9 << 3);
                        i2 = size * ((352 - (iNumberOfLeadingZeros10 * 9)) >>> 6);
                        Zzx = iZzp + i2;
                    }
                    i7 += Zzx;
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 30:
                    List list6 = (List) unsafe.getObject(obj, j);
                    int i28 = zzls.zza;
                    size = list6.size();
                    if (size == 0) {
                        Zzx = z;
                    } else {
                        iZzp = zzls.zzr(list6);
                        iNumberOfLeadingZeros10 = Integer.numberOfLeadingZeros(i9 << 3);
                        i2 = size * ((352 - (iNumberOfLeadingZeros10 * 9)) >>> 6);
                        Zzx = iZzp + i2;
                    }
                    i7 += Zzx;
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 31:
                    Zzx = zzls.zzv(i9, (List) unsafe.getObject(obj, j), z);
                    i7 += Zzx;
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 32:
                    Zzx = zzls.zzw(i9, (List) unsafe.getObject(obj, j), z);
                    i7 += Zzx;
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 33:
                    List list7 = (List) unsafe.getObject(obj, j);
                    int i29 = zzls.zza;
                    size = list7.size();
                    if (size == 0) {
                        Zzx = z;
                    } else {
                        iZzp = zzls.zzu(list7);
                        iNumberOfLeadingZeros10 = Integer.numberOfLeadingZeros(i9 << 3);
                        i2 = size * ((352 - (iNumberOfLeadingZeros10 * 9)) >>> 6);
                        Zzx = iZzp + i2;
                    }
                    i7 += Zzx;
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 34:
                    List list8 = (List) unsafe.getObject(obj, j);
                    int i30 = zzls.zza;
                    size = list8.size();
                    if (size == 0) {
                        Zzx = z;
                    } else {
                        iZzp = zzls.zzq(list8);
                        iNumberOfLeadingZeros10 = Integer.numberOfLeadingZeros(i9 << 3);
                        i2 = size * ((352 - (iNumberOfLeadingZeros10 * 9)) >>> 6);
                        Zzx = iZzp + i2;
                    }
                    i7 += Zzx;
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 35:
                    List list9 = (List) unsafe.getObject(obj, j);
                    int i31 = zzls.zza;
                    size2 = list9.size() * 8;
                    if (size2 > 0) {
                        iNumberOfLeadingZeros13 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iNumberOfLeadingZeros14 = Integer.numberOfLeadingZeros(size2);
                        NumberOfLeadingZeros2 = ((352 - iNumberOfLeadingZeros13) >>> 6) + ((352 - (iNumberOfLeadingZeros14 * 9)) >>> 6) + size2;
                        i7 += NumberOfLeadingZeros2;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 36:
                    List list10 = (List) unsafe.getObject(obj, j);
                    int i32 = zzls.zza;
                    size2 = list10.size() * 4;
                    if (size2 > 0) {
                        iNumberOfLeadingZeros13 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iNumberOfLeadingZeros14 = Integer.numberOfLeadingZeros(size2);
                        NumberOfLeadingZeros2 = ((352 - iNumberOfLeadingZeros13) >>> 6) + ((352 - (iNumberOfLeadingZeros14 * 9)) >>> 6) + size2;
                        i7 += NumberOfLeadingZeros2;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 37:
                    size2 = zzls.zzo((List) unsafe.getObject(obj, j));
                    if (size2 > 0) {
                        iNumberOfLeadingZeros13 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iNumberOfLeadingZeros14 = Integer.numberOfLeadingZeros(size2);
                        NumberOfLeadingZeros2 = ((352 - iNumberOfLeadingZeros13) >>> 6) + ((352 - (iNumberOfLeadingZeros14 * 9)) >>> 6) + size2;
                        i7 += NumberOfLeadingZeros2;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 38:
                    size2 = zzls.zzp((List) unsafe.getObject(obj, j));
                    if (size2 > 0) {
                        iNumberOfLeadingZeros13 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iNumberOfLeadingZeros14 = Integer.numberOfLeadingZeros(size2);
                        NumberOfLeadingZeros2 = ((352 - iNumberOfLeadingZeros13) >>> 6) + ((352 - (iNumberOfLeadingZeros14 * 9)) >>> 6) + size2;
                        i7 += NumberOfLeadingZeros2;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 39:
                    size2 = zzls.zzs((List) unsafe.getObject(obj, j));
                    if (size2 > 0) {
                        iNumberOfLeadingZeros13 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iNumberOfLeadingZeros14 = Integer.numberOfLeadingZeros(size2);
                        NumberOfLeadingZeros2 = ((352 - iNumberOfLeadingZeros13) >>> 6) + ((352 - (iNumberOfLeadingZeros14 * 9)) >>> 6) + size2;
                        i7 += NumberOfLeadingZeros2;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 40:
                    List list11 = (List) unsafe.getObject(obj, j);
                    int i33 = zzls.zza;
                    size2 = list11.size() * 8;
                    if (size2 > 0) {
                        iNumberOfLeadingZeros13 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iNumberOfLeadingZeros14 = Integer.numberOfLeadingZeros(size2);
                        NumberOfLeadingZeros2 = ((352 - iNumberOfLeadingZeros13) >>> 6) + ((352 - (iNumberOfLeadingZeros14 * 9)) >>> 6) + size2;
                        i7 += NumberOfLeadingZeros2;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 41:
                    List list12 = (List) unsafe.getObject(obj, j);
                    int i34 = zzls.zza;
                    size2 = list12.size() * 4;
                    if (size2 > 0) {
                        iNumberOfLeadingZeros13 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iNumberOfLeadingZeros14 = Integer.numberOfLeadingZeros(size2);
                        NumberOfLeadingZeros2 = ((352 - iNumberOfLeadingZeros13) >>> 6) + ((352 - (iNumberOfLeadingZeros14 * 9)) >>> 6) + size2;
                        i7 += NumberOfLeadingZeros2;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 42:
                    List list13 = (List) unsafe.getObject(obj, j);
                    int i35 = zzls.zza;
                    size2 = list13.size();
                    if (size2 > 0) {
                        iNumberOfLeadingZeros13 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iNumberOfLeadingZeros14 = Integer.numberOfLeadingZeros(size2);
                        NumberOfLeadingZeros2 = ((352 - iNumberOfLeadingZeros13) >>> 6) + ((352 - (iNumberOfLeadingZeros14 * 9)) >>> 6) + size2;
                        i7 += NumberOfLeadingZeros2;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 43:
                    size2 = zzls.zzt((List) unsafe.getObject(obj, j));
                    if (size2 > 0) {
                        iNumberOfLeadingZeros13 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iNumberOfLeadingZeros14 = Integer.numberOfLeadingZeros(size2);
                        NumberOfLeadingZeros2 = ((352 - iNumberOfLeadingZeros13) >>> 6) + ((352 - (iNumberOfLeadingZeros14 * 9)) >>> 6) + size2;
                        i7 += NumberOfLeadingZeros2;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 44:
                    size2 = zzls.zzr((List) unsafe.getObject(obj, j));
                    if (size2 > 0) {
                        iNumberOfLeadingZeros13 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iNumberOfLeadingZeros14 = Integer.numberOfLeadingZeros(size2);
                        NumberOfLeadingZeros2 = ((352 - iNumberOfLeadingZeros13) >>> 6) + ((352 - (iNumberOfLeadingZeros14 * 9)) >>> 6) + size2;
                        i7 += NumberOfLeadingZeros2;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 45:
                    List list14 = (List) unsafe.getObject(obj, j);
                    int i36 = zzls.zza;
                    size2 = list14.size() * 4;
                    if (size2 > 0) {
                        iNumberOfLeadingZeros13 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iNumberOfLeadingZeros14 = Integer.numberOfLeadingZeros(size2);
                        NumberOfLeadingZeros2 = ((352 - iNumberOfLeadingZeros13) >>> 6) + ((352 - (iNumberOfLeadingZeros14 * 9)) >>> 6) + size2;
                        i7 += NumberOfLeadingZeros2;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 46:
                    List list15 = (List) unsafe.getObject(obj, j);
                    int i37 = zzls.zza;
                    size2 = list15.size() * 8;
                    if (size2 > 0) {
                        iNumberOfLeadingZeros13 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iNumberOfLeadingZeros14 = Integer.numberOfLeadingZeros(size2);
                        NumberOfLeadingZeros2 = ((352 - iNumberOfLeadingZeros13) >>> 6) + ((352 - (iNumberOfLeadingZeros14 * 9)) >>> 6) + size2;
                        i7 += NumberOfLeadingZeros2;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 47:
                    size2 = zzls.zzu((List) unsafe.getObject(obj, j));
                    if (size2 > 0) {
                        iNumberOfLeadingZeros13 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iNumberOfLeadingZeros14 = Integer.numberOfLeadingZeros(size2);
                        NumberOfLeadingZeros2 = ((352 - iNumberOfLeadingZeros13) >>> 6) + ((352 - (iNumberOfLeadingZeros14 * 9)) >>> 6) + size2;
                        i7 += NumberOfLeadingZeros2;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 48:
                    size2 = zzls.zzq((List) unsafe.getObject(obj, j));
                    if (size2 > 0) {
                        iNumberOfLeadingZeros13 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iNumberOfLeadingZeros14 = Integer.numberOfLeadingZeros(size2);
                        NumberOfLeadingZeros2 = ((352 - iNumberOfLeadingZeros13) >>> 6) + ((352 - (iNumberOfLeadingZeros14 * 9)) >>> 6) + size2;
                        i7 += NumberOfLeadingZeros2;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 49:
                    ?? r11 = (List) unsafe.getObject(obj, j);
                    zzlr zzlrVarZzp3 = zzp(i6);
                    int i38 = zzls.zza;
                    int size8 = r11.size();
                    if (size8 == 0) {
                        r4 = z;
                    } else {
                        boolean z3 = z;
                        r4 = z3;
                        ?? r12 = z3;
                        while (r12 < size8) {
                            int iZzx2 = zzls.zzx(i9, (zzlh) r11.get(r12), zzlrVarZzp3);
                            r12++;
                            r4 = (r4 == true ? 1 : 0) + iZzx2;
                        }
                    }
                    i7 += r4;
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 50:
                    zzlc zzlcVar = (zzlc) unsafe.getObject(obj, j);
                    if (zzlcVar.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = zzlcVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                case 51:
                    if (zzH(obj, i9, i6)) {
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i9 << 3);
                        Zzx = ((352 - (iNumberOfLeadingZeros * 9)) >>> 6) + 8;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 52:
                    if (zzH(obj, i9, i6)) {
                        iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(i9 << 3);
                        Zzx = ((352 - (iNumberOfLeadingZeros2 * 9)) >>> 6) + 4;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 53:
                    if (zzH(obj, i9, i6)) {
                        long jZzC = zzC(obj, j);
                        iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iNumberOfLeadingZeros4 = Long.numberOfLeadingZeros(jZzC);
                        iZzp = (352 - iNumberOfLeadingZeros3) >>> 6;
                        i3 = 640 - (iNumberOfLeadingZeros4 * 9);
                        i2 = i3 >>> 6;
                        Zzx = iZzp + i2;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 54:
                    if (zzH(obj, i9, i6)) {
                        long jZzC2 = zzC(obj, j);
                        iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iNumberOfLeadingZeros4 = Long.numberOfLeadingZeros(jZzC2);
                        iZzp = (352 - iNumberOfLeadingZeros3) >>> 6;
                        i3 = 640 - (iNumberOfLeadingZeros4 * 9);
                        i2 = i3 >>> 6;
                        Zzx = iZzp + i2;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 55:
                    if (zzH(obj, i9, i6)) {
                        int iZzB = zzB(obj, j);
                        iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iNumberOfLeadingZeros4 = Long.numberOfLeadingZeros(iZzB);
                        iZzp = (352 - iNumberOfLeadingZeros3) >>> 6;
                        i3 = 640 - (iNumberOfLeadingZeros4 * 9);
                        i2 = i3 >>> 6;
                        Zzx = iZzp + i2;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 56:
                    if (zzH(obj, i9, i6)) {
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i9 << 3);
                        Zzx = ((352 - (iNumberOfLeadingZeros * 9)) >>> 6) + 8;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 57:
                    if (zzH(obj, i9, i6)) {
                        iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(i9 << 3);
                        Zzx = ((352 - (iNumberOfLeadingZeros2 * 9)) >>> 6) + 4;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 58:
                    if (zzH(obj, i9, i6)) {
                        iNumberOfLeadingZeros5 = Integer.numberOfLeadingZeros(i9 << 3);
                        Zzx = ((352 - (iNumberOfLeadingZeros5 * 9)) >>> 6) + 1;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 59:
                    if (zzH(obj, i9, i6)) {
                        int i39 = i9 << 3;
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof zzjf) {
                            iNumberOfLeadingZeros6 = Integer.numberOfLeadingZeros(i39) * 9;
                            iZzb = ((zzjf) object3).zzb();
                            iNumberOfLeadingZeros7 = Integer.numberOfLeadingZeros(iZzb);
                        } else {
                            iNumberOfLeadingZeros6 = Integer.numberOfLeadingZeros(i39) * 9;
                            iZzb = zzmm.zzb((String) object3);
                            iNumberOfLeadingZeros7 = Integer.numberOfLeadingZeros(iZzb);
                        }
                        Zzx = ((352 - iNumberOfLeadingZeros6) >>> 6) + ((352 - (iNumberOfLeadingZeros7 * 9)) >>> 6) + iZzb;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 60:
                    if (zzH(obj, i9, i6)) {
                        Object object4 = unsafe.getObject(obj, j);
                        zzlr zzlrVarZzp4 = zzp(i6);
                        int i40 = zzls.zza;
                        iNumberOfLeadingZeros6 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iZzb = ((zzir) object4).zzq(zzlrVarZzp4);
                        iNumberOfLeadingZeros7 = Integer.numberOfLeadingZeros(iZzb);
                        Zzx = ((352 - iNumberOfLeadingZeros6) >>> 6) + ((352 - (iNumberOfLeadingZeros7 * 9)) >>> 6) + iZzb;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 61:
                    if (zzH(obj, i9, i6)) {
                        zzjf zzjfVar2 = (zzjf) unsafe.getObject(obj, j);
                        iNumberOfLeadingZeros6 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iZzb = zzjfVar2.zzb();
                        iNumberOfLeadingZeros7 = Integer.numberOfLeadingZeros(iZzb);
                        Zzx = ((352 - iNumberOfLeadingZeros6) >>> 6) + ((352 - (iNumberOfLeadingZeros7 * 9)) >>> 6) + iZzb;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 62:
                    if (zzH(obj, i9, i6)) {
                        int iZzB2 = zzB(obj, j);
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iNumberOfLeadingZeros9 = Integer.numberOfLeadingZeros(iZzB2);
                        iZzp = (352 - iNumberOfLeadingZeros8) >>> 6;
                        i3 = 352 - (iNumberOfLeadingZeros9 * 9);
                        i2 = i3 >>> 6;
                        Zzx = iZzp + i2;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 63:
                    if (zzH(obj, i9, i6)) {
                        int iZzB3 = zzB(obj, j);
                        iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iNumberOfLeadingZeros4 = Long.numberOfLeadingZeros(iZzB3);
                        iZzp = (352 - iNumberOfLeadingZeros3) >>> 6;
                        i3 = 640 - (iNumberOfLeadingZeros4 * 9);
                        i2 = i3 >>> 6;
                        Zzx = iZzp + i2;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 64:
                    if (zzH(obj, i9, i6)) {
                        iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(i9 << 3);
                        Zzx = ((352 - (iNumberOfLeadingZeros2 * 9)) >>> 6) + 4;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 65:
                    if (zzH(obj, i9, i6)) {
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i9 << 3);
                        Zzx = ((352 - (iNumberOfLeadingZeros * 9)) >>> 6) + 8;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 66:
                    if (zzH(obj, i9, i6)) {
                        int iZzB4 = zzB(obj, j);
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iNumberOfLeadingZeros9 = Integer.numberOfLeadingZeros((iZzB4 >> 31) ^ (iZzB4 + iZzB4));
                        iZzp = (352 - iNumberOfLeadingZeros8) >>> 6;
                        i3 = 352 - (iNumberOfLeadingZeros9 * 9);
                        i2 = i3 >>> 6;
                        Zzx = iZzp + i2;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 67:
                    if (zzH(obj, i9, i6)) {
                        long jZzC3 = zzC(obj, j);
                        iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i9 << 3) * 9;
                        iNumberOfLeadingZeros4 = Long.numberOfLeadingZeros((jZzC3 >> 63) ^ (jZzC3 + jZzC3));
                        iZzp = (352 - iNumberOfLeadingZeros3) >>> 6;
                        i3 = 640 - (iNumberOfLeadingZeros4 * 9);
                        i2 = i3 >>> 6;
                        Zzx = iZzp + i2;
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                case 68:
                    if (zzH(obj, i9, i6)) {
                        Zzx = zzls.zzx(i9, (zzlh) unsafe.getObject(obj, j), zzp(i6));
                        i7 += Zzx;
                    }
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
                default:
                    i6 += 3;
                    i5 = i;
                    r1 = r16;
                    i4 = 1048575;
                    z = false;
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    @Override // com.google.android.gms.internal.dtdi.zzlr
    public final void zzf(Object obj, zzjm zzjmVar) throws IOException {
        Map.Entry entry;
        int i;
        int i2;
        int i3;
        int[] iArr;
        if (this.zzh) {
            zzjx zzjxVar = ((zzkd) obj).zzb;
            if (zzjxVar.zza.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) zzjxVar.zzc().next();
            }
        } else {
            entry = null;
        }
        int[] iArr2 = this.zzc;
        Unsafe unsafe = zzb;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i7 < iArr2.length) {
            int iZzx = zzx(i7);
            int i8 = iArr2[i7];
            int i9 = (iZzx >>> 20) & 255;
            if (i9 <= 17) {
                int i10 = iArr2[i7 + 2];
                int i11 = i10 & i4;
                if (i11 != i5) {
                    i6 = i11 == i4 ? 0 : unsafe.getInt(obj, i11);
                    i5 = i11;
                }
                i = i5;
                i2 = i6;
                i3 = 1 << (i10 >>> 20);
            } else {
                i = i5;
                i2 = i6;
                i3 = 0;
            }
            if (entry != null) {
                throw null;
            }
            long j = iZzx & i4;
            switch (i9) {
                case 0:
                    iArr = iArr2;
                    if (zzE(obj, i7, i, i2, i3)) {
                        zzjmVar.zzf(i8, zzmh.zzj(obj, j));
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    iArr2 = iArr;
                    i4 = 1048575;
                    break;
                case 1:
                    iArr = iArr2;
                    if (zzE(obj, i7, i, i2, i3)) {
                        zzjmVar.zze(i8, zzmh.zzh(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    iArr2 = iArr;
                    i4 = 1048575;
                    break;
                case 2:
                    iArr = iArr2;
                    if (zzE(obj, i7, i, i2, i3)) {
                        zzjmVar.zzc(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    iArr2 = iArr;
                    i4 = 1048575;
                    break;
                case 3:
                    iArr = iArr2;
                    if (zzE(obj, i7, i, i2, i3)) {
                        zzjmVar.zzh(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    iArr2 = iArr;
                    i4 = 1048575;
                    break;
                case 4:
                    iArr = iArr2;
                    if (zzE(obj, i7, i, i2, i3)) {
                        zzjmVar.zzi(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    iArr2 = iArr;
                    i4 = 1048575;
                    break;
                case 5:
                    iArr = iArr2;
                    if (zzE(obj, i7, i, i2, i3)) {
                        zzjmVar.zzj(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    iArr2 = iArr;
                    i4 = 1048575;
                    break;
                case 6:
                    iArr = iArr2;
                    if (zzE(obj, i7, i, i2, i3)) {
                        zzjmVar.zzk(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    iArr2 = iArr;
                    i4 = 1048575;
                    break;
                case 7:
                    iArr = iArr2;
                    if (zzE(obj, i7, i, i2, i3)) {
                        zzjmVar.zzl(i8, zzmh.zzf(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    iArr2 = iArr;
                    i4 = 1048575;
                    break;
                case 8:
                    iArr = iArr2;
                    if (zzE(obj, i7, i, i2, i3)) {
                        zzM(i8, unsafe.getObject(obj, j), zzjmVar);
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    iArr2 = iArr;
                    i4 = 1048575;
                    break;
                case 9:
                    iArr = iArr2;
                    if (zzE(obj, i7, i, i2, i3)) {
                        zzjmVar.zzr(i8, unsafe.getObject(obj, j), zzp(i7));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    iArr2 = iArr;
                    i4 = 1048575;
                    break;
                case 10:
                    iArr = iArr2;
                    if (zzE(obj, i7, i, i2, i3)) {
                        zzjmVar.zzn(i8, (zzjf) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    iArr2 = iArr;
                    i4 = 1048575;
                    break;
                case 11:
                    iArr = iArr2;
                    if (zzE(obj, i7, i, i2, i3)) {
                        zzjmVar.zzo(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    iArr2 = iArr;
                    i4 = 1048575;
                    break;
                case 12:
                    iArr = iArr2;
                    if (zzE(obj, i7, i, i2, i3)) {
                        zzjmVar.zzg(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    iArr2 = iArr;
                    i4 = 1048575;
                    break;
                case 13:
                    iArr = iArr2;
                    if (zzE(obj, i7, i, i2, i3)) {
                        zzjmVar.zzb(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    iArr2 = iArr;
                    i4 = 1048575;
                    break;
                case 14:
                    iArr = iArr2;
                    if (zzE(obj, i7, i, i2, i3)) {
                        zzjmVar.zzd(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    iArr2 = iArr;
                    i4 = 1048575;
                    break;
                case 15:
                    iArr = iArr2;
                    if (zzE(obj, i7, i, i2, i3)) {
                        zzjmVar.zzp(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    iArr2 = iArr;
                    i4 = 1048575;
                    break;
                case 16:
                    iArr = iArr2;
                    if (zzE(obj, i7, i, i2, i3)) {
                        zzjmVar.zzq(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    iArr2 = iArr;
                    i4 = 1048575;
                    break;
                case 17:
                    iArr = iArr2;
                    if (zzE(obj, i7, i, i2, i3)) {
                        zzjmVar.zzs(i8, unsafe.getObject(obj, j), zzp(i7));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    iArr2 = iArr;
                    i4 = 1048575;
                    break;
                case 18:
                    zzls.zza(iArr2[i7], (List) unsafe.getObject(obj, j), zzjmVar, false);
                    break;
                case 19:
                    zzls.zzb(iArr2[i7], (List) unsafe.getObject(obj, j), zzjmVar, false);
                    break;
                case 20:
                    zzls.zzc(iArr2[i7], (List) unsafe.getObject(obj, j), zzjmVar, false);
                    break;
                case 21:
                    zzls.zzd(iArr2[i7], (List) unsafe.getObject(obj, j), zzjmVar, false);
                    break;
                case 22:
                    zzls.zzh(iArr2[i7], (List) unsafe.getObject(obj, j), zzjmVar, false);
                    break;
                case 23:
                    zzls.zzf(iArr2[i7], (List) unsafe.getObject(obj, j), zzjmVar, false);
                    break;
                case 24:
                    zzls.zzk(iArr2[i7], (List) unsafe.getObject(obj, j), zzjmVar, false);
                    break;
                case 25:
                    zzls.zzn(iArr2[i7], (List) unsafe.getObject(obj, j), zzjmVar, false);
                    break;
                case 26:
                    int i12 = iArr2[i7];
                    List list = (List) unsafe.getObject(obj, j);
                    int i13 = zzls.zza;
                    if (list != null && !list.isEmpty()) {
                        zzjmVar.zzF(i12, list);
                    }
                    break;
                case 27:
                    int i14 = iArr2[i7];
                    List list2 = (List) unsafe.getObject(obj, j);
                    zzlr zzlrVarZzp = zzp(i7);
                    int i15 = zzls.zza;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i16 = 0; i16 < list2.size(); i16++) {
                            zzjmVar.zzr(i14, list2.get(i16), zzlrVarZzp);
                        }
                    }
                    break;
                case 28:
                    int i17 = iArr2[i7];
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i18 = zzls.zza;
                    if (list3 != null && !list3.isEmpty()) {
                        zzjmVar.zzG(i17, list3);
                    }
                    break;
                case 29:
                    zzls.zzi(iArr2[i7], (List) unsafe.getObject(obj, j), zzjmVar, false);
                    break;
                case 30:
                    zzls.zzm(iArr2[i7], (List) unsafe.getObject(obj, j), zzjmVar, false);
                    break;
                case 31:
                    zzls.zzl(iArr2[i7], (List) unsafe.getObject(obj, j), zzjmVar, false);
                    break;
                case 32:
                    zzls.zzg(iArr2[i7], (List) unsafe.getObject(obj, j), zzjmVar, false);
                    break;
                case 33:
                    zzls.zzj(iArr2[i7], (List) unsafe.getObject(obj, j), zzjmVar, false);
                    break;
                case 34:
                    zzls.zze(iArr2[i7], (List) unsafe.getObject(obj, j), zzjmVar, false);
                    break;
                case 35:
                    zzls.zza(iArr2[i7], (List) unsafe.getObject(obj, j), zzjmVar, true);
                    break;
                case 36:
                    zzls.zzb(iArr2[i7], (List) unsafe.getObject(obj, j), zzjmVar, true);
                    break;
                case 37:
                    zzls.zzc(iArr2[i7], (List) unsafe.getObject(obj, j), zzjmVar, true);
                    break;
                case 38:
                    zzls.zzd(iArr2[i7], (List) unsafe.getObject(obj, j), zzjmVar, true);
                    break;
                case 39:
                    zzls.zzh(iArr2[i7], (List) unsafe.getObject(obj, j), zzjmVar, true);
                    break;
                case 40:
                    zzls.zzf(iArr2[i7], (List) unsafe.getObject(obj, j), zzjmVar, true);
                    break;
                case 41:
                    zzls.zzk(iArr2[i7], (List) unsafe.getObject(obj, j), zzjmVar, true);
                    break;
                case 42:
                    zzls.zzn(iArr2[i7], (List) unsafe.getObject(obj, j), zzjmVar, true);
                    break;
                case 43:
                    zzls.zzi(iArr2[i7], (List) unsafe.getObject(obj, j), zzjmVar, true);
                    break;
                case 44:
                    zzls.zzm(iArr2[i7], (List) unsafe.getObject(obj, j), zzjmVar, true);
                    break;
                case 45:
                    zzls.zzl(iArr2[i7], (List) unsafe.getObject(obj, j), zzjmVar, true);
                    break;
                case 46:
                    zzls.zzg(iArr2[i7], (List) unsafe.getObject(obj, j), zzjmVar, true);
                    break;
                case 47:
                    zzls.zzj(iArr2[i7], (List) unsafe.getObject(obj, j), zzjmVar, true);
                    break;
                case 48:
                    zzls.zze(iArr2[i7], (List) unsafe.getObject(obj, j), zzjmVar, true);
                    break;
                case 49:
                    int i19 = iArr2[i7];
                    List list4 = (List) unsafe.getObject(obj, j);
                    zzlr zzlrVarZzp2 = zzp(i7);
                    int i20 = zzls.zza;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i21 = 0; i21 < list4.size(); i21++) {
                            zzjmVar.zzs(i19, list4.get(i21), zzlrVarZzp2);
                        }
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        throw null;
                    }
                    break;
                case 51:
                    if (zzH(obj, i8, i7)) {
                        zzjmVar.zzf(i8, ((Double) zzmh.zzl(obj, j)).doubleValue());
                    }
                    break;
                case 52:
                    if (zzH(obj, i8, i7)) {
                        zzjmVar.zze(i8, ((Float) zzmh.zzl(obj, j)).floatValue());
                    }
                    break;
                case 53:
                    if (zzH(obj, i8, i7)) {
                        zzjmVar.zzc(i8, zzC(obj, j));
                    }
                    break;
                case 54:
                    if (zzH(obj, i8, i7)) {
                        zzjmVar.zzh(i8, zzC(obj, j));
                    }
                    break;
                case 55:
                    if (zzH(obj, i8, i7)) {
                        zzjmVar.zzi(i8, zzB(obj, j));
                    }
                    break;
                case 56:
                    if (zzH(obj, i8, i7)) {
                        zzjmVar.zzj(i8, zzC(obj, j));
                    }
                    break;
                case 57:
                    if (zzH(obj, i8, i7)) {
                        zzjmVar.zzk(i8, zzB(obj, j));
                    }
                    break;
                case 58:
                    if (zzH(obj, i8, i7)) {
                        zzjmVar.zzl(i8, ((Boolean) zzmh.zzl(obj, j)).booleanValue());
                    }
                    break;
                case 59:
                    if (zzH(obj, i8, i7)) {
                        zzM(i8, unsafe.getObject(obj, j), zzjmVar);
                    }
                    break;
                case 60:
                    if (zzH(obj, i8, i7)) {
                        zzjmVar.zzr(i8, unsafe.getObject(obj, j), zzp(i7));
                    }
                    break;
                case 61:
                    if (zzH(obj, i8, i7)) {
                        zzjmVar.zzn(i8, (zzjf) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (zzH(obj, i8, i7)) {
                        zzjmVar.zzo(i8, zzB(obj, j));
                    }
                    break;
                case 63:
                    if (zzH(obj, i8, i7)) {
                        zzjmVar.zzg(i8, zzB(obj, j));
                    }
                    break;
                case 64:
                    if (zzH(obj, i8, i7)) {
                        zzjmVar.zzb(i8, zzB(obj, j));
                    }
                    break;
                case 65:
                    if (zzH(obj, i8, i7)) {
                        zzjmVar.zzd(i8, zzC(obj, j));
                    }
                    break;
                case 66:
                    if (zzH(obj, i8, i7)) {
                        zzjmVar.zzp(i8, zzB(obj, j));
                    }
                    break;
                case 67:
                    if (zzH(obj, i8, i7)) {
                        zzjmVar.zzq(i8, zzC(obj, j));
                    }
                    break;
                case 68:
                    if (zzH(obj, i8, i7)) {
                        zzjmVar.zzs(i8, unsafe.getObject(obj, j), zzp(i7));
                    }
                    break;
            }
            iArr = iArr2;
            i7 += 3;
            i5 = i;
            i6 = i2;
            iArr2 = iArr;
            i4 = 1048575;
        }
        if (entry != null) {
            throw null;
        }
        ((zzkg) obj).zzc.zzg(zzjmVar);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x027c  */
    /* JADX WARN: Code duplicated, block: B:108:0x029e  */
    /* JADX WARN: Code duplicated, block: B:115:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:117:0x0304  */
    /* JADX WARN: Code duplicated, block: B:118:0x0307  */
    /* JADX WARN: Code duplicated, block: B:125:0x0343  */
    /* JADX WARN: Code duplicated, block: B:126:0x0345  */
    /* JADX WARN: Code duplicated, block: B:159:0x0434  */
    /* JADX WARN: Code duplicated, block: B:161:0x043a  */
    /* JADX WARN: Code duplicated, block: B:162:0x043d  */
    /* JADX WARN: Code duplicated, block: B:170:0x0486  */
    /* JADX WARN: Code duplicated, block: B:173:0x0498  */
    /* JADX WARN: Code duplicated, block: B:175:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:176:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:178:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:180:0x04d3 A[LOOP:3: B:179:0x04d1->B:180:0x04d3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:182:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:185:0x04fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:186:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:188:0x0516  */
    /* JADX WARN: Code duplicated, block: B:190:0x0520 A[LOOP:4: B:187:0x0514->B:190:0x0520, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:192:0x0537  */
    /* JADX WARN: Code duplicated, block: B:193:0x0543  */
    /* JADX WARN: Code duplicated, block: B:195:0x0548  */
    /* JADX WARN: Code duplicated, block: B:197:0x0556 A[LOOP:5: B:196:0x0554->B:197:0x0556, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:202:0x0571 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:203:0x0573  */
    /* JADX WARN: Code duplicated, block: B:205:0x058a  */
    /* JADX WARN: Code duplicated, block: B:207:0x0592 A[LOOP:6: B:204:0x0588->B:207:0x0592, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:209:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:210:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:212:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:213:0x05c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:214:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:217:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:219:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:221:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:223:0x0604 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:224:0x0606  */
    /* JADX WARN: Code duplicated, block: B:226:0x0610  */
    /* JADX WARN: Code duplicated, block: B:229:0x061b  */
    /* JADX WARN: Code duplicated, block: B:230:0x0623  */
    /* JADX WARN: Code duplicated, block: B:233:0x0631  */
    /* JADX WARN: Code duplicated, block: B:236:0x0649  */
    /* JADX WARN: Code duplicated, block: B:239:0x0659  */
    /* JADX WARN: Code duplicated, block: B:241:0x0666  */
    /* JADX WARN: Code duplicated, block: B:243:0x0671  */
    /* JADX WARN: Code duplicated, block: B:245:0x067c  */
    /* JADX WARN: Code duplicated, block: B:246:0x0682  */
    /* JADX WARN: Code duplicated, block: B:249:0x068c  */
    /* JADX WARN: Code duplicated, block: B:251:0x0694  */
    /* JADX WARN: Code duplicated, block: B:256:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:258:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:259:0x06de A[PHI: r8 r9 r10 r14 r35
      0x06de: PHI (r8v94 int) = (r8v90 int), (r8v96 int) binds: [B:257:0x06bb, B:242:0x066f] A[DONT_GENERATE, DONT_INLINE]
      0x06de: PHI (r9v61 int) = (r9v58 int), (r9v62 int) binds: [B:257:0x06bb, B:242:0x066f] A[DONT_GENERATE, DONT_INLINE]
      0x06de: PHI (r10v60 com.google.android.gms.internal.dtdi.zziv) = (r10v57 com.google.android.gms.internal.dtdi.zziv), (r10v62 com.google.android.gms.internal.dtdi.zziv) binds: [B:257:0x06bb, B:242:0x066f] A[DONT_GENERATE, DONT_INLINE]
      0x06de: PHI (r14v24 int) = (r14v22 int), (r14v25 int) binds: [B:257:0x06bb, B:242:0x066f] A[DONT_GENERATE, DONT_INLINE]
      0x06de: PHI (r35v15 sun.misc.Unsafe) = (r35v14 sun.misc.Unsafe), (r35v16 sun.misc.Unsafe) binds: [B:257:0x06bb, B:242:0x066f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:260:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:262:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:264:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:266:0x070a  */
    /* JADX WARN: Code duplicated, block: B:267:0x0710  */
    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:270:0x071f  */
    /* JADX WARN: Code duplicated, block: B:272:0x0727  */
    /* JADX WARN: Code duplicated, block: B:276:0x073f  */
    /* JADX WARN: Code duplicated, block: B:278:0x074c  */
    /* JADX WARN: Code duplicated, block: B:279:0x0750  */
    /* JADX WARN: Code duplicated, block: B:281:0x0758  */
    /* JADX WARN: Code duplicated, block: B:284:0x0765  */
    /* JADX WARN: Code duplicated, block: B:286:0x076d  */
    /* JADX WARN: Code duplicated, block: B:291:0x0782  */
    /* JADX WARN: Code duplicated, block: B:297:0x07a3  */
    /* JADX WARN: Code duplicated, block: B:299:0x07ab  */
    /* JADX WARN: Code duplicated, block: B:301:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:303:0x07c6  */
    /* JADX WARN: Code duplicated, block: B:305:0x07d0  */
    /* JADX WARN: Code duplicated, block: B:306:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:312:0x07e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:313:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:315:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:316:0x07f4  */
    /* JADX WARN: Code duplicated, block: B:319:0x07fb  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:321:0x0803  */
    /* JADX WARN: Code duplicated, block: B:323:0x080d  */
    /* JADX WARN: Code duplicated, block: B:324:0x080f  */
    /* JADX WARN: Code duplicated, block: B:326:0x0815  */
    /* JADX WARN: Code duplicated, block: B:328:0x0822  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:330:0x083b A[LOOP:14: B:329:0x0839->B:330:0x083b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:335:0x084e  */
    /* JADX WARN: Code duplicated, block: B:337:0x0851  */
    /* JADX WARN: Code duplicated, block: B:339:0x0860  */
    /* JADX WARN: Code duplicated, block: B:341:0x0868 A[LOOP:15: B:338:0x085e->B:341:0x0868, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:344:0x0883  */
    /* JADX WARN: Code duplicated, block: B:346:0x0890  */
    /* JADX WARN: Code duplicated, block: B:348:0x08a9 A[LOOP:16: B:347:0x08a7->B:348:0x08a9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:354:0x08c2  */
    /* JADX WARN: Code duplicated, block: B:356:0x08c7  */
    /* JADX WARN: Code duplicated, block: B:358:0x08d6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:360:0x08de A[LOOP:17: B:357:0x08d4->B:360:0x08de, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:361:0x08e8  */
    /* JADX WARN: Code duplicated, block: B:363:0x08f6  */
    /* JADX WARN: Code duplicated, block: B:366:0x0901 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:367:0x0903  */
    /* JADX WARN: Code duplicated, block: B:368:0x0916 A[PHI: r1 r4 r5 r6 r12 r21 r35
      0x0916: PHI (r1v114 int) = (r1v111 int), (r1v117 int) binds: [B:366:0x0901, B:355:0x08c5] A[DONT_GENERATE, DONT_INLINE]
      0x0916: PHI (r4v75 com.google.android.gms.internal.dtdi.zziv) = (r4v73 com.google.android.gms.internal.dtdi.zziv), (r4v77 com.google.android.gms.internal.dtdi.zziv) binds: [B:366:0x0901, B:355:0x08c5] A[DONT_GENERATE, DONT_INLINE]
      0x0916: PHI (r5v71 int) = (r5v69 int), (r5v73 int) binds: [B:366:0x0901, B:355:0x08c5] A[DONT_GENERATE, DONT_INLINE]
      0x0916: PHI (r6v52 int) = (r6v50 int), (r6v54 int) binds: [B:366:0x0901, B:355:0x08c5] A[DONT_GENERATE, DONT_INLINE]
      0x0916: PHI (r12v22 int) = (r12v21 int), (r12v24 int) binds: [B:366:0x0901, B:355:0x08c5] A[DONT_GENERATE, DONT_INLINE]
      0x0916: PHI (r21v8 int) = (r21v7 int), (r21v10 int) binds: [B:366:0x0901, B:355:0x08c5] A[DONT_GENERATE, DONT_INLINE]
      0x0916: PHI (r35v4 sun.misc.Unsafe) = (r35v3 sun.misc.Unsafe), (r35v6 sun.misc.Unsafe) binds: [B:366:0x0901, B:355:0x08c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:369:0x0919  */
    /* JADX WARN: Code duplicated, block: B:371:0x0926  */
    /* JADX WARN: Code duplicated, block: B:373:0x0934 A[LOOP:18: B:372:0x0932->B:373:0x0934, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:378:0x0948 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:379:0x094a  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:381:0x0959  */
    /* JADX WARN: Code duplicated, block: B:383:0x0961 A[LOOP:19: B:380:0x0957->B:383:0x0961, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:384:0x096b  */
    /* JADX WARN: Code duplicated, block: B:386:0x0978  */
    /* JADX WARN: Code duplicated, block: B:388:0x0991 A[LOOP:20: B:387:0x098f->B:388:0x0991, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:393:0x09a9  */
    /* JADX WARN: Code duplicated, block: B:395:0x09ac  */
    /* JADX WARN: Code duplicated, block: B:397:0x09bf  */
    /* JADX WARN: Code duplicated, block: B:399:0x09c7 A[LOOP:21: B:396:0x09bd->B:399:0x09c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:400:0x09d5  */
    /* JADX WARN: Code duplicated, block: B:402:0x09e2  */
    /* JADX WARN: Code duplicated, block: B:404:0x09fb A[LOOP:22: B:403:0x09f9->B:404:0x09fb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:409:0x0a12  */
    /* JADX WARN: Code duplicated, block: B:411:0x0a15  */
    /* JADX WARN: Code duplicated, block: B:413:0x0a28  */
    /* JADX WARN: Code duplicated, block: B:415:0x0a30 A[LOOP:23: B:412:0x0a26->B:415:0x0a30, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:417:0x0a40  */
    /* JADX WARN: Code duplicated, block: B:419:0x0a48 A[LOOP:2: B:416:0x0a3e->B:419:0x0a48, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:420:0x0a5b A[PHI: r0 r8 r9 r10 r11 r12 r21 r35
      0x0a5b: PHI (r0v42 'this' com.google.android.gms.internal.dtdi.zzlk<T>) = 
      (r0v1 'this' com.google.android.gms.internal.dtdi.zzlk<T>)
      (r0v1 'this' com.google.android.gms.internal.dtdi.zzlk<T>)
      (r0v1 'this' com.google.android.gms.internal.dtdi.zzlk<T>)
      (r0v1 'this' com.google.android.gms.internal.dtdi.zzlk<T>)
      (r0v1 'this' com.google.android.gms.internal.dtdi.zzlk<T>)
      (r0v20 'this' com.google.android.gms.internal.dtdi.zzlk<T>)
      (r0v41 'this' com.google.android.gms.internal.dtdi.zzlk<T>)
      (r0v1 'this' com.google.android.gms.internal.dtdi.zzlk<T>)
      (r0v1 'this' com.google.android.gms.internal.dtdi.zzlk<T>)
     binds: [B:410:0x0a13, B:394:0x09aa, B:378:0x0948, B:343:0x087b, B:298:0x07a6, B:259:0x06de, B:240:0x065f, B:192:0x0537, B:174:0x04a3] A[DONT_GENERATE, DONT_INLINE]
      0x0a5b: PHI (r8v121 com.google.android.gms.internal.dtdi.zziv) = 
      (r8v50 com.google.android.gms.internal.dtdi.zziv)
      (r8v51 com.google.android.gms.internal.dtdi.zziv)
      (r8v52 com.google.android.gms.internal.dtdi.zziv)
      (r8v65 com.google.android.gms.internal.dtdi.zziv)
      (r8v79 com.google.android.gms.internal.dtdi.zziv)
      (r8v95 com.google.android.gms.internal.dtdi.zziv)
      (r1v72 com.google.android.gms.internal.dtdi.zziv)
      (r8v112 com.google.android.gms.internal.dtdi.zziv)
      (r8v123 com.google.android.gms.internal.dtdi.zziv)
     binds: [B:410:0x0a13, B:394:0x09aa, B:378:0x0948, B:343:0x087b, B:298:0x07a6, B:259:0x06de, B:240:0x065f, B:192:0x0537, B:174:0x04a3] A[DONT_GENERATE, DONT_INLINE]
      0x0a5b: PHI (r9v75 int) = (r9v39 int), (r9v40 int), (r9v41 int), (r9v45 int), (r9v52 int), (r9v61 int), (r9v67 int), (r9v71 int), (r9v77 int) binds: [B:410:0x0a13, B:394:0x09aa, B:378:0x0948, B:343:0x087b, B:298:0x07a6, B:259:0x06de, B:240:0x065f, B:192:0x0537, B:174:0x04a3] A[DONT_GENERATE, DONT_INLINE]
      0x0a5b: PHI (r10v77 int) = 
      (r10v36 int)
      (r10v37 int)
      (r10v38 int)
      (r10v45 int)
      (r10v47 int)
      (r10v61 int)
      (r5v59 int)
      (r10v73 int)
      (r10v80 int)
     binds: [B:410:0x0a13, B:394:0x09aa, B:378:0x0948, B:343:0x087b, B:298:0x07a6, B:259:0x06de, B:240:0x065f, B:192:0x0537, B:174:0x04a3] A[DONT_GENERATE, DONT_INLINE]
      0x0a5b: PHI (r11v36 int) = 
      (r11v11 int)
      (r11v11 int)
      (r11v11 int)
      (r11v22 int)
      (r11v26 int)
      (r11v11 int)
      (r11v11 int)
      (r11v11 int)
      (r11v11 int)
     binds: [B:410:0x0a13, B:394:0x09aa, B:378:0x0948, B:343:0x087b, B:298:0x07a6, B:259:0x06de, B:240:0x065f, B:192:0x0537, B:174:0x04a3] A[DONT_GENERATE, DONT_INLINE]
      0x0a5b: PHI (r12v42 int) = 
      (r12v18 int)
      (r12v19 int)
      (r12v20 int)
      (r12v26 int)
      (r12v29 int)
      (r12v34 int)
      (r12v38 int)
      (r12v40 int)
      (r12v46 int)
     binds: [B:410:0x0a13, B:394:0x09aa, B:378:0x0948, B:343:0x087b, B:298:0x07a6, B:259:0x06de, B:240:0x065f, B:192:0x0537, B:174:0x04a3] A[DONT_GENERATE, DONT_INLINE]
      0x0a5b: PHI (r21v28 int) = 
      (r21v4 int)
      (r21v5 int)
      (r21v6 int)
      (r21v13 int)
      (r21v15 int)
      (r21v20 int)
      (r21v24 int)
      (r21v26 int)
      (r21v30 int)
     binds: [B:410:0x0a13, B:394:0x09aa, B:378:0x0948, B:343:0x087b, B:298:0x07a6, B:259:0x06de, B:240:0x065f, B:192:0x0537, B:174:0x04a3] A[DONT_GENERATE, DONT_INLINE]
      0x0a5b: PHI (r35v27 sun.misc.Unsafe) = 
      (r35v0 sun.misc.Unsafe)
      (r35v1 sun.misc.Unsafe)
      (r35v2 sun.misc.Unsafe)
      (r35v8 sun.misc.Unsafe)
      (r35v11 sun.misc.Unsafe)
      (r35v15 sun.misc.Unsafe)
      (r6v47 sun.misc.Unsafe)
      (r35v25 sun.misc.Unsafe)
      (r35v29 sun.misc.Unsafe)
     binds: [B:410:0x0a13, B:394:0x09aa, B:378:0x0948, B:343:0x087b, B:298:0x07a6, B:259:0x06de, B:240:0x065f, B:192:0x0537, B:174:0x04a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:422:0x0a5e  */
    /* JADX WARN: Code duplicated, block: B:423:0x0a6e  */
    /* JADX WARN: Code duplicated, block: B:424:0x0a79  */
    /* JADX WARN: Code duplicated, block: B:430:0x0a9e  */
    /* JADX WARN: Code duplicated, block: B:433:0x0aaf  */
    /* JADX WARN: Code duplicated, block: B:436:0x0abc  */
    /* JADX WARN: Code duplicated, block: B:438:0x0ace A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:439:0x0ad9  */
    /* JADX WARN: Code duplicated, block: B:441:0x0adc  */
    /* JADX WARN: Code duplicated, block: B:442:0x0b06  */
    /* JADX WARN: Code duplicated, block: B:444:0x0b0e  */
    /* JADX WARN: Code duplicated, block: B:445:0x0b29  */
    /* JADX WARN: Code duplicated, block: B:447:0x0b31  */
    /* JADX WARN: Code duplicated, block: B:450:0x0b51  */
    /* JADX WARN: Code duplicated, block: B:452:0x0b59  */
    /* JADX WARN: Code duplicated, block: B:458:0x0b7b  */
    /* JADX WARN: Code duplicated, block: B:460:0x0b90  */
    /* JADX WARN: Code duplicated, block: B:462:0x0b98  */
    /* JADX WARN: Code duplicated, block: B:465:0x0bad  */
    /* JADX WARN: Code duplicated, block: B:466:0x0bb2  */
    /* JADX WARN: Code duplicated, block: B:468:0x0bba  */
    /* JADX WARN: Code duplicated, block: B:469:0x0be2  */
    /* JADX WARN: Code duplicated, block: B:472:0x0bea  */
    /* JADX WARN: Code duplicated, block: B:474:0x0bf7  */
    /* JADX WARN: Code duplicated, block: B:476:0x0c00  */
    /* JADX WARN: Code duplicated, block: B:477:0x0c04  */
    /* JADX WARN: Code duplicated, block: B:486:0x0c27  */
    /* JADX WARN: Code duplicated, block: B:488:0x0c33  */
    /* JADX WARN: Code duplicated, block: B:490:0x0c3d  */
    /* JADX WARN: Code duplicated, block: B:491:0x0c3f  */
    /* JADX WARN: Code duplicated, block: B:493:0x0c4d  */
    /* JADX WARN: Code duplicated, block: B:495:0x0c5a  */
    /* JADX WARN: Code duplicated, block: B:496:0x0c6c  */
    /* JADX WARN: Code duplicated, block: B:498:0x0c79  */
    /* JADX WARN: Code duplicated, block: B:499:0x0c8b  */
    /* JADX WARN: Code duplicated, block: B:501:0x0c97  */
    /* JADX WARN: Code duplicated, block: B:502:0x0ca8  */
    /* JADX WARN: Code duplicated, block: B:504:0x0cb4  */
    /* JADX WARN: Code duplicated, block: B:506:0x0cc6  */
    /* JADX WARN: Code duplicated, block: B:508:0x0cd3  */
    /* JADX WARN: Code duplicated, block: B:509:0x0ce8  */
    /* JADX WARN: Code duplicated, block: B:511:0x0cf5  */
    /* JADX WARN: Code duplicated, block: B:512:0x0d0a A[PHI: r5 r6 r10 r11 r12 r21
      0x0d0a: PHI (r5v106 int) = 
      (r5v91 int)
      (r5v92 int)
      (r5v93 int)
      (r5v94 int)
      (r5v95 int)
      (r5v96 int)
      (r5v98 int)
      (r5v99 int)
      (r5v102 int)
      (r5v107 int)
     binds: [B:510:0x0cf3, B:507:0x0cd1, B:503:0x0cb2, B:500:0x0c95, B:497:0x0c77, B:494:0x0c58, B:487:0x0c31, B:473:0x0bf5, B:471:0x0be7, B:438:0x0ace] A[DONT_GENERATE, DONT_INLINE]
      0x0d0a: PHI (r6v96 int) = 
      (r6v77 int)
      (r6v78 int)
      (r6v79 int)
      (r6v80 int)
      (r6v81 int)
      (r6v82 int)
      (r6v84 int)
      (r6v85 int)
      (r6v90 int)
      (r6v97 int)
     binds: [B:510:0x0cf3, B:507:0x0cd1, B:503:0x0cb2, B:500:0x0c95, B:497:0x0c77, B:494:0x0c58, B:487:0x0c31, B:473:0x0bf5, B:471:0x0be7, B:438:0x0ace] A[DONT_GENERATE, DONT_INLINE]
      0x0d0a: PHI (r10v109 com.google.android.gms.internal.dtdi.zziv) = 
      (r10v86 com.google.android.gms.internal.dtdi.zziv)
      (r10v87 com.google.android.gms.internal.dtdi.zziv)
      (r10v88 com.google.android.gms.internal.dtdi.zziv)
      (r10v89 com.google.android.gms.internal.dtdi.zziv)
      (r10v90 com.google.android.gms.internal.dtdi.zziv)
      (r10v91 com.google.android.gms.internal.dtdi.zziv)
      (r10v93 com.google.android.gms.internal.dtdi.zziv)
      (r10v94 com.google.android.gms.internal.dtdi.zziv)
      (r10v101 com.google.android.gms.internal.dtdi.zziv)
      (r10v110 com.google.android.gms.internal.dtdi.zziv)
     binds: [B:510:0x0cf3, B:507:0x0cd1, B:503:0x0cb2, B:500:0x0c95, B:497:0x0c77, B:494:0x0c58, B:487:0x0c31, B:473:0x0bf5, B:471:0x0be7, B:438:0x0ace] A[DONT_GENERATE, DONT_INLINE]
      0x0d0a: PHI (r11v63 sun.misc.Unsafe) = 
      (r11v40 sun.misc.Unsafe)
      (r11v41 sun.misc.Unsafe)
      (r11v42 sun.misc.Unsafe)
      (r11v43 sun.misc.Unsafe)
      (r11v44 sun.misc.Unsafe)
      (r11v45 sun.misc.Unsafe)
      (r11v47 sun.misc.Unsafe)
      (r11v48 sun.misc.Unsafe)
      (r11v55 sun.misc.Unsafe)
      (r11v64 sun.misc.Unsafe)
     binds: [B:510:0x0cf3, B:507:0x0cd1, B:503:0x0cb2, B:500:0x0c95, B:497:0x0c77, B:494:0x0c58, B:487:0x0c31, B:473:0x0bf5, B:471:0x0be7, B:438:0x0ace] A[DONT_GENERATE, DONT_INLINE]
      0x0d0a: PHI (r12v73 int) = 
      (r12v48 int)
      (r12v49 int)
      (r12v50 int)
      (r12v51 int)
      (r12v52 int)
      (r12v53 int)
      (r12v55 int)
      (r12v56 int)
      (r12v63 int)
      (r12v74 int)
     binds: [B:510:0x0cf3, B:507:0x0cd1, B:503:0x0cb2, B:500:0x0c95, B:497:0x0c77, B:494:0x0c58, B:487:0x0c31, B:473:0x0bf5, B:471:0x0be7, B:438:0x0ace] A[DONT_GENERATE, DONT_INLINE]
      0x0d0a: PHI (r21v54 int) = 
      (r21v32 int)
      (r21v33 int)
      (r21v34 int)
      (r21v35 int)
      (r21v36 int)
      (r21v37 int)
      (r21v39 int)
      (r21v40 int)
      (r21v46 int)
      (r21v55 int)
     binds: [B:510:0x0cf3, B:507:0x0cd1, B:503:0x0cb2, B:500:0x0c95, B:497:0x0c77, B:494:0x0c58, B:487:0x0c31, B:473:0x0bf5, B:471:0x0be7, B:438:0x0ace] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:521:0x0d3c  */
    /* JADX WARN: Code duplicated, block: B:523:0x0d46  */
    /* JADX WARN: Code duplicated, block: B:525:0x0d50  */
    /* JADX WARN: Code duplicated, block: B:528:0x0d65  */
    /* JADX WARN: Code duplicated, block: B:562:0x00d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:563:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:564:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:565:0x016d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:566:0x01a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:567:0x01b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:568:0x01eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:569:0x0338 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:570:0x0357 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:571:0x036e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:572:0x0387 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:573:0x039c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:574:0x03bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:575:0x03d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:576:0x0428 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:577:0x04f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:578:0x056b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:579:0x079b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0193  */
    /* JADX WARN: Code duplicated, block: B:580:0x078d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:581:0x07dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:582:0x0848 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:583:0x08bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:584:0x0942 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:585:0x09a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:586:0x0a0c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:587:0x0a8b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:589:0x0d0d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:591:0x0d61 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:592:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:593:0x040e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:594:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:595:0x014c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:596:0x0166 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:597:0x0198 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:598:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:599:0x01e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:600:0x032e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:601:0x034c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:602:0x0363 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:603:0x037d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:604:0x0392 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:605:0x03b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:606:0x03ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:607:0x03f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:608:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:609:0x013f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:610:0x01df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:611:0x01df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:612:0x01df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:613:0x01df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:614:0x0321 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:615:0x02d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:616:0x0268 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:617:0x0294 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:618:0x02bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:619:0x03f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:620:0x03f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:621:0x03f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:622:0x03f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:623:0x03f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:624:0x03f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:625:0x03f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:626:0x046b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:627:0x0465 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:628:0x0d20 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:629:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:630:0x0425 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:631:0x0473 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:632:0x0a88 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:644:0x0a5c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:646:0x0533 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:647:0x05a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:650:0x05a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:655:0x0641 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:657:0x062b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:660:0x06ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:661:0x06a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:662:0x069d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:667:0x0734 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:669:0x0795 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:670:0x0730 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:676:0x0795 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:677:0x077a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:678:0x0776 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:686:0x0872 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:692:0x0872 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:695:0x08fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:698:0x0a5c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:701:0x0a5c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:704:0x0a5c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:706:0x0230 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:708:0x0255 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:709:0x023c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:710:0x0270 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:711:0x029a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:712:0x0259 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:713:0x0278 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:718:0x0230 A[EDGE_INSN: B:718:0x0230->B:714:0x0230 BREAK  A[LOOP:26: B:88:0x0242->B:92:0x024d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:719:0x0230 A[EDGE_INSN: B:719:0x0230->B:714:0x0230 BREAK  A[LOOP:26: B:88:0x0242->B:92:0x024d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:73:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:74:0x0205  */
    /* JADX WARN: Code duplicated, block: B:76:0x020b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0210  */
    /* JADX WARN: Code duplicated, block: B:79:0x0218  */
    /* JADX WARN: Code duplicated, block: B:81:0x021f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0227 A[LOOP:24: B:80:0x021d->B:83:0x0227, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:85:0x0232  */
    /* JADX WARN: Code duplicated, block: B:90:0x0245  */
    /* JADX WARN: Code duplicated, block: B:92:0x024d A[LOOP:26: B:88:0x0242->B:92:0x024d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:96:0x025b  */
    final int zzh(Object obj, byte[] bArr, int i, int i2, int i3, zziv zzivVar) throws IOException {
        zzlk<T> zzlkVar;
        int i4;
        int i5;
        int iZzb;
        int i6;
        int iZzK;
        int i7;
        int i8;
        int i9;
        int i10;
        zziv zzivVar2;
        int i11;
        int i12;
        int i13;
        int i14;
        zzjs zzjsVar;
        zzlh zzlhVar;
        int i15;
        int[] iArr;
        int i16;
        int i17;
        int i18;
        long j;
        String str;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int iZzd;
        boolean z;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int length;
        int iZzc;
        int i33;
        String str2;
        int i34;
        char[] cArr;
        int i35;
        int i36;
        byte b;
        int i37;
        byte b2;
        int i38;
        String str3;
        byte b3;
        int i39;
        int i40;
        int i41;
        Unsafe unsafe;
        int i42;
        int i43;
        zziv zzivVar3;
        int i44;
        int i45;
        zzkp zzkpVarZzg;
        int size;
        int i46;
        int i47;
        long j2;
        zzkp zzkpVarZzg2;
        zzkp zzkpVar;
        int i48;
        zzjn zzjnVar;
        int iZza;
        zzjn zzjnVar2;
        int i49;
        zzjz zzjzVar;
        int iZza2;
        zzjz zzjzVar2;
        int i50;
        zzla zzlaVar;
        int iZza3;
        zzla zzlaVar2;
        int i51;
        zziv zzivVar4;
        int i52;
        int i53;
        int i54;
        int iZzm;
        int i55;
        zzla zzlaVar3;
        int iZza4;
        zzla zzlaVar4;
        int i56;
        zziv zzivVar5;
        int i57;
        int i58;
        int i59;
        int i60;
        int iZzc2;
        zzkh zzkhVar;
        int iZza5;
        zzkh zzkhVar2;
        int i61;
        zzix zzixVar;
        boolean z2;
        int iZza6;
        boolean z3;
        zzix zzixVar2;
        int i62;
        boolean z4;
        int iZzc3;
        int i63;
        int i64;
        int iZza7;
        int i65;
        int i66;
        int i67;
        Object obj2;
        int iZza8;
        int i68;
        int i69;
        int iZzc4;
        int i70;
        int iZza9;
        int i71;
        int i72;
        int iZzl;
        zzkl zzklVarZzr;
        zzma zzmaVar;
        int i73;
        Iterator it;
        Object objZzC;
        int iIntValue;
        int size2;
        Object objZzC2;
        int i74;
        int i75;
        int iIntValue2;
        zzkh zzkhVar3;
        int iZza10;
        int iZza11;
        zzkh zzkhVar4;
        int i76;
        zzla zzlaVar5;
        int iZza12;
        zzla zzlaVar6;
        int iZzc5;
        int i77;
        int i78;
        zzlr zzlrVarZzp;
        int iZza13;
        Object object;
        long j3;
        int i79;
        int iZzd2;
        boolean z5;
        int i80;
        int i81;
        int i82;
        int i83;
        int iZzg;
        int i84;
        int i85;
        zzkl zzklVarZzr2;
        int iZza14;
        this = this;
        i2 = i2;
        i3 = i3;
        zziv zzivVar6 = zzivVar;
        zzA(obj);
        Unsafe unsafe2 = zzb;
        int i86 = 0;
        int iZzo = i;
        int i87 = 0;
        int i88 = 0;
        int i89 = 0;
        int i90 = -1;
        int i91 = 1048575;
        while (true) {
            if (iZzo < i2) {
                int i92 = iZzo + 1;
                int i93 = bArr[iZzo];
                if (i93 < 0) {
                    iZzb = zziw.zzb(i93, bArr, i92, zzivVar6);
                    i5 = zzivVar6.zza;
                } else {
                    i5 = i93;
                    iZzb = i92;
                }
                int i94 = i5 >>> 3;
                if (i94 > i90) {
                    iZzK = (i94 < this.zze || i94 > this.zzf) ? -1 : this.zzK(i94, i87 / 3);
                } else {
                    if (i94 < this.zze || i94 > this.zzf) {
                        i6 = -1;
                        i87 = -1;
                    } else {
                        iZzK = this.zzK(i94, i86);
                    }
                    if (i87 == i6) {
                        i7 = iZzb;
                        i8 = i89;
                        i9 = i91;
                        i10 = i86;
                        zzivVar2 = zzivVar6;
                        i3 = i3;
                        i11 = i5;
                        i12 = i94;
                        i13 = i10;
                    } else {
                        i15 = i5 & 7;
                        iArr = this.zzc;
                        i16 = iArr[i87 + 1];
                        i17 = i5;
                        i18 = (i16 >>> 20) & 255;
                        j = i16 & 1048575;
                        i90 = i94;
                        str = "Protocol message had invalid UTF-8.";
                        if (i18 <= 17) {
                            int i95 = iArr[i87 + 2];
                            i19 = 1 << (i95 >>> 20);
                            i20 = 1048575;
                            i21 = i95 & 1048575;
                            if (i21 != i91) {
                                if (i91 != 1048575) {
                                    unsafe2.putInt(obj, i91, i89);
                                    i40 = i21;
                                    i20 = 1048575;
                                } else {
                                    i40 = i21;
                                }
                                if (i40 == i20) {
                                    i41 = 0;
                                } else {
                                    i41 = unsafe2.getInt(obj, i40);
                                }
                                i9 = i40;
                                i89 = i41;
                            } else {
                                i9 = i91;
                            }
                            switch (i18) {
                                case 0:
                                    i22 = iZzb;
                                    i23 = i87;
                                    i24 = i17;
                                    i25 = 0;
                                    if (i15 == 1) {
                                        iZzo = i22 + 8;
                                        i89 |= i19;
                                        zzmh.zzk(obj, j, Double.longBitsToDouble(zziw.zzf(bArr, i22)));
                                        i87 = i23;
                                        i88 = i24;
                                        i86 = i25;
                                        i91 = i9;
                                    } else {
                                        i87 = i23;
                                        i10 = i25;
                                        i17 = i24;
                                        zzivVar2 = zzivVar6;
                                        i13 = i87;
                                        i7 = i22;
                                        unsafe2 = unsafe2;
                                        i8 = i89;
                                        i11 = i17;
                                        i12 = i90;
                                    }
                                    break;
                                case 1:
                                    i22 = iZzb;
                                    i23 = i87;
                                    i24 = i17;
                                    i25 = 0;
                                    if (i15 == 5) {
                                        iZzo = i22 + 4;
                                        i89 |= i19;
                                        zzmh.zzi(obj, j, Float.intBitsToFloat(zziw.zze(bArr, i22)));
                                        i87 = i23;
                                        i88 = i24;
                                        i86 = i25;
                                        i91 = i9;
                                    } else {
                                        i87 = i23;
                                        i10 = i25;
                                        i17 = i24;
                                        zzivVar2 = zzivVar6;
                                        i13 = i87;
                                        i7 = i22;
                                        unsafe2 = unsafe2;
                                        i8 = i89;
                                        i11 = i17;
                                        i12 = i90;
                                    }
                                    break;
                                case 2:
                                case 3:
                                    i22 = iZzb;
                                    i23 = i87;
                                    i24 = i17;
                                    i25 = 0;
                                    if (i15 == 0) {
                                        i26 = i19 | i89;
                                        iZzd = zziw.zzd(bArr, i22, zzivVar6);
                                        unsafe2.putLong(obj, j, zzivVar6.zzb);
                                        i87 = i23;
                                        i88 = i24;
                                        i89 = i26;
                                        iZzo = iZzd;
                                        i86 = i25;
                                        i91 = i9;
                                    } else {
                                        i87 = i23;
                                        i10 = i25;
                                        i17 = i24;
                                        zzivVar2 = zzivVar6;
                                        i13 = i87;
                                        i7 = i22;
                                        unsafe2 = unsafe2;
                                        i8 = i89;
                                        i11 = i17;
                                        i12 = i90;
                                    }
                                    break;
                                case 4:
                                case 11:
                                    i22 = iZzb;
                                    i23 = i87;
                                    i24 = i17;
                                    i25 = 0;
                                    if (i15 == 0) {
                                        i89 |= i19;
                                        iZzo = zziw.zza(bArr, i22, zzivVar6);
                                        unsafe2.putInt(obj, j, zzivVar6.zza);
                                        i87 = i23;
                                        i88 = i24;
                                        i86 = i25;
                                        i91 = i9;
                                    } else {
                                        i87 = i23;
                                        i10 = i25;
                                        i17 = i24;
                                        zzivVar2 = zzivVar6;
                                        i13 = i87;
                                        i7 = i22;
                                        unsafe2 = unsafe2;
                                        i8 = i89;
                                        i11 = i17;
                                        i12 = i90;
                                    }
                                    break;
                                case 5:
                                case 14:
                                    i22 = iZzb;
                                    i23 = i87;
                                    i24 = i17;
                                    i25 = 0;
                                    if (i15 == 1) {
                                        iZzd = i22 + 8;
                                        i26 = i19 | i89;
                                        unsafe2.putLong(obj, j, zziw.zzf(bArr, i22));
                                        i87 = i23;
                                        i88 = i24;
                                        i89 = i26;
                                        iZzo = iZzd;
                                        i86 = i25;
                                        i91 = i9;
                                    } else {
                                        i87 = i23;
                                        i10 = i25;
                                        i17 = i24;
                                        zzivVar2 = zzivVar6;
                                        i13 = i87;
                                        i7 = i22;
                                        unsafe2 = unsafe2;
                                        i8 = i89;
                                        i11 = i17;
                                        i12 = i90;
                                    }
                                    break;
                                case 6:
                                case 13:
                                    i22 = iZzb;
                                    i23 = i87;
                                    i24 = i17;
                                    i25 = 0;
                                    if (i15 == 5) {
                                        iZzo = i22 + 4;
                                        i89 |= i19;
                                        unsafe2.putInt(obj, j, zziw.zze(bArr, i22));
                                        i87 = i23;
                                        i88 = i24;
                                        i86 = i25;
                                        i91 = i9;
                                    } else {
                                        i87 = i23;
                                        i10 = i25;
                                        i17 = i24;
                                        zzivVar2 = zzivVar6;
                                        i13 = i87;
                                        i7 = i22;
                                        unsafe2 = unsafe2;
                                        i8 = i89;
                                        i11 = i17;
                                        i12 = i90;
                                    }
                                    break;
                                case 7:
                                    i22 = iZzb;
                                    i23 = i87;
                                    i24 = i17;
                                    i25 = 0;
                                    if (i15 == 0) {
                                        i89 |= i19;
                                        iZzo = zziw.zzd(bArr, i22, zzivVar6);
                                        if (zzivVar6.zzb != 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        zzmh.zzg(obj, j, z);
                                        i87 = i23;
                                        i88 = i24;
                                        i86 = i25;
                                        i91 = i9;
                                    } else {
                                        i87 = i23;
                                        i10 = i25;
                                        i17 = i24;
                                        zzivVar2 = zzivVar6;
                                        i13 = i87;
                                        i7 = i22;
                                        unsafe2 = unsafe2;
                                        i8 = i89;
                                        i11 = i17;
                                        i12 = i90;
                                    }
                                    break;
                                case 8:
                                    i22 = iZzb;
                                    i27 = i87;
                                    i28 = i17;
                                    if (i15 == 2) {
                                        i29 = i89 | i19;
                                        if ((i16 & 536870912) != 0) {
                                            int i96 = zziw.zza;
                                            length = bArr.length;
                                            iZzc = zziw.zzc(bArr, i22, length, zzivVar6);
                                            i33 = zzivVar6.zza;
                                            if (i33 == 0) {
                                                zzivVar6.zzc = "";
                                                iZzo = iZzc;
                                                i30 = i29;
                                                i31 = 0;
                                            } else {
                                                str2 = "";
                                                int i97 = zzmm.zza;
                                                if (i33 == 0) {
                                                    i30 = i29;
                                                    i31 = 0;
                                                } else {
                                                    if ((((length - iZzc) - i33) | iZzc | i33) >= 0) {
                                                        throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iZzc), Integer.valueOf(i33)));
                                                    }
                                                    i34 = iZzc + i33;
                                                    cArr = new char[i33];
                                                    i35 = 0;
                                                    while (iZzc < i34) {
                                                        b3 = bArr[iZzc];
                                                        if (zzmi.zza(b3)) {
                                                            iZzc++;
                                                            cArr[i35] = (char) b3;
                                                            i35++;
                                                        } else {
                                                            while (iZzc < i34) {
                                                                i36 = iZzc + 1;
                                                                b = bArr[iZzc];
                                                                if (zzmi.zza(b)) {
                                                                    i37 = i35 + 1;
                                                                    cArr[i35] = (char) b;
                                                                    iZzc = i36;
                                                                    while (true) {
                                                                        i35 = i37;
                                                                        if (iZzc < i34) {
                                                                        }
                                                                        b2 = bArr[iZzc];
                                                                        if (zzmi.zza(b2)) {
                                                                        }
                                                                        iZzc++;
                                                                        i37 = i35 + 1;
                                                                        cArr[i35] = (char) b2;
                                                                        break;
                                                                        break;
                                                                    }
                                                                } else if (b < -32) {
                                                                    i38 = i29;
                                                                    str3 = str;
                                                                    if (b < -16) {
                                                                        if (i36 < i34 - 1) {
                                                                            throw new zzkv(str3);
                                                                        }
                                                                        int i98 = i36 + 1;
                                                                        zzmi.zzc(b, bArr[i36], bArr[i98], cArr, i35);
                                                                        i35++;
                                                                        str = str3;
                                                                        i29 = i38;
                                                                        iZzc = i98 + 1;
                                                                    } else {
                                                                        if (i36 < i34 - 2) {
                                                                            throw new zzkv(str3);
                                                                        }
                                                                        int i99 = i36 + 1;
                                                                        byte b4 = bArr[i36];
                                                                        int i100 = i99 + 1;
                                                                        zzmi.zzd(b, b4, bArr[i99], bArr[i100], cArr, i35);
                                                                        i35 += 2;
                                                                        iZzc = i100 + 1;
                                                                        str = str3;
                                                                        i29 = i38;
                                                                    }
                                                                } else {
                                                                    if (i36 < i34) {
                                                                        throw new zzkv(str);
                                                                    }
                                                                    zzmi.zzb(b, bArr[i36], cArr, i35);
                                                                    i35++;
                                                                    iZzc = i36 + 1;
                                                                }
                                                            }
                                                            i30 = i29;
                                                            i31 = 0;
                                                            str2 = new String(cArr, 0, i35);
                                                            iZzc = i34;
                                                        }
                                                    }
                                                    while (iZzc < i34) {
                                                        i36 = iZzc + 1;
                                                        b = bArr[iZzc];
                                                        if (zzmi.zza(b)) {
                                                            i37 = i35 + 1;
                                                            cArr[i35] = (char) b;
                                                            iZzc = i36;
                                                            while (true) {
                                                                i35 = i37;
                                                                if (iZzc < i34) {
                                                                }
                                                                b2 = bArr[iZzc];
                                                                if (zzmi.zza(b2)) {
                                                                }
                                                                iZzc++;
                                                                i37 = i35 + 1;
                                                                cArr[i35] = (char) b2;
                                                                break;
                                                                break;
                                                            }
                                                        } else if (b < -32) {
                                                            i38 = i29;
                                                            str3 = str;
                                                            if (b < -16) {
                                                                if (i36 < i34 - 1) {
                                                                    throw new zzkv(str3);
                                                                }
                                                                int i910 = i36 + 1;
                                                                zzmi.zzc(b, bArr[i36], bArr[i910], cArr, i35);
                                                                i35++;
                                                                str = str3;
                                                                i29 = i38;
                                                                iZzc = i910 + 1;
                                                            } else {
                                                                if (i36 < i34 - 2) {
                                                                    throw new zzkv(str3);
                                                                }
                                                                int i911 = i36 + 1;
                                                                byte b5 = bArr[i36];
                                                                int i101 = i911 + 1;
                                                                zzmi.zzd(b, b5, bArr[i911], bArr[i101], cArr, i35);
                                                                i35 += 2;
                                                                iZzc = i101 + 1;
                                                                str = str3;
                                                                i29 = i38;
                                                            }
                                                        } else {
                                                            if (i36 < i34) {
                                                                throw new zzkv(str);
                                                            }
                                                            zzmi.zzb(b, bArr[i36], cArr, i35);
                                                            i35++;
                                                            iZzc = i36 + 1;
                                                        }
                                                    }
                                                    i30 = i29;
                                                    i31 = 0;
                                                    str2 = new String(cArr, 0, i35);
                                                    iZzc = i34;
                                                }
                                                zzivVar6.zzc = str2;
                                                iZzo = iZzc;
                                            }
                                        } else {
                                            i30 = i29;
                                            i31 = 0;
                                            int i102 = zziw.zza;
                                            iZzo = zziw.zzc(bArr, i22, bArr.length, zzivVar6);
                                            i32 = zzivVar6.zza;
                                            if (i32 == 0) {
                                                zzivVar6.zzc = "";
                                            } else {
                                                zzivVar6.zzc = new String(bArr, iZzo, i32, StandardCharsets.UTF_8);
                                                iZzo += i32;
                                            }
                                        }
                                        unsafe2.putObject(obj, j, zzivVar6.zzc);
                                        i2 = i2;
                                        i3 = i3;
                                        i87 = i27;
                                        i88 = i28;
                                        i86 = i31;
                                        i89 = i30;
                                        i91 = i9;
                                    } else {
                                        i87 = i27;
                                        i17 = i28;
                                        i10 = 0;
                                        zzivVar2 = zzivVar6;
                                        i13 = i87;
                                        i7 = i22;
                                        unsafe2 = unsafe2;
                                        i8 = i89;
                                        i11 = i17;
                                        i12 = i90;
                                    }
                                    break;
                                case 9:
                                    i27 = i87;
                                    i28 = i17;
                                    if (i15 == 2) {
                                        Object objZzs = this.zzs(obj, i27);
                                        iZzo = zziw.zzj(objZzs, this.zzp(i27), bArr, iZzb, i2, zzivVar);
                                        this.zzt(obj, i27, objZzs);
                                        i87 = i27;
                                        i88 = i28;
                                        i89 = i19 | i89;
                                        i90 = i90;
                                        i91 = i9;
                                        i86 = 0;
                                    } else {
                                        i22 = iZzb;
                                        i87 = i27;
                                        i17 = i28;
                                        i10 = 0;
                                        zzivVar2 = zzivVar6;
                                        i13 = i87;
                                        i7 = i22;
                                        unsafe2 = unsafe2;
                                        i8 = i89;
                                        i11 = i17;
                                        i12 = i90;
                                    }
                                    break;
                                case 10:
                                    i27 = i87;
                                    i28 = i17;
                                    if (i15 == 2) {
                                        i89 |= i19;
                                        iZzo = zziw.zzg(bArr, iZzb, zzivVar6);
                                        unsafe2.putObject(obj, j, zzivVar6.zzc);
                                        i87 = i27;
                                        i88 = i28;
                                        i90 = i90;
                                        i91 = i9;
                                        i86 = 0;
                                    } else {
                                        i22 = iZzb;
                                        i87 = i27;
                                        i17 = i28;
                                        i10 = 0;
                                        zzivVar2 = zzivVar6;
                                        i13 = i87;
                                        i7 = i22;
                                        unsafe2 = unsafe2;
                                        i8 = i89;
                                        i11 = i17;
                                        i12 = i90;
                                    }
                                    break;
                                case 12:
                                    i27 = i87;
                                    i28 = i17;
                                    if (i15 == 0) {
                                        iZzo = zziw.zza(bArr, iZzb, zzivVar6);
                                        i39 = zzivVar6.zza;
                                        zzkl zzklVarZzr3 = this.zzr(i27);
                                        if ((i16 & Integer.MIN_VALUE) != 0 || zzklVarZzr3 == null || zzklVarZzr3.zza(i39)) {
                                            i89 |= i19;
                                            unsafe2.putInt(obj, j, i39);
                                        } else {
                                            zzg(obj).zzk(i28, Long.valueOf(i39));
                                        }
                                        i87 = i27;
                                        i88 = i28;
                                        i90 = i90;
                                        i91 = i9;
                                        i86 = 0;
                                    } else {
                                        i22 = iZzb;
                                        i87 = i27;
                                        i17 = i28;
                                        i10 = 0;
                                        zzivVar2 = zzivVar6;
                                        i13 = i87;
                                        i7 = i22;
                                        unsafe2 = unsafe2;
                                        i8 = i89;
                                        i11 = i17;
                                        i12 = i90;
                                    }
                                    break;
                                case 15:
                                    i27 = i87;
                                    i28 = i17;
                                    if (i15 == 0) {
                                        i89 |= i19;
                                        iZzo = zziw.zza(bArr, iZzb, zzivVar6);
                                        int i103 = zzivVar6.zza;
                                        int i104 = zzjh.zza;
                                        unsafe2.putInt(obj, j, (-(i103 & 1)) ^ (i103 >>> 1));
                                        i87 = i27;
                                        i88 = i28;
                                        i90 = i90;
                                        i91 = i9;
                                        i86 = 0;
                                    } else {
                                        i22 = iZzb;
                                        i87 = i27;
                                        i17 = i28;
                                        i10 = 0;
                                        zzivVar2 = zzivVar6;
                                        i13 = i87;
                                        i7 = i22;
                                        unsafe2 = unsafe2;
                                        i8 = i89;
                                        i11 = i17;
                                        i12 = i90;
                                    }
                                    break;
                                case 16:
                                    if (i15 == 0) {
                                        int iZzd3 = zziw.zzd(bArr, iZzb, zzivVar6);
                                        long j4 = zzivVar6.zzb;
                                        int i105 = zzjh.zza;
                                        unsafe2.putLong(obj, j, (j4 >>> 1) ^ (-(j4 & 1)));
                                        iZzo = iZzd3;
                                        i89 |= i19;
                                        i88 = i17;
                                        i87 = i87;
                                        i90 = i90;
                                        i91 = i9;
                                        i86 = 0;
                                    } else {
                                        i22 = iZzb;
                                        i10 = 0;
                                        zzivVar2 = zzivVar6;
                                        i13 = i87;
                                        i7 = i22;
                                        unsafe2 = unsafe2;
                                        i8 = i89;
                                        i11 = i17;
                                        i12 = i90;
                                    }
                                    break;
                                default:
                                    i22 = iZzb;
                                    i23 = i87;
                                    i24 = i17;
                                    i25 = 0;
                                    if (i15 == 3) {
                                        Object objZzs2 = this.zzs(obj, i23);
                                        i87 = i23;
                                        int iZzk = zziw.zzk(objZzs2, this.zzp(i23), bArr, i22, i2, (i90 << 3) | 4, zzivVar);
                                        this.zzt(obj, i87, objZzs2);
                                        i3 = i3;
                                        zzivVar6 = zzivVar6;
                                        i2 = i2;
                                        unsafe2 = unsafe2;
                                        iZzo = iZzk;
                                        i86 = 0;
                                        i88 = i24;
                                        i90 = i90;
                                        i91 = i9;
                                        i89 |= i19;
                                    } else {
                                        i87 = i23;
                                        i10 = i25;
                                        i17 = i24;
                                        zzivVar2 = zzivVar6;
                                        i13 = i87;
                                        i7 = i22;
                                        unsafe2 = unsafe2;
                                        i8 = i89;
                                        i11 = i17;
                                        i12 = i90;
                                    }
                                    break;
                            }
                        } else {
                            i8 = i89;
                            i9 = i91;
                            unsafe = unsafe2;
                            i10 = 0;
                            i42 = i2;
                            i43 = iZzb;
                            zzivVar3 = zzivVar6;
                            if (i18 == 27) {
                                i47 = i90;
                                i13 = i87;
                                if (i18 <= 49) {
                                    j2 = i16;
                                    zzkpVarZzg2 = (zzkp) unsafe.getObject(obj, j);
                                    if (!zzkpVarZzg2.zza()) {
                                        int size3 = zzkpVarZzg2.size();
                                        zzkpVarZzg2 = zzkpVarZzg2.zzg(size3 + size3);
                                        unsafe.putObject(obj, j, zzkpVarZzg2);
                                    }
                                    zzkpVar = zzkpVarZzg2;
                                    switch (i18) {
                                        case 18:
                                        case 35:
                                            zzivVar3 = zzivVar3;
                                            i42 = i42;
                                            unsafe = unsafe;
                                            i13 = i13;
                                            i47 = i47;
                                            i48 = i17;
                                            if (i15 == 2) {
                                                int i106 = zziw.zza;
                                                zzjnVar2 = (zzjn) zzkpVar;
                                                iZzo = zziw.zzc(bArr, i43, bArr.length, zzivVar3);
                                                int i107 = zzivVar3.zza;
                                                i49 = iZzo + i107;
                                                zzjnVar2.zzh(zzjnVar2.size() + (i107 / 8));
                                                while (iZzo < i49) {
                                                    zzjnVar2.zzf(Double.longBitsToDouble(zziw.zzf(bArr, iZzo)));
                                                    iZzo += 8;
                                                }
                                                if (iZzo != i49) {
                                                    throw new zzkv("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else if (i15 == 1) {
                                                iZzo = i43 + 8;
                                                int i108 = zziw.zza;
                                                zzjnVar = (zzjn) zzkpVar;
                                                zzjnVar.zzf(Double.longBitsToDouble(zziw.zzf(bArr, i43)));
                                                while (iZzo < i42) {
                                                    iZza = zziw.zza(bArr, iZzo, zzivVar3);
                                                    if (i48 == zzivVar3.zza) {
                                                        zzjnVar.zzf(Double.longBitsToDouble(zziw.zzf(bArr, iZza)));
                                                        iZzo = iZza + 8;
                                                    }
                                                }
                                            } else {
                                                iZzo = i43;
                                            }
                                            if (iZzo != i43) {
                                                i3 = i3;
                                                i7 = iZzo;
                                                zzivVar2 = zzivVar3;
                                                i11 = i48;
                                                i12 = i47;
                                                unsafe2 = unsafe;
                                            } else {
                                                i3 = i3;
                                                i87 = i13;
                                                i2 = i42;
                                                i88 = i48;
                                                i89 = i8;
                                                i90 = i47;
                                                i91 = i9;
                                                unsafe2 = unsafe;
                                                zzivVar6 = zzivVar3;
                                            }
                                            i86 = i10;
                                            break;
                                        case 19:
                                        case 36:
                                            zzivVar3 = zzivVar3;
                                            i42 = i42;
                                            unsafe = unsafe;
                                            i13 = i13;
                                            i47 = i47;
                                            i48 = i17;
                                            if (i15 == 2) {
                                                int i109 = zziw.zza;
                                                zzjzVar2 = (zzjz) zzkpVar;
                                                iZzo = zziw.zzc(bArr, i43, bArr.length, zzivVar3);
                                                int i110 = zzivVar3.zza;
                                                i50 = iZzo + i110;
                                                zzjzVar2.zzh(zzjzVar2.size() + (i110 / 4));
                                                while (iZzo < i50) {
                                                    zzjzVar2.zzf(Float.intBitsToFloat(zziw.zze(bArr, iZzo)));
                                                    iZzo += 4;
                                                }
                                                if (iZzo != i50) {
                                                    throw new zzkv("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else if (i15 == 5) {
                                                iZzo = i43 + 4;
                                                int i111 = zziw.zza;
                                                zzjzVar = (zzjz) zzkpVar;
                                                zzjzVar.zzf(Float.intBitsToFloat(zziw.zze(bArr, i43)));
                                                while (iZzo < i42) {
                                                    iZza2 = zziw.zza(bArr, iZzo, zzivVar3);
                                                    if (i48 == zzivVar3.zza) {
                                                        zzjzVar.zzf(Float.intBitsToFloat(zziw.zze(bArr, iZza2)));
                                                        iZzo = iZza2 + 4;
                                                    }
                                                }
                                            } else {
                                                iZzo = i43;
                                            }
                                            if (iZzo != i43) {
                                                i3 = i3;
                                                i7 = iZzo;
                                                zzivVar2 = zzivVar3;
                                                i11 = i48;
                                                i12 = i47;
                                                unsafe2 = unsafe;
                                            } else {
                                                i3 = i3;
                                                i87 = i13;
                                                i2 = i42;
                                                i88 = i48;
                                                i89 = i8;
                                                i90 = i47;
                                                i91 = i9;
                                                unsafe2 = unsafe;
                                                zzivVar6 = zzivVar3;
                                            }
                                            i86 = i10;
                                            break;
                                        case 20:
                                        case 21:
                                        case 37:
                                        case 38:
                                            zzivVar3 = zzivVar3;
                                            i42 = i42;
                                            unsafe = unsafe;
                                            i13 = i13;
                                            i47 = i47;
                                            i48 = i17;
                                            if (i15 == 2) {
                                                int i112 = zziw.zza;
                                                zzlaVar2 = (zzla) zzkpVar;
                                                iZzo = zziw.zzc(bArr, i43, bArr.length, zzivVar3);
                                                i51 = zzivVar3.zza + iZzo;
                                                while (iZzo < i51) {
                                                    iZzo = zziw.zzd(bArr, iZzo, zzivVar3);
                                                    zzlaVar2.zze(zzivVar3.zzb);
                                                }
                                                if (iZzo != i51) {
                                                    throw new zzkv("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else if (i15 == 0) {
                                                int i113 = zziw.zza;
                                                zzlaVar = (zzla) zzkpVar;
                                                iZzo = zziw.zzd(bArr, i43, zzivVar3);
                                                zzlaVar.zze(zzivVar3.zzb);
                                                while (iZzo < i42) {
                                                    iZza3 = zziw.zza(bArr, iZzo, zzivVar3);
                                                    if (i48 == zzivVar3.zza) {
                                                        iZzo = zziw.zzd(bArr, iZza3, zzivVar3);
                                                        zzlaVar.zze(zzivVar3.zzb);
                                                    }
                                                }
                                            } else {
                                                iZzo = i43;
                                            }
                                            if (iZzo != i43) {
                                                i3 = i3;
                                                i7 = iZzo;
                                                zzivVar2 = zzivVar3;
                                                i11 = i48;
                                                i12 = i47;
                                                unsafe2 = unsafe;
                                            } else {
                                                i3 = i3;
                                                i87 = i13;
                                                i2 = i42;
                                                i88 = i48;
                                                i89 = i8;
                                                i90 = i47;
                                                i91 = i9;
                                                unsafe2 = unsafe;
                                                zzivVar6 = zzivVar3;
                                            }
                                            i86 = i10;
                                            break;
                                        case 22:
                                        case 29:
                                        case 39:
                                        case 43:
                                            zzivVar4 = zzivVar3;
                                            unsafe = unsafe;
                                            i52 = i43;
                                            i53 = i42;
                                            i54 = i13;
                                            i47 = i47;
                                            i48 = i17;
                                            if (i15 == 2) {
                                                iZzm = zziw.zzm(bArr, i52, zzkpVar, zzivVar4);
                                                i43 = i52;
                                                iZzo = iZzm;
                                                zzivVar3 = zzivVar4;
                                                i13 = i54;
                                                i42 = i53;
                                            } else if (i15 == 0) {
                                                i43 = i52;
                                                zzivVar3 = zzivVar4;
                                                i13 = i54;
                                                i42 = i53;
                                                iZzo = zziw.zzl(i48, bArr, i43, i2, zzkpVar, zzivVar);
                                            } else {
                                                i43 = i52;
                                                zzivVar3 = zzivVar4;
                                                i13 = i54;
                                                i42 = i53;
                                                iZzo = i43;
                                            }
                                            if (iZzo != i43) {
                                                i3 = i3;
                                                i7 = iZzo;
                                                zzivVar2 = zzivVar3;
                                                i11 = i48;
                                                i12 = i47;
                                                unsafe2 = unsafe;
                                            } else {
                                                i3 = i3;
                                                i87 = i13;
                                                i2 = i42;
                                                i88 = i48;
                                                i89 = i8;
                                                i90 = i47;
                                                i91 = i9;
                                                unsafe2 = unsafe;
                                                zzivVar6 = zzivVar3;
                                            }
                                            i86 = i10;
                                            break;
                                        case 23:
                                        case 32:
                                        case 40:
                                        case 46:
                                            zzivVar4 = zzivVar3;
                                            unsafe = unsafe;
                                            i52 = i43;
                                            i55 = i47;
                                            i48 = i17;
                                            i53 = i42;
                                            i54 = i13;
                                            if (i15 == 2) {
                                                i47 = i55;
                                                if (i15 == 1) {
                                                    iZzm = i52 + 8;
                                                    int i114 = zziw.zza;
                                                    zzlaVar3 = (zzla) zzkpVar;
                                                    zzlaVar3.zze(zziw.zzf(bArr, i52));
                                                    while (iZzm < i53) {
                                                        iZza4 = zziw.zza(bArr, iZzm, zzivVar4);
                                                        if (i48 == zzivVar4.zza) {
                                                            zzlaVar3.zze(zziw.zzf(bArr, iZza4));
                                                            iZzm = iZza4 + 8;
                                                        }
                                                    }
                                                }
                                                i43 = i52;
                                                zzivVar3 = zzivVar4;
                                                i13 = i54;
                                                i42 = i53;
                                                iZzo = i43;
                                                if (iZzo != i43) {
                                                    i3 = i3;
                                                    i7 = iZzo;
                                                    zzivVar2 = zzivVar3;
                                                    i11 = i48;
                                                    i12 = i47;
                                                    unsafe2 = unsafe;
                                                } else {
                                                    i3 = i3;
                                                    i87 = i13;
                                                    i2 = i42;
                                                    i88 = i48;
                                                    i89 = i8;
                                                    i90 = i47;
                                                    i91 = i9;
                                                    unsafe2 = unsafe;
                                                    zzivVar6 = zzivVar3;
                                                }
                                                i86 = i10;
                                            } else {
                                                int i115 = zziw.zza;
                                                zzlaVar4 = (zzla) zzkpVar;
                                                iZzm = zziw.zzc(bArr, i52, bArr.length, zzivVar4);
                                                int i116 = zzivVar4.zza;
                                                i56 = iZzm + i116;
                                                zzlaVar4.zzf(zzlaVar4.size() + (i116 / 8));
                                                while (iZzm < i56) {
                                                    zzlaVar4.zze(zziw.zzf(bArr, iZzm));
                                                    iZzm += 8;
                                                    i55 = i55;
                                                }
                                                i47 = i55;
                                                if (iZzm != i56) {
                                                    throw new zzkv("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            i43 = i52;
                                            iZzo = iZzm;
                                            zzivVar3 = zzivVar4;
                                            i13 = i54;
                                            i42 = i53;
                                            if (iZzo != i43) {
                                                i3 = i3;
                                                i7 = iZzo;
                                                zzivVar2 = zzivVar3;
                                                i11 = i48;
                                                i12 = i47;
                                                unsafe2 = unsafe;
                                            } else {
                                                i3 = i3;
                                                i87 = i13;
                                                i2 = i42;
                                                i88 = i48;
                                                i89 = i8;
                                                i90 = i47;
                                                i91 = i9;
                                                unsafe2 = unsafe;
                                                zzivVar6 = zzivVar3;
                                            }
                                            i86 = i10;
                                            break;
                                        case 24:
                                        case 31:
                                        case 41:
                                        case 45:
                                            zzivVar5 = zzivVar3;
                                            unsafe = unsafe;
                                            i57 = i43;
                                            i58 = i47;
                                            i48 = i17;
                                            i59 = i42;
                                            i60 = i13;
                                            if (i15 == 2) {
                                                if (i15 == 5) {
                                                    iZzc2 = i57 + 4;
                                                    int i117 = zziw.zza;
                                                    zzkhVar = (zzkh) zzkpVar;
                                                    zzkhVar.zzh(zziw.zze(bArr, i57));
                                                    while (iZzc2 < i59) {
                                                        iZza5 = zziw.zza(bArr, iZzc2, zzivVar5);
                                                        if (i48 == zzivVar5.zza) {
                                                            zzkhVar.zzh(zziw.zze(bArr, iZza5));
                                                            iZzc2 = iZza5 + 4;
                                                        }
                                                    }
                                                }
                                                zzivVar3 = zzivVar5;
                                                i13 = i60;
                                                i42 = i59;
                                                i47 = i58;
                                                i43 = i57;
                                                iZzo = i43;
                                                if (iZzo != i43) {
                                                    i3 = i3;
                                                    i7 = iZzo;
                                                    zzivVar2 = zzivVar3;
                                                    i11 = i48;
                                                    i12 = i47;
                                                    unsafe2 = unsafe;
                                                } else {
                                                    i3 = i3;
                                                    i87 = i13;
                                                    i2 = i42;
                                                    i88 = i48;
                                                    i89 = i8;
                                                    i90 = i47;
                                                    i91 = i9;
                                                    unsafe2 = unsafe;
                                                    zzivVar6 = zzivVar3;
                                                }
                                                i86 = i10;
                                            } else {
                                                int i118 = zziw.zza;
                                                zzkhVar2 = (zzkh) zzkpVar;
                                                iZzc2 = zziw.zzc(bArr, i57, bArr.length, zzivVar5);
                                                int i119 = zzivVar5.zza;
                                                i61 = iZzc2 + i119;
                                                zzkhVar2.zzi(zzkhVar2.size() + (i119 / 4));
                                                while (iZzc2 < i61) {
                                                    zzkhVar2.zzh(zziw.zze(bArr, iZzc2));
                                                    iZzc2 += 4;
                                                }
                                                if (iZzc2 != i61) {
                                                    throw new zzkv("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            zzivVar3 = zzivVar5;
                                            i13 = i60;
                                            i42 = i59;
                                            i47 = i58;
                                            i43 = i57;
                                            iZzo = iZzc2;
                                            if (iZzo != i43) {
                                                i3 = i3;
                                                i7 = iZzo;
                                                zzivVar2 = zzivVar3;
                                                i11 = i48;
                                                i12 = i47;
                                                unsafe2 = unsafe;
                                            } else {
                                                i3 = i3;
                                                i87 = i13;
                                                i2 = i42;
                                                i88 = i48;
                                                i89 = i8;
                                                i90 = i47;
                                                i91 = i9;
                                                unsafe2 = unsafe;
                                                zzivVar6 = zzivVar3;
                                            }
                                            i86 = i10;
                                            break;
                                        case 25:
                                        case 42:
                                            zzivVar5 = zzivVar3;
                                            unsafe = unsafe;
                                            i57 = i43;
                                            i58 = i47;
                                            i48 = i17;
                                            i59 = i42;
                                            i60 = i13;
                                            if (i15 == 2) {
                                                if (i15 == 0) {
                                                    int i120 = zziw.zza;
                                                    zzixVar = (zzix) zzkpVar;
                                                    iZzc2 = zziw.zzd(bArr, i57, zzivVar5);
                                                    if (zzivVar5.zzb != 0) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    zzixVar.zzf(z2);
                                                    while (iZzc2 < i59) {
                                                        iZza6 = zziw.zza(bArr, iZzc2, zzivVar5);
                                                        if (i48 == zzivVar5.zza) {
                                                            iZzc2 = zziw.zzd(bArr, iZza6, zzivVar5);
                                                            if (zzivVar5.zzb != 0) {
                                                                z3 = true;
                                                            } else {
                                                                z3 = false;
                                                            }
                                                            zzixVar.zzf(z3);
                                                        }
                                                    }
                                                }
                                                zzivVar3 = zzivVar5;
                                                i13 = i60;
                                                i42 = i59;
                                                i47 = i58;
                                                i43 = i57;
                                                iZzo = i43;
                                                if (iZzo != i43) {
                                                    i3 = i3;
                                                    i7 = iZzo;
                                                    zzivVar2 = zzivVar3;
                                                    i11 = i48;
                                                    i12 = i47;
                                                    unsafe2 = unsafe;
                                                } else {
                                                    i3 = i3;
                                                    i87 = i13;
                                                    i2 = i42;
                                                    i88 = i48;
                                                    i89 = i8;
                                                    i90 = i47;
                                                    i91 = i9;
                                                    unsafe2 = unsafe;
                                                    zzivVar6 = zzivVar3;
                                                }
                                                i86 = i10;
                                            } else {
                                                int i121 = zziw.zza;
                                                zzixVar2 = (zzix) zzkpVar;
                                                iZzc2 = zziw.zzc(bArr, i57, bArr.length, zzivVar5);
                                                i62 = zzivVar5.zza + iZzc2;
                                                while (iZzc2 < i62) {
                                                    iZzc2 = zziw.zzd(bArr, iZzc2, zzivVar5);
                                                    if (zzivVar5.zzb != 0) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                    zzixVar2.zzf(z4);
                                                }
                                                if (iZzc2 != i62) {
                                                    throw new zzkv("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            zzivVar3 = zzivVar5;
                                            i13 = i60;
                                            i42 = i59;
                                            i47 = i58;
                                            i43 = i57;
                                            iZzo = iZzc2;
                                            if (iZzo != i43) {
                                                i3 = i3;
                                                i7 = iZzo;
                                                zzivVar2 = zzivVar3;
                                                i11 = i48;
                                                i12 = i47;
                                                unsafe2 = unsafe;
                                            } else {
                                                i3 = i3;
                                                i87 = i13;
                                                i2 = i42;
                                                i88 = i48;
                                                i89 = i8;
                                                i90 = i47;
                                                i91 = i9;
                                                unsafe2 = unsafe;
                                                zzivVar6 = zzivVar3;
                                            }
                                            i86 = i10;
                                            break;
                                        case 26:
                                            zzivVar4 = zzivVar3;
                                            unsafe = unsafe;
                                            i48 = i17;
                                            i53 = i42;
                                            i54 = i13;
                                            if (i15 == 2) {
                                                if ((j2 & 536870912) == 0) {
                                                    int i122 = zziw.zza;
                                                    iZzc3 = zziw.zzc(bArr, i43, bArr.length, zzivVar4);
                                                    i67 = zzivVar4.zza;
                                                    if (i67 == 0) {
                                                        obj2 = "";
                                                        zzkpVar.add(obj2);
                                                    } else {
                                                        obj2 = "";
                                                        zzkpVar.add(new String(bArr, iZzc3, i67, StandardCharsets.UTF_8));
                                                        iZzc3 += i67;
                                                    }
                                                    while (iZzc3 < i53) {
                                                        iZza8 = zziw.zza(bArr, iZzc3, zzivVar4);
                                                        if (i48 == zzivVar4.zza) {
                                                            iZzc3 = zziw.zzc(bArr, iZza8, bArr.length, zzivVar4);
                                                            i68 = zzivVar4.zza;
                                                            if (i68 == 0) {
                                                                zzkpVar.add(obj2);
                                                            } else {
                                                                zzkpVar.add(new String(bArr, iZzc3, i68, StandardCharsets.UTF_8));
                                                                iZzc3 += i68;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    int i123 = zziw.zza;
                                                    iZzc3 = zziw.zzc(bArr, i43, bArr.length, zzivVar4);
                                                    i63 = zzivVar4.zza;
                                                    if (i63 == 0) {
                                                        zzkpVar.add("");
                                                    } else {
                                                        i64 = iZzc3 + i63;
                                                        if (zzmm.zza(bArr, iZzc3, i64)) {
                                                            throw new zzkv(str);
                                                        }
                                                        zzkpVar.add(new String(bArr, iZzc3, i63, StandardCharsets.UTF_8));
                                                        iZzc3 = i64;
                                                    }
                                                    while (iZzc3 < i53) {
                                                        iZza7 = zziw.zza(bArr, iZzc3, zzivVar4);
                                                        if (i48 == zzivVar4.zza) {
                                                            iZzc3 = zziw.zzc(bArr, iZza7, bArr.length, zzivVar4);
                                                            i65 = zzivVar4.zza;
                                                            if (i65 == 0) {
                                                                zzkpVar.add("");
                                                            } else {
                                                                i66 = iZzc3 + i65;
                                                                if (zzmm.zza(bArr, iZzc3, i66)) {
                                                                    throw new zzkv(str);
                                                                }
                                                                zzkpVar.add(new String(bArr, iZzc3, i65, StandardCharsets.UTF_8));
                                                                iZzc3 = i66;
                                                            }
                                                        }
                                                    }
                                                }
                                                i43 = i43;
                                                iZzo = iZzc3;
                                                i47 = i47;
                                                zzivVar3 = zzivVar4;
                                                i13 = i54;
                                                i42 = i53;
                                                if (iZzo != i43) {
                                                    i3 = i3;
                                                    i7 = iZzo;
                                                    zzivVar2 = zzivVar3;
                                                    i11 = i48;
                                                    i12 = i47;
                                                    unsafe2 = unsafe;
                                                } else {
                                                    i3 = i3;
                                                    i87 = i13;
                                                    i2 = i42;
                                                    i88 = i48;
                                                    i89 = i8;
                                                    i90 = i47;
                                                    i91 = i9;
                                                    unsafe2 = unsafe;
                                                    zzivVar6 = zzivVar3;
                                                }
                                                i86 = i10;
                                            } else {
                                                i43 = i43;
                                                i47 = i47;
                                                zzivVar3 = zzivVar4;
                                                i13 = i54;
                                                i42 = i53;
                                                iZzo = i43;
                                                if (iZzo != i43) {
                                                    i3 = i3;
                                                    i7 = iZzo;
                                                    zzivVar2 = zzivVar3;
                                                    i11 = i48;
                                                    i12 = i47;
                                                    unsafe2 = unsafe;
                                                } else {
                                                    i3 = i3;
                                                    i87 = i13;
                                                    i2 = i42;
                                                    i88 = i48;
                                                    i89 = i8;
                                                    i90 = i47;
                                                    i91 = i9;
                                                    unsafe2 = unsafe;
                                                    zzivVar6 = zzivVar3;
                                                }
                                                i86 = i10;
                                            }
                                            break;
                                        case 27:
                                            zzivVar3 = zzivVar3;
                                            i42 = i42;
                                            unsafe = unsafe;
                                            i69 = i17;
                                            i13 = i13;
                                            if (i15 == 2) {
                                                this = this;
                                                int iZzn = zziw.zzn(this.zzp(i13), i69, bArr, i43, i2, zzkpVar, zzivVar);
                                                i48 = i69;
                                                i47 = i47;
                                                i13 = i13;
                                                i42 = i42;
                                                iZzo = iZzn;
                                                zzivVar3 = zzivVar3;
                                            } else {
                                                this = this;
                                                i47 = i47;
                                                i48 = i69;
                                                zziv zzivVar7 = zzivVar3;
                                                i42 = i42;
                                                zzivVar3 = zzivVar7;
                                                iZzo = i43;
                                            }
                                            if (iZzo != i43) {
                                                i3 = i3;
                                                i7 = iZzo;
                                                zzivVar2 = zzivVar3;
                                                i11 = i48;
                                                i12 = i47;
                                                unsafe2 = unsafe;
                                            } else {
                                                i3 = i3;
                                                i87 = i13;
                                                i2 = i42;
                                                i88 = i48;
                                                i89 = i8;
                                                i90 = i47;
                                                i91 = i9;
                                                unsafe2 = unsafe;
                                                zzivVar6 = zzivVar3;
                                            }
                                            i86 = i10;
                                            break;
                                        case 28:
                                            zzivVar3 = zzivVar3;
                                            i42 = i42;
                                            unsafe = unsafe;
                                            i69 = i17;
                                            i13 = i13;
                                            if (i15 == 2) {
                                                int i124 = zziw.zza;
                                                iZzc4 = zziw.zzc(bArr, i43, bArr.length, zzivVar3);
                                                i70 = zzivVar3.zza;
                                                if (i70 == 0) {
                                                    zzkpVar.add(zzjf.zza);
                                                } else {
                                                    zzkpVar.add(zzjf.zzj(bArr, iZzc4, i70));
                                                    iZzc4 += i70;
                                                }
                                                while (iZzc4 < i42) {
                                                    iZza9 = zziw.zza(bArr, iZzc4, zzivVar3);
                                                    if (i69 == zzivVar3.zza) {
                                                        iZzo = iZzc4;
                                                        i48 = i69;
                                                        zziv zzivVar8 = zzivVar3;
                                                        i42 = i42;
                                                        zzivVar3 = zzivVar8;
                                                        if (iZzo != i43) {
                                                            i3 = i3;
                                                            i7 = iZzo;
                                                            zzivVar2 = zzivVar3;
                                                            i11 = i48;
                                                            i12 = i47;
                                                            unsafe2 = unsafe;
                                                        } else {
                                                            i3 = i3;
                                                            i87 = i13;
                                                            i2 = i42;
                                                            i88 = i48;
                                                            i89 = i8;
                                                            i90 = i47;
                                                            i91 = i9;
                                                            unsafe2 = unsafe;
                                                            zzivVar6 = zzivVar3;
                                                        }
                                                        i86 = i10;
                                                        break;
                                                    } else {
                                                        iZzc4 = zziw.zzc(bArr, iZza9, bArr.length, zzivVar3);
                                                        i71 = zzivVar3.zza;
                                                        if (i71 == 0) {
                                                            zzkpVar.add(zzjf.zza);
                                                        } else {
                                                            zzkpVar.add(zzjf.zzj(bArr, iZzc4, i71));
                                                            iZzc4 += i71;
                                                        }
                                                    }
                                                }
                                                iZzo = iZzc4;
                                                i48 = i69;
                                                zziv zzivVar9 = zzivVar3;
                                                i42 = i42;
                                                zzivVar3 = zzivVar9;
                                                if (iZzo != i43) {
                                                    i3 = i3;
                                                    i7 = iZzo;
                                                    zzivVar2 = zzivVar3;
                                                    i11 = i48;
                                                    i12 = i47;
                                                    unsafe2 = unsafe;
                                                } else {
                                                    i3 = i3;
                                                    i87 = i13;
                                                    i2 = i42;
                                                    i88 = i48;
                                                    i89 = i8;
                                                    i90 = i47;
                                                    i91 = i9;
                                                    unsafe2 = unsafe;
                                                    zzivVar6 = zzivVar3;
                                                }
                                                i86 = i10;
                                            }
                                            this = this;
                                            i47 = i47;
                                            i48 = i69;
                                            zziv zzivVar10 = zzivVar3;
                                            i42 = i42;
                                            zzivVar3 = zzivVar10;
                                            iZzo = i43;
                                            if (iZzo != i43) {
                                                i3 = i3;
                                                i7 = iZzo;
                                                zzivVar2 = zzivVar3;
                                                i11 = i48;
                                                i12 = i47;
                                                unsafe2 = unsafe;
                                            } else {
                                                i3 = i3;
                                                i87 = i13;
                                                i2 = i42;
                                                i88 = i48;
                                                i89 = i8;
                                                i90 = i47;
                                                i91 = i9;
                                                unsafe2 = unsafe;
                                                zzivVar6 = zzivVar3;
                                            }
                                            i86 = i10;
                                            break;
                                        case 30:
                                        case 44:
                                            i72 = i17;
                                            if (i15 == 2) {
                                                iZzl = zziw.zzm(bArr, i43, zzkpVar, zzivVar3);
                                            } else if (i15 == 0) {
                                                this = this;
                                                i13 = i13;
                                                i47 = i47;
                                                i48 = i72;
                                                iZzo = i43;
                                                if (iZzo != i43) {
                                                    i3 = i3;
                                                    i7 = iZzo;
                                                    zzivVar2 = zzivVar3;
                                                    i11 = i48;
                                                    i12 = i47;
                                                    unsafe2 = unsafe;
                                                } else {
                                                    i3 = i3;
                                                    i87 = i13;
                                                    i2 = i42;
                                                    i88 = i48;
                                                    i89 = i8;
                                                    i90 = i47;
                                                    i91 = i9;
                                                    unsafe2 = unsafe;
                                                    zzivVar6 = zzivVar3;
                                                }
                                                i86 = i10;
                                            } else {
                                                iZzl = zziw.zzl(i72, bArr, i43, i2, zzkpVar, zzivVar);
                                            }
                                            zzklVarZzr = this.zzr(i13);
                                            zzmaVar = this.zzl;
                                            int i125 = zzls.zza;
                                            if (zzklVarZzr != null) {
                                                i73 = iZzl;
                                            } else if (zzkpVar instanceof RandomAccess) {
                                                size2 = zzkpVar.size();
                                                i73 = iZzl;
                                                objZzC2 = null;
                                                i75 = 0;
                                                for (i74 = 0; i74 < size2; i74++) {
                                                    iIntValue2 = ((Integer) zzkpVar.get(i74)).intValue();
                                                    if (zzklVarZzr.zza(iIntValue2)) {
                                                        if (i74 != i75) {
                                                            zzkpVar.set(i75, Integer.valueOf(iIntValue2));
                                                        }
                                                        i75++;
                                                    } else {
                                                        objZzC2 = zzls.zzC(obj, i47, iIntValue2, objZzC2, zzmaVar);
                                                    }
                                                }
                                                if (i75 != size2) {
                                                    zzkpVar.subList(i75, size2).clear();
                                                }
                                            } else {
                                                i73 = iZzl;
                                                it = zzkpVar.iterator();
                                                objZzC = null;
                                                while (it.hasNext()) {
                                                    iIntValue = ((Integer) it.next()).intValue();
                                                    if (!zzklVarZzr.zza(iIntValue)) {
                                                        objZzC = zzls.zzC(obj, i47, iIntValue, objZzC, zzmaVar);
                                                        it.remove();
                                                    }
                                                }
                                            }
                                            iZzo = i73;
                                            i48 = i72;
                                            zziv zzivVar11 = zzivVar3;
                                            i42 = i42;
                                            zzivVar3 = zzivVar11;
                                            if (iZzo != i43) {
                                                i3 = i3;
                                                i7 = iZzo;
                                                zzivVar2 = zzivVar3;
                                                i11 = i48;
                                                i12 = i47;
                                                unsafe2 = unsafe;
                                            } else {
                                                i3 = i3;
                                                i87 = i13;
                                                i2 = i42;
                                                i88 = i48;
                                                i89 = i8;
                                                i90 = i47;
                                                i91 = i9;
                                                unsafe2 = unsafe;
                                                zzivVar6 = zzivVar3;
                                            }
                                            i86 = i10;
                                            break;
                                        case 33:
                                        case 47:
                                            i72 = i17;
                                            if (i15 == 2) {
                                                int i126 = zziw.zza;
                                                zzkhVar4 = (zzkh) zzkpVar;
                                                iZza10 = zziw.zzc(bArr, i43, bArr.length, zzivVar3);
                                                i76 = zzivVar3.zza + iZza10;
                                                while (iZza10 < i76) {
                                                    iZza10 = zziw.zza(bArr, iZza10, zzivVar3);
                                                    int i127 = zzivVar3.zza;
                                                    int i128 = zzjh.zza;
                                                    zzkhVar4.zzh((-(i127 & 1)) ^ (i127 >>> 1));
                                                }
                                                if (iZza10 != i76) {
                                                    throw new zzkv("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else if (i15 == 0) {
                                                i13 = i13;
                                                i47 = i47;
                                                i48 = i72;
                                                iZzo = i43;
                                                if (iZzo != i43) {
                                                    i3 = i3;
                                                    i7 = iZzo;
                                                    zzivVar2 = zzivVar3;
                                                    i11 = i48;
                                                    i12 = i47;
                                                    unsafe2 = unsafe;
                                                } else {
                                                    i3 = i3;
                                                    i87 = i13;
                                                    i2 = i42;
                                                    i88 = i48;
                                                    i89 = i8;
                                                    i90 = i47;
                                                    i91 = i9;
                                                    unsafe2 = unsafe;
                                                    zzivVar6 = zzivVar3;
                                                }
                                                i86 = i10;
                                                break;
                                            } else {
                                                int i129 = zziw.zza;
                                                zzkhVar3 = (zzkh) zzkpVar;
                                                iZza10 = zziw.zza(bArr, i43, zzivVar3);
                                                int i130 = zzivVar3.zza;
                                                int i131 = zzjh.zza;
                                                zzkhVar3.zzh((-(i130 & 1)) ^ (i130 >>> 1));
                                                while (iZza10 < i42) {
                                                    iZza11 = zziw.zza(bArr, iZza10, zzivVar3);
                                                    if (i72 == zzivVar3.zza) {
                                                        iZza10 = zziw.zza(bArr, iZza11, zzivVar3);
                                                        int i132 = zzivVar3.zza;
                                                        zzkhVar3.zzh((-(i132 & 1)) ^ (i132 >>> 1));
                                                    }
                                                }
                                            }
                                            zzivVar3 = zzivVar3;
                                            iZzo = iZza10;
                                            i42 = i42;
                                            unsafe = unsafe;
                                            i13 = i13;
                                            i47 = i47;
                                            i48 = i72;
                                            if (iZzo != i43) {
                                                i3 = i3;
                                                i7 = iZzo;
                                                zzivVar2 = zzivVar3;
                                                i11 = i48;
                                                i12 = i47;
                                                unsafe2 = unsafe;
                                            } else {
                                                i3 = i3;
                                                i87 = i13;
                                                i2 = i42;
                                                i88 = i48;
                                                i89 = i8;
                                                i90 = i47;
                                                i91 = i9;
                                                unsafe2 = unsafe;
                                                zzivVar6 = zzivVar3;
                                            }
                                            i86 = i10;
                                            break;
                                        case 34:
                                        case 48:
                                            if (i15 == 2) {
                                                int i133 = zziw.zza;
                                                zzlaVar6 = (zzla) zzkpVar;
                                                iZzc5 = zziw.zzc(bArr, i43, bArr.length, zzivVar3);
                                                i77 = zzivVar3.zza + iZzc5;
                                                while (iZzc5 < i77) {
                                                    iZzc5 = zziw.zzd(bArr, iZzc5, zzivVar3);
                                                    long j5 = zzivVar3.zzb;
                                                    int i134 = zzjh.zza;
                                                    zzlaVar6.zze((j5 >>> 1) ^ (-(j5 & 1)));
                                                }
                                                if (iZzc5 == i77) {
                                                    throw new zzkv("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zzivVar3 = zzivVar3;
                                                iZzo = iZzc5;
                                                i42 = i42;
                                                unsafe = unsafe;
                                                i13 = i13;
                                                i47 = i47;
                                                i48 = i17;
                                            } else if (i15 == 0) {
                                                int i135 = zziw.zza;
                                                zzlaVar5 = (zzla) zzkpVar;
                                                iZza10 = zziw.zzd(bArr, i43, zzivVar3);
                                                long j6 = zzivVar3.zzb;
                                                int i136 = zzjh.zza;
                                                zzlaVar5.zze((-(j6 & 1)) ^ (j6 >>> 1));
                                                while (true) {
                                                    if (iZza10 < i42) {
                                                        iZza12 = zziw.zza(bArr, iZza10, zzivVar3);
                                                        i72 = i17;
                                                        if (i72 == zzivVar3.zza) {
                                                            iZza10 = zziw.zzd(bArr, iZza12, zzivVar3);
                                                            long j7 = zzivVar3.zzb;
                                                            zzlaVar5.zze((-(j7 & 1)) ^ (j7 >>> 1));
                                                            i17 = i72;
                                                        }
                                                    } else {
                                                        i72 = i17;
                                                    }
                                                }
                                                zzivVar3 = zzivVar3;
                                                iZzo = iZza10;
                                                i42 = i42;
                                                unsafe = unsafe;
                                                i13 = i13;
                                                i47 = i47;
                                                i48 = i72;
                                            } else {
                                                zzivVar3 = zzivVar3;
                                                i42 = i42;
                                                unsafe = unsafe;
                                                i13 = i13;
                                                i47 = i47;
                                                i48 = i17;
                                                iZzo = i43;
                                            }
                                            if (iZzo != i43) {
                                                i3 = i3;
                                                i7 = iZzo;
                                                zzivVar2 = zzivVar3;
                                                i11 = i48;
                                                i12 = i47;
                                                unsafe2 = unsafe;
                                            } else {
                                                i3 = i3;
                                                i87 = i13;
                                                i2 = i42;
                                                i88 = i48;
                                                i89 = i8;
                                                i90 = i47;
                                                i91 = i9;
                                                unsafe2 = unsafe;
                                                zzivVar6 = zzivVar3;
                                            }
                                            i86 = i10;
                                            break;
                                        default:
                                            zzivVar3 = zzivVar3;
                                            i42 = i42;
                                            unsafe = unsafe;
                                            i13 = i13;
                                            i47 = i47;
                                            i48 = i17;
                                            if (i15 == 3) {
                                                i78 = (i48 & (-8)) | 4;
                                                zzlrVarZzp = this.zzp(i13);
                                                iZzo = zziw.zzi(zzlrVarZzp, bArr, i43, i2, i78, zzivVar);
                                                zzkpVar.add(zzivVar3.zzc);
                                                while (iZzo < i42) {
                                                    iZza13 = zziw.zza(bArr, iZzo, zzivVar3);
                                                    if (i48 == zzivVar3.zza) {
                                                        iZzo = zziw.zzi(zzlrVarZzp, bArr, iZza13, i2, i78, zzivVar);
                                                        zzkpVar.add(zzivVar3.zzc);
                                                    }
                                                }
                                            } else {
                                                iZzo = i43;
                                            }
                                            if (iZzo != i43) {
                                                i3 = i3;
                                                i7 = iZzo;
                                                zzivVar2 = zzivVar3;
                                                i11 = i48;
                                                i12 = i47;
                                                unsafe2 = unsafe;
                                            } else {
                                                i3 = i3;
                                                i87 = i13;
                                                i2 = i42;
                                                i88 = i48;
                                                i89 = i8;
                                                i90 = i47;
                                                i91 = i9;
                                                unsafe2 = unsafe;
                                                zzivVar6 = zzivVar3;
                                            }
                                            i86 = i10;
                                            break;
                                    }
                                } else {
                                    zzivVar2 = zzivVar3;
                                    i44 = i13;
                                    i90 = i47;
                                    i45 = i17;
                                    if (i18 == 50) {
                                        unsafe2 = unsafe;
                                        j3 = iArr[i44 + 2] & 1048575;
                                        switch (i18) {
                                            case 51:
                                                zzivVar2 = zzivVar2;
                                                unsafe2 = unsafe2;
                                                i11 = i45;
                                                i79 = i43;
                                                i12 = i90;
                                                i44 = i44;
                                                if (i15 == 1) {
                                                    iZzo = i79 + 8;
                                                    unsafe2.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(zziw.zzf(bArr, i79))));
                                                    unsafe2.putInt(obj, j3, i12);
                                                } else {
                                                    iZzo = i79;
                                                }
                                                if (iZzo != i79) {
                                                    this = this;
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i88 = i11;
                                                    i90 = i12;
                                                    i86 = 0;
                                                    i89 = i8;
                                                    i87 = i44;
                                                    i91 = i9;
                                                    zzivVar6 = zzivVar2;
                                                } else {
                                                    i3 = i3;
                                                    i7 = iZzo;
                                                    i13 = i44;
                                                }
                                                break;
                                            case 52:
                                                zzivVar2 = zzivVar2;
                                                unsafe2 = unsafe2;
                                                i11 = i45;
                                                i79 = i43;
                                                i12 = i90;
                                                i44 = i44;
                                                if (i15 == 5) {
                                                    iZzo = i79 + 4;
                                                    unsafe2.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(zziw.zze(bArr, i79))));
                                                    unsafe2.putInt(obj, j3, i12);
                                                } else {
                                                    iZzo = i79;
                                                }
                                                if (iZzo != i79) {
                                                    this = this;
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i88 = i11;
                                                    i90 = i12;
                                                    i86 = 0;
                                                    i89 = i8;
                                                    i87 = i44;
                                                    i91 = i9;
                                                    zzivVar6 = zzivVar2;
                                                } else {
                                                    i3 = i3;
                                                    i7 = iZzo;
                                                    i13 = i44;
                                                }
                                                break;
                                            case 53:
                                            case 54:
                                                zzivVar2 = zzivVar2;
                                                unsafe2 = unsafe2;
                                                i11 = i45;
                                                i79 = i43;
                                                i12 = i90;
                                                i44 = i44;
                                                if (i15 == 0) {
                                                    iZzd2 = zziw.zzd(bArr, i79, zzivVar2);
                                                    unsafe2.putObject(obj, j, Long.valueOf(zzivVar2.zzb));
                                                    unsafe2.putInt(obj, j3, i12);
                                                    iZzo = iZzd2;
                                                } else {
                                                    iZzo = i79;
                                                }
                                                if (iZzo != i79) {
                                                    this = this;
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i88 = i11;
                                                    i90 = i12;
                                                    i86 = 0;
                                                    i89 = i8;
                                                    i87 = i44;
                                                    i91 = i9;
                                                    zzivVar6 = zzivVar2;
                                                } else {
                                                    i3 = i3;
                                                    i7 = iZzo;
                                                    i13 = i44;
                                                }
                                                break;
                                            case 55:
                                            case 62:
                                                zzivVar2 = zzivVar2;
                                                unsafe2 = unsafe2;
                                                i11 = i45;
                                                i79 = i43;
                                                i12 = i90;
                                                i44 = i44;
                                                if (i15 == 0) {
                                                    iZzd2 = zziw.zza(bArr, i79, zzivVar2);
                                                    unsafe2.putObject(obj, j, Integer.valueOf(zzivVar2.zza));
                                                    unsafe2.putInt(obj, j3, i12);
                                                    iZzo = iZzd2;
                                                } else {
                                                    iZzo = i79;
                                                }
                                                if (iZzo != i79) {
                                                    this = this;
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i88 = i11;
                                                    i90 = i12;
                                                    i86 = 0;
                                                    i89 = i8;
                                                    i87 = i44;
                                                    i91 = i9;
                                                    zzivVar6 = zzivVar2;
                                                } else {
                                                    i3 = i3;
                                                    i7 = iZzo;
                                                    i13 = i44;
                                                }
                                                break;
                                            case 56:
                                            case 65:
                                                zzivVar2 = zzivVar2;
                                                unsafe2 = unsafe2;
                                                i11 = i45;
                                                i79 = i43;
                                                i12 = i90;
                                                i44 = i44;
                                                if (i15 == 1) {
                                                    iZzo = i79 + 8;
                                                    unsafe2.putObject(obj, j, Long.valueOf(zziw.zzf(bArr, i79)));
                                                    unsafe2.putInt(obj, j3, i12);
                                                } else {
                                                    iZzo = i79;
                                                }
                                                if (iZzo != i79) {
                                                    this = this;
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i88 = i11;
                                                    i90 = i12;
                                                    i86 = 0;
                                                    i89 = i8;
                                                    i87 = i44;
                                                    i91 = i9;
                                                    zzivVar6 = zzivVar2;
                                                } else {
                                                    i3 = i3;
                                                    i7 = iZzo;
                                                    i13 = i44;
                                                }
                                                break;
                                            case 57:
                                            case 64:
                                                zzivVar2 = zzivVar2;
                                                unsafe2 = unsafe2;
                                                i11 = i45;
                                                i79 = i43;
                                                i12 = i90;
                                                i44 = i44;
                                                if (i15 == 5) {
                                                    iZzo = i79 + 4;
                                                    unsafe2.putObject(obj, j, Integer.valueOf(zziw.zze(bArr, i79)));
                                                    unsafe2.putInt(obj, j3, i12);
                                                } else {
                                                    iZzo = i79;
                                                }
                                                if (iZzo != i79) {
                                                    this = this;
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i88 = i11;
                                                    i90 = i12;
                                                    i86 = 0;
                                                    i89 = i8;
                                                    i87 = i44;
                                                    i91 = i9;
                                                    zzivVar6 = zzivVar2;
                                                } else {
                                                    i3 = i3;
                                                    i7 = iZzo;
                                                    i13 = i44;
                                                }
                                                break;
                                            case 58:
                                                zzivVar2 = zzivVar2;
                                                unsafe2 = unsafe2;
                                                i11 = i45;
                                                i79 = i43;
                                                i12 = i90;
                                                i44 = i44;
                                                if (i15 == 0) {
                                                    iZzd2 = zziw.zzd(bArr, i79, zzivVar2);
                                                    if (zzivVar2.zzb != 0) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = false;
                                                    }
                                                    unsafe2.putObject(obj, j, Boolean.valueOf(z5));
                                                    unsafe2.putInt(obj, j3, i12);
                                                    iZzo = iZzd2;
                                                } else {
                                                    iZzo = i79;
                                                }
                                                if (iZzo != i79) {
                                                    this = this;
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i88 = i11;
                                                    i90 = i12;
                                                    i86 = 0;
                                                    i89 = i8;
                                                    i87 = i44;
                                                    i91 = i9;
                                                    zzivVar6 = zzivVar2;
                                                } else {
                                                    i3 = i3;
                                                    i7 = iZzo;
                                                    i13 = i44;
                                                }
                                                break;
                                            case 59:
                                                zzivVar2 = zzivVar2;
                                                unsafe2 = unsafe2;
                                                i11 = i45;
                                                i79 = i43;
                                                i12 = i90;
                                                i44 = i44;
                                                if (i15 == 2) {
                                                    iZzo = zziw.zzc(bArr, i79, bArr.length, zzivVar2);
                                                    i80 = zzivVar2.zza;
                                                    if (i80 == 0) {
                                                        unsafe2.putObject(obj, j, "");
                                                    } else {
                                                        i81 = iZzo + i80;
                                                        if ((i16 & 536870912) == 0 && !zzmm.zza(bArr, iZzo, i81)) {
                                                            throw new zzkv(str);
                                                        }
                                                        unsafe2.putObject(obj, j, new String(bArr, iZzo, i80, StandardCharsets.UTF_8));
                                                        iZzo = i81;
                                                    }
                                                    unsafe2.putInt(obj, j3, i12);
                                                } else {
                                                    iZzo = i79;
                                                }
                                                if (iZzo != i79) {
                                                    this = this;
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i88 = i11;
                                                    i90 = i12;
                                                    i86 = 0;
                                                    i89 = i8;
                                                    i87 = i44;
                                                    i91 = i9;
                                                    zzivVar6 = zzivVar2;
                                                } else {
                                                    i3 = i3;
                                                    i7 = iZzo;
                                                    i13 = i44;
                                                }
                                                break;
                                            case 60:
                                                i82 = i45;
                                                i83 = i43;
                                                i12 = i90;
                                                if (i15 == 2) {
                                                    Object objZzu = this.zzu(obj, i12, i44);
                                                    unsafe2 = unsafe2;
                                                    iZzo = zziw.zzj(objZzu, this.zzp(i44), bArr, i83, i2, zzivVar);
                                                    this.zzv(obj, i12, i44, objZzu);
                                                    i11 = i82;
                                                    i44 = i44;
                                                    zzivVar2 = zzivVar2;
                                                    i79 = i83;
                                                } else {
                                                    i11 = i82;
                                                    i79 = i83;
                                                    iZzo = i79;
                                                }
                                                if (iZzo != i79) {
                                                    this = this;
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i88 = i11;
                                                    i90 = i12;
                                                    i86 = 0;
                                                    i89 = i8;
                                                    i87 = i44;
                                                    i91 = i9;
                                                    zzivVar6 = zzivVar2;
                                                } else {
                                                    i3 = i3;
                                                    i7 = iZzo;
                                                    i13 = i44;
                                                }
                                                break;
                                            case 61:
                                                i82 = i45;
                                                i83 = i43;
                                                i12 = i90;
                                                if (i15 == 2) {
                                                    iZzg = zziw.zzg(bArr, i83, zzivVar2);
                                                    unsafe2.putObject(obj, j, zzivVar2.zzc);
                                                    unsafe2.putInt(obj, j3, i12);
                                                    i44 = i44;
                                                    iZzo = iZzg;
                                                    zzivVar2 = zzivVar2;
                                                    unsafe2 = unsafe2;
                                                    i11 = i82;
                                                    i79 = i83;
                                                    if (iZzo != i79) {
                                                        this = this;
                                                        i2 = i2;
                                                        i3 = i3;
                                                        i88 = i11;
                                                        i90 = i12;
                                                        i86 = 0;
                                                        i89 = i8;
                                                        i87 = i44;
                                                        i91 = i9;
                                                        zzivVar6 = zzivVar2;
                                                    } else {
                                                        i3 = i3;
                                                        i7 = iZzo;
                                                        i13 = i44;
                                                    }
                                                } else {
                                                    i11 = i82;
                                                    i79 = i83;
                                                    iZzo = i79;
                                                    if (iZzo != i79) {
                                                        this = this;
                                                        i2 = i2;
                                                        i3 = i3;
                                                        i88 = i11;
                                                        i90 = i12;
                                                        i86 = 0;
                                                        i89 = i8;
                                                        i87 = i44;
                                                        i91 = i9;
                                                        zzivVar6 = zzivVar2;
                                                    } else {
                                                        i3 = i3;
                                                        i7 = iZzo;
                                                        i13 = i44;
                                                    }
                                                }
                                                break;
                                            case 63:
                                                i83 = i43;
                                                i84 = i45;
                                                i12 = i90;
                                                if (i15 == 0) {
                                                    iZzg = zziw.zza(bArr, i83, zzivVar2);
                                                    i85 = zzivVar2.zza;
                                                    zzklVarZzr2 = this.zzr(i44);
                                                    if (zzklVarZzr2 != null || zzklVarZzr2.zza(i85)) {
                                                        i82 = i84;
                                                        unsafe2.putObject(obj, j, Integer.valueOf(i85));
                                                        unsafe2.putInt(obj, j3, i12);
                                                    } else {
                                                        i82 = i84;
                                                        zzg(obj).zzk(i82, Long.valueOf(i85));
                                                    }
                                                    i44 = i44;
                                                    iZzo = iZzg;
                                                    zzivVar2 = zzivVar2;
                                                    unsafe2 = unsafe2;
                                                    i11 = i82;
                                                    i79 = i83;
                                                    if (iZzo != i79) {
                                                        this = this;
                                                        i2 = i2;
                                                        i3 = i3;
                                                        i88 = i11;
                                                        i90 = i12;
                                                        i86 = 0;
                                                        i89 = i8;
                                                        i87 = i44;
                                                        i91 = i9;
                                                        zzivVar6 = zzivVar2;
                                                    } else {
                                                        i3 = i3;
                                                        i7 = iZzo;
                                                        i13 = i44;
                                                    }
                                                }
                                                i44 = i44;
                                                zzivVar2 = zzivVar2;
                                                unsafe2 = unsafe2;
                                                i11 = i84;
                                                i79 = i83;
                                                iZzo = i79;
                                                if (iZzo != i79) {
                                                    this = this;
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i88 = i11;
                                                    i90 = i12;
                                                    i86 = 0;
                                                    i89 = i8;
                                                    i87 = i44;
                                                    i91 = i9;
                                                    zzivVar6 = zzivVar2;
                                                } else {
                                                    i3 = i3;
                                                    i7 = iZzo;
                                                    i13 = i44;
                                                }
                                                break;
                                            case 66:
                                                i83 = i43;
                                                i84 = i45;
                                                i12 = i90;
                                                if (i15 == 0) {
                                                    iZza14 = zziw.zza(bArr, i83, zzivVar2);
                                                    int i137 = zzivVar2.zza;
                                                    int i138 = zzjh.zza;
                                                    unsafe2.putObject(obj, j, Integer.valueOf((-(i137 & 1)) ^ (i137 >>> 1)));
                                                    unsafe2.putInt(obj, j3, i12);
                                                    iZzo = iZza14;
                                                    i11 = i84;
                                                    i79 = i83;
                                                    if (iZzo != i79) {
                                                        this = this;
                                                        i2 = i2;
                                                        i3 = i3;
                                                        i88 = i11;
                                                        i90 = i12;
                                                        i86 = 0;
                                                        i89 = i8;
                                                        i87 = i44;
                                                        i91 = i9;
                                                        zzivVar6 = zzivVar2;
                                                    } else {
                                                        i3 = i3;
                                                        i7 = iZzo;
                                                        i13 = i44;
                                                    }
                                                }
                                                i44 = i44;
                                                zzivVar2 = zzivVar2;
                                                unsafe2 = unsafe2;
                                                i11 = i84;
                                                i79 = i83;
                                                iZzo = i79;
                                                if (iZzo != i79) {
                                                    this = this;
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i88 = i11;
                                                    i90 = i12;
                                                    i86 = 0;
                                                    i89 = i8;
                                                    i87 = i44;
                                                    i91 = i9;
                                                    zzivVar6 = zzivVar2;
                                                } else {
                                                    i3 = i3;
                                                    i7 = iZzo;
                                                    i13 = i44;
                                                }
                                                break;
                                            case 67:
                                                i83 = i43;
                                                i84 = i45;
                                                i12 = i90;
                                                if (i15 == 0) {
                                                    iZza14 = zziw.zzd(bArr, i83, zzivVar2);
                                                    long j8 = zzivVar2.zzb;
                                                    int i139 = zzjh.zza;
                                                    unsafe2.putObject(obj, j, Long.valueOf((j8 >>> 1) ^ (-(j8 & 1))));
                                                    unsafe2.putInt(obj, j3, i12);
                                                    iZzo = iZza14;
                                                    i11 = i84;
                                                    i79 = i83;
                                                    if (iZzo != i79) {
                                                        this = this;
                                                        i2 = i2;
                                                        i3 = i3;
                                                        i88 = i11;
                                                        i90 = i12;
                                                        i86 = 0;
                                                        i89 = i8;
                                                        i87 = i44;
                                                        i91 = i9;
                                                        zzivVar6 = zzivVar2;
                                                    } else {
                                                        i3 = i3;
                                                        i7 = iZzo;
                                                        i13 = i44;
                                                    }
                                                }
                                                i44 = i44;
                                                zzivVar2 = zzivVar2;
                                                unsafe2 = unsafe2;
                                                i11 = i84;
                                                i79 = i83;
                                                iZzo = i79;
                                                if (iZzo != i79) {
                                                    this = this;
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i88 = i11;
                                                    i90 = i12;
                                                    i86 = 0;
                                                    i89 = i8;
                                                    i87 = i44;
                                                    i91 = i9;
                                                    zzivVar6 = zzivVar2;
                                                } else {
                                                    i3 = i3;
                                                    i7 = iZzo;
                                                    i13 = i44;
                                                }
                                                break;
                                            case 68:
                                                if (i15 == 3) {
                                                    Object objZzu2 = this.zzu(obj, i90, i44);
                                                    i84 = i45;
                                                    i83 = i43;
                                                    int iZzk2 = zziw.zzk(objZzu2, this.zzp(i44), bArr, i43, i2, (i45 & (-8)) | 4, zzivVar);
                                                    this.zzv(obj, i90, i44, objZzu2);
                                                    i12 = i90;
                                                    iZzo = iZzk2;
                                                    i11 = i84;
                                                    i79 = i83;
                                                    if (iZzo != i79) {
                                                        this = this;
                                                        i2 = i2;
                                                        i3 = i3;
                                                        i88 = i11;
                                                        i90 = i12;
                                                        i86 = 0;
                                                        i89 = i8;
                                                        i87 = i44;
                                                        i91 = i9;
                                                        zzivVar6 = zzivVar2;
                                                    } else {
                                                        i3 = i3;
                                                        i7 = iZzo;
                                                        i13 = i44;
                                                    }
                                                    break;
                                                }
                                            default:
                                                zzivVar2 = zzivVar2;
                                                unsafe2 = unsafe2;
                                                i11 = i45;
                                                i79 = i43;
                                                i12 = i90;
                                                i44 = i44;
                                                iZzo = i79;
                                                if (iZzo != i79) {
                                                    this = this;
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i88 = i11;
                                                    i90 = i12;
                                                    i86 = 0;
                                                    i89 = i8;
                                                    i87 = i44;
                                                    i91 = i9;
                                                    zzivVar6 = zzivVar2;
                                                } else {
                                                    i3 = i3;
                                                    i7 = iZzo;
                                                    i13 = i44;
                                                }
                                                break;
                                        }
                                    } else {
                                        if (i15 == 2) {
                                            Object objZzq = this.zzq(i44);
                                            object = unsafe.getObject(obj, j);
                                            if (!((zzlc) object).zze()) {
                                                zzlc zzlcVarZzc = zzlc.zza().zzc();
                                                zzld.zza(zzlcVarZzc, object);
                                                unsafe.putObject(obj, j, zzlcVarZzc);
                                            }
                                            throw null;
                                        }
                                        unsafe = unsafe;
                                    }
                                }
                            } else if (i15 == 2) {
                                zzkpVarZzg = (zzkp) unsafe.getObject(obj, j);
                                if (!zzkpVarZzg.zza()) {
                                    size = zzkpVarZzg.size();
                                    if (size == 0) {
                                        i46 = 10;
                                    } else {
                                        i46 = size + size;
                                    }
                                    zzkpVarZzg = zzkpVarZzg.zzg(i46);
                                    unsafe.putObject(obj, j, zzkpVarZzg);
                                }
                                i3 = i3;
                                zzivVar6 = zzivVar3;
                                iZzo = zziw.zzn(this.zzp(i87), i17, bArr, i43, i2, zzkpVarZzg, zzivVar);
                                i2 = i42;
                                unsafe2 = unsafe;
                                i86 = 0;
                                i88 = i17;
                                i89 = i8;
                                i91 = i9;
                            } else {
                                zzivVar2 = zzivVar3;
                                i44 = i87;
                                i45 = i17;
                            }
                            i13 = i44;
                            zzivVar2 = zzivVar2;
                            i7 = i43;
                            unsafe2 = unsafe;
                            i11 = i45;
                            i12 = i90;
                        }
                    }
                    if (i11 == i3 || i3 == 0) {
                        if (this.zzh) {
                            zzjsVar = zzivVar2.zzd;
                            int i140 = zzjs.zzb;
                            int i141 = zziu.zza;
                            if (zzjsVar != zzjs.zza) {
                                zzlhVar = this.zzg;
                                int i142 = zziw.zza;
                                if (zzjsVar.zzb(zzlhVar, i12) == null) {
                                    throw null;
                                }
                                i14 = i11;
                                iZzo = zziw.zzo(i11, bArr, i7, i2, zzg(obj), zzivVar);
                            } else {
                                i14 = i11;
                                iZzo = zziw.zzo(i14, bArr, i7, i2, zzg(obj), zzivVar);
                            }
                        } else {
                            i14 = i11;
                            iZzo = zziw.zzo(i14, bArr, i7, i2, zzg(obj), zzivVar);
                        }
                        i2 = i2;
                        i87 = i13;
                        i90 = i12;
                        i88 = i14;
                        i89 = i8;
                        i91 = i9;
                        i3 = i3;
                        this = this;
                        zzivVar6 = zzivVar2;
                        i86 = i10;
                    } else {
                        i4 = 1048575;
                        zzlkVar = this;
                        iZzo = i7;
                        i88 = i11;
                        i89 = i8;
                        i91 = i9;
                    }
                }
                i87 = iZzK;
                i6 = -1;
                if (i87 == i6) {
                    i7 = iZzb;
                    i8 = i89;
                    i9 = i91;
                    i10 = i86;
                    zzivVar2 = zzivVar6;
                    i3 = i3;
                    i11 = i5;
                    i12 = i94;
                    i13 = i10;
                } else {
                    i15 = i5 & 7;
                    iArr = this.zzc;
                    i16 = iArr[i87 + 1];
                    i17 = i5;
                    i18 = (i16 >>> 20) & 255;
                    j = i16 & 1048575;
                    i90 = i94;
                    str = "Protocol message had invalid UTF-8.";
                    if (i18 <= 17) {
                        int i912 = iArr[i87 + 2];
                        i19 = 1 << (i912 >>> 20);
                        i20 = 1048575;
                        i21 = i912 & 1048575;
                        if (i21 != i91) {
                            if (i91 != 1048575) {
                                unsafe2.putInt(obj, i91, i89);
                                i40 = i21;
                                i20 = 1048575;
                            } else {
                                i40 = i21;
                            }
                            if (i40 == i20) {
                                i41 = 0;
                            } else {
                                i41 = unsafe2.getInt(obj, i40);
                            }
                            i9 = i40;
                            i89 = i41;
                        } else {
                            i9 = i91;
                        }
                        switch (i18) {
                            case 0:
                                i22 = iZzb;
                                i23 = i87;
                                i24 = i17;
                                i25 = 0;
                                if (i15 == 1) {
                                    iZzo = i22 + 8;
                                    i89 |= i19;
                                    zzmh.zzk(obj, j, Double.longBitsToDouble(zziw.zzf(bArr, i22)));
                                    i87 = i23;
                                    i88 = i24;
                                    i86 = i25;
                                    i91 = i9;
                                } else {
                                    i87 = i23;
                                    i10 = i25;
                                    i17 = i24;
                                    zzivVar2 = zzivVar6;
                                    i13 = i87;
                                    i7 = i22;
                                    unsafe2 = unsafe2;
                                    i8 = i89;
                                    i11 = i17;
                                    i12 = i90;
                                }
                                break;
                            case 1:
                                i22 = iZzb;
                                i23 = i87;
                                i24 = i17;
                                i25 = 0;
                                if (i15 == 5) {
                                    iZzo = i22 + 4;
                                    i89 |= i19;
                                    zzmh.zzi(obj, j, Float.intBitsToFloat(zziw.zze(bArr, i22)));
                                    i87 = i23;
                                    i88 = i24;
                                    i86 = i25;
                                    i91 = i9;
                                } else {
                                    i87 = i23;
                                    i10 = i25;
                                    i17 = i24;
                                    zzivVar2 = zzivVar6;
                                    i13 = i87;
                                    i7 = i22;
                                    unsafe2 = unsafe2;
                                    i8 = i89;
                                    i11 = i17;
                                    i12 = i90;
                                }
                                break;
                            case 2:
                            case 3:
                                i22 = iZzb;
                                i23 = i87;
                                i24 = i17;
                                i25 = 0;
                                if (i15 == 0) {
                                    i26 = i19 | i89;
                                    iZzd = zziw.zzd(bArr, i22, zzivVar6);
                                    unsafe2.putLong(obj, j, zzivVar6.zzb);
                                    i87 = i23;
                                    i88 = i24;
                                    i89 = i26;
                                    iZzo = iZzd;
                                    i86 = i25;
                                    i91 = i9;
                                } else {
                                    i87 = i23;
                                    i10 = i25;
                                    i17 = i24;
                                    zzivVar2 = zzivVar6;
                                    i13 = i87;
                                    i7 = i22;
                                    unsafe2 = unsafe2;
                                    i8 = i89;
                                    i11 = i17;
                                    i12 = i90;
                                }
                                break;
                            case 4:
                            case 11:
                                i22 = iZzb;
                                i23 = i87;
                                i24 = i17;
                                i25 = 0;
                                if (i15 == 0) {
                                    i89 |= i19;
                                    iZzo = zziw.zza(bArr, i22, zzivVar6);
                                    unsafe2.putInt(obj, j, zzivVar6.zza);
                                    i87 = i23;
                                    i88 = i24;
                                    i86 = i25;
                                    i91 = i9;
                                } else {
                                    i87 = i23;
                                    i10 = i25;
                                    i17 = i24;
                                    zzivVar2 = zzivVar6;
                                    i13 = i87;
                                    i7 = i22;
                                    unsafe2 = unsafe2;
                                    i8 = i89;
                                    i11 = i17;
                                    i12 = i90;
                                }
                                break;
                            case 5:
                            case 14:
                                i22 = iZzb;
                                i23 = i87;
                                i24 = i17;
                                i25 = 0;
                                if (i15 == 1) {
                                    iZzd = i22 + 8;
                                    i26 = i19 | i89;
                                    unsafe2.putLong(obj, j, zziw.zzf(bArr, i22));
                                    i87 = i23;
                                    i88 = i24;
                                    i89 = i26;
                                    iZzo = iZzd;
                                    i86 = i25;
                                    i91 = i9;
                                } else {
                                    i87 = i23;
                                    i10 = i25;
                                    i17 = i24;
                                    zzivVar2 = zzivVar6;
                                    i13 = i87;
                                    i7 = i22;
                                    unsafe2 = unsafe2;
                                    i8 = i89;
                                    i11 = i17;
                                    i12 = i90;
                                }
                                break;
                            case 6:
                            case 13:
                                i22 = iZzb;
                                i23 = i87;
                                i24 = i17;
                                i25 = 0;
                                if (i15 == 5) {
                                    iZzo = i22 + 4;
                                    i89 |= i19;
                                    unsafe2.putInt(obj, j, zziw.zze(bArr, i22));
                                    i87 = i23;
                                    i88 = i24;
                                    i86 = i25;
                                    i91 = i9;
                                } else {
                                    i87 = i23;
                                    i10 = i25;
                                    i17 = i24;
                                    zzivVar2 = zzivVar6;
                                    i13 = i87;
                                    i7 = i22;
                                    unsafe2 = unsafe2;
                                    i8 = i89;
                                    i11 = i17;
                                    i12 = i90;
                                }
                                break;
                            case 7:
                                i22 = iZzb;
                                i23 = i87;
                                i24 = i17;
                                i25 = 0;
                                if (i15 == 0) {
                                    i89 |= i19;
                                    iZzo = zziw.zzd(bArr, i22, zzivVar6);
                                    if (zzivVar6.zzb != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    zzmh.zzg(obj, j, z);
                                    i87 = i23;
                                    i88 = i24;
                                    i86 = i25;
                                    i91 = i9;
                                } else {
                                    i87 = i23;
                                    i10 = i25;
                                    i17 = i24;
                                    zzivVar2 = zzivVar6;
                                    i13 = i87;
                                    i7 = i22;
                                    unsafe2 = unsafe2;
                                    i8 = i89;
                                    i11 = i17;
                                    i12 = i90;
                                }
                                break;
                            case 8:
                                i22 = iZzb;
                                i27 = i87;
                                i28 = i17;
                                if (i15 == 2) {
                                    i29 = i89 | i19;
                                    if ((i16 & 536870912) != 0) {
                                        int i913 = zziw.zza;
                                        length = bArr.length;
                                        iZzc = zziw.zzc(bArr, i22, length, zzivVar6);
                                        i33 = zzivVar6.zza;
                                        if (i33 == 0) {
                                            zzivVar6.zzc = "";
                                            iZzo = iZzc;
                                            i30 = i29;
                                            i31 = 0;
                                        } else {
                                            str2 = "";
                                            int i914 = zzmm.zza;
                                            if (i33 == 0) {
                                                i30 = i29;
                                                i31 = 0;
                                            } else {
                                                if ((((length - iZzc) - i33) | iZzc | i33) >= 0) {
                                                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iZzc), Integer.valueOf(i33)));
                                                }
                                                i34 = iZzc + i33;
                                                cArr = new char[i33];
                                                i35 = 0;
                                                while (iZzc < i34) {
                                                    b3 = bArr[iZzc];
                                                    if (zzmi.zza(b3)) {
                                                        iZzc++;
                                                        cArr[i35] = (char) b3;
                                                        i35++;
                                                    } else {
                                                        while (iZzc < i34) {
                                                            i36 = iZzc + 1;
                                                            b = bArr[iZzc];
                                                            if (zzmi.zza(b)) {
                                                                i37 = i35 + 1;
                                                                cArr[i35] = (char) b;
                                                                iZzc = i36;
                                                                while (true) {
                                                                    i35 = i37;
                                                                    if (iZzc < i34) {
                                                                    }
                                                                    b2 = bArr[iZzc];
                                                                    if (zzmi.zza(b2)) {
                                                                    }
                                                                    iZzc++;
                                                                    i37 = i35 + 1;
                                                                    cArr[i35] = (char) b2;
                                                                    break;
                                                                    break;
                                                                }
                                                            } else if (b < -32) {
                                                                i38 = i29;
                                                                str3 = str;
                                                                if (b < -16) {
                                                                    if (i36 < i34 - 1) {
                                                                        throw new zzkv(str3);
                                                                    }
                                                                    int i915 = i36 + 1;
                                                                    zzmi.zzc(b, bArr[i36], bArr[i915], cArr, i35);
                                                                    i35++;
                                                                    str = str3;
                                                                    i29 = i38;
                                                                    iZzc = i915 + 1;
                                                                } else {
                                                                    if (i36 < i34 - 2) {
                                                                        throw new zzkv(str3);
                                                                    }
                                                                    int i916 = i36 + 1;
                                                                    byte b6 = bArr[i36];
                                                                    int i1010 = i916 + 1;
                                                                    zzmi.zzd(b, b6, bArr[i916], bArr[i1010], cArr, i35);
                                                                    i35 += 2;
                                                                    iZzc = i1010 + 1;
                                                                    str = str3;
                                                                    i29 = i38;
                                                                }
                                                            } else {
                                                                if (i36 < i34) {
                                                                    throw new zzkv(str);
                                                                }
                                                                zzmi.zzb(b, bArr[i36], cArr, i35);
                                                                i35++;
                                                                iZzc = i36 + 1;
                                                            }
                                                        }
                                                        i30 = i29;
                                                        i31 = 0;
                                                        str2 = new String(cArr, 0, i35);
                                                        iZzc = i34;
                                                    }
                                                }
                                                while (iZzc < i34) {
                                                    i36 = iZzc + 1;
                                                    b = bArr[iZzc];
                                                    if (zzmi.zza(b)) {
                                                        i37 = i35 + 1;
                                                        cArr[i35] = (char) b;
                                                        iZzc = i36;
                                                        while (true) {
                                                            i35 = i37;
                                                            if (iZzc < i34) {
                                                            }
                                                            b2 = bArr[iZzc];
                                                            if (zzmi.zza(b2)) {
                                                            }
                                                            iZzc++;
                                                            i37 = i35 + 1;
                                                            cArr[i35] = (char) b2;
                                                            break;
                                                            break;
                                                        }
                                                    } else if (b < -32) {
                                                        i38 = i29;
                                                        str3 = str;
                                                        if (b < -16) {
                                                            if (i36 < i34 - 1) {
                                                                throw new zzkv(str3);
                                                            }
                                                            int i917 = i36 + 1;
                                                            zzmi.zzc(b, bArr[i36], bArr[i917], cArr, i35);
                                                            i35++;
                                                            str = str3;
                                                            i29 = i38;
                                                            iZzc = i917 + 1;
                                                        } else {
                                                            if (i36 < i34 - 2) {
                                                                throw new zzkv(str3);
                                                            }
                                                            int i918 = i36 + 1;
                                                            byte b7 = bArr[i36];
                                                            int i1011 = i918 + 1;
                                                            zzmi.zzd(b, b7, bArr[i918], bArr[i1011], cArr, i35);
                                                            i35 += 2;
                                                            iZzc = i1011 + 1;
                                                            str = str3;
                                                            i29 = i38;
                                                        }
                                                    } else {
                                                        if (i36 < i34) {
                                                            throw new zzkv(str);
                                                        }
                                                        zzmi.zzb(b, bArr[i36], cArr, i35);
                                                        i35++;
                                                        iZzc = i36 + 1;
                                                    }
                                                }
                                                i30 = i29;
                                                i31 = 0;
                                                str2 = new String(cArr, 0, i35);
                                                iZzc = i34;
                                            }
                                            zzivVar6.zzc = str2;
                                            iZzo = iZzc;
                                        }
                                    } else {
                                        i30 = i29;
                                        i31 = 0;
                                        int i1012 = zziw.zza;
                                        iZzo = zziw.zzc(bArr, i22, bArr.length, zzivVar6);
                                        i32 = zzivVar6.zza;
                                        if (i32 == 0) {
                                            zzivVar6.zzc = "";
                                        } else {
                                            zzivVar6.zzc = new String(bArr, iZzo, i32, StandardCharsets.UTF_8);
                                            iZzo += i32;
                                        }
                                    }
                                    unsafe2.putObject(obj, j, zzivVar6.zzc);
                                    i2 = i2;
                                    i3 = i3;
                                    i87 = i27;
                                    i88 = i28;
                                    i86 = i31;
                                    i89 = i30;
                                    i91 = i9;
                                } else {
                                    i87 = i27;
                                    i17 = i28;
                                    i10 = 0;
                                    zzivVar2 = zzivVar6;
                                    i13 = i87;
                                    i7 = i22;
                                    unsafe2 = unsafe2;
                                    i8 = i89;
                                    i11 = i17;
                                    i12 = i90;
                                }
                                break;
                            case 9:
                                i27 = i87;
                                i28 = i17;
                                if (i15 == 2) {
                                    Object objZzs3 = this.zzs(obj, i27);
                                    iZzo = zziw.zzj(objZzs3, this.zzp(i27), bArr, iZzb, i2, zzivVar);
                                    this.zzt(obj, i27, objZzs3);
                                    i87 = i27;
                                    i88 = i28;
                                    i89 = i19 | i89;
                                    i90 = i90;
                                    i91 = i9;
                                    i86 = 0;
                                } else {
                                    i22 = iZzb;
                                    i87 = i27;
                                    i17 = i28;
                                    i10 = 0;
                                    zzivVar2 = zzivVar6;
                                    i13 = i87;
                                    i7 = i22;
                                    unsafe2 = unsafe2;
                                    i8 = i89;
                                    i11 = i17;
                                    i12 = i90;
                                }
                                break;
                            case 10:
                                i27 = i87;
                                i28 = i17;
                                if (i15 == 2) {
                                    i89 |= i19;
                                    iZzo = zziw.zzg(bArr, iZzb, zzivVar6);
                                    unsafe2.putObject(obj, j, zzivVar6.zzc);
                                    i87 = i27;
                                    i88 = i28;
                                    i90 = i90;
                                    i91 = i9;
                                    i86 = 0;
                                } else {
                                    i22 = iZzb;
                                    i87 = i27;
                                    i17 = i28;
                                    i10 = 0;
                                    zzivVar2 = zzivVar6;
                                    i13 = i87;
                                    i7 = i22;
                                    unsafe2 = unsafe2;
                                    i8 = i89;
                                    i11 = i17;
                                    i12 = i90;
                                }
                                break;
                            case 12:
                                i27 = i87;
                                i28 = i17;
                                if (i15 == 0) {
                                    iZzo = zziw.zza(bArr, iZzb, zzivVar6);
                                    i39 = zzivVar6.zza;
                                    zzkl zzklVarZzr4 = this.zzr(i27);
                                    if ((i16 & Integer.MIN_VALUE) != 0) {
                                        i89 |= i19;
                                        unsafe2.putInt(obj, j, i39);
                                    } else {
                                        i89 |= i19;
                                        unsafe2.putInt(obj, j, i39);
                                    }
                                    i87 = i27;
                                    i88 = i28;
                                    i90 = i90;
                                    i91 = i9;
                                    i86 = 0;
                                } else {
                                    i22 = iZzb;
                                    i87 = i27;
                                    i17 = i28;
                                    i10 = 0;
                                    zzivVar2 = zzivVar6;
                                    i13 = i87;
                                    i7 = i22;
                                    unsafe2 = unsafe2;
                                    i8 = i89;
                                    i11 = i17;
                                    i12 = i90;
                                }
                                break;
                            case 15:
                                i27 = i87;
                                i28 = i17;
                                if (i15 == 0) {
                                    i89 |= i19;
                                    iZzo = zziw.zza(bArr, iZzb, zzivVar6);
                                    int i1013 = zzivVar6.zza;
                                    int i1014 = zzjh.zza;
                                    unsafe2.putInt(obj, j, (-(i1013 & 1)) ^ (i1013 >>> 1));
                                    i87 = i27;
                                    i88 = i28;
                                    i90 = i90;
                                    i91 = i9;
                                    i86 = 0;
                                } else {
                                    i22 = iZzb;
                                    i87 = i27;
                                    i17 = i28;
                                    i10 = 0;
                                    zzivVar2 = zzivVar6;
                                    i13 = i87;
                                    i7 = i22;
                                    unsafe2 = unsafe2;
                                    i8 = i89;
                                    i11 = i17;
                                    i12 = i90;
                                }
                                break;
                            case 16:
                                if (i15 == 0) {
                                    int iZzd4 = zziw.zzd(bArr, iZzb, zzivVar6);
                                    long j9 = zzivVar6.zzb;
                                    int i1015 = zzjh.zza;
                                    unsafe2.putLong(obj, j, (j9 >>> 1) ^ (-(j9 & 1)));
                                    iZzo = iZzd4;
                                    i89 |= i19;
                                    i88 = i17;
                                    i87 = i87;
                                    i90 = i90;
                                    i91 = i9;
                                    i86 = 0;
                                } else {
                                    i22 = iZzb;
                                    i10 = 0;
                                    zzivVar2 = zzivVar6;
                                    i13 = i87;
                                    i7 = i22;
                                    unsafe2 = unsafe2;
                                    i8 = i89;
                                    i11 = i17;
                                    i12 = i90;
                                }
                                break;
                            default:
                                i22 = iZzb;
                                i23 = i87;
                                i24 = i17;
                                i25 = 0;
                                if (i15 == 3) {
                                    Object objZzs4 = this.zzs(obj, i23);
                                    i87 = i23;
                                    int iZzk3 = zziw.zzk(objZzs4, this.zzp(i23), bArr, i22, i2, (i90 << 3) | 4, zzivVar);
                                    this.zzt(obj, i87, objZzs4);
                                    i3 = i3;
                                    zzivVar6 = zzivVar6;
                                    i2 = i2;
                                    unsafe2 = unsafe2;
                                    iZzo = iZzk3;
                                    i86 = 0;
                                    i88 = i24;
                                    i90 = i90;
                                    i91 = i9;
                                    i89 |= i19;
                                } else {
                                    i87 = i23;
                                    i10 = i25;
                                    i17 = i24;
                                    zzivVar2 = zzivVar6;
                                    i13 = i87;
                                    i7 = i22;
                                    unsafe2 = unsafe2;
                                    i8 = i89;
                                    i11 = i17;
                                    i12 = i90;
                                }
                                break;
                        }
                    } else {
                        i8 = i89;
                        i9 = i91;
                        unsafe = unsafe2;
                        i10 = 0;
                        i42 = i2;
                        i43 = iZzb;
                        zzivVar3 = zzivVar6;
                        if (i18 == 27) {
                            i47 = i90;
                            i13 = i87;
                            if (i18 <= 49) {
                                j2 = i16;
                                zzkpVarZzg2 = (zzkp) unsafe.getObject(obj, j);
                                if (!zzkpVarZzg2.zza()) {
                                    int size4 = zzkpVarZzg2.size();
                                    zzkpVarZzg2 = zzkpVarZzg2.zzg(size4 + size4);
                                    unsafe.putObject(obj, j, zzkpVarZzg2);
                                }
                                zzkpVar = zzkpVarZzg2;
                                switch (i18) {
                                    case 18:
                                    case 35:
                                        zzivVar3 = zzivVar3;
                                        i42 = i42;
                                        unsafe = unsafe;
                                        i13 = i13;
                                        i47 = i47;
                                        i48 = i17;
                                        if (i15 == 2) {
                                            int i1016 = zziw.zza;
                                            zzjnVar2 = (zzjn) zzkpVar;
                                            iZzo = zziw.zzc(bArr, i43, bArr.length, zzivVar3);
                                            int i1017 = zzivVar3.zza;
                                            i49 = iZzo + i1017;
                                            zzjnVar2.zzh(zzjnVar2.size() + (i1017 / 8));
                                            while (iZzo < i49) {
                                                zzjnVar2.zzf(Double.longBitsToDouble(zziw.zzf(bArr, iZzo)));
                                                iZzo += 8;
                                            }
                                            if (iZzo != i49) {
                                                throw new zzkv("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        } else if (i15 == 1) {
                                            iZzo = i43 + 8;
                                            int i1018 = zziw.zza;
                                            zzjnVar = (zzjn) zzkpVar;
                                            zzjnVar.zzf(Double.longBitsToDouble(zziw.zzf(bArr, i43)));
                                            while (iZzo < i42) {
                                                iZza = zziw.zza(bArr, iZzo, zzivVar3);
                                                if (i48 == zzivVar3.zza) {
                                                    zzjnVar.zzf(Double.longBitsToDouble(zziw.zzf(bArr, iZza)));
                                                    iZzo = iZza + 8;
                                                }
                                            }
                                        } else {
                                            iZzo = i43;
                                        }
                                        if (iZzo != i43) {
                                            i3 = i3;
                                            i7 = iZzo;
                                            zzivVar2 = zzivVar3;
                                            i11 = i48;
                                            i12 = i47;
                                            unsafe2 = unsafe;
                                        } else {
                                            i3 = i3;
                                            i87 = i13;
                                            i2 = i42;
                                            i88 = i48;
                                            i89 = i8;
                                            i90 = i47;
                                            i91 = i9;
                                            unsafe2 = unsafe;
                                            zzivVar6 = zzivVar3;
                                        }
                                        i86 = i10;
                                        break;
                                    case 19:
                                    case 36:
                                        zzivVar3 = zzivVar3;
                                        i42 = i42;
                                        unsafe = unsafe;
                                        i13 = i13;
                                        i47 = i47;
                                        i48 = i17;
                                        if (i15 == 2) {
                                            int i1019 = zziw.zza;
                                            zzjzVar2 = (zzjz) zzkpVar;
                                            iZzo = zziw.zzc(bArr, i43, bArr.length, zzivVar3);
                                            int i1110 = zzivVar3.zza;
                                            i50 = iZzo + i1110;
                                            zzjzVar2.zzh(zzjzVar2.size() + (i1110 / 4));
                                            while (iZzo < i50) {
                                                zzjzVar2.zzf(Float.intBitsToFloat(zziw.zze(bArr, iZzo)));
                                                iZzo += 4;
                                            }
                                            if (iZzo != i50) {
                                                throw new zzkv("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        } else if (i15 == 5) {
                                            iZzo = i43 + 4;
                                            int i1111 = zziw.zza;
                                            zzjzVar = (zzjz) zzkpVar;
                                            zzjzVar.zzf(Float.intBitsToFloat(zziw.zze(bArr, i43)));
                                            while (iZzo < i42) {
                                                iZza2 = zziw.zza(bArr, iZzo, zzivVar3);
                                                if (i48 == zzivVar3.zza) {
                                                    zzjzVar.zzf(Float.intBitsToFloat(zziw.zze(bArr, iZza2)));
                                                    iZzo = iZza2 + 4;
                                                }
                                            }
                                        } else {
                                            iZzo = i43;
                                        }
                                        if (iZzo != i43) {
                                            i3 = i3;
                                            i7 = iZzo;
                                            zzivVar2 = zzivVar3;
                                            i11 = i48;
                                            i12 = i47;
                                            unsafe2 = unsafe;
                                        } else {
                                            i3 = i3;
                                            i87 = i13;
                                            i2 = i42;
                                            i88 = i48;
                                            i89 = i8;
                                            i90 = i47;
                                            i91 = i9;
                                            unsafe2 = unsafe;
                                            zzivVar6 = zzivVar3;
                                        }
                                        i86 = i10;
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case 38:
                                        zzivVar3 = zzivVar3;
                                        i42 = i42;
                                        unsafe = unsafe;
                                        i13 = i13;
                                        i47 = i47;
                                        i48 = i17;
                                        if (i15 == 2) {
                                            int i1112 = zziw.zza;
                                            zzlaVar2 = (zzla) zzkpVar;
                                            iZzo = zziw.zzc(bArr, i43, bArr.length, zzivVar3);
                                            i51 = zzivVar3.zza + iZzo;
                                            while (iZzo < i51) {
                                                iZzo = zziw.zzd(bArr, iZzo, zzivVar3);
                                                zzlaVar2.zze(zzivVar3.zzb);
                                            }
                                            if (iZzo != i51) {
                                                throw new zzkv("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        } else if (i15 == 0) {
                                            int i1113 = zziw.zza;
                                            zzlaVar = (zzla) zzkpVar;
                                            iZzo = zziw.zzd(bArr, i43, zzivVar3);
                                            zzlaVar.zze(zzivVar3.zzb);
                                            while (iZzo < i42) {
                                                iZza3 = zziw.zza(bArr, iZzo, zzivVar3);
                                                if (i48 == zzivVar3.zza) {
                                                    iZzo = zziw.zzd(bArr, iZza3, zzivVar3);
                                                    zzlaVar.zze(zzivVar3.zzb);
                                                }
                                            }
                                        } else {
                                            iZzo = i43;
                                        }
                                        if (iZzo != i43) {
                                            i3 = i3;
                                            i7 = iZzo;
                                            zzivVar2 = zzivVar3;
                                            i11 = i48;
                                            i12 = i47;
                                            unsafe2 = unsafe;
                                        } else {
                                            i3 = i3;
                                            i87 = i13;
                                            i2 = i42;
                                            i88 = i48;
                                            i89 = i8;
                                            i90 = i47;
                                            i91 = i9;
                                            unsafe2 = unsafe;
                                            zzivVar6 = zzivVar3;
                                        }
                                        i86 = i10;
                                        break;
                                    case 22:
                                    case 29:
                                    case 39:
                                    case 43:
                                        zzivVar4 = zzivVar3;
                                        unsafe = unsafe;
                                        i52 = i43;
                                        i53 = i42;
                                        i54 = i13;
                                        i47 = i47;
                                        i48 = i17;
                                        if (i15 == 2) {
                                            iZzm = zziw.zzm(bArr, i52, zzkpVar, zzivVar4);
                                            i43 = i52;
                                            iZzo = iZzm;
                                            zzivVar3 = zzivVar4;
                                            i13 = i54;
                                            i42 = i53;
                                        } else if (i15 == 0) {
                                            i43 = i52;
                                            zzivVar3 = zzivVar4;
                                            i13 = i54;
                                            i42 = i53;
                                            iZzo = zziw.zzl(i48, bArr, i43, i2, zzkpVar, zzivVar);
                                        } else {
                                            i43 = i52;
                                            zzivVar3 = zzivVar4;
                                            i13 = i54;
                                            i42 = i53;
                                            iZzo = i43;
                                        }
                                        if (iZzo != i43) {
                                            i3 = i3;
                                            i7 = iZzo;
                                            zzivVar2 = zzivVar3;
                                            i11 = i48;
                                            i12 = i47;
                                            unsafe2 = unsafe;
                                        } else {
                                            i3 = i3;
                                            i87 = i13;
                                            i2 = i42;
                                            i88 = i48;
                                            i89 = i8;
                                            i90 = i47;
                                            i91 = i9;
                                            unsafe2 = unsafe;
                                            zzivVar6 = zzivVar3;
                                        }
                                        i86 = i10;
                                        break;
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        zzivVar4 = zzivVar3;
                                        unsafe = unsafe;
                                        i52 = i43;
                                        i55 = i47;
                                        i48 = i17;
                                        i53 = i42;
                                        i54 = i13;
                                        if (i15 == 2) {
                                            i47 = i55;
                                            if (i15 == 1) {
                                                iZzm = i52 + 8;
                                                int i1114 = zziw.zza;
                                                zzlaVar3 = (zzla) zzkpVar;
                                                zzlaVar3.zze(zziw.zzf(bArr, i52));
                                                while (iZzm < i53) {
                                                    iZza4 = zziw.zza(bArr, iZzm, zzivVar4);
                                                    if (i48 == zzivVar4.zza) {
                                                        zzlaVar3.zze(zziw.zzf(bArr, iZza4));
                                                        iZzm = iZza4 + 8;
                                                    }
                                                }
                                            }
                                            i43 = i52;
                                            zzivVar3 = zzivVar4;
                                            i13 = i54;
                                            i42 = i53;
                                            iZzo = i43;
                                            if (iZzo != i43) {
                                                i3 = i3;
                                                i7 = iZzo;
                                                zzivVar2 = zzivVar3;
                                                i11 = i48;
                                                i12 = i47;
                                                unsafe2 = unsafe;
                                            } else {
                                                i3 = i3;
                                                i87 = i13;
                                                i2 = i42;
                                                i88 = i48;
                                                i89 = i8;
                                                i90 = i47;
                                                i91 = i9;
                                                unsafe2 = unsafe;
                                                zzivVar6 = zzivVar3;
                                            }
                                            i86 = i10;
                                        } else {
                                            int i1115 = zziw.zza;
                                            zzlaVar4 = (zzla) zzkpVar;
                                            iZzm = zziw.zzc(bArr, i52, bArr.length, zzivVar4);
                                            int i1116 = zzivVar4.zza;
                                            i56 = iZzm + i1116;
                                            zzlaVar4.zzf(zzlaVar4.size() + (i1116 / 8));
                                            while (iZzm < i56) {
                                                zzlaVar4.zze(zziw.zzf(bArr, iZzm));
                                                iZzm += 8;
                                                i55 = i55;
                                            }
                                            i47 = i55;
                                            if (iZzm != i56) {
                                                throw new zzkv("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        i43 = i52;
                                        iZzo = iZzm;
                                        zzivVar3 = zzivVar4;
                                        i13 = i54;
                                        i42 = i53;
                                        if (iZzo != i43) {
                                            i3 = i3;
                                            i7 = iZzo;
                                            zzivVar2 = zzivVar3;
                                            i11 = i48;
                                            i12 = i47;
                                            unsafe2 = unsafe;
                                        } else {
                                            i3 = i3;
                                            i87 = i13;
                                            i2 = i42;
                                            i88 = i48;
                                            i89 = i8;
                                            i90 = i47;
                                            i91 = i9;
                                            unsafe2 = unsafe;
                                            zzivVar6 = zzivVar3;
                                        }
                                        i86 = i10;
                                        break;
                                    case 24:
                                    case 31:
                                    case 41:
                                    case 45:
                                        zzivVar5 = zzivVar3;
                                        unsafe = unsafe;
                                        i57 = i43;
                                        i58 = i47;
                                        i48 = i17;
                                        i59 = i42;
                                        i60 = i13;
                                        if (i15 == 2) {
                                            if (i15 == 5) {
                                                iZzc2 = i57 + 4;
                                                int i1117 = zziw.zza;
                                                zzkhVar = (zzkh) zzkpVar;
                                                zzkhVar.zzh(zziw.zze(bArr, i57));
                                                while (iZzc2 < i59) {
                                                    iZza5 = zziw.zza(bArr, iZzc2, zzivVar5);
                                                    if (i48 == zzivVar5.zza) {
                                                        zzkhVar.zzh(zziw.zze(bArr, iZza5));
                                                        iZzc2 = iZza5 + 4;
                                                    }
                                                }
                                            }
                                            zzivVar3 = zzivVar5;
                                            i13 = i60;
                                            i42 = i59;
                                            i47 = i58;
                                            i43 = i57;
                                            iZzo = i43;
                                            if (iZzo != i43) {
                                                i3 = i3;
                                                i7 = iZzo;
                                                zzivVar2 = zzivVar3;
                                                i11 = i48;
                                                i12 = i47;
                                                unsafe2 = unsafe;
                                            } else {
                                                i3 = i3;
                                                i87 = i13;
                                                i2 = i42;
                                                i88 = i48;
                                                i89 = i8;
                                                i90 = i47;
                                                i91 = i9;
                                                unsafe2 = unsafe;
                                                zzivVar6 = zzivVar3;
                                            }
                                            i86 = i10;
                                        } else {
                                            int i1118 = zziw.zza;
                                            zzkhVar2 = (zzkh) zzkpVar;
                                            iZzc2 = zziw.zzc(bArr, i57, bArr.length, zzivVar5);
                                            int i1119 = zzivVar5.zza;
                                            i61 = iZzc2 + i1119;
                                            zzkhVar2.zzi(zzkhVar2.size() + (i1119 / 4));
                                            while (iZzc2 < i61) {
                                                zzkhVar2.zzh(zziw.zze(bArr, iZzc2));
                                                iZzc2 += 4;
                                            }
                                            if (iZzc2 != i61) {
                                                throw new zzkv("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        zzivVar3 = zzivVar5;
                                        i13 = i60;
                                        i42 = i59;
                                        i47 = i58;
                                        i43 = i57;
                                        iZzo = iZzc2;
                                        if (iZzo != i43) {
                                            i3 = i3;
                                            i7 = iZzo;
                                            zzivVar2 = zzivVar3;
                                            i11 = i48;
                                            i12 = i47;
                                            unsafe2 = unsafe;
                                        } else {
                                            i3 = i3;
                                            i87 = i13;
                                            i2 = i42;
                                            i88 = i48;
                                            i89 = i8;
                                            i90 = i47;
                                            i91 = i9;
                                            unsafe2 = unsafe;
                                            zzivVar6 = zzivVar3;
                                        }
                                        i86 = i10;
                                        break;
                                    case 25:
                                    case 42:
                                        zzivVar5 = zzivVar3;
                                        unsafe = unsafe;
                                        i57 = i43;
                                        i58 = i47;
                                        i48 = i17;
                                        i59 = i42;
                                        i60 = i13;
                                        if (i15 == 2) {
                                            if (i15 == 0) {
                                                int i1210 = zziw.zza;
                                                zzixVar = (zzix) zzkpVar;
                                                iZzc2 = zziw.zzd(bArr, i57, zzivVar5);
                                                if (zzivVar5.zzb != 0) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                zzixVar.zzf(z2);
                                                while (iZzc2 < i59) {
                                                    iZza6 = zziw.zza(bArr, iZzc2, zzivVar5);
                                                    if (i48 == zzivVar5.zza) {
                                                        iZzc2 = zziw.zzd(bArr, iZza6, zzivVar5);
                                                        if (zzivVar5.zzb != 0) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                        zzixVar.zzf(z3);
                                                    }
                                                }
                                            }
                                            zzivVar3 = zzivVar5;
                                            i13 = i60;
                                            i42 = i59;
                                            i47 = i58;
                                            i43 = i57;
                                            iZzo = i43;
                                            if (iZzo != i43) {
                                                i3 = i3;
                                                i7 = iZzo;
                                                zzivVar2 = zzivVar3;
                                                i11 = i48;
                                                i12 = i47;
                                                unsafe2 = unsafe;
                                            } else {
                                                i3 = i3;
                                                i87 = i13;
                                                i2 = i42;
                                                i88 = i48;
                                                i89 = i8;
                                                i90 = i47;
                                                i91 = i9;
                                                unsafe2 = unsafe;
                                                zzivVar6 = zzivVar3;
                                            }
                                            i86 = i10;
                                        } else {
                                            int i1211 = zziw.zza;
                                            zzixVar2 = (zzix) zzkpVar;
                                            iZzc2 = zziw.zzc(bArr, i57, bArr.length, zzivVar5);
                                            i62 = zzivVar5.zza + iZzc2;
                                            while (iZzc2 < i62) {
                                                iZzc2 = zziw.zzd(bArr, iZzc2, zzivVar5);
                                                if (zzivVar5.zzb != 0) {
                                                    z4 = true;
                                                } else {
                                                    z4 = false;
                                                }
                                                zzixVar2.zzf(z4);
                                            }
                                            if (iZzc2 != i62) {
                                                throw new zzkv("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        zzivVar3 = zzivVar5;
                                        i13 = i60;
                                        i42 = i59;
                                        i47 = i58;
                                        i43 = i57;
                                        iZzo = iZzc2;
                                        if (iZzo != i43) {
                                            i3 = i3;
                                            i7 = iZzo;
                                            zzivVar2 = zzivVar3;
                                            i11 = i48;
                                            i12 = i47;
                                            unsafe2 = unsafe;
                                        } else {
                                            i3 = i3;
                                            i87 = i13;
                                            i2 = i42;
                                            i88 = i48;
                                            i89 = i8;
                                            i90 = i47;
                                            i91 = i9;
                                            unsafe2 = unsafe;
                                            zzivVar6 = zzivVar3;
                                        }
                                        i86 = i10;
                                        break;
                                    case 26:
                                        zzivVar4 = zzivVar3;
                                        unsafe = unsafe;
                                        i48 = i17;
                                        i53 = i42;
                                        i54 = i13;
                                        if (i15 == 2) {
                                            if ((j2 & 536870912) == 0) {
                                                int i1212 = zziw.zza;
                                                iZzc3 = zziw.zzc(bArr, i43, bArr.length, zzivVar4);
                                                i67 = zzivVar4.zza;
                                                if (i67 == 0) {
                                                    obj2 = "";
                                                    zzkpVar.add(obj2);
                                                } else {
                                                    obj2 = "";
                                                    zzkpVar.add(new String(bArr, iZzc3, i67, StandardCharsets.UTF_8));
                                                    iZzc3 += i67;
                                                }
                                                while (iZzc3 < i53) {
                                                    iZza8 = zziw.zza(bArr, iZzc3, zzivVar4);
                                                    if (i48 == zzivVar4.zza) {
                                                        iZzc3 = zziw.zzc(bArr, iZza8, bArr.length, zzivVar4);
                                                        i68 = zzivVar4.zza;
                                                        if (i68 == 0) {
                                                            zzkpVar.add(obj2);
                                                        } else {
                                                            zzkpVar.add(new String(bArr, iZzc3, i68, StandardCharsets.UTF_8));
                                                            iZzc3 += i68;
                                                        }
                                                    }
                                                }
                                            } else {
                                                int i1213 = zziw.zza;
                                                iZzc3 = zziw.zzc(bArr, i43, bArr.length, zzivVar4);
                                                i63 = zzivVar4.zza;
                                                if (i63 == 0) {
                                                    zzkpVar.add("");
                                                } else {
                                                    i64 = iZzc3 + i63;
                                                    if (zzmm.zza(bArr, iZzc3, i64)) {
                                                        throw new zzkv(str);
                                                    }
                                                    zzkpVar.add(new String(bArr, iZzc3, i63, StandardCharsets.UTF_8));
                                                    iZzc3 = i64;
                                                }
                                                while (iZzc3 < i53) {
                                                    iZza7 = zziw.zza(bArr, iZzc3, zzivVar4);
                                                    if (i48 == zzivVar4.zza) {
                                                        iZzc3 = zziw.zzc(bArr, iZza7, bArr.length, zzivVar4);
                                                        i65 = zzivVar4.zza;
                                                        if (i65 == 0) {
                                                            zzkpVar.add("");
                                                        } else {
                                                            i66 = iZzc3 + i65;
                                                            if (zzmm.zza(bArr, iZzc3, i66)) {
                                                                throw new zzkv(str);
                                                            }
                                                            zzkpVar.add(new String(bArr, iZzc3, i65, StandardCharsets.UTF_8));
                                                            iZzc3 = i66;
                                                        }
                                                    }
                                                }
                                            }
                                            i43 = i43;
                                            iZzo = iZzc3;
                                            i47 = i47;
                                            zzivVar3 = zzivVar4;
                                            i13 = i54;
                                            i42 = i53;
                                            if (iZzo != i43) {
                                                i3 = i3;
                                                i7 = iZzo;
                                                zzivVar2 = zzivVar3;
                                                i11 = i48;
                                                i12 = i47;
                                                unsafe2 = unsafe;
                                            } else {
                                                i3 = i3;
                                                i87 = i13;
                                                i2 = i42;
                                                i88 = i48;
                                                i89 = i8;
                                                i90 = i47;
                                                i91 = i9;
                                                unsafe2 = unsafe;
                                                zzivVar6 = zzivVar3;
                                            }
                                            i86 = i10;
                                        } else {
                                            i43 = i43;
                                            i47 = i47;
                                            zzivVar3 = zzivVar4;
                                            i13 = i54;
                                            i42 = i53;
                                            iZzo = i43;
                                            if (iZzo != i43) {
                                                i3 = i3;
                                                i7 = iZzo;
                                                zzivVar2 = zzivVar3;
                                                i11 = i48;
                                                i12 = i47;
                                                unsafe2 = unsafe;
                                            } else {
                                                i3 = i3;
                                                i87 = i13;
                                                i2 = i42;
                                                i88 = i48;
                                                i89 = i8;
                                                i90 = i47;
                                                i91 = i9;
                                                unsafe2 = unsafe;
                                                zzivVar6 = zzivVar3;
                                            }
                                            i86 = i10;
                                        }
                                        break;
                                    case 27:
                                        zzivVar3 = zzivVar3;
                                        i42 = i42;
                                        unsafe = unsafe;
                                        i69 = i17;
                                        i13 = i13;
                                        if (i15 == 2) {
                                            this = this;
                                            int iZzn2 = zziw.zzn(this.zzp(i13), i69, bArr, i43, i2, zzkpVar, zzivVar);
                                            i48 = i69;
                                            i47 = i47;
                                            i13 = i13;
                                            i42 = i42;
                                            iZzo = iZzn2;
                                            zzivVar3 = zzivVar3;
                                        } else {
                                            this = this;
                                            i47 = i47;
                                            i48 = i69;
                                            zziv zzivVar12 = zzivVar3;
                                            i42 = i42;
                                            zzivVar3 = zzivVar12;
                                            iZzo = i43;
                                        }
                                        if (iZzo != i43) {
                                            i3 = i3;
                                            i7 = iZzo;
                                            zzivVar2 = zzivVar3;
                                            i11 = i48;
                                            i12 = i47;
                                            unsafe2 = unsafe;
                                        } else {
                                            i3 = i3;
                                            i87 = i13;
                                            i2 = i42;
                                            i88 = i48;
                                            i89 = i8;
                                            i90 = i47;
                                            i91 = i9;
                                            unsafe2 = unsafe;
                                            zzivVar6 = zzivVar3;
                                        }
                                        i86 = i10;
                                        break;
                                    case 28:
                                        zzivVar3 = zzivVar3;
                                        i42 = i42;
                                        unsafe = unsafe;
                                        i69 = i17;
                                        i13 = i13;
                                        if (i15 == 2) {
                                            int i1214 = zziw.zza;
                                            iZzc4 = zziw.zzc(bArr, i43, bArr.length, zzivVar3);
                                            i70 = zzivVar3.zza;
                                            if (i70 == 0) {
                                                zzkpVar.add(zzjf.zza);
                                            } else {
                                                zzkpVar.add(zzjf.zzj(bArr, iZzc4, i70));
                                                iZzc4 += i70;
                                            }
                                            while (iZzc4 < i42) {
                                                iZza9 = zziw.zza(bArr, iZzc4, zzivVar3);
                                                if (i69 == zzivVar3.zza) {
                                                    iZzo = iZzc4;
                                                    i48 = i69;
                                                    zziv zzivVar13 = zzivVar3;
                                                    i42 = i42;
                                                    zzivVar3 = zzivVar13;
                                                    if (iZzo != i43) {
                                                        i3 = i3;
                                                        i7 = iZzo;
                                                        zzivVar2 = zzivVar3;
                                                        i11 = i48;
                                                        i12 = i47;
                                                        unsafe2 = unsafe;
                                                    } else {
                                                        i3 = i3;
                                                        i87 = i13;
                                                        i2 = i42;
                                                        i88 = i48;
                                                        i89 = i8;
                                                        i90 = i47;
                                                        i91 = i9;
                                                        unsafe2 = unsafe;
                                                        zzivVar6 = zzivVar3;
                                                    }
                                                    i86 = i10;
                                                    break;
                                                } else {
                                                    iZzc4 = zziw.zzc(bArr, iZza9, bArr.length, zzivVar3);
                                                    i71 = zzivVar3.zza;
                                                    if (i71 == 0) {
                                                        zzkpVar.add(zzjf.zza);
                                                    } else {
                                                        zzkpVar.add(zzjf.zzj(bArr, iZzc4, i71));
                                                        iZzc4 += i71;
                                                    }
                                                }
                                            }
                                            iZzo = iZzc4;
                                            i48 = i69;
                                            zziv zzivVar14 = zzivVar3;
                                            i42 = i42;
                                            zzivVar3 = zzivVar14;
                                            if (iZzo != i43) {
                                                i3 = i3;
                                                i7 = iZzo;
                                                zzivVar2 = zzivVar3;
                                                i11 = i48;
                                                i12 = i47;
                                                unsafe2 = unsafe;
                                            } else {
                                                i3 = i3;
                                                i87 = i13;
                                                i2 = i42;
                                                i88 = i48;
                                                i89 = i8;
                                                i90 = i47;
                                                i91 = i9;
                                                unsafe2 = unsafe;
                                                zzivVar6 = zzivVar3;
                                            }
                                            i86 = i10;
                                        }
                                        this = this;
                                        i47 = i47;
                                        i48 = i69;
                                        zziv zzivVar15 = zzivVar3;
                                        i42 = i42;
                                        zzivVar3 = zzivVar15;
                                        iZzo = i43;
                                        if (iZzo != i43) {
                                            i3 = i3;
                                            i7 = iZzo;
                                            zzivVar2 = zzivVar3;
                                            i11 = i48;
                                            i12 = i47;
                                            unsafe2 = unsafe;
                                        } else {
                                            i3 = i3;
                                            i87 = i13;
                                            i2 = i42;
                                            i88 = i48;
                                            i89 = i8;
                                            i90 = i47;
                                            i91 = i9;
                                            unsafe2 = unsafe;
                                            zzivVar6 = zzivVar3;
                                        }
                                        i86 = i10;
                                        break;
                                    case 30:
                                    case 44:
                                        i72 = i17;
                                        if (i15 == 2) {
                                            iZzl = zziw.zzm(bArr, i43, zzkpVar, zzivVar3);
                                        } else if (i15 == 0) {
                                            this = this;
                                            i13 = i13;
                                            i47 = i47;
                                            i48 = i72;
                                            iZzo = i43;
                                            if (iZzo != i43) {
                                                i3 = i3;
                                                i7 = iZzo;
                                                zzivVar2 = zzivVar3;
                                                i11 = i48;
                                                i12 = i47;
                                                unsafe2 = unsafe;
                                            } else {
                                                i3 = i3;
                                                i87 = i13;
                                                i2 = i42;
                                                i88 = i48;
                                                i89 = i8;
                                                i90 = i47;
                                                i91 = i9;
                                                unsafe2 = unsafe;
                                                zzivVar6 = zzivVar3;
                                            }
                                            i86 = i10;
                                        } else {
                                            iZzl = zziw.zzl(i72, bArr, i43, i2, zzkpVar, zzivVar);
                                        }
                                        zzklVarZzr = this.zzr(i13);
                                        zzmaVar = this.zzl;
                                        int i1215 = zzls.zza;
                                        if (zzklVarZzr != null) {
                                            i73 = iZzl;
                                        } else if (zzkpVar instanceof RandomAccess) {
                                            size2 = zzkpVar.size();
                                            i73 = iZzl;
                                            objZzC2 = null;
                                            i75 = 0;
                                            while (i74 < size2) {
                                                iIntValue2 = ((Integer) zzkpVar.get(i74)).intValue();
                                                if (zzklVarZzr.zza(iIntValue2)) {
                                                    if (i74 != i75) {
                                                        zzkpVar.set(i75, Integer.valueOf(iIntValue2));
                                                    }
                                                    i75++;
                                                } else {
                                                    objZzC2 = zzls.zzC(obj, i47, iIntValue2, objZzC2, zzmaVar);
                                                }
                                            }
                                            if (i75 != size2) {
                                                zzkpVar.subList(i75, size2).clear();
                                            }
                                        } else {
                                            i73 = iZzl;
                                            it = zzkpVar.iterator();
                                            objZzC = null;
                                            while (it.hasNext()) {
                                                iIntValue = ((Integer) it.next()).intValue();
                                                if (!zzklVarZzr.zza(iIntValue)) {
                                                    objZzC = zzls.zzC(obj, i47, iIntValue, objZzC, zzmaVar);
                                                    it.remove();
                                                }
                                            }
                                        }
                                        iZzo = i73;
                                        i48 = i72;
                                        zziv zzivVar16 = zzivVar3;
                                        i42 = i42;
                                        zzivVar3 = zzivVar16;
                                        if (iZzo != i43) {
                                            i3 = i3;
                                            i7 = iZzo;
                                            zzivVar2 = zzivVar3;
                                            i11 = i48;
                                            i12 = i47;
                                            unsafe2 = unsafe;
                                        } else {
                                            i3 = i3;
                                            i87 = i13;
                                            i2 = i42;
                                            i88 = i48;
                                            i89 = i8;
                                            i90 = i47;
                                            i91 = i9;
                                            unsafe2 = unsafe;
                                            zzivVar6 = zzivVar3;
                                        }
                                        i86 = i10;
                                        break;
                                    case 33:
                                    case 47:
                                        i72 = i17;
                                        if (i15 == 2) {
                                            int i1216 = zziw.zza;
                                            zzkhVar4 = (zzkh) zzkpVar;
                                            iZza10 = zziw.zzc(bArr, i43, bArr.length, zzivVar3);
                                            i76 = zzivVar3.zza + iZza10;
                                            while (iZza10 < i76) {
                                                iZza10 = zziw.zza(bArr, iZza10, zzivVar3);
                                                int i1217 = zzivVar3.zza;
                                                int i1218 = zzjh.zza;
                                                zzkhVar4.zzh((-(i1217 & 1)) ^ (i1217 >>> 1));
                                            }
                                            if (iZza10 != i76) {
                                                throw new zzkv("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        } else if (i15 == 0) {
                                            i13 = i13;
                                            i47 = i47;
                                            i48 = i72;
                                            iZzo = i43;
                                            if (iZzo != i43) {
                                                i3 = i3;
                                                i7 = iZzo;
                                                zzivVar2 = zzivVar3;
                                                i11 = i48;
                                                i12 = i47;
                                                unsafe2 = unsafe;
                                            } else {
                                                i3 = i3;
                                                i87 = i13;
                                                i2 = i42;
                                                i88 = i48;
                                                i89 = i8;
                                                i90 = i47;
                                                i91 = i9;
                                                unsafe2 = unsafe;
                                                zzivVar6 = zzivVar3;
                                            }
                                            i86 = i10;
                                            break;
                                        } else {
                                            int i1219 = zziw.zza;
                                            zzkhVar3 = (zzkh) zzkpVar;
                                            iZza10 = zziw.zza(bArr, i43, zzivVar3);
                                            int i1310 = zzivVar3.zza;
                                            int i1311 = zzjh.zza;
                                            zzkhVar3.zzh((-(i1310 & 1)) ^ (i1310 >>> 1));
                                            while (iZza10 < i42) {
                                                iZza11 = zziw.zza(bArr, iZza10, zzivVar3);
                                                if (i72 == zzivVar3.zza) {
                                                    iZza10 = zziw.zza(bArr, iZza11, zzivVar3);
                                                    int i1312 = zzivVar3.zza;
                                                    zzkhVar3.zzh((-(i1312 & 1)) ^ (i1312 >>> 1));
                                                }
                                            }
                                        }
                                        zzivVar3 = zzivVar3;
                                        iZzo = iZza10;
                                        i42 = i42;
                                        unsafe = unsafe;
                                        i13 = i13;
                                        i47 = i47;
                                        i48 = i72;
                                        if (iZzo != i43) {
                                            i3 = i3;
                                            i7 = iZzo;
                                            zzivVar2 = zzivVar3;
                                            i11 = i48;
                                            i12 = i47;
                                            unsafe2 = unsafe;
                                        } else {
                                            i3 = i3;
                                            i87 = i13;
                                            i2 = i42;
                                            i88 = i48;
                                            i89 = i8;
                                            i90 = i47;
                                            i91 = i9;
                                            unsafe2 = unsafe;
                                            zzivVar6 = zzivVar3;
                                        }
                                        i86 = i10;
                                        break;
                                    case 34:
                                    case 48:
                                        if (i15 == 2) {
                                            int i1313 = zziw.zza;
                                            zzlaVar6 = (zzla) zzkpVar;
                                            iZzc5 = zziw.zzc(bArr, i43, bArr.length, zzivVar3);
                                            i77 = zzivVar3.zza + iZzc5;
                                            while (iZzc5 < i77) {
                                                iZzc5 = zziw.zzd(bArr, iZzc5, zzivVar3);
                                                long j10 = zzivVar3.zzb;
                                                int i1314 = zzjh.zza;
                                                zzlaVar6.zze((j10 >>> 1) ^ (-(j10 & 1)));
                                            }
                                            if (iZzc5 == i77) {
                                                throw new zzkv("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzivVar3 = zzivVar3;
                                            iZzo = iZzc5;
                                            i42 = i42;
                                            unsafe = unsafe;
                                            i13 = i13;
                                            i47 = i47;
                                            i48 = i17;
                                        } else if (i15 == 0) {
                                            int i1315 = zziw.zza;
                                            zzlaVar5 = (zzla) zzkpVar;
                                            iZza10 = zziw.zzd(bArr, i43, zzivVar3);
                                            long j11 = zzivVar3.zzb;
                                            int i1316 = zzjh.zza;
                                            zzlaVar5.zze((-(j11 & 1)) ^ (j11 >>> 1));
                                            while (true) {
                                                if (iZza10 < i42) {
                                                    iZza12 = zziw.zza(bArr, iZza10, zzivVar3);
                                                    i72 = i17;
                                                    if (i72 == zzivVar3.zza) {
                                                        iZza10 = zziw.zzd(bArr, iZza12, zzivVar3);
                                                        long j12 = zzivVar3.zzb;
                                                        zzlaVar5.zze((-(j12 & 1)) ^ (j12 >>> 1));
                                                        i17 = i72;
                                                    }
                                                } else {
                                                    i72 = i17;
                                                }
                                            }
                                            zzivVar3 = zzivVar3;
                                            iZzo = iZza10;
                                            i42 = i42;
                                            unsafe = unsafe;
                                            i13 = i13;
                                            i47 = i47;
                                            i48 = i72;
                                        } else {
                                            zzivVar3 = zzivVar3;
                                            i42 = i42;
                                            unsafe = unsafe;
                                            i13 = i13;
                                            i47 = i47;
                                            i48 = i17;
                                            iZzo = i43;
                                        }
                                        if (iZzo != i43) {
                                            i3 = i3;
                                            i7 = iZzo;
                                            zzivVar2 = zzivVar3;
                                            i11 = i48;
                                            i12 = i47;
                                            unsafe2 = unsafe;
                                        } else {
                                            i3 = i3;
                                            i87 = i13;
                                            i2 = i42;
                                            i88 = i48;
                                            i89 = i8;
                                            i90 = i47;
                                            i91 = i9;
                                            unsafe2 = unsafe;
                                            zzivVar6 = zzivVar3;
                                        }
                                        i86 = i10;
                                        break;
                                    default:
                                        zzivVar3 = zzivVar3;
                                        i42 = i42;
                                        unsafe = unsafe;
                                        i13 = i13;
                                        i47 = i47;
                                        i48 = i17;
                                        if (i15 == 3) {
                                            i78 = (i48 & (-8)) | 4;
                                            zzlrVarZzp = this.zzp(i13);
                                            iZzo = zziw.zzi(zzlrVarZzp, bArr, i43, i2, i78, zzivVar);
                                            zzkpVar.add(zzivVar3.zzc);
                                            while (iZzo < i42) {
                                                iZza13 = zziw.zza(bArr, iZzo, zzivVar3);
                                                if (i48 == zzivVar3.zza) {
                                                    iZzo = zziw.zzi(zzlrVarZzp, bArr, iZza13, i2, i78, zzivVar);
                                                    zzkpVar.add(zzivVar3.zzc);
                                                }
                                            }
                                        } else {
                                            iZzo = i43;
                                        }
                                        if (iZzo != i43) {
                                            i3 = i3;
                                            i7 = iZzo;
                                            zzivVar2 = zzivVar3;
                                            i11 = i48;
                                            i12 = i47;
                                            unsafe2 = unsafe;
                                        } else {
                                            i3 = i3;
                                            i87 = i13;
                                            i2 = i42;
                                            i88 = i48;
                                            i89 = i8;
                                            i90 = i47;
                                            i91 = i9;
                                            unsafe2 = unsafe;
                                            zzivVar6 = zzivVar3;
                                        }
                                        i86 = i10;
                                        break;
                                }
                            } else {
                                zzivVar2 = zzivVar3;
                                i44 = i13;
                                i90 = i47;
                                i45 = i17;
                                if (i18 == 50) {
                                    unsafe2 = unsafe;
                                    j3 = iArr[i44 + 2] & 1048575;
                                    switch (i18) {
                                        case 51:
                                            zzivVar2 = zzivVar2;
                                            unsafe2 = unsafe2;
                                            i11 = i45;
                                            i79 = i43;
                                            i12 = i90;
                                            i44 = i44;
                                            if (i15 == 1) {
                                                iZzo = i79 + 8;
                                                unsafe2.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(zziw.zzf(bArr, i79))));
                                                unsafe2.putInt(obj, j3, i12);
                                            } else {
                                                iZzo = i79;
                                            }
                                            if (iZzo != i79) {
                                                this = this;
                                                i2 = i2;
                                                i3 = i3;
                                                i88 = i11;
                                                i90 = i12;
                                                i86 = 0;
                                                i89 = i8;
                                                i87 = i44;
                                                i91 = i9;
                                                zzivVar6 = zzivVar2;
                                            } else {
                                                i3 = i3;
                                                i7 = iZzo;
                                                i13 = i44;
                                            }
                                            break;
                                        case 52:
                                            zzivVar2 = zzivVar2;
                                            unsafe2 = unsafe2;
                                            i11 = i45;
                                            i79 = i43;
                                            i12 = i90;
                                            i44 = i44;
                                            if (i15 == 5) {
                                                iZzo = i79 + 4;
                                                unsafe2.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(zziw.zze(bArr, i79))));
                                                unsafe2.putInt(obj, j3, i12);
                                            } else {
                                                iZzo = i79;
                                            }
                                            if (iZzo != i79) {
                                                this = this;
                                                i2 = i2;
                                                i3 = i3;
                                                i88 = i11;
                                                i90 = i12;
                                                i86 = 0;
                                                i89 = i8;
                                                i87 = i44;
                                                i91 = i9;
                                                zzivVar6 = zzivVar2;
                                            } else {
                                                i3 = i3;
                                                i7 = iZzo;
                                                i13 = i44;
                                            }
                                            break;
                                        case 53:
                                        case 54:
                                            zzivVar2 = zzivVar2;
                                            unsafe2 = unsafe2;
                                            i11 = i45;
                                            i79 = i43;
                                            i12 = i90;
                                            i44 = i44;
                                            if (i15 == 0) {
                                                iZzd2 = zziw.zzd(bArr, i79, zzivVar2);
                                                unsafe2.putObject(obj, j, Long.valueOf(zzivVar2.zzb));
                                                unsafe2.putInt(obj, j3, i12);
                                                iZzo = iZzd2;
                                            } else {
                                                iZzo = i79;
                                            }
                                            if (iZzo != i79) {
                                                this = this;
                                                i2 = i2;
                                                i3 = i3;
                                                i88 = i11;
                                                i90 = i12;
                                                i86 = 0;
                                                i89 = i8;
                                                i87 = i44;
                                                i91 = i9;
                                                zzivVar6 = zzivVar2;
                                            } else {
                                                i3 = i3;
                                                i7 = iZzo;
                                                i13 = i44;
                                            }
                                            break;
                                        case 55:
                                        case 62:
                                            zzivVar2 = zzivVar2;
                                            unsafe2 = unsafe2;
                                            i11 = i45;
                                            i79 = i43;
                                            i12 = i90;
                                            i44 = i44;
                                            if (i15 == 0) {
                                                iZzd2 = zziw.zza(bArr, i79, zzivVar2);
                                                unsafe2.putObject(obj, j, Integer.valueOf(zzivVar2.zza));
                                                unsafe2.putInt(obj, j3, i12);
                                                iZzo = iZzd2;
                                            } else {
                                                iZzo = i79;
                                            }
                                            if (iZzo != i79) {
                                                this = this;
                                                i2 = i2;
                                                i3 = i3;
                                                i88 = i11;
                                                i90 = i12;
                                                i86 = 0;
                                                i89 = i8;
                                                i87 = i44;
                                                i91 = i9;
                                                zzivVar6 = zzivVar2;
                                            } else {
                                                i3 = i3;
                                                i7 = iZzo;
                                                i13 = i44;
                                            }
                                            break;
                                        case 56:
                                        case 65:
                                            zzivVar2 = zzivVar2;
                                            unsafe2 = unsafe2;
                                            i11 = i45;
                                            i79 = i43;
                                            i12 = i90;
                                            i44 = i44;
                                            if (i15 == 1) {
                                                iZzo = i79 + 8;
                                                unsafe2.putObject(obj, j, Long.valueOf(zziw.zzf(bArr, i79)));
                                                unsafe2.putInt(obj, j3, i12);
                                            } else {
                                                iZzo = i79;
                                            }
                                            if (iZzo != i79) {
                                                this = this;
                                                i2 = i2;
                                                i3 = i3;
                                                i88 = i11;
                                                i90 = i12;
                                                i86 = 0;
                                                i89 = i8;
                                                i87 = i44;
                                                i91 = i9;
                                                zzivVar6 = zzivVar2;
                                            } else {
                                                i3 = i3;
                                                i7 = iZzo;
                                                i13 = i44;
                                            }
                                            break;
                                        case 57:
                                        case 64:
                                            zzivVar2 = zzivVar2;
                                            unsafe2 = unsafe2;
                                            i11 = i45;
                                            i79 = i43;
                                            i12 = i90;
                                            i44 = i44;
                                            if (i15 == 5) {
                                                iZzo = i79 + 4;
                                                unsafe2.putObject(obj, j, Integer.valueOf(zziw.zze(bArr, i79)));
                                                unsafe2.putInt(obj, j3, i12);
                                            } else {
                                                iZzo = i79;
                                            }
                                            if (iZzo != i79) {
                                                this = this;
                                                i2 = i2;
                                                i3 = i3;
                                                i88 = i11;
                                                i90 = i12;
                                                i86 = 0;
                                                i89 = i8;
                                                i87 = i44;
                                                i91 = i9;
                                                zzivVar6 = zzivVar2;
                                            } else {
                                                i3 = i3;
                                                i7 = iZzo;
                                                i13 = i44;
                                            }
                                            break;
                                        case 58:
                                            zzivVar2 = zzivVar2;
                                            unsafe2 = unsafe2;
                                            i11 = i45;
                                            i79 = i43;
                                            i12 = i90;
                                            i44 = i44;
                                            if (i15 == 0) {
                                                iZzd2 = zziw.zzd(bArr, i79, zzivVar2);
                                                if (zzivVar2.zzb != 0) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                unsafe2.putObject(obj, j, Boolean.valueOf(z5));
                                                unsafe2.putInt(obj, j3, i12);
                                                iZzo = iZzd2;
                                            } else {
                                                iZzo = i79;
                                            }
                                            if (iZzo != i79) {
                                                this = this;
                                                i2 = i2;
                                                i3 = i3;
                                                i88 = i11;
                                                i90 = i12;
                                                i86 = 0;
                                                i89 = i8;
                                                i87 = i44;
                                                i91 = i9;
                                                zzivVar6 = zzivVar2;
                                            } else {
                                                i3 = i3;
                                                i7 = iZzo;
                                                i13 = i44;
                                            }
                                            break;
                                        case 59:
                                            zzivVar2 = zzivVar2;
                                            unsafe2 = unsafe2;
                                            i11 = i45;
                                            i79 = i43;
                                            i12 = i90;
                                            i44 = i44;
                                            if (i15 == 2) {
                                                iZzo = zziw.zzc(bArr, i79, bArr.length, zzivVar2);
                                                i80 = zzivVar2.zza;
                                                if (i80 == 0) {
                                                    unsafe2.putObject(obj, j, "");
                                                } else {
                                                    i81 = iZzo + i80;
                                                    if ((i16 & 536870912) == 0) {
                                                    }
                                                    unsafe2.putObject(obj, j, new String(bArr, iZzo, i80, StandardCharsets.UTF_8));
                                                    iZzo = i81;
                                                }
                                                unsafe2.putInt(obj, j3, i12);
                                            } else {
                                                iZzo = i79;
                                            }
                                            if (iZzo != i79) {
                                                this = this;
                                                i2 = i2;
                                                i3 = i3;
                                                i88 = i11;
                                                i90 = i12;
                                                i86 = 0;
                                                i89 = i8;
                                                i87 = i44;
                                                i91 = i9;
                                                zzivVar6 = zzivVar2;
                                            } else {
                                                i3 = i3;
                                                i7 = iZzo;
                                                i13 = i44;
                                            }
                                            break;
                                        case 60:
                                            i82 = i45;
                                            i83 = i43;
                                            i12 = i90;
                                            if (i15 == 2) {
                                                Object objZzu3 = this.zzu(obj, i12, i44);
                                                unsafe2 = unsafe2;
                                                iZzo = zziw.zzj(objZzu3, this.zzp(i44), bArr, i83, i2, zzivVar);
                                                this.zzv(obj, i12, i44, objZzu3);
                                                i11 = i82;
                                                i44 = i44;
                                                zzivVar2 = zzivVar2;
                                                i79 = i83;
                                            } else {
                                                i11 = i82;
                                                i79 = i83;
                                                iZzo = i79;
                                            }
                                            if (iZzo != i79) {
                                                this = this;
                                                i2 = i2;
                                                i3 = i3;
                                                i88 = i11;
                                                i90 = i12;
                                                i86 = 0;
                                                i89 = i8;
                                                i87 = i44;
                                                i91 = i9;
                                                zzivVar6 = zzivVar2;
                                            } else {
                                                i3 = i3;
                                                i7 = iZzo;
                                                i13 = i44;
                                            }
                                            break;
                                        case 61:
                                            i82 = i45;
                                            i83 = i43;
                                            i12 = i90;
                                            if (i15 == 2) {
                                                iZzg = zziw.zzg(bArr, i83, zzivVar2);
                                                unsafe2.putObject(obj, j, zzivVar2.zzc);
                                                unsafe2.putInt(obj, j3, i12);
                                                i44 = i44;
                                                iZzo = iZzg;
                                                zzivVar2 = zzivVar2;
                                                unsafe2 = unsafe2;
                                                i11 = i82;
                                                i79 = i83;
                                                if (iZzo != i79) {
                                                    this = this;
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i88 = i11;
                                                    i90 = i12;
                                                    i86 = 0;
                                                    i89 = i8;
                                                    i87 = i44;
                                                    i91 = i9;
                                                    zzivVar6 = zzivVar2;
                                                } else {
                                                    i3 = i3;
                                                    i7 = iZzo;
                                                    i13 = i44;
                                                }
                                            } else {
                                                i11 = i82;
                                                i79 = i83;
                                                iZzo = i79;
                                                if (iZzo != i79) {
                                                    this = this;
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i88 = i11;
                                                    i90 = i12;
                                                    i86 = 0;
                                                    i89 = i8;
                                                    i87 = i44;
                                                    i91 = i9;
                                                    zzivVar6 = zzivVar2;
                                                } else {
                                                    i3 = i3;
                                                    i7 = iZzo;
                                                    i13 = i44;
                                                }
                                            }
                                            break;
                                        case 63:
                                            i83 = i43;
                                            i84 = i45;
                                            i12 = i90;
                                            if (i15 == 0) {
                                                iZzg = zziw.zza(bArr, i83, zzivVar2);
                                                i85 = zzivVar2.zza;
                                                zzklVarZzr2 = this.zzr(i44);
                                                if (zzklVarZzr2 != null) {
                                                    i82 = i84;
                                                    unsafe2.putObject(obj, j, Integer.valueOf(i85));
                                                    unsafe2.putInt(obj, j3, i12);
                                                } else {
                                                    i82 = i84;
                                                    unsafe2.putObject(obj, j, Integer.valueOf(i85));
                                                    unsafe2.putInt(obj, j3, i12);
                                                }
                                                i44 = i44;
                                                iZzo = iZzg;
                                                zzivVar2 = zzivVar2;
                                                unsafe2 = unsafe2;
                                                i11 = i82;
                                                i79 = i83;
                                                if (iZzo != i79) {
                                                    this = this;
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i88 = i11;
                                                    i90 = i12;
                                                    i86 = 0;
                                                    i89 = i8;
                                                    i87 = i44;
                                                    i91 = i9;
                                                    zzivVar6 = zzivVar2;
                                                } else {
                                                    i3 = i3;
                                                    i7 = iZzo;
                                                    i13 = i44;
                                                }
                                            }
                                            i44 = i44;
                                            zzivVar2 = zzivVar2;
                                            unsafe2 = unsafe2;
                                            i11 = i84;
                                            i79 = i83;
                                            iZzo = i79;
                                            if (iZzo != i79) {
                                                this = this;
                                                i2 = i2;
                                                i3 = i3;
                                                i88 = i11;
                                                i90 = i12;
                                                i86 = 0;
                                                i89 = i8;
                                                i87 = i44;
                                                i91 = i9;
                                                zzivVar6 = zzivVar2;
                                            } else {
                                                i3 = i3;
                                                i7 = iZzo;
                                                i13 = i44;
                                            }
                                            break;
                                        case 66:
                                            i83 = i43;
                                            i84 = i45;
                                            i12 = i90;
                                            if (i15 == 0) {
                                                iZza14 = zziw.zza(bArr, i83, zzivVar2);
                                                int i1317 = zzivVar2.zza;
                                                int i1318 = zzjh.zza;
                                                unsafe2.putObject(obj, j, Integer.valueOf((-(i1317 & 1)) ^ (i1317 >>> 1)));
                                                unsafe2.putInt(obj, j3, i12);
                                                iZzo = iZza14;
                                                i11 = i84;
                                                i79 = i83;
                                                if (iZzo != i79) {
                                                    this = this;
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i88 = i11;
                                                    i90 = i12;
                                                    i86 = 0;
                                                    i89 = i8;
                                                    i87 = i44;
                                                    i91 = i9;
                                                    zzivVar6 = zzivVar2;
                                                } else {
                                                    i3 = i3;
                                                    i7 = iZzo;
                                                    i13 = i44;
                                                }
                                            }
                                            i44 = i44;
                                            zzivVar2 = zzivVar2;
                                            unsafe2 = unsafe2;
                                            i11 = i84;
                                            i79 = i83;
                                            iZzo = i79;
                                            if (iZzo != i79) {
                                                this = this;
                                                i2 = i2;
                                                i3 = i3;
                                                i88 = i11;
                                                i90 = i12;
                                                i86 = 0;
                                                i89 = i8;
                                                i87 = i44;
                                                i91 = i9;
                                                zzivVar6 = zzivVar2;
                                            } else {
                                                i3 = i3;
                                                i7 = iZzo;
                                                i13 = i44;
                                            }
                                            break;
                                        case 67:
                                            i83 = i43;
                                            i84 = i45;
                                            i12 = i90;
                                            if (i15 == 0) {
                                                iZza14 = zziw.zzd(bArr, i83, zzivVar2);
                                                long j13 = zzivVar2.zzb;
                                                int i1319 = zzjh.zza;
                                                unsafe2.putObject(obj, j, Long.valueOf((j13 >>> 1) ^ (-(j13 & 1))));
                                                unsafe2.putInt(obj, j3, i12);
                                                iZzo = iZza14;
                                                i11 = i84;
                                                i79 = i83;
                                                if (iZzo != i79) {
                                                    this = this;
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i88 = i11;
                                                    i90 = i12;
                                                    i86 = 0;
                                                    i89 = i8;
                                                    i87 = i44;
                                                    i91 = i9;
                                                    zzivVar6 = zzivVar2;
                                                } else {
                                                    i3 = i3;
                                                    i7 = iZzo;
                                                    i13 = i44;
                                                }
                                            }
                                            i44 = i44;
                                            zzivVar2 = zzivVar2;
                                            unsafe2 = unsafe2;
                                            i11 = i84;
                                            i79 = i83;
                                            iZzo = i79;
                                            if (iZzo != i79) {
                                                this = this;
                                                i2 = i2;
                                                i3 = i3;
                                                i88 = i11;
                                                i90 = i12;
                                                i86 = 0;
                                                i89 = i8;
                                                i87 = i44;
                                                i91 = i9;
                                                zzivVar6 = zzivVar2;
                                            } else {
                                                i3 = i3;
                                                i7 = iZzo;
                                                i13 = i44;
                                            }
                                            break;
                                        case 68:
                                            if (i15 == 3) {
                                                Object objZzu4 = this.zzu(obj, i90, i44);
                                                i84 = i45;
                                                i83 = i43;
                                                int iZzk4 = zziw.zzk(objZzu4, this.zzp(i44), bArr, i43, i2, (i45 & (-8)) | 4, zzivVar);
                                                this.zzv(obj, i90, i44, objZzu4);
                                                i12 = i90;
                                                iZzo = iZzk4;
                                                i11 = i84;
                                                i79 = i83;
                                                if (iZzo != i79) {
                                                    this = this;
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i88 = i11;
                                                    i90 = i12;
                                                    i86 = 0;
                                                    i89 = i8;
                                                    i87 = i44;
                                                    i91 = i9;
                                                    zzivVar6 = zzivVar2;
                                                } else {
                                                    i3 = i3;
                                                    i7 = iZzo;
                                                    i13 = i44;
                                                }
                                                break;
                                            }
                                        default:
                                            zzivVar2 = zzivVar2;
                                            unsafe2 = unsafe2;
                                            i11 = i45;
                                            i79 = i43;
                                            i12 = i90;
                                            i44 = i44;
                                            iZzo = i79;
                                            if (iZzo != i79) {
                                                this = this;
                                                i2 = i2;
                                                i3 = i3;
                                                i88 = i11;
                                                i90 = i12;
                                                i86 = 0;
                                                i89 = i8;
                                                i87 = i44;
                                                i91 = i9;
                                                zzivVar6 = zzivVar2;
                                            } else {
                                                i3 = i3;
                                                i7 = iZzo;
                                                i13 = i44;
                                            }
                                            break;
                                    }
                                } else {
                                    if (i15 == 2) {
                                        Object objZzq2 = this.zzq(i44);
                                        object = unsafe.getObject(obj, j);
                                        if (!((zzlc) object).zze()) {
                                            zzlc zzlcVarZzc2 = zzlc.zza().zzc();
                                            zzld.zza(zzlcVarZzc2, object);
                                            unsafe.putObject(obj, j, zzlcVarZzc2);
                                        }
                                        throw null;
                                    }
                                    unsafe = unsafe;
                                }
                            }
                        } else if (i15 == 2) {
                            zzkpVarZzg = (zzkp) unsafe.getObject(obj, j);
                            if (!zzkpVarZzg.zza()) {
                                size = zzkpVarZzg.size();
                                if (size == 0) {
                                    i46 = 10;
                                } else {
                                    i46 = size + size;
                                }
                                zzkpVarZzg = zzkpVarZzg.zzg(i46);
                                unsafe.putObject(obj, j, zzkpVarZzg);
                            }
                            i3 = i3;
                            zzivVar6 = zzivVar3;
                            iZzo = zziw.zzn(this.zzp(i87), i17, bArr, i43, i2, zzkpVarZzg, zzivVar);
                            i2 = i42;
                            unsafe2 = unsafe;
                            i86 = 0;
                            i88 = i17;
                            i89 = i8;
                            i91 = i9;
                        } else {
                            zzivVar2 = zzivVar3;
                            i44 = i87;
                            i45 = i17;
                        }
                        i13 = i44;
                        zzivVar2 = zzivVar2;
                        i7 = i43;
                        unsafe2 = unsafe;
                        i11 = i45;
                        i12 = i90;
                    }
                }
                if (i11 == i3) {
                }
                if (this.zzh) {
                    zzjsVar = zzivVar2.zzd;
                    int i143 = zzjs.zzb;
                    int i144 = zziu.zza;
                    if (zzjsVar != zzjs.zza) {
                        zzlhVar = this.zzg;
                        int i145 = zziw.zza;
                        if (zzjsVar.zzb(zzlhVar, i12) == null) {
                            throw null;
                        }
                        i14 = i11;
                        iZzo = zziw.zzo(i11, bArr, i7, i2, zzg(obj), zzivVar);
                    } else {
                        i14 = i11;
                        iZzo = zziw.zzo(i14, bArr, i7, i2, zzg(obj), zzivVar);
                    }
                } else {
                    i14 = i11;
                    iZzo = zziw.zzo(i14, bArr, i7, i2, zzg(obj), zzivVar);
                }
                i2 = i2;
                i87 = i13;
                i90 = i12;
                i88 = i14;
                i89 = i8;
                i91 = i9;
                i3 = i3;
                this = this;
                zzivVar6 = zzivVar2;
                i86 = i10;
            } else {
                zzlkVar = this;
                i3 = i3;
                i4 = 1048575;
            }
        }
        if (i91 != i4) {
            unsafe2.putInt(obj, i91, i89);
        }
        for (int i146 = zzlkVar.zzj; i146 < zzlkVar.zzk; i146++) {
            int[] iArr2 = zzlkVar.zzi;
            int[] iArr3 = zzlkVar.zzc;
            int i147 = iArr2[i146];
            int i148 = iArr3[i147];
            Object objZzl = zzmh.zzl(obj, zzlkVar.zzx(i147) & i4);
            if (objZzl != null && zzlkVar.zzr(i147) != null) {
                throw null;
            }
        }
        if (i3 == 0) {
            if (iZzo != i2) {
                throw new zzkv("Failed to parse the message.");
            }
        } else if (iZzo > i2 || i88 != i3) {
            throw new zzkv("Failed to parse the message.");
        }
        return iZzo;
    }

    @Override // com.google.android.gms.internal.dtdi.zzlr
    public final void zzi(Object obj, byte[] bArr, int i, int i2, zziv zzivVar) throws IOException {
        zzh(obj, bArr, i, i2, 0, zzivVar);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.dtdi.zzlr
    public final void zzj(Object obj) {
        if (zzz(obj)) {
            if (obj instanceof zzkg) {
                zzkg zzkgVar = (zzkg) obj;
                zzkgVar.zzB(Integer.MAX_VALUE);
                zzkgVar.zza = 0;
                zzkgVar.zzs();
            }
            int[] iArr = this.zzc;
            for (int i = 0; i < iArr.length; i += 3) {
                int iZzx = zzx(i);
                int i2 = 1048575 & iZzx;
                int i3 = (iZzx >>> 20) & 255;
                long j = i2;
                if (i3 != 9) {
                    if (i3 != 60 && i3 != 68) {
                        switch (i3) {
                            case 17:
                                if (zzF(obj, i)) {
                                    zzp(i).zzj(zzb.getObject(obj, j));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                ((zzkp) zzmh.zzl(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzlc) object).zzd();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (zzH(obj, iArr[i], i)) {
                        zzp(i).zzj(zzb.getObject(obj, j));
                    }
                } else if (zzF(obj, i)) {
                    zzp(i).zzj(zzb.getObject(obj, j));
                }
            }
            ((zzkg) obj).zzc.zzd();
            if (this.zzh) {
                ((zzkd) obj).zzb.zzb();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0099  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00be A[LOOP:1: B:45:0x00ad->B:50:0x00be, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00db A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.dtdi.zzlr
    public final boolean zzk(Object obj) {
        int i;
        int i2;
        List list;
        zzlr zzlrVarZzp;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.zzj) {
            int i7 = this.zzi[i6];
            int iZzx = zzx(i7);
            int[] iArr = this.zzc;
            int i8 = iArr[i7 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i4) {
                if (i9 != 1048575) {
                    i5 = zzb.getInt(obj, i9);
                }
                i2 = i5;
                i = i9;
            } else {
                i = i4;
                i2 = i5;
            }
            if ((268435456 & iZzx) != 0 && !zzE(obj, i7, i, i2, i10)) {
                return false;
            }
            int i11 = (iZzx >>> 20) & 255;
            if (i11 == 9 || i11 == 17) {
                if (zzE(obj, i7, i, i2, i10) && !zzw(obj, iZzx, zzp(i7))) {
                    return false;
                }
            } else if (i11 == 27) {
                list = (List) zzmh.zzl(obj, iZzx & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzlrVarZzp = zzp(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!zzlrVarZzp.zzk(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (i11 == 60 || i11 == 68) {
                if (zzH(obj, iArr[i7], i7) && !zzw(obj, iZzx, zzp(i7))) {
                    return false;
                }
            } else if (i11 == 49) {
                list = (List) zzmh.zzl(obj, iZzx & 1048575);
                if (list.isEmpty()) {
                    zzlrVarZzp = zzp(i7);
                    while (i3 < list.size()) {
                        if (!zzlrVarZzp.zzk(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (i11 == 50 && !((zzlc) zzmh.zzl(obj, iZzx & 1048575)).isEmpty()) {
                throw null;
            }
            i6++;
            i4 = i;
            i5 = i2;
        }
        return !this.zzh || ((zzkd) obj).zzb.zzd();
    }
}
