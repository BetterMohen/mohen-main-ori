package com.google.android.gms.internal.dtdi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzin extends zzkg implements zzli {
    private static final zzin zzd;
    private zzkp zzb = zzJ();

    static {
        zzin zzinVar = new zzin();
        zzd = zzinVar;
        zzkg.zzF(zzin.class, zzinVar);
    }

    private zzin() {
    }

    @Override // com.google.android.gms.internal.dtdi.zzkg
    protected final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzG(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", zzil.class});
        }
        if (i2 == 3) {
            return new zzin();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzim(bArr);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
