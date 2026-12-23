package com.google.android.gms.internal.dtdi;

import android.os.IBinder;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.dtdi.core.OnPayloadReceivedCallback;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfk implements ListenerHolder.Notifier {
    final /* synthetic */ String zza;
    final /* synthetic */ IBinder zzb;
    final /* synthetic */ byte[] zzc;

    public zzfk(String str, IBinder iBinder, byte[] bArr) {
        this.zza = str;
        this.zzb = iBinder;
        this.zzc = bArr;
    }

    @Override // com.google.android.gms.common.api.internal.ListenerHolder.Notifier
    public final void notifyListener(Object obj) {
        ((OnPayloadReceivedCallback) obj).onPayloadReceived(this.zza, this.zzb, this.zzc);
    }

    @Override // com.google.android.gms.common.api.internal.ListenerHolder.Notifier
    public final void onNotifyListenerFailed() {
    }
}
