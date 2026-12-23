package com.google.android.gms.internal.dtdi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzcq extends zzkg implements zzli {
    private static final zzcq zzh;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private zzck zzg;

    static {
        zzcq zzcqVar = new zzcq();
        zzh = zzcqVar;
        zzkg.zzF(zzcq.class, zzcqVar);
    }

    private zzcq() {
    }

    @Override // com.google.android.gms.internal.dtdi.zzkg
    protected final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzG(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004ဉ\u0003", new Object[]{"zzb", "zzd", zza.zza, "zze", zze.zza, "zzf", zzf.zza, "zzg"});
        }
        if (i2 == 3) {
            return new zzcq();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzcp(bArr);
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }
}
