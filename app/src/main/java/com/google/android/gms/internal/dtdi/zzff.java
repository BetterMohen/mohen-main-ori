package com.google.android.gms.internal.dtdi;

import android.content.IntentSender;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzff extends zzgf {
    final /* synthetic */ zzfx zza;
    final /* synthetic */ TaskCompletionSource zzb;

    zzff(zzfx zzfxVar, TaskCompletionSource taskCompletionSource) {
        this.zza = zzfxVar;
        this.zzb = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.dtdi.zzgg
    public final void zzb(Status status, zzhe zzheVar) {
        Intrinsics.checkNotNullParameter(status, "status");
        IntentSender intentSenderZza = zzheVar != null ? zzheVar.zza() : null;
        zzfx zzfxVar = this.zza;
        TaskCompletionSource taskCompletionSource = this.zzb;
        Intrinsics.checkNotNull(taskCompletionSource);
        zzfx.zzb(zzfxVar, status, intentSenderZza, taskCompletionSource, "createDevicePickerIntent");
    }
}
