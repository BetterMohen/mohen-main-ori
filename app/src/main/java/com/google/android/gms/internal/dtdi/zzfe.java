package com.google.android.gms.internal.dtdi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfe extends IStatusCallback.Stub {
    final /* synthetic */ AtomicBoolean zza;
    final /* synthetic */ zzfx zzb;
    final /* synthetic */ TaskCompletionSource zzc;

    zzfe(AtomicBoolean atomicBoolean, zzfx zzfxVar, TaskCompletionSource taskCompletionSource) {
        this.zza = atomicBoolean;
        this.zzb = zzfxVar;
        this.zzc = taskCompletionSource;
    }

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public final void onResult(Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (this.zza.getAndSet(true)) {
            return;
        }
        zzfx zzfxVar = this.zzb;
        TaskCompletionSource taskCompletionSource = this.zzc;
        Intrinsics.checkNotNull(taskCompletionSource);
        zzfx.zzb(zzfxVar, status, null, taskCompletionSource, "connect");
    }
}
