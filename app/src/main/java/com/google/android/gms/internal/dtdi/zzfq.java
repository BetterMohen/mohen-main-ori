package com.google.android.gms.internal.dtdi;

import com.google.android.gms.dtdi.core.OnScanResultListener;
import com.google.android.gms.dtdi.core.ScanResult;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfq extends zzgz {
    final /* synthetic */ OnScanResultListener zza;

    zzfq(OnScanResultListener onScanResultListener) {
        this.zza = onScanResultListener;
    }

    @Override // com.google.android.gms.internal.dtdi.zzha
    public final void zzb(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        this.zza.onScanResult(scanResult);
    }
}
