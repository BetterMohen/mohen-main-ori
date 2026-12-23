package com.google.android.gms.internal.dtdi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzal extends zzkg implements zzli {
    private static final zzal zzf;
    private int zzb;
    private int zzd;
    private int zze;

    static {
        zzal zzalVar = new zzal();
        zzf = zzalVar;
        zzkg.zzF(zzal.class, zzalVar);
    }

    private zzal() {
    }

    @Override // com.google.android.gms.internal.dtdi.zzkg
    protected final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzG(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဋ\u0000\u0002᠌\u0001", new Object[]{"zzb", "zzd", "zze", zzl.zza});
        }
        if (i2 == 3) {
            return new zzal();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzak(bArr);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }
}
