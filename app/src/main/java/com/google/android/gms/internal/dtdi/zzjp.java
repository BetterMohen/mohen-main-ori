package com.google.android.gms.internal.dtdi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzjp extends zzkg implements zzli {
    private static final zzjp zze;
    private long zzb;
    private int zzd;

    static {
        zzjp zzjpVar = new zzjp();
        zze = zzjpVar;
        zzkg.zzF(zzjp.class, zzjpVar);
    }

    private zzjp() {
    }

    @Override // com.google.android.gms.internal.dtdi.zzkg
    protected final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new zzlq(zze, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"zzb", "zzd"});
        }
        if (i2 == 3) {
            return new zzjp();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzjo(bArr);
        }
        if (i2 != 5) {
            return null;
        }
        return zze;
    }
}
