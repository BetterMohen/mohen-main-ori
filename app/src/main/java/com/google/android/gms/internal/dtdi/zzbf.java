package com.google.android.gms.internal.dtdi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbf extends zzkg implements zzli {
    private static final zzbf zze;
    private int zzb;
    private zzck zzd;

    static {
        zzbf zzbfVar = new zzbf();
        zze = zzbfVar;
        zzkg.zzF(zzbf.class, zzbfVar);
    }

    private zzbf() {
    }

    @Override // com.google.android.gms.internal.dtdi.zzkg
    protected final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzG(zze, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzb", "zzd"});
        }
        if (i2 == 3) {
            return new zzbf();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzbe(bArr);
        }
        if (i2 != 5) {
            return null;
        }
        return zze;
    }
}
