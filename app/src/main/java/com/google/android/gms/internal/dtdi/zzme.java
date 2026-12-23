package com.google.android.gms.internal.dtdi;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
final class zzme extends zzmg {
    zzme(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.dtdi.zzmg
    public final boolean zza(Object obj, long j) {
        return zzmh.zza ? zzmh.zzp(obj, j) : zzmh.zzq(obj, j);
    }

    @Override // com.google.android.gms.internal.dtdi.zzmg
    public final void zzb(Object obj, long j, boolean z) {
        if (zzmh.zza) {
            zzmh.zzr(obj, j, z);
        } else {
            zzmh.zzs(obj, j, z);
        }
    }

    @Override // com.google.android.gms.internal.dtdi.zzmg
    public final float zzc(Object obj, long j) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j));
    }

    @Override // com.google.android.gms.internal.dtdi.zzmg
    public final void zzd(Object obj, long j, float f) {
        this.zza.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // com.google.android.gms.internal.dtdi.zzmg
    public final double zze(Object obj, long j) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j));
    }

    @Override // com.google.android.gms.internal.dtdi.zzmg
    public final void zzf(Object obj, long j, double d) {
        this.zza.putLong(obj, j, Double.doubleToLongBits(d));
    }
}
