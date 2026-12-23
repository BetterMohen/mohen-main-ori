package com.google.android.gms.internal.dtdi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzw extends zzkg implements zzli {
    private static final zzw zzf;
    private int zzb;
    private int zzd;
    private boolean zze;

    static {
        zzw zzwVar = new zzw();
        zzf = zzwVar;
        zzkg.zzF(zzw.class, zzwVar);
    }

    private zzw() {
    }

    public static zzv zza() {
        return (zzv) zzf.zzz();
    }

    final /* synthetic */ void zzb(int i) {
        this.zzb |= 1;
        this.zzd = i;
    }

    final /* synthetic */ void zzc(boolean z) {
        this.zzb |= 2;
        this.zze = z;
    }

    @Override // com.google.android.gms.internal.dtdi.zzkg
    protected final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzG(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzw();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzv(bArr);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }
}
