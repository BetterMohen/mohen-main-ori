package com.google.android.gms.internal.dtdi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
final class zzkt {
    protected volatile zzlh zza;
    private final zzlh zzb;
    private final zzjs zzc;
    private volatile zzjf zzd;
    private volatile boolean zze;

    zzkt(zzlh zzlhVar) {
        if (zzlhVar == null) {
            throw new IllegalArgumentException("message cannot be null");
        }
        this.zza = zzlhVar;
        this.zzb = zzlhVar.zzu();
        int i = zzjs.zzb;
        int i2 = zziu.zza;
        this.zzc = zzjs.zza;
        this.zzd = null;
        this.zze = false;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzkt)) {
            return zza().equals(obj);
        }
        zzkt zzktVar = (zzkt) obj;
        if (this.zzd == null || zzktVar.zzd == null || this.zzc != zzktVar.zzc || !this.zzd.equals(zzktVar.zzd)) {
            return zza().equals(zzktVar.zza());
        }
        return true;
    }

    public final int hashCode() {
        return zza().hashCode();
    }

    public final String toString() {
        return zza().toString();
    }

    final zzlh zza() {
        try {
            return this.zza;
        } catch (zzkv unused) {
            this.zzc.zza();
            return this.zzb;
        }
    }

    final zzjf zzb() {
        if (this.zzd != null) {
            return this.zzd;
        }
        synchronized (this) {
            if (this.zzd != null) {
                return this.zzd;
            }
            this.zzd = this.zza.zzN();
            return this.zzd;
        }
    }

    final int zzc(int i) {
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(8) * 9;
        int iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(16) * 9;
        int iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i) * 9;
        int iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(24) * 9;
        int iZzb = this.zzd != null ? this.zzd.zzb() : this.zza.zzD();
        int i2 = (352 - iNumberOfLeadingZeros) >>> 6;
        return i2 + i2 + ((352 - iNumberOfLeadingZeros2) >>> 6) + ((352 - iNumberOfLeadingZeros3) >>> 6) + ((352 - iNumberOfLeadingZeros4) >>> 6) + ((352 - (Integer.numberOfLeadingZeros(iZzb) * 9)) >>> 6) + iZzb;
    }
}
