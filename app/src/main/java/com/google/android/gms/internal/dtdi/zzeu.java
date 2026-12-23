package com.google.android.gms.internal.dtdi;

import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class zzeu implements RemoteCall {
    static final /* synthetic */ zzeu zza = new zzeu();

    private /* synthetic */ zzeu() {
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public final /* synthetic */ void accept(Object obj, Object obj2) {
        int i = zzfx.zza;
        ((TaskCompletionSource) obj2).trySetResult(true);
    }
}
