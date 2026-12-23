package com.google.android.gms.internal.dtdi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbi extends zzkg implements zzli {
    private static final zzbi zzx;
    private int zzb;
    private String zzd = "";
    private String zze = "";
    private int zzf;
    private int zzg;
    private zzjf zzh;
    private zzjf zzi;
    private zzjf zzj;
    private boolean zzk;
    private zzin zzl;
    private long zzm;
    private zzw zzn;
    private zzde zzo;
    private int zzp;
    private zzbg zzq;
    private zzao zzr;
    private zzco zzs;
    private zzdc zzt;
    private zzci zzu;
    private zzdi zzv;
    private zzaa zzw;

    static {
        zzbi zzbiVar = new zzbi();
        zzx = zzbiVar;
        zzkg.zzF(zzbi.class, zzbiVar);
    }

    private zzbi() {
        zzjf zzjfVar = zzjf.zza;
        this.zzh = zzjfVar;
        this.zzi = zzjfVar;
        this.zzj = zzjfVar;
    }

    public static zzbi zza(byte[] bArr) throws zzkv {
        return (zzbi) zzkg.zzK(zzx, bArr);
    }

    final /* synthetic */ void zzb(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 1;
        this.zzd = str;
    }

    final /* synthetic */ void zzc(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 2;
        this.zze = str;
    }

    final /* synthetic */ void zzd(zzjf zzjfVar) {
        Objects.requireNonNull(zzjfVar);
        this.zzb |= 16;
        this.zzh = zzjfVar;
    }

    @Override // com.google.android.gms.internal.dtdi.zzkg
    protected final Object zze(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzG(zzx, "\u0004\u0014\u0000\u0001\u0001\u0014\u0014\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003᠌\u0002\u0004ည\u0005\u0005ည\u0006\u0006ဇ\u0007\u0007ဂ\t\bဉ\r\tဉ\u000e\nဉ\u000f\u000bဉ\u0010\fဉ\u0011\rဉ\u0012\u000eည\u0004\u000fဉ\n\u0010ဉ\u000b\u0011᠌\u0003\u0012င\f\u0013ဉ\u0013\u0014ဉ\b", new Object[]{"zzb", "zzd", "zze", "zzf", zzb.zza, "zzi", "zzj", "zzk", "zzm", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzh", "zzn", "zzo", "zzg", zzu.zza, "zzp", "zzw", "zzl"});
        }
        if (i2 == 3) {
            return new zzbi();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzbh(bArr);
        }
        if (i2 != 5) {
            return null;
        }
        return zzx;
    }

    final /* synthetic */ void zzf(zzjf zzjfVar) {
        Objects.requireNonNull(zzjfVar);
        this.zzb |= 32;
        this.zzi = zzjfVar;
    }

    final /* synthetic */ void zzg(zzjf zzjfVar) {
        Objects.requireNonNull(zzjfVar);
        this.zzb |= 64;
        this.zzj = zzjfVar;
    }

    final /* synthetic */ void zzh(boolean z) {
        this.zzb |= 128;
        this.zzk = z;
    }

    final /* synthetic */ void zzi(zzw zzwVar) {
        Objects.requireNonNull(zzwVar);
        this.zzn = zzwVar;
        this.zzb |= 1024;
    }

    final /* synthetic */ void zzj(zzde zzdeVar) {
        Objects.requireNonNull(zzdeVar);
        this.zzo = zzdeVar;
        this.zzb |= 2048;
    }

    final /* synthetic */ void zzk(int i) {
        this.zzb |= 4096;
        this.zzp = i;
    }

    final /* synthetic */ void zzm(int i) {
        this.zzf = i - 1;
        this.zzb |= 4;
    }

    final /* synthetic */ void zzn(int i) {
        this.zzg = i - 1;
        this.zzb |= 8;
    }
}
