package com.google.android.gms.internal.dtdi;

import com.google.android.gms.dtdi.core.ConnectionCapabilities;
import com.google.android.gms.dtdi.core.OnConnectionCapabilitiesChangedListener;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfm extends zzgs {
    final /* synthetic */ OnConnectionCapabilitiesChangedListener zza;

    zzfm(OnConnectionCapabilitiesChangedListener onConnectionCapabilitiesChangedListener) {
        this.zza = onConnectionCapabilitiesChangedListener;
    }

    @Override // com.google.android.gms.internal.dtdi.zzgt
    public final void zzb(ConnectionCapabilities capabilities) {
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        this.zza.onConnectionCapabilitiesChanged(capabilities);
    }
}
