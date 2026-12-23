package com.google.android.gms.internal.dtdi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzcz extends zzkg implements zzli {
    private static final zzcz zzg;
    private int zzb;
    private zzkn zzd = zzI();
    private int zze;
    private zzck zzf;

    static {
        zzcz zzczVar = new zzcz();
        zzg = zzczVar;
        zzkg.zzF(zzcz.class, zzczVar);
    }

    private zzcz() {
    }

    @Override // com.google.android.gms.internal.dtdi.zzkg
    protected final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            zzkl zzklVar = zzs.zza;
            return zzG(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ࠬ\u0002᠌\u0000\u0003ဉ\u0001", new Object[]{"zzb", "zzd", zzklVar, "zze", zzklVar, "zzf"});
        }
        if (i2 == 3) {
            return new zzcz();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzcy(bArr);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }
}
