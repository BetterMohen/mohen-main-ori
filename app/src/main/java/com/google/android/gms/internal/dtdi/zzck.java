package com.google.android.gms.internal.dtdi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzck extends zzkg implements zzli {
    private static final zzck zzf;
    private int zzb;
    private int zzd;
    private int zze;

    static {
        zzck zzckVar = new zzck();
        zzf = zzckVar;
        zzkg.zzF(zzck.class, zzckVar);
    }

    private zzck() {
    }

    public static zzcj zza() {
        return (zzcj) zzf.zzz();
    }

    final /* synthetic */ void zzb(zzq zzqVar) {
        this.zzd = zzqVar.zza();
        this.zzb |= 1;
    }

    final /* synthetic */ void zzc(zzh zzhVar) {
        this.zze = zzhVar.zza();
        this.zzb |= 2;
    }

    @Override // com.google.android.gms.internal.dtdi.zzkg
    protected final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzG(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zzd", zzp.zza, "zze", zzg.zza});
        }
        if (i2 == 3) {
            return new zzck();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzcj(bArr);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }
}
