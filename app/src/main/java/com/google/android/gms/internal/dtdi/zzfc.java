package com.google.android.gms.internal.dtdi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.dtdi.core.ChannelInfo;
import com.google.android.gms.tasks.TaskCompletionSource;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfc extends zzgc {
    final /* synthetic */ zzfx zza;
    final /* synthetic */ TaskCompletionSource zzb;

    zzfc(zzfx zzfxVar, TaskCompletionSource taskCompletionSource) {
        this.zza = zzfxVar;
        this.zzb = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.dtdi.zzgd
    public final void zzb(Status status, ChannelInfo channelInfo) {
        Intrinsics.checkNotNullParameter(status, "status");
        TaskCompletionSource taskCompletionSource = this.zzb;
        Intrinsics.checkNotNull(taskCompletionSource);
        zzfx.zzb(this.zza, status, channelInfo, taskCompletionSource, "connect");
    }
}
