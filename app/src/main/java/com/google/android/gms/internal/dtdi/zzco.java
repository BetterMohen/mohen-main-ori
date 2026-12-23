package com.google.android.gms.internal.dtdi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzco extends zzkg implements zzli {
    private static final zzco zzf;
    private int zzb;
    private String zzd = "";
    private zzcn zze;

    static {
        zzco zzcoVar = new zzco();
        zzf = zzcoVar;
        zzkg.zzF(zzco.class, zzcoVar);
    }

    private zzco() {
    }

    @Override // com.google.android.gms.internal.dtdi.zzkg
    protected final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzG(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzco();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzcl(bArr);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }
}
