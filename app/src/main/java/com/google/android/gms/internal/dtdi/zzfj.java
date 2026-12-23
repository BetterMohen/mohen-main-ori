package com.google.android.gms.internal.dtdi;

import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.dtdi.core.OnPayloadReceivedCallback;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfj implements ListenerHolder.Notifier {
    final /* synthetic */ String zza;
    final /* synthetic */ ListenerHolder zzb;
    final /* synthetic */ zzfx zzc;

    public zzfj(String str, ListenerHolder listenerHolder, zzfx zzfxVar) {
        this.zza = str;
        this.zzb = listenerHolder;
        this.zzc = zzfxVar;
    }

    @Override // com.google.android.gms.common.api.internal.ListenerHolder.Notifier
    public final void notifyListener(Object obj) {
        ((OnPayloadReceivedCallback) obj).onConnectionClosed(this.zza);
        ListenerHolder.ListenerKey<?> listenerKey = this.zzb.getListenerKey();
        if (listenerKey != null) {
            this.zzc.doUnregisterEventListener(listenerKey, 28303);
        }
    }

    @Override // com.google.android.gms.common.api.internal.ListenerHolder.Notifier
    public final void onNotifyListenerFailed() {
    }
}
