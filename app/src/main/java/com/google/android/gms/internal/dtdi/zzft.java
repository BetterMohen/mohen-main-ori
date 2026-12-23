package com.google.android.gms.internal.dtdi;

import com.google.android.gms.common.api.internal.ListenerHolder;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzft extends zzgi {
    final /* synthetic */ ListenerHolder zza;

    zzft(ListenerHolder listenerHolder) {
        this.zza = listenerHolder;
    }

    @Override // com.google.android.gms.internal.dtdi.zzgj
    public final void zzb(boolean z) {
        int i = zzfx.zza;
        ListenerHolder listenerHolder = this.zza;
        Intrinsics.checkNotNull(listenerHolder);
        listenerHolder.notifyListener(new zzfs(z));
    }
}
