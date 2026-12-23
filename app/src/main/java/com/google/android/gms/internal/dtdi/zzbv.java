package com.google.android.gms.internal.dtdi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbv extends zzkg implements zzli {
    private static final zzbv zzf;
    private int zzb;
    private long zzd;
    private zzck zze;

    static {
        zzbv zzbvVar = new zzbv();
        zzf = zzbvVar;
        zzkg.zzF(zzbv.class, zzbvVar);
    }

    private zzbv() {
    }

    @Override // com.google.android.gms.internal.dtdi.zzkg
    protected final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzG(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzbv();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzbu(bArr);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }
}
