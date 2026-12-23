package com.google.android.gms.internal.dtdi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzao extends zzkg implements zzli {
    private static final zzao zzj;
    private int zzb;
    private zzaj zzd;
    private zzah zze;
    private zzan zzf;
    private zzal zzg;
    private zzae zzh;
    private zzac zzi;

    static {
        zzao zzaoVar = new zzao();
        zzj = zzaoVar;
        zzkg.zzF(zzao.class, zzaoVar);
    }

    private zzao() {
    }

    @Override // com.google.android.gms.internal.dtdi.zzkg
    protected final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzG(zzj, "\u0004\u0006\u0000\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0006ဉ\u0004\u0007ဉ\u0005", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new zzao();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzaf(bArr);
        }
        if (i2 != 5) {
            return null;
        }
        return zzj;
    }
}
