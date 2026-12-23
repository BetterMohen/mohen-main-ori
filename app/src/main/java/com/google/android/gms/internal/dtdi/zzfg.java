package com.google.android.gms.internal.dtdi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.dtdi.core.ApiAvailability;
import com.google.android.gms.tasks.TaskCompletionSource;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfg extends zzgn {
    final /* synthetic */ zzfx zza;
    final /* synthetic */ TaskCompletionSource zzb;

    zzfg(zzfx zzfxVar, TaskCompletionSource taskCompletionSource) {
        this.zza = zzfxVar;
        this.zzb = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.dtdi.zzgo
    public final void zzb(Status status, ApiAvailability apiAvailability) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (apiAvailability != null && status.getStatusCode() != 16) {
            zzfx zzfxVar = this.zza;
            TaskCompletionSource taskCompletionSource = this.zzb;
            Intrinsics.checkNotNull(taskCompletionSource);
            zzfx.zzb(zzfxVar, status, apiAvailability, taskCompletionSource, "getApiAvailability");
            return;
        }
        Status status2 = new Status(0);
        zzfx zzfxVar2 = this.zza;
        ApiAvailability apiAvailability2 = new ApiAvailability(false);
        TaskCompletionSource taskCompletionSource2 = this.zzb;
        Intrinsics.checkNotNull(taskCompletionSource2);
        zzfx.zzb(zzfxVar2, status2, apiAvailability2, taskCompletionSource2, "getApiAvailability");
    }
}
