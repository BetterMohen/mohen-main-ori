package com.google.android.gms.internal.dtdi;

import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.dtdi.core.AnalyticsInfo;
import com.google.android.gms.dtdi.core.DeviceFilter;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzhx {
    private final zzhy zza = new zzhy(null);

    public final zzhx zza(DeviceFilter[] deviceFilterArr) {
        this.zza.zza(deviceFilterArr);
        return this;
    }

    public final zzhx zzb(zzgj zzgjVar) {
        this.zza.zzb(zzgjVar);
        return this;
    }

    public final zzhx zzc(int i) {
        this.zza.zzc(i);
        return this;
    }

    public final zzhx zzd(IStatusCallback iStatusCallback) {
        this.zza.zzd(iStatusCallback);
        return this;
    }

    public final zzhx zze(AnalyticsInfo analyticsInfo) {
        this.zza.zze(analyticsInfo);
        return this;
    }

    public final zzhy zzf() {
        return this.zza;
    }
}
