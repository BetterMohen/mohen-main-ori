package com.google.android.gms.internal.dtdi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbx extends zzkg implements zzli {
    private static final zzbx zzf;
    private int zzb;
    private long zzd;
    private zzck zze;

    static {
        zzbx zzbxVar = new zzbx();
        zzf = zzbxVar;
        zzkg.zzF(zzbx.class, zzbxVar);
    }

    private zzbx() {
    }

    @Override // com.google.android.gms.internal.dtdi.zzkg
    protected final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzG(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzbx();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzbw(bArr);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }
}
