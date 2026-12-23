package com.google.android.gms.dtdi.analytics;

import com.google.android.gms.internal.dtdi.zzbh;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class zzh implements zzl {
    static final /* synthetic */ zzh zza = new zzh();

    private /* synthetic */ zzh() {
    }

    @Override // com.google.android.gms.dtdi.analytics.zzl
    public final /* synthetic */ void zza(zzbh log, Object obj) {
        Integer num = (Integer) obj;
        Intrinsics.checkNotNullParameter(log, "log");
        if (num != null) {
            log.zzi(num.intValue());
        }
    }
}
