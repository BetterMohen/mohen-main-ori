package com.google.android.gms.internal.dtdi;

import android.os.RemoteException;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.dtdi.analytics.CorrelationData;
import com.google.android.gms.dtdi.core.AnalyticsInfo;
import com.google.android.gms.dtdi.core.DeviceFilter;
import com.google.android.gms.dtdi.core.WakeUpRequest;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class zzer implements RemoteCall {
    private final /* synthetic */ List zza;
    private final /* synthetic */ boolean zzb;
    private final /* synthetic */ WakeUpRequest zzc;
    private final /* synthetic */ CorrelationData zzd;
    private final /* synthetic */ int zze;
    private final /* synthetic */ zzfx zzf;

    /* synthetic */ zzer(List list, boolean z, WakeUpRequest wakeUpRequest, CorrelationData correlationData, int i, zzfx zzfxVar) {
        this.zza = list;
        this.zzb = z;
        this.zzc = wakeUpRequest;
        this.zzd = correlationData;
        this.zze = i;
        this.zzf = zzfxVar;
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
        zzff callback = new zzff(this.zzf, (TaskCompletionSource) obj2);
        List deviceFilters = this.zza;
        Intrinsics.checkNotNullParameter(deviceFilters, "deviceFilters");
        WakeUpRequest wakeupRequest = this.zzc;
        Intrinsics.checkNotNullParameter(wakeupRequest, "wakeupRequest");
        Intrinsics.checkNotNullParameter(callback, "callback");
        zzgl zzglVar = (zzgl) ((zzfy) obj).getService();
        zzdz zzdzVar = new zzdz();
        zzdzVar.zzb(callback);
        CorrelationData correlationData = this.zzd;
        AnalyticsInfo analyticsInfo = correlationData != null ? correlationData.getAnalyticsInfo() : null;
        int i = this.zze;
        boolean z = this.zzb;
        zzdzVar.zzd(analyticsInfo);
        zzdzVar.zza(new zzih((DeviceFilter[]) deviceFilters.toArray(new DeviceFilter[0]), z, 0));
        zzdzVar.zzc(wakeupRequest);
        zzdzVar.zze(i);
        zzglVar.zzc(zzdzVar.zzf());
    }
}
