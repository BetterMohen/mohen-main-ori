package com.google.android.gms.internal.dtdi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzav extends zzkg implements zzli {
    private static final zzav zzm;
    private int zzb;
    private zzck zzd;
    private int zze;
    private int zzf;
    private zzjp zzg;
    private zzjp zzh;
    private int zzi;
    private zzkn zzj = zzI();
    private int zzk;
    private int zzl;

    static {
        zzav zzavVar = new zzav();
        zzm = zzavVar;
        zzkg.zzF(zzav.class, zzavVar);
    }

    private zzav() {
    }

    @Override // com.google.android.gms.internal.dtdi.zzkg
    protected final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            zzkl zzklVar = zzk.zza;
            return zzG(zzm, "\u0004\t\u0000\u0001\u0001\t\t\u0000\u0001\u0000\u0001ဉ\u0000\u0002င\u0001\u0003င\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006᠌\u0005\u0007ࠬ\b᠌\u0006\t᠌\u0007", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", zzklVar, "zzj", zzklVar, "zzk", zzj.zza, "zzl", zzi.zza});
        }
        if (i2 == 3) {
            return new zzav();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzau(bArr);
        }
        if (i2 != 5) {
            return null;
        }
        return zzm;
    }
}
