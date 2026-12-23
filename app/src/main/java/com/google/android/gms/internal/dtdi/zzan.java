package com.google.android.gms.internal.dtdi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzan extends zzkg implements zzli {
    private static final zzan zzh;
    private int zzb;
    private zzck zzd;
    private int zze;
    private long zzf;
    private zzjp zzg;

    static {
        zzan zzanVar = new zzan();
        zzh = zzanVar;
        zzkg.zzF(zzan.class, zzanVar);
    }

    private zzan() {
    }

    @Override // com.google.android.gms.internal.dtdi.zzkg
    protected final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzG(zzh, "\u0004\u0004\u0000\u0001\u0001\u0005\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003ဃ\u0002\u0005ဉ\u0003", new Object[]{"zzb", "zzd", "zze", zzt.zza, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzan();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzam(bArr);
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }
}
