package com.google.android.gms.internal.dtdi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzcn extends zzkg implements zzli {
    private static final zzcn zzh;
    private int zzb;
    private zzck zzd;
    private int zze;
    private String zzf = "";
    private zzjp zzg;

    static {
        zzcn zzcnVar = new zzcn();
        zzh = zzcnVar;
        zzkg.zzF(zzcn.class, zzcnVar);
    }

    private zzcn() {
    }

    @Override // com.google.android.gms.internal.dtdi.zzkg
    protected final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzG(zzh, "\u0004\u0004\u0000\u0001\u0001\u0005\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0004ဈ\u0002\u0005ဉ\u0003", new Object[]{"zzb", "zzd", "zze", zzr.zza, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzcn();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzcm(bArr);
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }
}
