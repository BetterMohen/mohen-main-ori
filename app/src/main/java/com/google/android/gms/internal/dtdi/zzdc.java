package com.google.android.gms.internal.dtdi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzdc extends zzkg implements zzli {
    private static final zzdc zzj;
    private int zzb;
    private zzct zzd;
    private zzcv zze;
    private zzcz zzf;
    private zzdb zzg;
    private zzcx zzh;
    private zzcq zzi;

    static {
        zzdc zzdcVar = new zzdc();
        zzj = zzdcVar;
        zzkg.zzF(zzdc.class, zzdcVar);
    }

    private zzdc() {
    }

    @Override // com.google.android.gms.internal.dtdi.zzkg
    protected final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzG(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new zzdc();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzcr(bArr);
        }
        if (i2 != 5) {
            return null;
        }
        return zzj;
    }
}
