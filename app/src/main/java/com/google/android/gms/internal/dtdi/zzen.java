package com.google.android.gms.internal.dtdi;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class zzen implements Continuation {
    static final /* synthetic */ zzen zza = new zzen();

    private /* synthetic */ zzen() {
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* synthetic */ Object then(Task task) {
        int i = zzfx.zza;
        Intrinsics.checkNotNullParameter(task, "task");
        return ((Boolean) task.getResult()).booleanValue() ? Tasks.forResult(null) : Tasks.forException(new ApiException(new Status(13, "listener already unregistered")));
    }
}
