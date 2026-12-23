package com.google.android.gms.internal.dtdi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbt extends zzkg implements zzli {
    private static final zzbt zzh;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        zzbt zzbtVar = new zzbt();
        zzh = zzbtVar;
        zzkg.zzF(zzbt.class, zzbtVar);
    }

    private zzbt() {
    }

    @Override // com.google.android.gms.internal.dtdi.zzkg
    protected final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            zzkl zzklVar = zzo.zza;
            zzkl zzklVar2 = zzn.zza;
            return zzG(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004᠌\u0003", new Object[]{"zzb", "zzd", zzklVar, "zze", zzklVar, "zzf", zzklVar2, "zzg", zzklVar2});
        }
        if (i2 == 3) {
            return new zzbt();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzbs(bArr);
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }
}
