package com.google.android.gms.internal.dtdi;

import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.dtdi.core.AlternateEndpoints;
import com.google.android.gms.dtdi.core.DeviceFilter;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzhu {
    private final zzhv zza = new zzhv(null);

    public final zzhu zza(DeviceFilter[] deviceFilterArr) {
        this.zza.zza(deviceFilterArr);
        return this;
    }

    public final zzhu zzb(zzha zzhaVar) {
        this.zza.zzb(zzhaVar);
        return this;
    }

    public final zzhu zzc(IStatusCallback iStatusCallback) {
        this.zza.zzc(iStatusCallback);
        return this;
    }

    public final zzhu zzd(int i) {
        this.zza.zzd(i);
        return this;
    }

    public final zzhu zze(AlternateEndpoints alternateEndpoints) {
        this.zza.zze(alternateEndpoints);
        return this;
    }

    public final zzhv zzf() {
        return this.zza;
    }
}
