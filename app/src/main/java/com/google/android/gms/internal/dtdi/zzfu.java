package com.google.android.gms.internal.dtdi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.tasks.TaskCompletionSource;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfu extends IStatusCallback.Stub {
    final /* synthetic */ zzfx zza;
    final /* synthetic */ TaskCompletionSource zzb;

    zzfu(zzfx zzfxVar, TaskCompletionSource taskCompletionSource) {
        this.zza = zzfxVar;
        this.zzb = taskCompletionSource;
    }

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public final void onResult(Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        TaskCompletionSource taskCompletionSource = this.zzb;
        Intrinsics.checkNotNull(taskCompletionSource);
        zzfx.zzb(this.zza, status, null, taskCompletionSource, "startScanningForDeviceAvailability");
    }
}
