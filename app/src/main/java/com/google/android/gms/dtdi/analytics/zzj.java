package com.google.android.gms.dtdi.analytics;

import android.os.BatteryManager;
import android.os.SystemClock;
import com.google.android.gms.internal.dtdi.zzbh;
import com.google.android.gms.internal.dtdi.zzij;
import com.google.android.gms.internal.dtdi.zzkg;
import com.google.android.gms.internal.dtdi.zzv;
import com.google.android.gms.internal.dtdi.zzw;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzj implements zzl {
    private final BatteryManager zza;
    private long zzb;
    private zzw zzc;

    public zzj(BatteryManager batteryManager, zzij clock) {
        Intrinsics.checkNotNullParameter(batteryManager, "batteryManager");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.zza = batteryManager;
    }

    @Override // com.google.android.gms.dtdi.analytics.zzl
    public final /* synthetic */ void zza(zzbh log, Object obj) {
        Unit arg = (Unit) obj;
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(arg, "arg");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        zzw zzwVar = this.zzc;
        if (zzwVar == null || jElapsedRealtime >= this.zzb) {
            zzv builder = zzw.zza();
            Intrinsics.checkNotNullParameter(builder, "builder");
            BatteryManager batteryManager = this.zza;
            builder.zza(batteryManager.getIntProperty(4));
            int intProperty = batteryManager.getIntProperty(6);
            boolean z = true;
            if (intProperty != 5 && intProperty != 2 && intProperty != 4) {
                z = false;
            }
            builder.zzb(Boolean.valueOf(z).booleanValue());
            zzkg zzkgVarZzr = builder.zzr();
            Intrinsics.checkNotNullExpressionValue(zzkgVarZzr, "build(...)");
            zzwVar = (zzw) zzkgVarZzr;
            this.zzc = zzwVar;
            this.zzb = jElapsedRealtime + 15000;
        }
        log.zzg(zzwVar);
    }
}
