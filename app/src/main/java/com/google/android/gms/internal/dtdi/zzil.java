package com.google.android.gms.internal.dtdi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzil extends zzkg implements zzli {
    private static final zzil zzg;
    private int zzb;
    private long zzd;
    private long zze;
    private long zzf;

    static {
        zzil zzilVar = new zzil();
        zzg = zzilVar;
        zzkg.zzF(zzil.class, zzilVar);
    }

    private zzil() {
    }

    @Override // com.google.android.gms.internal.dtdi.zzkg
    protected final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzG(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002", new Object[]{"zzb", "zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzil();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzik(bArr);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }
}
