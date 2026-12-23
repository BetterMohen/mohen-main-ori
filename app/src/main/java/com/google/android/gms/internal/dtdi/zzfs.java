package com.google.android.gms.internal.dtdi;

import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.dtdi.core.DeviceAvailabilityListener;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfs implements ListenerHolder.Notifier {
    final /* synthetic */ boolean zza;

    public zzfs(boolean z) {
        this.zza = z;
    }

    @Override // com.google.android.gms.common.api.internal.ListenerHolder.Notifier
    public final void notifyListener(Object obj) {
        ((DeviceAvailabilityListener) obj).onDeviceAvailabilityChanged(this.zza);
    }

    @Override // com.google.android.gms.common.api.internal.ListenerHolder.Notifier
    public final void onNotifyListenerFailed() {
    }
}
