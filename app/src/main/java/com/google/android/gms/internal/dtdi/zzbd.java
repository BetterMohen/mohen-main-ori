package com.google.android.gms.internal.dtdi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbd extends zzkg implements zzli {
    private static final zzbd zzg;
    private int zzb;
    private zzck zzd;
    private long zze;
    private int zzf;

    static {
        zzbd zzbdVar = new zzbd();
        zzg = zzbdVar;
        zzkg.zzF(zzbd.class, zzbdVar);
    }

    private zzbd() {
    }

    @Override // com.google.android.gms.internal.dtdi.zzkg
    protected final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzG(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001\u0003င\u0002", new Object[]{"zzb", "zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzbd();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzbc(bArr);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }
}
