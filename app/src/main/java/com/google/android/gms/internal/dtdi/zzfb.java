package com.google.android.gms.internal.dtdi;

import android.os.IBinder;
import com.google.android.gms.dtdi.core.OnPayloadReceivedCallback;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfb extends zzgw {
    final /* synthetic */ OnPayloadReceivedCallback zza;

    zzfb(OnPayloadReceivedCallback onPayloadReceivedCallback) {
        this.zza = onPayloadReceivedCallback;
    }

    @Override // com.google.android.gms.internal.dtdi.zzgx
    public final void zzb(String channelName, IBinder token, byte[] bytes) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.zza.onPayloadReceived(channelName, token, bytes);
    }

    @Override // com.google.android.gms.internal.dtdi.zzgx
    public final void zzc(String str) {
        this.zza.onConnectionClosed(str);
    }
}
