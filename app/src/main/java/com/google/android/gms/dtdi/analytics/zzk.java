package com.google.android.gms.dtdi.analytics;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.dtdi.zzbh;
import com.google.android.gms.internal.dtdi.zzdd;
import com.google.android.gms.internal.dtdi.zzde;
import com.google.android.gms.internal.dtdi.zzdl;
import com.google.android.gms.internal.dtdi.zzdm;
import java.util.regex.Matcher;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzk implements zzl {
    final /* synthetic */ Context zza;
    private final zzde zzb;

    zzk(Context context) {
        zzde zzdeVarZza;
        String strGroup;
        this.zza = context;
        try {
            PackageInfo packageInfo = Wrappers.packageManager(context).getPackageInfo("com.google.android.gms", 0);
            zzdm zzdmVarZza = zzdl.zza(zzde.zza());
            zzdmVarZza.zzb(packageInfo.versionCode);
            AnalyticsLogger.Companion companion = AnalyticsLogger.INSTANCE;
            String str = packageInfo.versionName;
            long j = -1;
            if (str != null) {
                Matcher matcher = AnalyticsLogger.zzi.matcher(str);
                Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
                if (matcher.find() && (strGroup = matcher.group(2)) != null) {
                    try {
                        j = Long.parseLong(strGroup);
                    } catch (NumberFormatException unused) {
                    }
                }
            }
            zzdmVarZza.zzc(j);
            zzdeVarZza = zzdmVarZza.zza();
        } catch (PackageManager.NameNotFoundException unused2) {
            Log.w("AnalyticsLogger", "Could not find package info for package: com.google.android.gms");
            zzdeVarZza = null;
        }
        this.zzb = zzdeVarZza;
    }

    @Override // com.google.android.gms.dtdi.analytics.zzl
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final void zza(zzbh log, ClientInfo clientInfo) {
        Intrinsics.checkNotNullParameter(log, "log");
        zzde zzdeVarZza = this.zzb;
        if (zzdeVarZza != null) {
            if (clientInfo != null) {
                zzdm zzdmVarZza = zzdl.zza((zzdd) zzdeVarZza.zzA());
                zzdmVarZza.zzd(StringsKt.take(clientInfo.getZzd(), 14));
                zzdeVarZza = zzdmVarZza.zza();
            }
            log.zzh(zzdeVarZza);
        }
    }
}
