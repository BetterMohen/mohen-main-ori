package com.google.android.gms.internal.dtdi;

import android.os.RemoteException;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.dtdi.core.AlternateEndpoints;
import com.google.android.gms.dtdi.core.DeviceFilter;
import com.google.android.gms.dtdi.core.OnScanResultListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class zzee implements RemoteCall {
    private final /* synthetic */ List zza;
    private final /* synthetic */ int zzb;
    private final /* synthetic */ AlternateEndpoints zzc;
    private final /* synthetic */ OnScanResultListener zzd;
    private final /* synthetic */ zzfx zze;

    /* synthetic */ zzee(List list, int i, AlternateEndpoints alternateEndpoints, OnScanResultListener onScanResultListener, zzfx zzfxVar) {
        this.zza = list;
        this.zzb = i;
        this.zzc = alternateEndpoints;
        this.zzd = onScanResultListener;
        this.zze = zzfxVar;
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
        zzfq onScanResultListener = new zzfq(this.zzd);
        zzfr statusCallback = new zzfr(this.zze, (TaskCompletionSource) obj2);
        List deviceFilters = this.zza;
        Intrinsics.checkNotNullParameter(deviceFilters, "deviceFilters");
        Intrinsics.checkNotNullParameter(onScanResultListener, "onScanResultListener");
        Intrinsics.checkNotNullParameter(statusCallback, "statusCallback");
        zzgl zzglVar = (zzgl) ((zzfy) obj).getService();
        zzhu zzhuVar = new zzhu();
        zzhuVar.zza((DeviceFilter[]) deviceFilters.toArray(new DeviceFilter[0]));
        zzhuVar.zzb(onScanResultListener);
        zzhuVar.zzc(statusCallback);
        zzhuVar.zze(this.zzc);
        zzhuVar.zzd(this.zzb);
        zzglVar.zzi(zzhuVar.zzf());
    }
}
