package com.google.android.gms.internal.dtdi;

import android.os.IBinder;
import com.google.android.gms.common.api.internal.ListenerHolder;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfl extends zzgw {
    final /* synthetic */ ListenerHolder zza;
    final /* synthetic */ zzfx zzb;

    zzfl(ListenerHolder listenerHolder, zzfx zzfxVar) {
        this.zza = listenerHolder;
        this.zzb = zzfxVar;
    }

    @Override // com.google.android.gms.internal.dtdi.zzgx
    public final void zzb(String channelName, IBinder token, byte[] bytes) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        int i = zzfx.zza;
        ListenerHolder listenerHolder = this.zza;
        Intrinsics.checkNotNull(listenerHolder);
        listenerHolder.notifyListener(new zzfk(channelName, token, bytes));
    }

    @Override // com.google.android.gms.internal.dtdi.zzgx
    public final void zzc(String str) {
        int i = zzfx.zza;
        ListenerHolder listenerHolder = this.zza;
        Intrinsics.checkNotNull(listenerHolder);
        listenerHolder.notifyListener(new zzfj(str, listenerHolder, this.zzb));
    }
}
