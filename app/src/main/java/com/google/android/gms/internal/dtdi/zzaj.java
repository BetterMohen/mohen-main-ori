package com.google.android.gms.internal.dtdi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzaj extends zzkg implements zzli {
    private static final zzaj zzh;
    private int zzb;
    private zzck zzd;
    private zzjp zze;
    private int zzf;
    private int zzg;

    static {
        zzaj zzajVar = new zzaj();
        zzh = zzajVar;
        zzkg.zzF(zzaj.class, zzajVar);
    }

    private zzaj() {
    }

    @Override // com.google.android.gms.internal.dtdi.zzkg
    protected final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzG(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003᠌\u0002\u0004᠌\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", zzj.zza, "zzg", zzk.zza});
        }
        if (i2 == 3) {
            return new zzaj();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzai(bArr);
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }
}
