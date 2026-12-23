package com.google.android.gms.internal.dtdi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzde extends zzkg implements zzli {
    private static final zzde zzg;
    private int zzb;
    private long zzd;
    private long zze;
    private String zzf = "";

    static {
        zzde zzdeVar = new zzde();
        zzg = zzdeVar;
        zzkg.zzF(zzde.class, zzdeVar);
    }

    private zzde() {
    }

    public static zzdd zza() {
        return (zzdd) zzg.zzz();
    }

    final /* synthetic */ void zzb(long j) {
        this.zzb |= 1;
        this.zzd = j;
    }

    final /* synthetic */ void zzc(long j) {
        this.zzb |= 2;
        this.zze = j;
    }

    final /* synthetic */ void zzd(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 4;
        this.zzf = str;
    }

    @Override // com.google.android.gms.internal.dtdi.zzkg
    protected final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzG(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဈ\u0002", new Object[]{"zzb", "zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzde();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzdd(bArr);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }
}
