package com.google.android.gms.internal.dtdi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzdb extends zzkg implements zzli {
    private static final zzdb zzf;
    private int zzb;
    private zzkn zzd = zzI();
    private zzck zze;

    static {
        zzdb zzdbVar = new zzdb();
        zzf = zzdbVar;
        zzkg.zzF(zzdb.class, zzdbVar);
    }

    private zzdb() {
    }

    @Override // com.google.android.gms.internal.dtdi.zzkg
    protected final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzG(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ࠬ\u0002ဉ\u0000", new Object[]{"zzb", "zzd", zzs.zza, "zze"});
        }
        if (i2 == 3) {
            return new zzdb();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzda(bArr);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }
}
