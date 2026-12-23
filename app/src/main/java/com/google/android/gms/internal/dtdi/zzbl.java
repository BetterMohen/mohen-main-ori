package com.google.android.gms.internal.dtdi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbl extends zzkg implements zzli {
    private static final zzbl zze;
    private int zzb;
    private int zzd;

    static {
        zzbl zzblVar = new zzbl();
        zze = zzblVar;
        zzkg.zzF(zzbl.class, zzblVar);
    }

    private zzbl() {
    }

    @Override // com.google.android.gms.internal.dtdi.zzkg
    protected final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzG(zze, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzb", "zzd", zzg.zza});
        }
        if (i2 == 3) {
            return new zzbl();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzbk(bArr);
        }
        if (i2 != 5) {
            return null;
        }
        return zze;
    }
}
