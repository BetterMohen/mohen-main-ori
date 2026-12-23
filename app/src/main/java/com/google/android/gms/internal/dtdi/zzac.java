package com.google.android.gms.internal.dtdi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzac extends zzkg implements zzli {
    private static final zzac zzh;
    private int zzb;
    private zzck zzd;
    private int zze;
    private zzkn zzf = zzI();
    private int zzg;

    static {
        zzac zzacVar = new zzac();
        zzh = zzacVar;
        zzkg.zzF(zzac.class, zzacVar);
    }

    private zzac() {
    }

    @Override // com.google.android.gms.internal.dtdi.zzkg
    protected final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzG(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဋ\u0001\u0003,\u0004ဌ\u0002", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzac();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzab(bArr);
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }
}
