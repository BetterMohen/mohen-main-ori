package com.google.android.gms.internal.dtdi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.dtdi.core.OnWakeupCompletedListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfd extends zzhc {
    final /* synthetic */ OnWakeupCompletedListener zza;
    final /* synthetic */ AtomicBoolean zzb;
    final /* synthetic */ zzfx zzc;
    final /* synthetic */ TaskCompletionSource zzd;

    zzfd(OnWakeupCompletedListener onWakeupCompletedListener, AtomicBoolean atomicBoolean, zzfx zzfxVar, TaskCompletionSource taskCompletionSource) {
        this.zza = onWakeupCompletedListener;
        this.zzb = atomicBoolean;
        this.zzc = zzfxVar;
        this.zzd = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.dtdi.zzhd
    public final void zzb(int i) {
        this.zza.onWakeupCompleted(Integer.valueOf(i));
        if (this.zzb.getAndSet(true)) {
            return;
        }
        Status status = new Status(0);
        zzfx zzfxVar = this.zzc;
        TaskCompletionSource taskCompletionSource = this.zzd;
        Intrinsics.checkNotNull(taskCompletionSource);
        zzfx.zzb(zzfxVar, status, null, taskCompletionSource, "connect");
    }
}
