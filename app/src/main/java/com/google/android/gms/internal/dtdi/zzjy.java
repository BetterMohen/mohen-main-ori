package com.google.android.gms.internal.dtdi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public enum zzjy {
    DOUBLE(0, 1, zzkw.DOUBLE),
    FLOAT(1, 1, zzkw.FLOAT),
    INT64(2, 1, zzkw.LONG),
    UINT64(3, 1, zzkw.LONG),
    INT32(4, 1, zzkw.INT),
    FIXED64(5, 1, zzkw.LONG),
    FIXED32(6, 1, zzkw.INT),
    BOOL(7, 1, zzkw.BOOLEAN),
    STRING(8, 1, zzkw.STRING),
    MESSAGE(9, 1, zzkw.MESSAGE),
    BYTES(10, 1, zzkw.BYTE_STRING),
    UINT32(11, 1, zzkw.INT),
    ENUM(12, 1, zzkw.ENUM),
    SFIXED32(13, 1, zzkw.INT),
    SFIXED64(14, 1, zzkw.LONG),
    SINT32(15, 1, zzkw.INT),
    SINT64(16, 1, zzkw.LONG),
    GROUP(17, 1, zzkw.MESSAGE),
    DOUBLE_LIST(18, 2, zzkw.DOUBLE),
    FLOAT_LIST(19, 2, zzkw.FLOAT),
    INT64_LIST(20, 2, zzkw.LONG),
    UINT64_LIST(21, 2, zzkw.LONG),
    INT32_LIST(22, 2, zzkw.INT),
    FIXED64_LIST(23, 2, zzkw.LONG),
    FIXED32_LIST(24, 2, zzkw.INT),
    BOOL_LIST(25, 2, zzkw.BOOLEAN),
    STRING_LIST(26, 2, zzkw.STRING),
    MESSAGE_LIST(27, 2, zzkw.MESSAGE),
    BYTES_LIST(28, 2, zzkw.BYTE_STRING),
    UINT32_LIST(29, 2, zzkw.INT),
    ENUM_LIST(30, 2, zzkw.ENUM),
    SFIXED32_LIST(31, 2, zzkw.INT),
    SFIXED64_LIST(32, 2, zzkw.LONG),
    SINT32_LIST(33, 2, zzkw.INT),
    SINT64_LIST(34, 2, zzkw.LONG),
    DOUBLE_LIST_PACKED(35, 3, zzkw.DOUBLE),
    FLOAT_LIST_PACKED(36, 3, zzkw.FLOAT),
    INT64_LIST_PACKED(37, 3, zzkw.LONG),
    UINT64_LIST_PACKED(38, 3, zzkw.LONG),
    INT32_LIST_PACKED(39, 3, zzkw.INT),
    FIXED64_LIST_PACKED(40, 3, zzkw.LONG),
    FIXED32_LIST_PACKED(41, 3, zzkw.INT),
    BOOL_LIST_PACKED(42, 3, zzkw.BOOLEAN),
    UINT32_LIST_PACKED(43, 3, zzkw.INT),
    ENUM_LIST_PACKED(44, 3, zzkw.ENUM),
    SFIXED32_LIST_PACKED(45, 3, zzkw.INT),
    SFIXED64_LIST_PACKED(46, 3, zzkw.LONG),
    SINT32_LIST_PACKED(47, 3, zzkw.INT),
    SINT64_LIST_PACKED(48, 3, zzkw.LONG),
    GROUP_LIST(49, 2, zzkw.MESSAGE),
    MAP(50, 4, zzkw.VOID);

    private static final zzjy[] zzaa;
    private final int zzZ;

    static {
        zzjy[] zzjyVarArrValues = values();
        zzaa = new zzjy[zzjyVarArrValues.length];
        for (zzjy zzjyVar : zzjyVarArrValues) {
            zzaa[zzjyVar.zzZ] = zzjyVar;
        }
    }

    zzjy(int i, int i2, zzkw zzkwVar) {
        this.zzZ = i;
        int i3 = i2 - 1;
        if (i3 == 1 || i3 == 3) {
            zzkwVar.zza();
        }
        if (i2 == 1) {
            zzkw zzkwVar2 = zzkw.VOID;
            zzkwVar.ordinal();
        }
    }

    public final int zza() {
        return this.zzZ;
    }
}
